package com.calorimeter.ai.model

import com.google.gson.annotations.SerializedName

/**
 * Data models matching backend API
 */

data class Amount(
    val value: Double,
    val unit: String
)

data class MealItem(
    val name: String,
    val category: String?,
    val amount: Amount?,
    @SerializedName("estimated_mass_g") val estimatedMassG: Double?,
    val kcal: Double?,
    @SerializedName("protein_g") val proteinG: Double?,
    @SerializedName("fat_g") val fatG: Double?,
    @SerializedName("carbs_g") val carbsG: Double?,
    val confidence: Double?
)

data class MealTotal(
    val kcal: Double,
    @SerializedName("protein_g") val proteinG: Double,
    @SerializedName("fat_g") val fatG: Double,
    @SerializedName("carbs_g") val carbsG: Double
)

data class ParseResponse(
    val type: String,
    @SerializedName("input_text") val inputText: String,
    val items: List<MealItem>,
    val total: MealTotal
)

data class MealRequest(
    @SerializedName("user_id") val userId: Long?,
    @SerializedName("chat_id") val chatId: Long?,
    val source: String?,
    @SerializedName("input_text") val inputText: String?,
    val parsed: Map<String, Any>?,
    val metadata: Map<String, Any>?,
    @SerializedName("draft_id") val draftId: String?
)

data class FoodEntry(
    val id: Int,
    @SerializedName("user_id") val userId: Long?,
    @SerializedName("chat_id") val chatId: Long?,
    @SerializedName("input_text") val inputText: String?,
    val calories: Double?,
    @SerializedName("protein_g") val proteinG: Double?,
    @SerializedName("fat_g") val fatG: Double?,
    @SerializedName("carbs_g") val carbsG: Double?,
    val parsed: Map<String, Any>?,
    val source: String?,
    @SerializedName("created_at") val createdAt: String?
)

data class Profile(
    @SerializedName("user_id") val userId: Long,
    val sex: String?,
    val birthday: String?,  // YYYY-MM-DD format
    @SerializedName("weight_kg") val weightKg: Double?
)

data class SaveMealResponse(
    val id: Int,
    val message: String?
)

data class HealthResponse(
    val status: String
)
