package com.example.myhotelappfinal.data.dao

import androidx.room.*
import com.example.myhotelappfinal.data.entities.ServiceReservation

@Dao
interface ServiceReservationDao {
    @Insert suspend fun insert(reservation: ServiceReservation): Long

    @Query("SELECT * FROM service_reservations WHERE userId = :userId")
    suspend fun getReservationsForUser(userId: Int): List<ServiceReservation>
}
