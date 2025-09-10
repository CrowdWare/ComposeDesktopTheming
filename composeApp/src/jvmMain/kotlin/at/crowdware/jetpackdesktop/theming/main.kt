package at.crowdware.jetpackdesktop.theming

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.ui.Alignment
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.graphics.Color


private val LightColors = lightColorScheme(
    primary = Color(0xFF2962FF),
    onPrimary = Color.White,
    secondary = Color(0xFF00BFA5),
    onSecondary = Color.Black,
    tertiary = Color(0xFFFF8F00),
    surface = Color(0xFFFDFDFE),
    onSurface = Color(0xFF1C1C1C),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF82B1FF),
    onPrimary = Color(0xFF001533),
    secondary = Color(0xFF64FFD9),
    onSecondary = Color(0xFF002019),
    tertiary = Color(0xFFFFC046),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFECECEC),
)

@Composable
fun MyAppTheme(isDark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isDark) DarkColors else LightColors,
        content = content
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    var isDark by remember { mutableStateOf(false) }

    MyAppTheme(isDark = isDark) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Compose Desktop — Theming") },
                    actions = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Text(
                                text = when (isDark) {
                                    true -> "Mode: Dark"
                                    else -> "Mode: Light"
                                },
                                modifier = Modifier.padding(end = 12.dp)
                            )
                            Button(onClick = {
                                isDark = !isDark

                            }) {
                                Text("Toggle")
                            }
                        }
                    }
                )
            }
        ) { inner ->
            DemoContent(Modifier.padding(inner).fillMaxSize())
        }
    }
}

// 4) Content showing components that react to the theme
@Composable
private fun DemoContent(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("MaterialTheme.colorScheme.primary = ${MaterialTheme.colorScheme.primary}")

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Your text") },
            singleLine = true,
            keyboardActions = KeyboardActions.Default
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {}) { Text("Primary Button") }
            OutlinedButton(onClick = {}) { Text("Outlined Button") }
            ElevatedButton(onClick = {}) { Text("Elevated Button") }
        }

        ElevatedCard {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Card Title", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Cards, buttons and text fields pick colors from your theme. " +
                            "Switch modes to see the difference."
                )
            }
        }
    }
}

// 5) Desktop entry point
fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Theming Demo") {
        App()
    }
}