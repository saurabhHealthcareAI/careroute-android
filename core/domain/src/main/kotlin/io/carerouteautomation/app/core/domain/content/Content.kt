package io.carerouteautomation.app.core.domain.content

/**
 * Bundled business content. Every line here is taken from carerouteautomation.io (Dec 2026)
 * so the app and the website say the same thing. Edit here when the website changes.
 * No testimonials, ratings, client logos or invented statistics.
 */

enum class ServiceIcon { Intake, Calendar, Voice, Shield, Receipt, Plug, Lab, Repeat, Target, Star, Staff, Chart }

data class Service(val id: String, val title: String, val benefit: String, val points: List<String>, val icon: ServiceIcon)

data class Industry(val id: String, val name: String, val intro: String, val recommendedServiceIds: List<String>)

data class Faq(val question: String, val answer: String)

data class Step(val title: String, val body: String)

object CareRouteContent {

    const val COMPANY_NAME = "CareRoute Automation"
    const val TAGLINE = "Automate the admin. Elevate the care."
    const val EMAIL = "carerouteautomation@gmail.com"
    const val PHONE_DISPLAY = "+91 98898 67096"
    const val PHONE_DIAL = "+919889867096"
    const val WHATSAPP_NUMBER = "919889867096"
    const val WEBSITE = "https://carerouteautomation.io/"
    const val LINKEDIN_COMPANY = "https://www.linkedin.com/company/carerouteautomation"
    const val LINKEDIN_FOUNDER = "https://www.linkedin.com/in/saurabhdubey890"
    const val LOCATION = "Mohali, Punjab, India · serving clients worldwide"
    const val NO_MEDICAL_ADVICE = "CareRoute Automation provides workflow automation services and does not provide medical advice."
    const val GO_LIVE_NOTE =
        "Most clinics go live with a first workflow in 2–4 weeks. Typical timeline, not a guarantee. " +
            "Larger EHR or billing integrations can take longer; we agree dates with you before we start."

    val services: List<Service> = listOf(
        Service(
            "intake",
            "AI Patient Intake & Digital Forms",
            "Patients fill forms before they arrive. Answers land in your EHR on their own.",
            listOf(
                "Mobile-friendly pre-visit forms sent automatically",
                "Auto-filled into your EHR or practice software",
                "Consent and history captured, no retyping",
            ),
            ServiceIcon.Intake,
        ),
        Service(
            "remind",
            "Smart Scheduling & Reminders",
            "Fewer no-shows with reminders patients actually read.",
            listOf(
                "Online and WhatsApp booking into your calendar",
                "SMS, WhatsApp and email reminders on a schedule",
                "Cancelled slots offered to the waitlist",
            ),
            ServiceIcon.Calendar,
        ),
        Service(
            "voice",
            "AI Voice Receptionist & 24/7 Chat",
            "Every call and message answered, day or night.",
            listOf(
                "Answers FAQs on timings, fees and directions",
                "Books, reschedules and confirms visits",
                "Hands complex cases to your staff with full context",
            ),
            ServiceIcon.Voice,
        ),
        Service(
            "insurance",
            "Insurance Eligibility & Prior Auth",
            "Know coverage before the patient walks in.",
            listOf(
                "Eligibility checked automatically before visits",
                "Prior authorisation requests prepared and tracked",
                "Missing details flagged early to your team",
            ),
            ServiceIcon.Shield,
        ),
        Service(
            "billing",
            "Medical Billing & Revenue Cycle",
            "Cleaner claims, faster payments, no forgotten denials.",
            listOf(
                "Claims scrubbed for common errors before submission",
                "Denials turned into follow-up tasks instantly",
                "Payment status tracked in one place",
            ),
            ServiceIcon.Receipt,
        ),
        Service(
            "ehr",
            "EHR / EMR & System Integrations",
            "Your tools finally talk to each other.",
            listOf(
                "Connect EHR, CRM, labs, billing and spreadsheets",
                "Built with n8n, Zapier, Make or direct APIs",
                "One source of truth, no double entry",
            ),
            ServiceIcon.Plug,
        ),
        Service(
            "lab",
            "Lab & Report Delivery",
            "Results reach the right doctor and patient, securely and fast.",
            listOf(
                "Reports routed to the ordering doctor automatically",
                "Patients notified when results are ready",
                "Critical values escalated to staff",
            ),
            ServiceIcon.Lab,
        ),
        Service(
            "followup",
            "Follow-up, Recall & Retention",
            "Patients come back when they should.",
            listOf(
                "Post-visit care instructions sent automatically",
                "Recall reminders for check-ups and refills",
                "Re-engagement journeys for lapsed patients",
            ),
            ServiceIcon.Repeat,
        ),
        Service(
            "leads",
            "Lead Generation & CRM Automation",
            "Every enquiry captured, answered and followed up.",
            listOf(
                "Website, ads and WhatsApp leads in one CRM",
                "Instant first reply, then timed follow-ups",
                "See which channels bring real patients",
            ),
            ServiceIcon.Target,
        ),
        Service(
            "reviews",
            "Reviews & Reputation",
            "More happy patients say so online.",
            listOf(
                "Review requests sent at the right moment",
                "Unhappy feedback routed privately to you first",
                "Review alerts and response reminders",
            ),
            ServiceIcon.Star,
        ),
        Service(
            "staff",
            "Staff Ops & HR Workflows",
            "Less admin for the people running your clinic.",
            listOf(
                "New-hire onboarding checklists and documents",
                "Shift rosters and leave requests",
                "Licence and credential renewal reminders",
            ),
            ServiceIcon.Staff,
        ),
        Service(
            "dash",
            "Real-time Dashboards & Reporting",
            "Today's numbers without opening a spreadsheet.",
            listOf(
                "Bookings, no-shows, revenue and leads live",
                "Daily summary sent to the owner automatically",
                "Spot problems before they grow",
            ),
            ServiceIcon.Chart,
        ),
    )

