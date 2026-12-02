package com.gian.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gian.perpustakaanmini.model.Book

@Composable
fun BookDetailScreen(book: Book?, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Kembali ke daftar") }

        if (book == null) {
            Text("Buku tidak ditemukan")
        } else {
            Text("Detail Buku", style = MaterialTheme.typography.headlineSmall)
            Text("ID: ${book.id}")
            Text("Judul: ${book.title}")
            Text("Penulis: ${book.author}")
            Text("Kategori: ${book.category}")
            Text("Stok: ${book.stock}")
        }
    }
}
