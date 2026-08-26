# Intents Demo

An Android app that demonstrates common implicit intents through a simple card-based interface.

## Features
- List of basic intents: Call, SMS, Email, Camera, Gallery, Share, Website, Map
- Each card opens a shared detail screen that triggers the actual system intent
- Handles missing apps gracefully instead of crashing
- Requests runtime permissions where needed (e.g. Camera)
- Locked to portrait mode

## Tech Stack
- Java
- Android SDK (Intents, Explicit & Implicit)
- Material CardView

## How It Works
The main screen lists intent types as cards. Tapping a card passes the intent type to a single reusable detail screen, which then fires the corresponding Android intent (Dial, SMS, Email, Camera, Gallery, Share, or View).

## Screenshots
| Main List | Call (Dial) | Send Email | Send Text |
|---|---|---|---|
| ![Main List](screenshots/main_list.jpeg) | ![Call](screenshots/call_dial.jpeg) | ![SMS](screenshots/send_sms.jpeg) | ![Email](screenshots/send_email.jpeg) |

| Open Camera | Open Gallery | Share Text | Open Website | Open Map |
|---|---|---|---|---|
| ![Camera](screenshots/open_camera.jpeg) | ![Gallery](screenshots/open_gallery.jpeg) | ![Share](screenshots/share_text.jpeg) | ![Website](screenshots/open_website.jpeg) | ![Map](screenshots/open_map.jpeg) |

## Setup
1. Clone the repo
2. Open in Android Studio
3. Run on an emulator or physical device
