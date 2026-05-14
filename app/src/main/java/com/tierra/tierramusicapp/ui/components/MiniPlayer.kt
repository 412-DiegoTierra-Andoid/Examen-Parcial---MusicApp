package com.tierra.tierramusicapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.tierra.tierramusicapp.viewmodel.PlayerViewModel

/**
 * Mini reproductor fijo en la parte inferior.
 * Fondo: #1E0A3C (morado muy oscuro), botón play: círculo blanco.
 * Diseño idéntico al mock de referencia.
 */
@Composable
fun MiniPlayer(playerViewModel: PlayerViewModel, modifier: Modifier = Modifier) {
    val currentAlbum by playerViewModel.currentAlbum.collectAsState()
    val isPlaying    by playerViewModel.isPlaying.collectAsState()

    currentAlbum?.let { album ->
        Row(
            modifier = modifier
                .fillMaxWidth()
                .background(Color(0xFF1E0A3C))
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Thumbnail
            SubcomposeAsyncImage(
                model              = album.getCoverUrl(),
                contentDescription = album.title,
                contentScale       = ContentScale.Crop,
                modifier           = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(10.dp)),
                loading = {
                    Box(
                        Modifier.fillMaxSize().background(Color(0xFF7C3AED).copy(.4f)),
                        contentAlignment = Alignment.Center
                    ) { Icon(Icons.Filled.MusicNote, null, tint = Color.White.copy(.6f), modifier = Modifier.size(24.dp)) }
                },
                error = {
                    Box(
                        Modifier.fillMaxSize().background(
                            Brush.verticalGradient(listOf(placeholderColor(album.id), placeholderColor(album.id).copy(.7f)))
                        ),
                        contentAlignment = Alignment.Center
                    ) { Text(album.title.take(1).uppercase(), color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                }
            )

            Spacer(Modifier.width(12.dp))

            // Título y artista
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text       = album.title,
                    color      = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp,
                    maxLines   = 1,
                    overflow   = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text     = album.artist,
                    color    = Color.White.copy(.65f),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Botón Play/Pause circular blanco
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { playerViewModel.togglePlayPause() }
            ) {
                Icon(
                    imageVector        = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint               = Color(0xFF1E0A3C),
                    modifier           = Modifier.size(26.dp)
                )
            }
        }
    }
}
