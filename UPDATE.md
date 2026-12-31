# Update and rollback

## Manual update

For a checked-out development or deployment copy, update only with a clean working tree:

```bash
git status --short
# Stop if there are any local changes.
git switch main
git fetch origin
git pull --ff-only origin main
```

Use JDK 17, Android SDK (matching the app's declared compile SDK), and Gradle 9.6.0 on `PATH`, matching the checked-in CI workflow. No Gradle wrapper is present. Build and lint before evaluating the unsigned APK for controlled testing:

```bash
gradle --no-daemon --stacktrace :app:lint
gradle --no-daemon --stacktrace :app:assembleRelease
```

The GitHub Actions workflow also builds the release APK on every push to `main` and uploads the APK as a workflow artifact.

## Rollback

Record the current revision before updating:

```bash
git rev-parse HEAD
```

If the updated revision fails validation, return to the last known-good commit explicitly:

```bash
git switch --detach <known-good-commit>
```

Use only a clean checkout. This leaves `main` and its history intact; return to the branch with `git switch main` when ready. Rebuild the known-good APK, but do not uninstall a working app to bypass signing/version checks.

## Automatic updates

The app does not currently implement runtime self-updating. APK distribution should remain a controlled release/deployment step until a signed release channel and an in-app update design are established. The GitHub Actions workflow provides automated builds, not automatic installation on user devices.

## Release provenance

The current workflow publishes an unsigned APK as a short-lived GitHub Actions artifact, not as a GitHub Release. Treat the artifact as a build output for controlled testing or deployment and verify the workflow run and commit before installation. A signed, versioned GitHub Release channel should be introduced before any automated distribution is enabled.

The CI-only disposable signing rehearsal builds the current version and one higher versionCode using the same ephemeral key and verifies package, signer and version metadata. Neither signed test APK is distributed. Successful physical upgrade and data retention are separate acceptance gates.
