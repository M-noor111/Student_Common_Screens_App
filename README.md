## New Features Added 
- Adapter: ListView with an adapter to display application data
- Data Source: internal data stored in an ArrayList
- Options Menu: application-level actions in the toolbar
- Context Menu: long-press on an item for item-specific actions
- Popup Menu: additional options for individual items
- Tab Navigation: switch between different sections of the app
- Navigation Drawer: access different modules of the app

## Existing Features 
- Splash, Login, Registration, Forgot Password and Reset Password screens
- Input validation and explicit Intent navigation
- Dashboard, Profile and Settings screens
- Night-mode colors and strings.xml resources

## Data Source
Data is stored internally in an ArrayList and shown through an adapter.
No backend is required.

## Navigation Flow
Splash -> Login -> Dashboard
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login
Dashboard -> Navigation Drawer -> App modules (Profile, Settings, etc.)
Dashboard -> Tabs -> Different sections
Item list -> Long press -> Context Menu
Item list -> More icon -> Popup Menu
Toolbar -> Options Menu

## Technologies Used
- Android Studio
- Java
- XML
- Android SDK

## How to Run
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run on an emulator or device.
