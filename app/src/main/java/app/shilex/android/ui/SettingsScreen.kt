package app.shilex.android.ui

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.shilex.android.Branding
import app.shilex.android.assistant.AssistantViewModel
import app.shilex.android.data.Settings as AppSettings
import app.shilex.android.memory.MemoryStore

@Composable
fun SettingsScreen(assistant: AssistantViewModel) {
    val context = LocalContext.current
    var batteryExempt by remember { mutableStateOf(assistant.batteryExempt) }
    LifecycleResumeEffect(Unit) {
        batteryExempt = assistant.batteryExempt
        onPauseOrDispose { }
    }
    val open = { action: String -> context.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(top = 12.dp))

        Section("Gemini") {
            val state by assistant.state.collectAsStateWithLifecycle()
            if (state.hasKey) {
                InfoRow("API key", "Saved and locked on this phone. Used only for questions the phone can't answer itself. Use counts toward your key's free limit.") {
                    TextButton(onClick = {
                        assistant.forgetKey()
                        assistant.addingKey = true
                    }) { Text("Replace") }
                }
            } else {
                InfoRow("API key", "Not added. Phone commands work without it. For questions and messages, add your free Gemini key.") {
                    TextButton(onClick = { assistant.addingKey = true }) { Text("Add") }
                }
            }
            InfoRow("Open with the Home button", "Make ${Branding.ASSISTANT_NAME} your assistant app. Holding Home or swiping up from a bottom corner then opens it, listening.") {
                TextButton(onClick = { open(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS) }) { Text("Open") }
            }
        }

        Section("Conversation") {
            LanguageRow(assistant.replyLanguage) { assistant.replyLanguage = it }
            VoiceRows()
        }

        VoiceControlSection()

        BriefingSection()

        Section("Permissions") {
            ControlCard(Modifier.padding(vertical = 8.dp), showWhenOn = true)
            InfoRow("Work in other apps", if (batteryExempt) "Allowed. ${Branding.ASSISTANT_NAME} keeps working when you switch apps." else "To save battery, the phone may stop ${Branding.ASSISTANT_NAME} in other apps. Fix: Battery → Unrestricted.") {
                TextButton(onClick = { open(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS) }) { Text("Open") }
            }
        }

        Section("Privacy") {
            InfoRow(
                "Your privacy",
                "Phone commands stay on this phone. Only questions the phone can't answer go to Google Gemini, with your key: " +
                    "your voice or typed words, and your screen only if you ask about it. Nothing is recorded, and your words are never saved in logs.",
            )
            InfoRow("When you're not talking", "When you're not talking to it, nothing listens and nothing is sent.")
            val memory = remember { MemoryStore(context) }
            var notes by remember { mutableStateOf(memory.notes().size) }
            LifecycleResumeEffect(Unit) {
                notes = memory.notes().size
                onPauseOrDispose { }
            }
            InfoRow(
                "What ${Branding.ASSISTANT_NAME} remembers",
                "${if (notes == 1) "1 note" else "$notes notes"} you asked it to remember. Kept only on this phone.",
            ) {
                if (notes > 0) TextButton(onClick = { memory.clearNotes().also { notes = 0 } }) { Text("Forget all") }
            }
        }

        PassSection(assistant)

        Section("About") {
            InfoRow(Branding.ASSISTANT_NAME, "Version ${versionName(context)}")
        }
        SupportSection()
        Spacer(Modifier.height(8.dp))
    }
}

private fun versionName(context: android.content.Context): String =
    runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }.getOrNull() ?: "?"
