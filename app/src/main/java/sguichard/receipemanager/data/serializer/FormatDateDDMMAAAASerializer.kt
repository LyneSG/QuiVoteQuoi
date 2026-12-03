package sguichard.receipemanager.data.serializer

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

object FormatDateDDMMAAAASerializer : KSerializer<String> {

    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("DateFrancaise", PrimitiveKind.STRING)

    private val formateurSortie = DateTimeFormatter.ofPattern("dd/MM/yyyy")

    override fun serialize(encoder: Encoder, value: String) {
        encoder.encodeString(value)
    }

    override fun deserialize(decoder: Decoder): String {
        val dateIso = decoder.decodeString() // ex: "2026-11-04T00:00:00+00:00"

        // On la parse et on la reformate directement
        val dateAnalysee = OffsetDateTime.parse(dateIso)
        return dateAnalysee.format(formateurSortie)
    }
}