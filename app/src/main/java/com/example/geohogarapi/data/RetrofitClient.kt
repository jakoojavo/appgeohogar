package com.example.geohogarapi.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // Use 10.0.2.2 for the Android Emulator to connect to localhost
    private const val BASE_URL = "http://192.168.0.117:4000/"

    val instance: RetrofitService by lazy {
        // Create a logging interceptor
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // Create a custom OkHttpClient and add the interceptor
        val httpClient = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        // Build Retrofit with the custom client
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient)
            .build()

        retrofit.create(RetrofitService::class.java)
    }
}