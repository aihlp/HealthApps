package com.medmonitoring

import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.MedicationStatus
import com.medmonitoring.core.reports.JsonRecordCodec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant

class JsonRecordCodecTest {
    @Test
    fun jsonRoundTripRestoresRecords() {
        val records = listOf(
            LisinoprilRecord(
                id = "r1",
                timestamp = Instant.parse("2026-05-30T16:02:00Z"),
                medicationName = "Lisinopril",
                medicationStatus = MedicationStatus.TAKEN,
                doseValue = 10.0,
                doseUnit = "mg",
                systolic = 120,
                diastolic = 80,
                pulse = 90,
                healthyTags = listOf("Good Sleep"),
                unhealthyTags = emptyList(),
                symptomTags = listOf("blurred vision"),
                otherMedicationTags = emptyList(),
                sideEffectTags = listOf("Dry Cough"),
                customTags = emptyList(),
                note = "Morning record",
                createdAt = Instant.parse("2026-05-30T16:02:00Z"),
                updatedAt = Instant.parse("2026-05-30T16:02:00Z")
            )
        )

        val json = JsonRecordCodec.encode(records)
        val restored = JsonRecordCodec.decode(json)

        assertTrue(json.contains("lisinopril-monitor-records"))
        assertEquals(records, restored)
    }
}
