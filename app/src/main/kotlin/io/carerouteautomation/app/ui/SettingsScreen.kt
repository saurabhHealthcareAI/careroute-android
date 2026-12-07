package io.carerouteautomation.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.domain.model.UserPreferences
import io.carerouteautomation.app.core.domain.repository.PreferencesRepository
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.components.SectionHeader
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.ui.common.Body
import io.carerouteautomation.app.ui.common.Page
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(private val repo: PreferencesRepository) : ViewModel() {
    val prefs: StateFlow<UserPreferences> = repo.preferences.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        UserPreferences(),
    )
    fun setTheme(t: ThemePreference) = viewModelScope.launch { repo.setTheme(t) }
    fun setReduceMotion(v: Boolean?) = viewModelScope.launch { repo.setReduceMotion(v) }
    fun clear() = viewModelScope.launch { repo.clear() }
}

@Composable
fun SettingsScreen(onBack: () -> Unit, viewModel: SettingsViewModel = hiltViewModel()) {
    val prefs by viewModel.prefs.collectAsStateWithLifecycle()
    var confirmClear by rememberSaveable { mutableStateOf(false) }

    Page("Settings", onBack = onBack) {
        item { SectionHeader("Theme") }
        ThemePreference.entries.forEach { t ->
            item {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .selectable(selected = prefs.theme == t, role = Role.RadioButton, onClick = { viewModel.setTheme(t) })
                        .padding(vertical = Spacing.xs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(selected = prefs.theme == t, onClick = null)
                    Text(
                        when (t) {
                            ThemePreference.System -> "Follow system"
                            ThemePreference.Light -> "Light"
                            ThemePreference.Dark -> "Dark"
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = Spacing.sm),
                    )
                }
            }
        }
        item { SectionHeader("Motion") }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Reduce motion", style = MaterialTheme.typography.bodyLarge)
                    Text("Off by default; follows your phone's setting", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = prefs.reduceMotion == true, onCheckedChange = { viewModel.setReduceMotion(if (it) true else null) })
            }
        }
        item { SectionHeader("Data on this device") }
        item { Body("This app stores only your settings on this phone. It never stores patient data.", muted = true) }
        item { SecondaryButton("Clear data on this device", onClick = { confirmClear = true }) }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Clear data?") },
            text = { Text("Your settings go back to how they were when you installed the app.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.clear()
                    confirmClear = false
                }) { Text("Clear") }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Cancel") } },
        )
    }
}
