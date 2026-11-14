package sguichard.receipemanager.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import sguichard.receipemanager.data.serializer.FormatDateDDMMAAAASerializer
import sguichard.receipemanager.data.serializer.StringAccepteBooleanSerializer

@Serializable
data class DataGroupeS(@SerialName("data") val data: ScrutinsData)

@Serializable
data class ScrutinsData(@SerialName("results") val scrutinsList: List<ScrutinSummary>)

@Serializable
data class ScrutinSummary(
    val uid: String,
    val numero: Int,
    val legislature: Int,
    @Serializable(with = FormatDateDDMMAAAASerializer::class) @SerialName("date_scrutin")
    val date: String,
    val titre: String,
    @Serializable(with = StringAccepteBooleanSerializer::class) @SerialName("sort_code")
    val isAccept: Boolean,
    @SerialName("objet") val dossierLegislatif: DossierLegislatifObject
)

@Serializable
data class DossierLegislatifObject(@SerialName("dossierLegislatif") val dossierLegislatif: DossierLegislatif)

@Serializable
data class DossierLegislatif(
    val libelle: String
)