package com.example.data

class NotesRepository(private val noteDao: NoteDao) {
    val allNotes = noteDao.getAllNotes()
    val bookmarkedNotes = noteDao.getBookmarkedNotes()
    val recentlyViewedNotes = noteDao.getRecentlyViewedNotes()

    fun getNotesBySubject(code: String) = noteDao.getNotesBySubject(code)
    
    fun getNoteById(id: Int) = noteDao.getNoteById(id)
    
    fun searchNotes(query: String) = noteDao.searchNotes(query)

    suspend fun insertNotes(notes: List<NoteEntity>) = noteDao.insertNotes(notes)

    suspend fun toggleBookmark(id: Int, currentStatus: Boolean) = noteDao.updateBookmarkStatus(id, !currentStatus)

    suspend fun markAsRead(id: Int) = noteDao.updateLastAccessed(id, System.currentTimeMillis())
    
    suspend fun getNotesCount(): Int = noteDao.getNotesCount()
}
