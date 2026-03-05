# TakeoutQuit - Product Requirements Document

## Phase 1: Core MVP (Build First)

### App Name
**TakeoutQuit** 🍕

### Bundle ID
`com.vertexlabsolutions.takeoutquit`

---

## Phase 1: Core Features (MVP)

### What to Build
Essential tracking features to launch fast.

### Features

#### 1. Dashboard (Home Screen)
- Total money (calculated saved display: days × $25)
- Current streak counter
- This month's stats
- "I Didn't Order Today!" button

#### 2. Takeout Avoidance Tracker
- Tap to mark days you didn't order delivery
- Calendar view (color-coded: green = success, gray = not tracked)
- Daily/weekly/monthly toggle

#### 3. Streak System
- Current streak (days in a row)
- Longest streak record
- Streak milestones: 7, 14, 30, 60, 90 days

#### 4. Savings Calculator
- Auto-calculate: days avoided × $25
- Manual override option
- Show breakdown: principal + fees + tips saved

#### 5. Quick Add
- One-tap "No Delivery Today" button
- Also allow: "Ordered Today" to correct

#### 6. Settings
- Change average order amount
- Reset data
- App info

---

## Phase 2: Engagement (Week 2)

### Features to Add

#### 7. Shareable Cards
- "I saved $XXX this month!"
- Download as image
- Multiple designs

#### 8. Achievements/Badges
- "7-Day Streak"
- "$100 Saved"
- "First Week Complete"
- "Month Master"

#### 9. Monthly Reports
- Summary of month's progress
- Total saved
- Best streak

---

## Phase 3: Pro Features (Week 3-4)

### Premium Features ($4.99/mo)

#### 10. Meal Ideas Library
- 100+ quick home meal recipes (< 15 min)
- Categories: Breakfast, Lunch, Dinner, Snacks
- Cost per meal estimate

#### 11. Grocery Optimization
- "Instead of $30 pizza delivery, buy $15 groceries"
- Comparison calculator

#### 12. Smart Meal Planner
- Weekly meal plan suggestions
- Based on savings goal

#### 13. AI Fridge Chef (AI)
- Input: "What ingredients do you have?"
- Output: Recipe suggestions
- Uses Google Gemini API

#### 14. AI Craving Coach (AI)
- Chat when you want to order
- Uses Google Gemini API
- Personalized responses

#### 15. 24-Hour Purchase Lock
- Must wait 24hrs before ordering
- Lock button

#### 16. Craving Log
- Log: what you wanted, when, why
- Did you order? (Yes/No)

---

## Phase 4: Social & Gamification (Week 5)

#### 17. XP System
- Earn XP for each day no delivery
- Bonus XP for streaks

#### 18. Levels
- "Delivery Addict" → "Home Cooking Novice" → "Chef" → "Master"
- Visual level display

#### 19. Family Mode
- Track household savings
- Family member profiles

#### 20. Community Challenges
- 30-Day No Delivery Challenge
- Join challenges with others

#### 21. Leaderboard
- Friend rankings
- Weekly/Monthly views

---

## Phase 5: Advanced (Week 6+)

#### 22. Delivery App Blocker (Android)
- Block DoorDash, UberEats, etc.
- Usage stats

#### 23. Trigger Detection
- Log time, location, emotion when urge hits
- AI identifies patterns
- "You order most on Fridays at 9PM"

#### 24. Receipt Scanner
- Scan takeout receipts
- Track actual spending
- Compare to savings

#### 25. Health Integration
- Apple HealthKit / Google Fit
- Link calories saved from home cooking

---

## Technical Specs

### iOS
- **Framework:** SwiftUI + SwiftData
- **Min iOS:** 16.0
- **Architecture:** MVVM

### Android
- **Framework:** Jetpack Compose + Room
- **Min SDK:** 26 (Android 8)
- **Architecture:** Clean Architecture

### Data
- Local storage (SQLite/Room)
- No cloud sync in Phase 1

### APIs
- Google Gemini API (for AI features)

---

## Color Scheme

| Color | Hex | Usage |
|-------|-----|-------|
| Primary Orange | #FF6B35 | Main actions, streak |
| Success Green | #22C55E | Success days |
| Background Light | #FAFAFA | Light mode bg |
| Background Dark | #1F2937 | Dark mode bg |
| Accent Yellow | #F59E0B | Warnings, streaks |

---

## App Store Listing

### Name
**TakeoutQuit** 🍕

### Subtitle
"Stop Ordering Food Delivery. Save $300/Month."

### Description
"Break free from food delivery addiction. Track your savings, build healthy home-cooking habits, and achieve your financial goals. Features: savings tracker, streak counter, meal ideas, and more!"

### Keywords
```
quit food delivery, stop doordash, ubereats addiction, save money cooking, meal prep, budget food, spending tracker, cooking habit, no delivery, quit takeout, food delivery tracker
```

### Screenshots (Phase 1)
1. Dashboard with savings
2. Calendar view
3. Streak display

---

## GitHub Repos

- **Android:** `tuhin-014/takeoutquit`
- **iOS:** `tuhin-014/takeoutquit-ios`

---

## Timeline

| Phase | Features | Week |
|-------|----------|------|
| 1 | Core (Dashboard, Tracker, Streaks, Savings) | 1 |
| 2 | Engagement (Share Cards, Achievements, Reports) | 2 |
| 3 | Pro (Meal Ideas, AI Coach, 24hr Lock) | 3-4 |
| 4 | Social (XP, Levels, Family, Challenges) | 5 |
| 5 | Advanced (Blocker, Triggers, Health) | 6+ |

---

## Monetization

| Tier | Price | Features |
|------|-------|----------|
| Free | $0 | Phase 1-2 features |
| Pro Monthly | $4.99/mo | All features |
| Pro Lifetime | $14.99 | All forever |

---

*Last Updated: March 5, 2026*
