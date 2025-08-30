package com.example.myhotelappfinal.data.dao

import androidx.room.*
import com.example.myhotelappfinal.data.entities.ServiceEntity

@Dao
interface ServiceDao {
    @Insert suspend fun insert(service: ServiceEntity): Long

    @Query("SELECT * FROM services")
    suspend fun getAllServices(): List<ServiceEntity>
}


