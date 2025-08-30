package com.example.myhotelappfinal.data.dao

import androidx.room.*
import com.example.myhotelappfinal.data.entities.Booking

@Dao
interface BookingDao {
    @Insert suspend fun insert(booking: Booking): Long

    @Query("SELECT * FROM bookings WHERE userId = :userId")
    suspend fun getBookingsForUser(userId: Int): List<Booking>
}


