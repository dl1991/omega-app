package com.omega.app

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 设计令牌单一来源（2.12.0 旧 omega 深色星空紫调）。
 * 背景暖象牙、卡片纯白、描边暖灰、选中米灰、主按钮黑、金棕只点缀。
 * 全 App 颜色/字阶/间距/圆角只从这里取。
 */
object DT {
    val Bg = Color(0xFF0B0D1A)
    val Card = Color(0xFF1E1C2E)
    val Ink = Color(0xFFF2F0FA)
    val Secondary = Color(0xFFA49EC4)
    val Tertiary = Color(0xFF7A739E)
    val Fill = Color(0xFF2A2739)
    val FillSoft = Color(0xFF232033)
    val Selected = Color(0xFF3A3358)
    val UserBubble = Color(0xFF8B7CF6)
    val Stroke = Color(0xFF34304A)
    val Divider = Color(0xFF2A2739)
    val Gold = Color(0xFFB9AEFF)
    val Danger = Color(0xFFFF6B5E)
    val Success = Color(0xFF4ADE80)
    val Serif = FontFamily.SansSerif

    val PageTitle = 26.sp; val PageTitleLine = 32.sp
    val ProfileName = 21.sp; val ProfileNameLine = 26.sp
    val SectionLabel = 13.sp; val SectionLabelLine = 18.sp
    val RowTitle = 15.sp; val RowTitleLine = 20.sp
    val RowSub = 12.sp; val RowSubLine = 16.sp
    val Body = 15.sp; val BodyLine = 23.sp
    val Caption = 11.sp; val CaptionLine = 14.sp
    val NavLabel = 11.sp; val NavLabelLine = 14.sp
    val CardTitle = 15.sp; val CardTitleLine = 20.sp

    val PagePad = 20.dp
    val GroupGap = 20.dp
    val CardPad = 16.dp
    val RowPadV = 11.dp
    val RowPadH = 16.dp
    val IconGap = 11.dp
    val TitleGap = 6.dp

    val CardRadius = 20
    val BadgeRadius = 12
    val BubbleRadius = 18
    val CardShadow = 10.dp

    val BadgeSize = 40
    val BadgeIcon = 21
    val NavIcon = 22
    val DividerInset = 67.dp
    val ProfileAvatar = 84
}
