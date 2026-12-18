package com.omega.app

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 设计令牌单一来源（2.12.0 暖调：照设计稿暖奶油象牙底）。
 * 背景暖象牙、卡片纯白、描边暖灰、选中米灰、主按钮黑、金棕只点缀。
 * 全 App 颜色/字阶/间距/圆角只从这里取。
 */
object DT {
    val Bg = Color(0xFFFAF7F1)
    val Card = Color(0xFFFFFFFF)
    val Ink = Color(0xFF211D17)
    val Secondary = Color(0xFF9A9184)
    val Tertiary = Color(0xFFC9BFA9)
    val Fill = Color(0xFFF3EEE4)
    val FillSoft = Color(0xFFF6F1E7)
    val Selected = Color(0xFFEFE9DE)
    val UserBubble = Color(0xFFF1EBDF)
    val Stroke = Color(0xFFEAE2D4)
    val Divider = Color(0xFFF0E9DB)
    val Gold = Color(0xFFB08A4F)
    val Danger = Color(0xFFB4553F)
    val Success = Color(0xFF5F7A5E)
    val Serif = FontFamily.Serif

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
