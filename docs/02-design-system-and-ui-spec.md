# CareRoute Automation — Android App
## Deliverable 2: Design system + screen-by-screen UI spec

Version 1.0 · 7 Dec 2026 · Status: for your review

Code for everything in Part A is now in [careroute-android/core/ui](careroute-android/core/ui) (the `:core:ui` module). Open `DesignSystemCatalog.kt` in Android Studio to see every component in light, dark, 200% font and tablet previews.

---

# Part A — Design system

## A1. Principles
1. **Calm and clinical, not cold.** Lots of white space, navy for trust, teal for action and care.
2. **One main action per screen.** It is always the filled teal button. Everything else is outlined or text.
3. **Book Free Audit is always within 1 tap.** A floating button sits on every public screen (except the booking form and success screen).
4. **Plain words.** Short sentences, no jargon, no hype, no numbers we can't back up.
5. **Accessible by default.** Every component passes WCAG 2.2 AA in both themes and at 200% font size.

## A2. Colour tokens

Fixed brand colours. Wallpaper-based "dynamic colour" is turned off on purpose, so the brand looks the same on every phone.

### Material 3 roles

| Role | Light | Dark | Used for |
|---|---|---|---|
| `primary` | **#0A7A70** | **#4FE3D4** | Main CTA, active nav item, links, focus |
| `onPrimary` | #FFFFFF | #06111F | Text on CTA |
| `primaryContainer` | #E8FAF7 | #0F4A47 | Icon badges, selected chips |
| `secondary` | **#0B1F3A** (brand navy) | #AFC3D6 | Secondary emphasis, headers |
| `tertiary` | **#0FB5A6** (brand teal) | #7FE9DE | Charts, highlights, decoration only |
| `background` | #F8FAFC | #06111F | Screen background |
| `surface` | #FFFFFF | #06111F | Cards, sheets |
| `surfaceVariant` | #E8FAF7 | #0D2437 | Notices, input fills |
| `onSurface` | #0B1F3A | #F2FBFA | Main text |
| `onSurfaceVariant` | #334155 | #AFC3D6 | Secondary text |
| `outline` | #64748B | #8FA1B6 | Text field borders (meets 3:1) |
| `outlineVariant` | #CBD5E1 | #1A3556 | Dividers (decorative only) |
| `error` | #B3261E | #FFB4AB | Form errors (always with icon + message) |

### Extra brand tokens (`CareRoute.brand`)

| Token | Light | Dark | Used for |
|---|---|---|---|
| `heroBackground` / `onHero` | #0B1F3A / #FFFFFF | #0C1B30 / #F2FBFA | Home hero, quiz result, success screen |
| `heroAccent` | #4FE3D4 | #4FE3D4 | Eyebrow text and highlights on navy |
| `warningContainer` / `onWarning…` | #FFE8C7 / #4A2C00 | #4A2C00 / #FFE8C7 | Offline bar, "don't share patient info" |
| `chartBefore` / `chartAfter` | #8FA1B6 / #0FB5A6 | #8FA1B6 / #4FE3D4 | ROI charts (also labelled + patterned) |
| `whatsApp` | #107A42 | #107A42 | WhatsApp button (darker than WhatsApp's own green so white text passes) |

### Contrast check (measured, WCAG formula)

| Pair | Ratio | Needed | Result |
|---|---|---|---|
| White on CTA #0A7A70 | 5.21 | 4.5 | ✅ |
| Navy text on white | 16.52 | 4.5 | ✅ |
| #334155 secondary text on white | 10.35 | 4.5 | ✅ |
| #64748B field outline on white | 4.76 | 3.0 | ✅ |
| Dark CTA: #06111F on #4FE3D4 | 11.98 | 4.5 | ✅ |
| #F2FBFA text on dark surface #0C1B30 | 16.42 | 4.5 | ✅ |
| #AFC3D6 secondary text on #0C1B30 | 9.55 | 4.5 | ✅ |
| #AFC3D6 on navy hero | 9.12 | 4.5 | ✅ |
| #8A5300 warning text on #FFE8C7 | 5.31 | 4.5 | ✅ |
| White on WhatsApp #107A42 | 5.41 | 4.5 | ✅ |
| Brand teal #0FB5A6 on white | 2.57 | — | ❌ for text → **never used for text in light mode** |

