# SØL Android UI work

This branch adds the first integrated SØL monochrome UI layer to the BitChord Android app while preserving BitChord's existing playback and lyrics behaviour.

## Integrated
- `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/ui/player/NowPlayingScreen.kt`: the existing full player is now wrapped in the scoped SØL theme. Existing queue, playback, gestures, video, lyrics providers, translations, and party-sync features remain in place.
- `app/src/main/java/com/music/bitchord/ui/components/MiniPlayer.kt`: the existing mini-player now uses the SØL charcoal glass surface, silver text and controls, and subtle chrome hairline border. Existing drag, swipe, playback, and Haze behaviour is preserved.

## SØL components
- `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/sol/theme/SolTheme.kt`: obsidian/silver/chrome tokens, chrome gradient, frosted surface helper, and scoped Material theme.
- `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/sol/lyrics/SolLyrics.kt`: standalone lyric surface with blurred artwork backdrop, word-time highlighting, line-time fallback, autoscroll, and tap-to-seek. It is an optional component; the existing production lyrics panel remains the active panel so its translation, romanization, sharing, and provider integrations are not lost.

## Build and validation
- `.github/workflows/sol-android-build.yml` builds `:app:assembleProdRelease` on SØL branch pushes, pull requests to main, or manual dispatch, and uploads the APK as an artifact.
- The workflow does not require signing secrets. Without a configured release keystore, Gradle produces an unsigned APK that can be installed only after local signing; it is not a Play Store-ready signed release.
- The existing `.github/workflows/android.yml` release workflow remains intact apart from allowing SØL branch pushes.
- A successful GitHub Actions run is still required to confirm the build. The repository connector can edit source and open a PR but does not expose workflow dispatch; the new PR trigger will start validation.

## Dependencies and licensing
- No new Gradle dependencies are required; the implementation uses Compose dependencies already declared by `sharedUi/build.gradle.kts`.
- The repository's root `LICENSE` is GNU GPL-3.0. These additions remain within the repository's existing license. Do not remove upstream copyright notices.
