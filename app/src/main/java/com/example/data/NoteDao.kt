package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE subjectCode = :code")
    fun getNotesBySubject(code: String): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE isBookmarked = 1")
    fun getBookmarkedNotes(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes ORDER BY lastAccessedTime DESC LIMIT 5")
    fun getRecentlyViewedNotes(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun getNoteById(id: Int): Flow<NoteEntity?>

    @Query("SELECT * FROM notes WHERE title LIKE '%' || :query || '%' OR content LIKE '%' || :query || '%'")
    fun searchNotes(query: String): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotes(notes: List<NoteEntity>)

    @Query("UPDATE notes SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: Int, isBookmarked: Boolean)

    @Query("UPDATE notes SET lastAccessedTime = :timestamp, readCount = readCount + 1 WHERE id = :id")
    suspend fun updateLastAccessed(id: Int, timestamp: Long)

    @Query("SELECT COUNT(*) FROM notes")
    suspend fun getNotesCount(): Int
}
