# SØL Android UI work

This branch introduces the first SØL implementation layer for the BitChord Android app.

## Added
- `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/sol/theme/SolTheme.kt`: monochrome obsidian/silver tokens, chrome gradient, frosted surface helper, and a scoped Material theme.
- `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/sol/lyrics/SolLyrics.kt`: SØL lyric surface, blurred artwork backdrop, timed word highlighting, line-timed fallback, autoscroll, and tap-to-seek.

## Existing app integration
- The Android app already uses Jetpack Compose and the shared UI module.
- The existing mini-player is `app/src/main/java/com/music/bitchord/ui/components/MiniPlayer.kt`.
- The existing full player and lyrics are in `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt` and `PlayerLyrics.kt`.
- These new composables are an implementation layer, not yet a replacement for those established screens. The existing player has complex playback, queue, video, gesture, translation, and party-sync behaviour; replacing it wholesale without wiring those contracts would regress the app.
- No new Gradle dependencies are required; the code uses Compose dependencies already declared by `sharedUi/build.gradle.kts`.

## Build
The repository already has `.github/workflows/android.yml`, which builds `assembleProdRelease` and uploads phone, Wear OS, and TV APK artifacts. Run it with GitHub Actions **workflow_dispatch** on this branch to validate the changes. The workflow expects the existing signing and service secrets; the Gradle build can produce an unsigned release APK when a keystore is absent, but the current workflow's artifact name assumes signing is configured.

## Licensing
The repository's existing root `LICENSE` is GNU GPL-3.0. These additions are intended to remain in the same repository and under that existing license. Do not replace or remove the upstream copyright notices.
