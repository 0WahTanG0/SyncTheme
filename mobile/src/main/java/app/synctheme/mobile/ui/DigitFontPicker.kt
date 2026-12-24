package app.synctheme.mobile.ui

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import app.synctheme.mobile.render.PulseClock
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.synctheme.core.DigitFont
import app.synctheme.core.DigitFonts

/** Шрифт цифр как FontFamily для Compose: файл из res/font или системный тонкий. */
@SuppressLint("DiscouragedApi")
fun DigitFont.family(context: Context): FontFamily {
    val id = res?.let { context.resources.getIdentifier(it, "font", context.packageName) } ?: 0
    return if (id != 0) FontFamily(Font(id)) else FontFamily(Typeface.create("sans-serif-thin", Typeface.NORMAL))
}

/**
 * Выбор шрифта цифр — одной прокручиваемой строкой: два шрифта, каждый показан
 * своими цифрами. selected == null — шрифт по умолчанию для стиля (styleDefault).
 */
@Composable
fun DigitFontPicker(selected: DigitFont?, styleDefault: DigitFont, defaultTitle: String = "Как в стиле", onPick: (DigitFont?) -> Unit) {
    val context = LocalContext.current
    val families = remember { DigitFont.entries.associateWith { it.family(context) } }
    val options = DigitFonts.choices
    // Строка сразу прокручена к выбранному шрифту.
    val state = rememberLazyListState(initialFirstVisibleItemIndex = (options.indexOf(selected ?: styleDefault) - 1).coerceAtLeast(0))
    LazyRow(state = state, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(options, key = { it.name }) { font ->
            FontCard(
                family = families.getValue(font),
                title = font.title,
                selected = (selected ?: styleDefault) == font,
            ) { onPick(font) }
        }
    }
}

@Composable
private fun FontCard(family: FontFamily, title: String, selected: Boolean, onClick: () -> Unit) {
    val look = LocalLook.current
    val shape = RoundedCornerShape(14.dp)
    Column(
        Modifier
            .width(84.dp)
            .clip(shape)
            .background(if (selected) look.primary.copy(alpha = 0.22f) else look.control)
            .border(if (selected) 2.dp else 1.dp, if (selected) look.primary else look.cardBorder, shape)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (title == DigitFont.PULSE.title) PulseSample(look.text, selected, Modifier.width(76.dp).height(28.dp))
        else Text("10:08", fontFamily = family, fontSize = 22.sp, maxLines = 1, color = look.text)
        Text(title, style = MaterialTheme.typography.labelSmall, maxLines = 1, color = if (selected) look.text else look.muted)
    }
}


/** One preview transition per selection; never a perpetual background animation. */
@Composable
internal fun PulseSample(color: Color, selected: Boolean, modifier: Modifier = Modifier) {
    val progress = remember { Animatable(1f) }
    val paint = remember { android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG) }
    LaunchedEffect(selected) {
        if (selected) {
            progress.snapTo(0f)
            delay(350)
            progress.animateTo(1f, tween(PulseClock.DURATION_MS.toInt(), easing = LinearEasing))
        } else progress.snapTo(1f)
    }
    Canvas(modifier.semantics { contentDescription = "Пульс, 09:00" }) {
        paint.color = color.toArgb()
        val em = minOf(size.width / 4.314f, size.height * 0.83f)
        PulseClock.draw(drawContext.canvas.nativeCanvas, "09:00", "08:59", progress.value,
            size.width / 2f, size.height / 2f, em, paint)
    }
}
