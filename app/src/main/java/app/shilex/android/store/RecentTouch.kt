package app.shilex.android.store

/**
 * When the person last touched JARVIS's own screen. A full-screen ad needs a tap on ✕ to close,
 * so it is shown only to someone who has just touched the screen ([PassRules.interstitialAllowed]).
 * The tap that starts listening doesn't count: a helper may tap the mic for someone who then
 * uses JARVIS by voice only and couldn't close an ad.
 */
object RecentTouch {
    @Volatile var last = 0L
        private set
    @Volatile private var before = 0L

    /** A finger went down on JARVIS's screen. */
    fun down(now: Long) {
        before = last
        last = now
    }

    /** The touch that just happened started listening: forget it. */
    fun startedListening() {
        last = before
    }
}
