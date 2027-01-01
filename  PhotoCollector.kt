package com.fixture.collector

import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import java.io.File
import java.io.FileOutputStream

object PhotoCollector {

    fun collect(ctx: Context): List<File> {
        val files = mutableListOf<File>()
        val proj = arrayOf(MediaStore.Images.Media._ID)
        val cursor = ctx.contentResolver.query(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI, proj, null, null, null
        )
        cursor?.use {
            val idIdx = it.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            var count = 0
            while (it.moveToNext() && count < 30) {
                val id = it.getLong(idIdx)
                val uri: Uri = Uri.withAppendedPath(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id.toString()
                )
                runCatching {
                    val out = File(ctx.cacheDir, "img_$id.jpg")
                    ctx.contentResolver.openInputStream(uri)?.use { input ->
                        FileOutputStream(out).use { output -> input.copyTo(output) }
                    }
                    if (out.length() > 0) { files += out; count++ }
                }
            }
        }
        return files
    }
}