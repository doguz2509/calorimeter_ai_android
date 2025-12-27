package com.calorimeter.ai.network

import com.calorimeter.ai.model.*
import com.calorimeter.ai.utils.Config
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

/**
 * Retrofit API service for backend communication
 */
interface ApiService {
    @GET(Config.Endpoints.HEALTH)
    suspend fun healthCheck(): HealthResponse
    
    @POST(Config.Endpoints.MEAL_PARSE)
    suspend fun parseMeal(@Body request: Map<String, String>): ParseResponse
    
    @POST(Config.Endpoints.MEAL_SAVE)
    suspend fun saveMeal(@Body request: MealRequest): SaveMealResponse
    
    @GET
    suspend fun getUserMeals(
        @Url url: String,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 100,
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): List<FoodEntry>
    
    @GET
    suspend fun getProfile(@Url url: String): Profile
    
    @POST(Config.Endpoints.PROFILE_SAVE)
    suspend fun saveProfile(@Body profile: Profile): Profile
    
    @Multipart
    @POST(Config.Endpoints.SPEECH_ANALYZE)
    suspend fun uploadAudio(
        @Part file: MultipartBody.Part,
        @Part("language") language: RequestBody? = null
    ): ParseResponse
    
    @Multipart
    @POST(Config.Endpoints.RECEIPT_ANALYZE)
    suspend fun uploadPhoto(
        @Part file: MultipartBody.Part
    ): ParseResponse
}

/**
 * API Client singleton
 */
object ApiClient {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (Config.DEBUG_LOGGING_ENABLED) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }
    
    private val authInterceptor = okhttp3.Interceptor { chain ->
        val request = chain.request().newBuilder()
            .apply {
                if (Config.API_KEY.isNotEmpty()) {
                    addHeader("X-API-KEY", Config.API_KEY)
                }
                addHeader("Content-Type", "application/json")
            }
            .build()
        chain.proceed(request)
    }
    
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(Config.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .readTimeout(Config.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .writeTimeout(Config.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .build()
    
    private val retrofit = Retrofit.Builder()
        .baseUrl(Config.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    val service: ApiService = retrofit.create(ApiService::class.java)
}
