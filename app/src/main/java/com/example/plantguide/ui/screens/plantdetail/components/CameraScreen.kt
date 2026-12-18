package com.example.plantguide.ui.screens.plantdetail.components

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.Settings
import android.util.Log
import android.util.Size
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.resolutionselector.AspectRatioStrategy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.plantguide.R
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.PlantGuideTheme
import com.example.plantguide.ui.theme.TextDark
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private val CamCream = Color(0xFFF7F4EC)
private val CamTip = Color(0xFFDDE5DA)
private val CamChipGreen = Color(0xFFD6E6D3)
private val CamShutter = Color(0xFF4A6350)
private enum class CaptureMode(
    val label: String,
    val zoom: Float,
    val frameFraction: Float,
    val hint: String
) {
    GENERAL(
        "Genel", 1f, 0.64f,
        "Bitkinin tamamını ve saksı üstünü çerçeve içinde tut; doğrudan gölge düşmemesine dikkat et."
    ),
    LEAF(
        "Yakın Yaprak", 2f, 0.5f,
        "Yaprağı çerçeveye doldur; leke, delik veya renk değişimi net görünsün."
    ),
    BUD(
        "Tomurcuk", 3f, 0.38f,
        "Tomurcuğu ortaya al ve telefonu sabit tut; netleme için dokunup bekle."
    )
}

