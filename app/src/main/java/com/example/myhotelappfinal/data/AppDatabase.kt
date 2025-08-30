package com.example.myhotelappfinal.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myhotelappfinal.data.dao.*
import com.example.myhotelappfinal.data.entities.*

@Database(
    entities = [User::class, RoomEntity::class, Booking::class, ServiceEntity::class, ServiceReservation::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun roomDao(): RoomDao
    abstract fun bookingDao(): BookingDao
    abstract fun serviceDao(): ServiceDao
    abstract fun serviceReservationDao(): ServiceReservationDao
}
