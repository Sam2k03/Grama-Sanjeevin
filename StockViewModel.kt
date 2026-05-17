package com.example.gramasanjeevini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gramasanjeevini.data.model.StockItem
import com.example.gramasanjeevini.data.repository.PharmacyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StockViewModel(private val repository: PharmacyRepository) : ViewModel() {

    private val _stockItems = MutableStateFlow<List<StockItem>>(emptyList())
    val stockItems: StateFlow<List<StockItem>> = _stockItems

    fun loadStock(pharmacyId: String) {
        viewModelScope.launch {
            _stockItems.value = repository.getStockForPharmacy(pharmacyId)
        }
    }

    fun updateStock(stockItem: StockItem) {
        viewModelScope.launch {
            repository.updateStock(stockItem)
            loadStock(stockItem.pharmacyId)
        }
    }
}
