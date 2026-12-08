package com.example.snapboxmobileapp.label

import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

data class ScanResult(val code: String, val canEdit: Boolean)

object LabelSecurity {
    // Prototype only. Move to local.properties -> BuildConfig before release.
    private val SECRET = "replace-with-a-long-random-string-32+".toByteArray()

    fun sign(code: String): String {
        val mac = Mac.getInstance("HmacSHA256").apply { init(SecretKeySpec(SECRET, "HmacSHA256")) }
        return mac.doFinal(code.toByteArray()).take(8).joinToString("") { "%02x".format(it) }
    }

    fun payload(code: String) = "$code.${sign(code)}"

    /** Works for scanned text and for typed text. */
    fun parse(raw: String): ScanResult {
        val text = raw.trim()
        val code = text.substringBefore('.')
        val sig = text.substringAfter('.', "")
        val ok = sig.isNotEmpty() && MessageDigest.isEqual(
            sig.toByteArray(), sign(code).toByteArray()
        )
        return ScanResult(code, canEdit = ok)
    }
}