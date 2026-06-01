package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.DatabaseProvider
import com.example.data.NotesRepository
import com.example.ui.DashboardScreen
import com.example.ui.MainViewModel
import com.example.ui.MainViewModelFactory
import com.example.ui.NoteDetailScreen
import com.example.ui.SearchScreen
import com.example.ui.SubjectScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val dao = DatabaseProvider.getDatabase(this).noteDao()
    val repository = NotesRepository(dao)

    setContent {
      MyApplicationTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val navController = rememberNavController()
            val viewModel: MainViewModel = viewModel(factory = MainViewModelFactory(repository))

            NavHost(navController = navController, startDestination = "dashboard") {
                composable("dashboard") {
                    DashboardScreen(
                        viewModel = viewModel,
                        onSubjectClick = { code -> navController.navigate("subject/$code") },
                        onNoteClick = { id -> navController.navigate("note/$id") },
                        onSearchClick = { navController.navigate("search") }
                    )
                }
                composable("subject/{code}") { backStackEntry ->
                    val code = backStackEntry.arguments?.getString("code") ?: return@composable
                    SubjectScreen(
                        subjectCode = code,
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() },
                        onNoteClick = { id -> navController.navigate("note/$id") }
                    )
                }
                composable("note/{id}") { backStackEntry ->
                    val idStr = backStackEntry.arguments?.getString("id") ?: return@composable
                    val id = idStr.toIntOrNull() ?: return@composable
                    NoteDetailScreen(
                        noteId = id,
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() }
                    )
                }
                composable("search") {
                    SearchScreen(
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() },
                        onNoteClick = { id -> navController.navigate("note/$id") }
                    )
                }
            }
        }
      }
    }
  }
}

