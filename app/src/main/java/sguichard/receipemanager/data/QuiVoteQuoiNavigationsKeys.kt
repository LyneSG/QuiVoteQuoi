package sguichard.receipemanager.data

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface GroupesPolitiquesKey : NavKey

@Serializable
data object GroupesPolitiques : GroupesPolitiquesKey

@Serializable
data class GroupesPolitiquesDetail(val id: String) : GroupesPolitiquesKey

@Serializable
data object DeputesKey : NavKey

@Serializable
data object ScrutinsKey : NavKey

enum class MainTab { GROUPES_POLITIQUES, DEPUTES, SCRUTINS }