package com.tierra.tierramusicapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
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

private val placeholderColors = listOf(
    Color(0xFF6A1B9A), Color(0xFF1565C0), Color(0xFF2E7D32),
    Color(0xFF37474F), Color(0xFFAD1457), Color(0xFF00695C),
    Color(0xFF4527A0), Color(0xFFE65100), Color(0xFF283593), Color(0xFF558B2F)
)

fun placeholderColor(id: String): Color =
    placeholderColors[(id.hashCode() and 0x7FFFFFFF) % placeholderColors.size]

/**
 * Tarjeta grande de álbum — LazyRow horizontal en Home.
 * Tamaño: 160×200 dp, esquinas redondeadas 16dp, sombra suave.
 */
@Composable
fun AlbumCard(album: Album, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(160.dp)
            .height(200.dp)
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(16.dp), clip = false)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        // Imagen del álbum
        SubcomposeAsyncImage(
            model              = album.getCoverUrl(),
            contentDescription = album.title,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize(),
            loading = {
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.verticalGradient(listOf(Color(0xFF7C4DFF).copy(.35f), Color(0xFF4A148C).copy(.6f)))
                    ),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Filled.MusicNote, null, tint = Color.White.copy(.4f), modifier = Modifier.size(48.dp)) }
            },
            error = {
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.verticalGradient(listOf(placeholderColor(album.id), placeholderColor(album.id).copy(.65f)))
                    ),
                    contentAlignment = Alignment.Center
                ) { Text(album.title.take(2).uppercase(), color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold) }
            }
        )

        // Degradado oscuro en la parte inferior
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colorStops = arrayOf(
                        0f   to Color.Transparent,
                        0.45f to Color.Transparent,
                        1f   to Color(0xE6000000)
                    )
                )
            )
        )

        // Título y artista (abajo-izquierda)
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 10.dp, bottom = 12.dp, end = 46.dp)
        ) {
            Text(
                text       = album.title,
                color      = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize   = 13.sp,
                lineHeight = 16.sp,
                maxLines   = 2,
                overflow   = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text     = album.artist,
                color    = Color.White.copy(.80f),
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Botón play circular (abajo-derecha)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(10.dp)
                .size(36.dp)
                .clip(CircleShape)
                .background(Color.White.copy(.88f))
                .clickable { onClick() }
        ) {
            Icon(
                Icons.Filled.PlayArrow,
                contentDescription = "Play",
                tint = Color(0xFF7C3AED),
                modifier = Modifier.size(22.dp)
            )
        }
    }
}