    val industries: List<Industry> = listOf(
        Industry(
            "clinic",
            "Clinics & Private Practices",
            "Clinics like yours usually win back the most time at the front desk first.",
            listOf("remind", "intake", "voice", "followup"),
        ),
        Industry(
            "hospital",
            "Hospitals",
            "Hospitals see the biggest gains where departments hand work to each other.",
            listOf("ehr", "staff", "insurance", "dash"),
        ),
        Industry(
            "lab",
            "Diagnostic Labs",
            "Labs gain most by getting reports to doctors and patients without manual steps.",
            listOf("lab", "remind", "ehr", "dash"),
        ),
        Industry(
            "dental",
            "Dental & Specialty Practices",
            "Specialty practices thrive on full calendars and returning patients.",
            listOf("remind", "reviews", "followup", "leads"),
        ),
        Industry(
            "tele",
            "Telehealth Teams",
            "Telehealth runs on instant replies and smooth booking at any hour.",
            listOf("voice", "remind", "intake", "leads"),
        ),
        Industry(
            "pharmacy",
            "Pharmacies",
            "Pharmacies keep customers with timely refill reminders and quick answers.",
            listOf("followup", "voice", "leads", "dash"),
        ),
        Industry(
            "billing",
            "Medical Billing Companies",
            "Billing teams recover revenue fastest by catching errors before submission.",
            listOf("billing", "insurance", "ehr", "dash"),
        ),
    )

    val steps: List<Step> = listOf(
        Step("Discover", "A free audit call. We learn how your clinic runs today and where time and revenue leak."),
        Step("Map the Route", "We draw your patient and task journey step by step and pick the automations with the biggest payoff."),
        Step("Automate", "We build, connect and test the workflows with your real tools, then train your team to use them."),
        Step("Optimize", "We monitor results, fix what slows down and add the next workflow when you're ready."),
    )

    val integrations: List<String> = listOf(
        "EHR / EMR", "Practice management", "WhatsApp", "SMS & Email", "Google Workspace", "Zapier",
        "n8n", "Make", "CRM", "Calendars", "Payment gateways", "Custom APIs",
    )

    val beforeAfter: List<Triple<String, String, String>> = listOf(
        Triple(
            "08:30",
            "Phones ring. Staff book appointments by hand into a register.",
            "Patients book online or on WhatsApp. Slots fill the calendar automatically.",
        ),
        Triple(
            "09:15",
            "Patients fill paper forms at the desk. Staff retype them into the EHR.",
            "Digital intake arrives before the visit and lands in the EHR on its own.",
        ),
        Triple(
            "11:00",
            "Someone calls insurers to check eligibility, on hold for 20 minutes.",
            "Eligibility is checked automatically the day before. Issues are flagged early.",
        ),
        Triple(
            "14:00",
            "Two no-shows. Nobody had time to send reminders.",
            "Reminders went out by WhatsApp and SMS. Cancelled slots offered to the waitlist.",
        ),
        Triple(
            "16:30",
            "Claims pile up. A denied one from last month is still unanswered.",
            "Claims are checked before submission. Denials create a follow-up task instantly.",
        ),
        Triple(
            "18:00",
            "The owner asks for today's numbers. Someone opens three spreadsheets.",
            "A live dashboard shows bookings, revenue and follow-ups. Done automatically.",
        ),
    )

