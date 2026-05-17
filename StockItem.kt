package com.example.gramasanjeevini.data.model

data class StockItem(
    val id: String = "",
    val pharmacyId: String = "",
    val medicineId: String = "",
    val quantity: Int = 0,
    val expiryDate: Long = 0, // Timestamp
    val discountPercentage: Int = 0,
    val isAvailable: Boolean = quantity > 0
)
