package com.calorimeter.ai.utils

/**
 * Application configuration constants
 */
object Config {
    // Backend Configuration
    const val BASE_URL = "http://10.0.2.2:8000"  // Use 10.0.2.2 for Android emulator localhost
    const val API_KEY = "your-api-key-here"  // Change this to your actual API key
    
    // App Configuration
    const val APP_VERSION = "1.0.0"
    const val BUILD_NUMBER = 1
    
    // Supported Languages
    val SUPPORTED_LANGUAGES = listOf("en", "ru", "uk", "he", "es")
    const val DEFAULT_LANGUAGE = "en"
    
    // Network Configuration
    const val REQUEST_TIMEOUT = 30L  // seconds
    const val MAX_IMAGE_SIZE = 10 * 1024 * 1024  // 10 MB
    const val MAX_RECORDING_DURATION = 120L  // seconds
    
    // Feature Flags
    const val VOICE_INPUT_ENABLED = true
    const val PHOTO_INPUT_ENABLED = true
    const val OFFLINE_MODE_ENABLED = false
    const val DEBUG_LOGGING_ENABLED = true
    
    // API Endpoints
    object Endpoints {
        const val HEALTH = "/health"
        const val MEAL_PARSE = "/meal/parse"
        const val SPEECH_ANALYZE = "/speech/analyze"
        const val RECEIPT_ANALYZE = "/receipt/analyze"
        const val MEAL_SAVE = "/meal/save"
        const val PROFILE_SAVE = "/profile/save"
        
        fun userMeals(userId: Long) = "/meal/user/$userId"
        fun profile(userId: Long) = "/profile/$userId"
    }
}
