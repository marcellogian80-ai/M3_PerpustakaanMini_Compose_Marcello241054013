package com.gian.perpustakaanmini.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gian.perpustakaanmini.data.sampleBooks
import com.gian.perpustakaanmini.ui.theme.BookDetailScreen
import com.gian.perpustakaanmini.ui.theme.BookListScreen

@Composable
fun LibraryNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "books") {
        composable("books") {
            BookListScreen(
                books = sampleBooks,
                onBookClick = { id -> navController.navigate("detail/$id") }
            )
        }
        composable(
            route = "detail/{bookId}",
            arguments = listOf(navArgument("bookId") {
                type = NavType.StringType
            })
        ) { entry ->
            val id = entry.arguments?.getString("bookId")
            val book = sampleBooks.firstOrNull { it.id == id }
            BookDetailScreen(book, onBack = { navController.popBackStack() })
        }
    }
}
