# Android Kotlin project: Student ID Verification with the FaceOnLive SDK

> Check that a student using campus services is the enrolled person.

**Engine:** On-device engine (AAR)  
**Deployment:** Offline on device  
**Language:** Kotlin  
**SDK repo:** [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android)

## About the use case

Campus systems use the check for library, lab and exam access. Limit results to the access decision.

## Files

- `app/build.gradle`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/app/CheckActivity.kt`
- `app/src/main/java/com/example/app/Verifier.kt`

## Run it

1. Open the folder in Android Studio (Hedgehog or newer).
2. Copy `facerecognitionsdk.aar` into `libs/`.
3. Set your license key in `Verifier.kt` and keep it out of git.
4. Run on a physical arm64 phone.

## How it works

```
Camera  ->  App (Kotlin)  ->  FaceOnLive engine on device  ->  decision
```

The SDK does the biometric work on-premise. This project only moves data between the screen and the SDK and turns the result into a decision.

## Troubleshooting

- **Activation fails.** Licenses are bound to the app ID or bundle ID. Check that the key was issued for this app.
- **UI freezes.** Run engine calls on a background thread, never the main thread.

Personal test project for the FaceOnLive SDK. The SDK itself is documented in [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).
