package com.example.calories.domain.model

import androidx.room.Entity


@Entity()
data class Product (
    val id:Int,
    val name:Int,
    val protein:Long,
    val fats:Long,
    val carb:Long,
    val calories:Long
)
