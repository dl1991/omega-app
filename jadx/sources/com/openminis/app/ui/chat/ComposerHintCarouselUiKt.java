package com.openminis.app.ui.chat;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import com.openminis.app.R;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ComposerHintCarouselUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\t\u001a/\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0015\u001a\u00020\u00162\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0002\u0010\u001a\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0004\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"contextUsagePageText", "Landroidx/compose/ui/text/AnnotatedString;", "hint", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "page", "Lcom/openminis/app/ui/chat/UsageHintPage;", "(Lcom/openminis/app/ui/chat/ContextUsageHint;Lcom/openminis/app/ui/chat/UsageHintPage;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "contextUsageSpokenText", "", "(Lcom/openminis/app/ui/chat/ContextUsageHint;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "UsageHintPageText", "", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "color", "Landroidx/compose/ui/graphics/Color;", "UsageHintPageText-g9PN2Kc", "(Lcom/openminis/app/ui/chat/ContextUsageHint;Lcom/openminis/app/ui/chat/UsageHintPage;JJLandroidx/compose/runtime/Composer;I)V", "MIN_FIT_SCALE", "", "FIT_STEP", "rememberHintCarouselPage", "", "composerEmpty", "", "screenReaderOn", "(Lcom/openminis/app/ui/chat/ContextUsageHint;ZZLandroidx/compose/runtime/Composer;I)I", "app_githubDebug", "scale", "ready"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ComposerHintCarouselUiKt {
    private static final float FIT_STEP = 0.05f;
    private static final float MIN_FIT_SCALE = 0.75f;

    /* JADX INFO: compiled from: ComposerHintCarouselUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UsageHintPage.values().length];
            try {
                iArr[UsageHintPage.CONTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UsageHintPage.QUOTA.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageHintPageText_g9PN2Kc$lambda$14(ContextUsageHint contextUsageHint, UsageHintPage usageHintPage, long j, long j2, int i, Composer composer, int i2) {
        m10645UsageHintPageTextg9PN2Kc(contextUsageHint, usageHintPage, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final AnnotatedString contextUsagePageText(ContextUsageHint hint, UsageHintPage page, Composer $composer, int $changed) {
        String size;
        AnnotatedString annotatedString;
        int start;
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(page, "page");
        $composer.startReplaceGroup(247598366);
        ComposerKt.sourceInformation($composer, "C(contextUsagePageText):ComposerHintCarouselUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(247598366, $changed, -1, "com.openminis.app.ui.chat.contextUsagePageText (ComposerHintCarouselUi.kt:36)");
        }
        int start2 = 1;
        switch (WhenMappings.$EnumSwitchMapping$0[page.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(1854919261);
                ComposerKt.sourceInformation($composer, "41@1804L63,42@1911L24");
                String percent = (String) CollectionsKt.getOrNull(hint.getHighlights(), 0);
                if (percent == null) {
                    percent = "";
                }
                String str = (String) CollectionsKt.getOrNull(hint.getHighlights(), 1);
                size = str != null ? str : "";
                String context = StringResources_androidKt.stringResource(R.string.chat_context_usage_hint, new Object[]{percent, size}, $composer, 0);
                long color = ContextUsageColors.INSTANCE.m10651textHighlightXeAY9LY(hint.getTier(), $composer, 48);
                AnnotatedString.Builder $this$contextUsagePageText_u24lambda_u240 = new AnnotatedString.Builder(0, 1, null);
                $this$contextUsagePageText_u24lambda_u240.append(context);
                for (String segment : hint.getHighlights()) {
                    if ((segment.length() == 0 ? start2 : 0) == 0) {
                        int start3 = StringsKt.indexOf$default((CharSequence) context, segment, 0, false, 6, (Object) null);
                        if (start3 >= 0) {
                            $this$contextUsagePageText_u24lambda_u240.addStyle(new SpanStyle(color, 0L, FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null), start3, start3 + segment.length());
                            $this$contextUsagePageText_u24lambda_u240 = $this$contextUsagePageText_u24lambda_u240;
                            start2 = 1;
                        } else {
                            start2 = 1;
                        }
                    } else {
                        start2 = 1;
                    }
                }
                annotatedString = $this$contextUsagePageText_u24lambda_u240.toAnnotatedString();
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(1855650675);
                ComposerKt.sourceInformation($composer, "55@2492L29");
                String quotaText = hint.getQuotaText();
                size = quotaText != null ? quotaText : "";
                String quota = size;
                long color2 = ContextUsageColors.INSTANCE.m10651textHighlightXeAY9LY(hint.getQuotaTier(), $composer, 48);
                AnnotatedString.Builder $this$contextUsagePageText_u24lambda_u241 = new AnnotatedString.Builder(0, 1, null);
                $this$contextUsagePageText_u24lambda_u241.append(quota);
                String q = hint.getQuotaHighlight();
                String str2 = q;
                if (str2 != null && str2.length() != 0) {
                    start2 = 0;
                }
                if (start2 == 0 && hint.getQuotaTier() != ContextUsage.Tier.NORMAL && (start = StringsKt.indexOf$default((CharSequence) quota, q, 0, false, 6, (Object) null)) >= 0) {
                    $this$contextUsagePageText_u24lambda_u241.addStyle(new SpanStyle(color2, 0L, FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null), start, q.length() + start);
                }
                annotatedString = $this$contextUsagePageText_u24lambda_u241.toAnnotatedString();
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-78712055);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return annotatedString;
    }

    public static final String contextUsageSpokenText(ContextUsageHint hint, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        $composer.startReplaceGroup(-649694490);
        ComposerKt.sourceInformation($composer, "C(contextUsageSpokenText)*73@3224L29:ComposerHintCarouselUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-649694490, $changed, -1, "com.openminis.app.ui.chat.contextUsageSpokenText (ComposerHintCarouselUi.kt:71)");
        }
        ArrayList parts = new ArrayList(2);
        for (UsageHintPage p : ComposerHintCarouselKt.pages(hint)) {
            parts.add(contextUsagePageText(hint, p, $composer, $changed & 14).getText());
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(parts, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strJoinToString$default;
    }

    /* JADX INFO: renamed from: UsageHintPageText-g9PN2Kc, reason: not valid java name */
    public static final void m10645UsageHintPageTextg9PN2Kc(final ContextUsageHint hint, final UsageHintPage page, final long fontSize, final long color, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(page, "page");
        Composer $composer2 = $composer.startRestartGroup(1447707359);
        ComposerKt.sourceInformation($composer2, "C(UsageHintPageText)P(2,3,1:c#ui.unit.TextUnit,0:c#ui.graphics.Color)86@3777L32,87@3827L28,88@3873L57,89@3948L55,105@4487L31,106@4548L28,97@4208L226,90@4008L575:ComposerHintCarouselUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(hint) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(page) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(fontSize) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(color) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1447707359, $dirty2, -1, "com.openminis.app.ui.chat.UsageHintPageText (ComposerHintCarouselUi.kt:85)");
            }
            AnnotatedString text = contextUsagePageText(hint, page, $composer2, ($dirty2 & 14) | ($dirty2 & 112));
            final String spoken = contextUsageSpokenText(hint, $composer2, $dirty2 & 14);
            Object text2 = text.getText();
            $composer2.startReplaceGroup(863329419);
            ComposerKt.sourceInformation($composer2, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(text2) | (($dirty2 & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableFloatState scale$delegate = (MutableFloatState) it$iv;
            $composer2.endReplaceGroup();
            Object text3 = text.getText();
            $composer2.startReplaceGroup(863331817);
            ComposerKt.sourceInformation($composer2, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(text3) | (($dirty2 & 896) == 256);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState ready$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            float other$iv = UsageHintPageText_g9PN2Kc$lambda$3(scale$delegate);
            TextUnitKt.m8153checkArithmeticR2X_6o(fontSize);
            long jPack = TextUnitKt.pack(TextUnit.m8138getRawTypeimpl(fontSize), TextUnit.m8140getValueimpl(fontSize) * other$iv);
            int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer2.startReplaceGroup(863349041);
            ComposerKt.sourceInformation($composer2, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(spoken);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposerHintCarouselUiKt.UsageHintPageText_g9PN2Kc$lambda$9$lambda$8(spoken, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion, false, (Function1) it$iv3, 1, null);
            $composer2.startReplaceGroup(863350990);
            ComposerKt.sourceInformation($composer2, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(ready$delegate);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposerHintCarouselUiKt.UsageHintPageText_g9PN2Kc$lambda$11$lambda$10(ready$delegate, (ContentDrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(modifierSemantics$default, (Function1) it$iv4);
            $composer2.startReplaceGroup(863340308);
            ComposerKt.sourceInformation($composer2, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(scale$delegate) | $composer2.changed(ready$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposerHintCarouselUiKt.UsageHintPageText_g9PN2Kc$lambda$13$lambda$12(scale$delegate, ready$delegate, (TextLayoutResult) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            TextKt.m3226TextIbK3jfQ(text, modifierDrawWithContent, color, jPack, null, null, null, 0L, null, null, 0L, iM7854getEllipsisgIe3tQ8, false, 1, 0, null, (Function1) it$iv5, null, $composer2, ($dirty2 >> 3) & 896, 3504, 182256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ComposerHintCarouselUiKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComposerHintCarouselUiKt.UsageHintPageText_g9PN2Kc$lambda$14(hint, page, fontSize, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float UsageHintPageText_g9PN2Kc$lambda$3(MutableFloatState $scale$delegate) {
        MutableFloatState $this$getValue$iv = $scale$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    private static final boolean UsageHintPageText_g9PN2Kc$lambda$6(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void UsageHintPageText_g9PN2Kc$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageHintPageText_g9PN2Kc$lambda$13$lambda$12(MutableFloatState $scale$delegate, MutableState $ready$delegate, TextLayoutResult layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (!layout.getHasVisualOverflow() || UsageHintPageText_g9PN2Kc$lambda$3($scale$delegate) <= 0.75f) {
            UsageHintPageText_g9PN2Kc$lambda$7($ready$delegate, true);
        } else {
            $scale$delegate.setFloatValue(RangesKt.coerceAtLeast(UsageHintPageText_g9PN2Kc$lambda$3($scale$delegate) - 0.05f, 0.75f));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageHintPageText_g9PN2Kc$lambda$9$lambda$8(String $spoken, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $spoken);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageHintPageText_g9PN2Kc$lambda$11$lambda$10(MutableState $ready$delegate, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        if (UsageHintPageText_g9PN2Kc$lambda$6($ready$delegate)) {
            drawWithContent.drawContent();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    public static final int rememberHintCarouselPage(ContextUsageHint hint, boolean composerEmpty, boolean screenReaderOn, Composer $composer, int $changed) {
        boolean z;
        List<UsageHintPage> listPages;
        $composer.startReplaceGroup(-479143936);
        ComposerKt.sourceInformation($composer, "C(rememberHintCarouselPage)P(1)121@5118L35,122@5170L33,128@5435L7,129@5538L399,129@5447L490:ComposerHintCarouselUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-479143936, $changed, -1, "com.openminis.app.ui.chat.rememberHintCarouselPage (ComposerHintCarouselUi.kt:120)");
        }
        $composer.startReplaceGroup(-2114093256);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new ComposerHintCarousel();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        ComposerHintCarousel carousel = (ComposerHintCarousel) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-2114091594);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        MutableIntState page$delegate = (MutableIntState) it$iv2;
        $composer.endReplaceGroup();
        if (hint != null && hint.getGeneration() != carousel.getGeneration()) {
            carousel.adopt(hint.getGeneration());
            page$delegate.setIntValue(carousel.getPage());
        }
        int pageCount = (hint == null || (listPages = ComposerHintCarouselKt.pages(hint)) == null) ? 0 : listPages.size();
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd($composer);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume;
        Object[] objArr = {hint != null ? Integer.valueOf(hint.getGeneration()) : null, Integer.valueOf(pageCount), Boolean.valueOf(composerEmpty), Boolean.valueOf(screenReaderOn), lifecycleOwner};
        $composer.startReplaceGroup(-2114079452);
        ComposerKt.sourceInformation($composer, "CC(remember):ComposerHintCarouselUi.kt#9igjgp");
        boolean zChangedInstance = $composer.changedInstance(carousel) | $composer.changed(pageCount) | $composer.changedInstance(hint);
        boolean z2 = true;
        if ((($changed & 112) ^ 48) > 32 && $composer.changed(composerEmpty)) {
            z = true;
        } else if (($changed & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = zChangedInstance | z;
        if ((($changed & 896) ^ 384) <= 256 || !$composer.changed(screenReaderOn)) {
            if (($changed & 384) != 256) {
                z2 = false;
            }
        }
        boolean invalid$iv = z3 | z2 | $composer.changedInstance(lifecycleOwner);
        Object value$iv3 = $composer.rememberedValue();
        if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new ComposerHintCarouselUiKt$rememberHintCarouselPage$1$1(carousel, pageCount, hint, composerEmpty, screenReaderOn, lifecycleOwner, page$delegate, null);
            $composer.updateRememberedValue(value$iv3);
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer, 0);
        int iRememberHintCarouselPage$lambda$17 = hint == null ? 0 : rememberHintCarouselPage$lambda$17(page$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return iRememberHintCarouselPage$lambda$17;
    }

    private static final int rememberHintCarouselPage$lambda$17(MutableIntState $page$delegate) {
        MutableIntState $this$getValue$iv = $page$delegate;
        return $this$getValue$iv.getIntValue();
    }
}
