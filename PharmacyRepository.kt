package com.example.gramasanjeevini.data.repository

import com.example.gramasanjeevini.data.model.Medicine
import com.example.gramasanjeevini.data.model.Pharmacy
import com.example.gramasanjeevini.data.model.StockItem
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PharmacyRepository(private val db: FirebaseFirestore) {

    suspend fun getPharmacies(): List<Pharmacy> {
        return db.collection("pharmacies")
            .get()
            .await()
            .toObjects(Pharmacy::class.java)
    }

    suspend fun getMedicines(): List<Medicine> {
        return db.collection("medicines")
            .get()
            .await()
            .toObjects(Medicine::class.java)
    }

    suspend fun getStockForPharmacy(pharmacyId: String): List<StockItem> {
        return db.collection("stock")
            .whereEqualTo("pharmacyId", pharmacyId)
            .get()
            .await()
            .toObjects(StockItem::class.java)
    }

    suspend fun searchMedicines(query: String): List<Medicine> {
        // Simple search logic, can be improved with Algolia or similar if needed
        // For now, we fetch all and filter locally for demo purposes
        val allMedicines = getMedicines()
        return allMedicines.filter { 
            it.name.contains(query, ignoreCase = true) || 
            it.genericName.contains(query, ignoreCase = true) 
        }
    }

    suspend fun getStockForMedicine(medicineId: String): List<StockItem> {
        return db.collection("stock")
            .whereEqualTo("medicineId", medicineId)
            .get()
            .await()
            .toObjects(StockItem::class.java)
    }

    suspend fun updateStock(stockItem: StockItem) {
        if (stockItem.id.isEmpty()) {
            val docRef = db.collection("stock").document()
            val newItem = stockItem.copy(id = docRef.id)
            docRef.set(newItem).await()
        } else {
            db.collection("stock").document(stockItem.id).set(stockItem).await()
        }
    }

    suspend fun getLifeSavingMedicines(): List<Medicine> {
        return db.collection("medicines")
            .whereEqualTo("lifeSaving", true)
            .get()
            .await()
            .toObjects(Medicine::class.java)
    }
}
