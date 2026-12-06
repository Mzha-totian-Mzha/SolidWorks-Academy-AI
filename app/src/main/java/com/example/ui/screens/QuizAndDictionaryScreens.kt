package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumProjectsAndLibrary
import com.example.data.curriculum.CurriculumQuizzes
import com.example.data.model.QuizAttempt
import com.example.data.model.QuizCategory
import com.example.data.model.QuizQuestion
import com.example.ui.theme.CadError
import com.example.ui.theme.CadSuccess
import com.example.ui.theme.CadWarning
import com.example.ui.viewmodel.UiState
import kotlinx.coroutines.delay

@Composable
fun ToolsHubScreen(
    onOpenQuiz: () -> Unit,
    onOpenDictionary: () -> Unit,
    onOpenLibrary: () -> Unit,
    onOpen3DViewer: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 700.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("جعبه ابزار مهندسی و ارزیابی", style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "آزمون‌های زمان‌دار، فرهنگ لغت دوزبانه، جداول استاندارد و نمایشگر 3D",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item {
                ToolHubCard(
                    title = "آزمون و تمرین تخصصی",
                    subtitle = "آزمون طبقه‌بندی‌شده، حالت زمان‌دار CSWA، تحلیل نقاط ضعف و ثبت نمره",
                    icon = Icons.Default.Quiz,
                    tint = MaterialTheme.colorScheme.primary,
                    tag = "hub_quiz",
                    onClick = onOpenQuiz
                )
            }
            item {
                ToolHubCard(
                    title = "فرهنگ لغت تخصصی CAD",
                    subtitle = "نام انگلیسی، معادل فارسی، تلفظ، میانبرها و کاربرد هر ابزار SolidWorks",
                    icon = Icons.AutoMirrored.Filled.MenuBook,
                    tint = MaterialTheme.colorScheme.secondary,
                    tag = "hub_dictionary",
                    onClick = onOpenDictionary
                )
            }
            item {
                ToolHubCard(
                    title = "کتابخانه مهندسی و جدول‌های فنی",
                    subtitle = "استاندارد رزوه ISO، بلبرینگ 6200، K-Factor ورق‌کاری، GD&T و فرمت‌ها",
                    icon = Icons.Default.TableChart,
                    tint = MaterialTheme.colorScheme.tertiary,
                    tag = "hub_library",
                    onClick = onOpenLibrary
                )
            }
            item {
                ToolHubCard(
                    title = "نمایشگر سه‌بعدی تعاملی (3D Viewport)",
                    subtitle = "چرخش لمسی چرخ‌دنده، شفت، بلبرینگ و پیچ همراه با نمای انفجاری",
                    icon = Icons.Default.ViewInAr,
                    tint = CadSuccess,
                    tag = "hub_3d",
                    onClick = onOpen3DViewer
                )
            }
            item {
                ToolHubCard(
                    title = "پیشرفت آموزشی و تنظیمات",
                    subtitle = "کارنامه، انتخاب نسخه SolidWorks، تم روشن/تاریک و مدیریت حساب Google",
                    icon = Icons.Default.Settings,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    tag = "hub_settings",
                    onClick = onOpenSettings
                )
            }
        }
    }
}

