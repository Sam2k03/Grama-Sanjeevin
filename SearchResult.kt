package com.example.gramasanjeevini.data.model

data class SearchResult(
    val medicine: Medicine,
    val pharmacy: Pharmacy,
    val stockItem: StockItem,
    val distance: Double // Calculated distance in km
)
