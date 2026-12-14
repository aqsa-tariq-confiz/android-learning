package com.example.composeplayground

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.saveable.rememberSaveable

data class Song(val id: Int, val title: String, val artist: String);

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposePlaygroundTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        ProfileCard()
                        SongScreen(modifier = Modifier)
                    }
                }
            }
        }
    }
}


@Composable
fun ProfileCard(modifier: Modifier = Modifier) {
    var isFollowing by rememberSaveable  { mutableStateOf(false) }
    val context = LocalContext.current
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF800080))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar + online dot: a Box stacks its children, like FrameLayout
            Box {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = "Profile picture",
                    modifier = Modifier
                        .size(64.dp)
                        .background(Color(0xFF3DDC84))
                )
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(Color(0xFF4CAF50))
                )
            }

            // Name + email: a Column that takes the leftover width
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            ) {
                Text(
                    text = "Aqsa is making a compose card",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "aqsa.tariq@systemsltd.com",
                    color = Color.LightGray,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Button(onClick = {
                isFollowing = !isFollowing                    // NEW: flip true ↔ false
                Log.d("ProfileCard", "isFollowing = $isFollowing")
                Log.d("profile card in kotlin", "follow button has been clicked")
            }) {
                Text(
                    text = if (isFollowing) "Following" else "Follow",
                    fontWeight = FontWeight.Bold
                )
            }


        }
        Row(
            modifier = Modifier.fillMaxWidth(),

            ) {
            if (isFollowing) {
                Button(onClick = {
                    val intent = Intent(context, ProfileActivity::class.java)
                    context.startActivity(intent)
                    Log.d("isFollowing", "isFollowing value id ${isFollowing}")
                }) {
                    Text(
                        text = "View Profile"
                    )
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun ProfileCardPreview() {
    ProfileCard()
}

@Composable
fun SongRow(song: Song, onClick: () -> Unit, onDelete:()->Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = song.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = song.artist, fontSize = 14.sp)
        }
        IconButton(onClick = onDelete) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete ${song.title}"
            )
        }
    }
}

@Composable
fun SongList(songs: List<Song>, onSongClick: (Song) -> Unit, onDeleteSong: (Song) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(songs, key = { song -> song.id }) { song ->
            SongRow(
                song = song,
                onClick = { onSongClick(song) },
                onDelete = { onDeleteSong(song) }
            )
        }
    }
}

@Composable
fun SongScreen(modifier: Modifier = Modifier) {
    var songs by remember { mutableStateOf(List(50) { i -> Song(i, "Song $i", "Artist $i") }) }
    val context = LocalContext.current
    SongList(
        songs = songs,
        onSongClick = { song -> Log.d("SongList", "Clicked ${song.title}") },
        onDeleteSong = { song ->
            Toast.makeText(context, "Song ${song.id} has been deleted", Toast.LENGTH_SHORT).show()
            songs = songs.filter { it.id != song.id }
        },
        modifier = modifier
    )
}