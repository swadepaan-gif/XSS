package dev.nova.browser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import org.mozilla.geckoview.GeckoRuntime
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView

private val Navy = Color(0xFF101B2B)
private val Panel = Color(0xFF1B2A40)
private val Mint = Color(0xFF72D6C9)
private val Ink = Color(0xFFEAF1F8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaApp() }
    }
}

private data class BrowserTab(
    val id: Int,
    val session: GeckoSession,
    val private: Boolean = false,
    var title: String = "New tab",
    var url: String = ""
)

@Composable
private fun NovaApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val runtime = remember { GeckoRuntime.create(context.applicationContext) }
    val tabs = remember { mutableStateListOf<BrowserTab>() }
    var activeId by remember { mutableIntStateOf(0) }
    var address by remember { mutableStateOf("") }
    var showTabs by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var dark by remember { mutableStateOf(true) }
    var shields by remember { mutableStateOf(true) }
    var desktop by remember { mutableStateOf(false) }
    var reader by remember { mutableStateOf(false) }
    var nextId by remember { mutableIntStateOf(1) }

    fun addTab(privateMode: Boolean = false) {
        val session = GeckoSession()
        session.open(runtime)
        val tab = BrowserTab(nextId++, session, privateMode)
        tabs.add(tab)
        activeId = tab.id
        address = ""
        session.loadUri("https://duckduckgo.com")
    }
    LaunchedEffect(Unit) { if (tabs.isEmpty()) addTab() }
    val active = tabs.firstOrNull { it.id == activeId }

    MaterialTheme(
        colorScheme = if (dark) darkColorScheme(
            background = Navy, surface = Panel, primary = Mint, onPrimary = Navy,
            onBackground = Ink, onSurface = Ink, secondary = Mint
        ) else lightColorScheme(primary = Color(0xFF176B65))
    ) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 20.dp, end = 16.dp, top = 18.dp, bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("NOVA", style = MaterialTheme.typography.labelLarge, color = Mint)
                        Text("Browse freely.", style = MaterialTheme.typography.titleLarge)
                    }
                    IconButton(onClick = { showTabs = true }) {
                        BadgedBox(badge = { if (tabs.isNotEmpty()) Badge { Text(tabs.size.toString()) } }) {
                            Icon(Icons.Default.Tab, contentDescription = "Tabs")
                        }
                    }
                    IconButton(onClick = { showSettings = true }) {
                        Icon(Icons.Default.Tune, contentDescription = "Settings")
                    }
                }

                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 14.dp).background(
                        if (dark) Panel else Color(0xFFE9EFF3), RoundedCornerShape(28.dp)
                    ).padding(horizontal = 14.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Mint)
                    TextField(
                        value = address,
                        onValueChange = { address = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Search or enter address") },
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            imeAction = androidx.compose.ui.text.input.ImeAction.Go
                        ),
                        keyboardActions = androidx.compose.foundation.text.KeyboardActions(
                            onGo = { active?.session?.loadUri(normalizeInput(address)); address = "" }
                        )
                    )
                    IconButton(onClick = { active?.session?.loadUri(normalizeInput(address)); address = "" }) {
                        Icon(Icons.Default.ArrowForward, contentDescription = "Go", tint = Mint)
                    }
                }

                if (active != null) {
                    Box(Modifier.weight(1f).fillMaxWidth().padding(top = 10.dp)) {
                        AndroidView(
                            factory = { ctx -> GeckoView(ctx).apply { setSession(active.session) } },
                            update = { it.setSession(active.session) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                } else {
                    Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Opening your private corner of the internet…")
                    }
                }

                Row(
                    Modifier.fillMaxWidth().background(if (dark) Panel else Color(0xFFE9EFF3))
                        .navigationBarsPadding().padding(horizontal = 12.dp, vertical = 7.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NavAction(Icons.Default.ArrowBack, "Back") { active?.session?.goBack() }
                    NavAction(Icons.Default.ArrowForward, "Forward") { active?.session?.goForward() }
                    NavAction(Icons.Default.Refresh, "Reload") { active?.session?.reload() }
                    NavAction(Icons.Default.Add, "New tab") { addTab() }
                    NavAction(Icons.Default.Shield, "Privacy") { showSettings = true }
                }
            }
        }
    }

    if (showTabs) {
        AlertDialog(
            onDismissRequest = { showTabs = false },
            title = { Text("Your tabs") },
            text = {
                LazyColumn {
                    items(tabs, key = { it.id }) { tab ->
                        Row(
                            Modifier.fillMaxWidth().clickable {
                                activeId = tab.id
                                address = tab.url
                                showTabs = false
                            }.padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(if (tab.private) Icons.Default.VisibilityOff else Icons.Default.Public, null)
                            Spacer(Modifier.width(10.dp))
                            Text(tab.title, Modifier.weight(1f))
                            IconButton(onClick = {
                                tab.session.close()
                                tabs.remove(tab)
                                if (activeId == tab.id) activeId = tabs.firstOrNull()?.id ?: 0
                            }) { Icon(Icons.Default.Close, contentDescription = "Close tab") }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { addTab(); showTabs = false }) { Text("New tab") }
            },
            dismissButton = {
                TextButton(onClick = { addTab(true); showTabs = false }) { Text("Private tab") }
            }
        )
    }

    if (showSettings) {
        AlertDialog(
            onDismissRequest = { showSettings = false },
            title = { Text("Nova settings") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SettingSwitch("Dark appearance", dark) { dark = it }
                    SettingSwitch("Tracker shield (UI toggle)", shields) { shields = it }
                    SettingSwitch("Desktop site preference", desktop) { desktop = it }
                    SettingSwitch("Reader mode preference", reader) { reader = it }
                    Text(
                        "Privacy controls shown here are interface preferences in this starter build. " +
                            "Engine-level GPC, RFP, content blocking, permissions and DoH still require " +
                            "version-specific GeckoView integration and verification.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = { TextButton(onClick = { showSettings = false }) { Text("Done") } }
        )
    }
}

@Composable
private fun NavAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, action: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick = action) { Icon(icon, contentDescription = label) }
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun SettingSwitch(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

fun normalizeInput(raw: String): String {
    val value = raw.trim()
    if (value.isEmpty()) return "https://duckduckgo.com"
    if (value.startsWith("https://") || value.startsWith("http://")) return value
    if (value.contains(" ") || !value.contains(".")) {
        return "https://duckduckgo.com/?q=" + java.net.URLEncoder.encode(value, "UTF-8")
    }
    return "https://$value"
}
