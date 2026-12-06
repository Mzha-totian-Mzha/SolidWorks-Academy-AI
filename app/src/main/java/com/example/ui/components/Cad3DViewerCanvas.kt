package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import com.example.data.model.CadModelType
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

enum class CadRenderMode(val labelFa: String) {
    SHADED("سایه‌دار (Shaded)"),
    WIREFRAME("سیمی (Wireframe)"),
    BLUEPRINT("نقشه (HLR)")
}

private data class Vec3(val x: Float, val y: Float, val z: Float)
private data class Face3D(
    val indices: List<Int>,
    val baseColor: Color,
    val partTag: Int = 0
)
private data class Mesh3D(
    val vertices: List<Vec3>,
    val faces: List<Face3D>
)

@Composable
fun Cad3DViewport(
    modelType: CadModelType,
    yawDeg: Float,
    pitchDeg: Float,
    zoom: Float,
    exploded: Boolean,
    renderMode: CadRenderMode,
    onRotateDelta: (dxDeg: Float, dyDeg: Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val mesh = buildMeshForModel(modelType, exploded)

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(
                when (renderMode) {
                    CadRenderMode.BLUEPRINT -> Brush.verticalGradient(
                        listOf(Color(0xFF0A192F), Color(0xFF0F294A))
                    )
                    else -> Brush.verticalGradient(
                        listOf(Color(0xFF101929), Color(0xFF18273F))
                    )
                }
            )
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    onRotateDelta(dragAmount.x * 0.45f, dragAmount.y * 0.45f)
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val scale = (minOf(w, h) * 0.28f) * zoom

        // Engineering CAD background grid
        val gridStep = 40f
        val gridColor = if (renderMode == CadRenderMode.BLUEPRINT) {
            Color(0x2838BDF8)
        } else {
            Color(0x1E94A3B8)
        }
        var gx = cx % gridStep
        while (gx < w) {
            drawLine(gridColor, Offset(gx, 0f), Offset(gx, h), strokeWidth = 1f)
            gx += gridStep
        }
        var gy = cy % gridStep
        while (gy < h) {
            drawLine(gridColor, Offset(0f, gy), Offset(w, gy), strokeWidth = 1f)
            gy += gridStep
        }

        // Origin triad indicator in bottom-left
        val radYaw = (yawDeg * PI / 180.0).toFloat()
        val radPitch = (pitchDeg * PI / 180.0).toFloat()

        fun rotatePoint(p: Vec3): Vec3 {
            val cyaw = cos(radYaw)
            val syaw = sin(radYaw)
            val x1 = p.x * cyaw - p.z * syaw
            val z1 = p.x * syaw + p.z * cyaw

            val cpitch = cos(radPitch)
            val spitch = sin(radPitch)
            val y2 = p.y * cpitch - z1 * spitch
            val z2 = p.y * spitch + z1 * cpitch
            return Vec3(x1, y2, z2)
        }

        fun project(p: Vec3): Offset {
            val camDist = 6.2f
            val factor = camDist / (camDist - p.z.coerceIn(-4f, 4.5f))
            return Offset(
                x = cx + p.x * scale * factor,
                y = cy - p.y * scale * factor
            )
        }

        // Draw origin axes triad at corner
        val triadCenter = Offset(56f, h - 52f)
        val axisLen = 28f
        val axX = rotatePoint(Vec3(1f, 0f, 0f))
        val axY = rotatePoint(Vec3(0f, 1f, 0f))
        val axZ = rotatePoint(Vec3(0f, 0f, 1f))
        drawLine(Color(0xFFEF4444), triadCenter, triadCenter + Offset(axX.x * axisLen, -axX.y * axisLen), strokeWidth = 3f)
        drawLine(Color(0xFF22C55E), triadCenter, triadCenter + Offset(axY.x * axisLen, -axY.y * axisLen), strokeWidth = 3f)
        drawLine(Color(0xFF38BDF8), triadCenter, triadCenter + Offset(axZ.x * axisLen, -axZ.y * axisLen), strokeWidth = 3f)

        val transformed = mesh.vertices.map(::rotatePoint)
        val lightDir = normalize(Vec3(0.45f, 0.72f, 0.85f))

        data class RenderableFace(
            val pts: List<Offset>,
            val avgZ: Float,
            val fillColor: Color,
            val edgeColor: Color
        )

        val renderFaces = mesh.faces.mapNotNull { face ->
            if (face.indices.size < 3) return@mapNotNull null
            val v0 = transformed[face.indices[0]]
            val v1 = transformed[face.indices[1]]
            val v2 = transformed[face.indices[2]]

            val normal = normalize(cross(sub(v1, v0), sub(v2, v0)))
            val avgZ = face.indices.map { transformed[it].z }.average().toFloat()
            val pts = face.indices.map { project(transformed[it]) }

            val ndotl = (normal.x * lightDir.x + normal.y * lightDir.y + normal.z * lightDir.z)
            val intensity = (0.34f + 0.66f * kotlin.math.abs(ndotl)).coerceIn(0.25f, 1.0f)

            val shaded = Color(
                red = (face.baseColor.red * intensity).coerceIn(0f, 1f),
                green = (face.baseColor.green * intensity).coerceIn(0f, 1f),
                blue = (face.baseColor.blue * intensity).coerceIn(0f, 1f),
                alpha = 1f
            )

            val edgeCol = when (renderMode) {
                CadRenderMode.WIREFRAME -> Color(0xFF38BDF8)
                CadRenderMode.BLUEPRINT -> Color(0xFFE0F2FE)
                CadRenderMode.SHADED -> Color(0xFF0F172A).copy(alpha = 0.55f)
            }

            RenderableFace(pts, avgZ, shaded, edgeCol)
        }.sortedBy { it.avgZ }

        renderFaces.forEach { rf ->
            val path = Path().apply {
                moveTo(rf.pts[0].x, rf.pts[0].y)
                for (i in 1 until rf.pts.size) {
                    lineTo(rf.pts[i].x, rf.pts[i].y)
                }
                close()
            }
            when (renderMode) {
                CadRenderMode.SHADED -> {
                    drawPath(path, color = rf.fillColor)
                    drawPath(path, color = rf.edgeColor, style = Stroke(width = 1.4f))
                }
                CadRenderMode.WIREFRAME -> {
                    drawPath(path, color = Color(0x1838BDF8))
                    drawPath(path, color = rf.edgeColor, style = Stroke(width = 1.8f))
                }
                CadRenderMode.BLUEPRINT -> {
                    drawPath(path, color = Color(0xFF0E2A47))
                    drawPath(path, color = rf.edgeColor, style = Stroke(width = 1.5f))
                }
            }
        }
    }
}

