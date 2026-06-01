package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectCode: String,
    val chapterCode: String,
    val chapterTitle: String,
    val title: String,
    val content: String,
    val isBookmarked: Boolean = false,
    val lastAccessedTime: Long = 0L,
    val downloadUrl: String = "",
    val readCount: Int = 0
)
