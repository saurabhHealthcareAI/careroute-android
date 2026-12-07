# CareRoute Automation — Android App
## Deliverable 1: Product brief, user flows, sitemap

Version 1.0 · 7 Dec 2026 · Status: for your review

---

## 1. Product brief

### 1.1 One-line summary
A native Android app that helps healthcare business owners understand what they can automate, see what it could save them, and book a Free Automation Audit with CareRoute Automation in under two minutes. It also gives you, the owner, a private inbox to manage those leads from your phone.

### 1.2 Who it is for

| Persona | What they care about | What moves them to book |
|---|---|---|
| **Clinic owner / private practice doctor** (incl. dental, specialty) | No-shows, phone overload, front-desk cost, their own time | ROI calculator with their own numbers; WhatsApp reminders service |
| **Hospital administrator** | Scale, integrations, data safety, staff adoption | EHR integrations, security stance, "does automation replace staff?" answer |
| **Diagnostic lab manager** | Report delivery, booking slots, home-collection scheduling | Industry page for labs, quiz result |
| **Billing / RCM head** | Denials, claim errors, eligibility checks | Billing, Claims & Insurance service detail |
| **Pharmacy / telehealth lead** | Refill reminders, intake, 24/7 chat | Follow-up & recall, AI receptionist |
| **You (admin)** | Fast lead response, keeping content fresh, ₹0 running cost | Real-time inbox, one-tap WhatsApp, content manager |

### 1.3 Goals and how we measure them

| Goal | Metric (honest, from our own data) | First 90-day target |
|---|---|---|
| Turn visitors into booked audits | Audit requests ÷ app opens (consented analytics) | Learn the baseline; no made-up number |
| Fast follow-up | Median time from lead → "contacted" in the admin inbox | Under 2 working hours |
| Quality app | Crash-free users (Crashlytics) | ≥ 99.8% |
| Fast app | Cold start on a mid-range phone (Macrobenchmark) | < 1.5 s |
| Small app | Release APK size | < 15 MB |
| Zero cost | Monthly bill | ₹0, always |

### 1.4 What makes it feel premium (not a website wrapper)
- Everything is native Compose UI. No WebView anywhere.
- Content ships **inside the app** (services, industries, FAQ, assistant knowledge base) so the app works fully offline and opens instantly. Only blog posts, banners and the founding-client offer come from Firestore, and they are cached.
- Interactive tools a website can't match on a phone: the quiz, the ROI calculator with Canvas charts and a shareable result image, and the offline assistant.
- "Book Free Audit" is never more than one tap away (bottom-bar–adjacent floating button on every public screen except the booking form itself).

### 1.5 Brand facts I took from your website (please confirm)

| Item | Value found on carerouteautomation.io |
|---|---|
| Display font | **Plus Jakarta Sans** (600/700/800) — Google Fonts, free (OFL) |
| Body font | **Inter** (400/500/600) — Google Fonts, free (OFL) |
| Primary | **#0B1F3A** deep navy |
| Accent | **#0FB5A6** teal (most-used accent on the site) |
| Accent, dark text variant | **#0A7A70** (also on your site) |
| Accent, light variants | #14C7B7, #4FE3D4, #7FE9DE |
| Light surfaces | #F2FBFA, #E8FAF7, #F8FAFC |
| Dark backgrounds | #06111F, #040C17, #0C1B30, #0D2437 |

**Contrast decision (WCAG AA):** #0FB5A6 on white is only about 2.6:1, so it fails for text and for button labels. I will use it for large shapes, icons, charts and accents only. For text and filled buttons in light mode I use **#0A7A70** (about 5.3:1 on white, and white text on it passes). In dark mode the bright teals (#4FE3D4) pass easily on the navy backgrounds. Full token table comes in Deliverable 2.

### 1.6 Scope

**In v1.0 (all features in your spec):** onboarding, home, services (8), industries (6 + dental/specialty), quiz, ROI calculator, booking form with offline queue, offline assistant, FAQ, insights/blog, contact, settings, admin (inbox, content manager, dashboard, audit trail), update check, App Links.

**Not in v1.0 (on purpose):** in-app push sending (needs a server key — you send from the Firebase Console instead), Hindi translation (structure is ready, strings come later), online AI model for the assistant (optional later, only via your Apps Script and only with a no-card free tier), Play in-app updates (Phase B).

### 1.7 Technical decisions I've made (you don't need to decide these)

