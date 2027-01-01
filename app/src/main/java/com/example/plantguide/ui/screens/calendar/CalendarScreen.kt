package com.example.plantguide.ui.screens.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.plantguide.R
import com.example.plantguide.data.TaskRepository
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.calendar.components.AddTaskSheet
import com.example.plantguide.ui.screens.calendar.components.CalendarHeader
import com.example.plantguide.ui.screens.calendar.components.CalendarMode
import com.example.plantguide.ui.screens.calendar.components.Legend
import com.example.plantguide.ui.screens.calendar.components.MonthGrid
import com.example.plantguide.ui.screens.calendar.components.MonthYearPickerDialog
import com.example.plantguide.ui.screens.calendar.components.PlantNotesCard
import com.example.plantguide.ui.screens.calendar.components.ViewModeToggle
import com.example.plantguide.ui.screens.calendar.components.WeekPickerDialog
import com.example.plantguide.ui.screens.calendar.components.dayList
import com.example.plantguide.ui.screens.calendar.components.headerTitle
import com.example.plantguide.ui.screens.calendar.components.todayList
import com.example.plantguide.ui.screens.calendar.components.weekList
import com.example.plantguide.ui.screens.calendar.components.weekStartOf
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.EventType
import java.time.LocalDate
import java.time.YearMonth
import kotlin.math.roundToInt


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen(
    onPlantCaringClick: () -> Unit = {}
) {

    var month by remember {
        mutableStateOf(YearMonth.now())
    }

    var selected by remember {
        mutableStateOf(LocalDate.now())
    }

    var mode by remember {
        mutableStateOf(CalendarMode.AY)
    }
    var showPicker by remember { mutableStateOf(false) }
    var showAddTask by remember { mutableStateOf(false) }

    val today = LocalDate.now()

    val tasks by TaskRepository.tasks.collectAsStateWithLifecycle()

    val events = tasks
        .groupBy({ it.date }, { it.type })
        .mapValues { it.value.distinct() }

    val highlighted = remember {
        setOf(
            LocalDate.of(2026, 11, 1),
            LocalDate.of(2026, 11, 7)
        )
    }

    val onToggle: (Long) -> Unit = TaskRepository::toggle

    fun move(step: Long) {
        when (mode) {

            CalendarMode.AY -> {
                month = month.plusMonths(step)
            }

            CalendarMode.HAFTA -> {
                selected = selected.plusWeeks(step)
                month = YearMonth.from(selected)
            }
        }
    }

    // Botaniklerin listeyle birlikte kayması
    val listState = rememberLazyListState()
    var scrollY by remember { mutableFloatStateOf(0f) }

    val scrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                scrollY += consumed.y
                return Offset.Zero
            }
        }
    }

    LaunchedEffect(listState.canScrollBackward) {
        if (!listState.canScrollBackward) scrollY = 0f
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {

        Box(modifier = Modifier.fillMaxSize()) {

            // SOL ÜST DAL
            BotanicalDecoration(
                imageRes = R.drawable.leaf_1,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 50.dp)
                    .offset(x = (-30).dp)
                    .height(75.dp),
                opacity = 0.55f
            )

            // SAĞ ÜST DAL
            BotanicalDecoration(
                imageRes = R.drawable.leaf_4,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 5.dp, y = (-8).dp)
                    .height(80.dp)
                    .rotate(15f),
                opacity = 0.65f
            )

            // ANA İÇERİK
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {

                // SABİT ÜST ALAN
                Box(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    CustomTopBar(
                        title = "Takvim",
                        subtitle = "Doğru zamanda, doğru bakım",
                        showHandDraw = true
                    )
                }

                // KAYDIRILABİLİR ALAN
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clipToBounds()
                ) {
                    // SAĞ ALT DAL
                    BotanicalDecoration(
                        imageRes = R.drawable.leaf_6,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset { IntOffset(0, scrollY.roundToInt()) }
                            .offset(x = 25.dp)
                            .padding(bottom = 20.dp)
                            .height(150.dp),
                        opacity = 0.45f
                    )

                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()
                            .nestedScroll(scrollConnection),
                        contentPadding = PaddingValues(
                            start = 20.dp,
                            end = 20.dp,
                            top = 6.dp,
                            bottom = 96.dp
                        )
                    ) {

                        item {

                            CalendarHeader(
                                title = headerTitle(mode, month, selected),
                                showDropdown = true,
                                onPrev = { move(-1) },
                                onNext = { move(1) },
                                onTitleClick = { showPicker = true }
                            )

                            Spacer(Modifier.height(12.dp))

                            ViewModeToggle(
                                selected = mode,
                                onSelect = { mode = it }
                            )

                            Spacer(Modifier.height(14.dp))
                        }

                        when (mode) {

                            CalendarMode.AY -> {

                                item {

                                    MonthGrid(
                                        month,
                                        selected,
                                        highlighted,
                                        events
                                    ) {
                                        selected = it
                                        month = YearMonth.from(it)
                                    }

                                    Spacer(Modifier.height(12.dp))

                                    Legend()

                                    Spacer(Modifier.height(16.dp))

                                    // BİTKİ BAKIM NOTLARI KARTI
                                    PlantNotesCard(
                                        onClick = {
                                            onPlantCaringClick()
                                        }
                                    )

                                    Spacer(Modifier.height(14.dp))
                                }

                                val dayTasks = if (selected == today) {
                                    tasks.todayList(today)
                                } else {
                                    tasks.filter { it.date == selected }
                                }

                                dayList(
                                    date = selected,
                                    dayTasks = dayTasks,
                                    today = today,
                                    onToggle = onToggle,
                                    onAddClick = { showAddTask = true }
                                )
                            }

                            // Hafta modunda: takvim grid'i, legend ve not kartı yok
                            CalendarMode.HAFTA -> {

                                weekList(
                                    weekStart = weekStartOf(selected),
                                    tasks = tasks,
                                    today = today,
                                    selected = selected,
                                    onDayClick = { selected = it },
                                    onToggle = onToggle
                                )
                            }
                        }
                    }
                }
            }


            // GÖREV EKLE BUTONU (sadece hafta modunda)
            if (mode == CalendarMode.HAFTA) {
                FloatingActionButton(
                    onClick = { showAddTask = true },
                    containerColor = Color(0xFF2F5D3A),
                    contentColor = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(top = 8.dp, end = 20.dp)
                        .size(44.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_plus),
                        contentDescription = "Görev ekle",
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            if (showPicker) {
                when (mode) {
                    CalendarMode.AY -> MonthYearPickerDialog(
                        initial = month,
                        current = YearMonth.from(today),
                        onDismiss = { showPicker = false },
                        onConfirm = { picked ->
                            month = picked
                            showPicker = false
                        }
                    )

                    CalendarMode.HAFTA -> WeekPickerDialog(
                        initial = selected,
                        today = today,
                        onDismiss = { showPicker = false },
                        onConfirm = { start ->
                            val end = start.plusDays(6)
                            // Seçilen hafta bugünü içeriyorsa bugünü, yoksa haftanın ilk gününü seç
                            selected =
                                if (!today.isBefore(start) && !today.isAfter(end)) today else start
                            month = YearMonth.from(selected)
                            showPicker = false
                        }
                    )
                }
            }



            if (showAddTask) {
                AddTaskSheet(
                    initialDate = selected,
                    types = EventType.entries,
                    typeLabel = {
                        when (it) {
                            EventType.EKIM -> "Ekim"
                            EventType.BAKIM -> "Bakım"
                            EventType.HASAT -> "Hasat"
                            EventType.SULAMA -> "Sulama"
                            EventType.GENEL -> "Genel"
                        }
                    },
                    onDismiss = { showAddTask = false },
                    onSave = { title, date, type, time ->
                        TaskRepository.add(title, date, type, time)
                        selected = date
                        month = YearMonth.from(date)
                        showAddTask = false
                    }
                )
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun CalendarScreenPreview() {
    CalendarScreen()
}