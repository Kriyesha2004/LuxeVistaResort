package com.example.myhotelappfinal.data.dao

import androidx.room.*
import com.example.myhotelappfinal.data.entities.RoomEntity

@Dao
interface RoomDao {
    @Insert suspend fun insert(room: RoomEntity): Long

    @Query("SELECT * FROM rooms WHERE available = 1")
    suspend fun getAvailableRooms(): List<RoomEntity>

    @Query("SELECT * FROM rooms WHERE roomId = :id")
    suspend fun getRoomById(id: Int): RoomEntity?
}