    val security: List<Pair<String, String>> = listOf(
        "Data minimisation" to "Each workflow touches only the data it needs, and nothing more is stored.",
        "Encryption in transit" to "Data moving between your systems travels over encrypted connections.",
        "Role-based access" to "Staff see what their role needs. Admin access stays with the people you choose.",
        "Audit trails" to "Automated actions are logged so you can see what happened, when and why.",
        "NDAs & BAAs" to "We sign NDAs, and Business Associate Agreements where your regulations require them.",
        "Human in the loop" to "Clinical decisions stay with clinicians. Automation handles admin, never diagnosis.",
    )
    const val SECURITY_DISCLAIMER =
        "HIPAA-aware and GDPR-aware describe how we design workflows. CareRoute Automation does not claim third-party " +
            "certification; your compliance obligations remain your organisation's, and we work with your team to meet them."

    const val FOUNDER_NAME = "Saurabh Dubey"
    const val FOUNDER_TITLE = "Founder & CEO · Mohali, Punjab"
    val founderNote: List<String> = listOf(
        "Before CareRoute, I spent three years in the pharmaceutical and healthcare field, including work as a medical coder at " +
            "Knack RCM. Up close, I saw how much skilled time goes into copying data, chasing approvals and answering the same questions again and again.",
        "I started CareRoute Automation to fix that route. We map how work really moves through your practice, then automate the " +
            "repetitive steps, so your team gets their hours back for patients.",
        "I also teach healthcare teams how to use AI responsibly. That means the automation we build is something your staff " +
            "understand and trust, not a black box.",
    )

    const val FOUNDING_CLIENT_TITLE = "Become a founding client"
    const val FOUNDING_CLIENT_BODY =
        "We're taking on our first founding clients. We publish only real results from real practices. " +
            "Founding clients get hands-on attention from Saurabh. Book a free audit to be one of them."

    val faqs: List<Faq> = listOf(
        Faq(
            "How much does automation cost?",
            "Every project is quoted after a free automation audit, so you pay only for the workflows you need. Most practices start with one workflow and expand once they see the time saved.",
        ),
        Faq(
            "How long until it goes live?",
            "A first workflow typically goes live in 2–4 weeks. Larger EHR or billing integrations can take longer. We agree the timeline with you before any work starts.",
        ),
        Faq(
            "Is our patient data safe?",
            "We design HIPAA-aware and GDPR-aware workflows: we use only the data each step needs, encrypt it in transit, restrict access by role and keep audit trails. We sign NDAs and BAAs where required.",
        ),
        Faq(
            "Which systems do you work with?",
            "EHR/EMR and practice management software, WhatsApp, SMS, email, Google Workspace, calendars, CRMs, payment gateways and spreadsheets. We connect them with tools like n8n, Zapier and Make, or directly through APIs. If you use something unusual, ask us.",
        ),
        Faq(
            "Do I need technical staff?",
            "No. We build, test and maintain the automations, and train your team in plain language. Your staff just use the results.",
        ),
        Faq(
            "What support do we get after launch?",
            "We stay with you after go-live: monitoring, fixes, small changes and regular check-ins to see what to improve next. Support terms are written into your proposal.",
        ),
        Faq(
            "What if something breaks?",
            "Workflows are built with alerts and a manual fallback, so your clinic never stops. If a step fails, we're notified and your team can carry on by hand until it's fixed.",
        ),
        Faq(
            "Can we start small?",
            "Yes, and we recommend it. Pick the one task that wastes the most time, such as reminders or intake forms, prove the value, then add more.",
        ),
        Faq(
            "Will automation replace my staff?",
            "No. It removes the repetitive parts of their day so they can focus on patients. Most teams find their work becomes calmer and more meaningful.",
        ),
    )

    fun service(id: String): Service? = services.firstOrNull { it.id == id }
    fun industry(id: String): Industry? = industries.firstOrNull { it.id == id }
}
