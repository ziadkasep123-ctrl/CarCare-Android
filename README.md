# CarCare Android Application

A beginner-friendly Android coursework project built with **Java + XML**.

## Features
- Home screen with maintenance services in a RecyclerView
- Service details screen
- Booking form with input validation and CheckBox
- AlertDialog confirmation and Toast messages
- Booking confirmation screen
- Explicit Intents for screen navigation and data passing
- Implicit Intent to open the phone dialer
- LinearLayout, ConstraintLayout, ScrollView, ImageView and buttons

## Open in Android Studio
1. Extract the `CarCare` folder.
2. Open Android Studio.
3. Choose **Open** and select the extracted `CarCare` folder (the one containing `settings.gradle`).
4. Wait for Gradle Sync to finish.
5. If Android Studio asks to install Android SDK 35 or a compatible build tools version, accept the installation.
6. Run the app on an Android emulator or a connected Android phone.

## Package
`com.example.carcare`

## Important
- The services and prices are sample data for coursework demonstration.
- This app does not submit bookings to a real service center.
- The phone number in the dialer is a demonstration number and should be replaced with the number your instructor/team chooses.

## Build an APK without installing Android Studio (GitHub Actions)

This project includes a GitHub Actions workflow at `.github/workflows/build-apk.yml`.

1. Create a GitHub repository and upload the contents of this `CarCare` folder (the folder contents, not an extra nested `CarCare` folder).
2. Open the repository's **Actions** tab.
3. Select **Build CarCare APK** and click **Run workflow** (or wait for the first push build).
4. When the run finishes successfully, open the run and download the **CarCare-debug-apk** artifact.
5. Extract the downloaded artifact. It contains `app-debug.apk`. Transfer it to your Android phone and install it. If Android asks, allow installation from that browser/file manager.

The APK is a debug build for testing/screenshots, not a Play Store release. The workflow must complete successfully before an APK exists.
