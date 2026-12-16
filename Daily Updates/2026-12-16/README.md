# Wednesday, 16 December 2026

**Topics:** Observability, then ViewModel (Week 3, the plan's 15 and 16 Dec sessions)

**Status:** Partly done. The remaining topics are unticked below.

## What I built

The song detail screen in TaskManager now uses `LiveData` and a `ViewModel`:

- **Load lyrics** shows "Loading...", does 3 seconds of simulated slow work in the background, and the screen updates by observing `LiveData`. This replaces yesterday's `CompletableFuture` version.
- **A summary line** shows the word count and a ★ when the song is a favorite. It updates when either the lyrics or the favorite changes.
- **`SongDetailViewModel`** holds the data and the background work. The fragment only displays it and passes on button taps.

## Topics

**Observability**

- [x] `LiveData` and lifecycle-aware observation: `observe(getViewLifecycleOwner(), ...)`
- [x] `MutableLiveData`: `setValue` on the main thread, `postValue` from the background
- [x] `Transformations.map`: first version of the word count, kept as a comment
- [ ] `Transformations.switchMap`
- [x] `MediatorLiveData`: combines lyrics and favorite into the summary
- [ ] The single-event problem
- [ ] Short RxJava orientation

**ViewModel and UI state**

- [x] `ViewModel`: holds the screen's data, and stops its background work in `onCleared()`
- [x] `ViewModelProvider`
- [ ] ViewModel factories
- [ ] `SavedStateHandle`
- [ ] One immutable `UiState` object
- [ ] State vs one-off events
- [ ] MVC / MVP / MVVM compared

## Known issues

- "Loading..." is counted as "1 words" in the summary. A `UiState` object will fix this.
- The favorite message says "Added" even when removing, and its Undo does not change the favorite yet.

## Files

Copies of today's versions. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`SongDetailViewModel.java`](SongDetailViewModel.java)
- [`SongDetailFragment.java`](SongDetailFragment.java)
- [`fragment_song_detail.xml`](fragment_song_detail.xml)

## Next

`UiState`, then the remaining unticked topics