@Composable
fun CameraScreen(
    plantName: String? = null,
    onClose: () -> Unit = {},
    onPhotoTaken: (File) -> Unit = {},
    onImagePicked: (Uri) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()

    // ---------- İZİN ----------
    var hasPermission by remember { mutableStateOf(context.hasCameraPermission()) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> hasPermission = granted }

    LaunchedEffect(Unit) {
        if (!hasPermission) permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    // Ayarlardan izin verip dönünce tekrar kontrol et
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                hasPermission = context.hasCameraPermission()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // ---------- KAMERA ----------

    var selectedMode by rememberSaveable { mutableStateOf(CaptureMode.GENERAL) }

    val controller = remember {
        LifecycleCameraController(context).apply {
            imageCaptureMode = ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY
            imageCaptureResolutionSelector = ResolutionSelector.Builder()
                .setAspectRatioStrategy(AspectRatioStrategy.RATIO_4_3_FALLBACK_AUTO_STRATEGY)
                .setResolutionStrategy(
                    ResolutionStrategy(
                        Size(1600, 1200),
                        ResolutionStrategy.FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER
                    )
                )
                .build()
        }
    }

    val zoomState by controller.zoomState.observeAsState()

    LaunchedEffect(selectedMode, zoomState != null) {
        val zs = zoomState ?: return@LaunchedEffect
        controller.setZoomRatio(
            selectedMode.zoom.coerceIn(zs.minZoomRatio, zs.maxZoomRatio)
        )
    }

    DisposableEffect(hasPermission, lifecycleOwner) {
        if (hasPermission) controller.bindToLifecycle(lifecycleOwner)
        onDispose { controller.unbind() }
    }

    // ---------- DURUMLAR ----------
    var torchOn by remember { mutableStateOf(false) }
    var isCapturing by remember { mutableStateOf(false) }
    var thumb by remember { mutableStateOf<ImageBitmap?>(null) }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch { thumb = loadThumb(context, uri) }
            onImagePicked(uri)
        }
    }

    // ---------- EKRAN ----------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CamCream)
            .systemBarsPadding()
            .padding(horizontal = 18.dp, vertical = 16.dp)
    ) {
        // ÜST BAR
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(Modifier.align(Alignment.CenterStart)) {
                RoundIconButton(R.drawable.ic_close, "Kapat", onClick = onClose)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Fotoğraf Çek",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextDark
                )
                Text(
                    text = if (plantName != null) "$plantName · Analiz Kadrajı" else "Analiz Kadrajı",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp
                    ),
                    color = TextDark.copy(alpha = 0.7f)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // KAMERA ALANI
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(0.75f)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF2B2E2C))
        ) {
            if (hasPermission) {
                AndroidView(
                    factory = { ctx ->
                        PreviewView(ctx).apply {
                            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                            scaleType = PreviewView.ScaleType.FILL_CENTER
                            this.controller = controller
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )

                CamChip(
                    text = "Işık Yeterli",
                    containerColor = CamChipGreen,
                    modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
                    leading = {
                        Box(Modifier.size(7.dp).background(LeafGreen, CircleShape))
                    }
                )
                CamChip(
                    text = "Netlik Hazır",
                    containerColor = Color.White,
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                    leading = {
                        Icon(
                            painter = painterResource(R.drawable.ic_focus),
                            contentDescription = null,
                            tint = TextDark,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                )
                val frameFraction by animateFloatAsState(selectedMode.frameFraction, label = "frame")

                FocusFrame(
                    Modifier
                        .align(Alignment.Center)
                        .offset(y = (-14).dp)
                        .fillMaxWidth(frameFraction)
                        .aspectRatio(1f)
                )

                ModeSelector(
                    selected = selectedMode,
                    onSelect = { selectedMode = it },
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp)
                )
            } else {
                PermissionPlaceholder(
                    onRequest = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                    onOpenSettings = { context.openAppSettings() }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // İPUCU KUTUSU
        Row(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(CamTip)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(40.dp).background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_bulb),
                    contentDescription = null,
                    tint = TextDark,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.width(14.dp))
            Text(
                text = selectedMode.hint,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 18.sp),
                color = TextDark
            )
        }

        Spacer(Modifier.weight(1f))

        // ALT BAR
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LabeledAction(label = "Galeri") {
                Box(
                    Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CamTip)
                        .border(2.dp, Color.White, CircleShape)
                        .clickable {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                ) {
                    thumb?.let {
                        Image(
                            bitmap = it,
                            contentDescription = "Galeri",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }

            ShutterButton(
                enabled = hasPermission && !isCapturing,
                onClick = {
                    isCapturing = true
                    takePhoto(
                        context = context,
                        controller = controller,
                        onSaved = { file ->
                            isCapturing = false
                            scope.launch { thumb = loadThumb(context, Uri.fromFile(file)) }
                            onPhotoTaken(file)
                        },
                        onError = { isCapturing = false }
                    )
                }
            )

            LabeledAction(label = "Işık") {
                RoundIconButton(
                    iconRes = R.drawable.ic_sun,
                    contentDescription = "Işık",
                    background = if (torchOn) CamChipGreen else Color.White,
                    onClick = {
                        torchOn = !torchOn
                        controller.enableTorch(torchOn)
                    }
                )
            }
        }
    }
}

/* ---------------- YARDIMCI BİLEŞENLER ---------------- */

@Composable
private fun RoundIconButton(
    iconRes: Int,
    contentDescription: String,
    onClick: () -> Unit,
    background: Color = Color.White
) {
    Box(
        Modifier
            .size(44.dp)
            .shadow(1.dp, CircleShape)
            .clip(CircleShape)
            .background(background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = contentDescription,
            tint = TextDark,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun CamChip(
    text: String,
    containerColor: Color,
    modifier: Modifier = Modifier,
    leading: @Composable () -> Unit
) {
    Row(
        modifier
            .clip(CircleShape)
            .background(containerColor)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        leading()
        Spacer(Modifier.width(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
            fontWeight = FontWeight.SemiBold,
            color = TextDark
        )
    }
}

@Composable
private fun ModeSelector(
    selected: CaptureMode,
    onSelect: (CaptureMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.55f))
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CaptureMode.entries.forEach { mode ->
            val isSelected = mode == selected
            Text(
                text = mode.label,
                style = MaterialTheme.typography.labelMedium.copy(fontSize = 12.sp),
                fontWeight = FontWeight.SemiBold,
                color = if (isSelected) TextDark else Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(if (isSelected) Color.White else Color.Transparent)
                    .clickable { onSelect(mode) }
                    .padding(horizontal = 14.dp, vertical = 7.dp)
            )
        }
    }
}

/** Yuvarlak köşe parantezleri + ortadaki odak halkası */
@Composable
private fun FocusFrame(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        val len = 30.dp.toPx()
        val r = 14.dp.toPx()
        val w = size.width
        val h = size.height
        val c = Color.White

        drawPath(Path().apply {
            moveTo(0f, len); lineTo(0f, r); quadraticBezierTo(0f, 0f, r, 0f); lineTo(len, 0f)
        }, c, style = stroke)
        drawPath(Path().apply {
            moveTo(w - len, 0f); lineTo(w - r, 0f); quadraticBezierTo(w, 0f, w, r); lineTo(w, len)
        }, c, style = stroke)
        drawPath(Path().apply {
            moveTo(w, h - len); lineTo(w, h - r); quadraticBezierTo(w, h, w - r, h); lineTo(w - len, h)
        }, c, style = stroke)
        drawPath(Path().apply {
            moveTo(len, h); lineTo(r, h); quadraticBezierTo(0f, h, 0f, h - r); lineTo(0f, h - len)
        }, c, style = stroke)

        drawCircle(c, radius = 20.dp.toPx(), center = center, style = Stroke(1.dp.toPx()))
        drawCircle(c, radius = 3.dp.toPx(), center = center)
    }
}

@Composable
private fun LabeledAction(label: String, content: @Composable () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(56.dp)
    ) {
        content()
        Spacer(Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
            fontWeight = FontWeight.SemiBold,
            color = TextDark
        )
    }
}

@Composable
private fun ShutterButton(enabled: Boolean, onClick: () -> Unit) {
    Box(
        Modifier
            .size(80.dp)
            .border(4.dp, CamShutter, CircleShape)
            .padding(4.dp)
            .border(3.dp, CamTip, CircleShape)
            .padding(3.dp)
            .clip(CircleShape)
            .background(if (enabled) CamShutter else CamShutter.copy(alpha = 0.5f))
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_camera),
            contentDescription = "Fotoğraf çek",
            tint = Color.White,
            modifier = Modifier.size(26.dp)
        )
    }
}

@Composable
private fun PermissionPlaceholder(onRequest: () -> Unit, onOpenSettings: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Kamera izni gerekli",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Bitkinin fotoğrafını çekebilmek için kamera erişimine izin vermelisin.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onRequest,
            colors = ButtonDefaults.buttonColors(containerColor = LeafGreen, contentColor = Color.White)
        ) { Text("İzin Ver") }
        TextButton(onClick = onOpenSettings) {
            Text("Ayarları Aç", color = Color.White)
        }
    }
}

