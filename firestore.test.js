const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_engineer_123";
const BOB_UID = "bob_designer_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write user profiles, quiz attempts, or mentor notes", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("quizAttempts").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("mentorNotes").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Unauthorized",
      targetSwVersion: "2024",
      xp: 0,
      completedLessonIds: [],
      completedProjectIds: [],
      bookmarkedItemIds: [],
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Authenticated owner can create and partially update UserProfile; ghost fields and cross-user access fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 5000);

  // Create valid profile matching Kotlin UserProfileRepository payload (no `id` field)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "سارا مهندس",
      targetSwVersion: "2024",
      xp: 0,
      completedLessonIds: [],
      completedProjectIds: [],
      bookmarkedItemIds: [],
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update matching Kotlin progress update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 50,
      completedLessonIds: ["lesson_intro_ui"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Ghost field rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Immutable createdAt mutation rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Invalid SolidWorks version rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      targetSwVersion: "1999",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 100,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Cross-user read & write rejected
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      xp: 9999,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("QuizAttempt and MentorNote subcollections enforce ownership, valid bounds, and list isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const nowPast = new Date(Date.now() - 1000);

  // Empty collection list succeeds for owner, fails for other user
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("quizAttempts").get());

  // Valid quiz attempt creation (no @DocumentId `id` key)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").doc("attempt_1").set({
      userId: ALICE_UID,
      categoryId: "sketch_basics",
      categoryTitle: "مقدماتی و Sketch",
      score: 80,
      correctCount: 4,
      totalQuestions: 5,
      timedMode: true,
      durationSeconds: 45,
      weakTopics: ["Smart Dimension"],
      createdAt: nowPast,
    })
  );

  // Invalid score > 100 or @DocumentId `id` injection rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").doc("attempt_bad").set({
      id: "attempt_bad",
      userId: ALICE_UID,
      categoryId: "sketch_basics",
      categoryTitle: "مقدماتی و Sketch",
      score: 120,
      correctCount: 6,
      totalQuestions: 5,
      timedMode: false,
      durationSeconds: 30,
      weakTopics: [],
      createdAt: nowPast,
    })
  );

  // Valid MentorNote creation
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("mentorNotes").doc("note_1").set({
      userId: ALICE_UID,
      question: "تفاوت Sweep و Loft چیست؟",
      answer: "ابزار Sweep یک پروفیل را در امتداد یک مسیر هدایت می‌کند.",
      topic: "مدل‌سازی پیشرفته",
      createdAt: nowPast,
    })
  );

  // Cross-user read/delete on mentorNotes fails
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("mentorNotes").doc("note_1").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("mentorNotes").doc("note_1").delete());
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("mentorNotes").get());
});
