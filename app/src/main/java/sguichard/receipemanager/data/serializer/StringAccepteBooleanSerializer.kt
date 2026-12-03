package sguichard.receipemanager.data.serializer

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object StringAccepteBooleanSerializer: KSerializer<Boolean> {
    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor(
        "StringAccepteBoolean",
        PrimitiveKind.STRING
    )

    override fun serialize(encoder: Encoder, value: Boolean) {
        encoder.encodeString(value.toString())
    }

    override fun deserialize(decoder: Decoder): Boolean {
        val stringValue = decoder.decodeString().lowercase()
        return when(stringValue){
            "adopté" -> true
            "rejeté" -> false
            else -> throw IllegalArgumentException("Valeur non reconnue : $stringValue")
        }
    }

}