| Decision | Choice | Why |
|---|---|---|
| Package name | `io.carerouteautomation.app` | Matches your domain; permanent once published |
| minSdk | 24 | As you asked |
| targetSdk / compileSdk | **36 (Android 16)** | Google Play currently requires new apps to target API 36 or higher. I'll re-check at the skeleton step in case API 37 is stable by then and use it if so. |
| Static content | Bundled JSON in the app, overridable from Firestore | 0 Firestore reads for most screens; works offline |
| Images for blog posts | Hosted on your GitHub Pages site (e.g. `/assets/blog/…`) | **Firebase Storage now needs the paid Blaze plan for new projects**, so we will not use it |
| Remote Config | Read-only in the app; you edit values in the Firebase Console | Writing Remote Config needs admin credentials on a server, which we don't have for free |
| Admin check | Firestore rules check your verified Google email **and** your UID | No custom claims (those need a paid server) |
| Leads backup + email | Google Apps Script web app → Google Sheet + Gmail | Free, holds the secret token server-side |
| Dashboard numbers | Firestore `count()` aggregation queries + data already in leads | Cheap (about 1 read per 1,000 docs counted). Raw Analytics data can't be read in-app without a server, so quiz completion totals are viewed in the Firebase Console; in-app we show leads that came from the quiz. |

### 1.8 Free-tier budget (summary — full detail in Deliverable 5)

| Service | Free limit (no card) | Our expected use at 100 app users/day | Headroom |
|---|---|---|---|
| Firestore reads | 50,000 / day | ~1,500 (blog list cached, paginated 10 at a time; static content bundled) | ~97% |
| Firestore writes | 20,000 / day | ~50 (leads + admin edits + audit trail) | >99% |
| Firestore storage | 1 GiB | A lead is ~1 KB → about 1 million leads | Huge |
| Firebase Auth | 50,000 monthly active users | 1 (you) — public users never sign in | Huge |
| Apps Script email (consumer Gmail) | ~100 recipients / day | 1 email per lead | Fine up to ~100 leads/day |
| Apps Script runtime | 6 min per run, 90 min/day of triggers | <1 s per lead | Huge |
| FCM, Crashlytics, Analytics, Perf | Free with no hard caps for our size | — | — |

**If a limit is ever hit:** the app keeps working. Bundled content still shows, cached blog posts still show, and a booking that can't be saved is kept in the offline queue and retried later by WorkManager, with a WhatsApp/email fallback button shown to the user. Nothing crashes.

### 1.9 Honesty and compliance rules baked into the product
- No testimonials, reviews, client logos, ratings, statistics or certifications anywhere. A "Become a founding client" section takes their place.
- Wording is always "HIPAA-aware" / "GDPR-aware" — never "certified" or "compliant".
- ROI results are always labelled **"Planning estimates"**, with the assumptions shown.
- "We do not provide medical advice" appears on the assistant, About and FAQ screens; the assistant refuses medical questions and offers booking instead.
- Every form shows: **"Please don't share patient information here."**
- "First workflow is typically live in 2–4 weeks (not guaranteed)."
- No public prices: "Every project is quoted after the free audit."

---

## 2. User flows

### Flow A — First launch → booked audit (main conversion path)
```
Install → Splash (≤1.5 s)
  → Onboarding 1 "The problem" (paperwork eats care time)
  → Onboarding 2 "The solution" (automate the admin)
  → Onboarding 3 "Start free" (Free Automation Audit)   [Skip on every screen]
  → Consent sheet: "Help us improve with anonymous analytics?" [Allow / Not now]
  → Home
  → "Book Free Automation Audit"
  → Booking form (validated live) → Submit
       ├─ Online:  save to Firestore + POST to Apps Script → Success screen
       └─ Offline: queued in Room → "We'll send this when you're back online" → WorkManager sends later → notification "Your request was sent" (only if notifications allowed)
  → Success screen: what happens next (we'll reply within 1 working day*), 
                    [Also message us on WhatsApp] (prefilled wa.me), [Back to Home]
  → Only now, if Android 13+ and not asked before: explain value
    ("Get a reminder before your audit call and new automation guides") → system permission prompt
```
*Reply-time wording is yours to confirm — see Questions.

### Flow B — Quiz → personalised plan → prefilled booking
```
Home tile or Services header → "Find Your Automation"
  Q1 Type of business (Clinic, Hospital, Lab, Pharmacy, Telehealth, Billing company, Dental/Specialty)
  Q2 Biggest pain (No-shows, Phone overload, Paper intake, Claim denials, Follow-ups slipping, No visibility)
  Q3 Current tools (multi-select: Paper/Excel, EHR/EMR, WhatsApp, Google Workspace, Practice mgmt, Billing software, None)
  → "Your automation plan": top 2–3 recommended services, why, first workflow to start with, typical 2–4 week go-live (not guaranteed)
  → [Book Free Audit] → booking form prefilled: business type + message "Quiz: pain=…, tools=…"; lead.source = "quiz"
```

