package sguichard.receipemanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import sguichard.receipemanager.data.GroupesPolitiques
import sguichard.receipemanager.data.MainTab
import sguichard.receipemanager.data.ScrutinsKey
import sguichard.receipemanager.data.DeputesKey
import sguichard.receipemanager.presentation.GroupesPolitiquesPage
import sguichard.receipemanager.presentation.ScrutinsPage
import sguichard.receipemanager.presentation.DeputesPage
import sguichard.receipemanager.ui.theme.ReceipeManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceipeManagerTheme {
                ReceipeManagerAppMain()
            }
        }
    }
}

@Composable
fun ReceipeManagerAppMain() {
    var selectedTab by rememberSaveable() {
        mutableStateOf( value = MainTab.GROUPES_POLITIQUES)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == MainTab.GROUPES_POLITIQUES,
                    onClick = {selectedTab = MainTab.GROUPES_POLITIQUES},
                    icon = { Icon(painterResource(R.drawable.outline_account_balance_24), null)},
                    label = {Text(text = "Groupes Politiques")}
                )
                NavigationBarItem(
                    selected = selectedTab == MainTab.DEPUTES,
                    onClick = {selectedTab = MainTab.DEPUTES},
                    icon = { Icon(painterResource(R.drawable.baseline_person_24), null)},
                    label = {Text(text = "Députés")}
                )
                NavigationBarItem(
                    selected = selectedTab == MainTab.SCRUTINS,
                    onClick = {selectedTab = MainTab.SCRUTINS},
                    icon = { Icon(painterResource(R.drawable.outline_contract_24), null)},
                    label = {Text(text = "Scrutins")}
                )
            }
        },
    )
    { padding ->
        val homeBackStack = rememberNavBackStack(GroupesPolitiques)
        val searchBackStack = rememberNavBackStack(DeputesKey)
        val profileBackStack = rememberNavBackStack(ScrutinsKey)
        Box(modifier = Modifier.padding(padding)) {
            when(selectedTab){
                MainTab.GROUPES_POLITIQUES -> NavDisplay(
                    backStack = homeBackStack,
                    entryProvider = entryProvider {
                        entry<GroupesPolitiques> { GroupesPolitiquesPage() }
                    }
                )
                MainTab.DEPUTES -> NavDisplay(
                    backStack = searchBackStack,
                    entryProvider = entryProvider {
                        entry<DeputesKey> { DeputesPage() }
                    }
                )
                MainTab.SCRUTINS -> NavDisplay(
                    backStack = profileBackStack,
                    entryProvider = entryProvider {
                        entry<ScrutinsKey> { ScrutinsPage() }
                    }
                )
            }
        }
    }
}