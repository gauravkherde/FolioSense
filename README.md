# PortfolioCompass Android

A complete Android port of the **PortfolioCompass** web app — a personal investment portfolio tracker built with Kotlin, MVVM, Supabase, Room, Retrofit, and MPAndroidChart.

---

## 📱 Features

| Feature | Status |
|---|---|
| Supabase Auth (Sign in / Sign up / Reset password / Logout) | ✅ |
| Session persistence via DataStore | ✅ |
| Upload history list (pull-to-refresh, delete) | ✅ |
| Dashboard (Net Worth, P&L, Equity, MF, live price bar) | ✅ |
| Live price fetching via Supabase edge function (Yahoo Finance) | ✅ |
| Equity holdings table with RSI + Buy/Sell/Hold signal chips | ✅ |
| Mutual fund holdings table | ✅ |
| Asset allocation pie/donut chart | ✅ |
| 10-year projection line chart | ✅ |
| Advanced analytics (XIRR, CAGR, Volatility, Sharpe, Max Drawdown, Alpha) | ✅ |
| Portfolio health radar chart | ✅ |
| NIFTY 50 annual returns bar chart | ✅ |
| Insights engine (10+ rules — sector concentration, big losers, RSI, LTCG) | ✅ |
| Excel import — Zerodha, Groww, and custom formats | ✅ |
| Portfolio comparison (two uploads side-by-side) | ✅ |
| Offline caching via Room | ✅ |
| Dark mode (dark-first design) | ✅ |
| Loading shimmer effects | ✅ |
| Empty states | ✅ |

---

## 🚀 Quick Setup

### 1. Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK 34

### 2. Configure Supabase credentials

Open `app/build.gradle.kts` and update:

```kotlin
buildConfigField("String", "SUPABASE_URL",     "\"https://YOUR_PROJECT.supabase.co\"")
buildConfigField("String", "SUPABASE_ANON_KEY", "\"YOUR_ANON_KEY\"")
```

Your credentials are already pre-filled from the web app's `.env` — just verify they're correct.

### 3. Deploy the Edge Function

The `fetch-prices` edge function must be deployed to your Supabase project:
```bash
supabase functions deploy fetch-prices
```
The function source is in the original web app's `supabase/functions/fetch-prices/index.ts`.

### 4. Run Migrations

Ensure your Supabase project has the required tables. Run the SQL from the original web app's `supabase/migrations/` folder in the Supabase dashboard SQL editor.

### 5. Build and Run
```bash
./gradlew assembleDebug
```

---

## 🏗️ Architecture

```
UI Layer          → Activity / Fragment (XML layouts, ViewBinding)
       ↓
ViewModel Layer   → LiveData / StateFlow, business logic coordination
       ↓
Repository Layer  → Single source of truth, network + cache merge
       ↓
Data Layer        → Retrofit (Supabase REST + Edge Functions)
                    Room (local SQLite cache)
                    DataStore (session tokens)
```

### Package Structure

```
com.portfoliocompass/
├── di/                    Hilt modules (NetworkModule, DatabaseModule)
├── model/                 Domain models (Stock, MutualFund, Portfolio, Insight…)
├── database/
│   ├── entity/            Room @Entity classes
│   ├── dao/               Room @Dao interfaces
│   └── AppDatabase.kt
├── network/
│   ├── model/             Retrofit request/response DTOs
│   └── SupabaseApiService.kt  (Auth, REST, EdgeFunction interfaces)
├── repository/
│   ├── AuthRepository.kt
│   ├── PortfolioRepository.kt
│   └── PriceRepository.kt
├── viewmodel/
│   ├── AuthViewModel.kt
│   ├── DashboardViewModel.kt
│   ├── HistoryViewModel.kt (+ UploadViewModel)
│   └── AnalyticsViewModel.kt (+ ComparisonViewModel)
├── ui/
│   ├── activities/        SplashActivity, AuthActivity, MainActivity
│   ├── fragments/         Dashboard, History, Analytics, Insights, Comparison, Upload
│   └── adapters/          StockAdapter, MFAdapter, HistoryAdapter, InsightAdapter, ComparisonDiffAdapter
└── utils/
    ├── AnalyticsUtils.kt  XIRR, CAGR, RSI, Sharpe, insights engine
    ├── ExcelParser.kt     Apache POI — Zerodha/Groww fuzzy header matching
    ├── Mappers.kt         Entity ↔ Domain ↔ API model conversion
    ├── CurrencyUtils.kt   Indian Rupee formatting (₹1,23,456)
    ├── SessionManager.kt  DataStore token persistence
    └── Result.kt          Sealed Result<T> wrapper
```

---

## 📊 Key Libraries

| Library | Version | Purpose |
|---|---|---|
| Hilt | 2.51.1 | Dependency injection |
| Retrofit | 2.11.0 | Supabase REST + Edge Functions |
| Room | 2.6.1 | Local SQLite cache |
| MPAndroidChart | v3.1.0 | Line, Bar, Pie, Radar charts |
| Apache POI | 5.2.5 | Excel file parsing |
| DataStore | 1.1.1 | Secure token storage |
| Shimmer | 0.5.0 | Loading skeleton UI |

---

## 🔑 Supabase Tables Required

```sql
-- portfolio_uploads
-- portfolio_stocks
-- portfolio_mf
-- price_cache
```

See `supabase/migrations/` in the original web project for the full SQL.

---

## 📋 Excel Import Format

Supports **Zerodha**, **Groww**, and any custom Excel (`.xlsx`/`.xls`) with fuzzy header matching.

**Zerodha format** — sheet named `Equity` or `Combined` with headers like:
- `Symbol`, `Quantity Available`, `Average Price`, `Previous Closing Price`

**Groww format** — headers like `Scrip`, `Buy Avg`, `Invested Value`

**Custom** — any sheet with columns for ticker/symbol + quantity + average price.

---

## 🎨 Design

- Dark-first Material3 theme (`#0F172A` background, `#1E293B` cards)
- Primary blue: `#3B82F6`
- Gain green: `#10B981` | Loss red: `#EF4444`
- Bottom navigation with 5 tabs
- Shimmer loading states
- Pull-to-refresh on History and Dashboard
