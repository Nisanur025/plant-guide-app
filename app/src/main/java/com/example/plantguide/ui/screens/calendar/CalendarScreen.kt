package com.example.plantguide.ui.screens.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.calendar.components.AddTaskSheet
import com.example.plantguide.ui.screens.calendar.components.CalendarHeader
import com.example.plantguide.ui.screens.calendar.components.CalendarMode
import com.example.plantguide.ui.screens.calendar.components.GardenTask
import com.example.plantguide.ui.screens.calendar.components.Legend
import com.example.plantguide.ui.screens.calendar.components.MonthGrid
import com.example.plantguide.ui.screens.calendar.components.MonthYearPickerDialog
import com.example.plantguide.ui.screens.calendar.components.PlantNotesCard
import com.example.plantguide.ui.screens.calendar.components.ViewModeToggle
import com.example.plantguide.ui.screens.calendar.components.WeekPickerDialog
import com.example.plantguide.ui.screens.calendar.components.dayList
import com.example.plantguide.ui.screens.calendar.components.headerTitle
import com.example.plantguide.ui.screens.calendar.components.sampleTasks
import com.example.plantguide.ui.screens.calendar.components.todayList
import com.example.plantguide.ui.screens.calendar.components.weekList
import com.example.plantguide.ui.screens.calendar.components.weekStartOf
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.EventType
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen() {

    var month by remember {
        mutableStateOf(YearMonth.of(2026, 11))
    }

    var selected by remember {
        mutableStateOf(LocalDate.of(2026, 11, 18))
    }

    var mode by remember {
        mutableStateOf(CalendarMode.AY)
    }
    var showPicker by remember { mutableStateOf(false) }
    var showAddTask by remember { mutableStateOf(false) }

    // Görevler tek kaynak: noktalar bundan türetiliyor
    val today = LocalDate.of(2026, 11, 18)

    val tasks = remember {
        mutableStateListOf<GardenTask>().apply {
            addAll(sampleTasks())
        }
    }

    val events = tasks
        .groupBy({ it.date }, { it.type })
        .mapValues { it.value.distinct() }

    val highlighted = remember {
        setOf(
            LocalDate.of(2026, 11, 1),
            LocalDate.of(2026, 11, 7)
        )
    }

    val onToggle: (Long) -> Unit = { id ->

        val i = tasks.indexOfFirst { it.id == id }

        if (i >= 0) {
            val t = tasks[i]
            val nowDone = !t.isDone

            tasks[i] = t.copy(
                isDone = nowDone,
                completedAt = if (nowDone) {
                    today.atTime(
                        LocalTime.now().withSecond(0).withNano(0)
                    )
                } else {
                    null
                }
            )
        }
    }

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

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {

        Box(modifier = Modifier.fillMaxSize()) {

            // SOL ÜST DAL - Dal 1
            BotanicalDecoration(
                imageRes = R.drawable.leaf_1,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 65.dp)
                    .offset(x = (-20).dp)
                    .height(105.dp),
                opacity = 0.55f
            )

            // SAĞ ÜST DAL - Dal 4
            BotanicalDecoration(
                imageRes = R.drawable.leaf_4,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 12.dp, y = (-12).dp)
                    .height(80.dp),
                opacity = 0.65f
            )

            // SAĞ ALT DAL - Dal 6
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 25.dp, y = 0.dp)
                    .padding(bottom = 100.dp)
                    .height(150.dp),
                opacity = 0.45f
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
                LazyColumn(
                    modifier = Modifier.weight(1f),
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
                                }

                                Spacer(Modifier.height(12.dp))

                                Legend()

                                Spacer(Modifier.height(16.dp))

                                // BİTKİ BAKIM NOTLARI KARTI
                                PlantNotesCard(
                                    date = today,
                                    onClick = {
                                        /* bakım notları ekranına git */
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
                                onToggle = onToggle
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

            // GÖREV EKLE BUTONU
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
                            selected = if (!today.isBefore(start) && !today.isAfter(end)) today else start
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
                        }
                    },
                    onDismiss = { showAddTask = false },
                    onSave = { title, date, type ->
                        tasks.add(
                            GardenTask(
                                id = (tasks.maxOfOrNull { it.id } ?: 0L) + 1,
                                title = title,
                                date = date,
                                type = type,
                                isDone = false,
                                completedAt = null
                            )
                        )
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