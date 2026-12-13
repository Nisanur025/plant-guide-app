package com.example.plantguide.ui.screens.plantdetail.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

interface CareRepository {
    fun observeLogs(plantId: String, sinceMillis: Long): Flow<List<CareLog>>
    fun observeVitality(plantId: String, sinceMillis: Long): Flow<List<VitalityPoint>>
    suspend fun addLog(log: CareLog)
}

class FakeCareRepository : CareRepository {
    private val logs = MutableStateFlow(fakeCareLogs("1"))
    private val vitality = MutableStateFlow(fakeVitality("1"))

    override fun observeLogs(plantId: String, sinceMillis: Long): Flow<List<CareLog>> =
        logs.map { list ->
            list.filter { it.plantId == plantId && it.dateMillis >= sinceMillis }
                .sortedByDescending { it.dateMillis }
        }

    override fun observeVitality(plantId: String, sinceMillis: Long): Flow<List<VitalityPoint>> =
        vitality.map { list ->
            list.filter { it.plantId == plantId && it.dateMillis >= sinceMillis }
                .sortedBy { it.dateMillis }
        }

    override suspend fun addLog(log: CareLog) {
        logs.value = logs.value + log.copy(id = (logs.value.maxOfOrNull { it.id } ?: 0L) + 1)
    }
}

object CareRepositoryProvider {
    val instance: CareRepository by lazy { FakeCareRepository() }
}