package com.st10447612.gemtrail.data

import android.content.Context
import kotlinx.serialization.json.Json

class GemRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    fun getGems(): List<Gem> {
        val jsonString = context.assets.open("data/gems.json")
            .bufferedReader().use { it.readText() }
        return json.decodeFromString(jsonString)
    }

    fun getCategories(): List<Category> {
        val jsonString = context.assets.open("data/categories.json")
            .bufferedReader().use { it.readText() }
        return json.decodeFromString(jsonString)
    }

    fun getProvinces(): List<String> {
        val jsonString = context.assets.open("data/provinces.json")
            .bufferedReader().use { it.readText() }
        return json.decodeFromString(jsonString)
    }

    fun getGemById(id: String): Gem? = getGems().find { it.id == id }
}