private fun sub(a: Vec3, b: Vec3) = Vec3(a.x - b.x, a.y - b.y, a.z - b.z)

private fun cross(a: Vec3, b: Vec3) = Vec3(
    a.y * b.z - a.z * b.y,
    a.z * b.x - a.x * b.z,
    a.x * b.y - a.y * b.x
)

private fun normalize(v: Vec3): Vec3 {
    val len = sqrt(v.x * v.x + v.y * v.y + v.z * v.z).coerceAtLeast(1e-5f)
    return Vec3(v.x / len, v.y / len, v.z / len)
}

private fun buildMeshForModel(type: CadModelType, exploded: Boolean): Mesh3D {
    return when (type) {
        CadModelType.SPUR_GEAR -> buildGearMesh(exploded)
        CadModelType.FLANGED_SHAFT -> buildFlangedShaftMesh(exploded)
        CadModelType.MACHINED_BLOCK -> buildMachinedBlockMesh(exploded)
        CadModelType.BALL_BEARING -> buildBallBearingMesh(exploded)
        CadModelType.HEX_BOLT -> buildHexBoltMesh(exploded)
    }
}

private fun MutableList<Vec3>.addCylinder(
    faces: MutableList<Face3D>,
    segments: Int,
    radius: Float,
    zStart: Float,
    zEnd: Float,
    color: Color
) {
    val startIdx = size
    for (i in 0 until segments) {
        val a = (2.0 * PI * i / segments).toFloat()
        add(Vec3(radius * cos(a), radius * sin(a), zStart))
        add(Vec3(radius * cos(a), radius * sin(a), zEnd))
    }
    val frontCenter = size
    add(Vec3(0f, 0f, zEnd))
    val backCenter = size
    add(Vec3(0f, 0f, zStart))

    for (i in 0 until segments) {
        val next = (i + 1) % segments
        val b0 = startIdx + i * 2
        val t0 = b0 + 1
        val b1 = startIdx + next * 2
        val t1 = b1 + 1
        faces.add(Face3D(listOf(b0, b1, t1, t0), color))
        faces.add(Face3D(listOf(frontCenter, t0, t1), color))
        faces.add(Face3D(listOf(backCenter, b1, b0), color))
    }
}

