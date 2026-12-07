package io.carerouteautomation.app.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.net.toUri
import io.carerouteautomation.app.core.domain.content.CareRouteContent

/** Opens other apps (WhatsApp, dialer, email, browser, share sheet). Never crashes if the app is missing. */
object ExternalActions {

    private const val DEFAULT_WHATSAPP_TEXT = "Hi Saurabh, I'd like to book a Free Automation Audit for my practice."

    fun openWhatsApp(context: Context, message: String = DEFAULT_WHATSAPP_TEXT) {
        openUri(context, "https://wa.me/${CareRouteContent.WHATSAPP_NUMBER}?text=${Uri.encode(message)}".toUri())
    }

    fun dial(context: Context) = start(context, Intent(Intent.ACTION_DIAL, "tel:${CareRouteContent.PHONE_DIAL}".toUri()))

    fun email(context: Context, subject: String = "Free Automation Audit", body: String = "") {
        val uri = "mailto:${CareRouteContent.EMAIL}?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}".toUri()
        start(context, Intent(Intent.ACTION_SENDTO, uri))
    }

    fun share(context: Context, text: String) {
        val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
        start(context, Intent.createChooser(send, null))
    }

    fun openUri(context: Context, uri: Uri) = start(context, Intent(Intent.ACTION_VIEW, uri))

    private fun start(context: Context, intent: Intent) {
        try {
            context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, "No app found to open this", Toast.LENGTH_LONG).show()
        }
    }
}
