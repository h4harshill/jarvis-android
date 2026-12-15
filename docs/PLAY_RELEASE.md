# Google Play release notes for Shilex 0.2.3

Updated 15 December 2026 for 0.2.3 (versionCode 5): the app is renamed from JARVIS to Shilex
("Jarvis" still works by voice), Settings texts are simpler, and Shilex can be opened with a
button (assistant gesture, or Samsung's side key with "Listen as soon as it opens"), listening.
0.2.2 (versionCode 4) removed: no wake word, hands-free mode, floating orb,
"display over other apps", talk over, wave to interrupt or routine learning. The user taps the mic;
Shilex keeps listening for the next command for the time they chose, until they say "stop".

## Upload file (0.2.3)

- `dist-local/Shilex-0.2.3-play.aab` (53.7 MB, 53,741,814 bytes, not in git), built 15 Dec 2026 with
  `:app:bundlePlayRelease`, versionName 0.2.3, versionCode 5, targetSdk 36. Don't upload the older
  `JARVIS-0.2.2-play.aab` or `app-play-release.aab` in the same folder.
- SHA-256 `ba1684520445f7c51e2fd080d14f7e7a2286b72b5e7df175c176c36f4f198074`.
- Package name `app.shilex.android` is registered for Android developer verification in the
  Shilex developer account (submitted 15 Dec 2026, in Google's review); the app can be created in
  Play Console once it is approved.
- Signed with the Shilex key (certificate SHA-256 `01:4C:15:BC:…:5C:3B`): use it as the **upload
  key** and let Play App Signing hold the app-signing key.
- Native libraries (Vosk, echo canceller, AndroidX, JNA) are all 16 KB aligned (checked with
  llvm-readelf). ONNX Runtime is gone.
- Real AdMob IDs are built in (from `~/.gradle/gradle.properties`). `PURCHASE_VERIFY_URL` is not
  set, so the ad-free pass Buy button stays hidden until the verification server exists.

## Policy re-check (14 Dec 2026)

- No new Accessibility or AI-agent rule since 28 Nov was found; the autonomous-action ban and the
  declaration + prominent-disclosure rules below still apply
  (https://support.google.com/googleplay/android-developer/answer/10964491).
- Exact alarms: the app uses `SCHEDULE_EXACT_ALARM` (user-grantable, for reminders; falls back
  to inexact if refused), not the restricted `USE_EXACT_ALARM`. If Play Console asks about exact
  alarms, answer "reminders the user sets by voice".

Prepared 28 November 2026 from the official pages below (read that day). Policies change; check
each link again before submitting. Nothing here is approval by Google.

## Sources checked (28 Nov 2026)

- Use of the AccessibilityService API: https://support.google.com/googleplay/android-developer/answer/10964491
- Policy announcement, 29 Oct 2026 (isAccessibilityTool / disclosure clarification, ≥30 days to comply): https://support.google.com/googleplay/android-developer/answer/18100766
- Permissions and APIs that access sensitive information: https://support.google.com/googleplay/android-developer/answer/16558241
- Target API level: https://support.google.com/googleplay/android-developer/answer/11926878 and https://developer.android.com/google/play/requirements/target-sdk
- Foreground service types (microphone, while-in-use): https://developer.android.com/develop/background-work/services/fgs/service-types and https://developer.android.com/about/versions/14/changes/fgs-types-required
- Testing requirement for new personal accounts: https://support.google.com/googleplay/android-developer/answer/14151465
- Play Billing deprecation schedule: https://developer.android.com/google/play/billing/deprecation-faq ; prepaid plans: https://developer.android.com/google/play/billing/subscriptions and https://developer.android.com/google/play/billing/lifecycle/subscriptions
- AdMob placement policy: https://support.google.com/admob/answer/6275345 and https://support.google.com/admob/answer/6128877
- Firebase Analytics data collection / consent mode: https://firebase.google.com/docs/analytics/android/configure-data-collection and https://developers.google.com/tag-platform/security/guides/app-consent?platform=android

## Decisions made for the Play build (flavor `play`)

| Topic | Rule found | What the Play build does |
|---|---|---|
| AI and Accessibility | The API may not be used to let an app autonomously initiate, plan and execute actions; fixed, rule-based automation is allowed. | **Gemini cannot read or operate the screen** (no `ui_*`, ticket-booking or screen-reading tools; `open_app` doesn't return the screen; the instructions say so). Accessibility is used only for direct voice commands with fixed rules: back, home, scroll, tapping a button the user names ("tap Subscribe"), and pressing Play after the user asks for a song or video. The GitHub APK keeps the opt-in Gemini screen control. |
| `isAccessibilityTool` | Only for apps whose core purpose is supporting people with disabilities; others need prominent disclosure and consent. | **Not set.** Shilex's primary purpose is a general voice assistant; voice navigation alone doesn't make it an accessibility tool. A prominent disclosure (what is read, that it stays on the phone, what taps happen) is shown before the Accessibility settings open. Re-assess only if the app is repositioned as a disability tool; that is Google's call. |
| Target SDK | New apps and updates: Android 16 (API 36) from 31 Aug 2026. | `compileSdk`/`targetSdk` 36, AGP 8.13.2, Gradle 8.14.3, Kotlin 2.2.21. |
| 16 KB pages | Native libraries must be 16 KB aligned for apps targeting Android 15+. | ONNX Runtime removed in 0.2.2; every library in the 0.2.2 bundle has 16 KB (0x4000) LOAD alignment. |
| Microphone FGS | A microphone foreground service can't be started from the background; needs a visible notification. | 0.2.2: started only after the user taps the mic (or starts Shilex as the assistant), while a conversation or command turn is active, so the user can keep talking in other apps; stops when listening ends ("stop", time-out, or the notification). Nothing listens between requests and nothing starts at boot. Declare the microphone FGS in Play Console with a video. |
| Play Billing | Library 8+ required for new apps/updates from 31 Aug 2026. Prepaid plans don't auto-renew; users top up. | Billing 8.3.0; one subscription product with a **prepaid 12-month base plan** (₹99). Pending purchases enabled for prepaid plans. |
| Ads | Ads must not sit next to navigation or interactive controls, overlap content or mimic controls. | One adaptive banner, labelled "Ad", at the bottom of Shilex's own Activity page; max 3 a day, 30 min apart. Full-screen ads: see "Ads change" below (max 2 a day, only on Shilex's own screen after a conversation, only if the person touched the screen in the last 90 s other than the tap that started listening, never during a phone-control session). Never during listening, commands, confirmations, numbers or the lock screen. |
| Consent | EEA/UK consent via a certified CMP; Firebase consent mode. | Google UMP: consent info refreshed; the form is never forced on screen (no ads until answered); "Ad privacy choices" in Settings. Firebase collection off until the user opts in; ad storage/personalisation signals denied; advertising ID and SSAID collection off. |
| External payments | Digital benefits must use Play Billing. | The UPI "Support" section is hidden in the Play build. |

## How a direct command reaches a tap (traced)

Mic tap → `LocalTurn` (phone recogniser or offline Vosk; `VoiceService` keeps it alive in other apps) →
`LocalRouter`/`NavRouter`/`CommandWords` (pure rules) → `NavActions` → `ScreenTaps.tapLabel` →
`ControlService.click` → **`ActionGate.tap`** → `performAction`.
Every tap, typed text and global action, from any route (a button named by voice, YouTube/music
scripts, and in the GitHub build Gemini tools), passes `ActionGate` inside `ControlService`:
refuses on the lock screen, in protected apps (banking, UPI, wallets, password managers, Play
Store, Settings, Shilex itself), on password/PIN/OTP fields and payment buttons; Send, Call,
Delete, Book, Share and similar need a single-use approval that only Shilex's Allow card creates
after a finger presses it (60 s, one control). Screen text, notifications, web pages, media audio
and model output can't create an approval. Unit tests: `ActionGateTest`, `VoiceControlTest`.

## Security and privacy audit (28 Nov 2026)

- Exported components: only `MainActivity` (launcher and ASSIST). Services, receivers and the new
  `UnlockActivity` are not exported. Accessibility service is protected by `BIND_ACCESSIBILITY_SERVICE`.
- Backups: `allowBackup=false`; data-extraction rules exclude everything.
- Secrets: the Gemini key is encrypted with an Android Keystore key. No keys, keystores,
  google-services.json or PEM files are in git (`.gitignore` covers them). Signing passwords come
  from the macOS Keychain at build time only.
- Network: HTTPS/WSS only (Gemini, Open-Meteo, AdMob, Firebase, Play, your verification server).
- Logs: the diagnostic log holds timings and states only; no words, screen text, labels, keys or
  purchase tokens (checked by grep after removing the temporary test logging).
- Not claimed: that the app is hack-proof or bug-free.

## Builds

- Release App Bundle: `./gradlew :app:bundlePlayRelease` with `SHILEX_KEYSTORE` and
  `SHILEX_KEYSTORE_PASSWORD` set (as `scripts/android_release.py` does). Built locally on 28 Nov
  2026, signed with the existing Shilex key (use it as the **upload key**; enrol in Play App
  Signing).
- GitHub APK: `:app:assembleGithubRelease`, same key, so it updates 0.1.0 in place.
- A Play-installed copy is signed by Google's app-signing key, so the GitHub APK and the Play
  version can't update each other; users switching must uninstall first (losing local data).

## What you must set up (accounts)

1. **Play Console**: create the app (package `app.shilex.android`), enrol in Play App Signing,
   upload the AAB to Internal testing. If your developer account is personal and newer than
   13 Nov 2023: closed test with ≥12 testers opted in for 14 continuous days before production.
2. **Ad-free pass**: Monetize → Subscriptions → product id `ad_free_pass` → base plan id
   `prepaid-12-months`, type **Prepaid**, duration 12 months, price ₹99 (Play shows local prices).
3. **Verification server** (`server/verify-purchase/`): create a Google Cloud project, a service
   account, link it in Play Console → Users and permissions (view financial data, manage orders),
   run `make_keys.py`, store the private key in Secret Manager, deploy `main.py` (Cloud Run
   functions), then put `PURCHASE_VERIFY_URL=https://…` and `PURCHASE_VERIFY_PUBLIC_KEY=…` in
   `~/.gradle/gradle.properties`. Until then the Buy button stays hidden. Optional later: Real-time
   developer notifications for faster refund handling (the app already re-checks daily).
4. **AdMob**: create the app and one banner unit; set `ADMOB_APP_ID` and `ADMOB_BANNER_ID` in
   `~/.gradle/gradle.properties` (test IDs are used otherwise). Link AdMob to the Play listing.
   Set up the EEA/UK consent message (Privacy & messaging).
5. **Firebase**: add an Android app `app.shilex.android`, download `google-services.json` to
   `app/` (never commit it). Without it, statistics are simply off. In GA4: mark `command_done`
   as a key event; weekly active users with `command_done` (`result = ok`), cohort retention on
   `command_done`, success rate = ok/(ok+failed), `duration` buckets, `ad_free_verified`.
   Firebase's own `user_engagement` is on-screen time; idle background listening isn't counted.
6. **Gemini key for reviewers**: create a separate Google Cloud project with a Gemini API key
   restricted to the Generative Language API, a small quota and a budget alert; give it only in
   Play Console → App content → App access; delete it after review. Never use your personal key.

## Drafts for Play Console

### Store listing
- **Title:** Shilex: AI Voice Assistant
- **Short description:** Use your phone by voice in English, Hindi and Hinglish. Tap once, then talk.
- **Full description:**
  Shilex lets you use your phone with your voice. Tap the mic once, then: open YouTube and play a
  video, go back, go home, scroll down, or say "tap" and a button's name.
  It keeps listening for your next command for as long as you choose, until you say "stop".
  It understands English, Hindi and Hinglish ("Subscribe दबाओ", "नीचे स्क्रीन करो", "वापस जाओ"), and
  navigation words in Gujarati, Marathi, Bengali, Tamil, Telugu, Kannada, Malayalam, Punjabi and Urdu.
  - "What did I miss?": who wrote, what it says and what you might do next.
  - Private by design: voice navigation and simple commands run on your phone.
  - Ask anything else with your own Google Gemini key (optional).
  - Safe: Send, Call, Delete and Book always wait for a person to tap Allow; Shilex never pays,
    never types passwords, PINs or codes, and never unlocks your phone.
  - All voice features are free. Occasional ads can be removed with a ₹99 pass for 12 months
    (no automatic renewal), once the pass is switched on.
- **Category:** Tools (or Productivity). **Contains ads:** Yes. **In-app purchases:** Yes (only
  list it once the pass is live).

### Accessibility declaration (Permissions declaration form)
- Core feature using the API: voice navigation. After tapping the mic the user says a command;
  Shilex performs that one action with Android's Accessibility API: global Back/Home, scroll, and
  tapping the control the user named ("tap Subscribe"). It reads which controls are on screen to
  find that one; this stays on the device, isn't stored or sent.
- No autonomous actions: no AI model chooses or performs taps; each action follows a fixed rule
  from the user's own command. Risky actions (send, call, delete, book) require a physical tap on
  Allow; payments, passwords and protected apps are refused.
- `isAccessibilityTool`: not declared.
- **Demo video (≤ 2 min):** show the "Phone control" disclosure screen and turning the service on;
  tap the mic → "open YouTube" → "tap Subscribe" → "scroll down" → "go back"; a Send
  button showing the Allow card, then "cancel"; the Settings app being refused; "stop" ending
  listening.

### Foreground service (microphone) declaration
Purpose: after the user taps the mic, keep hearing their follow-up commands while they are in
another app (for example YouTube), for the time they chose in "Wait for my next command". It
starts only from a user tap or the assistant gesture, shows the "Shilex is listening"
notification, and stops when the user says "stop", the time runs out, or they tap Stop on the
notification. Nothing listens between requests. Demo video: tap the mic, say "open YouTube",
show the notification while YouTube is open, say "scroll down", then "stop" and show the
notification gone.

### Data safety form (Play build)
- **Collected:** App activity → App interactions (command type, success, coarse duration) and
  Purchase history (verified pass), only if the user opts in to usage statistics; Device or other
  IDs (Firebase app-instance ID; advertising ID by AdMob for ads); App info and performance
  (diagnostics: none sent). Purpose: analytics; advertising (AdMob); app functionality (purchase
  verification).
- **Shared:** advertising ID and device data with Google AdMob for ads.
- **Voice / audio:** processed on device for commands; sent to Google Gemini
  only when the user uses Gemini with their own key (disclose under Audio → Voice or sound
  recordings: "processed ephemerally, not stored by the developer"), and to the phone's speech
  service only if the user enables it.
- **Optional:** usage statistics yes (off by default). **Encrypted in transit:** yes.
  **Deletion:** data on device deleted on uninstall; Analytics reset when statistics are turned off.

### Ads declaration
Contains ads: Yes (AdMob banner on one in-app page and at most two full-screen ads a day on
Shilex's own screen after a conversation; none in voice flows or over other apps). Advertising ID:
yes, used by AdMob for ads.

### Content rating (IARC questionnaire)
Utility/assistant app; no violence, sexual content, gambling or user-generated content shared
publicly; shares location: no; digital purchases: yes. Expected rating: Everyone / 3+.

### Reviewer access (App access)
"No login needed. Voice navigation works without a key: Settings → Permissions → Phone control →
Turn on. Then tap the mic on Home, wait for the beep, and say 'open YouTube', 'scroll down',
'tap Subscribe', 'go back'. Say 'stop' to end listening. For Gemini questions, use this test key (restricted, temporary):
<paste reviewer key>. Ad-free pass: license testers can buy the ₹99 prepaid plan in test mode."

## Licensing to sort out before a monetised release

- **Open-Meteo** (weather): its free API is for non-commercial use. A Play build with ads or a
  paid pass is commercial: buy an Open-Meteo plan or switch provider before release.
- **GPL-3.0 + Google SDKs**: you own the copyright, so you can ship the Play build with Google's
  proprietary SDKs. If outside contributors' GPL code is ever merged, get their agreement first.
- **Wake word**: removed in 0.2.2; nothing from openWakeWord is in any build.

## Needs Google's judgment

- Whether the fixed YouTube/music "press Play" scripts are acceptable as rule-based automation.
- Whether the declared Accessibility use is approved without `isAccessibilityTool`.
- Microphone foreground service from the Accessibility service after reboot on Android 14+.

## Ads change (28 Nov 2026): GitHub APK too, banners + full-screen

- Both builds now carry AdMob (`store/Ads.kt`). The GitHub APK has no ad-free pass (Play Billing
  needs a Play install). AdMob's help says apps not publicly listed in a supported store get
  limited ad serving, so expect low fill until the Play listing exists and is linked in AdMob
  (support.google.com/admob/answer/9363762, /9776740).
- Full-screen (interstitial): preloaded; shown only right after a conversation ends while
  Shilex's screen is in front; at least 2 conversations apart, 30 min apart, 2 a day; never in
  a phone-control session (on the test phone the Back key did not close it, only the ✕ did), never for
  pass holders. AdMob guidance: natural breaks, no more than one per two user actions
  (support.google.com/admob/answer/6066980).
- Fixed: Google's consent check (UMP) was never called, so `canRequestAds()` stayed false and no
  banner could load. It now runs when the app opens.
- Real IDs: set `ADMOB_APP_ID`, `ADMOB_BANNER_ID`, `ADMOB_INTERSTITIAL_ID` in
  `~/.gradle/gradle.properties`; without them the builds use Google's test IDs.
- The Play Data safety form and the privacy policy must say ads are shown and that the
  advertising ID is used by AdMob (PRIVACY.md updated).

## Lock screen and typed commands (30 Nov 2026)

- New permission `CALL_PHONE` (both builds), used only for a call confirmed by voice on a locked
  phone (`CommsTools.lockedCall`; the phone itself checks "Call <name>?" was asked for that number
  within 60 s). Unlocked calls still open the dialer. `android.hardware.telephony` is declared not
  required. Play: CALL_PHONE is a normal runtime permission (not the restricted SMS/Call Log group);
  mention it in the store listing and Data safety (no data collected by it).
- Lock-screen use (`control/LockedUse`): always on since 0.2.2 (the Settings switch is gone). Only safe tools and
  confirmed calls; everything personal answers "unlock first"; habits are not sent to Gemini.
- Typed requests (Home "Type to Shilex") go through the phone's command path first
  (`LocalTurn.typed`), so phone commands work offline and without a key.
