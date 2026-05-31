package com.medmonitoring.core.reports

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.MedicationStatus
import kotlinx.serialization.json.*
import java.io.File
import java.time.Instant

object JsonRecordCodec {
    fun encode(records: List<LisinoprilRecord>): String {
        return buildJsonObject {
            put("format", "lisinopril-monitor-records")
            put("version", 1)
            put("records", buildJsonArray {
                records.forEach { record ->
                    add(buildJsonObject {
                        put("id", record.id)
                        put("timestamp", record.timestamp.toEpochMilli())
                        put("medicationName", record.medicationName)
                        put("medicationStatus", record.medicationStatus.name)
                        record.doseValue?.let { put("doseValue", it) }
                        put("doseUnit", record.doseUnit)
                        record.systolic?.let { put("systolic", it) }
                        record.diastolic?.let { put("diastolic", it) }
                        record.pulse?.let { put("pulse", it) }
                        put("healthyTags", record.healthyTags.toJsonArray())
                        put("unhealthyTags", record.unhealthyTags.toJsonArray())
                        put("symptomTags", record.symptomTags.toJsonArray())
                        put("otherMedicationTags", record.otherMedicationTags.toJsonArray())
                        put("sideEffectTags", record.sideEffectTags.toJsonArray())
                        put("customTags", record.customTags.toJsonArray())
                        record.note?.let { put("note", it) }
                        put("createdAt", record.createdAt.toEpochMilli())
                        put("updatedAt", record.updatedAt.toEpochMilli())
                    })
                }
            })
        }.toString()
    }

    fun decode(json: String): List<LisinoprilRecord> {
        val root = Json.parseToJsonElement(json).jsonObject
        return root["records"]!!.jsonArray.map { element ->
            val item = element.jsonObject
            LisinoprilRecord(
                id = item["id"]!!.jsonPrimitive.content,
                timestamp = Instant.ofEpochMilli(item["timestamp"]!!.jsonPrimitive.long),
                medicationName = item["medicationName"]!!.jsonPrimitive.content,
                medicationStatus = MedicationStatus.valueOf(item["medicationStatus"]!!.jsonPrimitive.content),
                doseValue = item["doseValue"]?.jsonPrimitive?.doubleOrNull,
                doseUnit = item["doseUnit"]!!.jsonPrimitive.content,
                systolic = item["systolic"]?.jsonPrimitive?.intOrNull,
                diastolic = item["diastolic"]?.jsonPrimitive?.intOrNull,
                pulse = item["pulse"]?.jsonPrimitive?.intOrNull,
                healthyTags = item.list("healthyTags"),
                unhealthyTags = item.list("unhealthyTags"),
                symptomTags = item.list("symptomTags"),
                otherMedicationTags = item.list("otherMedicationTags"),
                sideEffectTags = item.list("sideEffectTags"),
                customTags = item.list("customTags"),
                note = item["note"]?.jsonPrimitive?.contentOrNull,
                createdAt = Instant.ofEpochMilli(item["createdAt"]!!.jsonPrimitive.long),
                updatedAt = Instant.ofEpochMilli(item["updatedAt"]!!.jsonPrimitive.long)
            )
        }
    }

    private fun List<String>.toJsonArray(): JsonArray = buildJsonArray { forEach { add(it) } }
    private fun JsonObject.list(name: String): List<String> = this[name]?.jsonArray?.map { it.jsonPrimitive.content } ?: emptyList()
}

object CsvRecordCodec {
    fun encode(records: List<LisinoprilRecord>): String {
        return buildString {
            appendLine("datetime,status,dose,sys,dia,pulse,healthy,unhealthy,symptoms,other_medications,side_effects,custom,note")
            records.sortedBy { it.timestamp }.forEach { record ->
                appendLine(
                    listOf(
                        record.timestamp,
                        record.medicationStatus,
                        "${record.doseValue ?: ""} ${record.doseUnit}",
                        record.systolic ?: "",
                        record.diastolic ?: "",
                        record.pulse ?: "",
                        record.healthyTags.joinToString("|"),
                        record.unhealthyTags.joinToString("|"),
                        record.symptomTags.joinToString("|"),
                        record.otherMedicationTags.joinToString("|"),
                        record.sideEffectTags.joinToString("|"),
                        record.customTags.joinToString("|"),
                        record.note.orEmpty()
                    ).joinToString(",") { "\"${it.toString().replace("\"", "\"\"")}\"" }
                )
            }
        }
    }

    fun decode(csv: String): List<LisinoprilRecord> {
        return csv.lineSequence()
            .drop(1)
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val cells = parseLine(line)
                if (cells.size < 13) return@mapNotNull null
                val status = runCatching { MedicationStatus.valueOf(cells[1]) }.getOrDefault(MedicationStatus.TAKEN)
                val doseParts = cells[2].trim().split(" ")
                val now = Instant.now()
                LisinoprilRecord(
                    id = java.util.UUID.randomUUID().toString(),
                    timestamp = runCatching { Instant.parse(cells[0]) }.getOrDefault(now),
                    medicationName = "Lisinopril",
                    medicationStatus = status,
                    doseValue = doseParts.firstOrNull()?.toDoubleOrNull(),
                    doseUnit = doseParts.getOrNull(1)?.takeIf { it.isNotBlank() } ?: "mg",
                    systolic = cells[3].toIntOrNull(),
                    diastolic = cells[4].toIntOrNull(),
                    pulse = cells[5].toIntOrNull(),
                    healthyTags = cells[6].splitTags(),
                    unhealthyTags = cells[7].splitTags(),
                    symptomTags = cells[8].splitTags(),
                    otherMedicationTags = cells[9].splitTags(),
                    sideEffectTags = cells[10].splitTags(),
                    customTags = cells[11].splitTags(),
                    note = cells[12].takeIf { it.isNotBlank() },
                    createdAt = now,
                    updatedAt = now
                )
            }
            .toList()
    }

    private fun parseLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val current = StringBuilder()
        var inQuotes = false
        var index = 0
        while (index < line.length) {
            val char = line[index]
            when {
                char == '"' && inQuotes && index + 1 < line.length && line[index + 1] == '"' -> {
                    current.append('"')
                    index++
                }
                char == '"' -> inQuotes = !inQuotes
                char == ',' && !inQuotes -> {
                    result += current.toString()
                    current.clear()
                }
                else -> current.append(char)
            }
            index++
        }
        result += current.toString()
        return result
    }

    private fun String.splitTags(): List<String> = split("|").map { it.trim() }.filter { it.isNotBlank() }
}

object ReportShareHelper {
    fun shareTextFile(context: Context, text: String, fileName: String, mimeType: String) {
        val file = File(context.cacheDir, fileName)
        file.writeText(text)
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share"))
    }
}
