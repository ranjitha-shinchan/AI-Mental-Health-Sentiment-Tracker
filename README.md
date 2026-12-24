# Student 1 — Android frontend and Firebase
Owns the host Android project, Java/XML login/dashboard, Firebase Authentication, RTDB security and repository, mood fusion, history and reports. The other three folders own their individual feature sources; this host references them without copying.

## Setup (all four folders required)
1. Extract the four sibling directories without renaming them. Open this directory in Android Studio with JDK 17, SDK 34 and Gradle 8.2. AGP 8.2.2 is pinned; install Gradle 8.2 locally and run `gradle wrapper --gradle-version 8.2` if a wrapper is desired. Wrapper binaries are not bundled.
2. Register Android package `com.tour2tech.mentalhealth` in Firebase. Enable Email/Password Authentication and create a Realtime Database. Download real `google-services.json` into `app/`; it must include the database URL or add your Realtime Database URL in Firebase configuration. Never commit personal config or service credentials.
3. Deploy `firebase/database.rules.json` in the Firebase console (or from `firebase/` with `firebase deploy --only database --project YOUR_PROJECT`). Do not use public rules.
4. Follow Student 2 README to train/export the model. Student 3 works offline after transcription. Student 4 has local guidance plus optional protected AI endpoint. Set `GUIDANCE_URL` in app/build.gradle only if deployed.
5. Sync and Run on a device. From shell with SDK and Gradle configured: `gradle :app:assembleDebug`. Camera and speech use external Android activities; no direct camera/mic permissions are needed. Internet is needed for Firebase and videos.

## Git organization
Use one shared repository with these four top-level directories. Each student should commit only their own directory on their own branch, starting from the same base. After review, merge the four branches and retain the sibling directory layout. Individual folders are not independently buildable Android apps. Do not rewrite or manufacture historical commits. See CONTRIBUTION_RECORD.md.

## Data and limitations
`moodHistory/{uid}/{id}` holds selected mood and server timestamp; `diary/{uid}/{id}` stores user-approved entry and timestamp. No face images or speech transcripts are uploaded. Reports count entries by local calendar dates; they are not clinical assessments. No APK/device build was verified in the packaging environment. Test with two Firebase accounts and the checklist before submission.
