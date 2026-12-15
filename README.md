# Android Learning

Practice projects from my Android training, covering classic XML views and Jetpack Compose.

| Folder | Project | Language | Focus |
|---|---|---|---|
| [`Mob Dev/`](Mob%20Dev) | **TaskManager** | Java (+ Kotlin for Compose) | XML layouts, RecyclerView, fragments, Navigation, Compose interop |
| [`ComposePlayground/`](ComposePlayground) | **ComposePlayground** | Kotlin | Jetpack Compose basics |

Each folder is a separate Android Studio project: open the folder itself (not this root) in Android Studio.

Day-by-day progress: [Daily Updates](Daily%20Updates).

The plan these projects follow: [Android Training Plan, 30 Nov – 24 Dec 2026](Android_Training_Plan_30Nov_24Dec_2026.pdf).

## TaskManager (`Mob Dev/`)

Topics practised, in order:

1. **XML layouts:** `LinearLayout`, `RelativeLayout`, `FrameLayout` and `ConstraintLayout` (a "Now Playing" screen and card variations).
2. **RecyclerView:** a song list with a `ViewHolder`, then `ListAdapter` + `DiffUtil` so only changed rows update (`SongAdapter`).
3. **Multiple view types:** a sectioned list with header rows and song rows, and click callbacks for both (`SectionAdapter`).
4. **Fragments and Navigation:** the list and a song detail screen as fragments, hosted by a `NavHostFragment`, with arguments passed using **Safe Args** (`SongListFragment`, `SongDetailFragment`, `nav_graph.xml`).
5. **Edge-to-edge:** window insets applied to the fragment container so content stays clear of the system bars.
6. **Compose inside XML:** the Settings screen rebuilt in Jetpack Compose and shown in a fragment through a `ComposeView` (`SettingsFragment`, `SettingsScreen.kt`).

## ComposePlayground

A Compose-only project for learning composables, state and lists:

- `ProfileCard`: a profile card layout with `Column`, `Row` and modifiers
- `SongRow`, `SongList` and `SongScreen`: a song list built with Compose, with click and delete actions
- `ProfileActivity`: a second Compose activity
