package com.example.snapboxmobileapp.label

import android.content.Context
import android.graphics.*
import android.graphics.pdf.PdfDocument
import android.net.Uri
import androidx.core.content.FileProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.io.File

object LabelPdfExporter {
    private const val CM = 72f / 2.54f
    private const val PAGE_W = 595
    private const val PAGE_H = 842
    private const val COLS = 6
    private const val ROWS = 6
    private val W = 3f * CM
    private val H = 4f * CM

    fun export(context: Context, labels: List<QrLabel>): Uri {
        val doc = PdfDocument()
        val mx = (PAGE_W - COLS * W) / 2
        val my = (PAGE_H - ROWS * H) / 2

        labels.chunked(COLS * ROWS).forEachIndexed { p, group ->
            val page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_W, PAGE_H, p + 1).create())
            group.forEachIndexed { i, label ->
                drawLabel(page.canvas, label, mx + (i % COLS) * W, my + (i / COLS) * H)
            }
            doc.finishPage(page)
        }

        val dir = File(context.cacheDir, "labels").apply { mkdirs() }
        val file = File(dir, "snapbox_labels.pdf")
        file.outputStream().use { doc.writeTo(it) }
        doc.close()
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }

    private fun drawLabel(c: Canvas, label: QrLabel, x: Float, y: Float) {
        val p = Paint(Paint.ANTI_ALIAS_FLAG)

        // cut guide
        p.style = Paint.Style.STROKE; p.strokeWidth = 0.3f; p.color = Color.LTGRAY
        c.drawRect(x, y, x + W, y + H, p)

        // orange frame
        val inset = 0.2f * CM
        val frame = RectF(x + inset, y + inset, x + W - inset, y + inset + (W - 2 * inset))
        p.strokeWidth = 1.2f; p.color = Color.parseColor("#FF8500")
        c.drawRoundRect(frame, 4f, 4f, p)

        // QR modules as vector squares
        val matrix = QRCodeWriter().encode(
            LabelSecurity.payload(label.code), BarcodeFormat.QR_CODE, 0, 0,
            mapOf(EncodeHintType.MARGIN to 0, EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M)
        )
        val pad = 0.15f * CM
        val qrSize = frame.width() - 2 * pad
        val cell = qrSize / matrix.width
        p.style = Paint.Style.FILL; p.color = Color.BLACK
        for (row in 0 until matrix.height) for (col in 0 until matrix.width) {
            if (matrix[col, row]) {
                val l = frame.left + pad + col * cell
                val t = frame.top + pad + row * cell
                c.drawRect(l, t, l + cell + 0.2f, t + cell + 0.2f, p)
            }
        }

        // code text
        p.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        p.textSize = 10f; p.textAlign = Paint.Align.CENTER
        c.drawText(label.code, x + W / 2, y + H - 0.4f * CM, p)
    }
}