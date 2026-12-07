package io.carerouteautomation.app.core.domain.quiz

import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.domain.content.Service

data class QuizOption(val id: String, val label: String)

data class QuizQuestion(val key: String, val question: String, val options: List<QuizOption>)

data class QuizPlan(val headline: String, val services: List<Service>, val summary: String)

/** "Find your automation": three questions, top three services. Same rules as the website. */
object Quiz {
    val questions: List<QuizQuestion> = listOf(
        QuizQuestion(
            "type",
            "What kind of practice do you run?",
            listOf(
                QuizOption("clinic", "Clinic or practice"),
                QuizOption("hospital", "Hospital"),
                QuizOption("lab", "Diagnostic lab"),
                QuizOption("dental", "Dental or specialty"),
                QuizOption("tele", "Telehealth"),
                QuizOption("pharmacy", "Pharmacy"),
                QuizOption("billing", "Billing company"),
            ),
        ),
        QuizQuestion(
            "pain",
            "What's your biggest headache right now?",
            listOf(
                QuizOption("noshow", "No-shows and empty slots"),
                QuizOption("calls", "Too many phone calls"),
                QuizOption("claims", "Insurance and claims"),
                QuizOption("entry", "Manual data entry"),
                QuizOption("leads", "Leads that go cold"),
                QuizOption("reports", "No clear reporting"),
            ),
        ),
        QuizQuestion(
            "tools",
            "What are you using today?",
            listOf(
                QuizOption("paper", "Mostly paper and Excel"),
                QuizOption("ehr", "An EHR or practice software"),
                QuizOption("wa", "WhatsApp for most things"),
                QuizOption("mixed", "A mix of several tools"),
            ),
        ),
    )

    private val pain = mapOf(
        "noshow" to "remind",
        "calls" to "voice",
        "claims" to "billing",
        "entry" to "intake",
        "leads" to "leads",
        "reports" to "dash",
    )
    private val tools = mapOf("paper" to "intake", "ehr" to "ehr", "wa" to "remind", "mixed" to "ehr")
    private val type = mapOf(
        "clinic" to "followup",
        "hospital" to "staff",
        "lab" to "lab",
        "dental" to "reviews",
        "tele" to "voice",
        "pharmacy" to "followup",
        "billing" to "insurance",
    )
    private val fallback = listOf("dash", "remind", "followup", "ehr")

    /** @param answers question key → option id. */
    fun plan(answers: Map<String, String>): QuizPlan {
        val ids = LinkedHashSet<String>()
        (listOfNotNull(pain[answers["pain"]], tools[answers["tools"]], type[answers["type"]]) + fallback)
            .forEach { if (ids.size < 3) ids += it }
        val industry = CareRouteContent.industry(answers["type"].orEmpty())
        val labels = questions.mapNotNull { q -> q.options.firstOrNull { it.id == answers[q.key] }?.let { q.key to it.label } }.toMap()
        return QuizPlan(
            headline = industry?.intro ?: "Here are the automations that usually help most.",
            services = ids.mapNotNull { CareRouteContent.service(it) },
            summary = "Quiz: type=${labels["type"] ?: "-"}; pain=${labels["pain"] ?: "-"}; tools=${labels["tools"] ?: "-"}",
        )
    }
}
