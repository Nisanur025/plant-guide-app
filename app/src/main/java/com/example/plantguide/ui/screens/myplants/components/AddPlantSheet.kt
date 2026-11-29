package com.example.plantguide.ui.screens.myplants.components

import android.content.pm.ApplicationInfo
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plantguide.R
import com.example.plantguide.model.*
import com.example.plantguide.ui.screens.myplants.AddPlantViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPlantSheet(
    onDismiss: () -> Unit,
    vm: AddPlantViewModel = viewModel(
        factory = AddPlantViewModel.factory(AppContainer.plantRepository)
    ),
) {
    val state by vm.state.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val isDebug = remember {
        (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
    }

    fun close() {
        vm.reset()
        onDismiss()
    }

    // Kayıt başarılı olunca sheet'i kapat
    LaunchedEffect(state.save) {
        if (state.save is SaveState.Success) close()
    }

    ModalBottomSheet(
        onDismissRequest = ::close,
        sheetState = sheetState,
        sheetGesturesEnabled = false,
        contentWindowInsets = { WindowInsets(0) },
        containerColor = Color(0xFFF8F3E8),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        dragHandle = {
            var totalDrag by remember { mutableFloatStateOf(0f) }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp) // dokunma alanı geniş olsun
                    .pointerInput(Unit) {
                        detectVerticalDragGestures(
                            onDragStart = { totalDrag = 0f },
                            onVerticalDrag = { _, dy -> totalDrag += dy },
                            onDragEnd = {
                                if (totalDrag > 60f) { // ~60 px aşağı çekilince kapat
                                    scope.launch { sheetState.hide() }
                                        .invokeOnCompletion { close() }
                                }
                            },
                        )
                    },
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    Modifier
                        .width(36.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(Color(0xFF8E9B85))
                )
            }
        },
    ) {
        Column(
            Modifier
                .fillMaxHeight(0.92f)
                .navigationBarsPadding()
                .imePadding()
        ) {

            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Yeni Bitki Ekle", style = MaterialTheme.typography.headlineSmall)
                    IconButton(
                        onClick = ::close,
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFFE6EBD9)),
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_close),
                            contentDescription = "Kapat",
                        )
                    }
                }

                PhotoArea(
                    uri = state.photoUri,
                    onTakePhoto = { vm.onPhotoTaken(Uri.parse("content://fake/photo")) },
                )
                if (isDebug) {
                    Row {
                        TextButton({ vm.debugSetAnalysis(AnalysisState.Unsure) }) { Text("Emin değil") }
                        TextButton({ vm.debugSetAnalysis(AnalysisState.Error) }) { Text("Hata") }
                    }
                }

                AnalysisCard(
                    analysis = state.analysis,
                    confirmedName = state.confirmedName,
                    manualName = state.manualName,
                    onConfirm = vm::onConfirmSuggestion,
                    onChange = vm::onChangeSuggestion,
                    onManualNameChange = vm::onManualNameChange,
                    onRetry = vm::onRetryAnalysis,
                )

                ChipGroup("Konum", PlantLocation.entries, state.location, vm::onLocationChange) {
                    when (it) { PlantLocation.INDOOR -> "İç Mekan"; PlantLocation.OUTDOOR -> "Dış Mekan" }
                }
                ChipGroup("Işık durumu", LightLevel.entries, state.light, vm::onLightChange) {
                    when (it) { LightLevel.LOW -> "Az ışık"; LightLevel.INDIRECT -> "Dolaylı ışık"; LightLevel.DIRECT -> "Direkt güneş" }
                }
                ChipGroup("Saksı / toprak", PotType.entries, state.pot, vm::onPotChange) {
                    when (it) { PotType.SMALL -> "Küçük saksı"; PotType.LARGE -> "Büyük saksı"; PotType.GROUND -> "Toprakta" }
                }
                ChipGroup("Son sulama", LastWatered.entries, state.lastWatered, vm::onLastWateredChange) {
                    when (it) { LastWatered.TODAY -> "Bugün"; LastWatered.YESTERDAY -> "Dün"; LastWatered.FEW_DAYS -> "Birkaç gün önce" }
                }

                OutlinedTextField(
                    value = state.note,
                    onValueChange = vm::onNoteChange,
                    label = { Text("Not (opsiyonel)") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )

                (state.save as? SaveState.Failed)?.let {
                    Text(it.message, color = MaterialTheme.colorScheme.error)
                }
            }

            Button(
                onClick = vm::onSave,
                enabled = state.canSave,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(54.dp),
            ) {
                if (state.save is SaveState.Saving) {
                    CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.dp)
                } else {
                    Text("Kaydet")
                }
            }
        }
    }
}