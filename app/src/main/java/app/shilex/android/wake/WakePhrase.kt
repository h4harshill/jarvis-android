package app.shilex.android.wake

/**
 * The assistant's name as people say it before a command ("hey shilex, go back"). There is no
 * wake word any more: listening starts only from the mic button, the orb on Home or typing.
 * This only helps strip the name from what was heard.
 */
object WakePhrase {
    /** How people address the assistant. */
    val PHRASE = "Hey ${app.shilex.android.Branding.ASSISTANT_NAME}"

    private val NAME = app.shilex.android.Branding.CALL_NAME

    /** Openers people use before the name ("hey/hi/ok shilex"). */
    private val OPENERS = setOf("hey", "hi", "hay", "a", "ok", "okay", "he", "yeah")

    /** True if [text] (what the command recogniser heard) is nothing but the name, with nothing asked. */
    fun onlyThePhrase(text: String): Boolean {
        val words = app.shilex.android.local.HindiWords.latin(text).lowercase().replace(Regex("[^a-z ]"), " ").trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return words.isNotEmpty() && words.size <= 3 && words.all { it in OPENERS || it.startsWith(NAME.take(4)) }
    }
}