@Composable
private fun ToolHubCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    tag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag(tag),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = tint.copy(alpha = 0.14f),
                shape = CircleShape,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = tint, modifier = Modifier.size(24.dp))
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun QuizScreen(
    attemptsState: UiState<List<QuizAttempt>>,
    onBack: () -> Unit,
    onRecordAttempt: (
        categoryId: String,
        categoryTitle: String,
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
        timedMode: Boolean,
        durationSeconds: Int,
        weakTopics: List<String>
    ) -> Unit
) {
    var activeCategory by remember { mutableStateOf<QuizCategory?>(null) }
    var timedMode by remember { mutableStateOf(true) }
    var quizQuestions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOpt by remember { mutableIntStateOf(-1) }
    var answerRevealed by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }
    val weakTopics = remember { mutableStateListOf<String>() }
    var remainingSeconds by remember { mutableIntStateOf(0) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    fun startQuiz(cat: QuizCategory) {
        activeCategory = cat
        quizQuestions = CurriculumQuizzes.questionsForCategory(cat.id)
        currentIndex = 0
        selectedOpt = -1
        answerRevealed = false
        correctCount = 0
        weakTopics.clear()
        remainingSeconds = cat.timeLimitSeconds
        elapsedSeconds = 0
        finished = false
    }

    LaunchedEffect(activeCategory, finished, timedMode) {
        val cat = activeCategory
        if (cat != null && !finished && timedMode) {
            while (remainingSeconds > 0 && !finished) {
                delay(1000L)
                remainingSeconds--
                elapsedSeconds++
            }
            if (remainingSeconds <= 0 && !finished && quizQuestions.isNotEmpty()) {
                finished = true
                val pct = ((correctCount.toFloat() / quizQuestions.size) * 100).toInt()
                onRecordAttempt(cat.id, cat.titleFa, pct, correctCount, quizQuestions.size, true, elapsedSeconds, weakTopics.toList())
            }
        } else if (cat != null && !finished) {
            while (!finished) {
                delay(1000L)
                elapsedSeconds++
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 700.dp)
                .align(Alignment.TopCenter)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {
                    if (activeCategory != null) {
                        activeCategory = null
                    } else {
                        onBack()
                    }
                }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                }
                Text(
                    text = activeCategory?.titleFa ?: "آزمون و ارزیابی SolidWorks",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            val cat = activeCategory
            if (cat == null) {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Timer, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("حالت آزمون زمان‌دار", style = MaterialTheme.typography.titleSmall)
                                }
                                Switch(checked = timedMode, onCheckedChange = { timedMode = it })
                            }
                        }
                    }

                    items(CurriculumQuizzes.categories, key = { it.id }) { category ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { startQuiz(category) }
                                .testTag("quiz_cat_${category.id}"),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(category.titleFa, style = MaterialTheme.typography.titleMedium)
                                Text(category.titleEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                Text(category.descriptionFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }

                    item {
                        Text("تاریخچه آزمون‌های اخیر", style = MaterialTheme.typography.titleMedium)
                    }

                    when (attemptsState) {
                        is UiState.Loading -> item { Text("در حال بارگذاری...") }
                        is UiState.Error -> item { Text(attemptsState.message, color = MaterialTheme.colorScheme.error) }
                        is UiState.Success -> {
                            if (attemptsState.data.isEmpty()) {
                                item {
                                    Text(
                                        "هنوز آزمونی ثبت نشده است. اولین آزمون خود را آغاز کنید!",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                items(attemptsState.data.take(6), key = { it.id }) { attempt ->
                                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(attempt.categoryTitle, style = MaterialTheme.typography.titleSmall)
                                                if (attempt.weakTopics.isNotEmpty()) {
                                                    Text(
                                                        text = "نیاز به مرور: ${attempt.weakTopics.joinToString("، ")}",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = CadWarning
                                                    )
                                                }
                                            }
                                            Text(
                                                text = "${attempt.score}٪",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = if (attempt.score >= 70) CadSuccess else CadWarning,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (finished) {
                val pct = if (quizQuestions.isEmpty()) 0 else ((correctCount.toFloat() / quizQuestions.size) * 100).toInt()
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("نتیجه نهایی آزمون", style = MaterialTheme.typography.headlineSmall)
                        Text(
                            text = "نمره شما: $pct٪ ($correctCount از ${quizQuestions.size} پاسخ صحیح)",
                            style = MaterialTheme.typography.titleLarge,
                            color = if (pct >= 70) CadSuccess else CadWarning
                        )
                        Text("زمان صرف‌شده: $elapsedSeconds ثانیه", style = MaterialTheme.typography.bodySmall)
                        if (weakTopics.isNotEmpty()) {
                            Surface(
                                color = CadWarning.copy(alpha = 0.14f),
                                shape = MaterialTheme.shapes.small,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "نقاط ضعف پیشنهادی برای مرور:\n• ${weakTopics.distinct().joinToString("\n• ")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        } else {
                            Text("عالی! بدون هیچ نقطه ضعفی تمام سوالات را صحیح پاسخ دادید.", color = CadSuccess)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(onClick = { startQuiz(cat) }, modifier = Modifier.weight(1f)) {
                                Text("آزمون مجدد")
                            }
                            OutlinedButton(onClick = { activeCategory = null }, modifier = Modifier.weight(1f)) {
                                Text("فهرست آزمون‌ها")
                            }
                        }
                    }
                }
            } else if (quizQuestions.isNotEmpty()) {
                val q = quizQuestions[currentIndex]
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("سؤال ${currentIndex + 1} از ${quizQuestions.size}", style = MaterialTheme.typography.titleSmall)
                        if (timedMode) {
                            val mins = remainingSeconds / 60
                            val secs = remainingSeconds % 60
                            Surface(
                                color = if (remainingSeconds < 30) CadError.copy(alpha = 0.15f) else MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "%02d:%02d".format(mins, secs),
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / quizQuestions.size },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    text = q.topicTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(q.questionFa, style = MaterialTheme.typography.titleMedium)

                            q.options.forEachIndexed { idx, opt ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(MaterialTheme.shapes.small)
                                        .clickable(enabled = !answerRevealed) { selectedOpt = idx }
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = selectedOpt == idx,
                                        onClick = { if (!answerRevealed) selectedOpt = idx }
                                    )
                                    Text(opt, style = MaterialTheme.typography.bodyMedium)
                                }
                            }

                            if (answerRevealed) {
                                val right = selectedOpt == q.correctIndex
                                Surface(
                                    color = (if (right) CadSuccess else CadError).copy(alpha = 0.12f),
                                    shape = MaterialTheme.shapes.small,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = (if (right) "صحیح! " else "پاسخ صحیح گزینه ${q.correctIndex + 1} است. ") + q.explanationFa,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (!answerRevealed) {
                        Button(
                            onClick = {
                                if (selectedOpt >= 0) {
                                    answerRevealed = true
                                    if (selectedOpt == q.correctIndex) {
                                        correctCount++
                                    } else {
                                        weakTopics.add(q.topicTag)
                                    }
                                }
                            },
                            enabled = selectedOpt >= 0,
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("ثبت و بررسی پاسخ")
                        }
                    } else {
                        Button(
                            onClick = {
                                if (currentIndex + 1 < quizQuestions.size) {
                                    currentIndex++
                                    selectedOpt = -1
                                    answerRevealed = false
                                } else {
                                    finished = true
                                    val pct = ((correctCount.toFloat() / quizQuestions.size) * 100).toInt()
                                    onRecordAttempt(
                                        cat.id,
                                        cat.titleFa,
                                        pct,
                                        correctCount,
                                        quizQuestions.size,
                                        timedMode,
                                        elapsedSeconds,
                                        weakTopics.distinct()
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text(if (currentIndex + 1 < quizQuestions.size) "سؤال بعدی" else "مشاهده نتیجه نهایی")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DictionaryScreen(onBack: () -> Unit) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        val q = query.trim().lowercase()
        CurriculumProjectsAndLibrary.glossaryTerms.filter {
            q.isEmpty() || it.termEn.lowercase().contains(q) || it.termFa.lowercase().contains(q) || it.category.lowercase().contains(q)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 700.dp)
                .align(Alignment.TopCenter)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                }
                Text("فرهنگ لغت تخصصی SolidWorks", style = MaterialTheme.typography.titleLarge)
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("جست‌وجوی اصطلاح انگلیسی یا فارسی (مثلاً Fillet, Mate)...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().testTag("dictionary_search_input")
            )
            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filtered, key = { it.id }) { term ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(term.termEn, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                if (term.shortcut != null && term.shortcut != "—") {
                                    Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            text = term.shortcut,
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "${term.termFa}  (تلفظ: ${term.pronunciationFa})",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(term.usage, style = MaterialTheme.typography.bodySmall)
                            Text(
                                text = "مثال کاربردی: ${term.example}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
