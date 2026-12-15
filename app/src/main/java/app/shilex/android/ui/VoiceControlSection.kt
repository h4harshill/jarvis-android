package app.shilex.android.ui

import app.shilex.android.Branding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import app.shilex.android.data.Settings

/** Settings → Voice control: one example, the follow-up time, and the phone's speech service. */
@Composable
fun VoiceControlSection() {
    val context = LocalContext.current
    val settings = remember { Settings(context) }
    var networkOn by remember { mutableStateOf(settings.networkSpeech) }
    Section("Voice control") {
        InfoRow("Phone commands", "Tap the mic and say \"Open YouTube.\"")
        ListenTimeRow()
        SwitchRow(
            "Phone's speech engine",
            "Try this if ${Branding.ASSISTANT_NAME} often mishears you. Your commands may then go to Google (or your phone maker) to be understood.",
            networkOn,
        ) {
            networkOn = it
            settings.networkSpeech = it
        }
    }
}
