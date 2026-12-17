# Thursday, 17 December 2026

**Topic:** UI state with a ViewModel (Week 3, finishing the plan's 16 Dec topics)

**Status:** Partly done. Networking (the plan's 17 Dec session) has not been started and moves to the next session.

## What I built

The song detail screen in TaskManager now draws itself from one state object:

- **`SongDetailUiState`** is an immutable object holding the title, loading flag, lyrics and favorite. Every change makes a new copy (`withLoading`, `withLyrics`, `withFavorite`).
- **One observer** in the fragment replaces the separate lyrics and summary observers. The **Load lyrics** button is disabled while loading.
- **`LyricsRepository`** now does the loading instead of the ViewModel. It still returns placeholder text after 3 seconds.
- **`SongDetailViewModelFactory`** builds the ViewModel with its repository and `SavedStateHandle`.
- **`SavedStateHandle`** stores the lyrics and favorite, so they can be restored if Android kills the app in the background.

This also fixes yesterday's "1 words" count while loading.

## Topics

**Carried over from 16 December**

- [x] One immutable `UiState` object
- [x] ViewModel factories
- [x] `SavedStateHandle`
- [ ] State vs one-off events, and the single-event problem
- [ ] `Transformations.switchMap`
- [ ] MVC / MVP / MVVM compared
- [ ] Short RxJava orientation

**Networking and the repository**

- [ ] Repository pattern: started, with placeholder data only
- [ ] Retrofit and OkHttp: service interfaces and converters
- [ ] Interceptors, logging and timeouts
- [ ] Error bodies
- [ ] JSON to DTO, and DTO to domain mapping
- [ ] A typed `Result` wrapper for success, error and loading
- [ ] Pagination basics

## Known issues

- The lyrics are saved to `SavedStateHandle` from a background thread. This should move to the main thread.
- The favorite message says "Added" even when removing, and its Undo does not change the favorite yet.

## Files

Copies of today's versions. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`SongDetailUiState.java`](SongDetailUiState.java)
- [`SongDetailViewModel.java`](SongDetailViewModel.java)
- [`SongDetailViewModelFactory.java`](SongDetailViewModelFactory.java)
- [`LyricsRepository.java`](LyricsRepository.java)
- [`SongDetailFragment.java`](SongDetailFragment.java)

## Next

Retrofit: load real data through the repository
