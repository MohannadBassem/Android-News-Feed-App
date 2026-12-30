<div align="center">
  <h1>📰 Android News Feed App</h1>
  <p>A native Android Java news reader powered by <strong>The Guardian API</strong> with asynchronous article loading, contributor attribution, and one-tap browser reading.</p>

  <p>
    <img src="https://img.shields.io/badge/Android-Java-3DDC84?style=for-the-badge&logo=android&logoColor=black" alt="Android" />
    <img src="https://img.shields.io/badge/API-The_Guardian-052962?style=for-the-badge" alt="The Guardian API" />
    <img src="https://img.shields.io/badge/Gradle-Maven_Central-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
    <img src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge" alt="MIT License" />
  </p>
</div>

---

## ✨ Features

- **Live Guardian Feed** — Fetches real-time headlines, sections, publication dates, and contributor tags via HTTPS
- **Network Awareness** — Checks connectivity before fetching and displays clear empty/offline states
- **Crash-Safe Parsing** — Safely handles missing/empty `tags` arrays, null HTTP responses, and malformed dates
- **Smooth List Performance** — `ViewHolder` pattern inside `TheAdapter` and duplicate-free list refreshes
- **Safe Browser Handoff** — Verifies an external browser app exists before firing `ACTION_VIEW` intents
- **Refreshed Card UI** — Clean typography, proper `0dp` weighted rows, and accessible high-contrast color palette

---

## 🗂️ Key Files

```text
app/src/main/
├── AndroidManifest.xml                   # Permissions & explicit android:exported="true"
├── java/.../
│   ├── MainActivity.java                 # Loader callbacks, connectivity & intent handling
│   ├── TheLoaderOfNews.java              # Background data loader
│   ├── TheQuery.java                     # HTTP request & resilient JSON parser
│   ├── TheAdapter.java                   # ViewHolder-backed article adapter
│   └── TheNewsAppGetMethods.java         # Article data model
└── res/
    ├── layout/theitems.xml               # Redesigned news card layout
    └── values/colors.xml                 # High-contrast theme palette
```

---

## 🚀 Setup

1. Clone this repository and open it in **Android Studio**.
2. Wait for **Gradle Sync** (repositories migrated from deprecated `jcenter()` to `mavenCentral()`).
3. Run the app on an emulator or physical Android device.

---

## 📄 License

Distributed under the **MIT License** — see [LICENSE](LICENSE).
