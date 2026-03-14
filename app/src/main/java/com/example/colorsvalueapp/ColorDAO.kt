package com.example.colorsvalueapp

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ColorDAO {
    @Query("SELECT * FROM ColorsTable")
     fun getAll(): List<ColorEntity>

     @Query("SELECT * FROM ColorsTable Where id=:id")
     suspend fun getColorById(id:Int): ColorEntity

    @Query("SELECT * FROM ColorsTable Where name= :name ")
     fun geColorByName(name:String): LiveData<ColorEntity>

    @Query("SELECT * FROM ColorsTable WHERE hexcode=:hex")
     fun getColorByHex(hex:String): LiveData<ColorEntity>

    @Insert
    suspend fun insert(vararg users: ColorEntity)

    @Delete
    suspend fun delete(user: ColorEntity)


}