private fun MutableList<Vec3>.addBox(
    faces: MutableList<Face3D>,
    cx: Float,
    cy: Float,
    cz: Float,
    hx: Float,
    hy: Float,
    hz: Float,
    color: Color
) {
    val base = size
    val corners = listOf(
        Vec3(cx - hx, cy - hy, cz - hz),
        Vec3(cx + hx, cy - hy, cz - hz),
        Vec3(cx + hx, cy + hy, cz - hz),
        Vec3(cx - hx, cy + hy, cz - hz),
        Vec3(cx - hx, cy - hy, cz + hz),
        Vec3(cx + hx, cy - hy, cz + hz),
        Vec3(cx + hx, cy + hy, cz + hz),
        Vec3(cx - hx, cy + hy, cz + hz)
    )
    addAll(corners)
    val boxFaces = listOf(
        listOf(0, 1, 2, 3),
        listOf(4, 5, 6, 7),
        listOf(0, 1, 5, 4),
        listOf(2, 3, 7, 6),
        listOf(1, 2, 6, 5),
        listOf(3, 0, 4, 7)
    )
    boxFaces.forEach { f ->
        faces.add(Face3D(f.map { base + it }, color))
    }
}

private fun buildGearMesh(exploded: Boolean): Mesh3D {
    val verts = mutableListOf<Vec3>()
    val faces = mutableListOf<Face3D>()
    val teeth = 16
    val steps = teeth * 4
    val rRoot = 0.92f
    val rTip = 1.18f
    val halfThick = 0.24f

    val gearColor = Color(0xFF3B82F6)
    val hubColor = Color(0xFF94A3B8)
    val zShift = if (exploded) 0.45f else 0f

    // Gear toothed ring
    val ringStart = verts.size
    for (i in 0 until steps) {
        val angle = (2.0 * PI * i / steps).toFloat()
        val phase = i % 4
        val r = if (phase == 1 || phase == 2) rTip else rRoot
        verts.add(Vec3(r * cos(angle), r * sin(angle), -halfThick))
        verts.add(Vec3(r * cos(angle), r * sin(angle), halfThick))
    }
    val fCenter = verts.size
    verts.add(Vec3(0f, 0f, halfThick))
    val bCenter = verts.size
    verts.add(Vec3(0f, 0f, -halfThick))

    for (i in 0 until steps) {
        val next = (i + 1) % steps
        val b0 = ringStart + i * 2
        val t0 = b0 + 1
        val b1 = ringStart + next * 2
        val t1 = b1 + 1
        faces.add(Face3D(listOf(b0, b1, t1, t0), gearColor))
        faces.add(Face3D(listOf(fCenter, t0, t1), gearColor))
        faces.add(Face3D(listOf(bCenter, b1, b0), gearColor))
    }

    // Central hub + shaft boss (separates on explode)
    verts.addCylinder(faces, 18, 0.42f, -0.45f + zShift, 0.45f + zShift, hubColor)
    return Mesh3D(verts, faces)
}

