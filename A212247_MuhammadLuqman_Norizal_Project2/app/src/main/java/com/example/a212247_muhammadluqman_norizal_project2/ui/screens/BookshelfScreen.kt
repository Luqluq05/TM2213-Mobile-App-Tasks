package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.EmptyState
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.StudyBottomBar
import com.example.a212247_muhammadluqman_norizal_project2.ui.navigation.StudySaplingRoutes

// SCREEN 8: My Bookshelf. The user's private list of study books, saved in Room
// (works offline). New books are added from the Scan Book screen.
@Composable
fun BookshelfScreen(
    studyViewModel: StudyViewModel,
    onNavigate: (String) -> Unit,
    onScanBook: () -> Unit,
    onOpenCommunity: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current

    Scaffold(
        containerColor = colors.background,
        bottomBar = { StudyBottomBar(StudySaplingRoutes.BOOKSHELF, onNavigate) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text("My bookshelf", style = MaterialTheme.typography.headlineMedium, color = colors.onBackground)
            Text(
                text = "Books and references for your studies.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp)
            )

            Button(
                onClick = onScanBook,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary)
            ) {
                Icon(Icons.Filled.QrCodeScanner, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Scan a book")
            }
            OutlinedButton(
                onClick = onOpenCommunity,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Icon(Icons.Filled.Groups, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Community Shelf")
            }

            if (studyViewModel.books.isEmpty()) {
                EmptyState(
                    emoji = "📚",
                    title = "Your bookshelf is empty",
                    message = "Scan a textbook's barcode to add it here.",
                    modifier = Modifier.padding(top = 32.dp)
                )
            } else {
                Column(
                    modifier = Modifier.padding(top = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    studyViewModel.books.forEach { book ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                BookCover(book.coverUrl, Modifier.size(width = 50.dp, height = 75.dp))
                                Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                                    Text(book.title, style = MaterialTheme.typography.titleMedium, color = colors.onSurface)
                                    Text(book.author, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
                                }
                                // Recommend = push this book to Firebase Firestore.
                                IconButton(onClick = {
                                    studyViewModel.recommendBook(book) { message ->
                                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                    }
                                }) {
                                    Icon(Icons.Filled.Share, contentDescription = "Recommend book", tint = colors.primary)
                                }
                                IconButton(onClick = { studyViewModel.deleteBook(book.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete book", tint = colors.error)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
