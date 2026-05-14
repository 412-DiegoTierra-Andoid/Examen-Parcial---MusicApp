package com.tierra.tierramusicapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
 * Card blanca individual con esquinas redondeadas y sombra suave.
 * Igual al diseño del mock — cada álbum es su propia tarjeta separada.
 */
@Composable
fun RecentlyPlayedItem(album: Album, onClick: () -> Unit, modifier: Modifier = Modifier) {
    // Card contenedora — fondo blanco, esquinas 16dp, sombra sutil
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)               // margen del borde — se ve el fondo lavanda
            .shadow(elevation = 3.dp, shape = RoundedCornerShape(16.dp), clip = false)
            .background(color = Color.White, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail cuadrado redondeado
        SubcomposeAsyncImage(
            model              = album.getCoverUrl(),
            contentDescription = album.title,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp)),
            loading = {
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(Color(0xFF7C3AED).copy(.20f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.MusicNote,
                        null,
                        tint     = Color.White.copy(.5f),
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            error = {
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    placeholderColor(album.id),
                                    placeholderColor(album.id).copy(.7f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        album.title.take(1).uppercase(),
                        color      = Color.White,
                        fontSize   = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )

        Spacer(Modifier.width(14.dp))

        // Texto
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text       = album.title,
                fontWeight = FontWeight.SemiBold,
                fontSize   = 14.sp,
                color      = Color(0xFF1A0A2E),
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text     = "${album.artist} • Popular Song",
                fontSize = 12.sp,
                color    = Color(0xFF9E9E9E),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Tres puntos
        IconButton(onClick = {}, modifier = Modifier.size(36.dp)) {
            Icon(
                Icons.Filled.MoreVert,
                "Más opciones",
                tint     = Color(0xFFBDBDBD),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
