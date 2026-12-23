# Shilex for Android

*Formerly called JARVIS. Saying "Jarvis" still works.*

A voice assistant for your Android phone that talks in **English, Hindi and Hinglish**, uses your
apps for you, and **asks before anything risky**. It runs on Google Gemini with **your own free
API key**: no account, no subscription, no other AI app needed.

> **Download:** the latest signed APK is on the [Releases](../../releases/latest) page.
> Install steps: [INSTALL.md](INSTALL.md).
>
> **Why does the download still say JARVIS?** The latest release, 0.2.2, came out before the
> rename. It is the same app. The code here is 0.2.3, which is not released yet, so a few
> things below (the new name, opening with the power button) are not in the 0.2.2 APK.

## What it can do

- **Talk:** tap the mic in Shilex and speak, or type. Or open it with a button: hold the power
  or Home button (as your phone's assistant), or Samsung's side key double press, and it
  starts listening right away.
  It keeps listening for your next command for as long as you choose (15 s to "until I say
  stop"); say "stop" or "stop listening" to end.
- **Your messages:** "What did I miss?" says who wrote, what it says and a possible next step
  (codes hidden, scam links flagged); "keep an eye on my messages" says who messages as it
  happens, never repeating what it already told you. Replies: it reads your reply back and
  sends only after **you** say "yes" / "haan".
- **Calls, WhatsApp, SMS, email:** opens the right app with everything filled in; you tap
  Send or Call.
- **Calendar:** "what's on today?", "add a meeting tomorrow at 4" (you tap Save).
- **Memory:** "remember I parked on level 2", then ask for it later.
- **Use any app** (with Phone control on): reads the screen, taps, types and scrolls; can tap
  image-only buttons by looking at the screen. By voice: "tap Subscribe", "scroll down", "go back",
  also in Hindi ("Subscribe दबाओ", "नीचे स्क्रीन करो", "वापस जाओ").
- **Phone basics:** alarms, timers, reminders, music, volume, flashlight, weather, web search.

## Safety rules (in code, not just in the AI's instructions)

- It **never pays**, types a PIN, password or OTP, or opens banking, UPI, password-manager,
  Play Store or Settings apps. At those steps it shows a **"Your turn"** card and waits for you.
- Send, Call, Delete, Book and similar taps show an **Allow** card that only your finger can press.
- Text from other people (screens, messages, emails, invites) can't make it act: after reading
  it, calls, messages, bookings and memory changes need your tap.
- Memory refuses anything that looks like a password, PIN, OTP or card number.

See [PRIVACY.md](PRIVACY.md) for exactly what leaves the phone.

## Ads

The app is free and shows occasional Google AdMob ads. They never appear while it is listening
or over other apps. Details are in [PRIVACY.md](PRIVACY.md).

## What you need

- Android 10 or newer (Android 11+ for "tap by sight").
- A free **Gemini API key** from [Google AI Studio](https://aistudio.google.com/apikey).
  The free tier has daily limits; on the free tier Google may use requests to improve its
  products. Turning on billing for your key raises the limits and stops that.

## Build it yourself

Requirements: JDK 17 and the Android SDK (platform 36, NDK 27.0.12077973, CMake 3.22.1).

```bash
./gradlew :app:testGithubDebugUnitTest   # unit tests
./gradlew :app:assembleGithubDebug       # debug APK in app/build/outputs/apk/github/debug/
```

The first build downloads the offline speech model (Vosk, Apache-2.0) and checks it against a
pinned SHA-256. Release builds are signed with a key passed in through the `SHILEX_KEYSTORE`
and `SHILEX_KEYSTORE_PASSWORD` environment variables; without them the release APK is unsigned.

## Help and bugs

- Found a bug or have an idea? [Open an issue](../../issues/new/choose).
- Found a security problem? Don't open an issue: see [SECURITY.md](SECURITY.md).

## Licence

[GNU GPL v3.0 or later](LICENSE): you may use, study, change and share Shilex, even
commercially, but if you share a changed version you must publish its full source code under
the same licence. Third-party parts and their licences: [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

Shilex is an independent hobby project. It is not affiliated with or endorsed by Google,
WhatsApp, Marvel or any other company named here.