## A3. Typography

Fonts from your website, bundled in the app (works offline and on phones without Google services). Both are free under the SIL Open Font License.

| Role | Font | Size / line (sp) | Weight | Example use |
|---|---|---|---|---|
| displaySmall | Plus Jakarta Sans | 34 / 42 | ExtraBold | Home hero headline |
| headlineLarge | Plus Jakarta Sans | 30 / 38 | Bold | Screen titles on tablets |
| headlineMedium | Plus Jakarta Sans | 26 / 34 | Bold | Screen titles |
| headlineSmall | Plus Jakarta Sans | 22 / 30 | Bold | Section headers |
| titleLarge | Plus Jakarta Sans | 20 / 28 | SemiBold | Card titles, dialogs |
| titleMedium | Inter | 16 / 24 | SemiBold | Tile titles, list titles |
| titleSmall | Inter | 14 / 20 | SemiBold | Notice titles |
| bodyLarge | Inter | 16 / 24 | Regular | **Default reading text** |
| bodyMedium | Inter | 14 / 20 | Regular | Secondary text |
| bodySmall | Inter | 12 / 16 | Regular | Captions (smallest size allowed) |
| labelLarge | Inter | 15 / 20 | SemiBold | Buttons |
| labelMedium | Inter | 13 / 18 | Medium | Chips, eyebrows |

All sizes are in `sp`, so they grow with the phone's font setting up to 200%. Layouts use `heightIn(min=…)` and wrapping text, never fixed heights, so nothing gets cut off.

## A4. Spacing, layout and shape

**Spacing grid (4/8):** 4 · 8 · 12 · 16 · 24 · 32 · 48 · 64 dp (`Spacing.xxs … xxxl`).

**Page padding by window width:**

| Window class | Width | Page padding | Navigation | Layout |
|---|---|---|---|---|
| Compact (most phones) | < 600 dp | 16 dp | Bottom bar | 1 column; service tiles 2 per row |
| Medium (foldables, small tablets, phones in landscape) | 600–839 dp | 24 dp | Navigation rail | 2 columns; tiles 3 per row |
| Expanded (tablets) | ≥ 840 dp | 32 dp | Navigation rail | List + detail side by side (services, insights, admin leads); text capped at 720 dp wide |

**Shapes:** 4 (extraSmall) · 8 (small: chips) · 12 (medium: notices, fields) · 16 (large: cards, buttons) · 28 dp (extraLarge: hero, sheets).

**Elevation:** depth comes from surface tone (levels 0 / 1 / 3 / 6 dp), not heavy shadows.

**Touch targets:** at least 48 × 48 dp everywhere. Main CTAs are 56 dp tall.

## A5. Motion

| Token | Duration | Use |
|---|---|---|
| short | 150 ms | Button press, chip select, switch |
| medium | 220 ms | Card expand (FAQ accordion), FAB expand/collapse |
| long | 300 ms | Screen transitions, onboarding pages, chart grow-in |

Easing: Material "emphasized" curves. **Reduced motion:** if Android's "Remove animations" is on, or the user turns on Settings → Reduce motion, every duration becomes 0 and the skeleton shimmer stops (`CareRoute.motion.duration(ms)`). Predictive back uses the system animation.

## A6. Iconography and imagery
- **Icons:** Material Symbols, Rounded, weight 400, imported as vector drawables (only the ~40 we use, so the app stays small). Apache 2.0 licence.
- **Illustrations:** simple line illustrations drawn as vectors in the app (no stock photos, no fake people, no fake client logos).
- **Founder photo:** your real photo, if you send one; otherwise an initials avatar ("SD").

