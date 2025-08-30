package com.example.myhotelappfinal.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "service_reservations")
data class ServiceReservation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val serviceId: Int,
    val date: String
)
