# Wednesday, 23 December 2026

**Topics:** Moving to the team's Android Studio version, and loading real lyrics from a second API

**Status:** Partly done. The plan's 22 and 23 Dec sessions (Java-Kotlin interop, unit tests, UI tests, performance and leaks) have not been started.

## What I built

**1. Both projects now open in Android Studio Quail (2026.1.3)**

I moved from Android Studio Rabbit to Quail, the version my team uses, because Rabbit was crashing often. Quail could not sync the projects: they used Android Gradle Plugin (AGP) 9.5, and Quail supports up to AGP 9.3.0.

- TaskManager and ComposePlayground: AGP 9.5.1 / 9.5.3 → **9.3.0** in `gradle/libs.versions.toml`
- Added `android.r8.gradual.support=true` to `gradle.properties`, which AGP 9.3 needs for the existing `optimization.packageScope` release setting
- No source code changes were needed. Both projects build, in debug and release.

**2. Load lyrics now calls a real lyrics API**

The **Load lyrics** button on the song detail screen used to show placeholder text. It now loads the song's lyrics from the free [lyrics.ovh](https://api.lyrics.ovh) API, for example `GET https://api.lyrics.ovh/v1/Coldplay/Yellow`.

- **`LyricsAPI`**: the service interface, with the artist and title as `@Path` parameters
- **`LyricsResponseDto`**: the JSON shape, `{ "lyrics": "..." }`
- **`LyricsApiClient`**: a second Retrofit client, because this is a different website from iTunes
- **`LyricsRepository`**: calls the API and returns a `Result` (loading, success or error). No database: lyrics go straight from the API to the screen. A 404 becomes "No lyrics found for this song".
- **`SongDetailViewModel`**: listens to the repository's `LiveData` with `MediatorLiveData` and turns each `Result` into a new `UiState`. The background executor is no longer needed.
- **`SongDetailUiState`**: now also holds the artist and an error message

The app builds, but the lyrics call has not been tested on a device yet.

**3. Home screen**

Removed the Relative, Frame and Constraint layout buttons from the home screen, and renamed "Linear List" to "Songs".

## Topics

**Planned for 22 December** (not started)

- [ ] Calling Kotlin from Java and Java from Kotlin
- [ ] JUnit, Mockito, fakes vs mocks
- [ ] Tests for ViewModels, repositories and Room

**Planned for 23 December** (not started)

- [ ] Espresso UI tests
- [ ] Profiling CPU, memory and network
- [ ] Memory leaks and LeakCanary

**Practised today**

- [x] Adding a second API to an existing app: interface, DTO, client, repository
- [x] A repository without a database
- [x] Android Studio and AGP version compatibility

## Known issues

- Long lyrics are cut off, because the detail screen cannot scroll yet.
- lyrics.ovh does not have lyrics for every song.

## Files

Copies of today's versions. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`LyricsAPI.java`](LyricsAPI.java), [`LyricsResponseDto.java`](LyricsResponseDto.java), [`LyricsApiClient.java`](LyricsApiClient.java)
- [`LyricsRepository.java`](LyricsRepository.java)
- [`SongDetailViewModel.java`](SongDetailViewModel.java), [`SongDetailUiState.java`](SongDetailUiState.java), [`SongDetailFragment.java`](SongDetailFragment.java)

## Next

Test the lyrics on a phone, then unit tests and the release build for the 24 December walkthrough
