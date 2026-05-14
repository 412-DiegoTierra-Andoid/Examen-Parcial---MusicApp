package com.tierra.tierramusicapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.tierra.tierramusicapp.model.Album

/**
 * Card individual blanca con esquinas redondeadas en los 4 lados — igual que Recently Played.
 */
@Composable
fun TrackItem(album: Album, trackNumber: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(elevation = 3.dp, shape = RoundedCornerShape(16.dp), clip = false)
            .background(color = Color.White, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail
        SubcomposeAsyncImage(
            model              = album.getCoverUrl(),
            contentDescription = "${album.title} Track $trackNumber",
            contentScale       = ContentScale.Crop,
            modifier           = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(10.dp)),
            loading = {
                Box(
                    Modifier.fillMaxSize().background(Color(0xFF7C3AED).copy(.20f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.MusicNote, null, tint = Color.White.copy(.5f), modifier = Modifier.size(22.dp))
                }
            },
            error = {
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.linearGradient(listOf(placeholderColor(album.id), placeholderColor(album.id).copy(.7f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(album.title.take(1).uppercase(), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        )

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text       = "${album.title} • Track $trackNumber",
                fontWeight = FontWeight.SemiBold,
                fontSize   = 13.sp,
                color      = Color(0xFF1A0A2E),
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text     = album.artist,
                fontSize = 12.sp,
                color    = Color(0xFF9E9E9E)
            )
        }

        IconButton(onClick = {}, modifier = Modifier.size(36.dp)) {
            Icon(Icons.Filled.MoreVert, "Más", tint = Color(0xFFBDBDBD), modifier = Modifier.size(20.dp))
        }
    }
}
