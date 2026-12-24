package app.synctheme.mobile.widget

import app.synctheme.R

// Сгенерировано scripts/gen_widgets.py — не редактировать вручную.

/**
 * Разметка виджета: ресурс, есть ли подложка-фигура акцентного цвета и все элементы с ролями.
 * roles — по два символа на элемент: роль (m — основной текст, b — подложка …) и признак
 * выравнивания (l — текст, L — контейнер, . — нет).
 */
class WidgetLayout(val res: Int, val accentBackground: Boolean, val roles: String, val ids: IntArray) {
    private val present = ids.toHashSet()

    fun has(id: Int) = id in present
}

object WidgetLayouts {
    private val cache = HashMap<String, WidgetLayout?>()

    /** Ключ — «вид_стиль_размер», например «wx_paper_m». */
    @Synchronized
    operator fun get(key: String): WidgetLayout? = cache.getOrPut(key) {
        clock(key) ?: cal(key) ?: wx(key) ?: bat(key) ?: apps(key)
    }

    private fun clock(key: String): WidgetLayout? = clock_mint(key) ?: clock_glass(key) ?: clock_poster(key) ?: clock_neon(key) ?: clock_paper(key) ?: clock_board(key)

    private fun clock_mint(key: String): WidgetLayout? = when (key) {
        "clock_mint_s_neon" -> WidgetLayout(R.layout.w_clock_mint_s_neon, false, "..g.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_mint_s_pulse" -> WidgetLayout(R.layout.w_clock_mint_s_pulse, false, "..g.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_mint_s_thin" -> WidgetLayout(R.layout.w_clock_mint_s_thin, false, "..g.mlsl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.s_date_al))
        "clock_mint_bar_neon" -> WidgetLayout(R.layout.w_clock_mint_bar_neon, false, "..g.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_mint_bar_pulse" -> WidgetLayout(R.layout.w_clock_mint_bar_pulse, false, "..g.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_mint_bar_thin" -> WidgetLayout(R.layout.w_clock_mint_bar_thin, false, "..g.m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.s_date))
        "clock_mint_strip_neon" -> WidgetLayout(R.layout.w_clock_mint_strip_neon, false, "..g.m.T.F.a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_mint_strip_pulse" -> WidgetLayout(R.layout.w_clock_mint_strip_pulse, false, "..g.m.T.F.a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_mint_strip_thin" -> WidgetLayout(R.layout.w_clock_mint_strip_thin, false, "..g.m.F.a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_mint_narrow_neon" -> WidgetLayout(R.layout.w_clock_mint_narrow_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_narrow_pulse" -> WidgetLayout(R.layout.w_clock_mint_narrow_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_narrow_thin" -> WidgetLayout(R.layout.w_clock_mint_narrow_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_column_neon" -> WidgetLayout(R.layout.w_clock_mint_column_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_column_pulse" -> WidgetLayout(R.layout.w_clock_mint_column_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_column_thin" -> WidgetLayout(R.layout.w_clock_mint_column_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_m_neon" -> WidgetLayout(R.layout.w_clock_mint_m_neon, false, "..g..LA.s.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_mint_m_pulse" -> WidgetLayout(R.layout.w_clock_mint_m_pulse, false, "..g..LA.s.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_mint_m_thin" -> WidgetLayout(R.layout.w_clock_mint_m_thin, false, "..g..LA.s.mlsl", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.s_date_al))
        "clock_mint_tall_neon" -> WidgetLayout(R.layout.w_clock_mint_tall_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_tall_pulse" -> WidgetLayout(R.layout.w_clock_mint_tall_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_tall_thin" -> WidgetLayout(R.layout.w_clock_mint_tall_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_wide_neon" -> WidgetLayout(R.layout.w_clock_mint_wide_neon, false, "..g..LA.s.mlT.T.T.F.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_wide_pulse" -> WidgetLayout(R.layout.w_clock_mint_wide_pulse, false, "..g..LA.s.mlT.T.T.F.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_wide_thin" -> WidgetLayout(R.layout.w_clock_mint_wide_thin, false, "..g..LA.s.mlF.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_l_neon" -> WidgetLayout(R.layout.w_clock_mint_l_neon, false, "..g..LA.s.mlT.T.T.mlF...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_l_pulse" -> WidgetLayout(R.layout.w_clock_mint_l_pulse, false, "..g..LA.s.mlT.T.T.mlF...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_mint_l_thin" -> WidgetLayout(R.layout.w_clock_mint_l_thin, false, "..g..LA.s.mlmlF...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        else -> null
    }

    private fun clock_glass(key: String): WidgetLayout? = when (key) {
        "clock_glass_s_neon" -> WidgetLayout(R.layout.w_clock_glass_s_neon, false, "....g.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_glass_s_pulse" -> WidgetLayout(R.layout.w_clock_glass_s_pulse, false, "....g.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_glass_s_thin" -> WidgetLayout(R.layout.w_clock_glass_s_thin, false, "....g.mlsl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time_al, R.id.s_date_al))
        "clock_glass_bar_neon" -> WidgetLayout(R.layout.w_clock_glass_bar_neon, false, "....g.m.T.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_glass_bar_pulse" -> WidgetLayout(R.layout.w_clock_glass_bar_pulse, false, "....g.m.T.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_glass_bar_thin" -> WidgetLayout(R.layout.w_clock_glass_bar_thin, false, "....g.m.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.s_date))
        "clock_glass_strip_neon" -> WidgetLayout(R.layout.w_clock_glass_strip_neon, false, "....g.m.T.F.a.m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_glass_strip_pulse" -> WidgetLayout(R.layout.w_clock_glass_strip_pulse, false, "....g.m.T.F.a.m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_glass_strip_thin" -> WidgetLayout(R.layout.w_clock_glass_strip_thin, false, "....g.m.F.a.m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date))
        "clock_glass_narrow_neon" -> WidgetLayout(R.layout.w_clock_glass_narrow_neon, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_narrow_pulse" -> WidgetLayout(R.layout.w_clock_glass_narrow_pulse, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_narrow_thin" -> WidgetLayout(R.layout.w_clock_glass_narrow_thin, false, "....g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_column_neon" -> WidgetLayout(R.layout.w_clock_glass_column_neon, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_column_pulse" -> WidgetLayout(R.layout.w_clock_glass_column_pulse, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_column_thin" -> WidgetLayout(R.layout.w_clock_glass_column_thin, false, "....g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_m_neon" -> WidgetLayout(R.layout.w_clock_glass_m_neon, false, "....g..LA.s.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_glass_m_pulse" -> WidgetLayout(R.layout.w_clock_glass_m_pulse, false, "....g..LA.s.mlT.T.T.sl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.s_date_al))
        "clock_glass_m_thin" -> WidgetLayout(R.layout.w_clock_glass_m_thin, false, "....g..LA.s.mlsl", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.s_date_al))
        "clock_glass_tall_neon" -> WidgetLayout(R.layout.w_clock_glass_tall_neon, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_tall_pulse" -> WidgetLayout(R.layout.w_clock_glass_tall_pulse, false, "....g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_tall_thin" -> WidgetLayout(R.layout.w_clock_glass_tall_thin, false, "....g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_wide_neon" -> WidgetLayout(R.layout.w_clock_glass_wide_neon, false, "....g..LA.s.mlT.T.T.F.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_wide_pulse" -> WidgetLayout(R.layout.w_clock_glass_wide_pulse, false, "....g..LA.s.mlT.T.T.F.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_wide_thin" -> WidgetLayout(R.layout.w_clock_glass_wide_thin, false, "....g..LA.s.mlF.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.if_vline, R.id.m_date, R.id.s_month, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_l_neon" -> WidgetLayout(R.layout.w_clock_glass_l_neon, false, "....g..LA.s.mlT.T.T.mlF...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_l_pulse" -> WidgetLayout(R.layout.w_clock_glass_l_pulse, false, "....g..LA.s.mlT.T.T.mlF...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_glass_l_thin" -> WidgetLayout(R.layout.w_clock_glass_l_thin, false, "....g..LA.s.mlmlF...S.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_al, R.id.ia_dot, R.id.s_weekday, R.id.m_time_al, R.id.m_date_al, R.id.if_line, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        else -> null
    }

    private fun clock_poster(key: String): WidgetLayout? = when (key) {
        "clock_poster_s_neon" -> WidgetLayout(R.layout.w_clock_poster_s_neon, false, "..b..LmlT.T.T.alT.T.T.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e))
        "clock_poster_s_pulse" -> WidgetLayout(R.layout.w_clock_poster_s_pulse, false, "..b..LmlT.T.T.alT.T.T.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e))
        "clock_poster_s_thin" -> WidgetLayout(R.layout.w_clock_poster_s_thin, false, "..b..Lmlal", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.a_minutes_al))
        "clock_poster_bar_neon" -> WidgetLayout(R.layout.w_clock_poster_bar_neon, false, "..b.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_poster_bar_pulse" -> WidgetLayout(R.layout.w_clock_poster_bar_pulse, false, "..b.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_poster_bar_thin" -> WidgetLayout(R.layout.w_clock_poster_bar_thin, false, "..b.m.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.s_date))
        "clock_poster_strip_neon" -> WidgetLayout(R.layout.w_clock_poster_strip_neon, false, "..b.m.T.a.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tis_m_time, R.id.a_weekday, R.id.m_date))
        "clock_poster_strip_pulse" -> WidgetLayout(R.layout.w_clock_poster_strip_pulse, false, "..b.m.T.a.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tis_m_time, R.id.a_weekday, R.id.m_date))
        "clock_poster_strip_thin" -> WidgetLayout(R.layout.w_clock_poster_strip_thin, false, "..b.m.a.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.a_weekday, R.id.m_date))
        "clock_poster_narrow_neon" -> WidgetLayout(R.layout.w_clock_poster_narrow_neon, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_narrow_pulse" -> WidgetLayout(R.layout.w_clock_poster_narrow_pulse, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_narrow_thin" -> WidgetLayout(R.layout.w_clock_poster_narrow_thin, false, "..b...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_column_neon" -> WidgetLayout(R.layout.w_clock_poster_column_neon, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_column_pulse" -> WidgetLayout(R.layout.w_clock_poster_column_pulse, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_column_thin" -> WidgetLayout(R.layout.w_clock_poster_column_thin, false, "..b...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_m_neon" -> WidgetLayout(R.layout.w_clock_poster_m_neon, false, "..b..LmlT.T.T.alT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e, R.id.s_date_al))
        "clock_poster_m_pulse" -> WidgetLayout(R.layout.w_clock_poster_m_pulse, false, "..b..LmlT.T.T.alT.T.T.sl", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e, R.id.s_date_al))
        "clock_poster_m_thin" -> WidgetLayout(R.layout.w_clock_poster_m_thin, false, "..b..Lmlalsl", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.a_minutes_al, R.id.s_date_al))
        "clock_poster_tall_neon" -> WidgetLayout(R.layout.w_clock_poster_tall_neon, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_tall_pulse" -> WidgetLayout(R.layout.w_clock_poster_tall_pulse, false, "..b...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_tall_thin" -> WidgetLayout(R.layout.w_clock_poster_tall_thin, false, "..b...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_wide_neon" -> WidgetLayout(R.layout.w_clock_poster_wide_neon, false, "..b.m.T.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tis_m_time, R.id.a_ampm, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_wide_pulse" -> WidgetLayout(R.layout.w_clock_poster_wide_pulse, false, "..b.m.T.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.tis_m_time, R.id.a_ampm, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_wide_thin" -> WidgetLayout(R.layout.w_clock_poster_wide_thin, false, "..b.m.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_time, R.id.a_ampm, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_l_neon" -> WidgetLayout(R.layout.w_clock_poster_l_neon, false, "..b..LmlT.T.T.alT.T.T.ml..S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e, R.id.m_date_al, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_l_pulse" -> WidgetLayout(R.layout.w_clock_poster_l_pulse, false, "..b..LmlT.T.T.alT.T.T.ml..S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.tih_m_hours_al_s, R.id.tih_m_hours_al_c, R.id.tih_m_hours_al_e, R.id.a_minutes_al, R.id.tim_a_minutes_al_s, R.id.tim_a_minutes_al_c, R.id.tim_a_minutes_al_e, R.id.m_date_al, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_poster_l_thin" -> WidgetLayout(R.layout.w_clock_poster_l_thin, false, "..b..Lmlalml..S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_al, R.id.m_hours_al, R.id.a_minutes_al, R.id.m_date_al, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        else -> null
    }

    private fun clock_neon(key: String): WidgetLayout? = when (key) {
        "clock_neon_s_neon" -> WidgetLayout(R.layout.w_clock_neon_s_neon, false, "..b.x.m.T.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time))
        "clock_neon_s_pulse" -> WidgetLayout(R.layout.w_clock_neon_s_pulse, false, "..b.x.m.T.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time))
        "clock_neon_s_thin" -> WidgetLayout(R.layout.w_clock_neon_s_thin, false, "..b.x.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time))
        "clock_neon_bar_neon" -> WidgetLayout(R.layout.w_clock_neon_bar_neon, false, "..b.x.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_neon_bar_pulse" -> WidgetLayout(R.layout.w_clock_neon_bar_pulse, false, "..b.x.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_neon_bar_thin" -> WidgetLayout(R.layout.w_clock_neon_bar_thin, false, "..b.x.m.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.s_date))
        "clock_neon_strip_neon" -> WidgetLayout(R.layout.w_clock_neon_strip_neon, false, "..b.x.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.a_date))
        "clock_neon_strip_pulse" -> WidgetLayout(R.layout.w_clock_neon_strip_pulse, false, "..b.x.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.a_date))
        "clock_neon_strip_thin" -> WidgetLayout(R.layout.w_clock_neon_strip_thin, false, "..b.x.m.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.a_date))
        "clock_neon_narrow_neon" -> WidgetLayout(R.layout.w_clock_neon_narrow_neon, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_narrow_pulse" -> WidgetLayout(R.layout.w_clock_neon_narrow_pulse, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_narrow_thin" -> WidgetLayout(R.layout.w_clock_neon_narrow_thin, false, "..b.x...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_column_neon" -> WidgetLayout(R.layout.w_clock_neon_column_neon, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_column_pulse" -> WidgetLayout(R.layout.w_clock_neon_column_pulse, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_column_thin" -> WidgetLayout(R.layout.w_clock_neon_column_thin, false, "..b.x...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_m_neon" -> WidgetLayout(R.layout.w_clock_neon_m_neon, false, "..b.x.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.a_date))
        "clock_neon_m_pulse" -> WidgetLayout(R.layout.w_clock_neon_m_pulse, false, "..b.x.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.tit_m_time, R.id.a_date))
        "clock_neon_m_thin" -> WidgetLayout(R.layout.w_clock_neon_m_thin, false, "..b.x.m.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_time, R.id.a_date))
        "clock_neon_tall_neon" -> WidgetLayout(R.layout.w_clock_neon_tall_neon, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_tall_pulse" -> WidgetLayout(R.layout.w_clock_neon_tall_pulse, false, "..b.x...a.m.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_tall_thin" -> WidgetLayout(R.layout.w_clock_neon_tall_thin, false, "..b.x...a.m.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_neon_wide_neon" -> WidgetLayout(R.layout.w_clock_neon_wide_neon, false, "..b.x.a...A.a.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_neon_wide_pulse" -> WidgetLayout(R.layout.w_clock_neon_wide_pulse, false, "..b.x.a...A.a.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_neon_wide_thin" -> WidgetLayout(R.layout.w_clock_neon_wide_thin, false, "..b.x.a...A.a.m.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm, R.id.m_time, R.id.s_date))
        "clock_neon_l_neon" -> WidgetLayout(R.layout.w_clock_neon_l_neon, false, "..b.x.a.x.m.T.s...A.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.fx_g2, R.id.m_time, R.id.tit_m_time, R.id.s_date, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm))
        "clock_neon_l_pulse" -> WidgetLayout(R.layout.w_clock_neon_l_pulse, false, "..b.x.a.x.m.T.s...A.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.fx_g2, R.id.m_time, R.id.tit_m_time, R.id.s_date, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm))
        "clock_neon_l_thin" -> WidgetLayout(R.layout.w_clock_neon_l_thin, false, "..b.x.a.x.m.s...A.a.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.fx_g2, R.id.m_time, R.id.s_date, R.id.row_alarm, R.id.ia_alarm, R.id.a_alarm))
        else -> null
    }

    private fun clock_paper(key: String): WidgetLayout? = when (key) {
        "clock_paper_s_neon" -> WidgetLayout(R.layout.w_clock_paper_s_neon, false, "..g.mlT.T.T.al", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.a_date_al))
        "clock_paper_s_pulse" -> WidgetLayout(R.layout.w_clock_paper_s_pulse, false, "..g.mlT.T.T.al", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.a_date_al))
        "clock_paper_s_thin" -> WidgetLayout(R.layout.w_clock_paper_s_thin, false, "..g.mlal", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.a_date_al))
        "clock_paper_bar_neon" -> WidgetLayout(R.layout.w_clock_paper_bar_neon, false, "..g.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_paper_bar_pulse" -> WidgetLayout(R.layout.w_clock_paper_bar_pulse, false, "..g.m.T.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.s_date))
        "clock_paper_bar_thin" -> WidgetLayout(R.layout.w_clock_paper_bar_thin, false, "..g.m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.s_date))
        "clock_paper_strip_neon" -> WidgetLayout(R.layout.w_clock_paper_strip_neon, false, "..g.m.T.F.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_date))
        "clock_paper_strip_pulse" -> WidgetLayout(R.layout.w_clock_paper_strip_pulse, false, "..g.m.T.F.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_date))
        "clock_paper_strip_thin" -> WidgetLayout(R.layout.w_clock_paper_strip_thin, false, "..g.m.F.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.if_vline, R.id.a_date))
        "clock_paper_narrow_neon" -> WidgetLayout(R.layout.w_clock_paper_narrow_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_narrow_pulse" -> WidgetLayout(R.layout.w_clock_paper_narrow_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_narrow_thin" -> WidgetLayout(R.layout.w_clock_paper_narrow_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_column_neon" -> WidgetLayout(R.layout.w_clock_paper_column_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_column_pulse" -> WidgetLayout(R.layout.w_clock_paper_column_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_column_thin" -> WidgetLayout(R.layout.w_clock_paper_column_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_m_neon" -> WidgetLayout(R.layout.w_clock_paper_m_neon, false, "..g.mlT.T.T.F.al", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_line, R.id.a_date_al))
        "clock_paper_m_pulse" -> WidgetLayout(R.layout.w_clock_paper_m_pulse, false, "..g.mlT.T.T.F.al", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_line, R.id.a_date_al))
        "clock_paper_m_thin" -> WidgetLayout(R.layout.w_clock_paper_m_thin, false, "..g.mlF.al", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.if_line, R.id.a_date_al))
        "clock_paper_tall_neon" -> WidgetLayout(R.layout.w_clock_paper_tall_neon, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_tall_pulse" -> WidgetLayout(R.layout.w_clock_paper_tall_pulse, false, "..g...a.m.T.m.T.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.tih_m_hours, R.id.m_minutes, R.id.tim_m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_tall_thin" -> WidgetLayout(R.layout.w_clock_paper_tall_thin, false, "..g...a.m.m.F.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_hours, R.id.m_minutes, R.id.if_line, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_wide_neon" -> WidgetLayout(R.layout.w_clock_paper_wide_neon, false, "..g.m.T.F.a.m...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_wide_pulse" -> WidgetLayout(R.layout.w_clock_paper_wide_pulse, false, "..g.m.T.F.a.m...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.tit_m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_wide_thin" -> WidgetLayout(R.layout.w_clock_paper_wide_thin, false, "..g.m.F.a.m...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time, R.id.if_vline, R.id.a_weekday, R.id.m_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_l_neon" -> WidgetLayout(R.layout.w_clock_paper_l_neon, false, "..g.mlT.T.T.F.a...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_line, R.id.a_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_l_pulse" -> WidgetLayout(R.layout.w_clock_paper_l_pulse, false, "..g.mlT.T.T.F.a...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.tit_m_time_al_s, R.id.tit_m_time_al_c, R.id.tit_m_time_al_e, R.id.if_line, R.id.a_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_paper_l_thin" -> WidgetLayout(R.layout.w_clock_paper_l_thin, false, "..g.mlF.a...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_time_al, R.id.if_line, R.id.a_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        else -> null
    }

    private fun clock_board(key: String): WidgetLayout? = when (key) {
        "clock_board_s_neon" -> WidgetLayout(R.layout.w_clock_board_s_neon, false, "..g.T.m.T.T.m.T.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes))
        "clock_board_s_pulse" -> WidgetLayout(R.layout.w_clock_board_s_pulse, false, "..g.T.m.T.T.m.T.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes))
        "clock_board_s_thin" -> WidgetLayout(R.layout.w_clock_board_s_thin, false, "..g.T.m.T.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes))
        "clock_board_bar_neon" -> WidgetLayout(R.layout.w_clock_board_bar_neon, false, "..g.T.m.T.T.m.T.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes))
        "clock_board_bar_pulse" -> WidgetLayout(R.layout.w_clock_board_bar_pulse, false, "..g.T.m.T.T.m.T.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes))
        "clock_board_bar_thin" -> WidgetLayout(R.layout.w_clock_board_bar_thin, false, "..g.T.m.T.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes))
        "clock_board_strip_neon" -> WidgetLayout(R.layout.w_clock_board_strip_neon, false, "..g.T.m.T.T.m.T.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_weekday, R.id.s_date))
        "clock_board_strip_pulse" -> WidgetLayout(R.layout.w_clock_board_strip_pulse, false, "..g.T.m.T.T.m.T.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_weekday, R.id.s_date))
        "clock_board_strip_thin" -> WidgetLayout(R.layout.w_clock_board_strip_thin, false, "..g.T.m.T.m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.a_weekday, R.id.s_date))
        "clock_board_narrow_neon" -> WidgetLayout(R.layout.w_clock_board_narrow_neon, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_narrow_pulse" -> WidgetLayout(R.layout.w_clock_board_narrow_pulse, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_narrow_thin" -> WidgetLayout(R.layout.w_clock_board_narrow_thin, false, "..g...a.T.m.T.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_column_neon" -> WidgetLayout(R.layout.w_clock_board_column_neon, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_column_pulse" -> WidgetLayout(R.layout.w_clock_board_column_pulse, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_column_thin" -> WidgetLayout(R.layout.w_clock_board_column_thin, false, "..g...a.T.m.T.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_m_neon" -> WidgetLayout(R.layout.w_clock_board_m_neon, false, "..g.T.m.T.T.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_date))
        "clock_board_m_pulse" -> WidgetLayout(R.layout.w_clock_board_m_pulse, false, "..g.T.m.T.T.m.T.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_date))
        "clock_board_m_thin" -> WidgetLayout(R.layout.w_clock_board_m_thin, false, "..g.T.m.T.m.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.a_date))
        "clock_board_tall_neon" -> WidgetLayout(R.layout.w_clock_board_tall_neon, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_tall_pulse" -> WidgetLayout(R.layout.w_clock_board_tall_pulse, false, "..g...a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_tall_thin" -> WidgetLayout(R.layout.w_clock_board_tall_thin, false, "..g...a.T.m.T.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_wide_neon" -> WidgetLayout(R.layout.w_clock_board_wide_neon, false, "..g.T.m.T.T.m.T.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_weekday, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_wide_pulse" -> WidgetLayout(R.layout.w_clock_board_wide_pulse, false, "..g.T.m.T.T.m.T.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.a_weekday, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_wide_thin" -> WidgetLayout(R.layout.w_clock_board_wide_thin, false, "..g.T.m.T.m.a.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.a_weekday, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_l_neon" -> WidgetLayout(R.layout.w_clock_board_l_neon, false, "..g.a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_l_pulse" -> WidgetLayout(R.layout.w_clock_board_l_pulse, false, "..g.a.T.m.T.T.m.T.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tih_m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.tim_m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        "clock_board_l_thin" -> WidgetLayout(R.layout.w_clock_board_l_thin, false, "..g.a.T.m.T.m.s...S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.tile_hours, R.id.m_hours, R.id.tile_minutes, R.id.m_minutes, R.id.s_date, R.id.row_alarm, R.id.is_alarm, R.id.s_alarm))
        else -> null
    }

    private fun cal(key: String): WidgetLayout? = when (key) {
        "cal_mint_s" -> WidgetLayout(R.layout.w_cal_mint_s, false, "..g.alml", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday_al, R.id.m_day_al))
        "cal_mint_bar" -> WidgetLayout(R.layout.w_cal_mint_bar, false, "..g.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_mint_strip" -> WidgetLayout(R.layout.w_cal_mint_strip, false, "..g.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_mint_narrow" -> WidgetLayout(R.layout.w_cal_mint_narrow, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_mint_column" -> WidgetLayout(R.layout.w_cal_mint_column, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_mint_m" -> WidgetLayout(R.layout.w_cal_mint_m, false, "..g.a.m...s.F.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.m_ev0_title))
        "cal_mint_tall" -> WidgetLayout(R.layout.w_cal_mint_tall, false, "..g...a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_mint_wide" -> WidgetLayout(R.layout.w_cal_mint_wide, false, "..g.a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_mint_l" -> WidgetLayout(R.layout.w_cal_mint_l, false, "..g.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        "cal_glass_s" -> WidgetLayout(R.layout.w_cal_glass_s, false, "..g.alml", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday_al, R.id.m_day_al))
        "cal_glass_bar" -> WidgetLayout(R.layout.w_cal_glass_bar, false, "..g.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_glass_strip" -> WidgetLayout(R.layout.w_cal_glass_strip, false, "..g.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_glass_narrow" -> WidgetLayout(R.layout.w_cal_glass_narrow, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_glass_column" -> WidgetLayout(R.layout.w_cal_glass_column, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_glass_m" -> WidgetLayout(R.layout.w_cal_glass_m, false, "..g.a.m...s.F.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.m_ev0_title))
        "cal_glass_tall" -> WidgetLayout(R.layout.w_cal_glass_tall, false, "..g...a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_glass_wide" -> WidgetLayout(R.layout.w_cal_glass_wide, false, "..g.a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_glass_l" -> WidgetLayout(R.layout.w_cal_glass_l, false, "..g.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        "cal_poster_s" -> WidgetLayout(R.layout.w_cal_poster_s, false, "..b.alml", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_weekday_al, R.id.m_day_al))
        "cal_poster_bar" -> WidgetLayout(R.layout.w_cal_poster_bar, false, "..b.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_poster_strip" -> WidgetLayout(R.layout.w_cal_poster_strip, false, "..b.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_poster_narrow" -> WidgetLayout(R.layout.w_cal_poster_narrow, false, "..b...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_poster_column" -> WidgetLayout(R.layout.w_cal_poster_column, false, "..b...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_poster_m" -> WidgetLayout(R.layout.w_cal_poster_m, false, "..b.a.m...s.F.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.m_ev0_title))
        "cal_poster_tall" -> WidgetLayout(R.layout.w_cal_poster_tall, false, "..b...a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_poster_wide" -> WidgetLayout(R.layout.w_cal_poster_wide, false, "..b.a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_poster_l" -> WidgetLayout(R.layout.w_cal_poster_l, false, "..b.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        "cal_neon_s" -> WidgetLayout(R.layout.w_cal_neon_s, false, "..b.x.a.m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day))
        "cal_neon_bar" -> WidgetLayout(R.layout.w_cal_neon_bar, false, "..b.x.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_neon_strip" -> WidgetLayout(R.layout.w_cal_neon_strip, false, "..b.x.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_neon_narrow" -> WidgetLayout(R.layout.w_cal_neon_narrow, false, "..b.x...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_neon_column" -> WidgetLayout(R.layout.w_cal_neon_column, false, "..b.x...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_neon_m" -> WidgetLayout(R.layout.w_cal_neon_m, false, "..b.x.x.a.m...s.m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.fx_g2, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.m_ev0_title))
        "cal_neon_tall" -> WidgetLayout(R.layout.w_cal_neon_tall, false, "..b.x...a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_neon_wide" -> WidgetLayout(R.layout.w_cal_neon_wide, false, "..b.x.a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_neon_l" -> WidgetLayout(R.layout.w_cal_neon_l, false, "..b.x.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        "cal_paper_s" -> WidgetLayout(R.layout.w_cal_paper_s, false, "..g.alml", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday_al, R.id.m_day_al))
        "cal_paper_bar" -> WidgetLayout(R.layout.w_cal_paper_bar, false, "..g.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_paper_strip" -> WidgetLayout(R.layout.w_cal_paper_strip, false, "..g.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_paper_narrow" -> WidgetLayout(R.layout.w_cal_paper_narrow, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_paper_column" -> WidgetLayout(R.layout.w_cal_paper_column, false, "..g...a.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_paper_m" -> WidgetLayout(R.layout.w_cal_paper_m, false, "..g.a.m...s.F.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.m_ev0_title))
        "cal_paper_tall" -> WidgetLayout(R.layout.w_cal_paper_tall, false, "..g...a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_paper_wide" -> WidgetLayout(R.layout.w_cal_paper_wide, false, "..g.a.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_paper_l" -> WidgetLayout(R.layout.w_cal_paper_l, false, "..g.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        "cal_board_s" -> WidgetLayout(R.layout.w_cal_board_s, false, "..g.alT.ml", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday_al, R.id.tile_day, R.id.m_day_al))
        "cal_board_bar" -> WidgetLayout(R.layout.w_cal_board_bar, false, "..g.T.m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.s_month))
        "cal_board_strip" -> WidgetLayout(R.layout.w_cal_board_strip, false, "..g.T.m...a.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.a_weekday, R.id.m_ev0_title))
        "cal_board_narrow" -> WidgetLayout(R.layout.w_cal_board_narrow, false, "..g...a.T.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_board_column" -> WidgetLayout(R.layout.w_cal_board_column, false, "..g...a.T.m...s.F.....s.....s.....s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.s_ev2_time))
        "cal_board_m" -> WidgetLayout(R.layout.w_cal_board_m, false, "..g.a.T.m...s.F.m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.m_ev0_title))
        "cal_board_tall" -> WidgetLayout(R.layout.w_cal_board_tall, false, "..g...a.T.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.a_weekday, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_board_wide" -> WidgetLayout(R.layout.w_cal_board_wide, false, "..g.a.T.m...s.F.....m.s.....m.s.....m.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_weekday, R.id.tile_day, R.id.m_day, R.id.tn_m_day, R.id.s_month, R.id.if_vline, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.s_ev0_time, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev1_time, R.id.row_ev2, R.id.ed_2, R.id.m_ev2_title, R.id.s_ev2_time, R.id.s_ev_empty))
        "cal_board_l" -> WidgetLayout(R.layout.w_cal_board_l, false, "..g.a.s.s.s.s.s.s.s...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m...m.F.....m.....m.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_month, R.id.s_wd0, R.id.s_wd1, R.id.s_wd2, R.id.s_wd3, R.id.s_wd4, R.id.s_wd5, R.id.s_wd6, R.id.tb_0, R.id.m_cd0, R.id.tb_1, R.id.m_cd1, R.id.tb_2, R.id.m_cd2, R.id.tb_3, R.id.m_cd3, R.id.tb_4, R.id.m_cd4, R.id.tb_5, R.id.m_cd5, R.id.tb_6, R.id.m_cd6, R.id.tb_7, R.id.m_cd7, R.id.tb_8, R.id.m_cd8, R.id.tb_9, R.id.m_cd9, R.id.tb_10, R.id.m_cd10, R.id.tb_11, R.id.m_cd11, R.id.tb_12, R.id.m_cd12, R.id.tb_13, R.id.m_cd13, R.id.tb_14, R.id.m_cd14, R.id.tb_15, R.id.m_cd15, R.id.tb_16, R.id.m_cd16, R.id.tb_17, R.id.m_cd17, R.id.tb_18, R.id.m_cd18, R.id.tb_19, R.id.m_cd19, R.id.tb_20, R.id.m_cd20, R.id.tb_21, R.id.m_cd21, R.id.tb_22, R.id.m_cd22, R.id.tb_23, R.id.m_cd23, R.id.tb_24, R.id.m_cd24, R.id.tb_25, R.id.m_cd25, R.id.tb_26, R.id.m_cd26, R.id.tb_27, R.id.m_cd27, R.id.tb_28, R.id.m_cd28, R.id.tb_29, R.id.m_cd29, R.id.tb_30, R.id.m_cd30, R.id.tb_31, R.id.m_cd31, R.id.tb_32, R.id.m_cd32, R.id.tb_33, R.id.m_cd33, R.id.tb_34, R.id.m_cd34, R.id.tb_35, R.id.m_cd35, R.id.tb_36, R.id.m_cd36, R.id.tb_37, R.id.m_cd37, R.id.tb_38, R.id.m_cd38, R.id.tb_39, R.id.m_cd39, R.id.tb_40, R.id.m_cd40, R.id.tb_41, R.id.m_cd41, R.id.if_line, R.id.row_ev0, R.id.ed_0, R.id.m_ev0_title, R.id.row_ev1, R.id.ed_1, R.id.m_ev1_title, R.id.s_ev_empty))
        else -> null
    }

    private fun wx(key: String): WidgetLayout? = when (key) {
        "wx_mint_s" -> WidgetLayout(R.layout.w_wx_mint_s, false, "..g...m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_mint_bar" -> WidgetLayout(R.layout.w_wx_mint_bar, false, "..g...m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_mint_strip" -> WidgetLayout(R.layout.w_wx_mint_strip, false, "..g...m...m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_mint_narrow" -> WidgetLayout(R.layout.w_wx_mint_narrow, false, "..g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_mint_column" -> WidgetLayout(R.layout.w_wx_mint_column, false, "..g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_mint_m" -> WidgetLayout(R.layout.w_wx_mint_m, false, "..g...m...m.a.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc))
        "wx_mint_tall" -> WidgetLayout(R.layout.w_wx_mint_tall, false, "..g.....m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_mint_wide" -> WidgetLayout(R.layout.w_wx_mint_wide, false, "..g...m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_mint_l" -> WidgetLayout(R.layout.w_wx_mint_l, false, "..g.m.a...m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        "wx_glass_s" -> WidgetLayout(R.layout.w_wx_glass_s, false, "....g...m...", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_glass_bar" -> WidgetLayout(R.layout.w_wx_glass_bar, false, "....g...m...", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_glass_strip" -> WidgetLayout(R.layout.w_wx_glass_strip, false, "....g...m...m.a.s.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_glass_narrow" -> WidgetLayout(R.layout.w_wx_glass_narrow, false, "....g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_glass_column" -> WidgetLayout(R.layout.w_wx_glass_column, false, "....g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_glass_m" -> WidgetLayout(R.layout.w_wx_glass_m, false, "....g...m...m.a.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc))
        "wx_glass_tall" -> WidgetLayout(R.layout.w_wx_glass_tall, false, "....g.....m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_glass_wide" -> WidgetLayout(R.layout.w_wx_glass_wide, false, "....g...m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_glass_l" -> WidgetLayout(R.layout.w_wx_glass_l, false, "....g.m.a...m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.sc_sky28, R.id.bg_g, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        "wx_poster_s" -> WidgetLayout(R.layout.w_wx_poster_s, false, "..b...m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_poster_bar" -> WidgetLayout(R.layout.w_wx_poster_bar, false, "..b...m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_poster_strip" -> WidgetLayout(R.layout.w_wx_poster_strip, false, "..b...m...m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_poster_narrow" -> WidgetLayout(R.layout.w_wx_poster_narrow, false, "..b.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_poster_column" -> WidgetLayout(R.layout.w_wx_poster_column, false, "..b.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_poster_m" -> WidgetLayout(R.layout.w_wx_poster_m, false, "..b.a...m...s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_city, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_desc))
        "wx_poster_tall" -> WidgetLayout(R.layout.w_wx_poster_tall, false, "..b.....m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_poster_wide" -> WidgetLayout(R.layout.w_wx_poster_wide, false, "..b...m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_poster_l" -> WidgetLayout(R.layout.w_wx_poster_l, false, "..b.m.a...m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        "wx_neon_s" -> WidgetLayout(R.layout.w_wx_neon_s, false, "..b.x...m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_neon_bar" -> WidgetLayout(R.layout.w_wx_neon_bar, false, "..b.x...m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_neon_strip" -> WidgetLayout(R.layout.w_wx_neon_strip, false, "..b.x...m...m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_neon_narrow" -> WidgetLayout(R.layout.w_wx_neon_narrow, false, "..b.x.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_neon_column" -> WidgetLayout(R.layout.w_wx_neon_column, false, "..b.x.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_neon_m" -> WidgetLayout(R.layout.w_wx_neon_m, false, "..b.x...m...a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.a_city, R.id.s_desc))
        "wx_neon_tall" -> WidgetLayout(R.layout.w_wx_neon_tall, false, "..b.x.....m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_neon_wide" -> WidgetLayout(R.layout.w_wx_neon_wide, false, "..b.x...m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_neon_l" -> WidgetLayout(R.layout.w_wx_neon_l, false, "..b.x.m.a...m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        "wx_paper_s" -> WidgetLayout(R.layout.w_wx_paper_s, false, "..g...m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_paper_bar" -> WidgetLayout(R.layout.w_wx_paper_bar, false, "..g...m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp))
        "wx_paper_strip" -> WidgetLayout(R.layout.w_wx_paper_strip, false, "..g...m...m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_paper_narrow" -> WidgetLayout(R.layout.w_wx_paper_narrow, false, "..g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_paper_column" -> WidgetLayout(R.layout.w_wx_paper_column, false, "..g.....m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_paper_m" -> WidgetLayout(R.layout.w_wx_paper_m, false, "..g.m...F.a...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_temp, R.id.tn_m_temp, R.id.if_line, R.id.a_city, R.id.wx_now))
        "wx_paper_tall" -> WidgetLayout(R.layout.w_wx_paper_tall, false, "..g.....m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_paper_wide" -> WidgetLayout(R.layout.w_wx_paper_wide, false, "..g...m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_paper_l" -> WidgetLayout(R.layout.w_wx_paper_l, false, "..g.m.a...m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        "wx_board_s" -> WidgetLayout(R.layout.w_wx_board_s, false, "..g...T.m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp))
        "wx_board_bar" -> WidgetLayout(R.layout.w_wx_board_bar, false, "..g...T.m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp))
        "wx_board_strip" -> WidgetLayout(R.layout.w_wx_board_strip, false, "..g...T.m...m.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range))
        "wx_board_narrow" -> WidgetLayout(R.layout.w_wx_board_narrow, false, "..g.....T.m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_board_column" -> WidgetLayout(R.layout.w_wx_board_column, false, "..g.....T.m...s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_board_m" -> WidgetLayout(R.layout.w_wx_board_m, false, "..g.a...T.m...s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_city, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.s_desc))
        "wx_board_tall" -> WidgetLayout(R.layout.w_wx_board_tall, false, "..g.....T.m...m.a.s.F...s...m...s...m...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.a_desc, R.id.s_range, R.id.if_line, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.cell_h5, R.id.s_h5_time, R.id.wx_h5, R.id.m_h5_temp))
        "wx_board_wide" -> WidgetLayout(R.layout.w_wx_board_wide, false, "..g...T.m...m.s.F...s...m...s...m...s...m...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.m_city, R.id.s_range, R.id.if_vline, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp))
        "wx_board_l" -> WidgetLayout(R.layout.w_wx_board_l, false, "..g.m.a...T.m.....s...m...s...m...s...m...s...m...s...m.F...s...s...m...s...s...m...s...s...m...s...s...m...s...s...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_city, R.id.a_desc, R.id.wx_now, R.id.tile_temp, R.id.m_temp, R.id.tn_m_temp, R.id.cell_h0, R.id.s_h0_time, R.id.wx_h0, R.id.m_h0_temp, R.id.cell_h1, R.id.s_h1_time, R.id.wx_h1, R.id.m_h1_temp, R.id.cell_h2, R.id.s_h2_time, R.id.wx_h2, R.id.m_h2_temp, R.id.cell_h3, R.id.s_h3_time, R.id.wx_h3, R.id.m_h3_temp, R.id.cell_h4, R.id.s_h4_time, R.id.wx_h4, R.id.m_h4_temp, R.id.if_line, R.id.cell_d0, R.id.s_d0_day, R.id.wx_d0, R.id.s_d0_min, R.id.rb_d0, R.id.m_d0_max, R.id.cell_d1, R.id.s_d1_day, R.id.wx_d1, R.id.s_d1_min, R.id.rb_d1, R.id.m_d1_max, R.id.cell_d2, R.id.s_d2_day, R.id.wx_d2, R.id.s_d2_min, R.id.rb_d2, R.id.m_d2_max, R.id.cell_d3, R.id.s_d3_day, R.id.wx_d3, R.id.s_d3_min, R.id.rb_d3, R.id.m_d3_max, R.id.cell_d4, R.id.s_d4_day, R.id.wx_d4, R.id.s_d4_min, R.id.rb_d4, R.id.m_d4_max))
        else -> null
    }

    private fun bat(key: String): WidgetLayout? = when (key) {
        "bat_mint_s" -> WidgetLayout(R.layout.w_bat_mint_s, false, "..g.p.m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct))
        "bat_mint_bar" -> WidgetLayout(R.layout.w_bat_mint_bar, false, "..g.A.m...p.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_mint_strip" -> WidgetLayout(R.layout.w_bat_mint_strip, false, "..g.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_mint_narrow" -> WidgetLayout(R.layout.w_bat_mint_narrow, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_mint_column" -> WidgetLayout(R.layout.w_bat_mint_column, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_mint_m" -> WidgetLayout(R.layout.w_bat_mint_m, false, "..g.p.m...A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_mint_tall" -> WidgetLayout(R.layout.w_bat_mint_tall, false, "..g...m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_mint_wide" -> WidgetLayout(R.layout.w_bat_mint_wide, false, "..g.p.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_mint_l" -> WidgetLayout(R.layout.w_bat_mint_l, false, "..g.a.p.m...M.m.s.F.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_device, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.if_line, R.id.s_temp, R.id.s_health))
        "bat_glass_s" -> WidgetLayout(R.layout.w_bat_glass_s, false, "..g.p.m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct))
        "bat_glass_bar" -> WidgetLayout(R.layout.w_bat_glass_bar, false, "..g.A.m...p.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_glass_strip" -> WidgetLayout(R.layout.w_bat_glass_strip, false, "..g.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_glass_narrow" -> WidgetLayout(R.layout.w_bat_glass_narrow, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_glass_column" -> WidgetLayout(R.layout.w_bat_glass_column, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_glass_m" -> WidgetLayout(R.layout.w_bat_glass_m, false, "..g.p.m...A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_glass_tall" -> WidgetLayout(R.layout.w_bat_glass_tall, false, "..g...m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_glass_wide" -> WidgetLayout(R.layout.w_bat_glass_wide, false, "..g.p.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_glass_l" -> WidgetLayout(R.layout.w_bat_glass_l, false, "..g.a.p.m...M.m.s.F.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_device, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.if_line, R.id.s_temp, R.id.s_health))
        "bat_poster_s" -> WidgetLayout(R.layout.w_bat_poster_s, false, "..b.m...p.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_poster_bar" -> WidgetLayout(R.layout.w_bat_poster_bar, false, "..b.A.m...p.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_poster_strip" -> WidgetLayout(R.layout.w_bat_poster_strip, false, "..b.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_poster_narrow" -> WidgetLayout(R.layout.w_bat_poster_narrow, false, "..b...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_poster_column" -> WidgetLayout(R.layout.w_bat_poster_column, false, "..b...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_poster_m" -> WidgetLayout(R.layout.w_bat_poster_m, false, "..b.m...p.A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_poster_tall" -> WidgetLayout(R.layout.w_bat_poster_tall, false, "..b...m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_poster_wide" -> WidgetLayout(R.layout.w_bat_poster_wide, false, "..b.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_poster_l" -> WidgetLayout(R.layout.w_bat_poster_l, false, "..b.a.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.a_device, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_neon_s" -> WidgetLayout(R.layout.w_bat_neon_s, false, "..b.p.m...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct))
        "bat_neon_bar" -> WidgetLayout(R.layout.w_bat_neon_bar, false, "..b.x.A.m...p.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_neon_strip" -> WidgetLayout(R.layout.w_bat_neon_strip, false, "..b.x.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_neon_narrow" -> WidgetLayout(R.layout.w_bat_neon_narrow, false, "..b.x...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_neon_column" -> WidgetLayout(R.layout.w_bat_neon_column, false, "..b.x...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_neon_m" -> WidgetLayout(R.layout.w_bat_neon_m, false, "..b.x.p.m...A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_neon_tall" -> WidgetLayout(R.layout.w_bat_neon_tall, false, "..b.x...m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_neon_wide" -> WidgetLayout(R.layout.w_bat_neon_wide, false, "..b.x.p.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_neon_l" -> WidgetLayout(R.layout.w_bat_neon_l, false, "..b.x.a.p.m...M.m.s.F.s.s.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.a_device, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.if_line, R.id.s_temp, R.id.s_health))
        "bat_paper_s" -> WidgetLayout(R.layout.w_bat_paper_s, false, "..g.p.m...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct))
        "bat_paper_bar" -> WidgetLayout(R.layout.w_bat_paper_bar, false, "..g.A.m...p.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_paper_strip" -> WidgetLayout(R.layout.w_bat_paper_strip, false, "..g.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_paper_narrow" -> WidgetLayout(R.layout.w_bat_paper_narrow, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_paper_column" -> WidgetLayout(R.layout.w_bat_paper_column, false, "..g...A.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_paper_m" -> WidgetLayout(R.layout.w_bat_paper_m, false, "..g.p.m...A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_paper_tall" -> WidgetLayout(R.layout.w_bat_paper_tall, false, "..g...m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_paper_wide" -> WidgetLayout(R.layout.w_bat_paper_wide, false, "..g.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_paper_l" -> WidgetLayout(R.layout.w_bat_paper_l, false, "..g.a.p.m...M.m.s.F.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_device, R.id.pb_ring, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.if_line, R.id.s_temp, R.id.s_health))
        "bat_board_s" -> WidgetLayout(R.layout.w_bat_board_s, false, "..g.T.m...p.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_board_bar" -> WidgetLayout(R.layout.w_bat_board_bar, false, "..g.A.T.m...p.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.ia_bolt, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar))
        "bat_board_strip" -> WidgetLayout(R.layout.w_bat_board_strip, false, "..g.T.m...p.S.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.is_bolt, R.id.s_state))
        "bat_board_narrow" -> WidgetLayout(R.layout.w_bat_board_narrow, false, "..g...A.T.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_board_column" -> WidgetLayout(R.layout.w_bat_board_column, false, "..g...A.T.m.....p.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.ia_bolt, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.s_state))
        "bat_board_m" -> WidgetLayout(R.layout.w_bat_board_m, false, "..g.T.m...p.A.a.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.pb_bar, R.id.ia_bolt, R.id.a_state, R.id.s_remain))
        "bat_board_tall" -> WidgetLayout(R.layout.w_bat_board_tall, false, "..g...T.m.....p.S.s.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.box_vbar, R.id.pb_bar, R.id.is_bolt, R.id.s_state, R.id.s_remain, R.id.s_temp))
        "bat_board_wide" -> WidgetLayout(R.layout.w_bat_board_wide, false, "..g.T.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        "bat_board_l" -> WidgetLayout(R.layout.w_bat_board_l, false, "..g.a.T.m...M.m.s.p.s.s.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.a_device, R.id.tile_pct, R.id.m_pct, R.id.tn_m_pct, R.id.im_bolt, R.id.m_state, R.id.s_remain, R.id.pb_bar, R.id.s_temp, R.id.s_health))
        else -> null
    }

    private fun apps(key: String): WidgetLayout? = when (key) {
        "apps_mint_s" -> WidgetLayout(R.layout.w_apps_mint_s, false, "..g.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_mint_bar" -> WidgetLayout(R.layout.w_apps_mint_bar, false, "..g.............", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2))
        "apps_mint_strip" -> WidgetLayout(R.layout.w_apps_mint_strip, false, "..g.....................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4))
        "apps_mint_narrow" -> WidgetLayout(R.layout.w_apps_mint_narrow, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_mint_column" -> WidgetLayout(R.layout.w_apps_mint_column, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_mint_m" -> WidgetLayout(R.layout.w_apps_mint_m, false, "..g.m.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_mint_tall" -> WidgetLayout(R.layout.w_apps_mint_tall, false, "..g...m.........................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_mint_wide" -> WidgetLayout(R.layout.w_apps_mint_wide, false, "..g.m.....................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_mint_l" -> WidgetLayout(R.layout.w_apps_mint_l, false, "..g.m.......m.....m.....m.....m.......m.....m.....m.....m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.ap_7, R.id.m_ap7_label))
        "apps_glass_s" -> WidgetLayout(R.layout.w_apps_glass_s, false, "..g.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_glass_bar" -> WidgetLayout(R.layout.w_apps_glass_bar, false, "..g.............", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2))
        "apps_glass_strip" -> WidgetLayout(R.layout.w_apps_glass_strip, false, "..g.....................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4))
        "apps_glass_narrow" -> WidgetLayout(R.layout.w_apps_glass_narrow, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_glass_column" -> WidgetLayout(R.layout.w_apps_glass_column, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_glass_m" -> WidgetLayout(R.layout.w_apps_glass_m, false, "..g.m.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_glass_tall" -> WidgetLayout(R.layout.w_apps_glass_tall, false, "..g...m.........................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_glass_wide" -> WidgetLayout(R.layout.w_apps_glass_wide, false, "..g.m.....................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_glass_l" -> WidgetLayout(R.layout.w_apps_glass_l, false, "..g.m.......m.....m.....m.....m.......m.....m.....m.....m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.ap_7, R.id.m_ap7_label))
        "apps_poster_s" -> WidgetLayout(R.layout.w_apps_poster_s, false, "..b.................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_poster_bar" -> WidgetLayout(R.layout.w_apps_poster_bar, false, "..b.............", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2))
        "apps_poster_strip" -> WidgetLayout(R.layout.w_apps_poster_strip, false, "..b.....................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4))
        "apps_poster_narrow" -> WidgetLayout(R.layout.w_apps_poster_narrow, false, "..b...................................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_poster_column" -> WidgetLayout(R.layout.w_apps_poster_column, false, "..b...................................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_poster_m" -> WidgetLayout(R.layout.w_apps_poster_m, false, "..b.m.................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_title, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_poster_tall" -> WidgetLayout(R.layout.w_apps_poster_tall, false, "..b...m.........................................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_poster_wide" -> WidgetLayout(R.layout.w_apps_poster_wide, false, "..b.m.....................................", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_poster_l" -> WidgetLayout(R.layout.w_apps_poster_l, false, "..b.m.......m.....m.....m.....m.......m.....m.....m.....m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.ap_7, R.id.m_ap7_label))
        "apps_neon_s" -> WidgetLayout(R.layout.w_apps_neon_s, false, "..b.x...x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3))
        "apps_neon_bar" -> WidgetLayout(R.layout.w_apps_neon_bar, false, "..b.x...x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2))
        "apps_neon_strip" -> WidgetLayout(R.layout.w_apps_neon_strip, false, "..b.x...x.....x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4))
        "apps_neon_narrow" -> WidgetLayout(R.layout.w_apps_neon_narrow, false, "..b.x.....x.....x.....x.....x.....x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4, R.id.cell_ap5, R.id.fx_ap5, R.id.ap_5, R.id.cell_ap6, R.id.fx_ap6, R.id.ap_6, R.id.cell_ap7, R.id.fx_ap7, R.id.ap_7))
        "apps_neon_column" -> WidgetLayout(R.layout.w_apps_neon_column, false, "..b.x.....x.....x.....x.....x.....x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4, R.id.cell_ap5, R.id.fx_ap5, R.id.ap_5, R.id.cell_ap6, R.id.fx_ap6, R.id.ap_6, R.id.cell_ap7, R.id.fx_ap7, R.id.ap_7))
        "apps_neon_m" -> WidgetLayout(R.layout.w_apps_neon_m, false, "..b.x.m...x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_title, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3))
        "apps_neon_tall" -> WidgetLayout(R.layout.w_apps_neon_tall, false, "..b.x...m.....x.....x.......x.....x.......x.....x.......x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4, R.id.cell_ap5, R.id.fx_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.fx_ap6, R.id.ap_6, R.id.cell_ap7, R.id.fx_ap7, R.id.ap_7))
        "apps_neon_wide" -> WidgetLayout(R.layout.w_apps_neon_wide, false, "..b.x.m.....x.....x.....x.....x.......x.....x.....x.....x...", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4, R.id.cell_ap5, R.id.fx_ap5, R.id.ap_5, R.id.cell_ap6, R.id.fx_ap6, R.id.ap_6, R.id.cell_ap7, R.id.fx_ap7, R.id.ap_7))
        "apps_neon_l" -> WidgetLayout(R.layout.w_apps_neon_l, false, "..b.x.m.....x...m...x...m...x...m...x...m.....x...m...x...m...x...m...x...m.", intArrayOf(R.id.widget_root, R.id.bg_s, R.id.fx_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.fx_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.fx_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.fx_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.fx_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.fx_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.fx_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.fx_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.fx_ap7, R.id.ap_7, R.id.m_ap7_label))
        "apps_paper_s" -> WidgetLayout(R.layout.w_apps_paper_s, false, "..g.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_paper_bar" -> WidgetLayout(R.layout.w_apps_paper_bar, false, "..g.............", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2))
        "apps_paper_strip" -> WidgetLayout(R.layout.w_apps_paper_strip, false, "..g.....................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4))
        "apps_paper_narrow" -> WidgetLayout(R.layout.w_apps_paper_narrow, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_paper_column" -> WidgetLayout(R.layout.w_apps_paper_column, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_paper_m" -> WidgetLayout(R.layout.w_apps_paper_m, false, "..g.m.................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3))
        "apps_paper_tall" -> WidgetLayout(R.layout.w_apps_paper_tall, false, "..g...m.........................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_paper_wide" -> WidgetLayout(R.layout.w_apps_paper_wide, false, "..g.m.....................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_paper_l" -> WidgetLayout(R.layout.w_apps_paper_l, false, "..g.m.......m.....m.....m.....m.......m.....m.....m.....m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.ap_7, R.id.m_ap7_label))
        "apps_board_s" -> WidgetLayout(R.layout.w_apps_board_s, false, "..g...T.....T.....T.....T...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2, R.id.cell_ap3, R.id.tile_ap3, R.id.ap_3))
        "apps_board_bar" -> WidgetLayout(R.layout.w_apps_board_bar, false, "..g...T.....T.....T...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2))
        "apps_board_strip" -> WidgetLayout(R.layout.w_apps_board_strip, false, "..g...T.....T.....T.....T.....T...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2, R.id.cell_ap3, R.id.tile_ap3, R.id.ap_3, R.id.cell_ap4, R.id.tile_ap4, R.id.ap_4))
        "apps_board_narrow" -> WidgetLayout(R.layout.w_apps_board_narrow, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_board_column" -> WidgetLayout(R.layout.w_apps_board_column, false, "..g...................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_board_m" -> WidgetLayout(R.layout.w_apps_board_m, false, "..g.m...T.....T.....T.....T...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2, R.id.cell_ap3, R.id.tile_ap3, R.id.ap_3))
        "apps_board_tall" -> WidgetLayout(R.layout.w_apps_board_tall, false, "..g...m.........................................", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.box_v, R.id.m_title, R.id.row_vap0, R.id.cell_ap0, R.id.ap_0, R.id.cell_ap1, R.id.ap_1, R.id.row_vap1, R.id.cell_ap2, R.id.ap_2, R.id.cell_ap3, R.id.ap_3, R.id.row_vap2, R.id.cell_ap4, R.id.ap_4, R.id.cell_ap5, R.id.ap_5, R.id.row_vap3, R.id.cell_ap6, R.id.ap_6, R.id.cell_ap7, R.id.ap_7))
        "apps_board_wide" -> WidgetLayout(R.layout.w_apps_board_wide, false, "..g.m.....T.....T.....T.....T.......T.....T.....T.....T...", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2, R.id.cell_ap3, R.id.tile_ap3, R.id.ap_3, R.id.row_apps1, R.id.cell_ap4, R.id.tile_ap4, R.id.ap_4, R.id.cell_ap5, R.id.tile_ap5, R.id.ap_5, R.id.cell_ap6, R.id.tile_ap6, R.id.ap_6, R.id.cell_ap7, R.id.tile_ap7, R.id.ap_7))
        "apps_board_l" -> WidgetLayout(R.layout.w_apps_board_l, false, "..g.m.....T...m...T...m...T...m...T...m.....T...m...T...m...T...m...T...m.", intArrayOf(R.id.widget_root, R.id.bg_g, R.id.m_title, R.id.row_apps0, R.id.cell_ap0, R.id.tile_ap0, R.id.ap_0, R.id.m_ap0_label, R.id.cell_ap1, R.id.tile_ap1, R.id.ap_1, R.id.m_ap1_label, R.id.cell_ap2, R.id.tile_ap2, R.id.ap_2, R.id.m_ap2_label, R.id.cell_ap3, R.id.tile_ap3, R.id.ap_3, R.id.m_ap3_label, R.id.row_apps1, R.id.cell_ap4, R.id.tile_ap4, R.id.ap_4, R.id.m_ap4_label, R.id.cell_ap5, R.id.tile_ap5, R.id.ap_5, R.id.m_ap5_label, R.id.cell_ap6, R.id.tile_ap6, R.id.ap_6, R.id.m_ap6_label, R.id.cell_ap7, R.id.tile_ap7, R.id.ap_7, R.id.m_ap7_label))
        else -> null
    }
}

/** Слот данных → все элементы, которые его показывают (в разных стилях — в разных ролях). */
object WidgetSlots {
    private val map: Map<String, IntArray> = mapOf(
        "i_dot" to intArrayOf(R.id.ia_dot),
        "weekday" to intArrayOf(R.id.s_weekday, R.id.a_weekday, R.id.a_weekday_al),
        "tit_m_time_al_s" to intArrayOf(R.id.tit_m_time_al_s),
        "tit_m_time_al_c" to intArrayOf(R.id.tit_m_time_al_c),
        "tit_m_time_al_e" to intArrayOf(R.id.tit_m_time_al_e),
        "time" to intArrayOf(R.id.m_time_al, R.id.m_time),
        "date" to intArrayOf(R.id.s_date_al, R.id.s_date, R.id.m_date, R.id.m_date_al, R.id.a_date, R.id.a_date_al),
        "tit_m_time" to intArrayOf(R.id.tit_m_time),
        "i_vline" to intArrayOf(R.id.if_vline),
        "i_line" to intArrayOf(R.id.if_line),
        "i_alarm" to intArrayOf(R.id.is_alarm, R.id.ia_alarm),
        "alarm" to intArrayOf(R.id.s_alarm, R.id.a_alarm),
        "row_alarm" to intArrayOf(R.id.row_alarm),
        "tih_m_hours" to intArrayOf(R.id.tih_m_hours),
        "hours" to intArrayOf(R.id.m_hours, R.id.m_hours_al),
        "tim_m_minutes" to intArrayOf(R.id.tim_m_minutes),
        "minutes" to intArrayOf(R.id.m_minutes, R.id.a_minutes_al),
        "month" to intArrayOf(R.id.s_month, R.id.a_month),
        "sc_sky28" to intArrayOf(R.id.sc_sky28),
        "tih_m_hours_al_s" to intArrayOf(R.id.tih_m_hours_al_s),
        "tih_m_hours_al_c" to intArrayOf(R.id.tih_m_hours_al_c),
        "tih_m_hours_al_e" to intArrayOf(R.id.tih_m_hours_al_e),
        "tim_a_minutes_al_s" to intArrayOf(R.id.tim_a_minutes_al_s),
        "tim_a_minutes_al_c" to intArrayOf(R.id.tim_a_minutes_al_c),
        "tim_a_minutes_al_e" to intArrayOf(R.id.tim_a_minutes_al_e),
        "tis_m_time" to intArrayOf(R.id.tis_m_time),
        "ampm" to intArrayOf(R.id.a_ampm),
        "tile_hours" to intArrayOf(R.id.tile_hours),
        "tile_minutes" to intArrayOf(R.id.tile_minutes),
        "day" to intArrayOf(R.id.m_day_al, R.id.m_day),
        "wx_now" to intArrayOf(R.id.wx_now),
        "tn_m_temp" to intArrayOf(R.id.tn_m_temp),
        "temp" to intArrayOf(R.id.m_temp, R.id.s_temp),
        "pb_ring" to intArrayOf(R.id.pb_ring),
        "tn_m_pct" to intArrayOf(R.id.tn_m_pct),
        "pct" to intArrayOf(R.id.m_pct),
        "tn_m_day" to intArrayOf(R.id.tn_m_day),
        "i_bolt" to intArrayOf(R.id.ia_bolt, R.id.is_bolt, R.id.im_bolt),
        "pb_bar" to intArrayOf(R.id.pb_bar),
        "ev0_title" to intArrayOf(R.id.m_ev0_title),
        "city" to intArrayOf(R.id.m_city, R.id.a_city),
        "desc" to intArrayOf(R.id.a_desc, R.id.s_desc),
        "range" to intArrayOf(R.id.s_range),
        "state" to intArrayOf(R.id.s_state, R.id.a_state, R.id.m_state),
        "ed_0" to intArrayOf(R.id.ed_0),
        "ev0_time" to intArrayOf(R.id.s_ev0_time),
        "row_ev0" to intArrayOf(R.id.row_ev0),
        "ed_1" to intArrayOf(R.id.ed_1),
        "ev1_time" to intArrayOf(R.id.s_ev1_time),
        "row_ev1" to intArrayOf(R.id.row_ev1),
        "ed_2" to intArrayOf(R.id.ed_2),
        "ev2_time" to intArrayOf(R.id.s_ev2_time),
        "row_ev2" to intArrayOf(R.id.row_ev2),
        "h0_time" to intArrayOf(R.id.s_h0_time),
        "wx_h0" to intArrayOf(R.id.wx_h0),
        "h0_temp" to intArrayOf(R.id.m_h0_temp),
        "cell_h0" to intArrayOf(R.id.cell_h0),
        "h1_time" to intArrayOf(R.id.s_h1_time),
        "wx_h1" to intArrayOf(R.id.wx_h1),
        "h1_temp" to intArrayOf(R.id.m_h1_temp),
        "cell_h1" to intArrayOf(R.id.cell_h1),
        "h2_time" to intArrayOf(R.id.s_h2_time),
        "wx_h2" to intArrayOf(R.id.wx_h2),
        "h2_temp" to intArrayOf(R.id.m_h2_temp),
        "cell_h2" to intArrayOf(R.id.cell_h2),
        "h3_time" to intArrayOf(R.id.s_h3_time),
        "wx_h3" to intArrayOf(R.id.wx_h3),
        "h3_temp" to intArrayOf(R.id.m_h3_temp),
        "cell_h3" to intArrayOf(R.id.cell_h3),
        "h4_time" to intArrayOf(R.id.s_h4_time),
        "wx_h4" to intArrayOf(R.id.wx_h4),
        "h4_temp" to intArrayOf(R.id.m_h4_temp),
        "cell_h4" to intArrayOf(R.id.cell_h4),
        "h5_time" to intArrayOf(R.id.s_h5_time),
        "wx_h5" to intArrayOf(R.id.wx_h5),
        "h5_temp" to intArrayOf(R.id.m_h5_temp),
        "cell_h5" to intArrayOf(R.id.cell_h5),
        "remain" to intArrayOf(R.id.s_remain),
        "ev1_title" to intArrayOf(R.id.m_ev1_title),
        "ev2_title" to intArrayOf(R.id.m_ev2_title),
        "ev_empty" to intArrayOf(R.id.s_ev_empty),
        "health" to intArrayOf(R.id.s_health),
        "wd0" to intArrayOf(R.id.s_wd0),
        "wd1" to intArrayOf(R.id.s_wd1),
        "wd2" to intArrayOf(R.id.s_wd2),
        "wd3" to intArrayOf(R.id.s_wd3),
        "wd4" to intArrayOf(R.id.s_wd4),
        "wd5" to intArrayOf(R.id.s_wd5),
        "wd6" to intArrayOf(R.id.s_wd6),
        "tb_0" to intArrayOf(R.id.tb_0),
        "cd0" to intArrayOf(R.id.m_cd0),
        "tb_1" to intArrayOf(R.id.tb_1),
        "cd1" to intArrayOf(R.id.m_cd1),
        "tb_2" to intArrayOf(R.id.tb_2),
        "cd2" to intArrayOf(R.id.m_cd2),
        "tb_3" to intArrayOf(R.id.tb_3),
        "cd3" to intArrayOf(R.id.m_cd3),
        "tb_4" to intArrayOf(R.id.tb_4),
        "cd4" to intArrayOf(R.id.m_cd4),
        "tb_5" to intArrayOf(R.id.tb_5),
        "cd5" to intArrayOf(R.id.m_cd5),
        "tb_6" to intArrayOf(R.id.tb_6),
        "cd6" to intArrayOf(R.id.m_cd6),
        "tb_7" to intArrayOf(R.id.tb_7),
        "cd7" to intArrayOf(R.id.m_cd7),
        "tb_8" to intArrayOf(R.id.tb_8),
        "cd8" to intArrayOf(R.id.m_cd8),
        "tb_9" to intArrayOf(R.id.tb_9),
        "cd9" to intArrayOf(R.id.m_cd9),
        "tb_10" to intArrayOf(R.id.tb_10),
        "cd10" to intArrayOf(R.id.m_cd10),
        "tb_11" to intArrayOf(R.id.tb_11),
        "cd11" to intArrayOf(R.id.m_cd11),
        "tb_12" to intArrayOf(R.id.tb_12),
        "cd12" to intArrayOf(R.id.m_cd12),
        "tb_13" to intArrayOf(R.id.tb_13),
        "cd13" to intArrayOf(R.id.m_cd13),
        "tb_14" to intArrayOf(R.id.tb_14),
        "cd14" to intArrayOf(R.id.m_cd14),
        "tb_15" to intArrayOf(R.id.tb_15),
        "cd15" to intArrayOf(R.id.m_cd15),
        "tb_16" to intArrayOf(R.id.tb_16),
        "cd16" to intArrayOf(R.id.m_cd16),
        "tb_17" to intArrayOf(R.id.tb_17),
        "cd17" to intArrayOf(R.id.m_cd17),
        "tb_18" to intArrayOf(R.id.tb_18),
        "cd18" to intArrayOf(R.id.m_cd18),
        "tb_19" to intArrayOf(R.id.tb_19),
        "cd19" to intArrayOf(R.id.m_cd19),
        "tb_20" to intArrayOf(R.id.tb_20),
        "cd20" to intArrayOf(R.id.m_cd20),
        "tb_21" to intArrayOf(R.id.tb_21),
        "cd21" to intArrayOf(R.id.m_cd21),
        "tb_22" to intArrayOf(R.id.tb_22),
        "cd22" to intArrayOf(R.id.m_cd22),
        "tb_23" to intArrayOf(R.id.tb_23),
        "cd23" to intArrayOf(R.id.m_cd23),
        "tb_24" to intArrayOf(R.id.tb_24),
        "cd24" to intArrayOf(R.id.m_cd24),
        "tb_25" to intArrayOf(R.id.tb_25),
        "cd25" to intArrayOf(R.id.m_cd25),
        "tb_26" to intArrayOf(R.id.tb_26),
        "cd26" to intArrayOf(R.id.m_cd26),
        "tb_27" to intArrayOf(R.id.tb_27),
        "cd27" to intArrayOf(R.id.m_cd27),
        "tb_28" to intArrayOf(R.id.tb_28),
        "cd28" to intArrayOf(R.id.m_cd28),
        "tb_29" to intArrayOf(R.id.tb_29),
        "cd29" to intArrayOf(R.id.m_cd29),
        "tb_30" to intArrayOf(R.id.tb_30),
        "cd30" to intArrayOf(R.id.m_cd30),
        "tb_31" to intArrayOf(R.id.tb_31),
        "cd31" to intArrayOf(R.id.m_cd31),
        "tb_32" to intArrayOf(R.id.tb_32),
        "cd32" to intArrayOf(R.id.m_cd32),
        "tb_33" to intArrayOf(R.id.tb_33),
        "cd33" to intArrayOf(R.id.m_cd33),
        "tb_34" to intArrayOf(R.id.tb_34),
        "cd34" to intArrayOf(R.id.m_cd34),
        "tb_35" to intArrayOf(R.id.tb_35),
        "cd35" to intArrayOf(R.id.m_cd35),
        "tb_36" to intArrayOf(R.id.tb_36),
        "cd36" to intArrayOf(R.id.m_cd36),
        "tb_37" to intArrayOf(R.id.tb_37),
        "cd37" to intArrayOf(R.id.m_cd37),
        "tb_38" to intArrayOf(R.id.tb_38),
        "cd38" to intArrayOf(R.id.m_cd38),
        "tb_39" to intArrayOf(R.id.tb_39),
        "cd39" to intArrayOf(R.id.m_cd39),
        "tb_40" to intArrayOf(R.id.tb_40),
        "cd40" to intArrayOf(R.id.m_cd40),
        "tb_41" to intArrayOf(R.id.tb_41),
        "cd41" to intArrayOf(R.id.m_cd41),
        "d0_day" to intArrayOf(R.id.s_d0_day),
        "wx_d0" to intArrayOf(R.id.wx_d0),
        "d0_min" to intArrayOf(R.id.s_d0_min),
        "rb_d0" to intArrayOf(R.id.rb_d0),
        "d0_max" to intArrayOf(R.id.m_d0_max),
        "cell_d0" to intArrayOf(R.id.cell_d0),
        "d1_day" to intArrayOf(R.id.s_d1_day),
        "wx_d1" to intArrayOf(R.id.wx_d1),
        "d1_min" to intArrayOf(R.id.s_d1_min),
        "rb_d1" to intArrayOf(R.id.rb_d1),
        "d1_max" to intArrayOf(R.id.m_d1_max),
        "cell_d1" to intArrayOf(R.id.cell_d1),
        "d2_day" to intArrayOf(R.id.s_d2_day),
        "wx_d2" to intArrayOf(R.id.wx_d2),
        "d2_min" to intArrayOf(R.id.s_d2_min),
        "rb_d2" to intArrayOf(R.id.rb_d2),
        "d2_max" to intArrayOf(R.id.m_d2_max),
        "cell_d2" to intArrayOf(R.id.cell_d2),
        "d3_day" to intArrayOf(R.id.s_d3_day),
        "wx_d3" to intArrayOf(R.id.wx_d3),
        "d3_min" to intArrayOf(R.id.s_d3_min),
        "rb_d3" to intArrayOf(R.id.rb_d3),
        "d3_max" to intArrayOf(R.id.m_d3_max),
        "cell_d3" to intArrayOf(R.id.cell_d3),
        "d4_day" to intArrayOf(R.id.s_d4_day),
        "wx_d4" to intArrayOf(R.id.wx_d4),
        "d4_min" to intArrayOf(R.id.s_d4_min),
        "rb_d4" to intArrayOf(R.id.rb_d4),
        "d4_max" to intArrayOf(R.id.m_d4_max),
        "cell_d4" to intArrayOf(R.id.cell_d4),
        "device" to intArrayOf(R.id.a_device),
        "tile_day" to intArrayOf(R.id.tile_day),
        "tile_temp" to intArrayOf(R.id.tile_temp),
        "tile_pct" to intArrayOf(R.id.tile_pct),
        "ap_0" to intArrayOf(R.id.ap_0),
        "cell_ap0" to intArrayOf(R.id.cell_ap0),
        "ap_1" to intArrayOf(R.id.ap_1),
        "cell_ap1" to intArrayOf(R.id.cell_ap1),
        "ap_2" to intArrayOf(R.id.ap_2),
        "cell_ap2" to intArrayOf(R.id.cell_ap2),
        "ap_3" to intArrayOf(R.id.ap_3),
        "cell_ap3" to intArrayOf(R.id.cell_ap3),
        "ap_4" to intArrayOf(R.id.ap_4),
        "cell_ap4" to intArrayOf(R.id.cell_ap4),
        "ap_5" to intArrayOf(R.id.ap_5),
        "cell_ap5" to intArrayOf(R.id.cell_ap5),
        "ap_6" to intArrayOf(R.id.ap_6),
        "cell_ap6" to intArrayOf(R.id.cell_ap6),
        "ap_7" to intArrayOf(R.id.ap_7),
        "cell_ap7" to intArrayOf(R.id.cell_ap7),
        "title" to intArrayOf(R.id.m_title),
        "row_vap0" to intArrayOf(R.id.row_vap0),
        "row_vap1" to intArrayOf(R.id.row_vap1),
        "row_vap2" to intArrayOf(R.id.row_vap2),
        "row_vap3" to intArrayOf(R.id.row_vap3),
        "row_apps0" to intArrayOf(R.id.row_apps0),
        "row_apps1" to intArrayOf(R.id.row_apps1),
        "ap0_label" to intArrayOf(R.id.m_ap0_label),
        "ap1_label" to intArrayOf(R.id.m_ap1_label),
        "ap2_label" to intArrayOf(R.id.m_ap2_label),
        "ap3_label" to intArrayOf(R.id.m_ap3_label),
        "ap4_label" to intArrayOf(R.id.m_ap4_label),
        "ap5_label" to intArrayOf(R.id.m_ap5_label),
        "ap6_label" to intArrayOf(R.id.m_ap6_label),
        "ap7_label" to intArrayOf(R.id.m_ap7_label),
        "tile_ap0" to intArrayOf(R.id.tile_ap0),
        "tile_ap1" to intArrayOf(R.id.tile_ap1),
        "tile_ap2" to intArrayOf(R.id.tile_ap2),
        "tile_ap3" to intArrayOf(R.id.tile_ap3),
        "tile_ap4" to intArrayOf(R.id.tile_ap4),
        "tile_ap5" to intArrayOf(R.id.tile_ap5),
        "tile_ap6" to intArrayOf(R.id.tile_ap6),
        "tile_ap7" to intArrayOf(R.id.tile_ap7),
    )

    operator fun get(slot: String): IntArray = map[slot] ?: IntArray(0)
}

/**
 * Картинка с цифрами часов вместо TextClock (шрифты из ресурсов приложения лаунчер не загружает):
 * [clock] — цифры, место которых она занимает, [format] — h (часы), m (минуты), t («ч:мм»),
 * w («чч» над «мм»), s («чч мм»), [align] — для выравниваемых цифр s/c/e (начало, центр, конец), иначе «.».
 */
class TimeImage(val image: Int, val clock: Int, val format: Char, val align: Char)

object TimeImages {
    private val map: Map<Int, TimeImage> = listOf(
        TimeImage(R.id.tit_m_time_al_s, R.id.m_time_al, 't', 's'),
        TimeImage(R.id.tit_m_time_al_c, R.id.m_time_al, 't', 'c'),
        TimeImage(R.id.tit_m_time_al_e, R.id.m_time_al, 't', 'e'),
        TimeImage(R.id.tit_m_time, R.id.m_time, 't', '.'),
        TimeImage(R.id.tih_m_hours, R.id.m_hours, 'h', '.'),
        TimeImage(R.id.tim_m_minutes, R.id.m_minutes, 'm', '.'),
        TimeImage(R.id.tih_m_hours_al_s, R.id.m_hours_al, 'h', 's'),
        TimeImage(R.id.tih_m_hours_al_c, R.id.m_hours_al, 'h', 'c'),
        TimeImage(R.id.tih_m_hours_al_e, R.id.m_hours_al, 'h', 'e'),
        TimeImage(R.id.tim_a_minutes_al_s, R.id.a_minutes_al, 'm', 's'),
        TimeImage(R.id.tim_a_minutes_al_c, R.id.a_minutes_al, 'm', 'c'),
        TimeImage(R.id.tim_a_minutes_al_e, R.id.a_minutes_al, 'm', 'e'),
        TimeImage(R.id.tis_m_time, R.id.m_time, 's', '.'),
    ).associateBy { it.image }

    operator fun get(id: Int): TimeImage? = map[id]
}

/** Картинка главного числа (число месяца, температура, заряд) шрифтом темы — id текста, место которого она занимает. */
object NumberImages {
    private val map: Map<Int, Int> = mapOf(
        R.id.tn_m_temp to R.id.m_temp,
        R.id.tn_m_pct to R.id.m_pct,
        R.id.tn_m_day to R.id.m_day,
    )

    operator fun get(id: Int): Int? = map[id]
}

/** Небо (по погоде или времени суток): градиент со скруглением подложки стиля. */
object SkyScenes {
    val radii = intArrayOf(28)

    fun of(scene: String, radius: Int): Int = when ("${scene}_$radius") {
        "clear_day_28" -> R.drawable.wsc_clear_day_r28
        "clear_night_28" -> R.drawable.wsc_clear_night_r28
        "cloudy_day_28" -> R.drawable.wsc_cloudy_day_r28
        "cloudy_night_28" -> R.drawable.wsc_cloudy_night_r28
        "rain_28" -> R.drawable.wsc_rain_r28
        "storm_28" -> R.drawable.wsc_storm_r28
        "snow_28" -> R.drawable.wsc_snow_r28
        "fog_28" -> R.drawable.wsc_fog_r28
        "dawn_28" -> R.drawable.wsc_dawn_r28
        "day_28" -> R.drawable.wsc_day_r28
        "sunset_28" -> R.drawable.wsc_sunset_r28
        "evening_28" -> R.drawable.wsc_evening_r28
        "night_28" -> R.drawable.wsc_night_r28
        else -> R.drawable.wsc_cloudy_day_r28
    }
}
