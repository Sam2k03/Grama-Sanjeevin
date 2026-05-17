package com.example.gramasanjeevini.data

import com.example.gramasanjeevini.data.model.Medicine
import com.example.gramasanjeevini.data.model.Pharmacy
import com.example.gramasanjeevini.data.model.StockItem
import com.google.firebase.firestore.FirebaseFirestore

object MockDataGenerator {
    fun populateMockData(db: FirebaseFirestore) {
        val pharmacies = listOf(
            Pharmacy("p1", "Grama Pharmacy A", "Village A", 12.9716, 77.5946, "9876543210"),
            Pharmacy("p2", "Sanjeevini Medicals B", "Village B", 12.9816, 77.6046, "9876543211"),
            Pharmacy("p3", "Rural Health Care C", "Village C", 12.9916, 77.6146, "9876543212")
        )

        val medicines = listOf(
            Medicine("m1", "Insulin", "Long-acting insulin", true, "Used for diabetes"),
            Medicine("m2", "Snake Venom Antidote", "Polyvalent ASV", true, "Critical for snake bites"),
            Medicine("m3", "Paracetamol", "Acetaminophen", false, "Common painkiller"),
            Medicine("m4", "Metformin", "Anti-diabetic", false, "Generic sugar medicine")
        )

        val stocks = listOf(
            StockItem("s1", "p1", "m1", 10, System.currentTimeMillis() + 864000000, 0),
            StockItem("s2", "p2", "m2", 5, System.currentTimeMillis() + 864000000, 0),
            StockItem("s3", "p3", "m1", 2, System.currentTimeMillis() + 172800000, 20), // Near expiry
            StockItem("s4", "p1", "m3", 100, System.currentTimeMillis() + 864000000, 0)
        )

        pharmacies.forEach { db.collection("pharmacies").document(it.id).set(it) }
        medicines.forEach { db.collection("medicines").document(it.id).set(it) }
        stocks.forEach { db.collection("stock").document(it.id).set(it) }
    }
}
