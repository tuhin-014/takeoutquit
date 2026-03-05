# TakeoutQuit - Phase 1 (Build This Week)

## What to Build Now

### Core Features (MVP)

1. **Dashboard Screen**
   - Big number: Total money saved (days × $25)
   - Streak counter
   - "I Didn't Order Today!" big button
   
2. **Tracker**
   - Tap calendar day to mark "No Delivery"
   - Green = success, Gray = not marked
   
3. **Streak System**
   - Current streak (days in a row)
   - Best streak (all time)
   
4. **Settings**
   - Set average order amount ($ default = $25)
   - Reset data

---

## Technical

### iOS
- SwiftUI + SwiftData
- Single view app for now
- Store locally

### Android  
- Jetpack Compose + Room
- Single activity

### Data to Save
- List of dates marked "no delivery"
- Current streak
- Best streak
- Average order amount setting

---

## Screen Layout

```
┌─────────────────────┐
│  TakeoutQuit 🍕    │
├─────────────────────┤
│                     │
│   💰 $325          │
│   Saved This Month │
│                     │
│   🔥 7 Day         │
│   Streak           │
│                     │
│  ┌───────────────┐ │
│  │ I Didn't Order │ │
│  │    Today!     │ │
│  └───────────────┘ │
│                     │
│   January 2026     │
│  M  T  W  T  F  S │
│     1  2  3  4  5 │
│  ✓  ✓  ✓  ✓  ✓  ✓ │
│                     │
│   [Settings]        │
└─────────────────────┘
```

---

## Files to Create

### Android
- MainActivity.kt
- MainScreen.kt (Compose)
- DataStore / Room for dates
- Theme colors

### iOS
- ContentView.swift
- TakeoutData.swift (SwiftData model)
- Assets

---

## Bundle ID
`com.vertexlabsolutions.takeoutquit`
