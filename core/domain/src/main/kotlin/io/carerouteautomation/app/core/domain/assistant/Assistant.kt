package io.carerouteautomation.app.core.domain.assistant

import io.carerouteautomation.app.core.domain.content.CareRouteContent

data class AssistantReply(val text: String, val followUps: List<String>, val offerBooking: Boolean)

/**
 * Offline "Ask CareRoute" assistant. It only answers from bundled website content (no AI service, no network,
 * nothing leaves the phone). Medical questions are always declined.
 */
object Assistant {

    val starters =
        listOf(
            "What does it cost?",
            "How fast can we go live?",
            "Is our data safe?",
            "Do you work with our EHR?",
            "Will this replace my staff?",
        )

    const val WELCOME =
        "Hi! I'm the CareRoute assistant. I answer questions about our automation services. I can't give medical advice."

    private const val MEDICAL =
        "I can't help with medical questions. Please speak to a qualified clinician. I can help with automating your admin work."

    private val medicalWords = listOf(
        "symptom", "diagnos", "dose", "dosage", "medicine for", "medication for", "treatment for", "treat my", "pain in",
        "fever", "prescri", "disease", "infection", "should i take", "side effect", "cancer", "diabetes", "blood pressure",
    )

    private data class Topic(val keywords: List<String>, val answer: () -> String, val followUps: List<String>, val booking: Boolean = true)

    private fun faq(start: String) = CareRouteContent.faqs.first { it.question.startsWith(start) }.answer

