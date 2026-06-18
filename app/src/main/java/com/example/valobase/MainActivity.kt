package com.example.valobase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.valobase.data.Agent
import com.example.valobase.ui.theme.ValoBaseTheme
import com.example.valobase.viewmodel.AgentState
import com.example.valobase.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    // Fungsi bawaan Android yang dipanggil pertama kali saat aplikasi dibuka.
    // Berfungsi sebagai titik awal untuk mengatur dan menampilkan antarmuka Jetpack Compose.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ValoBaseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF121212) // Background Gelap
                ) {
                    AppNavigator()
                }
            }
        }
    }
}

// Fungsi ini bertindak sebagai "pengatur lalu lintas" halaman (Navigasi).
// Berfungsi untuk membaca data dari ViewModel dan menentukan apakah aplikasi
// harus menampilkan efek Loading, pesan Error, halaman utama (Grid), atau halaman Detail.
@Composable
fun AppNavigator(viewModel: MainViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    // State untuk mencatat Agen mana yang sedang diklik (Jika null, berarti di halaman utama)
    var selectedAgent by remember { mutableStateOf<Agent?>(null) }

    when (uiState) {
        is AgentState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFFFFD700))
            }
        }
        is AgentState.Error -> {
            val errorMessage = (uiState as AgentState.Error).message
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = errorMessage, color = Color.Red)
            }
        }
        is AgentState.Success -> {
            val agents = (uiState as AgentState.Success).data

            // Logika Navigasi
            if (selectedAgent == null) {
                // Halaman Utama Menampilkan Grid 2 Kolom
                AgentGridScreen(agents = agents, onAgentClick = { agent ->
                    selectedAgent = agent
                })
            } else {
                // Halaman Detail Menampilkan Info Lengkap
                AgentDetailScreen(agent = selectedAgent!!, onBackClick = {
                    selectedAgent = null
                })
            }
        }
    }
}

// Fungsi ini bertanggung jawab untuk merancang tampilan layar utama.
// Berfungsi untuk menyusun judul aplikasi dan memanggil daftar agen
// agar ditampilkan dalam bentuk Grid (2 kolom sejajar ke bawah).
@Composable
fun AgentGridScreen(agents: List<Agent>, onAgentClick: (Agent) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Text(
            text = "VALOBASE",
            color = Color(0xFFFFD700),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        // Daftar 2 Kolom
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(agents) { agent ->
                AgentGridCard(agent = agent, onClick = { onAgentClick(agent) })
            }
        }
    }
}

// Fungsi ini digunakan untuk mendesain satu buah "Kartu" agen.
// Berfungsi mengatur tata letak gambar ikon, nama, dan peran agen di dalam kotak persegi panjang
// serta memberikan efek bisa di-klik pada kartu tersebut.
@Composable
fun AgentGridCard(agent: Agent, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Memuat Gambar Kecil (Ikon)
            AsyncImage(
                model = agent.displayIcon,
                contentDescription = agent.displayName,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = agent.displayName,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = agent.role?.displayName ?: "Unknown",
                color = Color(0xFFFFD700),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Fungsi ini merancang tampilan Halaman Detail secara keseluruhan.
// Berfungsi untuk memuat tombol kembali (Back), gambar potret besar (full body),
// nama agen, peran, serta paragraf deskripsi yang bisa di-scroll ke bawah jika teksnya panjang.
@Composable
fun AgentDetailScreen(agent: Agent, onBackClick: () -> Unit) {
    // Menangkap tombol back fisik di HP agar kembali ke list, bukan keluar aplikasi
    BackHandler { onBackClick() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Agar halaman bisa di-scroll jika teksnya panjang
            .padding(16.dp)
    ) {
        // Tombol Back
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Gambar Besar (Portrait)
        AsyncImage(
            model = agent.fullPortrait ?: agent.displayIcon, // Jika portrait kosong, pakai ikon
            contentDescription = agent.displayName,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Info Agen
        Text(
            text = agent.displayName,
            color = Color.White,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = agent.role?.displayName ?: "Peran Tidak Diketahui",
            color = Color(0xFFFFD700),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Deskripsi Lengkap
        Text(
            text = "Deskripsi",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = agent.description,
            color = Color.LightGray,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Justify
        )
    }
}