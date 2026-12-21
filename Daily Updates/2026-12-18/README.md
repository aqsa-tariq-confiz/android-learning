# Friday, 18 December 2026 (continued on Monday, 21 December)

**Topics:** Networking and the repository (Week 3, the plan's 17 Dec session, carried over)

**Status:** Partly done. Networking is mostly done. Local storage (Room), the plan's 18 Dec session, has not been started.

This folder covers the work from both days. It was not pushed at the end of Friday, so the code from 18 and 21 December was committed together on 21 December.

## What I built

The song list in TaskManager now shows real songs from the public **iTunes Search API** instead of 100 placeholder songs.

**Friday, 18 December**

- Added Retrofit, the Gson converter and the OkHttp logging interceptor, plus the `INTERNET` permission.
- `ITunesApi`: the service interface for `GET /search` with `term`, `entity` and `limit` query parameters.
- `ApiClient`: builds Retrofit once, with a 10 s connect timeout, a 15 s read timeout, and full request/response logging.
- `SearchResponseDto` and `TrackDto`: classes that match the JSON.
- A first test call that logged the search results in Logcat.

**Monday, 21 December**

- Showed the API results in the song list. The test call ran on the phone and showed the songs. An earlier "Unable to resolve host" error turned out to be the phone having no internet connection.
- Moved the call out of the fragment, into a repository and ViewModel:
  - **`SongRepository`** makes the call and maps each `TrackDto` to the app's `Song` model (the album becomes the description).
  - **`Result<T>`** wraps the answer as Loading, Success or Error.
  - **`SongListViewModel`** uses `Transformations.switchMap`, so a new search term starts a new search.
  - **`SongListViewModelFactory`** passes the repository to the ViewModel.
  - **`SongListFragment`** shows a spinner while loading, the list on success, or an error message such as "No internet connection".

The repository version builds, but has not been tested on a device yet.

## Topics

**Networking and the repository**

- [x] Retrofit and OkHttp: service interfaces and converters
- [x] Interceptors, logging and timeouts
- [ ] Error bodies: errors show the HTTP status code only
- [x] JSON to DTO, and DTO to domain mapping
- [x] Repository pattern with real data
- [x] A typed `Result` wrapper for success, error and loading
- [ ] Pagination basics

**Local storage** (not started)

- [ ] Room: entities, DAOs and queries
- [ ] Relations, type converters and migrations
- [ ] Observable queries returning `LiveData` / `Flow`
- [ ] `SharedPreferences` vs `DataStore`
- [ ] Single source of truth and an offline-first cache

**Still open from earlier days**

- [x] `Transformations.switchMap`: used for the search term
- [ ] State vs one-off events, and the single-event problem
- [ ] MVC / MVP / MVVM compared
- [ ] Short RxJava orientation

## Files

Copies of the versions at the end of 21 December. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`ITunesApi.java`](ITunesApi.java), [`ApiClient.java`](ApiClient.java)
- [`SearchResponseDto.java`](SearchResponseDto.java), [`TrackDto.java`](TrackDto.java), [`Song.java`](Song.java)
- [`Result.java`](Result.java), [`SongRepository.java`](SongRepository.java)
- [`SongListViewModel.java`](SongListViewModel.java), [`SongListViewModelFactory.java`](SongListViewModelFactory.java)
- [`SongListFragment.java`](SongListFragment.java), [`fragment_song_list.xml`](fragment_song_list.xml)

## Next

Test the repository version on the phone, then Room (local storage)