/* ---------------- YARDIMCI FONKSİYONLAR ---------------- */

private fun Context.hasCameraPermission() =
    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
            PackageManager.PERMISSION_GRANTED

private fun Context.openAppSettings() {
    startActivity(
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    )
}

private fun takePhoto(
    context: Context,
    controller: LifecycleCameraController,
    onSaved: (File) -> Unit,
    onError: () -> Unit
) {
    val dir = File(context.filesDir, "photos").apply { mkdirs() }
    val file = File(dir, "photo_${System.currentTimeMillis()}.jpg")
    val options = ImageCapture.OutputFileOptions.Builder(file).build()

    controller.takePicture(
        options,
        ContextCompat.getMainExecutor(context),
        object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(results: ImageCapture.OutputFileResults) {
                Log.d("Camera", "Kaydedildi: ${file.absolutePath}")
                onSaved(file)
            }

            override fun onError(exception: ImageCaptureException) {
                Log.e("Camera", "Çekim hatası", exception)
                onError()
            }
        }
    )
}

private suspend fun loadThumb(context: Context, uri: Uri): ImageBitmap? =
    withContext(Dispatchers.IO) {
        runCatching {
            val opts = BitmapFactory.Options().apply { inSampleSize = 8 }
            context.contentResolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, opts)?.asImageBitmap()
            }
        }.getOrNull()
    }

@Preview(showBackground = true, widthDp = 380, heightDp = 800)
@Composable
private fun CameraScreenPreview() {
    PlantGuideTheme { CameraScreen(plantName = "Gül") }
}