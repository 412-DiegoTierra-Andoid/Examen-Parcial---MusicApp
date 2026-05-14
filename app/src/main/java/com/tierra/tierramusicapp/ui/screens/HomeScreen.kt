package com.tierra.tierramusicapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.tierra.tierramusicapp.model.Album
import com.tierra.tierramusicapp.navigation.Screen
import com.tierra.tierramusicapp.ui.components.AlbumCard
import com.tierra.tierramusicapp.ui.components.MiniPlayer
import com.tierra.tierramusicapp.ui.components.RecentlyPlayedItem
import com.tierra.tierramusicapp.viewmodel.HomeUiState
import com.tierra.tierramusicapp.viewmodel.HomeViewModel
import com.tierra.tierramusicapp.viewmodel.PlayerViewModel

// Colores del fondo y del header (igual al mock)
private val BgColor     = Color(0xFFEDE5FF)   // fondo lavanda suave
private val HeaderStart = Color(0xFF9C6FFF)   // morado claro
private val HeaderEnd   = Color(0xFF7C3AED)   // morado fuerte

@Composable
fun HomeScreen(
    navController: NavController,
    playerViewModel: PlayerViewModel,
    homeViewModel: HomeViewModel = viewModel()
) {
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)   // fondo lavanda en toda la pantalla
    ) {
        // ── Header card con esquinas redondeadas ──────────────
        HomeHeader()

        // ── Contenido scrolleable ─────────────────────────────
        Box(modifier = Modifier.weight(1f)) {
            when (val state = uiState) {
                is HomeUiState.Loading -> LoadingContent()
                is HomeUiState.Error   -> ErrorContent(state.message) { homeViewModel.loadAlbums() }
                is HomeUiState.Success -> HomeContent(
                    albums       = state.albums,
                    onAlbumClick = { album ->
                        playerViewModel.selectAlbum(album)
                        navController.navigate(Screen.Detail.createRoute(album.id))
                    }
                )
            }
        }

        // ── Mini player fijo abajo ────────────────────────────
        MiniPlayer(playerViewModel = playerViewModel)
    }
}

// ── Header ────────────────────────────────────────────────────────────────────
// Tarjeta morada con TODAS las esquinas redondeadas, igual al mock
@Composable
fun HomeHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)   // margen exterior — se ve la lavanda
            .shadow(
                elevation = 6.dp,
                shape     = RoundedCornerShape(24.dp),
                clip      = false
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(HeaderStart, HeaderEnd)
                ),
                shape = RoundedCornerShape(24.dp)   // esquinas redondeadas en los 4 lados
            )
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        Column {
            // Iconos hamburguesa + lupa
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Menu,   "Menu",   tint = Color.White, modifier = Modifier.size(24.dp))
                Icon(Icons.Filled.Search, "Search", tint = Color.White, modifier = Modifier.size(24.dp))
            }

            Spacer(Modifier.height(16.dp))

            // Saludo y nombre
            Text(
                text       = "Good Morning!",
                color      = Color.White.copy(alpha = 0.90f),
                fontSize   = 13.sp,
                fontWeight = FontWeight.Normal
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text       = "Diego Tierra Fria",
                color      = Color.White,
                fontSize   = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ── Contenido principal ───────────────────────────────────────────────────────

@Composable
private fun HomeContent(albums: List<Album>, onAlbumClick: (Album) -> Unit) {
    LazyColumn(
        modifier       = Modifier.fillMaxSize().background(BgColor),
        contentPadding = PaddingValues(bottom = 8.dp)
    ) {
        // ── Álbumes ───────────────────────────────────────────
        item {
            Spacer(Modifier.height(8.dp))
            SectionHeader("Albums")
            Spacer(Modifier.height(12.dp))
            LazyRow(
                contentPadding        = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(albums) { album ->
                    AlbumCard(album = album, onClick = { onAlbumClick(album) })
                }
            }
            Spacer(Modifier.height(20.dp))
        }

        // ── Recently Played ───────────────────────────────────
        item {
            SectionHeader("Recently Played")
            Spacer(Modifier.height(10.dp))
        }

        // Cada item es una card blanca individual con sombra y esquinas redondeadas
        items(albums) { album ->
            RecentlyPlayedItem(
                album   = album,
                onClick = { onAlbumClick(album) }
            )
            Spacer(Modifier.height(10.dp))
        }

        item { Spacer(Modifier.height(4.dp)) }
    }
}

// ── Sección header ─────────────────────────────────────────────────────────────

@Composable
fun SectionHeader(title: String) {
    Row(
        modifier              = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(
            text       = title,
            fontSize   = 18.sp,
            fontWeight = FontWeight.Bold,
            color      = Color(0xFF1A0A2E)
        )
        Text(
            text       = "See more",
            fontSize   = 13.sp,
            color      = Color(0xFF7C3AED),
            fontWeight = FontWeight.Medium
        )
    }
}

// ── Loading / Error ───────────────────────────────────────────────────────────

@Composable
private fun LoadingContent() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = Color(0xFF7C3AED), strokeWidth = 3.dp)
            Spacer(Modifier.height(12.dp))
            Text("Cargando álbumes...", color = Color(0xFF757575), fontSize = 14.sp)
        }
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier            = Modifier.padding(32.dp)
        ) {
            Text("¡Algo salió mal!", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))
            Text(message, color = Color(0xFF757575), fontSize = 12.sp)
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onRetry,
                colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFF7C3AED)),
                shape   = RoundedCornerShape(50)
            ) { Text("Reintentar", color = Color.White, fontWeight = FontWeight.SemiBold) }
        }
    }
}