    private val topics = listOf(
        Topic(listOf("cost", "price", "pricing", "fee", "charge", "quote", "expensive", "budget"), {
            faq("How much")
        }, listOf("Can we start small?", "How fast can we go live?")),
        Topic(listOf("how long", "fast", "go live", "timeline", "weeks", "when can"), {
            faq("How long")
        }, listOf("What does it cost?", "What happens on the audit call?")),
        Topic(
            listOf("safe", "secure", "security", "privacy", "hipaa", "gdpr", "data", "baa", "nda", "compliance", "compliant", "certif"),
            { faq("Is our") + " " + CareRouteContent.SECURITY_DISCLAIMER },
            listOf("Do you work with our EHR?", "What if something breaks?"),
        ),
        Topic(
            listOf("ehr", "emr", "system", "integrat", "software", "zapier", "n8n", "make", "api", "tools", "whatsapp", "google"),
            { faq("Which systems") },
            listOf("Do I need technical staff?", "How fast can we go live?"),
        ),
        Topic(listOf("replace", "staff", "job", "fire", "team"), {
            faq("Will automation")
        }, listOf("Do I need technical staff?", "Can we start small?")),
        Topic(listOf("technical", "it team", "developer", "coding", "code"), {
            faq("Do I need")
        }, listOf("What support do we get?", "What does it cost?")),
        Topic(listOf("support", "after launch", "maintain", "maintenance"), {
            faq("What support")
        }, listOf("What if something breaks?", "What does it cost?")),
        Topic(listOf("break", "fail", "down", "error", "outage"), {
            faq("What if something")
        }, listOf("What support do we get?", "Is our data safe?")),
        Topic(listOf("small", "start", "first", "pilot", "trial"), {
            faq("Can we start")
        }, listOf("What does it cost?", "Which service should we start with?")),
        Topic(
            listOf("audit", "call", "consult", "book", "meeting", "demo", "discover"),
            {
                "The free automation audit is one call. We learn how your clinic runs today and show you where your team's hours " +
                    "are going and which automations would give them back first. Tap Book Free Audit to request one."
            },
            listOf("What does it cost?", "How fast can we go live?"),
        ),
        Topic(
            listOf("no-show", "noshow", "no show", "reminder", "appointment", "schedul"),
            { serviceAnswer("remind") },
            listOf("What does it cost?", "Which systems do you work with?"),
        ),
        Topic(listOf("intake", "form", "paper", "registration"), {
            serviceAnswer("intake")
        }, listOf("Do you work with our EHR?", "Is our data safe?")),
        Topic(listOf("phone", "receptionist", "voice", "chat", "24/7", "calls"), {
            serviceAnswer("voice")
        }, listOf("What does it cost?", "Will this replace my staff?")),
        Topic(listOf("insurance", "eligibility", "prior auth", "authori"), {
            serviceAnswer("insurance")
        }, listOf("Billing and claims?", "What does it cost?")),
        Topic(listOf("billing", "claim", "denial", "revenue", "rcm", "payment"), {
            serviceAnswer("billing")
        }, listOf("Insurance eligibility?", "What does it cost?")),
        Topic(listOf("lab", "report", "result"), { serviceAnswer("lab") }, listOf("Do you work with our EHR?", "Is our data safe?")),
        Topic(listOf("follow", "recall", "retention", "refill"), {
            serviceAnswer("followup")
        }, listOf("Reviews and reputation?", "What does it cost?")),
        Topic(listOf("lead", "crm", "enquir", "marketing", "ads"), {
            serviceAnswer("leads")
        }, listOf("Reviews and reputation?", "What does it cost?")),
        Topic(listOf("review", "reputation", "rating", "google review"), {
            serviceAnswer("reviews")
        }, listOf("Follow-up and recall?", "What does it cost?")),
        Topic(listOf("hr", "roster", "shift", "onboarding", "leave", "licence", "license"), {
            serviceAnswer("staff")
        }, listOf("Dashboards?", "What does it cost?")),
        Topic(listOf("dashboard", "report", "numbers", "analytics", "kpi"), {
            serviceAnswer("dash")
        }, listOf("Which systems do you work with?", "What does it cost?")),
        Topic(
            listOf("service", "what do you do", "offer", "automate", "help with"),
            {
                "We offer ${CareRouteContent.services.size} automation services: " + CareRouteContent.services.joinToString("; ") {
                    it.title
                } +
                    "."
            },
            listOf("Which service should we start with?", "What does it cost?"),
        ),
        Topic(
            listOf("which service", "where to start", "recommend", "best for"),
            {
                "Take the 30-second quiz on the Services tab: three questions, and you get your top three automations. Or book a free audit and we'll tell you."
            },
            listOf("What does it cost?", "Can we start small?"),
        ),
        Topic(
            listOf("who", "founder", "saurabh", "about", "company"),
            { "CareRoute Automation was founded by Saurabh Dubey in Mohali, Punjab. " + CareRouteContent.founderNote.first() },
            listOf("What do you automate?", "How do I contact you?"),
            booking = false,
        ),
        Topic(
            listOf("contact", "email", "whatsapp", "phone number", "reach", "talk"),
            {
                "You can email ${CareRouteContent.EMAIL}, call or WhatsApp ${CareRouteContent.PHONE_DISPLAY}. The Contact screen in More has one-tap buttons."
            },
            listOf("What happens on the audit call?", "What does it cost?"),
        ),
        Topic(
            listOf("hospital", "clinic", "pharmac", "dental", "telehealth", "industr", "who do you"),
            { "We work with " + CareRouteContent.industries.joinToString(", ") { it.name } + ". Not listed? Ask us." },
            listOf("Which service should we start with?", "What does it cost?"),
        ),
        Topic(listOf("hi", "hello", "hey", "namaste"), { WELCOME + " What would you like to know?" }, starters.take(3), booking = false),
    )

    private fun serviceAnswer(id: String): String {
        val s = CareRouteContent.service(id) ?: return ""
        return "${s.title}: ${s.benefit} " + s.points.joinToString(". ", postfix = ".")
    }

    fun reply(message: String): AssistantReply {
        val q = message.lowercase().trim()
        if (q.isEmpty()) return AssistantReply(WELCOME, starters, offerBooking = false)
        if (medicalWords.any { q.contains(it) }) {
            return AssistantReply(MEDICAL, listOf("What do you automate?", "How do I book an audit?"), offerBooking = true)
        }
        val best = topics
            .map { t -> t to t.keywords.count { kw -> matches(q, kw) } }
            .filter { it.second > 0 }
            .maxByOrNull { it.second }
            ?.first
        return if (best != null) {
            AssistantReply(best.answer(), best.followUps.take(3), best.booking)
        } else {
            AssistantReply(
                "I'm not sure about that one. I answer questions about our services, costs, timelines, data safety and integrations. " +
                    "For anything else, message us on WhatsApp or book a free audit.",
                starters.take(3),
                offerBooking = true,
            )
        }
    }

    /** Short keywords (like "hi" or "hr") must match a whole word, so "this" doesn't count as "hi". */
    private fun matches(q: String, keyword: String): Boolean = if (keyword.length <= 3) {
        Regex("\\b${Regex.escape(keyword)}\\b").containsMatchIn(q)
    } else {
        q.contains(keyword)
    }
}
