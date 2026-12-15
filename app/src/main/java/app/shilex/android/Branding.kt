package app.shilex.android

/** User-visible names, mirroring `src/shilex/branding.py`. Change both on a rename. */
object Branding {
    const val ASSISTANT_NAME = "Shilex"

    /** The name as the command matchers see it, after [callName]. */
    const val CALL_NAME = "shilex"

    /**
     * Ways recognisers write the name, rewritten to [CALL_NAME]: "Shilex" heard as "shy lex" or
     * in Devanagari, and "Jarvis", the app's old name, which people who used it before still say.
     */
    private val NAME_HEARD = Regex(
        "(?i)\\b(shilex|shylex|shailex|shilecks|shelex|selex|shi lex|shy lex|shai lex|she lex|jarvis)\\b|शिलेक्स|शाइलेक्स|शायलेक्स|शीलेक्स|जार्विस|जारविस|जार्वीस",
    )

    /**
     * What the offline model (Vosk, which only knows dictionary words) writes for "Shilex": "she
     * looks", "she likes", "lux". Only at the start of what was said, so "tell her she likes it"
     * is left alone. "Turn off Shilex" comes out as "officially lux".
     */
    private val NAME_HEARD_FIRST = Regex("(?i)^(?:(yeah|hey|hi|a|ok|okay) )?(?:she looks|she likes|she lux|the lux|lux)\\b")
    private val OFF_HEARD = Regex("(?i)^(?:turn )?off(?:icially)? (?:she looks|she likes|lux)$")

    fun callName(text: String): String {
        val t = OFF_HEARD.replace(text.trim(), "turn off $CALL_NAME")
        return NAME_HEARD.replace(NAME_HEARD_FIRST.replace(t) { m -> listOf(m.groupValues[1], CALL_NAME).filter { it.isNotEmpty() }.joinToString(" ") }, CALL_NAME)
    }
}
