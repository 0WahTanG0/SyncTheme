package app.synctheme.core

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/** Шрифты цифр на выбор и шрифты прошлых версий. */
object DigitFonts {
    /** Свои шрифты, у каждого своя идея; системный тонкий остаётся только «как задумано» у некоторых стилей. */
    val choices: List<DigitFont> = listOf(DigitFont.NEON, DigitFont.PULSE)

    /**
     * Шрифты прошлых версий (до 1.21 — 17 шрифтов, до 1.28 — шрифты Google Fonts) становятся самым
     * похожим по характеру из нынешних — сохранённые темы и виджеты не ломаются.
     */
    private val legacy = mapOf(
        "STRETCH" to DigitFont.PULSE, "ECHO" to DigitFont.PULSE, "GLITCH" to DigitFont.PULSE, "HALFTONE" to DigitFont.PULSE, "BARCODE" to DigitFont.PULSE, "VOLUME" to DigitFont.PULSE,
        "NARROW" to DigitFont.PULSE, "WIDE" to DigitFont.PULSE, "GROTESK" to DigitFont.PULSE, "BLOCK" to DigitFont.PULSE,
        "SERIF" to DigitFont.PULSE, "ITALIC" to DigitFont.PULSE, "HAND" to DigitFont.PULSE,
        "BUBBLE" to DigitFont.PULSE, "ROUND" to DigitFont.PULSE,
        "RETRO" to DigitFont.NEON, "TUBE" to DigitFont.NEON, "OUTLINE" to DigitFont.NEON,
        "DOTS" to DigitFont.PULSE, "PIXEL" to DigitFont.PULSE, "MONO" to DigitFont.PULSE,
        "STENCIL" to DigitFont.PULSE, "SPACE" to DigitFont.PULSE,
    )

    /** Шрифт по имени, в том числе из прошлых версий; null — имя неизвестно. */
    fun of(name: String?): DigitFont? = name?.let { n -> if (n == "THIN") DigitFont.PULSE else DigitFont.entries.firstOrNull { it.name == n } ?: legacy[n] }
}

/** Шрифт пишется именем; прежние имена при чтении заменяются на похожий шрифт ([DigitFonts.of]). */
object DigitFontSerializer : KSerializer<DigitFont> {
    override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("app.synctheme.core.DigitFont", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: DigitFont) = encoder.encodeString(value.name)

    override fun deserialize(decoder: Decoder): DigitFont = DigitFonts.of(decoder.decodeString()) ?: DigitFont.PULSE
}
