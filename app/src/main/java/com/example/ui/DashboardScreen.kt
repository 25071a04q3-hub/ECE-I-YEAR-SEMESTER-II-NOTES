package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BgColor = Color(0xFFFEF7FF)
val TextPrimary = Color(0xFF1D1B20)
val TextSecondary = Color(0xFF49454F)
val PrimaryContainer = Color(0xFFE8DEF8)
val SearchBg = Color(0xFFF3EDF7)
val SearchBorder = Color(0xFFCAC4D0)
val ViewAllText = Color(0xFF6750A4)

data class SubjectVisual(
    val code: String,
    val title: String,
    val bgColor: Color,
    val iconColor: Color,
    val icon: ImageVector,
    val progress: Float
)

val subjectVisuals = listOf(
    SubjectVisual("ODELTVC", "Maths & Calculus", Color(0xFFE3F2FD), Color(0xFF1D4ED8), Icons.Filled.Calculate, 0.85f),
    SubjectVisual("CFE", "Chemistry", Color(0xFFE8F5E9), Color(0xFF15803D), Icons.Filled.Science, 0.40f),
    SubjectVisual("EDC", "Devices & Circuits", Color(0xFFFFF3E0), Color(0xFFC2410C), Icons.Filled.Memory, 0.65f),
    SubjectVisual("DSA", "Data Structures", Color(0xFFF3E5F5), Color(0xFF7E22CE), Icons.Filled.DataObject, 0.92f),
    SubjectVisual("IEE", "Electrical Eng", Color(0xFFFFFDE7), Color(0xFFA16207), Icons.Filled.ElectricBolt, 0.25f),
    SubjectVisual("ES", "Enviro Science", Color(0xFFE0F2F1), Color(0xFF0F766E), Icons.Filled.Eco, 0.10f)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: MainViewModel,
    onSubjectClick: (String) -> Unit,
    onNoteClick: (Int) -> Unit,
    onSearchClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = BgColor,
        bottomBar = { CustomBottomNavigation() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "VNRVJIET Hub",
                        color = TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.5).sp
                    )
                    Text(
                        "ECE First Year • Section B",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(PrimaryContainer)
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("RK", color = TextPrimary, fontWeight = FontWeight.Medium)
                }
            }

            // Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(50))
                        .background(SearchBg)
                        .border(1.dp, SearchBorder, RoundedCornerShape(50))
                        .clickable { onSearchClick() }
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "Search subject notes...",
                        color = TextSecondary,
                        fontSize = 14.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        Icons.Filled.Mic,
                        contentDescription = "Search by voice",
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Section Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Subject Repository",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    "View All",
                    color = ViewAllText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { }
                )
            }

            // Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(subjectVisuals) { subject ->
                    SubjectCard(subject) {
                        onSubjectClick(subject.code)
                    }
                }
            }
        }
    }
}

@Composable
fun SubjectCard(subject: SubjectVisual, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = subject.bgColor),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White.copy(alpha = 0.6f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        subject.icon,
                        contentDescription = null,
                        tint = subject.iconColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    subject.code,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    subject.title,
                    fontSize = 10.sp,
                    color = subject.iconColor.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Column(modifier = Modifier.padding(top = 16.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color.White.copy(alpha = 0.4f))
                    
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = subject.progress)
                            .height(4.dp)
                            .clip(RoundedCornerShape(50))
                            .background(subject.iconColor)
                    )
                }
                Text(
                    "${(subject.progress * 100).toInt()}% Completed",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun CustomBottomNavigation() {
    Surface(
        color = SearchBg,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, SearchBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(PrimaryContainer)
                        .padding(horizontal = 20.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.Filled.Home, contentDescription = "Home", tint = TextPrimary)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Home", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            }

            // Saved
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
                    Icon(Icons.Filled.Bookmark, contentDescription = "Saved", tint = TextSecondary)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Saved", fontSize = 10.sp, fontWeight = FontWeight.Medium, color = TextSecondary)
            }

            // Recent
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
                    Icon(Icons.Filled.History, contentDescription = "Recent", tint = TextSecondary)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Recent", fontSize = 10.sp, fontWeight = FontWeight.Medium, color = TextSecondary)
            }

            // Profile
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
                    Icon(Icons.Filled.Person, contentDescription = "Profile", tint = TextSecondary)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Profile", fontSize = 10.sp, fontWeight = FontWeight.Medium, color = TextSecondary)
            }
        }
    }
}
