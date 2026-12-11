# Nova Browser

A Samsung One UI-inspired Android browser starter built on GeckoView and Jetpack Compose.

## Included in this source package

- GeckoView-backed web content surface
- Search/address bar with URL normalization and DuckDuckGo search
- Back, forward, reload, new-tab and tab-list controls
- Private-tab UI entry point (session isolation is **not yet implemented**)
- Dark appearance toggle and settings surface
- Launcher vector icon
- Unit tests for address/search normalization
- GitHub Actions workflow that builds and uploads a debug APK
- R8/minification disabled by default

## Build

1. Install Android Studio with Android SDK 35 and JDK 17.
2. Open this directory in Android Studio.
3. Allow Gradle to sync and resolve dependencies.
4. Run `./gradlew test assembleDebug` (or use Android Studio).
5. Find the debug APK at `app/build/outputs/apk/debug/app-debug.apk`.

The workflow in `.github/workflows/android.yml` also builds the APK on GitHub Actions and uploads it as an artifact.

## Important implementation status

This is a functional browser shell, not the complete feature set from the requested specification. The GeckoView dependency is currently declared as `133.+` to match the supplied project notes; pin a verified exact GeckoView artifact before a release.

The current UI's tracker-shield, desktop-site and reader-mode switches are preferences only. They do not yet change GeckoView engine behavior. Private-tab UI is present but does not yet create a verified isolated/private GeckoSession. GPC, RFP, cookie partitioning, DNS-over-HTTPS, extension installation, downloads, password vault, biometric lock, site permission TTLs, session restore, tab groups and a network privacy harness are not implemented in this starter.

Do not publish this build as a privacy-hardened browser. Complete engine-level configuration and regression tests first. In particular, do not claim GPC/RFP protection until an instrumented test verifies the actual engine behavior.

## Security

- Never commit keystore files or `keystore.properties`.
- Keep release minification disabled until GeckoView keep rules and full regression tests pass.
- Pin dependency versions before release.
- Review GeckoView security updates regularly.
