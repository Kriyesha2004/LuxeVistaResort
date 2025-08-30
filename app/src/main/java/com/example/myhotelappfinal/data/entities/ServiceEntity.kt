package com.example.myhotelappfinal.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "services")
data class ServiceEntity(
    @PrimaryKey(autoGenerate = true) val serviceId: Int = 0,
    val name: String,
    val price: Double
)

