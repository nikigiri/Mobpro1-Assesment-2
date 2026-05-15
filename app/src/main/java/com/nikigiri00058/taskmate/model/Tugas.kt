package com.nikigiri00058.taskmate.model

import androidx.room.Entity
import androidx.room.PrimaryKey

    @Entity(tableName = "tugas")
    data class Tugas(
        @PrimaryKey(autoGenerate = true)
        val id: Long = 0L,
        val judul: String,
        val deskripsi: String,
        val deadline: String,
        val prioritas: String,
        val tanggal : String,
        val isDeleted: Boolean = false
    )
