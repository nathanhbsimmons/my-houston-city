# My Houston City

An Android city guide app for Houston, TX built with Kotlin and Jetpack Compose.

## About

My Houston City lets you browse curated places across five categories:

- **Coffee Shops** — Blacksmith, Antidote, Agora
- **Restaurants** — Pappadeaux, Ninfa's, Killen's
- **Kid-Friendly** — Space Center Houston, Children's Museum, Houston Zoo
- **Parks** — Hermann Park, Buffalo Bayou Park, Memorial Park
- **Shopping** — The Galleria, Rice Village, Highland Village

Tap any place to see its photo, description, and address.

## Adaptive Layout

The app uses Material 3 adaptive navigation that responds to screen size:

| Window Size | Navigation |
|---|---|
| Compact (phone) | Bottom navigation bar |
| Medium (tablet portrait) | Navigation rail |
| Expanded (tablet landscape / desktop) | Permanent navigation drawer + two-pane layout |

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM with `ViewModel` and `StateFlow`
- **Window size classes:** `androidx.compose.material3.windowsizeclass`

## Getting Started

1. Clone the repo
2. Open in Android Studio
3. Run on an emulator or physical device (API 24+)

> `local.properties` is not committed — Android Studio will generate it automatically with your local SDK path.
