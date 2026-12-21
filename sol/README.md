# SØL

SØL is the monochrome, frosted-glass Android UI direction for this BitChord fork.

The initial implementation lives in `sharedUi/src/jvmSharedMain/kotlin/com/music/bitchord/sol/`:
- `theme/SolTheme.kt` — color tokens, chrome gradient, frosted-glass helper, scoped Material theme.
- `lyrics/SolLyrics.kt` — artwork-backed lyrics, word-time highlighting, line-time fallback, autoscroll, and tap-to-seek.

The existing BitChord player remains the playback and queue integration host. See [PATCH_NOTES.md](../PATCH_NOTES.md) for current integration boundaries and build instructions.

This project remains under the repository's existing GNU GPL-3.0 license.
