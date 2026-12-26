package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.example.a212247_muhammadluqman_norizal_project2.data.CommunityBook
import com.example.a212247_muhammadluqman_norizal_project2.ui.components.EmptyState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// SCREEN 9: Community Shelf. Books recommended by ALL students, loaded live from Firebase Firestore.
// The same book is shown ONCE with a count ("Recommended by 3 students").
// Tap the count to see who recommended it.
@Composable
fun CommunityShelfScreen(
    studyViewModel: StudyViewModel,
    onBack: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current
    val dateFormat = SimpleDateFormat("d MMM yyyy", Locale.getDefault())

    // The group of recommendations whose names are shown in the dialog (null = dialog closed).
    var shownGroup by remember { mutableStateOf<List<CommunityBook>?>(null) }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(colors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = "‹  Back",
            color = colors.primary,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.clickable { onBack() }
        )
        Text(
            text = "Community Shelf",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.onBackground,
            modifier = Modifier.padding(top = 24.dp)
        )
        Text(
            text = "Study books recommended by other students. Sharing knowledge supports quality education for all.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp, bottom = 16.dp)
        )

        if (studyViewModel.communityError.isNotBlank()) {
            Text(studyViewModel.communityError, color = colors.error)
        }

        val groups = studyViewModel.groupedCommunityBooks
        if (groups.isEmpty()) {
            EmptyState(
                emoji = "🌍",
                title = "No recommendations yet",
                message = "Share a book from My Bookshelf to start the Community Shelf.",
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                groups.forEach { group ->
                    val book = group.first()                 // same ISBN, so any one has the book info
                    val count = group.size
                    val alreadySaved = studyViewModel.isBookSaved(book.isbn)
                    val recommendedByMe = studyViewModel.isRecommendedByMe(book.isbn)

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
                                Text(
                                    text = "Recommended by $count " + if (count == 1) "student" else "students",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = colors.primary,
                                    textDecoration = TextDecoration.Underline,
                                    modifier = Modifier.padding(top = 4.dp).clickable { shownGroup = group }
                                )
                            }
                            // Save to my bookshelf (Room). Filled icon = already saved.
                            IconButton(onClick = {
                                if (alreadySaved) {
                                    Toast.makeText(context, "Already in My Bookshelf", Toast.LENGTH_SHORT).show()
                                } else {
                                    studyViewModel.saveCommunityBook(book)
                                    Toast.makeText(context, "Saved to My Bookshelf", Toast.LENGTH_SHORT).show()
                                }
                            }) {
                                Icon(
                                    imageVector = if (alreadySaved) Icons.Filled.BookmarkAdded else Icons.Filled.BookmarkAdd,
                                    contentDescription = if (alreadySaved) "Already saved" else "Save to my bookshelf",
                                    tint = colors.primary
                                )
                            }
                            // Only shown if I am one of the recommenders: removes MY recommendation only.
                            if (recommendedByMe) {
                                IconButton(onClick = { studyViewModel.removeMyRecommendation(book.isbn) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Remove my recommendation", tint = colors.error)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Dialog: who recommended this book?
    shownGroup?.let { group ->
        AlertDialog(
            onDismissRequest = { shownGroup = null },
            title = { Text(group.first().title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    group.forEach { rec ->
                        val me = if (rec.ownerUid == studyViewModel.currentUid) " (you)" else ""
                        Text("• ${rec.recommendedBy}$me · ${dateFormat.format(Date(rec.timestamp))}")
                    }
                }
            },
            confirmButton = { TextButton(onClick = { shownGroup = null }) { Text("Close") } }
        )
    }
}
