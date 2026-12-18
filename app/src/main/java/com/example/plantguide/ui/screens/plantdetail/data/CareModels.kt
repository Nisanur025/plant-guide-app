package com.example.plantguide.ui.screens.plantdetail.data

enum class CareType { ANALYSIS, WATERING, PRUNING, FERTILIZER }
enum class CareStatus { HEALTHY, DONE, APPLIED }

/** Bir bitkiye ait bakım kaydı. İleride DB tablosunun bir satırı olacak. */
data class CareLog(
    val id: Long,
    val plantId: String,
    val type: CareType,
    val title: String,
    val note: String,
    val status: CareStatus,
    val dateMillis: Long
)

/** Grafikteki bir nokta (0-100 canlılık puanı). */
data class VitalityPoint(
    val plantId: String,
    val score: Int,
    val dateMillis: Long
)

//Şimdilik sahte veri
private const val DAY = 24L * 60 * 60 * 1000

fun fakeCareLogs(plantId: String, now: Long = System.currentTimeMillis()): List<CareLog> = listOf(
    CareLog(1, plantId, CareType.ANALYSIS, "Fotoğraf Analizi", "Yapraklar canlı, leke yok.", CareStatus.HEALTHY, now),
    CareLog(2, plantId, CareType.WATERING, "Kökten Derin Sulama", "Sıcaklık 18°C • Toprak nemi ideal", CareStatus.DONE, now - 1 * DAY),
    CareLog(3, plantId, CareType.PRUNING, "Sönmüş Çiçek Budaması", "Kuru dallar temizlendi.", CareStatus.DONE, now - 7 * DAY),
    CareLog(4, plantId, CareType.FERTILIZER, "Organik Sıvı Besin", "1 çorba kaşığı verildi.", CareStatus.APPLIED, now - 12 * DAY)
)

fun fakeVitality(plantId: String, now: Long = System.currentTimeMillis()): List<VitalityPoint> {
    val scores = listOf(62, 66, 70, 69, 74, 73, 78, 80, 79, 84, 88, 92, 96)
    return scores.mapIndexed { i, s ->
        VitalityPoint(plantId, s, now - (scores.size - 1 - i) * 2 * DAY)
    }
}