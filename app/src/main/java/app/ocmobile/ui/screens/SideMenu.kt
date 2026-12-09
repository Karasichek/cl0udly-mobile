package app.ocmobile.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.ocmobile.Graph
import app.ocmobile.ui.Nav
import app.ocmobile.ui.Route
import app.ocmobile.ui.components.IconBtn
import app.ocmobile.ui.components.OcSwitch
import app.ocmobile.ui.components.SettingsGroup
import app.ocmobile.ui.components.SettingsRow
import app.ocmobile.ui.components.TopBar
import app.ocmobile.ui.components.Txt
import app.ocmobile.ui.theme.Ic
import app.ocmobile.ui.theme.Oc
import app.ocmobile.ui.theme.screenBackdrop

/** The side menu's sections: one fixed set in one order, the same for everyone. */
object DrawerSections {
    class Section(val key: String, val label: String, val icon: ImageVector, val route: Route)

    val all get() = listOf(
        Section("projects", "Projects", Ic.Folder, Route.Projects),
        Section("devices", "Remote devices", Ic.Laptop, Route.Code),
        Section("scheduled", "Scheduled tasks", Ic.Clock2, Route.Scheduled),
        Section("memory", "Memory", Ic.Sparkle, Route.Memory),
        Section("mascot", "Mini game", Ic.Cloud, Route.Mascot),
        Section("settings", "Settings", Ic.Sliders, Route.Settings),
    )

    fun shown(): List<Section> = all
}
