package app.shilex.android

import android.Manifest
import android.app.KeyguardManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import android.view.WindowManager
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import app.shilex.android.assistant.AssistantViewModel
import app.shilex.android.assistant.VoiceSession
import app.shilex.android.ui.ShilexApp

class MainActivity : ComponentActivity() {
    private val assistant: AssistantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { ShilexApp(assistant) }
        if (savedInstanceState == null) listenIfAsked(intent)
        runCatching { app.shilex.android.store.Store.updateConsent(this) }
        watchForBreaks()
        // During a voice-control session this screen keeps the display on while it's visible
        // (in other apps the "Shilex active" chip does it); standby uses the normal timeout.
        lifecycleScope.launch {
            app.shilex.android.control.ControlSession.active.collect { on ->
                if (on) window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) else window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            }
        }
    }

    override fun dispatchTouchEvent(event: android.view.MotionEvent): Boolean {
        if (event.actionMasked == android.view.MotionEvent.ACTION_DOWN) app.shilex.android.store.RecentTouch.down(System.currentTimeMillis())
        return super.dispatchTouchEvent(event)
    }

    /**
     * A conversation or command that ends while this screen is in front is a natural break for
     * a full-screen ad ([app.shilex.android.store.Ads.naturalBreak] decides; never during voice control).
     */
    private fun watchForBreaks() {
        val local = app.shilex.android.local.LocalTurn.get(this).phase
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                var busy = false
                combine(assistant.state, local) { s, l ->
                    s.phase == app.shilex.android.assistant.Phase.Off && l == app.shilex.android.local.LocalPhase.Idle
                }.distinctUntilChanged().collect { quiet ->
                    if (quiet && busy) {
                        delay(BREAK_DELAY_MS) // let the last words finish before anything covers the screen
                        runCatching {
                            app.shilex.android.store.Ads.naturalBreak(
                                this@MainActivity,
                                // Never during a voice-control session (an ad needs a tap to close).
                                handsFree = app.shilex.android.control.ControlSession.active.value,
                                adFree = app.shilex.android.store.Store.state.value.adFree,
                            )
                        }
                    }
                    busy = !quiet
                }
            }
        }
    }

    private companion object {
        const val BREAK_DELAY_MS = 1_200L
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        listenIfAsked(intent)
    }

    override fun onStart() {
        super.onStart()
        VoiceSession.get(this).screenVisible = true
    }

    // Leaving the screen no longer stops listening: VoiceService keeps the session going.
    override fun onStop() {
        super.onStop()
        VoiceSession.get(this).screenVisible = false
    }

    /**
     * Opened as the phone's digital assistant (holding the power or Home button, or a corner
     * swipe), or opened at all with "Listen as soon as it opens" on (Samsung's side key "Open
     * app" is a normal launch): start listening straight away, as the mic button does. Phone
     * commands need no Gemini key. Only if the mic is already allowed.
     */
    private fun listenIfAsked(intent: Intent?) {
        val assist = intent?.action == Intent.ACTION_ASSIST
        val launched = intent?.action == Intent.ACTION_MAIN && intent.hasCategory(Intent.CATEGORY_LAUNCHER)
        if (!assist && !(launched && app.shilex.android.data.Settings(this).listenOnOpen)) return
        listenNow(if (assist) "opened as assistant" else "opened with listen-on-open")
    }

    private fun listenNow(why: String) {
        val micAllowed = checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        Diag.i("session: $why (mic allowed=$micAllowed)")
        if (!micAllowed) return
        // Never listen on a locked phone: whoever holds it could use the assistant.
        val keyguard = getSystemService(KeyguardManager::class.java)
        if (!keyguard.isKeyguardLocked) {
            assistant.start()
            return
        }
        Diag.i("session: phone locked, asking to unlock first")
        keyguard.requestDismissKeyguard(
            this,
            object : KeyguardManager.KeyguardDismissCallback() {
                override fun onDismissSucceeded() = assistant.start()
            },
        )
    }
}
