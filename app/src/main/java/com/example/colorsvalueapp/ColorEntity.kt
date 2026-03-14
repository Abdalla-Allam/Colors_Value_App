package com.example.colorsvalueapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ColorsTable")
data class ColorEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val name: String,
    val hexcode: String

) {
}