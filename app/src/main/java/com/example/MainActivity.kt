package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ai.MentorAiRepository
import com.example.data.firebase.AcademyRepository
import com.example.data.firebase.configureAppCheck
import com.example.data.model.CadModelType
import com.example.data.model.UserProfile
import com.example.ui.auth.AuthScreen
import com.example.ui.auth.signOut
import com.example.ui.screens.Cad3DViewerScreen
import com.example.ui.screens.CoursesScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.MentorScreen
import com.example.ui.screens.ProjectDetailScreen
import com.example.ui.screens.ProjectsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SettingsProgressScreen
import com.example.ui.screens.ToolsHubScreen
import com.example.ui.theme.SolidWorksAcademyTheme
import com.example.ui.viewmodel.AcademyViewModel
import com.example.ui.viewmodel.UiState
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

private object Routes {
    const val HOME = "home"
    const val COURSES = "courses"
    const val LESSON_DETAIL = "lesson/{lessonId}"
    const val PROJECTS = "projects"
    const val PROJECT_DETAIL = "project/{projectId}"
    const val VIEWER_3D = "viewer/{modelName}"
    const val MENTOR = "mentor"
    const val TOOLS = "tools"
    const val QUIZ = "quiz"
    const val DICTIONARY = "dictionary"
    const val LIBRARY = "library"
    const val SETTINGS = "settings"

    fun lessonDetail(id: String) = "lesson/$id"
    fun projectDetail(id: String) = "project/$id"
    fun viewer3D(model: CadModelType) = "viewer/${model.name}"
}

