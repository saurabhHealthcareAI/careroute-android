package io.carerouteautomation.app.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.net.toUri

/** Opens other apps (WhatsApp, dialer, email). Never crashes if the app is missing. */
object ExternalActions {

    private const val WHATSAPP_NUMBER = "919889867096"
    private const val DEFAULT_WHATSAPP_TEXT = "Hi CareRoute, I'd like to book a Free Automation Audit."

    fun openWhatsApp(context: Context, message: String = DEFAULT_WHATSAPP_TEXT) {
        val uri = "https://wa.me/$WHATSAPP_NUMBER?text=${Uri.encode(message)}".toUri()
        openUri(context, uri)
    }

    fun openUri(context: Context, uri: Uri) {
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, uri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, uri.toString(), Toast.LENGTH_LONG).show()
        }
    }
}
