package com.example.gramasanjeevini.data.repository

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiRepository(apiKey: String) {
    private val model = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = apiKey
    )

    suspend fun parseMedicineQuery(query: String): String = withContext(Dispatchers.IO) {
        val prompt = """
            You are a medical assistant for a rural pharmacy app called Grama Sanjeevini.
            The user is searching for a medicine. They might use local names or describe the condition.
            Convert their query into a standard medicine name or category.
            Example: "sugar medicine" -> "Metformin"
            Example: "painkiller" -> "Paracetamol"
            Query: "$query"
            Return only the standard medicine name or category.
        """.trimIndent()

        try {
            val response = model.generateContent(content { text(prompt) })
            response.text ?: query
        } catch (e: Exception) {
            query // Fallback to original query
        }
    }
}
