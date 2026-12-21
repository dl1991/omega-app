package com.openminis.app.ui.markdown;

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
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.mcp.oauth.MCPOAuthConfig;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SyntaxHighlighter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/markdown/SyntaxHighlighter;", "", "<init>", "()V", "keywordColor", "Landroidx/compose/ui/graphics/Color;", "J", "stringColor", "commentColor", "numberColor", "typeColor", "defaultColor", "commonKeywords", "", "", "typeKeywords", "TOKEN_REGEX", "Lkotlin/text/Regex;", "highlight", "Landroidx/compose/ui/text/AnnotatedString;", "code", "language", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyntaxHighlighter {
    public static final SyntaxHighlighter INSTANCE = new SyntaxHighlighter();
    private static final long keywordColor = ColorKt.Color(4283866326L);
    private static final long stringColor = ColorKt.Color(4291727736L);
    private static final long commentColor = ColorKt.Color(4285176149L);
    private static final long numberColor = ColorKt.Color(4290105000L);
    private static final long typeColor = ColorKt.Color(4283353520L);
    private static final long defaultColor = ColorKt.Color(4292138196L);
    private static final Set<String> commonKeywords = SetsKt.setOf((Object[]) new String[]{"if", "else", "for", "while", "return", "break", "continue", "switch", "case", "default", "try", "catch", "finally", "throw", "new", "delete", "typeof", "instanceof", "class", "interface", "enum", "struct", "func", "fun", "fn", "def", "async", "await", "import", "export", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_PACKAGE, "module", "use", "pub", "private", "public", "protected", MCPOAuthConfig.MODE_STATIC, "final", "const", "let", "var", "val", "mut", "true", "false", AbstractJsonLexerKt.NULL, "nil", "None", "self", "this", "super", "in", "is", "as", "not", "and", "or", "with", "yield", "lambda", "override", "abstract", "sealed", "data", "object", "companion", "suspend", "inline", "when", "where", "guard", "defer", "do"});
    private static final Set<String> typeKeywords = SetsKt.setOf((Object[]) new String[]{"int", "float", "double", "string", "bool", "boolean", "void", "char", "byte", "long", "short", "String", "Int", "Float", "Double", "Bool", "Boolean", "List", "Map", "Set", "Array", "HashMap", "ArrayList", "Optional"});
    private static final Regex TOKEN_REGEX = new Regex("(//[^\\n]*|#[^\\n]*|/\\*[\\s\\S]*?\\*/)|(\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|`(?:\\\\.|[^`\\\\])*`)|(\\b\\d+\\.?\\d*\\b)|(\\b[a-zA-Z_]\\w*\\b)|([^\\s\\w]+|\\s+)");
    public static final int $stable = 8;

    private SyntaxHighlighter() {
    }

    public final AnnotatedString highlight(String code, String language) {
        long j;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(language, "language");
        int i = 1;
        AnnotatedString.Builder $this$highlight_u24lambda_u240 = new AnnotatedString.Builder(0, 1, null);
        if (language.length() == 0) {
            $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(defaultColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
            $this$highlight_u24lambda_u240.append(code);
            $this$highlight_u24lambda_u240.pop();
        } else {
            for (MatchResult match : Regex.findAll$default(TOKEN_REGEX, code, 0, 2, null)) {
                MatchGroup matchGroup = match.getGroups().get(i);
                String comment = matchGroup != null ? matchGroup.getValue() : null;
                MatchGroup matchGroup2 = match.getGroups().get(2);
                String string = matchGroup2 != null ? matchGroup2.getValue() : null;
                MatchGroup matchGroup3 = match.getGroups().get(3);
                String number = matchGroup3 != null ? matchGroup3.getValue() : null;
                MatchGroup matchGroup4 = match.getGroups().get(4);
                String word = matchGroup4 != null ? matchGroup4.getValue() : null;
                MatchGroup matchGroup5 = match.getGroups().get(5);
                String other = matchGroup5 != null ? matchGroup5.getValue() : null;
                if (comment != null) {
                    $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(commentColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                    $this$highlight_u24lambda_u240.append(comment);
                    $this$highlight_u24lambda_u240.pop();
                    i = 1;
                } else if (string != null) {
                    $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(stringColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                    $this$highlight_u24lambda_u240.append(string);
                    $this$highlight_u24lambda_u240.pop();
                    i = 1;
                } else if (number != null) {
                    $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(numberColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                    $this$highlight_u24lambda_u240.append(number);
                    $this$highlight_u24lambda_u240.pop();
                    i = 1;
                } else if (word != null) {
                    if (commonKeywords.contains(word)) {
                        j = keywordColor;
                    } else {
                        j = (typeKeywords.contains(word) || Character.isUpperCase(StringsKt.first(word))) ? typeColor : defaultColor;
                    }
                    long color = j;
                    $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(color, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                    $this$highlight_u24lambda_u240.append(word);
                    $this$highlight_u24lambda_u240.pop();
                    i = 1;
                } else if (other == null) {
                    i = 1;
                } else {
                    $this$highlight_u24lambda_u240.pushStyle(new SpanStyle(defaultColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null));
                    $this$highlight_u24lambda_u240.append(other);
                    $this$highlight_u24lambda_u240.pop();
                    i = 1;
                }
            }
        }
        return $this$highlight_u24lambda_u240.toAnnotatedString();
    }
}