### Flow C — ROI calculator → share or book
```
ROI tab → inputs (patients/day, staff count, no-show rate %, hourly cost, currency INR/USD/AED/GBP)
  → results update live: hours saved/month, money saved/month, no-shows prevented/month
  → Canvas charts (before vs after admin hours; no-shows before vs after)
  → "Planning estimates" label + expandable assumptions
  → [Share result] → renders image card → Android share sheet
  → [Book Free Audit] → form prefilled with "ROI estimate: …"; lead.source = "roi"
```

### Flow D — Ask CareRoute assistant
```
Ask tab → "Automated assistant — answers about our services only. Not medical advice."
  → user types or taps a suggested chip
  → on-device keyword + fuzzy match against bundled knowledge base
       ├─ good match  → answer + related chips + [Book Free Audit]
       ├─ medical/clinical question detected → polite refusal + [Book Free Audit] / [Contact us]
       └─ no match    → "I don't know that one yet" + [Ask us on WhatsApp] + [Book Free Audit]
  (fully offline; chat history kept only on the device and clearable)
```

### Flow E — Read an insight (deep link)
```
Shared link https://carerouteautomation.io/insights/<slug>
  ├─ App installed (App Links verified) → opens Post detail directly
  └─ Not installed → opens your website page as normal
Inside app: Insights list (cached, 10 per page) → Post → [Share] / [Book Free Audit]
```

### Flow F — Data deletion request
```
More → Settings → Privacy → "Request data deletion"
  → explains what we hold (only what you submitted in a booking form)
  → user enters the email/phone they used → submit (sent like a lead, type = "deletion")
  → confirmation + link to carerouteautomation.io/delete-data.html
  → you see it in the admin inbox with a "Deletion request" filter; you delete the lead and its Sheet row
  Also: "Clear data on this device" button (wipes local DB, preferences, chat, queue)
```

### Flow G — Admin sign-in and lead handling (you only)
```
More → hidden-in-plain-sight "Owner sign-in" row at the bottom of More
  → Google Sign-In (Firebase Auth)
  → app checks: is this the admin email/UID? 
       ├─ No  → "This area is for the CareRoute team." → signs out; no data was ever readable (rules deny it)
       └─ Yes → BiometricPrompt (fingerprint/face or device PIN)
  → Admin Dashboard (this week / this month / by business type / by source)
  → Leads inbox (real-time, filter: New · Contacted · Audit booked · Won · Lost · Deletion requests)
  → Lead detail → [WhatsApp] [Call] [Email] · change status · add note
     (each change also writes an audit-trail entry)
  → Export CSV → share sheet (Drive, Gmail, etc.)
  Re-locks with biometrics after 5 minutes in the background.
```

### Flow H — Admin content editing
```
Admin → Content
  → Blog posts: list → new/edit (title, slug, summary, body in simple Markdown, image URL from your site, tags, publish toggle) → preview → save
  → FAQs: add/edit/reorder/hide (overrides bundled FAQ)
  → Founding-client offer: headline, body, CTA text, on/off
  → Announcement banner: text, link, colour style, start/end date, on/off
  Every save → audit-trail entry (who, what, when, before/after summary)
  Feature flags, minimum/latest version, update URL → edited in Firebase Console Remote Config (guide in Deliverable 5)
```

### Flow I — Update check
```
App start (at most once per 12 h, Remote Config cached)
  → latest_version_code > installed?  → soft banner "Update available" → opens GitHub Releases / app.html
  → min_supported_version_code > installed? → blocking dialog (only for security fixes)
```

### Flow J — Offline and error behaviour (applies everywhere)
- A thin "You're offline — showing saved content" bar appears; bundled screens are unaffected.
- Network-only actions (submit, refresh blog) explain what will happen instead of failing silently.
- Errors use plain language plus a retry, never a stack trace or a dead end.

---

## 3. Sitemap

