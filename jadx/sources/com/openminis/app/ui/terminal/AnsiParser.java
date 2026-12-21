package com.openminis.app.ui.terminal;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnsiParser.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/terminal/AnsiParser;", "", "<init>", "()V", "standardColors", "", "Landroidx/compose/ui/graphics/Color;", "[Landroidx/compose/ui/graphics/Color;", "brightColors", "CSI_REGEX", "Lkotlin/text/Regex;", "OTHER_ESC_REGEX", "parse", "Landroidx/compose/ui/text/AnnotatedString;", "text", "", "defaultColor", "parse-4WTKRHQ", "(Ljava/lang/String;J)Landroidx/compose/ui/text/AnnotatedString;", "buildStyle", "Landroidx/compose/ui/text/SpanStyle;", "fg", "bold", "", "italic", "underline", "strikethrough", "buildStyle-3J-VO9M", "(JZZZZ)Landroidx/compose/ui/text/SpanStyle;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnsiParser {
    public static final AnsiParser INSTANCE = new AnsiParser();
    private static final Color[] standardColors = {Color.m5193boximpl(ColorKt.Color(4278190080L)), Color.m5193boximpl(ColorKt.Color(4291559424L)), Color.m5193boximpl(ColorKt.Color(4278242304L)), Color.m5193boximpl(ColorKt.Color(4291611648L)), Color.m5193boximpl(ColorKt.Color(4283782655L)), Color.m5193boximpl(ColorKt.Color(4291559628L)), Color.m5193boximpl(ColorKt.Color(4278242508L)), Color.m5193boximpl(ColorKt.Color(4291611852L))};
    private static final Color[] brightColors = {Color.m5193boximpl(ColorKt.Color(4283782485L)), Color.m5193boximpl(ColorKt.Color(4294923605L)), Color.m5193boximpl(ColorKt.Color(4283826005L)), Color.m5193boximpl(ColorKt.Color(4294967125L)), Color.m5193boximpl(ColorKt.Color(4283782655L)), Color.m5193boximpl(ColorKt.Color(4294923775L)), Color.m5193boximpl(ColorKt.Color(4283826175L)), Color.m5193boximpl(ColorKt.Color(4294967295L))};
    private static final Regex CSI_REGEX = new Regex("\\x1B\\[([0-9;]*)m");
    private static final Regex OTHER_ESC_REGEX = new Regex("\\x1B(?:\\[[0-9;]*[A-Za-ln-z]|\\][^\\x07]*(?:\\x07|\\x1B\\\\)|[()][0-2AB]|[A-Za-z])");
    public static final int $stable = 8;

    private AnsiParser() {
    }

    /* JADX INFO: renamed from: parse-4WTKRHQ$default, reason: not valid java name */
    public static /* synthetic */ AnnotatedString m12636parse4WTKRHQ$default(AnsiParser ansiParser, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = ColorKt.Color(4292138196L);
        }
        return ansiParser.m12637parse4WTKRHQ(str, j);
    }

    /* JADX INFO: renamed from: parse-4WTKRHQ, reason: not valid java name */
    public final AnnotatedString m12637parse4WTKRHQ(String text, long defaultColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        String cleaned = OTHER_ESC_REGEX.replace(text, "");
        AnnotatedString.Builder $this$parse_4WTKRHQ_u24lambda_u242 = new AnnotatedString.Builder(0, 1, null);
        long fg = defaultColor;
        boolean bold = false;
        boolean italic = false;
        boolean underline = false;
        boolean strikethrough = false;
        int pos = 0;
        Iterator it = Regex.findAll$default(CSI_REGEX, cleaned, 0, 2, null).iterator();
        while (it.hasNext()) {
            MatchResult match = (MatchResult) it.next();
            if (match.getRange().getFirst() > pos) {
                SpanStyle style = INSTANCE.m12635buildStyle3JVO9M(fg, bold, italic, underline, strikethrough);
                $this$parse_4WTKRHQ_u24lambda_u242.pushStyle(style);
                String strSubstring = cleaned.substring(pos, match.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                $this$parse_4WTKRHQ_u24lambda_u242.append(strSubstring);
                $this$parse_4WTKRHQ_u24lambda_u242.pop();
            }
            pos = match.getRange().getLast() + 1;
            Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) match.getGroupValues().get(1), new char[]{';'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it2 = (String) element$iv$iv$iv;
                Integer intOrNull = StringsKt.toIntOrNull(it2);
                if (intOrNull != null) {
                    destination$iv$iv.add(intOrNull);
                }
                it = it;
            }
            Iterator it3 = it;
            ArrayList arrayListListOf = (List) destination$iv$iv;
            if (arrayListListOf.isEmpty()) {
                arrayListListOf = CollectionsKt.listOf(0);
            }
            List params = arrayListListOf;
            for (int i = 0; i < params.size(); i++) {
                int iIntValue = ((Number) params.get(i)).intValue();
                if (iIntValue == 0) {
                    fg = defaultColor;
                    bold = false;
                    italic = false;
                    underline = false;
                    strikethrough = false;
                } else if (iIntValue == 1) {
                    bold = true;
                } else if (iIntValue == 3) {
                    italic = true;
                } else if (iIntValue == 4) {
                    underline = true;
                } else if (iIntValue == 9) {
                    strikethrough = true;
                } else if (iIntValue == 22) {
                    bold = false;
                } else if (iIntValue == 23) {
                    italic = false;
                } else if (iIntValue == 24) {
                    underline = false;
                } else if (iIntValue == 29) {
                    strikethrough = false;
                } else if (30 <= iIntValue && iIntValue < 38) {
                    fg = (bold ? brightColors[((Number) params.get(i)).intValue() - 30] : standardColors[((Number) params.get(i)).intValue() - 30]).m5213unboximpl();
                } else if (iIntValue == 39) {
                    fg = defaultColor;
                } else if (90 <= iIntValue && iIntValue < 98) {
                    fg = brightColors[((Number) params.get(i)).intValue() - 90].m5213unboximpl();
                }
            }
            it = it3;
        }
        if (pos < cleaned.length()) {
            SpanStyle style2 = INSTANCE.m12635buildStyle3JVO9M(fg, bold, italic, underline, strikethrough);
            $this$parse_4WTKRHQ_u24lambda_u242.pushStyle(style2);
            String strSubstring2 = cleaned.substring(pos);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            $this$parse_4WTKRHQ_u24lambda_u242.append(strSubstring2);
            $this$parse_4WTKRHQ_u24lambda_u242.pop();
        }
        return $this$parse_4WTKRHQ_u24lambda_u242.toAnnotatedString();
    }

    /* JADX INFO: renamed from: buildStyle-3J-VO9M, reason: not valid java name */
    private final SpanStyle m12635buildStyle3JVO9M(long fg, boolean bold, boolean italic, boolean underline, boolean strikethrough) {
        TextDecoration decoration = TextDecoration.INSTANCE.getNone();
        if (underline) {
            decoration = TextDecoration.INSTANCE.combine(CollectionsKt.listOf((Object[]) new TextDecoration[]{decoration, TextDecoration.INSTANCE.getUnderline()}));
        }
        if (strikethrough) {
            decoration = TextDecoration.INSTANCE.combine(CollectionsKt.listOf((Object[]) new TextDecoration[]{decoration, TextDecoration.INSTANCE.getLineThrough()}));
        }
        return new SpanStyle(fg, 0L, bold ? FontWeight.INSTANCE.getBold() : null, italic ? FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()) : null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, decoration, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61426, (DefaultConstructorMarker) null);
    }
}
