# PopFlicks 🎬

PopFlicks is a modern Android application for discovering movies, exploring details, and managing a personal watchlist. Built with a focus on Clean Architecture and the latest Jetpack Compose libraries, it provides a smooth and reactive user experience.

---

## 📸 Screenshots

| Home Screen | Movie Details | Watchlist |
| :---: | :---: | :---: |
| ![Home](https://via.placeholder.com/200x400?text=Home+Screen) | ![Detail](https://via.placeholder.com/200x400?text=Detail+Screen) | ![Watchlist](https://via.placeholder.com/200x400?text=Watchlist+Screen) |

---

## 🛠 Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Declarative UI)
- **Dependency Injection:** [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
- **Local Database:** [Room](https://developer.android.com/training/data-storage/room)
- **Pagination:** [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-paged-data) (for smooth list loading)
- **Image Loading:** [Coil](https://coil-kt.github.io/coil/)
- **Concurrency:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)
- **Architecture:** MVVM + Clean Architecture (Data, Domain, Presentation)
- **Testing:** JUnit4, MockK, Coroutines Test

---

## 🚀 How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/PopFlicks.git
   ```

2. **Get an API Key:**
   - Sign up at [The Movie Database (TMDB)](https://www.themoviedb.org/).
   - Navigate to your account settings to generate an API Key.

3. **Configure the project:**
   - Open the project in Android Studio.
   - Locate your `local.properties` file in the root directory.
   - Add your API key as follows:
     ```properties
     TMDB_API_KEY="your_api_key_here"
     ```

4. **Build and Run:**
   - Sync the project with Gradle files.
   - Hit the **Run** button to launch the app on an emulator or physical device.

---

## 🏗 Architecture Overview

The app follows **Clean Architecture** principles to ensure scalability, maintainability, and testability:

- **Data Layer:** Handles API communication (Retrofit), local persistence (Room), and data mapping between DTOs and Domain Models.
- **Domain Layer:** Contains the "Source of Truth"—business models and Use Cases that encapsulate specific pieces of logic. It is completely independent of the UI and Frameworks.
- **Presentation Layer:** Uses **MVVM** pattern. ViewModels expose state via `StateFlow`, which is observed by Compose functions to render the UI reactively.

---

## 🧠 Assumptions & Decisions

- **API Key Security:** The API key is injected via `BuildConfig` using `local.properties` to avoid accidental commits to version control.
- **Image Quality:** Backdrop images use a higher resolution (w780) than posters (w500) to balance visual quality and performance.
- **Debounce Search:** Implemented a 300ms debounce on the search bar to prevent excessive API calls while the user is typing.
- **Swipe-to-Dismiss:** Chosen for the Watchlist to provide a native mobile experience for quick item removal.

---

## 📈 Future Improvements

Given more time, I would implement:
- **Full Offline Caching:** Use Room to cache "Popular Movies" so the app is usable without an internet connection.
- **UI Polish:** Add more complex transition animations between screens using `AnimatedContent`.
- **Advanced Filters:** Allow users to filter movies by release year, rating range, or specific genres.
- **Unit/UI Test Coverage:** Increase test coverage for the Repository layer and add Compose UI tests for critical user flows.
- **Dark Mode Optimization:** Fine-tune the theme colors for a more premium dark mode experience.

---

*Enjoy the show!* 🍿
