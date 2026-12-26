package com.example.a212247_muhammadluqman_norizal_project2.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.a212247_muhammadluqman_norizal_project2.StudyViewModel
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning

// SCREEN 7: Scan Book.
// SENSOR: the phone camera scans the ISBN barcode on the back of a book (ML Kit).
// WEB API: the ISBN is sent to Open Library, which returns the title, author and cover.
// ROOM: "Save to My Bookshelf" stores the book on the device.
@Composable
fun ScanBookScreen(
    studyViewModel: StudyViewModel,
    onBack: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current
    var isbnInput by remember { mutableStateOf("") }

    // Clear the old search result when the user leaves this screen.
    DisposableEffect(Unit) {
        onDispose { studyViewModel.clearBookSearch() }
    }

    // Opens the camera scanner. Book barcodes use the EAN-13 format (the ISBN).
    fun startCameraScan() {
        val options = GmsBarcodeScannerOptions.Builder()
            .setBarcodeFormats(Barcode.FORMAT_EAN_13)
            .build()
        GmsBarcodeScanning.getClient(context, options)
            .startScan()
            .addOnSuccessListener { barcode ->
                val isbn = barcode.rawValue ?: ""
                isbnInput = isbn
                studyViewModel.fetchBook(isbn)        // straight to the API
            }
            .addOnFailureListener {
                Toast.makeText(context, "Scanner not available: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        // (If the user presses back in the scanner, nothing happens.)
    }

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
            text = "Scan a book",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.onBackground,
            modifier = Modifier.padding(top = 24.dp)
        )
        Text(
            text = "Scan the barcode on the back of a textbook to add it to your bookshelf.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
        )

        Button(
            onClick = { startCameraScan() },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary)
        ) {
            Icon(Icons.Filled.QrCodeScanner, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Scan ISBN with camera")
        }

        // Backup: type the ISBN (useful on an emulator without a camera).
        Text(
            text = "or type the ISBN",
            style = MaterialTheme.typography.bodySmall,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = isbnInput,
                onValueChange = { isbnInput = it },
                label = { Text("ISBN") },
                placeholder = { Text("e.g. 9780140328721") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedButton(
                onClick = { studyViewModel.fetchBook(isbnInput) },
                modifier = Modifier.padding(start = 8.dp)
            ) { Text("Find") }
        }

        // ----- Result area: loading / error / book found -----
        when {
            studyViewModel.isSearching -> {
                CircularProgressIndicator(
                    modifier = Modifier.padding(top = 32.dp).align(Alignment.CenterHorizontally)
                )
            }
            studyViewModel.searchError.isNotBlank() -> {
                Text(
                    text = studyViewModel.searchError,
                    color = colors.error,
                    modifier = Modifier.padding(top = 20.dp)
                )
            }
            studyViewModel.foundBook != null -> {
                val book = studyViewModel.foundBook!!
                Card(
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = colors.surfaceContainerLowest)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        BookCover(book.coverUrl, Modifier.size(width = 80.dp, height = 120.dp))
                        Column(modifier = Modifier.padding(start = 16.dp)) {
                            Text(book.title, style = MaterialTheme.typography.titleMedium, color = colors.onSurface)
                            Text(book.author, style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
                            Text("Published: ${book.publishDate}", style = MaterialTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
                            Text("Pages: ${book.pages ?: "-"}", style = MaterialTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant)
                            Text("ISBN: ${book.isbn}", style = MaterialTheme.typography.bodySmall,
                                color = colors.onSurfaceVariant)
                        }
                    }
                }
                val alreadySaved = studyViewModel.isBookSaved(book.isbn)
                Button(
                    onClick = {
                        studyViewModel.saveFoundBook()
                        Toast.makeText(context, "Saved to My Bookshelf", Toast.LENGTH_SHORT).show()
                        onBack()
                    },
                    enabled = !alreadySaved,          // greyed out if the book is already saved
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary)
                ) { Text(if (alreadySaved) "Already in My Bookshelf ✓" else "Save to My Bookshelf") }
            }
        }
    }
}

// Book cover picture loaded from the internet (Coil). Shows a 📘 if there is no cover.
@Composable
fun BookCover(coverUrl: String?, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    if (coverUrl == null) {
        Column(
            modifier = modifier.clip(RoundedCornerShape(8.dp)).background(colors.surfaceVariant),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) { Text("📘", style = MaterialTheme.typography.headlineMedium) }
    } else {
        AsyncImage(
            model = coverUrl,
            contentDescription = "Book cover",
            contentScale = ContentScale.Crop,
            modifier = modifier.clip(RoundedCornerShape(8.dp))
        )
    }
}