## A7. Component library (in `core-ui`)

| Component | What it does | Accessibility built in |
|---|---|---|
| `PrimaryButton` | The one main action. Loading state with spinner, blocks double taps | 56 dp; TalkBack hears "Sending…" while loading |
| `SecondaryButton`, `TertiaryButton` | Lower-emphasis actions | 48 dp minimum |
| `BookAuditFab` | Floating "Book Free Audit"; shrinks to icon while scrolling down | Keeps its label for TalkBack when collapsed |
| `WhatsAppButton` | "Message us on WhatsApp" | Accessible green, white text |
| `HeroCard` | Navy block with eyebrow, headline, body, action | Headline marked as heading |
| `SectionHeader` | Section title + optional "See all" | Marked as heading for quick TalkBack navigation |
| `ServiceTile` | Service/industry tile | One tap target, read as one item |
| `IconBadge` | Teal circle behind an icon | Decorative (no extra announcement) |
| `NoticeCard` | Disclaimers: patient info, planning estimates, not medical advice | Icon + text, never colour alone |
| `StatusChip` | Lead status (New, Contacted, Audit booked, Won, Lost) | Each status has its own icon + label |
| `StepItem` | How-it-works step | Number, title and body read together |
| `SkeletonBox`, `SkeletonListItem` | Loading placeholders | Announced once as "Loading"; shimmer off with reduced motion |
| `EmptyState`, `ErrorState` | Designed empty and error screens with one action | Polite live region, plain-language message |
| `OfflineBanner` | "You're offline. Showing saved content." | Announced when it appears; icon + text |
| `@CareRoutePreviews` | Light, dark, 200% font, tablet previews in one annotation | Same set feeds the screenshot tests |

Components added in feature modules later: text fields with inline validation, phone field with country code, date/time picker field, segmented currency switcher, Canvas bar charts, chat bubble + suggestion chips, accordion item, lead list row.

**Note:** the few English default strings inside components ("Loading", "Try again", "Book Free Audit") move to `strings.xml` in Deliverable 3, so Hindi can be added later without code changes.

