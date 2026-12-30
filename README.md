# Android News Feed App

An Android Java news reader powered by **The Guardian API** with asynchronous article loading, contributor attribution, and one-tap browser navigation.

## Key Improvements

- Replaced deprecated `jcenter()` with `mavenCentral()` and added `android:exported="true"` for Android 12+
- Fixed JSON parsing crashes on missing/empty `tags` arrays and null HTTP responses
- Fixed `StringIndexOutOfBoundsException` when parsing publication dates
- Added `ViewHolder` pattern, list clearing before refresh (preventing duplicates), and browser intent safety checks
- Redesigned news item card layout (`wrap_content` height, proper `0dp` weights, higher-contrast colors)

## Setup

Open the project in Android Studio, sync Gradle, and run on an emulator or device.

## License

MIT License — see [LICENSE](LICENSE).
