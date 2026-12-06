package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.CurriculumProjectsAndLibrary
import com.example.data.model.CadModelType
import com.example.data.model.PracticalProject
import com.example.data.model.UserProfile
import com.example.ui.components.Cad3DViewport
import com.example.ui.components.CadRenderMode
import com.example.ui.theme.CadSuccess

@Composable
fun ProjectsScreen(
    profile: UserProfile,
    onOpenProject: (String) -> Unit,
    onOpen3DViewer: () -> Unit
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("پروژه‌های عملی مهندسی", style = MaterialTheme.typography.headlineMedium)
                        Text(
                            text = "پیچ و مهره تا گیربکس صنعتی همراه با مراحل، نقشه و نمایشگر سه‌بعدی",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OutlinedButton(
                        onClick = onOpen3DViewer,
                        modifier = Modifier.testTag("projects_open_3d_button")
                    ) {
                        Icon(Icons.Default.ViewInAr, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("نمای 3D")
                    }
                }
            }

            items(CurriculumProjectsAndLibrary.projects, key = { it.id }) { project ->
                val done = project.id in profile.completedProjectIds
                ProjectCard(
                    project = project,
                    completed = done,
                    onClick = { onOpenProject(project.id) }
                )
            }
        }
    }
}

@Composable
private fun ProjectCard(
    project: PracticalProject,
    completed: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("project_card_${project.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            if (project.useGearboxCover) {
                Image(
                    painter = painterResource(id = R.drawable.img_project_gearbox_1796576003699),
                    contentDescription = project.titleFa,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                )
            } else if (project.useBlueprintPreview) {
                Image(
                    painter = painterResource(id = R.drawable.img_drawing_blueprint_1796576004067),
                    contentDescription = project.titleFa,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp)
                )
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "${project.difficulty} • ${project.estimatedMinutes} دقیقه",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    if (completed) {
                        Icon(Icons.Default.CheckCircle, contentDescription = "انجام شده", tint = CadSuccess)
                    } else {
                        Text(
                            text = "+${project.xpReward} XP",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Text(text = project.titleFa, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = project.titleEn,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    project.targetFormats.take(4).forEach { fmt ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(5.dp)
                        ) {
                            Text(
                                text = fmt,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectDetailScreen(
    projectId: String,
    profile: UserProfile,
    onBack: () -> Unit,
    onCompleteProject: (PracticalProject) -> Unit,
    onOpen3DModel: (CadModelType) -> Unit,
    onAskMentor: (String) -> Unit
) {
    val project = remember(projectId) {
        CurriculumProjectsAndLibrary.projects.firstOrNull { it.id == projectId }
            ?: CurriculumProjectsAndLibrary.projects.first()
    }
    val completed = project.id in profile.completedProjectIds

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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("project_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(project.titleFa, style = MaterialTheme.typography.titleLarge)
                        Text(project.titleEn, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val previewDrawable = when {
                            project.useGearboxCover -> R.drawable.img_project_gearbox_1796576003699
                            project.useBlueprintPreview -> R.drawable.img_drawing_blueprint_1796576004067
                            else -> R.drawable.img_hero_cad_1796576004697
                        }
                        Image(
                            painter = painterResource(id = previewDrawable),
                            contentDescription = project.titleFa,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(165.dp)
                                .clip(MaterialTheme.shapes.medium)
                        )
                        Text(project.description, style = MaterialTheme.typography.bodyMedium)

                        Button(
                            onClick = { onOpen3DModel(project.modelType) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("open_project_3d_button")
                        ) {
                            Icon(Icons.Default.ViewInAr, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("باز کردن مدل در نمایشگر سه‌بعدی تعاملی")
                        }
                    }
                }
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("ابزارهای کلیدی SolidWorks", style = MaterialTheme.typography.titleMedium)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            project.toolsUsed.forEach { tool ->
                                AssistChip(onClick = {}, label = { Text(tool, style = MaterialTheme.typography.labelSmall) })
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("مراحل ساخت پروژه", style = MaterialTheme.typography.titleMedium)
                        project.designSteps.forEachIndexed { idx, step ->
                            Text("${idx + 1}. $step", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("مشخصات نقشه ساخت و فرمت‌های خروجی", style = MaterialTheme.typography.titleMedium)
                        project.drawingSpecs.forEach { spec ->
                            Text("• $spec", style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            project.targetFormats.forEach { fmt ->
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = fmt,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onCompleteProject(project) },
                        enabled = !completed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("complete_project_button")
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (completed) "این پروژه در پرونده شما ثبت شده است" else "تکمیل و ثبت پروژه (+${project.xpReward} XP)")
                    }
                    OutlinedButton(
                        onClick = {
                            onAskMentor("برای ساخت پروژه «${project.titleFa} (${project.titleEn})» در SolidWorks، ترتیب دقیق درخت طراحی و نکات مونتاژ را بگو.")
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("راهنمایی هوشمند از مربی AI")
                    }
                }
            }
        }
    }
}

@Composable
fun Cad3DViewerScreen(
    initialModel: CadModelType = CadModelType.SPUR_GEAR,
    onBack: (() -> Unit)? = null
) {
    var selectedModel by remember(initialModel) { mutableStateOf(initialModel) }
    var yawDeg by remember { mutableFloatStateOf(35f) }
    var pitchDeg by remember { mutableFloatStateOf(26f) }
    var zoom by remember { mutableFloatStateOf(1.1f) }
    var exploded by remember { mutableStateOf(false) }
    var renderMode by remember { mutableStateOf(CadRenderMode.SHADED) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "بازگشت")
                        }
                    }
                    Column {
                        Text("نمایشگر سه‌بعدی تعاملی CAD", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "${selectedModel.titleFa} • ${selectedModel.titleEn}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                IconButton(
                    onClick = {
                        yawDeg = 35f
                        pitchDeg = 26f
                        zoom = 1.1f
                    },
                    modifier = Modifier.testTag("viewer_reset_button")
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "بازنشانی نمای ایزومتریک")
                }
            }

            // Model Selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CadModelType.entries.forEach { model ->
                    FilterChip(
                        selected = selectedModel == model,
                        onClick = { selectedModel = model },
                        label = { Text(model.titleFa) }
                    )
                }
            }

            // Interactive 3D Viewport
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Cad3DViewport(
                        modelType = selectedModel,
                        yawDeg = yawDeg,
                        pitchDeg = pitchDeg,
                        zoom = zoom,
                        exploded = exploded,
                        renderMode = renderMode,
                        onRotateDelta = { dx, dy ->
                            yawDeg = (yawDeg + dx) % 360f
                            pitchDeg = (pitchDeg + dy).coerceIn(-89f, 89f)
                        }
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "${selectedModel.fileTag} • برای چرخش لمس کنید و بکشید",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            // Preset Views + Render Mode + Exploded Switch
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                AssistChip(onClick = { yawDeg = 35f; pitchDeg = 26f }, label = { Text("Isometric") })
                AssistChip(onClick = { yawDeg = 0f; pitchDeg = 0f }, label = { Text("Front") })
                AssistChip(onClick = { yawDeg = 0f; pitchDeg = 89f }, label = { Text("Top") })
                AssistChip(onClick = { yawDeg = 90f; pitchDeg = 0f }, label = { Text("Right") })
                CadRenderMode.entries.forEach { mode ->
                    FilterChip(
                        selected = renderMode == mode,
                        onClick = { renderMode = mode },
                        label = { Text(mode.labelFa) }
                    )
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Layers, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("نمای انفجاری (Exploded View)", style = MaterialTheme.typography.titleSmall)
                        }
                        Switch(
                            checked = exploded,
                            onCheckedChange = { exploded = it },
                            modifier = Modifier.testTag("viewer_exploded_switch")
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("بزرگ‌نمایی", style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.width(10.dp))
                        Slider(
                            value = zoom,
                            onValueChange = { zoom = it },
                            valueRange = 0.65f..2.1f,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
