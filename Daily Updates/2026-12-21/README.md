# Monday, 21 December 2026

**Topics:** Local storage with Room (carried over from Week 3)

**Status:** Partly done. Clean architecture, MVVM and MVI (the plan's 21 Dec session) has not been started.

## What I built

The song list in TaskManager now saves the iTunes songs in a local **Room** database and shows them from there, so songs that were loaded before still appear without internet.

- **`SongEntity`**: the `songs` table (id, title, artist, album, and the search term it came from).
- **`SongDao`**: a query that returns `LiveData`, plus insert and delete.
- **`AppDatabase`**: creates the database once for the whole app.
- **`SongRepository`** now works offline-first:
  1. The screen only reads from Room, the single source of truth.
  2. The iTunes call writes the new songs into Room on a background thread.
  3. Room notices the change, and the list updates by itself.
  4. If the call fails and nothing is saved yet, the screen shows "No internet connection".
- The search term is now "cold play".

The ViewModel and fragment did not need to change, apart from passing the database to the repository.

Tested on a phone on 21 December: Room works.

## Topics

**Local storage**

- [x] Room: entities, DAOs and queries
- [x] Observable queries returning `LiveData`
- [x] Single source of truth and an offline-first cache
- [ ] Relations, type converters and migrations
- [ ] `SharedPreferences` vs `DataStore`

**Clean architecture, MVVM and MVI** (not started)

- [ ] Data, domain and presentation layers, and the dependency rule
- [ ] Use cases
- [ ] Domain models vs DTOs vs UI models: the app already has `TrackDto`, `SongEntity` and `Song`
- [ ] Package-by-feature vs package-by-layer, and Gradle modules
- [ ] Unidirectional data flow
- [ ] MVI: reducer and sealed intents, compared with Redux

**Still open from earlier days**

- [ ] Dependency injection: Dagger and Hilt, and WorkManager
- [ ] Error bodies and pagination
- [ ] State vs one-off events, and the single-event problem
- [ ] MVC / MVP / MVVM compared
- [ ] Short RxJava orientation

## Known issues

- A search that returns no songs would leave the spinner on, because nothing is saved and Room never sends a list.
- The build warns that the Room schema is not exported. Setting `exportSchema = false` would silence it.

## Files

Copies of today's versions. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`SongEntity.java`](SongEntity.java), [`SongDao.java`](SongDao.java), [`AppDatabase.java`](AppDatabase.java)
- [`SongRepository.java`](SongRepository.java)
- [`SongListViewModel.java`](SongListViewModel.java), [`SongListFragment.java`](SongListFragment.java)

## Next

Clean architecture, then unit tests (the plan's 22 Dec session)
