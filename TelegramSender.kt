package com.fixture.collector

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.util.concurrent.TimeUnit

class TelegramSender(private val token: String, private val chatId: String) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val base = "https://api.telegram.org/bot$token"

    fun send(text: String): Boolean {
        if (text.length > 4096) {
            // Telegram max 4096 chars — split
            return text.chunked(4000).all { send(it) }
        }
        val body = "chat_id=$chatId&text=${java.net.URLEncoder.encode(text, "UTF-8")}"
            .toRequestBody("application/x-www-form-urlencoded".toMediaType())
        val req = Request.Builder().url("$base/sendMessage").post(body).build()
        return runCatching {
            client.newCall(req).execute().use { it.isSuccessful }
        }.getOrDefault(false)
    }

    fun sendFile(file: File): Boolean {
        val part = MultipartBody.Part.createFormData(
            "photo", file.name, file.asRequestBody("image/*".toMediaType())
        )
        val body = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart("chat_id", chatId)
            .addPart("photo", part)
            .build()
        val req = Request.Builder().url("$base/sendPhoto").post(body).build()
        return runCatching {
            client.newCall(req).execute().use { it.isSuccessful }
        }.getOrDefault(false)
    }
}