```
App
├── Splash
├── Onboarding (3 screens, once)
├── Analytics consent sheet (once; changeable in Settings)
│
├── [Bottom nav] HOME
│   ├── Announcement banner (from Firestore, optional)
│   ├── Hero: "Less paperwork. More patient care." · tagline · [Book Free Automation Audit]
│   ├── Before vs After clinic-day card
│   ├── 8 service tiles → Service detail
│   ├── Industries carousel → Industry detail
│   ├── How it works stepper (Discover → Map the Route → Automate → Optimize)
│   ├── Quiz entry card → Quiz
│   ├── Founder card (Saurabh Dubey) → About
│   └── Founding client banner → Founding client offer → Booking
│
├── [Bottom nav] SERVICES
│   ├── Services list (8)
│   │   └── Service detail (problem · what we automate · outcome · integrations · [Book])
│   ├── Industries list (Clinics & Private Practices, Hospitals, Diagnostic Labs,
│   │   Pharmacies, Telehealth Teams, Medical Billing Companies, Dental & Specialty)
│   │   └── Industry detail (use cases · recommended services · [Book])
│   └── Find Your Automation quiz (3 steps) → Your plan → Booking (prefilled)
│
├── [Bottom nav] ROI
│   └── ROI calculator → Assumptions sheet · Share image · Booking (prefilled)
│
├── [Bottom nav] ASK
│   └── Ask CareRoute assistant (offline) → Booking / WhatsApp
│
├── [Bottom nav] MORE
│   ├── Insights (blog list) → Post detail (deep-linkable)
│   ├── FAQ (searchable accordion)
│   ├── Security & data approach (HIPAA-aware / GDPR-aware, plain language)
│   ├── About CareRoute & founder
│   ├── Contact (Call · WhatsApp · Email · LinkedIn company · LinkedIn founder · location card)
│   ├── Settings
│   │   ├── Theme (Light / Dark / System)
│   │   ├── Language (English; Hindi later)
│   │   ├── Notifications (topics: General, Clinics, Hospitals, Labs, Pharmacies, Billing)
│   │   ├── Analytics consent
│   │   ├── Reduce motion (follows system by default)
│   │   ├── Privacy policy · Terms (open in Custom Tab — browser, not WebView)
│   │   ├── Request data deletion · Clear data on this device
│   │   ├── Open-source licences
│   │   ├── Share app · Check for updates
│   │   └── App version
│   └── Owner sign-in → (Admin area)
│
├── Booking form (global; reachable from every screen in ≤1 tap)
│   └── Success screen → WhatsApp / Home
│
└── ADMIN AREA (Google Sign-In + allow-listed email/UID + biometrics)
    ├── Dashboard
    ├── Leads inbox → Lead detail (status · notes · contact · history)
    ├── Export CSV
    ├── Content: Blog posts · FAQs · Founding-client offer · Banners
    ├── Audit trail
    ├── How to send a push (step-by-step guide screen → Firebase Console)
    └── Sign out
```

### Deep links (App Links, verified by assetlinks.json in Deliverable 6)
| URL | Opens |
|---|---|
| `https://carerouteautomation.io/app/book` | Booking form |
| `https://carerouteautomation.io/app/roi` | ROI calculator |
| `https://carerouteautomation.io/app/quiz` | Quiz |
| `https://carerouteautomation.io/app/services/<id>` | Service detail |
| `https://carerouteautomation.io/insights/<slug>` | Post detail |

(The `/app/…` paths will also exist as simple pages on your site, so the links work for people without the app.)

### Firestore collections (preview — rules come in Deliverable 5)
| Collection | Who can read | Who can write |
|---|---|---|
| `leads` | Admin only | Anyone can **create** with validated fields; only admin updates/deletes |
| `posts` | Anyone (published only) | Admin |
| `faqs`, `offers`, `banners` | Anyone | Admin |
| `auditTrail` | Admin | Admin (create only, never edit/delete) |

---

## 4. Answers received (7 Dec 2026)

- **GitHub account:** `saurabhHealthcareAI` (your Google account). Your website repo is `saurabhHealthcareAI/carerouteautomation.io` and it is already live on GitHub Pages. The app repo will be `saurabhHealthcareAI/careroute-android`.
- **Admin sign-in:** your founder Google account only.
- **Lead emails:** sent to your founder Google account (it owns the Apps Script and Sheet). You can add carerouteautomation@gmail.com as a second recipient later with a one-line change.

## 5. Still open (defaults in use until you say otherwise)

1. **Founding-client offer:** no offer is promised yet. The app uses: *"We're taking on our first founding clients. Book a free audit to be one of them."* You can change this text from the admin Content screen at any time — no app update needed.
2. **Reply-time promise:** the success screen says *"We'll get back to you soon."* Tell me if you want a firmer promise such as "within 1 working day".