private data class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure App Check with launch intent before rendering UI or creating ViewModels
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            var darkTheme by remember { mutableStateOf(false) }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                SolidWorksAcademyTheme(darkTheme = darkTheme) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppRoot(
                            darkTheme = darkTheme,
                            onToggleTheme = { darkTheme = !darkTheme }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppRoot(
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var isGuest by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
            if (auth.currentUser != null) {
                isGuest = false
            }
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val user = currentUser
    if (user == null && !isGuest) {
        AuthScreen(
            onAuthSuccess = {
                currentUser = Firebase.auth.currentUser
                isGuest = false
            },
            onEnterAsGuest = {
                isGuest = true
            }
        )
    } else {
        val uid = user?.uid ?: "guest_local"
        val displayName = user?.displayName ?: user?.email?.substringBefore("@") ?: "کاربر مهمان"
        key(if (isGuest) "guest" else uid) {
            AuthenticatedAppShell(
                currentUserId = uid,
                initialDisplayName = displayName,
                isGuest = isGuest,
                darkTheme = darkTheme,
                onToggleTheme = onToggleTheme,
                onRequestSignIn = {
                    isGuest = false
                }
            )
        }
    }
}

@Composable
private fun AuthenticatedAppShell(
    currentUserId: String,
    initialDisplayName: String,
    isGuest: Boolean,
    darkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onRequestSignIn: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: AcademyViewModel = viewModel(
        key = if (isGuest) "guest" else currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                AcademyViewModel(
                    repository = AcademyRepository(db),
                    aiRepository = MentorAiRepository(),
                    currentUserId = currentUserId,
                    initialDisplayName = initialDisplayName,
                    isGuest = isGuest
                )
            }
        }
    )

    val profileState by viewModel.userProfileState.collectAsStateWithLifecycle()
    val quizAttemptsState by viewModel.quizAttemptsState.collectAsStateWithLifecycle()
    val mentorNotesState by viewModel.mentorNotesState.collectAsStateWithLifecycle()
    val mentorChatState by viewModel.mentorChatState.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusBanner()
        }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val tabs = listOf(
        TopTab(Routes.HOME, stringResource(R.string.nav_home), Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        TopTab(Routes.COURSES, stringResource(R.string.nav_courses), Icons.Filled.School, Icons.Outlined.School, "nav_courses"),
        TopTab(Routes.PROJECTS, stringResource(R.string.nav_projects), Icons.Filled.Build, Icons.Outlined.Build, "nav_projects"),
        TopTab(Routes.MENTOR, stringResource(R.string.nav_mentor), Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_mentor"),
        TopTab(Routes.TOOLS, stringResource(R.string.nav_tools), Icons.Filled.Widgets, Icons.Outlined.Widgets, "nav_tools")
    )

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val activeProfile = (profileState as? UiState.Success)?.data
        ?: UserProfile(userId = currentUserId, displayName = initialDisplayName)
    val attemptsList = (quizAttemptsState as? UiState.Success)?.data ?: emptyList()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 700.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(modifier = Modifier.fillMaxHeight()) {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    if (profileState is UiState.Loading && activeProfile.displayName.isBlank()) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable(Routes.HOME) {
                                val nextLesson = viewModel.nextIncompleteLesson(activeProfile.completedLessonIds)
                                DashboardScreen(
                                    profile = activeProfile,
                                    quizAttempts = attemptsList,
                                    nextLesson = nextLesson,
                                    totalLessons = viewModel.totalLessonsCount(),
                                    totalProjects = viewModel.totalProjectsCount(),
                                    darkTheme = darkTheme,
                                    isGuest = isGuest,
                                    onRequestSignIn = onRequestSignIn,
                                    onToggleTheme = onToggleTheme,
                                    onContinueLesson = { id -> navController.navigate(Routes.lessonDetail(id)) },
                                    onOpenCourses = { navigateTopTab(Routes.COURSES) },
                                    onOpenProjects = { navigateTopTab(Routes.PROJECTS) },
                                    onOpenMentor = { navigateTopTab(Routes.MENTOR) },
                                    onOpen3DViewer = { navController.navigate(Routes.viewer3D(CadModelType.SPUR_GEAR)) },
                                    onOpenQuiz = { navController.navigate(Routes.QUIZ) },
                                    onOpenDictionary = { navController.navigate(Routes.DICTIONARY) },
                                    onOpenLibrary = { navController.navigate(Routes.LIBRARY) },
                                    onOpenSettings = { navController.navigate(Routes.SETTINGS) }
                                )
                            }

                            composable(Routes.COURSES) {
                                CoursesScreen(
                                    profile = activeProfile,
                                    onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) }
                                )
                            }

                            composable(
                                route = Routes.LESSON_DETAIL,
                                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                            ) { entry ->
                                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                                LessonDetailScreen(
                                    lessonId = lessonId,
                                    profile = activeProfile,
                                    onBack = { navController.popBackStack() },
                                    onCompleteLesson = viewModel::completeLesson,
                                    onToggleBookmark = viewModel::toggleBookmark,
                                    onAskMentor = { prefill ->
                                        viewModel.setMentorPrefill(prefill)
                                        navigateTopTab(Routes.MENTOR)
                                    }
                                )
                            }

                            composable(Routes.PROJECTS) {
                                ProjectsScreen(
                                    profile = activeProfile,
                                    onOpenProject = { id -> navController.navigate(Routes.projectDetail(id)) },
                                    onOpen3DViewer = { navController.navigate(Routes.viewer3D(CadModelType.SPUR_GEAR)) }
                                )
                            }

                            composable(
                                route = Routes.PROJECT_DETAIL,
                                arguments = listOf(navArgument("projectId") { type = NavType.StringType })
                            ) { entry ->
                                val projectId = entry.arguments?.getString("projectId").orEmpty()
                                ProjectDetailScreen(
                                    projectId = projectId,
                                    profile = activeProfile,
                                    onBack = { navController.popBackStack() },
                                    onCompleteProject = viewModel::completeProject,
                                    onOpen3DModel = { model -> navController.navigate(Routes.viewer3D(model)) },
                                    onAskMentor = { prefill ->
                                        viewModel.setMentorPrefill(prefill)
                                        navigateTopTab(Routes.MENTOR)
                                    }
                                )
                            }

                            composable(
                                route = Routes.VIEWER_3D,
                                arguments = listOf(navArgument("modelName") { type = NavType.StringType })
                            ) { entry ->
                                val modelName = entry.arguments?.getString("modelName").orEmpty()
                                val modelType = CadModelType.entries.firstOrNull { it.name == modelName }
                                    ?: CadModelType.SPUR_GEAR
                                Cad3DViewerScreen(
                                    initialModel = modelType,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(Routes.MENTOR) {
                                MentorScreen(
                                    chatState = mentorChatState,
                                    notesState = mentorNotesState,
                                    swVersion = activeProfile.targetSwVersion,
                                    onSendMessage = viewModel::sendMentorMessage,
                                    onAttachBitmap = viewModel::attachBitmap,
                                    onClearBitmap = viewModel::clearAttachedBitmap,
                                    onConsumePrefill = viewModel::consumeMentorPrefill,
                                    onSaveNote = viewModel::saveMentorNote,
                                    onDeleteNote = viewModel::deleteMentorNote,
                                    onClearError = viewModel::clearMentorError
                                )
                            }

                            composable(Routes.TOOLS) {
                                ToolsHubScreen(
                                    onOpenQuiz = { navController.navigate(Routes.QUIZ) },
                                    onOpenDictionary = { navController.navigate(Routes.DICTIONARY) },
                                    onOpenLibrary = { navController.navigate(Routes.LIBRARY) },
                                    onOpen3DViewer = { navController.navigate(Routes.viewer3D(CadModelType.SPUR_GEAR)) },
                                    onOpenSettings = { navController.navigate(Routes.SETTINGS) }
                                )
                            }

                            composable(Routes.QUIZ) {
                                QuizScreen(
                                    attemptsState = quizAttemptsState,
                                    onBack = { navController.popBackStack() },
                                    onRecordAttempt = viewModel::recordQuizAttempt
                                )
                            }

                            composable(Routes.DICTIONARY) {
                                DictionaryScreen(onBack = { navController.popBackStack() })
                            }

                            composable(Routes.LIBRARY) {
                                LibraryScreen(onBack = { navController.popBackStack() })
                            }

                            composable(Routes.SETTINGS) {
                                SettingsProgressScreen(
                                    profile = activeProfile,
                                    attemptsState = quizAttemptsState,
                                    darkTheme = darkTheme,
                                    isGuest = isGuest,
                                    onToggleTheme = onToggleTheme,
                                    onSelectSwVersion = viewModel::updateSwVersion,
                                    onSignOut = {
                                        if (isGuest) {
                                            onRequestSignIn()
                                        } else {
                                            signOut(credentialManager, scope)
                                        }
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
