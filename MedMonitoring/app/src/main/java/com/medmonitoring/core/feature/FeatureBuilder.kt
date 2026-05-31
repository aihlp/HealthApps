package com.medmonitoring.core.feature

import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.MedicationStatus

data class MedicationFeatureSet(
    val recordsCount: Int,
    val takenCount: Int,
    val missedCount: Int,
    val averageSysAfterTaken: Int?,
    val averageSysAfterMissed: Int?
)

class FeatureBuilder {
    fun build(records: List<LisinoprilRecord>): MedicationFeatureSet {
        val taken = records.filter { it.medicationStatus == MedicationStatus.TAKEN }
        val missed = records.filter { it.medicationStatus == MedicationStatus.MISSED }
        return MedicationFeatureSet(
            recordsCount = records.size,
            takenCount = taken.size,
            missedCount = missed.size,
            averageSysAfterTaken = taken.mapNotNull { it.systolic }.avg(),
            averageSysAfterMissed = missed.mapNotNull { it.systolic }.avg()
        )
    }

    private fun List<Int>.avg(): Int? = if (isEmpty()) null else average().toInt()
}
