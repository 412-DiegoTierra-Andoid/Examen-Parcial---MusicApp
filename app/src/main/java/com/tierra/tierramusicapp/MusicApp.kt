package com.tierra.tierramusicapp

import android.app.Application
import coil.Coil
import coil.ImageLoader
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

/**
 * Custom Application class.
 * Configures Coil with headers que Wikipedia requiere para permitir hotlinking:
 *   - User-Agent: navegador real (requerido por Wikimedia desde 2025)
 *   - Referer: https://en.wikipedia.org/ (requerido para imágenes en /wikipedia/en/)
 */
class MusicApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val original = chain.request()
                val request = original.newBuilder()
                    // Wikimedia exige User-Agent identificable desde finales de 2024
                    .header(
                        "User-Agent",
                        "Mozilla/5.0 (Linux; Android 13; Pixel 7) " +
                        "AppleWebKit/537.36 (KHTML, like Gecko) " +
                        "Chrome/124.0.0.0 Mobile Safari/537.36"
                    )
                    // Las imágenes bajo /wikipedia/en/ requieren Referer de Wikipedia
                    .header("Referer", "https://en.wikipedia.org/")
                    .header("Accept", "image/webp,image/apng,image/*,*/*;q=0.8")
                    .build()
                chain.proceed(request)
            }
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .build()

        val imageLoader = ImageLoader.Builder(this)
            .okHttpClient(okHttpClient)
            .crossfade(true)
            .crossfade(400)
            .respectCacheHeaders(false)   // ignora cache-control de Wikimedia
            .build()

        Coil.setImageLoader(imageLoader)
    }
}
