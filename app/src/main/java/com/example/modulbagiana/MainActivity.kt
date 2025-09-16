//package com.example.modulbagiana
//
//// ====== IMPORT UTAMA ACTIVITY & COMPOSE ======
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.runtime.Composable
//
//// ====== IMPORT UI MATERIAL & LAYOUT ======
//import androidx.compose.material.*
//import androidx.compose.foundation.layout.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.unit.dp
//
//// ====== IMPORT LIST (LazyColumn) ======
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.background
//
//// ====== THEME APP (punyamu) ======
//import com.example.modulbagiana.theme.ModulBagianATheme
//
//// ====== MODEL DATA + DATA DUMMY ======
//data class TempatWisata(val nama: String, val deskripsi: String)
//
//val daftarTempatWisata = listOf(
//    TempatWisata("Tumpak Sewu", "Air terjun tercantik di Jawa Timur."),
//    TempatWisata("Gunung Bromo", "Matahari terbitnya bagus banget."),
//    TempatWisata("Pantai Balekambang", "Pantai indah dengan pulau kecil dan pura."),
//    TempatWisata("Kawah Ijen", "Fenomena api biru yang mendunia.")
//)
//
//// ====== ENTRY POINT APLIKASI ======
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            ModulBagianATheme {
//
//                // --- PILIH HALAMAN YANG INGIN DITAMPILKAN ---
//                // GreetingScreen()               // ← halaman sapaan lama
//                RekomendasiTempatScreen()         // ← halaman daftar wisata (LazyColumn)
//            }
//        }
//    }
//}
//
///* =========================
// *  HALAMAN 1: GREETING
// *  (kode lamamu — tidak dihapus,
// *  bisa dipakai kapan saja)
// * ========================= */
//@Composable
//fun GreetingScreen() {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center,
//    ) {
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp)
//        ) {
//            Text(
//                text = "Selamat Datang di Modul Bagian A!",
//                style = MaterialTheme.typography.h4,
//                textAlign = TextAlign.Center
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Text(
//                text = "Solusi buat kamu yang lupa kemana-mana",
//                style = MaterialTheme.typography.h6
//            )
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            Button(
//                onClick = { /* TODO: aksi tombol */ },
//                modifier = Modifier.width(360.dp)
//            ) {
//                Text(text = "Mulai")
//            }
//        }
//    }
//}
//
///* =========================
// *  HALAMAN 2: DAFTAR WISATA
// *  (menggunakan LazyColumn)
// * ========================= */
//@Composable
//fun RekomendasiTempatScreen() {
//    LazyColumn(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        // items() akan mengiterasi semua data di daftarTempatWisata
//        items(daftarTempatWisata) { tempat ->
//            TempatItem(tempat)
//        }
//    }
//}
//
///* =========================
// *  ITEM CARD SETIAP TEMPAT
// * ========================= */
//@Composable
//fun TempatItem(tempat: TempatWisata) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(vertical = 8.dp)
//            .background(MaterialTheme.colors.surface),
//        elevation = 4.dp
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text(
//                text = tempat.nama,
//                style = MaterialTheme.typography.h6,
//                modifier = Modifier.padding(bottom = 8.dp)
//            )
//            Text(
//                text = tempat.deskripsi,
//                style = MaterialTheme.typography.body2,
//                modifier = Modifier.padding(top = 4.dp)
//            )
//        }
//    }
//}


package com.example.modulbagiana   // Ganti sesuai nama package projectmu

// ===== IMPORT UTAMA UNTUK COMPOSE =====
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.Image
import androidx.compose.material.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

// ===== THEME =====
import com.example.modulbagiana.theme.ModulBagianATheme

// ===== DATA CLASS TEMPAT WISATA =====
data class TempatWisata(
    val nama: String,
    val deskripsi: String,
    val gambar: Int        // id resource drawable
)

// ===== LIST DATA DUMMY =====
val daftarTempatWisata = listOf(
    TempatWisata(
        "Tumpak Sewu",
        "Air terjun tercantik di Jawa Timur.",
        R.drawable.gunung_bromo
    ),
    TempatWisata(
        "Gunung Bromo",
        "Matahari terbitnya bagus banget.",
        R.drawable.gunung_bromo
    )
    // Tambahkan item lain sesuai keinginanmu
)

// ===== MAIN ACTIVITY (ENTRY POINT APP) =====
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ModulBagianATheme {
                AppRoot()
            }
        }
    }
}
@Composable
fun AppRoot() {
    // false = tampilkan greeting dulu
    val (showList, setShowList) = androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(false)
    }

    if (showList) {
        RekomendasiTempatScreen()
    } else {
        GreetingScreen(
            onMulai = { setShowList(true) }   // ketika tombol "Mulai" ditekan
        )
    }
}
// ===== HALAMAN GREETING (opsional, dari kode lamamu) =====
@Composable
fun GreetingScreen(onMulai: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Text(
                text = "Selamat Datang di Modul Bagian A!",
                style = MaterialTheme.typography.h4,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Solusi buat kamu yang lupa kemana-mana",
                style = MaterialTheme.typography.h6
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onMulai,              // <— panggil callback
                modifier = Modifier.width(360.dp)
            ) { Text("Mulai") }
        }
    }
}
// ===== HALAMAN REKOMENDASI TEMPAT WISATA =====
@Composable
fun RekomendasiTempatScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(daftarTempatWisata) { tempat ->
            TempatItem(tempat)
        }
    }
}

// ===== ITEM CARD UNTUK SETIAP TEMPAT =====
@Composable
fun TempatItem(tempat: TempatWisata) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(MaterialTheme.colors.surface),
        elevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Menampilkan gambar
            Image(
                painter = painterResource(id = tempat.gambar),
                contentDescription = tempat.nama,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            // Nama tempat
            Text(
                text = tempat.nama,
                style = MaterialTheme.typography.h6,
                modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
            )

            // Deskripsi
            Text(
                text = tempat.deskripsi,
                style = MaterialTheme.typography.body2,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
