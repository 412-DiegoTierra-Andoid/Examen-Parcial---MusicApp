package com.tierra.tierramusicapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.SubcomposeAsyncImage
import com.tierra.tierramusicapp.model.Album
import com.tierra.tierramusicapp.ui.components.MiniPlayer
import com.tierra.tierramusicapp.ui.components.TrackItem
import com.tierra.tierramusicapp.ui.components.placeholderColor
import com.tierra.tierramusicapp.viewmodel.DetailUiState
import com.tierra.tierramusicapp.viewmodel.DetailViewModel
import com.tierra.tierramusicapp.viewmodel.PlayerViewModel

private val BgColor = Color(0xFFEDE5FF)   // mismo fondo lavanda que Home

@Composable
fun DetailScreen(
    albumId: String,
    navController: NavController,
    playerViewModel: PlayerViewModel,
    detailViewModel: DetailViewModel = viewModel()
) {
    val uiState by detailViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(albumId) { detailViewModel.loadAlbum(albumId) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        Box(modifier = Modifier.weight(1f)) {
            when (val state = uiState) {
                is DetailUiState.Loading -> DetailLoading()
                is DetailUiState.Error   -> DetailError(state.message) { navController.popBackStack() }
                is DetailUiState.Success -> DetailContent(
                    album           = state.album,
                    onBack          = { navController.popBackStack() },
                    onPlay          = { playerViewModel.selectAlbum(state.album) },
                    playerViewModel = playerViewModel
                )
            }
        }
        MiniPlayer(playerViewModel = playerViewModel)
    }
}

@Composable
private fun DetailContent(
    album: Album,
    onBack: () -> Unit,
    onPlay: () -> Unit,
    playerViewModel: PlayerViewModel
) {
    val isPlaying by playerViewModel.isPlaying.collectAsStateWithLifecycle()

    LazyColumn(
        modifier       = Modifier.fillMaxSize().background(BgColor),
        contentPadding = PaddingValues(bottom = 8.dp)
    ) {

        // ── HERO CARD — imagen con esquinas redondeadas en los 4 lados ────
        item {
            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(24.dp), clip = false)
                    .clip(RoundedCornerShape(24.dp))   // ← esquinas redondeadas igual al mock
            ) {
                // Imagen del álbum
                SubcomposeAsyncImage(
                    model              = album.getCoverUrl(),
                    contentDescription = album.title,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier
                        .fillMaxWidth()
                        .height(360.dp),
                    loading = {
                        Box(
                            Modifier.fillMaxSize().background(
                                Brush.verticalGradient(
                                    listOf(Color(0xFF7C4DFF).copy(.4f), Color(0xFF4A148C))
                                )
                            ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.MusicNote, null, tint = Color.White.copy(.4f), modifier = Modifier.size(80.dp))
                        }
                    },
                    error = {
                        Box(
                            Modifier.fillMaxSize().background(
                                Brush.verticalGradient(
                                    listOf(placeholderColor(album.id), placeholderColor(album.id).copy(.6f))
                                )
                            ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(album.title.take(2).uppercase(), color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                )

                // Scrim degradado sobre la imagen
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp)
                        .background(
                            Brush.verticalGradient(
                                colorStops = arrayOf(
                                    0.0f to Color(0x11000000),
                                    0.45f to Color(0x33000000),
                                    1.0f  to Color(0xCC3A0070)
                                )
                            )
                        )
                )

                // ← Botón atrás (top-left)
                IconButton(
                    onClick  = onBack,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 8.dp, start = 4.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver", tint = Color.White)
                }

                // ♡ Favorito (top-right)
                IconButton(
                    onClick  = {},
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 8.dp, end = 4.dp)
                ) {
                    Icon(Icons.Filled.FavoriteBorder, "Favorito", tint = Color.White)
                }

                // Título + Artista + Botones (parte inferior de la card)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 20.dp, end = 20.dp, bottom = 24.dp)
                ) {
                    Text(
                        text       = album.title,
                        color      = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 26.sp,
                        lineHeight = 32.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text     = album.artist,
                        color    = Color.White.copy(.85f),
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(18.dp))

                    // Botones Play + Shuffle
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {

                        // Play — círculo relleno morado
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF7C3AED))
                        ) {
                            IconButton(onClick = onPlay) {
                                Icon(
                                    imageVector        = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = "Play",
                                    tint               = Color.White,
                                    modifier           = Modifier.size(30.dp)
                                )
                            }
                        }

                        // Shuffle — círculo blanco semi-transparente (igual al mock)
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(.85f))
                        ) {
                            IconButton(onClick = {}) {
                                Icon(
                                    Icons.Filled.PlayArrow,
                                    contentDescription = "Shuffle",
                                    tint               = Color(0xFF1A0A2E),
                                    modifier           = Modifier.size(28.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }

        // ── About this album ──────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(elevation = 3.dp, shape = RoundedCornerShape(20.dp), clip = false)
                    .background(Color.White, RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text(
                        "About this album",
                        fontWeight = FontWeight.Bold,
                        fontSize   = 15.sp,
                        color      = Color(0xFF7C3AED)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text       = album.description.ifEmpty {
                            "Un álbum que mezcla elementos musicales en una experiencia inolvidable."
                        },
                        fontSize   = 13.sp,
                        color      = Color(0xFF757575),
                        lineHeight = 20.sp
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        // ── Chip artista ──────────────────────────────────────
        item {
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp),
                shape    = RoundedCornerShape(50),
                color    = Color.White,
                border   = BorderStroke(1.dp, Color(0xFFEDE7F6))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Artist: ", fontSize = 13.sp, color = Color(0xFF1A0A2E), fontWeight = FontWeight.SemiBold)
                    Text(album.artist, fontSize = 13.sp, color = Color(0xFF1A0A2E))
                }
            }
            Spacer(Modifier.height(14.dp))
        }

        // ── 10 canciones — cards individuales con 4 esquinas redondeadas ──
        items((1..10).toList()) { trackNumber ->
            TrackItem(album = album, trackNumber = trackNumber)
            Spacer(Modifier.height(10.dp))
        }

        item { Spacer(Modifier.height(4.dp)) }
    }
}

@Composable
private fun DetailLoading() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = Color(0xFF7C3AED), strokeWidth = 3.dp)
            Spacer(Modifier.height(12.dp))
            Text("Cargando álbum...", color = Color(0xFF757575))
        }
    }
}

@Composable
private fun DetailError(message: String, onBack: () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Text("No se pudo cargar el álbum", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(message, color = Color(0xFF757575), fontSize = 12.sp)
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onBack,
                colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFF7C3AED)),
                shape   = RoundedCornerShape(50)
            ) { Text("Regresar", color = Color.White, fontWeight = FontWeight.SemiBold) }
        }
    }
}
