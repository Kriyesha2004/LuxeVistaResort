package com.example.myhotelappfinal.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val bookingId: Int = 0,
    val userId: Int,
    val roomId: Int,
    val startDate: String,
    val endDate: String
)
