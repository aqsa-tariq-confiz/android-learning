# Tuesday, 15 December 2026

**Topic:** Threading in Java (Week 3, the plan's 14 Dec session)

**Status:** Done

## What I built

A **Load lyrics** button on the song detail screen in TaskManager. It shows "Loading...", does 3 seconds of simulated slow work in the background, then shows the result without freezing the screen.

I built it in stages. The earlier versions are kept as comments in the code for comparison:

1. `new Thread(...)` with a `Handler` to return to the main thread
2. An `ExecutorService` with a fixed pool of 3 threads
3. `CompletableFuture`, which is the version running now

## Topics covered

| Topic | Where |
|---|---|
| Main/UI thread rule and ANRs | Slow work runs in the background; views are only updated on the main thread |
| `Thread`, `Handler`, `Looper` | Stage 1; the `Handler` is still used to post results to the main thread |
| `ExecutorService` and thread pools | `Executors.newFixedThreadPool(3)`, shut down in `onDestroy()` |
| Callbacks and callback hell | Example kept as comments (`LyricsCallback` and nested calls) |
| `Future` / `CompletableFuture` | `supplyAsync` → `thenApply` → `thenAccept`, with errors handled in `exceptionally` |
| Why `AsyncTask` is deprecated | Studied, no code |

The screen may be closed before the work finishes, so the code checks `getView() != null` before updating the text.

## Files

Copies of today's versions. The runnable app is in [`Mob Dev/`](../../Mob%20Dev).

- [`SongDetailFragment.java`](SongDetailFragment.java)
- [`fragment_song_detail.xml`](fragment_song_detail.xml)

## Next

Observability: `LiveData`
