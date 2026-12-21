package com.openminis.app.ui.chat.search;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ChatSearchHighlights.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0000\u001a'\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\u0010\u001c\u001a\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0002\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0002\u0010 \u001a0\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00062\u0011\u0010&\u001a\r\u0012\u0004\u0012\u00020\"0'¢\u0006\u0002\b(H\u0001¢\u0006\u0002\u0010)\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004\"\u0016\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\"\u0016\u0010\r\u001a\u00020\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000b¨\u0006*"}, d2 = {"LocalChatSearchHighlight", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "getLocalChatSearchHighlight", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalChatSearchRow", "", "getLocalChatSearchRow", "ChatSearchMatchBackground", "Landroidx/compose/ui/graphics/Color;", "getChatSearchMatchBackground", "()J", "J", "ChatSearchCurrentBackground", "getChatSearchCurrentBackground", "applyChatSearchHighlight", "Landroidx/compose/ui/text/AnnotatedString;", "text", "key", "Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;", "highlight", "match", "Landroidx/compose/ui/text/SpanStyle;", "current", "offset", "", "rememberChatSearchHighlighted", "field", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "chatSearchFieldIsCurrent", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Z", "ChatSearchRowScope", "", "controller", "Lcom/openminis/app/ui/chat/search/ChatSearchController;", "rowKey", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/openminis/app/ui/chat/search/ChatSearchController;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatSearchHighlightsKt {
    private static final ProvidableCompositionLocal<ChatSearchHighlight> LocalChatSearchHighlight = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchHighlightsKt$$ExternalSyntheticLambda1
        public final Object invoke() {
            return ChatSearchHighlightsKt.LocalChatSearchHighlight$lambda$0();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<String> LocalChatSearchRow = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchHighlightsKt$$ExternalSyntheticLambda2
        public final Object invoke() {
            return ChatSearchHighlightsKt.LocalChatSearchRow$lambda$1();
        }
    }, 1, (Object) null);
    private static final long ChatSearchMatchBackground = ColorKt.Color(1728042506);
    private static final long ChatSearchCurrentBackground = ColorKt.Color(3439304458L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchRowScope$lambda$6(ChatSearchController chatSearchController, String str, Function2 function2, int i, Composer composer, int i2) {
        ChatSearchRowScope(chatSearchController, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatSearchHighlight LocalChatSearchHighlight$lambda$0() {
        return ChatSearchHighlight.INSTANCE.getNONE();
    }

    public static final ProvidableCompositionLocal<ChatSearchHighlight> getLocalChatSearchHighlight() {
        return LocalChatSearchHighlight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocalChatSearchRow$lambda$1() {
        return null;
    }

    public static final ProvidableCompositionLocal<String> getLocalChatSearchRow() {
        return LocalChatSearchRow;
    }

    public static final long getChatSearchMatchBackground() {
        return ChatSearchMatchBackground;
    }

    public static final long getChatSearchCurrentBackground() {
        return ChatSearchCurrentBackground;
    }

    public static /* synthetic */ AnnotatedString applyChatSearchHighlight$default(AnnotatedString annotatedString, ChatSearchUnitKey chatSearchUnitKey, ChatSearchHighlight chatSearchHighlight, SpanStyle spanStyle, SpanStyle spanStyle2, int i, int i2, Object obj) {
        return applyChatSearchHighlight(annotatedString, chatSearchUnitKey, chatSearchHighlight, (i2 & 8) != 0 ? new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, ChatSearchMatchBackground, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63487, (DefaultConstructorMarker) null) : spanStyle, (i2 & 16) != 0 ? new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, ChatSearchCurrentBackground, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63487, (DefaultConstructorMarker) null) : spanStyle2, (i2 & 32) != 0 ? 0 : i);
    }

    public static final AnnotatedString applyChatSearchHighlight(AnnotatedString text, ChatSearchUnitKey key, ChatSearchHighlight highlight, SpanStyle match, SpanStyle current, int offset) {
        int i = offset;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(match, "match");
        Intrinsics.checkNotNullParameter(current, "current");
        int count = highlight.count(key);
        if (count <= 0 || i > text.length()) {
            return text;
        }
        String searchable = ChatSearchMarkdown.INSTANCE.searchable(text).substring(i);
        Intrinsics.checkNotNullExpressionValue(searchable, "substring(...)");
        List<IntRange> listRanges = ChatSearchMatcher.INSTANCE.ranges(highlight.getQuery(), searchable, count);
        if (listRanges.isEmpty()) {
            return text;
        }
        int currentOrdinal = highlight.currentOrdinal(key);
        AnnotatedString.Builder $this$applyChatSearchHighlight_u24lambda_u243 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
        $this$applyChatSearchHighlight_u24lambda_u243.append(text);
        List<IntRange> $this$forEachIndexed$iv = listRanges;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IntRange r = (IntRange) item$iv;
            int i2 = index$iv;
            $this$applyChatSearchHighlight_u24lambda_u243.addStyle(i2 == currentOrdinal ? current : match, i + r.getFirst(), i + r.getLast() + 1);
            i = offset;
            index$iv = index$iv2;
        }
        return $this$applyChatSearchHighlight_u24lambda_u243.toAnnotatedString();
    }

    public static final AnnotatedString rememberChatSearchHighlighted(String text, String field, int offset, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(field, "field");
        $composer.startReplaceGroup(-1664317013);
        ComposerKt.sourceInformation($composer, "C(rememberChatSearchHighlighted)P(2)60@2737L7,61@2782L7,62@2801L203:ChatSearchHighlights.kt#togkyu");
        int offset2 = (i & 4) != 0 ? 0 : offset;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1664317013, $changed, -1, "com.openminis.app.ui.chat.search.rememberChatSearchHighlighted (ChatSearchHighlights.kt:59)");
        }
        CompositionLocal this_$iv = LocalChatSearchRow;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        String row = (String) objConsume;
        CompositionLocal this_$iv2 = LocalChatSearchHighlight;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(this_$iv2);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ChatSearchHighlight h = (ChatSearchHighlight) objConsume2;
        $composer.startReplaceGroup(-285995555);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatSearchHighlights.kt#9igjgp");
        boolean invalid$iv = (((($changed & 14) ^ 6) > 4 && $composer.changed(text)) || ($changed & 6) == 4) | $composer.changed(row) | (((($changed & 112) ^ 48) > 32 && $composer.changed(field)) || ($changed & 48) == 32) | $composer.changed(h) | (((($changed & 896) ^ 384) > 256 && $composer.changed(offset2)) || ($changed & 384) == 256);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
            AnnotatedString base = new AnnotatedString(text, (List) null, 2, (DefaultConstructorMarker) null);
            value$iv = row == null ? base : applyChatSearchHighlight$default(base, new ChatSearchUnitKey(row, field), h, null, null, offset2, 24, null);
            $composer.updateRememberedValue(value$iv);
        }
        AnnotatedString annotatedString = (AnnotatedString) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return annotatedString;
    }

    public static final AnnotatedString rememberChatSearchHighlighted(AnnotatedString text, String field, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(text, "text");
        $composer.startReplaceGroup(-789080656);
        ComposerKt.sourceInformation($composer, "C(rememberChatSearchHighlighted)P(1)71@3237L7,72@3282L7,74@3378L98:ChatSearchHighlights.kt#togkyu");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-789080656, $changed, -1, "com.openminis.app.ui.chat.search.rememberChatSearchHighlighted (ChatSearchHighlights.kt:70)");
        }
        CompositionLocal this_$iv = LocalChatSearchRow;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        String row = (String) objConsume;
        CompositionLocal this_$iv2 = LocalChatSearchHighlight;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(this_$iv2);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ChatSearchHighlight h = (ChatSearchHighlight) objConsume2;
        if (row == null || field == null || h.getCountByUnit().isEmpty()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return text;
        }
        $composer.startReplaceGroup(-285977196);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatSearchHighlights.kt#9igjgp");
        boolean invalid$iv = (((($changed & 14) ^ 6) > 4 && $composer.changed(text)) || ($changed & 6) == 4) | $composer.changed(row) | (((($changed & 112) ^ 48) > 32 && $composer.changed(field)) || ($changed & 48) == 32) | $composer.changed(h);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
            value$iv = applyChatSearchHighlight$default(text, new ChatSearchUnitKey(row, field), h, null, null, 0, 56, null);
            $composer.updateRememberedValue(value$iv);
        }
        AnnotatedString annotatedString = (AnnotatedString) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return annotatedString;
    }

    public static final boolean chatSearchFieldIsCurrent(String field, Composer $composer, int $changed) {
        $composer.startReplaceGroup(1451020513);
        ComposerKt.sourceInformation($composer, "C(chatSearchFieldIsCurrent)80@3681L7,82@3777L7:ChatSearchHighlights.kt#togkyu");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1451020513, $changed, -1, "com.openminis.app.ui.chat.search.chatSearchFieldIsCurrent (ChatSearchHighlights.kt:79)");
        }
        CompositionLocal this_$iv = LocalChatSearchRow;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        String row = (String) objConsume;
        if (row == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return false;
        }
        if (field == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return false;
        }
        CompositionLocal this_$iv2 = LocalChatSearchHighlight;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(this_$iv2);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ChatSearchMatch current = ((ChatSearchHighlight) objConsume2).getCurrent();
        boolean zAreEqual = Intrinsics.areEqual(current != null ? current.getKey() : null, new ChatSearchUnitKey(row, field));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return zAreEqual;
    }

    public static final void ChatSearchRowScope(final ChatSearchController controller, final String rowKey, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(rowKey, "rowKey");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(47669529);
        ComposerKt.sourceInformation($composer2, "C(ChatSearchRowScope)P(1,2)93@4276L166:ChatSearchHighlights.kt#togkyu");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(controller) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(rowKey) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(47669529, $dirty, -1, "com.openminis.app.ui.chat.search.ChatSearchRowScope (ChatSearchHighlights.kt:92)");
            }
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{LocalChatSearchHighlight.provides(controller.getHighlight()), LocalChatSearchRow.provides(rowKey)}, function2, $composer2, ProvidedValue.$stable | (($dirty >> 3) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.search.ChatSearchHighlightsKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSearchHighlightsKt.ChatSearchRowScope$lambda$6(controller, rowKey, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
