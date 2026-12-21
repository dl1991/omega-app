package com.openminis.app.ui.util;

import android.util.Patterns;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.LinkInteractionListener;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import com.omegabot.ui.OmegaTokens;
import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UrlLinkifier.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"linkifyUrls", "Landroidx/compose/ui/text/AnnotatedString;", "text", "", "onClick", "Lkotlin/Function1;", "", "linkColor", "Landroidx/compose/ui/graphics/Color;", "linkifyUrls-mxwnekA", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;J)Landroidx/compose/ui/text/AnnotatedString;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UrlLinkifierKt {
    /* JADX INFO: renamed from: linkifyUrls-mxwnekA$default, reason: not valid java name */
    public static /* synthetic */ AnnotatedString m12776linkifyUrlsmxwnekA$default(String str, Function1 function1, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
        }
        return m12775linkifyUrlsmxwnekA(str, function1, j);
    }

    /* JADX INFO: renamed from: linkifyUrls-mxwnekA, reason: not valid java name */
    public static final AnnotatedString m12775linkifyUrlsmxwnekA(String text, Function1<? super String, Unit> function1, long linkColor) {
        final Function1<? super String, Unit> onClick = function1;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        boolean z = false;
        int i = 2;
        Object obj = null;
        if (text.length() == 0) {
            return new AnnotatedString(text, null, 2, null);
        }
        Matcher matcher = Patterns.WEB_URL.matcher(text);
        AnnotatedString.Builder $this$linkifyUrls_mxwnekA_u24lambda_u242 = new AnnotatedString.Builder(0, 1, null);
        int cursor = 0;
        while (matcher.find()) {
            int start = matcher.start();
            int end = matcher.end();
            final String candidate = text.substring(start, end);
            Intrinsics.checkNotNullExpressionValue(candidate, "substring(...)");
            String lower = candidate.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            if (StringsKt.startsWith$default(lower, "http://", z, i, obj) || StringsKt.startsWith$default(lower, "https://", z, i, obj)) {
                if (start > cursor) {
                    $this$linkifyUrls_mxwnekA_u24lambda_u242.append((CharSequence) text, cursor, start);
                }
                LinkAnnotation link$iv = new LinkAnnotation.Url(candidate, new TextLinkStyles(new SpanStyle(linkColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null), null, null, null, 14, null), new LinkInteractionListener() { // from class: com.openminis.app.ui.util.UrlLinkifierKt$$ExternalSyntheticLambda0
                    @Override // androidx.compose.ui.text.LinkInteractionListener
                    public final void onClick(LinkAnnotation linkAnnotation) {
                        UrlLinkifierKt.linkifyUrls_mxwnekA$lambda$2$lambda$0(onClick, candidate, linkAnnotation);
                    }
                });
                int index$iv = $this$linkifyUrls_mxwnekA_u24lambda_u242.pushLink(link$iv);
                try {
                    $this$linkifyUrls_mxwnekA_u24lambda_u242.append(candidate);
                    Unit unit = Unit.INSTANCE;
                    $this$linkifyUrls_mxwnekA_u24lambda_u242.pop(index$iv);
                    cursor = end;
                    onClick = function1;
                    z = false;
                    i = 2;
                    obj = null;
                } catch (Throwable th) {
                    $this$linkifyUrls_mxwnekA_u24lambda_u242.pop(index$iv);
                    throw th;
                }
            }
        }
        if (cursor < text.length()) {
            $this$linkifyUrls_mxwnekA_u24lambda_u242.append((CharSequence) text, cursor, text.length());
        }
        return $this$linkifyUrls_mxwnekA_u24lambda_u242.toAnnotatedString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void linkifyUrls_mxwnekA$lambda$2$lambda$0(Function1 $onClick, String $candidate, LinkAnnotation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onClick.invoke($candidate);
    }
}