## A8. App icon and splash
- **Adaptive icon:** a simple teal route line forming a "C" curve ending in a small rounded plus, on a navy (#0B1F3A) background. No text in the icon (it becomes unreadable at small sizes).
- **Monochrome (themed icon, Android 13+):** the same route mark as a single-colour vector.
- **Splash (Android 12+ SplashScreen API, backported to 24):** navy background, centred icon mark, no extra delay — it disappears as soon as the first frame is ready.
- All drawn as vectors in the repo (free). Store graphics are exported from the same vectors in Deliverable 8.

---

# Part B — Screen-by-screen UI spec

Each screen lists: **purpose · layout · main CTA · states · accessibility notes.** "States" covers loading, empty, error and offline, as required.

### B1. Splash
- **Purpose:** brand moment while the app starts. Target < 1.5 s cold start.
- **Layout:** navy background, icon mark centre.
- **States:** none (system splash).

### B2. Onboarding (3 pages, shown once)
- **Layout:** illustration (top 45%), headline (headlineMedium), one sentence (bodyLarge), page dots, buttons at bottom. Pager swipes; landscape puts illustration left, text right.
  1. "Admin is eating your care time." — Paperwork, phone calls, reminders and claims pull staff away from patients.
  2. "Let automation handle the routine." — Booking, reminders, intake, billing checks and follow-ups run on their own, with people in control.
  3. "Start with a free audit." — We find the 2–3 tasks worth automating first. No cost.
- **CTA:** "Next" (pages 1–2), "Get started" (page 3). **Skip** (text button, top right) on every page.
- **A11y:** page dots also say "Page 1 of 3"; swipe not required (buttons do everything).

### B3. Analytics consent sheet (once)
- **Layout:** bottom sheet. Title "Help us improve the app?" Body: what we collect (anonymous usage, crash reports), what we never collect (patient data), changeable any time in Settings.
- **Buttons:** "Allow" (primary) and "Not now" (secondary), **equal size and prominence** (no dark patterns).
- **Default:** nothing is collected until "Allow". Crash reports follow the same choice.

### B4. Home
- **Layout (compact, scrolling):**
  1. Optional announcement banner (from Firestore, dismissible).
  2. **HeroCard:** eyebrow "Automate the admin. Elevate the care." · headline "Less paperwork. More patient care." · one line on what we do · **[Book Free Automation Audit]**.
  3. **Before vs After card:** two columns for a clinic day — *Before:* phone tag for bookings, paper forms, manual reminders, claim errors found late. *After:* online booking + WhatsApp reminders, digital intake, automatic checks, follow-ups on time. Text-only comparison, no invented numbers.
  4. "What we automate" — 8 ServiceTiles (2 per row).
  5. "Who we help" — industries carousel (horizontal; on tablets a grid).
  6. "Find your automation in 3 questions" — quiz card.
  7. "How it works" — 4 StepItems + "First workflow typically live in 2–4 weeks (not guaranteed)."
  8. Founder card — photo/initials, "Saurabh Dubey, Founder & CEO", one line (3 years in pharma and healthcare, former medical coder, teaches healthcare AI), "Mohali, Punjab · serving clients worldwide", [About].
  9. Founding client banner — default text from Deliverable 1, [Become a founding client] → booking.
- **CTA:** hero button. FAB appears once the hero scrolls off screen.
- **States:** everything except the banner is bundled, so Home never shows a full-screen loader. Banner: hidden while loading or on error. Offline: OfflineBanner at top.
- **Expanded:** hero and before/after side by side; tiles 4 per row.

### B5. Services list
- **Layout:** top segmented tabs **Services | Industries**, then list of 8 services (icon, title, one-line outcome). Quiz card pinned at top.
- **States:** bundled, always available.
- **Expanded:** list left, detail right.

### B6. Service detail
- **Layout:** title + icon · "The problem" · "What we automate" (bullets) · "The outcome" (plain words, no numbers) · "Works with" (integration chips) · related FAQ (2 items) · sticky bottom bar **[Book Free Audit]**.
- **States:** bundled. Unknown deep-link ID → EmptyState "We couldn't find that service" + [See all services].

### B7. Industry detail
- **Layout:** title · short intro · "Common use cases" (bullets) · "Recommended services" (tiles linking to service detail) · sticky **[Book Free Audit]**.
- Industries: Clinics & Private Practices, Hospitals, Diagnostic Labs, Pharmacies, Telehealth Teams, Medical Billing Companies, Dental & Specialty Practices.

### B8. Quiz (3 steps) and Your plan
- **Layout:** progress "Question 1 of 3" + linear progress bar; question (headlineSmall); answers as large selectable cards (single select for Q1–Q2, multi-select for Q3 with checkboxes); [Back] [Next].
- **Your plan:** HeroCard "Your automation plan" · top 2–3 recommended services with "why this fits you" · "Start with this first workflow" · "Typical go-live 2–4 weeks (not guaranteed)" · **[Book Free Audit with these answers]** · [Retake quiz].
- **States:** fully offline. Answers kept if the user rotates or leaves and returns.
- **A11y:** selected cards show a check icon + "Selected", not just colour.

### B9. ROI calculator
- **Layout:** inputs card (patients/day, staff count, no-show rate %, hourly staff cost with currency switcher INR · USD · AED · GBP) → results card (hours saved / month, money saved / month, no-shows prevented / month) → two Canvas bar charts (Admin hours: before vs after; No-shows: before vs after) → NoticeCard **"Planning estimates"** with expandable assumptions (4 min saved per patient, admin time capped at 40%, 30% of no-shows prevented, ₹200/staff hour default) → [Share result] (secondary) → **[Book Free Audit]** (primary).
- **Inputs:** numeric keyboards, sliders + text entry together, sensible min/max, inline errors ("Enter a number between 1 and 2,000").
- **Currency:** only changes the symbol and default hourly cost; we don't fetch exchange rates (no paid API; avoids false precision).
- **States:** offline, instant. Results update as you type (debounced 150 ms).
- **A11y:** charts have a text summary for TalkBack ("Admin hours per month: before 120, after 84"); bars are labelled with values and use pattern + colour.

### B10. Book Free Audit (form)
- **Layout:** title "Book your Free Automation Audit" · one sentence on what happens · NoticeCard (warning) **"Please don't share patient information here."** · fields: Name · Role · Organisation · Business type (dropdown) · City · Country · Phone (country code picker, default +91) · Email · Preferred date (date picker, today+1 onward) · Preferred time (Morning / Afternoon / Evening + time zone shown) · Message (optional, 500 chars, counter) · consent line with privacy link · **[Send request]**.
- **Validation:** inline on leaving each field and on submit; first error gets focus and is announced; phone validated by country length; email format; name/organisation 2–80 chars; message scanned for obvious health data words ("diagnosis", "patient name", MRN-like numbers) → gentle reminder, not a block.
- **Prefill:** from quiz / ROI / service detail (business type, message).
- **States:** submitting (button loading, fields disabled) · offline (saved to queue, success screen says "We'll send this as soon as you're online") · server error (still queued, same message; never lose a lead) · rate limited (friendly "Please wait a minute before sending again").
- **Keyboard:** "Next" moves through fields; screen scrolls so the focused field is never hidden by the keyboard.

### B11. Booking success
- **Layout:** navy HeroCard with check icon · "Request received" · "We'll get back to you soon." · what happens next (3 short steps) · **[Also message us on WhatsApp]** (prefilled message with name + organisation, no patient info) · [Back to Home].
- Then, Android 13+ only, a one-time card: "Want a reminder before your audit call and new automation guides?" [Turn on notifications] [Not now] → system prompt only after "Turn on".

### B12. Ask CareRoute (assistant)
- **Layout:** top label "Automated assistant · answers about our services only · not medical advice" · chat list (user bubbles right, teal; assistant left, surfaceVariant) · suggestion chips above input · input with send button.
- **Starter chips:** "What does it cost?", "How fast can we go live?", "Is our data safe?", "Do you work with our EHR?", "Will this replace my staff?"
- **Answers:** always end with up to 3 follow-up chips and, where relevant, [Book Free Audit].
- **Medical questions:** "I can't help with medical questions. Please speak to a qualified clinician. I can help with automating your admin work." + chips.
- **States:** empty = welcome message + chips; works offline; [Clear chat] in the overflow menu.
- **A11y:** new replies announced (polite live region); each bubble labelled "CareRoute assistant said…".

### B13. More
- **Layout:** grouped list: *Learn* (Insights, FAQ, Security & data approach, About) · *Contact* (Contact us) · *App* (Settings, Share app, Check for updates) · bottom: small "Owner sign-in" row and app version.

### B14. Insights list and Post detail
- **List:** cards (image from your site, title, 2-line summary, date, read time). 10 per page, "Load more" at end (no infinite auto-loading, saves Firestore reads). Pull to refresh.
- **Detail:** title, date, read time, image, body (simple Markdown rendered natively), [Share], **[Book Free Audit]** at end.
- **States:** first load = 3 skeleton cards · empty = "No insights yet" · error = ErrorState with retry · offline = cached posts + OfflineBanner; uncached post offline = "This article isn't saved on your phone yet."

### B15. FAQ
- **Layout:** search field at top (filters as you type, offline) · accordion items (question = 48 dp+ row with expand icon, answer below) · "Still have a question?" → [Ask CareRoute] [Contact us].
- **Topics:** cost, go-live time, data safety, supported systems, technical staff needed, post-launch support, failure handling (alerts + manual fallback), starting small, does automation replace staff.
- **States:** bundled + Firestore overrides; empty search = "No matches. Try different words or ask us."
- **A11y:** each item announces expanded/collapsed.

### B16. Security & data approach
- Plain-language page: HIPAA-aware and GDPR-aware design, data minimisation, encryption in transit, role-based access, audit trails, NDAs and BAAs, human oversight of clinical decisions. Clear line: **"We do not claim third-party certification."** Plus "We do not provide medical advice."

### B17. About
- Brand story, founder card (full), process steps, location "Mohali (Chandigarh), Punjab, India · serving clients worldwide", LinkedIn buttons.

### B18. Contact
- **Layout:** four large action rows (Call +91 98898 67096 · WhatsApp · Email carerouteautomation@gmail.com · LinkedIn company) + founder LinkedIn · city-level location card (text only, no map SDK, opens Google Maps app for "Mohali, Punjab" if the user taps) · **[Book Free Audit]**.
- If no app can handle an action (e.g. no email app), show a snackbar with the address and a Copy button.

### B19. Settings
- Theme (Light / Dark / System) · Language (English; "Hindi coming soon" shown disabled) · Notifications (master switch + topics) · Analytics & crash reports (switch) · Reduce motion (switch, default follows system) · Privacy policy · Terms (open in Chrome Custom Tab, not WebView) · Request data deletion · Clear data on this device (confirm dialog) · Open-source licences · Share app · Check for updates · Version.

### B20. Data deletion request
- Explains what we hold, asks for the email/phone used, [Send deletion request], confirmation with link to the public page.

### B21. Owner sign-in → Admin
- **Sign-in screen:** "For the CareRoute team" · [Sign in with Google] · note that nothing here is visible without permission.
- **Not admin:** "This area is for the CareRoute team." → signed out.
- **Biometric gate:** system BiometricPrompt ("Unlock CareRoute admin"), device PIN allowed as fallback. Re-locks after 5 min in background.

### B22. Admin dashboard
- Cards: Leads this week · Leads this month · New (unhandled) · Deletion requests. Bar chart: leads by business type. Bar chart: leads by source (form, quiz, ROI, service page, assistant). Link: "Quiz completions → Firebase Console Analytics".
- **States:** skeleton cards; error with retry; offline = last cached numbers with "Last updated …" time.

### B23. Leads inbox and Lead detail
- **Inbox:** search (name, organisation, email, phone) · filter chips (All, New, Contacted, Audit booked, Won, Lost, Deletion requests) · rows: name, organisation, business type, time ago, StatusChip. 25 per page.
- **Detail:** contact block with [WhatsApp] [Call] [Email] · all submitted fields · source (form/quiz/ROI) and quiz/ROI context · status selector · notes (add, timestamped) · history (from audit trail). Overflow: Export this lead, Delete (confirm).
- **Export CSV:** whole filtered list → share sheet.
- **Expanded:** inbox left, detail right.
- **States:** empty = "No leads yet. Share your app and website to get your first audit request." · error/offline as standard (Firestore offline cache keeps the list readable).

### B24. Content manager
- Tabs: **Posts · FAQs · Offer · Banners**. Lists with publish status; editor screens with live preview toggle; unsaved-changes warning on back; every save shows "Saved" snackbar and writes an audit entry.

### B25. Audit trail
- Read-only list: when, what changed (e.g. "Lead status: New → Contacted", "Post published: …"), filter by type.

### B26. How to send a push
- Step-by-step guide screen (Firebase Console → Messaging → New campaign → choose topic). Topics listed: `all`, `clinics`, `hospitals`, `labs`, `pharmacies`, `telehealth`, `billing`.

---

## What's next
Deliverable 3: create the `careroute-android` project skeleton (multi-module Gradle setup, version catalog, this `core-ui` code, fonts, icons, CI basics) in your GitHub account `saurabhHealthcareAI`.

**Before Deliverable 3, you need these free tools on your PC** (I checked: none are installed yet):
1. **Android Studio** (latest stable, free) — includes the Android SDK and Java.
2. **GitHub CLI** (`gh`, free) — lets me create the repo and push for you after you sign in yourself.
