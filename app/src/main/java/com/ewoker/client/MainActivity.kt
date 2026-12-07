package com.ewoker.client

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val Bg = Color(0xFF080B0F)
private val Panel = Color(0xFF121A22)
private val Panel2 = Color(0xFF192630)
private val Cyan = Color(0xFF00C7D9)
private val MainText = Color(0xFFF1F6F7)
private val Muted = Color(0xFF91A1AA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EwokerApp() }
    }
}

private data class Page(val title: String, val icon: ImageVector, val subtitle: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EwokerApp() {
    val pages = listOf(
        Page("Home", Icons.Default.Home, "Your client dashboard"),
        Page("Mods", Icons.Default.Extension, "Local client preferences"),
        Page("HUD", Icons.Default.Dashboard, "HUD preferences"),
        Page("Visuals", Icons.Default.Visibility, "Visual preferences"),
        Page("Performance", Icons.Default.Speed, "Performance preferences"),
        Page("Resource Packs", Icons.Default.Collections, "Pack preferences"),
        Page("Settings", Icons.Default.Settings, "App configuration"),
        Page("About", Icons.Default.Info, "About EwokerClient")
    )
    var selected by remember { mutableStateOf("Home") }
    val drawer = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Cyan, background = Bg, surface = Panel,
        onPrimary = Color.Black, onSurface = MainText
    )) {
        ModalNavigationDrawer(
            drawerState = drawer,
            drawerContent = {
                ModalDrawerSheet(drawerContainerColor = Panel) {
                    Spacer(Modifier.height(22.dp))
                    Image(
                        painter = painterResource(R.drawable.ewoker_logo),
                        contentDescription = "EwokerClient logo",
                        modifier = Modifier.size(116.dp).align(Alignment.CenterHorizontally)
                    )
                    Text(
                        "EWOKERCLIENT",
                        color = MainText,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp, bottom = 18.dp)
                    )
                    HorizontalDivider(color = Color(0xFF293741))
                    pages.forEach { page ->
                        NavigationDrawerItem(
                            label = { Text(page.title) },
                            icon = { Icon(page.icon, contentDescription = null) },
                            selected = selected == page.title,
                            onClick = {
                                selected = page.title
                                scope.launch { drawer.close() }
                            },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xFF12343A),
                                selectedIconColor = Cyan,
                                selectedTextColor = MainText,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp)
                        )
                    }
                }
            }
        ) {
            Scaffold(
                containerColor = Bg,
                topBar = {
                    TopAppBar(
                        title = {
                            Column {
                                Text("EwokerClient", color = MainText, fontWeight = FontWeight.Bold)
                                Text(selected, color = Muted, fontSize = 11.sp)
                            }
                        },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawer.open() } }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = MainText)
                            }
                        },
                        actions = {
                            IconButton(onClick = {
                                val intent = context.packageManager.getLaunchIntentForPackage("com.mojang.minecraftpe")
                                if (intent != null) context.startActivity(intent)
                                else Toast.makeText(context, "Minecraft Bedrock was not found", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.SportsEsports, contentDescription = "Open Minecraft", tint = Cyan)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Bg)
                    )
                }
            ) { inset ->
                Column(
                    modifier = Modifier.fillMaxSize().padding(inset)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (selected) {
                        "Home" -> HomePage { selected = it }
                        "About" -> AboutPage()
                        "Settings" -> SettingsPage()
                        else -> PreferencePage(selected, pages.first { it.title == selected }.subtitle)
                    }
                    Text(
                        "EwokerClient • Bedrock companion",
                        color = Muted,
                        fontSize = 10.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HomePage(openPage: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.ewoker_logo),
                    contentDescription = "EwokerClient logo",
                    modifier = Modifier.size(176.dp)
                )
                Text("EWOKERCLIENT", color = MainText, fontSize = 22.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                Text("BEDROCK COMPANION", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(8.dp))
                Text("A clean space for your client preferences.", color = Muted, fontSize = 12.sp)
            }
        }
        Text("CLIENT SECTIONS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        val tiles = listOf(
            Triple("Mods", Icons.Default.Extension, "Client preferences"),
            Triple("HUD", Icons.Default.Dashboard, "HUD options"),
            Triple("Visuals", Icons.Default.Visibility, "Visual options"),
            Triple("Performance", Icons.Default.Speed, "Performance options")
        )
        tiles.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { tile ->
                    Card(
                        onClick = { openPage(tile.first) },
                        colors = CardDefaults.cardColors(containerColor = Panel2),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                            Icon(tile.second, contentDescription = null, tint = Cyan, modifier = Modifier.size(25.dp))
                            Text(tile.first, color = MainText, fontWeight = FontWeight.Bold)
                            Text(tile.third, color = Muted, fontSize = 10.sp)
                        }
                    }
                }
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF10282D)), shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = Cyan)
                Spacer(Modifier.width(10.dp))
                Text(
                    "Preferences are saved locally. This app does not inject code into Minecraft or modify its internal files.",
                    color = MainText, fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun PreferencePage(title: String, subtitle: String) {
    val options = when (title) {
        "Mods" -> listOf("Compact interface", "Quick settings shortcut", "Show coordinates preference")
        "HUD" -> listOf("FPS display preference", "Ping display preference", "Minimal HUD layout")
        "Visuals" -> listOf("Dark interface", "Cyan accent", "Reduced animations")
        "Performance" -> listOf("Low animation mode", "Battery-friendly interface", "Reduce visual effects")
        "Resource Packs" -> listOf("Remember selected pack", "Pack reminders", "Compatibility notes")
        else -> listOf("Enable option", "Show notifications")
    }
    Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
        PageHeader(title, subtitle)
        options.forEachIndexed { index, label ->
            PreferenceSwitch("pref_${title}_$index", label, index == 0)
        }
    }
}

@Composable
private fun SettingsPage() {
    Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
        PageHeader("Settings", "Customize the EwokerClient app")
        PreferenceSwitch("notifications", "App notifications", true)
        PreferenceSwitch("haptics", "Haptic feedback", false)
        PreferenceSwitch("compact_layout", "Compact layout", false)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("APP VERSION", color = Muted, fontSize = 10.sp)
                Text("1.1.0 • Android", color = MainText, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun AboutPage() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Image(painterResource(R.drawable.ewoker_logo), contentDescription = "EwokerClient logo", modifier = Modifier.size(190.dp))
        Text("EwokerClient", color = MainText, fontSize = 24.sp, fontWeight = FontWeight.Black)
        Text("Minecraft Bedrock companion app", color = Cyan, fontSize = 12.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Text(
                "EwokerClient is a companion settings interface. Preferences are stored locally. In-game features require supported integrations such as resource packs or documented APIs.",
                color = Muted, modifier = Modifier.padding(17.dp), fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun PageHeader(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, color = MainText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun PreferenceSwitch(key: String, label: String, defaultValue: Boolean) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("ewoker_preferences", 0) }
    var checked by remember(key) { mutableStateOf(prefs.getBoolean(key, defaultValue)) }
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, color = MainText, modifier = Modifier.weight(1f), fontSize = 13.sp)
            Switch(
                checked = checked,
                onCheckedChange = {
                    checked = it
                    prefs.edit().putBoolean(key, it).apply()
                },
                colors = SwitchDefaults.colors(checkedThumbColor = Color.Black, checkedTrackColor = Cyan)
            )
        }
    }
}
