package com.example.colorsvalueapp

import android.content.Context
import android.graphics.Color
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlin.math.PI

@Database(entities = [ColorEntity::class], version = 1)
abstract class ColorDatabase : RoomDatabase(){
    abstract fun colorDAO(): ColorDAO
    companion object{
        @Volatile
        private var INSTANCE: ColorDatabase?=null
        fun getInstance(context: Context): ColorDatabase{
            return INSTANCE?: synchronized(this){
                INSTANCE?: Room.databaseBuilder(
                    context.applicationContext,
                    ColorDatabase::class.java,
                    "color_database"
                ).fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE=it }
            }
        }
    }
}