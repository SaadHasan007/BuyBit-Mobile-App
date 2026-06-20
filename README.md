# BuyBit-Mobile-App

**BuyBit** is a hyperlocal marketplace and delivery platform that digitizes local commerce. It connects customers with riders and shops across multiple industries (grocery, restaurants, pharmacy, etc.) using hybrid ordering models—open shopping broadcast and cart checkout—powered by real-time GPS tracking and smart matching.

## Project Overview

BuyBit connects **Buyers**, **Delivery Riders**, and **Shop Owners** in a unified app ecosystem.

### Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI Framework | Jetpack Compose (Material 3) |
| Architecture | MVVM + Repository Pattern |
| DI | Hilt |
| Backend | Firebase (Auth, Firestore, Storage, FCM) |
| Maps | Google Maps Compose SDK |
| Navigation | Navigation Compose |

## Setup Instructions

1. Install Android Studio.
2. Open the `d:\BuyBit` folder.
3. Sync Gradle and install any missing SDK packages.
4. Add `app/google-services.json` if you use Firebase.
5. Replace `YOUR_GOOGLE_MAPS_API_KEY` with your Maps API key.

## Notes

- Do not commit `local.properties`.
- Do not commit build output or IDE files.
