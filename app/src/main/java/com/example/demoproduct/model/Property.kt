package com.example.demoproduct.model

data class Property(
    val id: Int,
    val projectName: String,
    val unitCode: String,
    val location: String,
    val progress: Int,
    val stage: String,
    val image: String
)