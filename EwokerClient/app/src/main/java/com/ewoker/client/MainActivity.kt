package com.ewoker.client

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF080D16)
private val Panel = Color(0xFF111B2A)
private val Panel2 = Color(0xFF172438)
private val Cyan = Color(0xFF16D9F5)
private val Muted = Color(0xFF9BAEC6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("ewoker_settings", MODE_PRIVATE)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Cyan, background = Bg, surface = Panel,
                    onBackground = Color.White, onSurface = Color.White
                )
            ) {
                EwokerApp(
                    read = { key, fallback -> prefs.getBoolean(key, fallback) },
                    save = { key, value -> prefs.edit().putBoolean(key, value).apply() }
                )
            }
        }
    }
}

data class NavItem(val title: String, val icon: ImageVector)

@Composable
fun EwokerApp(read: (String, Boolean) -> Boolean, save: (String, Boolean) -> Unit) {
    val context = LocalContext.current
    val pages = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Mods", Icons.Default.Extension),
        NavItem("HUD", Icons.Default.Dashboard),
        NavItem("Visuals", Icons.Default.Palette),
        NavItem("Performance", Icons.Default.Bolt),
        NavItem("Resource Packs", Icons.Default.Inventory2),
        NavItem("Settings", Icons.Default.Settings),
        NavItem("About", Icons.Default.Info)
    )
    var selected by remember { mutableIntStateOf(0) }

    Row(Modifier.fillMaxSize().background(Bg)) {
        Column(
            Modifier.width(94.dp).fillMaxHeight().background(Color(0xFF0B1421))
                .padding(vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier.size(52.dp).background(
                    Brush.linearGradient(listOf(Cyan, Color(0xFF0877B8))), RoundedCornerShape(17.dp)
                ), contentAlignment = Alignment.Center
            ) {
                Text("E", fontSize = 31.sp, fontWeight = FontWeight.Black, color = Color(0xFF06101B))
            }
            Spacer(Modifier.height(8.dp))
            Text("EWOKER", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.White)
            Text("CLIENT", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Cyan)
            Spacer(Modifier.height(24.dp))
            pages.forEachIndexed { index, item ->
                val active = selected == index
                Column(
                    Modifier.fillMaxWidth().padding(horizontal = 7.dp, vertical = 3.dp)
                        .background(if (active) Color(0xFF123A50) else Color.Transparent, RoundedCornerShape(13.dp))
                        .clickable { selected = index }.padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(item.icon, null, tint = if (active) Cyan else Muted, modifier = Modifier.size(21.dp))
                    Spacer(Modifier.height(4.dp))
                    Text(item.title, fontSize = 9.sp, color = if (active) Color.White else Muted, maxLines = 1)
                }
            }
            Spacer(Modifier.weight(1f))
            Text("v1.0.0", color = Muted, fontSize = 10.sp)
            Text("1.21.50", color = Cyan, fontSize = 10.sp)
        }

        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Play Better. Win More.", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("BEDROCK  •  ANDROID  •  BEDWARS", color = Muted, fontSize = 10.sp)
                }
                Box(Modifier.size(10.dp).background(Cyan, CircleShape))
            }
            Spacer(Modifier.height(16.dp))
            Box(
                Modifier.fillMaxWidth().background(
                    Brush.horizontalGradient(listOf(Color(0xFF102C49), Color(0xFF123C56), Color(0xFF111B2A))),
                    RoundedCornerShape(20.dp)
                ).padding(18.dp)
            ) {
                Column {
                    Text("EWOKER CLIENT", color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(if (selected == 0) "BedWars Edition" else pages[selected].title,
                        color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Minecraft Bedrock 1.21.50 • Android", color = Muted, fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(18.dp))
            when (selected) {
                0 -> {
                    SectionTitle("Quick Settings", Icons.Default.Tune)
                    SettingToggle("Enable Client UI", "Enable the EwokerClient settings profile", "client_ui", true, read, save)
                    SettingToggle("Compact Interface", "Use a tighter settings layout", "compact_ui", false, read, save)
                    Spacer(Modifier.height(14.dp))
                    SectionTitle("Quick Actions", Icons.Default.RocketLaunch)
                    ActionCard("Launch Minecraft", "Open Minecraft Bedrock", Icons.Default.PlayArrow) {
                        val launch = context.packageManager.getLaunchIntentForPackage("com.mojang.minecraftpe")
                        if (launch != null) context.startActivity(launch)
                        else context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.mojang.minecraftpe")))
                    }
                    ActionCard("Minecraft App Info", "Open Android app settings", Icons.Default.AppSettingsAlt) {
                        val intent = Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.parse("package:com.mojang.minecraftpe"))
                        context.startActivity(intent)
                    }
                }
                1 -> {
                    SectionTitle("Client Modules", Icons.Default.Extension)
                    SettingToggle("Keystrokes HUD", "Module preference only; requires in-game integration", "mod_keystrokes", false, read, save)
                    SettingToggle("CPS Counter", "Module preference only; requires in-game integration", "mod_cps", false, read, save)
                    SettingToggle("Ping Display", "Module preference only; requires in-game integration", "mod_ping", false, read, save)
                    SettingToggle("Armor HUD", "Module preference only; requires in-game integration", "mod_armor", false, read, save)
                    SettingToggle("Toggle Sprint", "Module preference only; requires in-game integration", "mod_sprint", false, read, save)
                }
                2 -> {
                    SectionTitle("HUD Preferences", Icons.Default.Dashboard)
                    SettingToggle("Show FPS Preference", "Saved in this app; not injected into Minecraft", "hud_fps", true, read, save)
                    SettingToggle("Show Coordinates Preference", "Saved in this app; not injected into Minecraft", "hud_coords", false, read, save)
                    SettingToggle("Show CPS Preference", "Saved in this app; not injected into Minecraft", "hud_cps", true, read, save)
                    SettingToggle("Show Ping Preference", "Saved in this app; not injected into Minecraft", "hud_ping", true, read, save)
                }
                3 -> {
                    SectionTitle("Visual Preferences", Icons.Default.Palette)
                    SettingToggle("Minimal Particles", "Preference for a compatible resource pack", "visual_particles", true, read, save)
                    SettingToggle("Custom Crosshair Pack", "Preference for a compatible resource pack", "visual_crosshair", true, read, save)
                    SettingToggle("Low Fire Overlay", "Preference for a compatible resource pack", "visual_fire", true, read, save)
                    SettingToggle("Clean Sky Pack", "Preference for a compatible resource pack", "visual_sky", false, read, save)
                }
                4 -> {
                    SectionTitle("Performance Preferences", Icons.Default.Bolt)
                    SettingToggle("Performance Profile", "Use performance-oriented pack settings where supported", "perf_profile", true, read, save)
                    SettingToggle("Reduced Particles", "Preference for a compatible resource pack", "perf_particles", true, read, save)
                    SettingToggle("Simple Visual Effects", "Preference for a compatible resource pack", "perf_effects", true, read, save)
                    InfoCard("These switches save your preferences in EwokerClient. They do not change Minecraft engine settings directly.")
                }
                5 -> {
                    SectionTitle("Resource Packs", Icons.Default.Inventory2)
                    InfoCard("Resource packs are installed and enabled from Minecraft Settings → Storage → Resource Packs. This first build does not modify Minecraft files.")
                    ActionCard("Open Minecraft", "Go to Minecraft to manage your packs", Icons.Default.OpenInNew) {
                        context.packageManager.getLaunchIntentForPackage("com.mojang.minecraftpe")?.let { context.startActivity(it) }
                    }
                }
                6 -> {
                    SectionTitle("Application Settings", Icons.Default.Settings)
                    SettingToggle("Animations", "Animate app interface elements", "setting_animations", true, read, save)
                    SettingToggle("Remember Preferences", "Keep switches after closing the app", "setting_remember", true, read, save)
                    InfoCard("Language: English\nTheme: Dark Cyan\nApp version: 1.0.0")
                }
                else -> {
                    SectionTitle("About EwokerClient", Icons.Default.Info)
                    InfoCard("EwokerClient is an independent companion settings app for Minecraft Bedrock Android.\n\nTarget version: 1.21.50\nEdition: BedWars\nVersion: 1.0.0\n\nNot affiliated with Flarial or Mojang.")
                }
            }
            Spacer(Modifier.height(22.dp))
            Text("EWOKERCLIENT  •  MADE FOR BEDWARS", color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun SectionTitle(title: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 10.dp)) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(9.dp))
        Text(title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SettingToggle(
    title: String, description: String, key: String, default: Boolean,
    read: (String, Boolean) -> Boolean, save: (String, Boolean) -> Unit
) {
    var checked by remember(key) { mutableStateOf(read(key, default)) }
    Row(
        Modifier.fillMaxWidth().padding(bottom = 9.dp)
            .background(Panel, RoundedCornerShape(15.dp)).padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Spacer(Modifier.height(3.dp))
            Text(description, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
        }
        Switch(checked = checked, onCheckedChange = {
            checked = it
            save(key, it)
        }, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Cyan))
    }
}

@Composable
fun ActionCard(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(bottom = 9.dp).background(Panel2, RoundedCornerShape(15.dp))
            .clickable(onClick = onClick).padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(25.dp))
        Spacer(Modifier.width(13.dp))
        Column {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = Muted)
    }
}

@Composable
fun InfoCard(text: String) {
    Text(text, color = Muted, fontSize = 12.sp, lineHeight = 19.sp,
        modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(15.dp)).padding(16.dp))
}
