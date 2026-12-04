package sguichard.receipemanager.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import sguichard.receipemanager.data.serializer.FormatDateDDMMAAAASerializer
import sguichard.receipemanager.data.serializer.StringAccepteBooleanSerializer

@Serializable
data class DataGroupeS(@SerialName("data") val data: ScrutinsData)

@Serializable
data class DataSingleS(@SerialName("data") val data: ScrutinDetail)

@Serializable
data class ScrutinsData(
    @SerialName("results") val scrutinsList: List<ScrutinSummary>,
    val pagination: Pagination
)

@Serializable
data class ScrutinDetail(
    @SerialName("scrutin") val scrutinSummary: ScrutinSummary,
    @SerialName("results_global") val resultat: ResultatVote,
    @SerialName("results_by_group") val resultatParGroupe: List<ResultatParGroupe>
)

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
    @SerialName("objet") val dossierLegislatif: DossierLegislatifObject?
)

@Serializable
data class ResultatVote(
    val pour: Int,
    val contre: Int,
    val abstention: Int,
    @SerialName("non_votant")val nonVotant: Int,
    val total: Int,
    val majoriteRequise: Int = (pour + contre)/2 + 1
)

@Serializable
data class ResultatParGroupe(
    @SerialName("groupe_uid")val groupeUid: String,
    val pour: Int,
    val contre: Int,
    val abstention: Int,
    @SerialName("non_votant")val nonVotant: Int,
    val total: Int
)

@Serializable
data class DossierLegislatifObject(@SerialName("dossierLegislatif") val dossierLegislatif: DossierLegislatif)

@Serializable
data class DossierLegislatif(
    val libelle: String
)