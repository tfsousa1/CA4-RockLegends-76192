package com.example.ca4rocklegends

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ca4rocklegends.ui.theme.CA4RockLegendsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CA4RockLegendsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RockLegendsApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Main composable function controlling the app navigation between two screens
@Composable
fun RockLegendsApp(modifier: Modifier = Modifier) {

    // Stores the currently selected song for the detail screen
    var selectedSong by remember { mutableStateOf<Song?>(null) }

    if (selectedSong == null) {
        RockPlaylistScreen(
            modifier = modifier,
            onViewDetails = { song ->
                selectedSong = song
            }
        )
    } else {
        SongDetailScreen(
            song = selectedSong!!,
            modifier = modifier,
            onBackClick = {
                selectedSong = null
            }
        )
    }
}

// Main screen showing the list of songs, delete buttons and add-song form
@Composable
fun RockPlaylistScreen(
    modifier: Modifier = Modifier,
    onViewDetails: (Song) -> Unit
) {
    // List of songs shown in the app
    val songList = remember {
        mutableStateListOf(
            Song("Interstate Love Song", "Stone Temple Pilots", "1994", true),
            Song("Back In Black", "AC/DC", "1980", true),
            Song("Black Hole Sun", "Soundgarden", "1994", false),
            Song("Alive", "Pearl Jam", "1991", false),
            Song("Paranoid", "Black Sabbath", "1970", false)
        )
    }

    // Form state for adding a new song
    var titleInput by remember { mutableStateOf("") }
    var artistInput by remember { mutableStateOf("") }
    var yearInput by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Rock Legends Playlist",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Classic rock songs",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Delete songs from the list or add a new one below.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Displays each song inside a card
        songList.forEach { song ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = song.title,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Artist: ${song.artist}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "Year: ${song.year}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Delete button removes the selected song from the list
                        Button(
                            onClick = { songList.remove(song) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Delete")
                        }

                        // Only selected songs will show the View Details button
                        if (song.hasDetails) {
                            Spacer(modifier = Modifier.padding(4.dp))

                            Button(
                                onClick = { onViewDetails(song) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("View Details")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add a new song",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = titleInput,
            onValueChange = { titleInput = it },
            label = { Text("Song Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = artistInput,
            onValueChange = { artistInput = it },
            label = { Text("Artist") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = yearInput,
            onValueChange = { yearInput = it },
            label = { Text("Year") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Adds a new song only when all three fields are completed
        Button(
            onClick = {
                if (titleInput.isBlank() || artistInput.isBlank() || yearInput.isBlank()) {
                    errorText = "Please complete all fields."
                } else {
                    songList.add(
                        Song(
                            title = titleInput,
                            artist = artistInput,
                            year = yearInput,
                            hasDetails = false
                        )
                    )

                    titleInput = ""
                    artistInput = ""
                    yearInput = ""
                    errorText = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Song")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (errorText.isNotEmpty()) {
            Text(
                text = errorText,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

// Preview used to display the main screen inside Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RockLegendsAppPreview() {
    CA4RockLegendsTheme {
        RockLegendsApp()
    }
}