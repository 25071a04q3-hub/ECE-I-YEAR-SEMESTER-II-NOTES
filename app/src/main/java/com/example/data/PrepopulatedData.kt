package com.example.data

object PrepopulatedData {
    val subjects = listOf(
        SubjectConfig("ODELTVC", "Ord. Diff Eq, Laplace, Vector Calc", "Mathematics for engineering focusing on differential equations and vector calculus.", 0xFF1976D2), // Blue
        SubjectConfig("CFE", "Chemistry For Engineers", "Fundamental concepts of chemistry relevant to engineering practice.", 0xFF388E3C), // Green
        SubjectConfig("EDC", "Electronic Devices and Circuits", "Study of semiconductor devices and basic electronic circuits.", 0xFFD32F2F), // Red
        SubjectConfig("IEE", "Intro. to Electrical Engineering", "Basic principles of electrical circuits, machines, and power systems.", 0xFFFBC02D), // Yellow
        SubjectConfig("DSA", "Data Structures and Algorithms", "Core computer science concepts for organizing and processing data.", 0xFF7B1FA2), // Purple
        SubjectConfig("ES", "Environmental Sciences", "Study of environmental systems and human impact.", 0xFF00796B) // Teal
    )
}

data class SubjectConfig(
    val code: String,
    val title: String,
    val description: String,
    val colorValue: Long
)
