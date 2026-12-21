package com.openminis.app.ui.sessions;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import com.openminis.app.data.repository.SessionSearch;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SearchHighlight.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a\"\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"highlightedAnnotatedString", "Landroidx/compose/ui/text/AnnotatedString;", "text", "", "query", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "snippetAround", "radius", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SearchHighlightKt {
    public static final AnnotatedString highlightedAnnotatedString(String text, String query, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(query, "query");
        $composer.startReplaceGroup(883860902);
        ComposerKt.sourceInformation($composer, "C(highlightedAnnotatedString)P(1)31@1496L11,32@1562L11:SearchHighlight.kt#k9x8lb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(883860902, $changed, -1, "com.openminis.app.ui.sessions.highlightedAnnotatedString (SearchHighlight.kt:29)");
        }
        if (!StringsKt.isBlank(query)) {
            if (!(text.length() == 0)) {
                long highlightBg = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getTertiaryContainer-0d7_KjU();
                long highlightFg = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnTertiaryContainer-0d7_KjU();
                List<IntRange> ranges = SessionSearch.INSTANCE.hitRanges(text, SessionSearch.INSTANCE.searchTerms(query));
                if (ranges.isEmpty()) {
                    AnnotatedString annotatedString = new AnnotatedString(text, (List) null, 2, (DefaultConstructorMarker) null);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer.endReplaceGroup();
                    return annotatedString;
                }
                AnnotatedString.Builder $this$highlightedAnnotatedString_u24lambda_u241 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
                int idx = 0;
                for (IntRange r : ranges) {
                    if (r.getFirst() > idx) {
                        String strSubstring = text.substring(idx, r.getFirst());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        $this$highlightedAnnotatedString_u24lambda_u241.append(strSubstring);
                    }
                    SpanStyle style$iv = new SpanStyle(highlightFg, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, highlightBg, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63486, (DefaultConstructorMarker) null);
                    int index$iv = $this$highlightedAnnotatedString_u24lambda_u241.pushStyle(style$iv);
                    try {
                        String strSubstring2 = text.substring(r.getFirst(), r.getLast() + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        $this$highlightedAnnotatedString_u24lambda_u241.append(strSubstring2);
                        Unit unit = Unit.INSTANCE;
                        $this$highlightedAnnotatedString_u24lambda_u241.pop(index$iv);
                        idx = r.getLast() + 1;
                    } catch (Throwable th) {
                        $this$highlightedAnnotatedString_u24lambda_u241.pop(index$iv);
                        throw th;
                    }
                }
                int idx2 = idx;
                if (idx2 < text.length()) {
                    String strSubstring3 = text.substring(idx2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    $this$highlightedAnnotatedString_u24lambda_u241.append(strSubstring3);
                }
                AnnotatedString annotatedString2 = $this$highlightedAnnotatedString_u24lambda_u241.toAnnotatedString();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return annotatedString2;
            }
        }
        AnnotatedString annotatedString3 = new AnnotatedString(text, (List) null, 2, (DefaultConstructorMarker) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return annotatedString3;
    }

    public static /* synthetic */ String snippetAround$default(String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 50;
        }
        return snippetAround(str, str2, i);
    }

    public static final String snippetAround(String text, String query, int radius) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(query, "query");
        if (!StringsKt.isBlank(query)) {
            if (!(text.length() == 0)) {
                String lower = text.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
                String lowerCase = query.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                int pos = StringsKt.indexOf$default(lower, lowerCase, 0, false, 6, (Object) null);
                if (pos < 0) {
                    return null;
                }
                int start = RangesKt.coerceAtLeast(pos - radius, 0);
                int end = RangesKt.coerceAtMost(query.length() + pos + radius, text.length());
                String strSubstring = text.substring(start, end);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String core = StringsKt.replace$default(StringsKt.replace$default(strSubstring, '\n', ' ', false, 4, (Object) null), '\r', ' ', false, 4, (Object) null);
                String prefix = start > 0 ? "…" : "";
                String suffix = end >= text.length() ? "" : "…";
                return prefix + core + suffix;
            }
        }
        return null;
    }
}
