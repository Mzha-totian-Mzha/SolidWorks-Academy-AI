package com.example.ui.screens

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.CurriculumLessons
import com.example.data.curriculum.CurriculumProjectsAndLibrary
import com.example.data.model.QuizAttempt
import com.example.data.model.UserProfile
import com.example.ui.viewmodel.UiState

@Composable
fun LibraryScreen(onBack: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                    }
                    Column {
                        Text("کتابخانه مهندسی و جداول فنی", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "استانداردهای ISO، تلرانس‌ها، ورق‌کاری و ماتریس فرمت‌های CAD",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            items(CurriculumProjectsAndLibrary.engineeringTables, key = { it.id }) { table ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(table.titleFa, style = MaterialTheme.typography.titleMedium)
                        Text(table.titleEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        Text(table.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))

                        // Table Header
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            ) {
                                table.columns.forEach { col ->
                                    Text(
                                        text = col,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        // Rows
                        table.rows.forEachIndexed { idx, row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 5.dp)
                            ) {
                                row.forEach { cell ->
                                    Text(
                                        text = cell,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                            if (idx < table.rows.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsProgressScreen(
    profile: UserProfile,
    attemptsState: UiState<List<QuizAttempt>>,
    darkTheme: Boolean,
    isGuest: Boolean = false,
    onToggleTheme: () -> Unit,
    onSelectSwVersion: (String) -> Unit,
    onSignOut: () -> Unit,
    onBack: () -> Unit
) {
    val versions = listOf("2020", "2021", "2022", "2023", "2024", "2025")
    val attempts = (attemptsState as? UiState.Success)?.data ?: emptyList()
    val avgScore = if (attempts.isEmpty()) 0 else attempts.map { it.score.toInt() }.average().toInt()
    val allWeakTopics = attempts.flatMap { it.weakTopics }.groupingBy { it }.eachCount()
        .entries.sortedByDescending { it.value }.take(4).map { it.key }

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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                    }
                    Text("پرونده پیشرفت و تنظیمات", style = MaterialTheme.typography.titleLarge)
                }
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(profile.displayName.ifBlank { "مهندس طراح" }, style = MaterialTheme.typography.titleLarge)
                        Text("امتیاز کل: ${profile.xp} XP", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "درس‌های تکمیل‌شده: ${profile.completedLessonIds.size} از ${CurriculumLessons.lessons.size}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "پروژه‌های انجام‌شده: ${profile.completedProjectIds.size} از ${CurriculumProjectsAndLibrary.projects.size}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "تعداد آزمون‌ها: ${attempts.size}  |  میانگین نمره: ${if (attempts.isEmpty()) "—" else "$avgScore٪"}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        if (allWeakTopics.isNotEmpty()) {
                            Text(
                                text = "مباحث نیازمند تمرین بیشتر: ${allWeakTopics.joinToString("، ")}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("نسخه SolidWorks مورد استفاده شما", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "مربی هوشمند راهنمایی‌ها را مطابق رابط کاربری و امکانات این نسخه تنظیم می‌کند.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            versions.forEach { ver ->
                                FilterChip(
                                    selected = profile.targetSwVersion == ver,
                                    onClick = { onSelectSwVersion(ver) },
                                    label = { Text("SW $ver") }
                                )
                            }
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("پوسته تاریک مهندسی (Dark Mode)", style = MaterialTheme.typography.titleSmall)
                                Text("نمایش با کنتراست شبانه", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(checked = darkTheme, onCheckedChange = { onToggleTheme() })
                        }
                    }
                }
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("نکته درباره اجرای SolidWorks و وضعیت آفلاین", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = "نرم‌افزار SolidWorks به دلیل پردازش سنگین و نیاز به ویندوز مستقیماً روی گوشی اجرا نمی‌شود؛ این اپلیکیشن نقش آکادمی، تمرین، شبیه‌ساز سه‌بعدی سبک و مربی هوشمند را دارد. محتوای دروس، جداول استاندارد و فرهنگ لغت به صورت آفلاین در دسترس‌اند و مربی هوشمند AI و همگام‌سازی ابری نیازمند اینترنت هستند.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (isGuest) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("وضعیت حساب: کاربر مهمان", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "پیشرفت و یادداشت‌ها موقتاً روی حافظه این دستگاه نگهداری می‌شوند. با اتصال به حساب Google، همه اطلاعات روی فضای ابری پشتیبان‌گیری شده و هیچ‌گاه از دست نمی‌رود.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onSignOut,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("sign_out_button"),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = if (isGuest) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(
                        imageVector = if (isGuest) Icons.Default.AccountCircle else Icons.AutoMirrored.Filled.Logout,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isGuest) "ورود به حساب گوگل و همگام‌سازی ابری" else stringResource(R.string.sign_out),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
