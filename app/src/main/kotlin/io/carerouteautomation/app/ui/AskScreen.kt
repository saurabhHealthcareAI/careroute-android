package io.carerouteautomation.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.core.domain.assistant.Assistant
import io.carerouteautomation.app.core.domain.assistant.AssistantReply
import io.carerouteautomation.app.core.ui.components.PrimaryButton
import io.carerouteautomation.app.core.ui.theme.Spacing

private data class ChatMessage(val fromUser: Boolean, val text: String, val reply: AssistantReply? = null)

/** The conversation lives only in memory on this phone; nothing is sent anywhere. */
private object ChatStore {
    val messages = mutableStateListOf(ChatMessage(false, Assistant.WELCOME, AssistantReply(Assistant.WELCOME, Assistant.starters, false)))
    fun send(text: String) {
        if (text.isBlank()) return
        messages += ChatMessage(true, text.trim())
        val r = Assistant.reply(text)
        messages += ChatMessage(false, r.text, r)
    }
    fun clear() {
        messages.clear()
        messages += ChatMessage(false, Assistant.WELCOME, AssistantReply(Assistant.WELCOME, Assistant.starters, false))
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AskScreen(onBook: () -> Unit) {
    var input by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()
    val messages = ChatStore.messages
    LaunchedEffect(messages.size) { listState.animateScrollToItem(messages.lastIndex.coerceAtLeast(0)) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Ask CareRoute") },
                actions = { IconButton(onClick = { ChatStore.clear() }) { Icon(Icons.Filled.Delete, contentDescription = "Clear chat") } },
            )
        },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).imePadding(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Automated assistant · answers about our services only · not medical advice",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = Spacing.md),
            )
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f).widthIn(max = 720.dp).fillMaxWidth(),
                contentPadding = PaddingValues(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm),
            ) {
                itemsIndexed(messages) { index, m ->
                    Bubble(m)
                    val reply = m.reply
                    if (!m.fromUser && reply != null && index == messages.lastIndex) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(Spacing.xs), modifier = Modifier.padding(top = Spacing.xs)) {
                            reply.followUps.forEach { q -> SuggestionChip(onClick = { ChatStore.send(q) }, label = { Text(q) }) }
                        }
                        if (reply.offerBooking) {
                            PrimaryButton(
                                "Book Free Audit",
                                onClick = onBook,
                                modifier = Modifier.padding(top = Spacing.xs),
                            )
                        }
                    }
                }
            }
            Row(Modifier.fillMaxWidth().padding(Spacing.sm), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it.take(300) },
                    placeholder = { Text("Ask about our services") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = {
                        ChatStore.send(input)
                        input = ""
                    }),
                )
                IconButton(onClick = {
                    ChatStore.send(input)
                    input = ""
                }) { Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send") }
            }
        }
    }
}

@Composable
private fun Bubble(m: ChatMessage) {
    Box(Modifier.fillMaxWidth(), contentAlignment = if (m.fromUser) Alignment.CenterEnd else Alignment.CenterStart) {
        Surface(
            color = if (m.fromUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
            contentColor = if (m.fromUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
            shape = MaterialTheme.shapes.large,
            modifier = Modifier
                .widthIn(max = 320.dp)
                .semantics {
                    contentDescription = (if (m.fromUser) "You said: " else "CareRoute assistant said: ") + m.text
                    if (!m.fromUser) liveRegion = LiveRegionMode.Polite
                },
        ) {
            Text(m.text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(Spacing.sm))
        }
    }
}
