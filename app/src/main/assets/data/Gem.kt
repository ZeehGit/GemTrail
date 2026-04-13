package com.st10447612.gemtrail.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Gem(
    val id: String,
    val name: String,
    val province: String,
    val category: String,
    val description: String,
    val image: String,
    val latitude: Double,
    val longitude: Double,
    @SerialName("transport_cost") val transportCost: Int,
    @SerialName("food_cost") val foodCost: Int,
    @SerialName("entry_cost") val entryCost: Int,
    @SerialName("misc_cost") val miscCost: Int,
    val tags: List<String>
) {
    val totalCost: Int get() = transportCost + foodCost + entryCost + miscCost
}