private fun buildFlangedShaftMesh(exploded: Boolean): Mesh3D {
    val verts = mutableListOf<Vec3>()
    val faces = mutableListOf<Face3D>()
    val offset = if (exploded) 0.35f else 0f

    val steel = Color(0xFFCBD5E1)
    val cobalt = Color(0xFF2563EB)
    val cyan = Color(0xFF0891B2)

    verts.addCylinder(faces, 18, 0.34f, -1.25f - offset, -0.45f - offset, steel)
    verts.addCylinder(faces, 20, 0.95f, -0.45f, -0.15f, cobalt)
    verts.addCylinder(faces, 18, 0.48f, -0.15f + offset, 0.65f + offset, steel)
    verts.addCylinder(faces, 18, 0.30f, 0.65f + offset * 1.6f, 1.30f + offset * 1.6f, cyan)
    return Mesh3D(verts, faces)
}

private fun buildMachinedBlockMesh(exploded: Boolean): Mesh3D {
    val verts = mutableListOf<Vec3>()
    val faces = mutableListOf<Face3D>()
    val sep = if (exploded) 0.42f else 0f

    val bodyColor = Color(0xFF1D4ED8)
    val jawColor = Color(0xFF64748B)
    val pinColor = Color(0xFFF59E0B)

    // Base L-block
    verts.addBox(faces, 0f, -0.42f, 0f, 1.05f, 0.25f, 0.72f, bodyColor)
    verts.addBox(faces, -0.68f, 0.15f, 0f, 0.32f, 0.55f, 0.72f, bodyColor)
    // Movable jaw
    verts.addBox(faces, 0.45f + sep, 0.15f, 0f, 0.28f, 0.50f, 0.68f, jawColor)
    // Rib & power screw
    verts.addCylinder(faces, 14, 0.16f, -0.8f, 0.8f + sep, pinColor)
    return Mesh3D(verts, faces)
}

private fun buildBallBearingMesh(exploded: Boolean): Mesh3D {
    val verts = mutableListOf<Vec3>()
    val faces = mutableListOf<Face3D>()
    val sep = if (exploded) 0.48f else 0f

    val outerColor = Color(0xFF38BDF8)
    val innerColor = Color(0xFF1E40AF)
    val ballColor = Color(0xFFE2E8F0)

    // Outer Ring (simplified polygonal ring blocks)
    verts.addCylinder(faces, 24, 1.15f, -0.32f - sep, 0.32f - sep, outerColor)
    // Inner Ring
    verts.addCylinder(faces, 20, 0.58f, -0.32f + sep, 0.32f + sep, innerColor)
    // 8 steel balls around pitch circle
    val ballCount = 8
    for (i in 0 until ballCount) {
        val a = (2.0 * PI * i / ballCount).toFloat()
        val bx = 0.86f * cos(a)
        val by = 0.86f * sin(a)
        verts.addBox(faces, bx, by, 0f, 0.14f, 0.14f, 0.14f, ballColor)
    }
    return Mesh3D(verts, faces)
}

private fun buildHexBoltMesh(exploded: Boolean): Mesh3D {
    val verts = mutableListOf<Vec3>()
    val faces = mutableListOf<Face3D>()
    val sep = if (exploded) 0.52f else 0f

    val boltColor = Color(0xFF94A3B8)
    val nutColor = Color(0xFF2563EB)

    // Hex head (6 segments)
    verts.addCylinder(faces, 6, 0.72f, 0.55f, 1.05f, boltColor)
    // Shank
    verts.addCylinder(faces, 16, 0.36f, -1.05f, 0.55f, boltColor)
    // Mating hex nut
    verts.addCylinder(faces, 6, 0.70f, -0.82f - sep, -0.35f - sep, nutColor)
    return Mesh3D(verts, faces)
}
