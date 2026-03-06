# OrderLess - Stop Food Delivery Addiction

## Product Requirements Document v2
*Updated: March 6, 2026 — Max's ASO-optimized revision*

---

## App Identity

### App Name
**OrderLess — Save Money, Cook More** 🍕

### Bundle ID
`com.vertexlabsolutions.takeoutquit`

### Category
**Primary:** Finance
**Secondary:** Health & Fitness

### App Store Subtitle
"Stop Food Delivery. Save $300/Month."

---

## Phase 1: Core MVP (v1.0 — Build & Submit)

### What to Build
Core tracking + notifications + craving timer. Ship fast, no AI, no API dependencies.

### Features

#### 1. Dashboard (Home Screen)
- Total money saved (days × user's avg order amount, default $25)
- Current streak counter with fire animation
- This month's stats (days saved, money saved, success rate)
- "I Didn't Order Today!" primary CTA button
- Weekly spending comparison bar (delivery vs cooking estimate)

#### 2. Takeout Avoidance Tracker
- Tap to mark days you didn't order delivery
- Calendar heatmap view (green = success, red = ordered, gray = not tracked)
- Daily/weekly/monthly toggle

#### 3. Streak System
- Current streak (days in a row without ordering)
- Longest streak record
- Streak milestones: 3, 7, 14, 30, 60, 90, 180, 365 days
- Streak freeze (1 per week — miss a day without breaking streak)

#### 4. Savings Calculator
- Auto-calculate: days avoided × avg order amount
- Manual override option for average order cost
- Show breakdown: food + delivery fees + service fees + tips saved
- Yearly projection: "At this rate you'll save $X this year"

#### 5. Quick Add
- One-tap "No Delivery Today" button
- Also allow: "I Ordered Today" to log honestly
- Optional: log what you cooked instead (for motivation)

#### 6. Craving Timer ⏱️ (NEW)
- "I want to order" button → starts 10-minute countdown
- Shows motivational messages during wait
- After 10 min: "Still want to order?" — most cravings pass
- Based on urge surfing technique (clinically validated)

#### 7. Smart Notifications 🔔 (NEW)
- Evening reminder: "It's 7PM — your peak ordering time. Stay strong! 💪"
- Customizable reminder times
- Streak milestone celebrations
- "You've saved $X so far this week" weekly summary
- Craving check-in: "How are you feeling about cooking tonight?"

#### 8. Shareable Milestone Cards
- "I saved $XXX by cooking at home!"
- "X-day streak — no food delivery!"
- Download as image for TikTok/Instagram/Twitter
- Multiple card designs (clean, bold, dark mode)
- Auto-generated at milestones

#### 9. Achievements/Badges
- "First Day" 🌱
- "7-Day Streak" 🔥
- "$100 Saved" 💰
- "Month Master" 🏆
- "$500 Saved" 🎉
- "90-Day Warrior" ⚔️
- 20+ badges total

#### 10. Settings
- Change average order amount (default $25)
- Set peak ordering times (for smart notifications)
- Notification preferences
- Dark mode
- Reset data
- Privacy policy / Terms
- App info

---

## Phase 2: Pro Features (v1.1 — Post-Approval)

### Premium Features ($4.99/mo or $14.99 lifetime)

#### 11. Monthly Reports
- Detailed summary with charts
- Total saved, best streak, success rate %
- Month-over-month comparison
- PDF export

#### 12. Meal Ideas Library
- 100+ quick home meal recipes (< 15 min prep)
- Categories: Breakfast, Lunch, Dinner, Snacks
- Cost per meal estimate vs delivery equivalent
- "Instead of $30 pizza delivery, make this $8 homemade pizza"

#### 13. Craving Log & Pattern Detection
- Log: what you wanted, when, why, mood
- Did you order? (Yes/No)
- ON-DEVICE pattern analysis (no AI API)
- "You order most on Fridays at 9PM when stressed"
- Weekly craving report

#### 14. 24-Hour Purchase Lock
- "Lock" button — commits you to not ordering for 24hrs
- Visual countdown timer
- Can't unlock early (accountability)

#### 15. Grocery Savings Calculator
- "Instead of $30 pizza delivery, buy $15 groceries"
- Side-by-side comparison
- Weekly grocery budget planner

#### 16. Advanced Statistics
- Trends over time (charts)
- Day-of-week analysis
- Time-of-day heatmap
- Money saved milestones timeline

---

## Phase 3: Social & Gamification (v1.2+)

#### 17. XP System & Levels
- Earn XP for each delivery-free day
- Bonus XP for streaks, cooking logs, craving resistance
- Levels: "Delivery Addict" → "Home Cook Rookie" → "Kitchen Pro" → "Master Chef"

#### 18. Community Challenges
- "30-Day No Delivery Challenge"
- Weekly challenges
- Anonymous leaderboards

#### 19. Family/Household Mode
- Track household savings together
- Family member profiles
- Combined savings display

---

## Removed from v1 (Deferred)

> **AI Features (Fridge Chef, Craving Coach)** — Requires Google Gemini API, adds Apple privacy review risk, API costs. Will add in v1.2+ with proper privacy disclosure.
>
> **Delivery App Blocker** — Android only, complex implementation, low priority.
>
> **Receipt Scanner** — Nice-to-have, not core value prop.
>
> **Health Integration** — HealthKit adds review complexity. Defer to v1.2+.

---

## Technical Specs

### iOS
- **Framework:** SwiftUI + SwiftData
- **Min iOS:** 16.0
- **Architecture:** MVVM
- **No external APIs in v1** — all on-device

### Android
- **Framework:** Jetpack Compose + Room
- **Min SDK:** 26 (Android 8)
- **Architecture:** Clean Architecture

### Data
- Local storage only (SwiftData / Room)
- No cloud sync in v1
- No third-party analytics

---

## Design

### Color Scheme

| Color | Hex | Usage |
|-------|-----|-------|
| Primary Orange | #FF6B35 | Main CTA, streaks, energy |
| Success Green | #22C55E | Success days, savings |
| Background Light | #FAFAFA | Light mode bg |
| Background Dark | #1F2937 | Dark mode bg |
| Accent Yellow | #F59E0B | Warnings, milestones |
| Danger Red | #EF4444 | Ordered days, craving alert |

### Design Principles
- Big, satisfying tap targets (the "I Didn't Order!" button should feel rewarding)
- Celebration animations on milestones
- Dark mode by default (most ordering happens at night)
- `.frame(maxWidth: 600)` on ScrollView content for iPad compat mode

---

## App Store Listing

### Name
**OrderLess — Save Money, Cook More**

### Subtitle
"Stop Food Delivery. Save $300/Month."

### Description
Break free from food delivery addiction. OrderLess helps you track every day you resist ordering delivery, calculates exactly how much money you're saving, and builds your home-cooking streak.

**Features:**
• 💰 Real-time savings tracker — see exactly how much you've saved
• 🔥 Streak counter — build momentum day by day
• ⏱️ Craving timer — wait 10 minutes, most urges pass
• 📊 Calendar heatmap — visualize your progress
• 🏆 20+ achievement badges to unlock
• 📱 Shareable milestone cards for social media
• 🔔 Smart reminders at your peak ordering times
• 🌙 Beautiful dark mode

The average American spends $300+/month on food delivery. OrderLess helps you take back control — one day at a time.

### Keywords
```
food delivery tracker, save money cooking, stop ordering food, meal prep budget, food spending, cooking habit tracker, delivery free, no takeout, food budget app, spending control
```

### Review Notes (for Apple)
"OrderLess is a food delivery avoidance tracker. All data is stored on-device. No third-party services, no AI, no data collection. No login required. iPhone-only app."

---

## GitHub Repos

- **Android:** `tuhin-014/takeoutquit`
- **iOS:** `tuhin-014/takeoutquit-ios`

---

## Monetization

| Tier | Price | Features |
|------|-------|----------|
| Free | $0 | All Phase 1 features (dashboard, tracker, streaks, savings, notifications, craving timer, shareable cards, badges) |
| Pro Monthly | $4.99/mo | Reports, meal ideas, craving log, 24hr lock, grocery calculator, stats |
| Pro Lifetime | $14.99 | All Pro features forever |

---

## Pre-Submission Checklist (from our rejection learnings)

- [ ] NSCameraUsageDescription (if any camera feature)
- [ ] All Link() replaced with SFSafariViewController
- [ ] TARGETED_DEVICE_FAMILY = 1 (iPhone only)
- [ ] .frame(maxWidth: 600) on ScrollView content
- [ ] IAP products created in ASC with screenshots, localization, pricing
- [ ] Privacy policy page live at GitHub Pages
- [ ] Terms of use page live at GitHub Pages
- [ ] Privacy Policy URL set in ASC
- [ ] Review notes explicitly say "no third-party AI, all on-device"
- [ ] No `tttt` typos in pbxproj
- [ ] Subscribe buttons functional even when products not loaded (show error, not spin)
- [ ] StoreKit configuration file for sandbox testing

---

## ASO Engine Analysis

| Metric | Score |
|--------|-------|
| Success Probability | 76.2% — GOOD |
| Competition | HIGH opportunity (1 direct competitor) |
| Market Trend | Rising |
| Keyword "food delivery" | Rising, high volume |
| Keyword "meal prep" | Rising, high volume |
| Keyword "quit takeout" | Declining — avoid in title |
| Overall | **BUILD — 8.5/10** |

---

*Last Updated: March 6, 2026*
