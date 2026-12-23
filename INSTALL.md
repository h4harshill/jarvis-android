# Installing Shilex

Shilex isn't on the Play Store, so it's installed from the APK file.

1. **Download** the APK from the [latest release](../../releases/latest) on your phone. The current
   one is `JARVIS-0.2.2-Android.apk`, from before the rename; in it the app is called JARVIS.
   From 0.2.3 on, the file is `Shilex-<version>-Android.apk`.
2. *(Optional, recommended)* **Check the file.** The release notes list its SHA-256; it must
   match. Every release is signed with the same key, whose SHA-256 fingerprint is
   `01:4C:15:BC:4A:2C:E2:05:FC:F0:35:35:BB:08:70:8D:78:BA:89:E4:C6:1B:FD:16:E5:83:F2:A0:7A:F2:5C:3B`.
   Android refuses to update Shilex with a file signed by any other key.
3. **Open the APK.** Android asks to allow installing from your browser or Files app
   ("Install unknown apps"): allow it for that app, then tap **Install**.
4. **Open Shilex** and follow the setup: allow the microphone. The free Gemini API key from
   [Google AI Studio](https://aistudio.google.com/apikey) is optional: voice navigation and
   phone commands (open apps, back, volume, torch, time) work without it; questions
   and messages need it.

## Voice control (for someone who can't easily touch the phone)

A helper does these steps once, by touch:

1. **Phone control:** Shilex → Settings → Permissions → Phone control → Turn on → Shilex → On.
   On Android 13+, Android first blocks this for installed-from-file apps: open
   **Settings → Apps → Shilex → ⋮ (top right) → Allow restricted settings**, then turn on Shilex
   under **Settings → Accessibility → Installed apps**.
2. **Keep it running:** Settings → Permissions → Work in other apps → set Shilex to
   **Unrestricted** (Samsung: Battery → Unrestricted), so the phone doesn't cut a conversation
   short in other apps.
3. **How long Shilex waits for the next command:** Settings → Voice control → Wait for my next
   command: 15, 20, 30 or 60 seconds, or "Until I say stop" (default 20 seconds).
4. *(Optional)* **Open it with a button:** Settings → Voice control → Open with the power button
   → Set up.
   - **Samsung:** Side key → Double press → Open app → Shilex. Then turn on **Listen as soon as
     it opens**. A double press of the side key now opens Shilex, listening.
   - **Other phones:** make Shilex the assistant app. Holding the power (or Home) button then
     opens it, listening.
   On a locked phone it asks you to unlock first.

Then tap the mic and say: "open YouTube" → "tap Subscribe" (any button, by its name) →
"scroll down" → "go back". Hindi and Hinglish work too ("Subscribe दबाओ",
"नीचे स्क्रीन करो", "वापस जाओ", or "Subscribe dabao", "neeche scroll karo", "wapas jao").
Say "help" to hear the commands.

- **"Stop"** or **"stop listening"**: listening ends; tap the mic to start again.
- **"Shilex off" / "Shilex band karo"**: also ends screen control. (The old name, "Jarvis", still works.)
- **"Microphone off"**: all listening stops until someone taps the mic.

Shilex listens only after the mic is tapped (there is no wake word), and lets go of the
microphone as soon as listening ends.

## Optional features

- **Notification briefing** ("What did I miss?", "WhatsApp ka summary batao"): Settings →
  Notification briefing → Notification access → Open → Shilex → Allow. To have the phone read
  briefings itself, turn on "Read notifications out loud" and tick the apps it may read.
- **Locked phone:** safe requests (time, weather, battery, torch, volume, music, alarms, timers,
  general questions) and calls confirmed by voice work while the phone stays locked; nothing
  personal is read.

## Updating

Download the newer APK and open it: it installs over the old one and keeps your settings.
Settings for features that were removed (wake word, floating orb, talk over, wave to interrupt,
voice volume, routine learning) are ignored; anything they saved stays on the phone.

## Uninstalling

Settings → Apps → Shilex → Uninstall. This deletes everything Shilex stored.
