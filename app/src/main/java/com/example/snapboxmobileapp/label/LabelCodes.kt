package com.example.snapboxmobileapp.label

const val LABEL_PREFIX = "SAM-"
const val TOTAL_QR_CODES = 99_999
const val FIRST_CODE = 1

fun formatLabelCode(number: Int): String =
    LABEL_PREFIX + number.toString().padStart(5, '0')   // 128 -> "SAM-00128"

fun parseLabelNumber(code: String): Int? = code.takeLast(5).toIntOrNull()

data class QrLabel(
    val number: Int,
    val assetInfo: String?
) {
    val code: String get() = formatLabelCode(number)
    val isUsed: Boolean get() = assetInfo != null
}