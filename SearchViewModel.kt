package com.example.gramasanjeevini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gramasanjeevini.data.model.SearchResult
import com.example.gramasanjeevini.data.repository.GeminiRepository
import com.example.gramasanjeevini.data.repository.PharmacyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.math.*

class SearchViewModel(
    private val pharmacyRepository: PharmacyRepository,
    private val geminiRepository: GeminiRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<SearchResult>>(emptyList())
    val searchResults: StateFlow<List<SearchResult>> = _searchResults

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching

    fun search(query: String, userLat: Double, userLng: Double) {
        viewModelScope.launch {
            _isSearching.value = true
            
            // 1. Use GenAI to parse query
            val parsedQuery = geminiRepository.parseMedicineQuery(query)
            
            // 2. Search medicines in Firestore
            val medicines = pharmacyRepository.searchMedicines(parsedQuery)
            
            val allResults = mutableListOf<SearchResult>()
            
            for (medicine in medicines) {
                // 3. Get stock for each medicine
                val stocks = pharmacyRepository.getStockForMedicine(medicine.id)
                val pharmacies = pharmacyRepository.getPharmacies()
                
                for (stock in stocks) {
                    val pharmacy = pharmacies.find { it.id == stock.pharmacyId }
                    if (pharmacy != null) {
                        val distance = calculateDistance(userLat, userLng, pharmacy.latitude, pharmacy.longitude)
                        if (distance <= 20.0) { // 20km radius limit
                            allResults.add(SearchResult(medicine, pharmacy, stock, distance))
                        }
                    }
                }
            }
            
            _searchResults.value = allResults.sortedBy { it.distance }
            _isSearching.value = false
        }
    }

    private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371 // Earth radius in km
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2) + cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLon / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return r * c
    }
}
