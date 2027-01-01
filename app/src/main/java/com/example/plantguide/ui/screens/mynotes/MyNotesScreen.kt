package com.example.plantguide.ui.screens.mynotes

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plantguide.NotesViewModel
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.components.WaveBg
import com.example.plantguide.ui.screens.mynotes.components.AddNoteFab
import com.example.plantguide.ui.screens.mynotes.components.NoteCard
import com.example.plantguide.ui.screens.mynotes.components.NoteDetailScreen
import com.example.plantguide.ui.screens.myplants.components.SearchField
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen

@Composable
fun MyNotesScreen(
    onBack: () -> Unit = {},
    onNoteClick: (Int) -> Unit = {},
    openNoteBottomSheet: () -> Unit = {},
    viewModel: NotesViewModel = viewModel()
) {
    var query by rememberSaveable { mutableStateOf("") }
    val notes = viewModel.notes
    val context = LocalContext.current

    LaunchedEffect(Unit) { viewModel.load() }

    LaunchedEffect(viewModel.error) {
        if (viewModel.error.isNotEmpty()) {
            Toast.makeText(context, viewModel.error, Toast.LENGTH_SHORT).show()
            viewModel.clearError()
        }
    }

    val filteredNotes = notes.filter { note ->
        val q = query.trim()
        q.isEmpty() ||
                note.title.contains(q, ignoreCase = true) ||
                note.content.contains(q, ignoreCase = true) ||
                note.plantName.contains(q, ignoreCase = true)
    }

    var selectedNoteId by rememberSaveable { mutableStateOf<Int?>(null) }
    val selectedNote = notes.firstOrNull { it.id == selectedNoteId }

    if (selectedNote != null) {
        NoteDetailScreen(
            note = selectedNote,
            onBack = { selectedNoteId = null },
            onUpdateNote = viewModel::update,
            onDeleteNote = { id ->
                viewModel.delete(id)
                selectedNoteId = null
            }
        )
        return
    }

    Surface(modifier = Modifier.fillMaxSize(), color = CreamBg) {
        Box(modifier = Modifier.fillMaxSize()) {
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 40.dp, y = 0.dp)
                    .height(100.dp)
                    .rotate(45f),
                opacity = 0.45f
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                CustomTopBar(
                    title = "Bakım Notları",
                    subtitle = "Önemli notlarınız burada saklı.",
                    showHandDraw = true,
                    leftPainter = painterResource(R.drawable.ic_chevron_left),
                    onLeftIconClick = onBack,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                NoteSummaryCard(noteCount = notes.size)

                Spacer(Modifier.height(22.dp))

                SearchField(
                    query = query,
                    onQueryChange = { query = it },
                    "Notlarda ara...",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp),
                )

                Spacer(Modifier.height(10.dp))
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                        bottom = 96.dp
                    ),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalItemSpacing = 12.dp
                ) {
                    items(filteredNotes, key = { it.id }) { note ->
                        NoteCard(
                            note = note,
                            onClick = {
                                selectedNoteId = note.id
                                onNoteClick(note.id)
                            }
                        )
                    }
                }
            }

            AddNoteFab(
                nextNoteId = (notes.maxOfOrNull { it.id } ?: 0) + 1,
                onSaveNote = viewModel::add,
                onFabClick = openNoteBottomSheet,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .navigationBarsPadding()
                    .padding(end = 20.dp, bottom = 10.dp)
            )
        }
    }
}

@Composable
private fun NoteSummaryCard(noteCount: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
    ) {
        WaveBg(modifier = Modifier.matchParentSize())

        Column(modifier = Modifier.padding(start = 36.dp, top = 36.dp)) {
            Text(
                text = "Toplam Not",
                modifier = Modifier
                    .background(Color(0xFFF3EDCF), RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 5.dp),
                color = DarkGreen,
                fontSize = 13.sp
            )
            Text(
                text = noteCount.toString(),
                color = Color.White,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp
            )
            Row {
                Text(text = "notunuz var", color = Color.White, fontSize = 15.sp)
                // Yazının yanındaki üç küçük çizgi
                Canvas(
                    Modifier
                        .padding(start = 4.dp)
                        .size(18.dp)
                ) {
                    val renk = Color(0xFFF3E3A6)
                    val kalinlik = 2.dp.toPx()
                    val w = size.width
                    val h = size.height
                    drawLine(
                        renk,
                        Offset(w * 0.1f, h * 0.4f),
                        Offset(w * 0.15f, 0f),
                        kalinlik,
                        StrokeCap.Round
                    )
                    drawLine(
                        renk,
                        Offset(w * 0.35f, h * 0.55f),
                        Offset(w * 0.75f, h * 0.15f),
                        kalinlik,
                        StrokeCap.Round
                    )
                    drawLine(
                        renk,
                        Offset(w * 0.5f, h * 0.75f),
                        Offset(w, h * 0.65f),
                        kalinlik,
                        StrokeCap.Round
                    )
                }
            }
        }

        Image(
            painter = painterResource(R.drawable.note),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 16.dp)
                .size(160.dp)
        )
    }
}

@Preview
@Composable
fun NotesScreen() {
    MyNotesScreen()
}