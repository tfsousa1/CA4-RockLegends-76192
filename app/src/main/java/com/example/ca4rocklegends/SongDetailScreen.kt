package com.example.ca4rocklegends

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color

// Composable function used to display a second screen with song details
@Composable
fun SongDetailScreen(
    song: Song,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = song.title,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Artist: ${song.artist}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Year: ${song.year}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Display image depending on the selected song
        if (song.title == "Interstate Love Song") {
            Image(
                painter = painterResource(id = R.drawable.stp),
                contentDescription = "Stone Temple Pilots image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Stone Temple Pilots were an American rock band associated with the 1990s alternative rock movement. Interstate Love Song is one of their best-known tracks and became one of the defining songs of the decade."
            )
        }

        if (song.title == "Back In Black") {
            Image(
                painter = painterResource(id = R.drawable.acdc),
                contentDescription = "AC/DC image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "AC/DC are one of the most influential hard rock bands in music history. Back In Black is one of their most successful songs and remains a classic rock anthem."
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF55679C)
            )
        ) {
            Text("Back")
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SongDetailPreview() {
    SongDetailScreen(
        song = Song(
            title = "Back In Black",
            artist = "AC/DC",
            year = "1980",
            hasDetails = true
        ),
        onBackClick = {}
    )
}