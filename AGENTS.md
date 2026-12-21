# AGENTS.md

## Overview
This project is a modular Android/Kotlin shopping cart system with domain-driven design, supporting complex discount logic and Firebase integration. The architecture is multi-module, separating domain, data, features, and utilities for clear boundaries and testability.

## Architecture & Module Boundaries
- **Domain Layer**: Contains business logic for cart, shop, and discounts. Only one discount per product is allowed. See `modules/domain/` and `modules/domainModels/`.
- **Data Layer**: Handles persistence and local data sources. See `modules/data/` and `modules/data-base/`.
- **Features**: UI and feature modules (e.g., `home`, `productlist`) are in `modules/features/`.
- **Firebase Integration**: Managed via `modules/firebase/`, with Koin DI setup. See `FirebaseConfigManagerImpl.kt` and `InitFirebaseUseCaseImpl.kt`.
- **Utilities**: Shared helpers and coroutine dispatchers in `modules/utilities/`.

## Dependency Injection
- Uses **Koin** for DI. All modules register their own Koin modules, aggregated in `DefaultKoinInitializer` (`app/src/main/java/com/mtfuji/sakura/shoppingcart/di/DefaultKoinInitializer.kt`).
- DI modules are bootstrapped in `MyApplication.kt`.

## Data Flow & Communication
- Domain logic is exposed via use cases and injected into features.
- Firebase config is initialized at app startup (`MyApplication.kt`), using coroutine scope and DI.
- Cross-module communication is via DI and explicit module dependencies in Gradle.

## Build & Test Workflows
- **Build**: Use `./gradlew assembleDebug` for debug builds. All modules use Java 17 toolchain.
- **Test**: Run unit tests with `./gradlew test` and instrumented tests with `./gradlew connectedAndroidTest`.
- **Debug**: Compose UI debugging enabled via `debugImplementation(libs.androidx.ui.tooling)`.

## Project-Specific Conventions
- **Discounts**: Only one discount per product; see domain logic for enforcement.
- **Firebase**: Remote config defaults and fetch/activate logic are handled via flows and coroutines.
- **Coroutines**: DispatcherProvider abstraction for coroutine context, injected via Koin.
- **Compose**: UI features use Jetpack Compose, enabled in `build.gradle.kts`.
- **Module Naming**: All modules are under `modules/`, named by responsibility.

## Integration Points
- **Firebase**: Analytics and Remote Config via `libs.firebase.analytics` and `libs.firebase.config`.
- **Koin**: DI setup in each module, aggregated in app DI initializer.
- **Compose Navigation**: Navigation handled via `libs.androidx.navigation.compose`.

## Examples
- DI setup: `DefaultKoinInitializer.boot(app)` aggregates modules.
- Firebase config: `InitFirebaseUseCaseImpl` initializes remote config with defaults and fetches values.
- Test pattern: Use `StandardTestDispatcher` and `DispatcherProvider` for coroutine tests.

## Key Files & Directories
- `modules/domain/`, `modules/data/`, `modules/features/`, `modules/firebase/`, `modules/utilities/`
- `app/src/main/java/com/mtfuji/sakura/shoppingcart/MyApplication.kt`
- `app/src/main/java/com/mtfuji/sakura/shoppingcart/di/DefaultKoinInitializer.kt`
- `modules/firebase/src/main/java/com/mtfuji/sakura/firebase/FirebaseConfigManagerImpl.kt`
- `modules/firebase/src/main/java/com/mtfuji/sakura/firebase/usecases/InitFirebaseUseCaseImpl.kt`

## References
- See [README.md](README.md) for challenge context and discount requirements.
- For more, see https://agents.md/

