package tv.miaw.plus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF050909)
private val SurfaceDark = Color(0xFF171B1B)
private val Lime = Color(0xFFC9E99F)
private val Muted = Color(0xFFA9ADAD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MiawApp() }
    }
}

private enum class Tab(val label: String) {
    Home("Accueil"), Search("Recherche"), Downloads("Téléchargements"), Profile("Profil")
}

@Composable
private fun MiawApp() {
    var selected by remember { mutableStateOf(Tab.Home) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = SurfaceDark, primary = Lime,
        onPrimary = Color(0xFF15200D), onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    Tab.entries.forEach { tab ->
                        val icon = when (tab) {
                            Tab.Home -> Icons.Filled.Home
                            Tab.Search -> Icons.Filled.Search
                            Tab.Downloads -> Icons.Filled.Download
                            Tab.Profile -> Icons.Filled.Person
                        }
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = { Icon(icon, contentDescription = tab.label) },
                            label = { Text(tab.label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Lime, selectedTextColor = Lime,
                                indicatorColor = Color(0xFF303838),
                                unselectedIconColor = Muted, unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                Tab.Home -> HomeScreen(Modifier.padding(padding))
                Tab.Search -> PlaceholderScreen("Recherche", "Recherche et filtres du catalogue", Modifier.padding(padding))
                Tab.Downloads -> PlaceholderScreen("Téléchargements", "Gestionnaire PRO — à développer", Modifier.padding(padding))
                Tab.Profile -> PlaceholderScreen("Profil", "Historique, favoris et paramètres", Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().background(Night).padding(horizontal = 18.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 22.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("MIAW", fontSize = 30.sp, fontWeight = FontWeight.Black, letterSpacing = (-1).sp)
            Spacer(Modifier.weight(1f))
            Text("◯", color = Color.White, fontSize = 25.sp)
            Spacer(Modifier.width(22.dp))
            Text("♧", color = Color.White, fontSize = 25.sp)
        }
        Box(
            Modifier.fillMaxWidth().height(440.dp).clip(RoundedCornerShape(34.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFF24424B), Color(0xFF10191B), Night))),
            contentAlignment = Alignment.BottomCenter
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("À LA UNE", color = Lime, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                Spacer(Modifier.height(160.dp))
                Text("MIAW+", fontSize = 42.sp, fontWeight = FontWeight.Black)
                Text("Films • Séries • Animés", color = Color.LightGray, fontSize = 14.sp)
                Spacer(Modifier.height(22.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Color(0xFF17200F)),
                    shape = RoundedCornerShape(40.dp),
                    modifier = Modifier.fillMaxWidth(0.78f).height(54.dp)
                ) { Text("▶  Regarder", fontWeight = FontWeight.Bold, fontSize = 17.sp) }
                Spacer(Modifier.height(16.dp))
                Text("●  ●  ●  ●  ●", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(SurfaceDark)
                .clickable { }.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("●", color = Color(0xFF8F8BFF), fontSize = 20.sp)
            Spacer(Modifier.width(12.dp))
            Text("Rejoindre le Discord", fontSize = 16.sp)
            Spacer(Modifier.weight(1f))
            Text("›", color = Muted, fontSize = 26.sp)
        }
        Spacer(Modifier.height(30.dp))
        ContentRow("Ajoutés récemment", "Les derniers arrivés sur MIAW", listOf("Reincarnated", "Duck Butter", "À découvrir"))
        ContentRow("Top 10 films de la semaine", "Les films les plus regardés en ce moment", listOf("1  Avengers", "2  Dune", "3  À découvrir"))
        ContentRow("Récemment ouverts", "Les derniers titres lancés", listOf("Mr. Robot", "Ray", "Reprendre"))
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ContentRow(title: String, subtitle: String, items: List<String>) {
    Column {
        Text(title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(subtitle, color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(14.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items.forEachIndexed { index, item ->
                Column(Modifier.width(145.dp)) {
                    Box(
                        Modifier.fillMaxWidth().height(205.dp).clip(RoundedCornerShape(18.dp))
                            .background(Brush.linearGradient(
                                listOf(
                                    listOf(Color(0xFF3B4645), Color(0xFF171D1D)),
                                    listOf(Color(0xFF4A3434), Color(0xFF171D1D)),
                                    listOf(Color(0xFF303D52), Color(0xFF171D1D))
                                )[index % 3]
                            )),
                        contentAlignment = Alignment.Center
                    ) { Text("HD", color = Lime, fontWeight = FontWeight.Bold) }
                    Spacer(Modifier.height(8.dp))
                    Text(item, maxLines = 1, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Medium)
                    Text("2026  ·  Film  ·  ★ 7,9", color = Muted, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(30.dp))
    }
}

@Composable
private fun PlaceholderScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().background(Night).padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text(title, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Muted)
    }
}
