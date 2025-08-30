package com.example.myhotelappfinal.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rooms")
data class RoomEntity(
    @PrimaryKey(autoGenerate = true) val roomId: Int = 0,
    val type: String,
    val price: Double,
    val available: Boolean
)
