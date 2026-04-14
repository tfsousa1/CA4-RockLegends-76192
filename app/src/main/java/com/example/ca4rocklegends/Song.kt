package com.example.ca4rocklegends

// Data class used to represent each rock song in the application
data class Song(
    val title: String,
    val artist: String,
    val year: String,
    val hasDetails: Boolean = false
)

