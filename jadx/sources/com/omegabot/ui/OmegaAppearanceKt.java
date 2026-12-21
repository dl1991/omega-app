package com.omegabot.ui;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import com.google.protobuf.DescriptorProtos;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaAppearance.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\"\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\u0016\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020#0\"X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u0013X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"OmegaAppearancePage", "", "onBack", "Lkotlin/Function0;", "onMore", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PREVIEW_NAV", "", "Lcom/omegabot/ui/OmegaGlyphDef;", "getPREVIEW_NAV", "()Ljava/util/List;", "PREVIEW_COMMON", "getPREVIEW_COMMON", "IconStylePreview", "style", "Lcom/omegabot/ui/OmegaIconStyle;", "(Lcom/omegabot/ui/OmegaIconStyle;Landroidx/compose/runtime/Composer;I)V", "FontTag", "text", "", "color", "Landroidx/compose/ui/graphics/Color;", "FontTag-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "Radio", "on", "", "(ZLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "curSkin", "Lcom/omegabot/ui/OmegaSkin;", "selFont", "Lcom/omegabot/ui/OmegaUiFont;", NotificationCompat.CATEGORY_STATUS, "", "Lcom/omegabot/ui/OmegaFonts$Status;", "scale", "", "curNav", "Lcom/omegabot/ui/OmegaNavStyle;", "curIcons", "curChat", "Lcom/omegabot/ui/OmegaChatColor;", "curScene", "Lcom/omegabot/ui/OmegaScene;", "anchor", "drag", "tabBarOn"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaAppearanceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FontTag_RPmYEkk$lambda$22(String str, long j, int i, Composer composer, int i2) {
        m9104FontTagRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconStylePreview$lambda$21(OmegaIconStyle omegaIconStyle, int i, Composer composer, int i2) {
        IconStylePreview(omegaIconStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAppearancePage$lambda$14(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        OmegaAppearancePage(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radio$lambda$24(boolean z, int i, Composer composer, int i2) {
        Radio(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OmegaAppearancePage(final Function0<Unit> onBack, Function0<Unit> onMore, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onMore, "onMore");
        Composer $composer3 = $composer.startRestartGroup(-1069469794);
        ComposerKt.sourceInformation($composer3, "C(OmegaAppearancePage)59@2672L7,60@2707L7,61@2731L24,62@2760L66,63@2862L16,64@2918L16,65@2971L16,66@3022L16,67@3077L16,68@3098L45,69@3185L16,70@3206L77,71@3329L16,72@3388L16,74@3519L21,75@3559L40,76@3651L16,77@3695L195,77@3672L218,84@3945L18721,84@3896L18770:OmegaAppearance.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onMore) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function0 = onMore;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069469794, $dirty2, -1, "com.omegabot.ui.OmegaAppearancePage (OmegaAppearance.kt:58)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-824125417);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaAppearance.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(ctx);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                OmegaFonts.INSTANCE.init(ctx);
                OmegaNavPrefs.INSTANCE.init(ctx);
                $composer3.updateRememberedValue(0);
                it$iv = 0;
            }
            ((Number) it$iv).intValue();
            $composer3.endReplaceGroup();
            State curSkin$delegate = SnapshotStateKt.collectAsState(OmegaPrefs.INSTANCE.getSkin(), null, $composer3, 0, 1);
            State selFont$delegate = SnapshotStateKt.collectAsState(OmegaFonts.INSTANCE.getSelected(), null, $composer3, 0, 1);
            State status$delegate = SnapshotStateKt.collectAsState(OmegaFonts.INSTANCE.getStatus(), null, $composer3, 0, 1);
            State scale$delegate = SnapshotStateKt.collectAsState(OmegaFonts.INSTANCE.getScale(), null, $composer3, 0, 1);
            State curNav$delegate = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getStyle(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-824114622);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaAppearance.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(ctx);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                OmegaIconPrefs.INSTANCE.init(ctx);
                $composer3.updateRememberedValue(0);
                it$iv2 = 0;
            }
            ((Number) it$iv2).intValue();
            $composer3.endReplaceGroup();
            State curIcons$delegate = SnapshotStateKt.collectAsState(OmegaIconPrefs.INSTANCE.getStyle(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-824111134);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaAppearance.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(ctx);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                OmegaChatColorPrefs.INSTANCE.init(ctx);
                OmegaScenePrefs.INSTANCE.init(ctx);
                $composer3.updateRememberedValue(0);
                it$iv3 = 0;
            }
            ((Number) it$iv3).intValue();
            $composer3.endReplaceGroup();
            State curChat$delegate = SnapshotStateKt.collectAsState(OmegaChatColorPrefs.INSTANCE.getColor(), null, $composer3, 0, 1);
            State curScene$delegate = SnapshotStateKt.collectAsState(OmegaScenePrefs.INSTANCE.getScene(), null, $composer3, 0, 1);
            ScrollState scroll = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            $composer3.startReplaceGroup(-824099875);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaAppearance.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Map) new LinkedHashMap();
                $composer3.updateRememberedValue(value$iv);
                it$iv4 = value$iv;
            }
            Map anchors = (Map) it$iv4;
            $composer3.endReplaceGroup();
            State anchor$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getAppearanceAnchor(), null, $composer3, 0, 1);
            String strOmegaAppearancePage$lambda$12 = OmegaAppearancePage$lambda$12(anchor$delegate);
            $composer3.startReplaceGroup(-824095368);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaAppearance.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(anchor$delegate) | $composer3.changedInstance(anchors) | $composer3.changed(scroll);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaAppearanceKt$OmegaAppearancePage$4$1(anchors, anchor$delegate, scroll, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv5 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strOmegaAppearancePage$lambda$12, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            function0 = onMore;
            OmegaFormKt.OmegaPageScaffold("外观", onBack, null, ComposableLambdaKt.rememberComposableLambda(-1209525738, true, new AnonymousClass5(scroll, anchors, s, ctx, curSkin$delegate, curChat$delegate, curScene$delegate, curIcons$delegate, scope, status$delegate, selFont$delegate, scale$delegate, curNav$delegate, onMore), $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaAppearanceKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaAppearanceKt.OmegaAppearancePage$lambda$14(onBack, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaSkin OmegaAppearancePage$lambda$1(State<OmegaSkin> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaSkin) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaUiFont OmegaAppearancePage$lambda$2(State<? extends OmegaUiFont> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaUiFont) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<OmegaUiFont, OmegaFonts.Status> OmegaAppearancePage$lambda$3(State<? extends Map<OmegaUiFont, ? extends OmegaFonts.Status>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float OmegaAppearancePage$lambda$4(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaNavStyle OmegaAppearancePage$lambda$5(State<? extends OmegaNavStyle> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaNavStyle) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaIconStyle OmegaAppearancePage$lambda$7(State<? extends OmegaIconStyle> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaIconStyle) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaChatColor OmegaAppearancePage$lambda$9(State<? extends OmegaChatColor> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaChatColor) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaScene OmegaAppearancePage$lambda$10(State<? extends OmegaScene> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaScene) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaAppearancePage$lambda$12(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaAppearance.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Map<String, Integer> $anchors;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ State<OmegaChatColor> $curChat$delegate;
        final /* synthetic */ State<OmegaIconStyle> $curIcons$delegate;
        final /* synthetic */ State<OmegaNavStyle> $curNav$delegate;
        final /* synthetic */ State<OmegaScene> $curScene$delegate;
        final /* synthetic */ State<OmegaSkin> $curSkin$delegate;
        final /* synthetic */ Function0<Unit> $onMore;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ State<Float> $scale$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ ScrollState $scroll;
        final /* synthetic */ State<OmegaUiFont> $selFont$delegate;
        final /* synthetic */ State<Map<OmegaUiFont, OmegaFonts.Status>> $status$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(ScrollState scrollState, Map<String, Integer> map, OmegaSkin omegaSkin, Context context, State<OmegaSkin> state, State<? extends OmegaChatColor> state2, State<? extends OmegaScene> state3, State<? extends OmegaIconStyle> state4, CoroutineScope coroutineScope, State<? extends Map<OmegaUiFont, ? extends OmegaFonts.Status>> state5, State<? extends OmegaUiFont> state6, State<Float> state7, State<? extends OmegaNavStyle> state8, Function0<Unit> function0) {
            this.$scroll = scrollState;
            this.$anchors = map;
            this.$s = omegaSkin;
            this.$ctx = context;
            this.$curSkin$delegate = state;
            this.$curChat$delegate = state2;
            this.$curScene$delegate = state3;
            this.$curIcons$delegate = state4;
            this.$scope = coroutineScope;
            this.$status$delegate = state5;
            this.$selFont$delegate = state6;
            this.$scale$delegate = state7;
            this.$curNav$delegate = state8;
            this.$onMore = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            String str;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            Function0<ComposeUiNode> function5;
            Function0<ComposeUiNode> function6;
            Function0<ComposeUiNode> function7;
            Function0<ComposeUiNode> function8;
            Function0<ComposeUiNode> function9;
            Function0<ComposeUiNode> function10;
            Function0<ComposeUiNode> function11;
            Function0<ComposeUiNode> function12;
            Function0<ComposeUiNode> function13;
            Object value$iv;
            Function0<ComposeUiNode> function14;
            Function0<ComposeUiNode> function15;
            Function0<ComposeUiNode> function16;
            Function0<ComposeUiNode> function17;
            Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
            ComposerKt.sourceInformation($composer, "C85@3955L18705:OmegaAppearance.kt#ekthvz");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1209525738, $changed, -1, "com.omegabot.ui.OmegaAppearancePage.<anonymous> (OmegaAppearance.kt:85)");
            }
            Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$scroll, false, null, false, 14, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null);
            Map<String, Integer> map = this.$anchors;
            final OmegaSkin omegaSkin = this.$s;
            final Context context = this.$ctx;
            State<OmegaSkin> state = this.$curSkin$delegate;
            State<OmegaChatColor> state2 = this.$curChat$delegate;
            State<OmegaScene> state3 = this.$curScene$delegate;
            State<OmegaIconStyle> state4 = this.$curIcons$delegate;
            CoroutineScope coroutineScope = this.$scope;
            State<Map<OmegaUiFont, OmegaFonts.Status>> state5 = this.$status$delegate;
            State<OmegaUiFont> state6 = this.$selFont$delegate;
            State<Float> state7 = this.$scale$delegate;
            State<OmegaNavStyle> state8 = this.$curNav$delegate;
            final Function0<Unit> function18 = this.$onMore;
            String str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            String str5 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            Composer $composer2 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer2, -1156161515, "C87@4095L23,88@4161L21,88@4131L1597,108@5862L53,108@5806L110,109@5992L1812,109@5929L1875,137@7852L25,138@7920L21,138@7890L1215,154@9118L128,157@9342L54,157@9286L111,158@9410L26,159@9449L30,160@9492L2183,189@11688L266,195@11992L23,196@12118L3278,196@12028L3368,243@15409L287,249@15736L25,250@15837L1189,250@15774L1252,270@17118L53,270@17064L108,271@17275L2525,271@17185L2615,310@19894L52,310@19839L108,312@20103L16,313@20195L563,313@20132L626,322@20771L30,323@20814L1596,348@22423L30,349@22529L121,349@22466L184:OmegaAppearance.kt#ekthvz");
            OmegaFormKt.OmegaSectionTitle("皮肤", null, null, null, $composer2, 6, 14);
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            int i4 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -881593061, "C:OmegaAppearance.kt#ekthvz");
            $composer2.startReplaceGroup(2049771961);
            ComposerKt.sourceInformation($composer2, "*91@4474L31,91@4385L1311");
            Iterable $this$forEach$iv = OmegaSkins.INSTANCE.getAll();
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (true) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                str = "CC(remember):OmegaAppearance.kt#9igjgp";
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                int $i$f$forEach2 = $i$f$forEach;
                final OmegaSkin sk = (OmegaSkin) element$iv;
                Modifier materialized$iv$iv3 = materialized$iv$iv2;
                State<OmegaSkin> state9 = state;
                boolean sel = Intrinsics.areEqual(sk.getId(), OmegaAppearanceKt.OmegaAppearancePage$lambda$1(state).getId());
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Modifier.Companion companion = Modifier.INSTANCE;
                int i5 = i4;
                $composer2.startReplaceGroup(1552068912);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaAppearance.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(context) | $composer2.changed(sk);
                int $changed3 = $changed2;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$5$lambda$4$lambda$1$lambda$0(context, sk);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv2 = OmegaMotionKt.pressable$default(companion, false, false, (Function0) it$iv, 3, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, str2);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                int $changed$iv$iv$iv4 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, centerHorizontally, $composer2, $changed$iv$iv$iv4);
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                String str6 = str2;
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Context context2 = context;
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function16 = constructor3;
                    $composer2.createNode(function16);
                } else {
                    function16 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Composer $composer3 = $composer2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, str5);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i7 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1940840254, "C92@4533L915,101@5473L29,102@5527L147:OmegaAppearance.kt#ekthvz");
                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(ClipKt.clip(SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(76), Dp.m7946constructorimpl(78)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(18))), sel ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl(0), sel ? omegaSkin.m9377getAccent0d7_KjU() : Color.INSTANCE.m5238getTransparent0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(18))), sel ? Dp.m7946constructorimpl(4) : Dp.m7946constructorimpl(0)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(15))), sk.m9380getBg0d7_KjU(), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), sk.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(15))), Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
                String str7 = str5;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function17 = constructor4;
                    $composer2.createNode(function17);
                } else {
                    function17 = constructor4;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
                String str8 = str4;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i9 = ((0 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u2442_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u242 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1724954721, "C98@5049L144,99@5222L200:OmegaAppearance.kt#ekthvz");
                Modifier modifierClip = ClipKt.clip(SizeKt.m889sizeVpY3zN4($this$invoke_u24lambda_u2442_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u242.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(6)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(3)));
                long jM9385getInk20d7_KjU = sk.m9385getInk20d7_KjU();
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), null, 2, null), $composer2, 0);
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$invoke_u24lambda_u2442_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u242.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), Dp.m7946constructorimpl(12)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Brush.Companion.m5151horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(sk.m9377getAccent0d7_KjU()), Color.m5193boximpl(sk.m9378getAccent20d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer2, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                String name = sk.getName();
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                FontWeight.Companion companion2 = FontWeight.INSTANCE;
                TextKt.m3225Text4IGK_g(name, (Modifier) null, sel ? omegaSkin.m9384getInk0d7_KjU() : omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : sel ? companion2.getSemiBold() : companion2.getNormal(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                materialized$iv$iv2 = materialized$iv$iv3;
                i4 = i5;
                state = state9;
                $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                str2 = str6;
                context = context2;
                $changed2 = $changed3;
                $composer2 = $composer3;
                str5 = str7;
                str4 = str8;
            }
            String str9 = str5;
            String str10 = str2;
            Composer $composer4 = $composer2;
            String str11 = str4;
            Context context3 = context;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Composer $composer5 = $composer4;
            $composer5.startReplaceGroup(-1284183480);
            ComposerKt.sourceInformation($composer5, "CC(remember):OmegaAppearance.kt#9igjgp");
            final Map<String, Integer> map2 = map;
            boolean invalid$iv2 = $composer5.changedInstance(map2);
            Object it$iv2 = $composer5.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$7$lambda$6(map2, (LayoutCoordinates) obj);
                    }
                };
                $composer5.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer5.endReplaceGroup();
            OmegaFormKt.OmegaSectionTitle("聊天颜色", OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) it$iv2), null, null, $composer5, 6, 12);
            final Context context4 = context3;
            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-397531071, true, new OmegaAppearanceKt$OmegaAppearancePage$5$1$3(omegaSkin, state2, context4), $composer5, 54), $composer5, 54, 0);
            OmegaFormKt.OmegaSectionTitle("背景场景", null, null, null, $composer5, 6, 14);
            Modifier modifier$iv3 = PaddingKt.m837paddingVpY3zN4$default(ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer5, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            String str12 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, str12);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer5, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer5, modifier$iv3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv5 << 6;
            int $changed$iv$iv$iv7 = ($i$f$Row & 896) | 6;
            String str13 = str11;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, str13);
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function2 = constructor5;
                $composer5.createNode(function2);
            } else {
                function2 = constructor5;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv7 >> 6) & 14;
            int i11 = 0;
            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int $changed4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -877875975, "C:OmegaAppearance.kt#ekthvz");
            $composer5.startReplaceGroup(2049891991);
            ComposerKt.sourceInformation($composer5, "*141@8232L32,141@8143L930");
            Iterable $this$forEach$iv3 = OmegaScene.getEntries();
            int $i$f$forEach3 = 0;
            for (Object element$iv2 : $this$forEach$iv3) {
                Iterable $this$forEach$iv4 = $this$forEach$iv3;
                final OmegaScene sc = (OmegaScene) element$iv2;
                int $i$f$forEach4 = $i$f$forEach3;
                boolean sel2 = sc == OmegaAppearanceKt.OmegaAppearancePage$lambda$10(state3);
                int $changed$iv$iv$iv8 = $changed$iv$iv$iv7;
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                int i12 = i11;
                $composer5.startReplaceGroup(1552189169);
                ComposerKt.sourceInformation($composer5, "CC(remember):OmegaAppearance.kt#9igjgp");
                boolean invalid$iv3 = $composer5.changedInstance(context4) | $composer5.changed(sc);
                int $changed5 = $changed4;
                Object it$iv3 = $composer5.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$15$lambda$14$lambda$9$lambda$8(context4, sc);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv3;
                }
                $composer5.endReplaceGroup();
                Modifier modifier$iv$iv3 = OmegaMotionKt.pressable$default(companion4, false, false, (Function0) value$iv, 3, null);
                String str14 = str12;
                int compositeKeyHash$iv$iv6 = compositeKeyHash$iv$iv5;
                String str15 = str10;
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, str15);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Context context5 = context4;
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, centerHorizontally2, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, str3);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                str10 = str15;
                CompositionLocalMap localMap$iv$iv6 = $composer5.getCurrentCompositionLocalMap();
                Map<String, Integer> map3 = map2;
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer5, modifier$iv$iv3);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, str13);
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function14 = constructor6;
                    $composer5.createNode(function14);
                } else {
                    function14 = constructor6;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                Composer $composer6 = $composer5;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv9 >> 6) & 14;
                String str16 = str9;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, str16);
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i14 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, 1944557340, "C142@8292L532,149@8849L29,150@8903L148:OmegaAppearance.kt#ekthvz");
                str9 = str16;
                Modifier modifier$iv4 = ClipKt.clip(PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(ClipKt.clip(SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(84), Dp.m7946constructorimpl(112)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(18))), sel2 ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl((float) 0.8d), sel2 ? omegaSkin.m9377getAccent0d7_KjU() : omegaSkin.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(18))), sel2 ? Dp.m7946constructorimpl(3) : Dp.m7946constructorimpl(0)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(15)));
                ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv7 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, str3);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer5, modifier$iv4);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv7 << 6) & 896) | 6;
                String str17 = str3;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, str13);
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function15 = constructor7;
                    $composer5.createNode(function15);
                } else {
                    function15 = constructor7;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer5);
                String str18 = str13;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash7);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1721357791, "C147@8742L56,147@8711L87:OmegaAppearance.kt#ekthvz");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer5.startReplaceGroup(775758151);
                ComposerKt.sourceInformation($composer5, "CC(remember):OmegaAppearance.kt#9igjgp");
                boolean invalid$iv4 = $composer5.changed(omegaSkin) | $composer5.changed(sc);
                Object it$iv4 = $composer5.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(omegaSkin, sc, (DrawScope) obj);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer5.endReplaceGroup();
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) it$iv4, $composer5, 6);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer5, 6);
                String title = sc.getTitle();
                TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                FontWeight.Companion companion5 = FontWeight.INSTANCE;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, sel2 ? omegaSkin.m9384getInk0d7_KjU() : omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : sel2 ? companion5.getSemiBold() : companion5.getNormal(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer5, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $this$forEach$iv3 = $this$forEach$iv4;
                $i$f$forEach3 = $i$f$forEach4;
                i11 = i12;
                $changed$iv$iv$iv7 = $changed$iv$iv$iv8;
                compositeKeyHash$iv$iv5 = compositeKeyHash$iv$iv6;
                str12 = str14;
                context4 = context5;
                map2 = map3;
                $changed4 = $changed5;
                $composer5 = $composer6;
                str3 = str17;
                str13 = str18;
            }
            String str19 = str3;
            Map<String, Integer> map4 = map2;
            Composer $composer7 = $composer5;
            Context context6 = context4;
            String str20 = str13;
            String str21 = str12;
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            TextKt.m3225Text4IGK_g(OmegaAppearanceKt.OmegaAppearancePage$lambda$10(state3).getDesc(), PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(20), Dp.m7946constructorimpl(6)), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer7, 48, 0, 65528);
            Modifier.Companion companion6 = Modifier.INSTANCE;
            Composer $composer8 = $composer7;
            $composer8.startReplaceGroup(-1284072119);
            ComposerKt.sourceInformation($composer8, "CC(remember):OmegaAppearance.kt#9igjgp");
            final Map<String, Integer> map5 = map4;
            boolean invalid$iv5 = $composer8.changedInstance(map5);
            Object it$iv5 = $composer8.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$17$lambda$16(map5, (LayoutCoordinates) obj);
                    }
                };
                $composer8.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer8.endReplaceGroup();
            OmegaFormKt.OmegaSectionTitle("图标风格", OnGloballyPositionedModifierKt.onGloballyPositioned(companion6, (Function1) it$iv5), null, null, $composer8, 6, 12);
            OmegaAppearanceKt.IconStylePreview(OmegaAppearanceKt.OmegaAppearancePage$lambda$7(state4), $composer8, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer8, 6);
            Modifier modifier$iv5 = TestTagKt.testTag(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), "omega_icon_styles");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            String str22 = str10;
            ComposerKt.sourceInformationMarkerStart($composer8, 1341605231, str22);
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv2, $composer8, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv8 = (54 << 3) & 112;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart($composer8, -1159599143, str19);
            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer8, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer8.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer8, modifier$iv5);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Column = $changed$iv$iv8 << 6;
            int $changed$iv$iv$iv11 = ($i$f$Column & 896) | 6;
            String str23 = str20;
            ComposerKt.sourceInformationMarkerStart($composer8, -553112988, str23);
            if (!($composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer8.startReusableNode();
            if ($composer8.getInserting()) {
                function3 = constructor8;
                $composer8.createNode(function3);
            } else {
                function3 = constructor8;
                $composer8.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer8);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash8);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = ($changed$iv$iv$iv11 >> 6) & 14;
            Composer $composer$iv = $composer8;
            int i18 = 0;
            String str24 = str9;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, str24);
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i19 = ((54 >> 6) & 112) | 6;
            Composer $composer9 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer9, -876267354, "C:OmegaAppearance.kt#ekthvz");
            $composer9.startReplaceGroup(2049944006);
            ComposerKt.sourceInformation($composer9, "*167@10085L95,163@9738L1905");
            Iterable $this$forEach$iv5 = OmegaIconStyle.getEntries();
            int $i$f$forEach5 = 0;
            for (Object element$iv3 : $this$forEach$iv5) {
                Iterable $this$forEach$iv6 = $this$forEach$iv5;
                final OmegaIconStyle st = (OmegaIconStyle) element$iv3;
                int $i$f$forEach6 = $i$f$forEach5;
                boolean sel3 = st == OmegaAppearanceKt.OmegaAppearancePage$lambda$7(state4);
                int $changed$iv$iv$iv12 = $changed$iv$iv$iv11;
                int i20 = i18;
                int $i$f$Layout2 = $i$f$Layout;
                int compositeKeyHash$iv$iv10 = compositeKeyHash$iv$iv9;
                Map<String, Integer> map6 = map5;
                Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM())), omegaSkin.getDark() ? omegaSkin.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), null, 2, null), sel3 ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl((float) 0.8d), sel3 ? omegaSkin.m9377getAccent0d7_KjU() : omegaSkin.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
                $composer9.startReplaceGroup(1552248528);
                ComposerKt.sourceInformation($composer9, str);
                final Context context7 = context6;
                boolean invalid$iv6 = $composer9.changedInstance(context7) | $composer9.changed(st);
                Composer $this$cache$iv = $composer9;
                Object it$iv6 = $this$cache$iv.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$27$lambda$26$lambda$19$lambda$18(context7, st);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer9.endReplaceGroup();
                Modifier modifier$iv6 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM272borderxT4_qwU, false, false, (Function0) it$iv6, 3, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(11));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                String str25 = str21;
                String str26 = str;
                ComposerKt.sourceInformationMarkerStart($composer9, 844473419, str25);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer9, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv9 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer9, -1159599143, str19);
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer9, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer9.getCurrentCompositionLocalMap();
                Composer $composer10 = $composer8;
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer9, modifier$iv6);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv9 << 6) & 896) | 6;
                Composer $composer$iv2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer9, -553112988, str23);
                if (!($composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer9.startReusableNode();
                if ($composer9.getInserting()) {
                    function10 = constructor9;
                    $composer9.createNode(function10);
                } else {
                    function10 = constructor9;
                    $composer9.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer9);
                boolean sel4 = sel3;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash9);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i21 = ($changed$iv$iv$iv13 >> 6) & 14;
                Composer $composer$iv3 = $composer9;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i22 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2442_u24lambda_u2427_u24lambda_u2426_u24lambda_u2425 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1946640695, "C171@10377L1155,184@11557L29,185@11611L10:OmegaAppearance.kt#ekthvz");
                Modifier modifier$iv7 = RowScope.weight$default($this$invoke_u24lambda_u2442_u24lambda_u2427_u24lambda_u2426_u24lambda_u2425, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1341605231, str22);
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                String str27 = str22;
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv3, $composer$iv3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -1159599143, str19);
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv3, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv3, modifier$iv7);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -553112988, str23);
                if (!($composer$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv3.startReusableNode();
                if ($composer$iv3.getInserting()) {
                    function11 = constructor10;
                    $composer$iv3.createNode(function11);
                } else {
                    function11 = constructor10;
                    $composer$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer$iv3);
                Composer $composer11 = $composer9;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash10);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 2093002350, str24);
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i24 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -1719590171, "C172@10435L290,176@10754L104,177@10887L29,178@10945L561:OmegaAppearance.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 844473419, str25);
                Modifier modifier$iv8 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer$iv3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -1159599143, str19);
                int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv3, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer$iv3.getCurrentCompositionLocalMap();
                String str28 = str24;
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv3, modifier$iv8);
                Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -553112988, str23);
                if (!($composer$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv3.startReusableNode();
                if ($composer$iv3.getInserting()) {
                    function12 = constructor11;
                    $composer$iv3.createNode(function12);
                } else {
                    function12 = constructor11;
                    $composer$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer$iv3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv13))) {
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv13), setCompositeKeyHash11);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                int i25 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i26 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1364996071, "C173@10521L52:OmegaAppearance.kt#ekthvz");
                TextKt.m3225Text4IGK_g(st.getTitle(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer$iv3, 0, 0, 65530);
                $composer$iv3.startReplaceGroup(875318759);
                ComposerKt.sourceInformation($composer$iv3, "174@10640L28,174@10670L23");
                if (st == OmegaIconStyle.OMEGA) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer$iv3, 6);
                    OmegaAppearanceKt.m9104FontTagRPmYEkk("默认", omegaSkin.m9377getAccent0d7_KjU(), $composer$iv3, 6);
                }
                $composer$iv3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer$iv3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                TextKt.m3225Text4IGK_g(st.getDesc(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv3, 0, 3120, 55290);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer$iv3, 6);
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(14));
                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 844473419, str25);
                Modifier modifier$iv9 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer$iv3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv12 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -1159599143, str19);
                int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv3, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer$iv3, modifier$iv9);
                Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv16 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -553112988, str23);
                if (!($composer$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv3.startReusableNode();
                if ($composer$iv3.getInserting()) {
                    function13 = constructor12;
                    $composer$iv3.createNode(function13);
                } else {
                    function13 = constructor12;
                    $composer$iv3.useNode();
                }
                String str29 = str23;
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer$iv3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv12.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv12.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv14))) {
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv14));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv14), setCompositeKeyHash12);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i27 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i28 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 1365561325, "C180@11283L60:OmegaAppearance.kt#ekthvz");
                $composer$iv3.startReplaceGroup(875334504);
                ComposerKt.sourceInformation($composer$iv3, "*179@11121L127");
                Iterable $this$forEachIndexed$iv = OmegaAppearanceKt.getPREVIEW_NAV();
                int $i$f$forEachIndexed = 0;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    OmegaGlyphDef g = (OmegaGlyphDef) item$iv;
                    int i29 = index$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(g, null, null, Dp.m7946constructorimpl(22), omegaSkin.m9384getInk0d7_KjU(), i29 == 0, omegaSkin.getDark() ? omegaSkin.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), st, false, $composer$iv3, 3120, 260);
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                }
                $composer$iv3.endReplaceGroup();
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl((float) 0.8d)), Dp.m7946constructorimpl(18)), omegaSkin.m9381getEdge0d7_KjU(), null, 2, null), $composer$iv3, 0);
                $composer$iv3.startReplaceGroup(875344123);
                ComposerKt.sourceInformation($composer$iv3, "*181@11414L60");
                Iterable $this$forEach$iv7 = CollectionsKt.take(OmegaAppearanceKt.getPREVIEW_COMMON(), 5);
                int $i$f$forEach7 = 0;
                for (Object element$iv4 : $this$forEach$iv7) {
                    OmegaGlyphDef g2 = (OmegaGlyphDef) element$iv4;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(g2, null, null, Dp.m7946constructorimpl(20), omegaSkin.m9385getInk20d7_KjU(), false, 0L, st, false, $composer$iv3, 3120, 356);
                    $this$forEach$iv7 = $this$forEach$iv7;
                    $i$f$forEach7 = $i$f$forEach7;
                }
                $composer$iv3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer$iv3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer$iv3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer$iv3, 6);
                OmegaAppearanceKt.Radio(sel4, $composer$iv3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer11.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer11);
                $this$forEach$iv5 = $this$forEach$iv6;
                $i$f$forEach5 = $i$f$forEach6;
                i18 = i20;
                $changed$iv$iv$iv11 = $changed$iv$iv$iv12;
                $i$f$Layout = $i$f$Layout2;
                str = str26;
                map5 = map6;
                $composer8 = $composer10;
                context6 = context7;
                $composer$iv = $composer$iv2;
                str22 = str27;
                $composer9 = $composer11;
                str23 = str29;
                str24 = str28;
                str21 = str25;
                compositeKeyHash$iv$iv9 = compositeKeyHash$iv$iv10;
            }
            final Map<String, Integer> map7 = map5;
            Composer $composer12 = $composer9;
            String str30 = str21;
            Context context8 = context6;
            Composer $composer13 = $composer8;
            $composer12.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer12);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer13.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer13);
            ComposerKt.sourceInformationMarkerEnd($composer13);
            TextStyle caption3 = OmegaType.INSTANCE.getCaption();
            TextKt.m3225Text4IGK_g("图标取自各自的官方开源包，仅打包应用用到的图标（许可见 THIRD_PARTY_LICENSES）。Omega 签名与彩色方块为 OmegaBot 原创。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(22), Dp.m7946constructorimpl(8)), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption3.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? caption3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption3.platformStyle : null, (16777183 & 1048576) != 0 ? caption3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption3.paragraphStyle.getTextMotion() : null), $composer13, 54, 0, 65528);
            OmegaFormKt.OmegaSectionTitle("字体", null, null, null, $composer13, 6, 14);
            String str31 = str23;
            String str32 = str24;
            String str33 = str19;
            final Context context9 = context8;
            Composer $composer14 = $composer13;
            OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), "omega_font_list"), ComposableLambdaKt.rememberComposableLambda(-1526548360, true, new OmegaAppearanceKt$OmegaAppearancePage$5$1$7(context8, coroutineScope, state5, omegaSkin, state6), $composer14, 54), $composer14, 54, 0);
            TextStyle caption4 = OmegaType.INSTANCE.getCaption();
            TextKt.m3225Text4IGK_g("字体按需从官方或开源仓库下载，不打进安装包。HarmonyOS Sans © 华为终端有限公司，MiSans © 小米科技，按各自许可协议免费商用；思源黑体、霞鹜文楷采用 SIL OFL 1.1。", PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(22), Dp.m7946constructorimpl(8)), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null), $composer14, 54, 0, 65528);
            OmegaFormKt.OmegaSectionTitle("代码字体", null, null, null, $composer14, 6, 14);
            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-35979655, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$1$8
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaCard, Composer $composer15, int $changed6) {
                    Function0<ComposeUiNode> function19;
                    Function0<ComposeUiNode> function20;
                    Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                    ComposerKt.sourceInformation($composer15, "C251@15855L1157:OmegaAppearance.kt#ekthvz");
                    if (($changed6 & 17) == 16 && $composer15.getSkipping()) {
                        $composer15.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-35979655, $changed6, -1, "com.omegabot.ui.OmegaAppearancePage.<anonymous>.<anonymous>.<anonymous> (OmegaAppearance.kt:251)");
                    }
                    Modifier modifier$iv10 = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
                    OmegaSkin omegaSkin2 = omegaSkin;
                    ComposerKt.sourceInformationMarkerStart($composer15, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv4, $composer15, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv13 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer15, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer15, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer15.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer15, modifier$iv10);
                    Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv17 = (($changed$iv$iv13 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer15, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer15.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer15.startReusableNode();
                    if ($composer15.getInserting()) {
                        function19 = constructor13;
                        $composer15.createNode(function19);
                    } else {
                        function19 = constructor13;
                        $composer15.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4522constructorimpl($composer15);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv13.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv15))) {
                        $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv15));
                        $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv15), setCompositeKeyHash13);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i30 = ($changed$iv$iv$iv17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer15, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    int i31 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer15, 880902004, "C252@15940L247,256@16208L29,264@16783L126,265@16930L64:OmegaAppearance.kt#ekthvz");
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer15, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv4 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer15, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv14 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer15, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer15, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer15.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer15, modifier$iv$iv4);
                    Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv18 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer15, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer15.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer15.startReusableNode();
                    if ($composer15.getInserting()) {
                        function20 = constructor14;
                        $composer15.createNode(function20);
                    } else {
                        function20 = constructor14;
                        $composer15.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.m4522constructorimpl($composer15);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                        $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                        $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv16), setCompositeKeyHash14);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i32 = ($changed$iv$iv$iv18 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer15, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i33 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u247_u24lambda_u240 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer15, 1952202560, "C253@16018L97,254@16140L25:OmegaAppearance.kt#ekthvz");
                    TextKt.m3225Text4IGK_g("JetBrains Mono", RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer15, 6, 0, 65528);
                    OmegaAppearanceKt.m9104FontTagRPmYEkk("内置 · OFL", omegaSkin2.m9387getOk0d7_KjU(), $composer15, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    $composer15.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer15, 6);
                    AnnotatedString.Builder $this$invoke_u24lambda_u247_u24lambda_u246 = new AnnotatedString.Builder(0, 1, null);
                    SpanStyle style$iv = new SpanStyle(ColorKt.Color(4287331583L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                    int index$iv3 = $this$invoke_u24lambda_u247_u24lambda_u246.pushStyle(style$iv);
                    try {
                        $this$invoke_u24lambda_u247_u24lambda_u246.append("fun ");
                        Unit unit = Unit.INSTANCE;
                        $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv3);
                        SpanStyle style$iv2 = new SpanStyle(ColorKt.Color(4284524026L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                        int index$iv4 = $this$invoke_u24lambda_u247_u24lambda_u246.pushStyle(style$iv2);
                        try {
                            $this$invoke_u24lambda_u247_u24lambda_u246.append("main");
                            Unit unit2 = Unit.INSTANCE;
                            $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv4);
                            SpanStyle style$iv3 = new SpanStyle(omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                            int index$iv5 = $this$invoke_u24lambda_u247_u24lambda_u246.pushStyle(style$iv3);
                            try {
                                $this$invoke_u24lambda_u247_u24lambda_u246.append("() = println(");
                                Unit unit3 = Unit.INSTANCE;
                                $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv5);
                                SpanStyle style$iv4 = new SpanStyle(ColorKt.Color(4281652121L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                                int index$iv6 = $this$invoke_u24lambda_u247_u24lambda_u246.pushStyle(style$iv4);
                                try {
                                    $this$invoke_u24lambda_u247_u24lambda_u246.append("\"Hello, Omega\"");
                                    Unit unit4 = Unit.INSTANCE;
                                    $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv6);
                                    SpanStyle style$iv5 = new SpanStyle(omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                                    int index$iv7 = $this$invoke_u24lambda_u247_u24lambda_u246.pushStyle(style$iv5);
                                    try {
                                        $this$invoke_u24lambda_u247_u24lambda_u246.append(")");
                                        Unit unit5 = Unit.INSTANCE;
                                        $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv7);
                                        AnnotatedString code = $this$invoke_u24lambda_u247_u24lambda_u246.toAnnotatedString();
                                        TextKt.m3226TextIbK3jfQ(code, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new TextStyle(0L, TextUnitKt.getSp(17), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, OmegaFontState.INSTANCE.getCode(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646109, (DefaultConstructorMarker) null), $composer15, 0, 0, 131070);
                                        TextKt.m3225Text4IGK_g("用于代码块、终端与诊断日志", (Modifier) null, omegaSkin2.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer15, 6, 0, 65530);
                                        ComposerKt.sourceInformationMarkerEnd($composer15);
                                        ComposerKt.sourceInformationMarkerEnd($composer15);
                                        $composer15.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer15);
                                        ComposerKt.sourceInformationMarkerEnd($composer15);
                                        ComposerKt.sourceInformationMarkerEnd($composer15);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    } catch (Throwable th) {
                                        $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv7);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv6);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv5);
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv4);
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        $this$invoke_u24lambda_u247_u24lambda_u246.pop(index$iv3);
                        throw th5;
                    }
                }
            }, $composer14, 54), $composer14, 54, 0);
            Modifier.Companion companion7 = Modifier.INSTANCE;
            $composer14.startReplaceGroup(-1283823288);
            String str34 = str;
            ComposerKt.sourceInformation($composer14, str34);
            boolean invalid$iv7 = $composer14.changedInstance(map7);
            Object it$iv7 = $composer14.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function1() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$29$lambda$28(map7, (LayoutCoordinates) obj);
                    }
                };
                $composer14.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer14.endReplaceGroup();
            OmegaFormKt.OmegaSectionTitle("字号", OnGloballyPositionedModifierKt.onGloballyPositioned(companion7, (Function1) it$iv7), null, null, $composer14, 6, 12);
            OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), "omega_font_size"), ComposableLambdaKt.rememberComposableLambda(1454589050, true, new OmegaAppearanceKt$OmegaAppearancePage$5$1$10(state7, omegaSkin, context9), $composer14, 54), $composer14, 54, 0);
            Modifier.Companion companion8 = Modifier.INSTANCE;
            $composer14.startReplaceGroup(-1283734457);
            ComposerKt.sourceInformation($composer14, str34);
            boolean invalid$iv8 = $composer14.changedInstance(map7);
            Object it$iv8 = $composer14.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$31$lambda$30(map7, (LayoutCoordinates) obj);
                    }
                };
                $composer14.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            $composer14.endReplaceGroup();
            OmegaFormKt.OmegaSectionTitle("导航栏", OnGloballyPositionedModifierKt.onGloballyPositioned(companion8, (Function1) it$iv8), null, null, $composer14, 6, 12);
            State tabBarOn$delegate = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getTabBar(), null, $composer14, 0, 1);
            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-1349809541, true, new OmegaAppearanceKt$OmegaAppearancePage$5$1$12(context9, omegaSkin, tabBarOn$delegate), $composer14, 54), $composer14, 54, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer14, 6);
            Modifier modifier$iv10 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null);
            Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            int $changed$iv = 54;
            ComposerKt.sourceInformationMarkerStart($composer14, 1341605231, str22);
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv4, $composer14, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv13 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer14, -1159599143, str33);
            int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer14, 0));
            CompositionLocalMap localMap$iv$iv13 = $composer14.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer14, modifier$iv10);
            Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv17 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer14, -553112988, str31);
            if (!($composer14.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer14.startReusableNode();
            if ($composer14.getInserting()) {
                function4 = constructor13;
                $composer14.createNode(function4);
            } else {
                function4 = constructor13;
                $composer14.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4522constructorimpl($composer14);
            String str35 = str30;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv13.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv15))) {
                $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv15));
                $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv15), setCompositeKeyHash13);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
            int i30 = ($changed$iv$iv$iv17 >> 6) & 14;
            Composer $composer$iv4 = $composer14;
            int i31 = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv4, 2093002350, str32);
            int i32 = ((54 >> 6) & 112) | 6;
            ColumnScope $this$invoke_u24lambda_u2442_u24lambda_u2441 = ColumnScopeInstance.INSTANCE;
            Composer $composer15 = $composer$iv4;
            ComposerKt.sourceInformationMarkerStart($composer15, -865081035, "C:OmegaAppearance.kt#ekthvz");
            $composer15.startReplaceGroup(2050304824);
            ComposerKt.sourceInformation($composer15, "*326@21040L95,327@21156L1222");
            Iterable $this$forEach$iv8 = OmegaNavStyle.getEntries();
            int $i$f$forEach8 = 0;
            for (Object element$iv5 : $this$forEach$iv8) {
                Iterable $this$forEach$iv9 = $this$forEach$iv8;
                final OmegaNavStyle st2 = (OmegaNavStyle) element$iv5;
                int $i$f$forEach9 = $i$f$forEach8;
                boolean sel5 = st2 == OmegaAppearanceKt.OmegaAppearancePage$lambda$5(state8);
                int $changed$iv2 = $changed$iv;
                $composer15.startReplaceGroup(1552599088);
                ComposerKt.sourceInformation($composer15, str34);
                boolean invalid$iv9 = $composer15.changedInstance(context9) | $composer15.changed(st2);
                Composer $this$cache$iv2 = $composer15;
                String str36 = str34;
                Object value$iv9 = $this$cache$iv2.rememberedValue();
                if (invalid$iv9 || value$iv9 == Composer.INSTANCE.getEmpty()) {
                    value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaAppearanceKt.AnonymousClass5.invoke$lambda$42$lambda$41$lambda$40$lambda$34$lambda$33(context9, st2);
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv9);
                }
                Function0 pick = (Function0) value$iv9;
                $composer15.endReplaceGroup();
                Context context10 = context9;
                Modifier materialized$iv$iv15 = materialized$iv$iv14;
                int i33 = i31;
                ColumnScope $this$invoke_u24lambda_u2442_u24lambda_u2442 = $this$invoke_u24lambda_u2442_u24lambda_u2441;
                Modifier modifier$iv11 = PaddingKt.m835padding3ABfNKs(OmegaMotionKt.pressable$default(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM())), omegaSkin.getDark() ? omegaSkin.m9389getSurface0d7_KjU() : Color.INSTANCE.m5240getWhite0d7_KjU(), null, 2, null), sel5 ? Dp.m7946constructorimpl(2) : Dp.m7946constructorimpl((float) 0.8d), sel5 ? omegaSkin.m9377getAccent0d7_KjU() : omegaSkin.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM())), false, false, pick, 3, null), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer15, 1341605231, str22);
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                int $i$f$Column2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv5, $composer15, $i$f$Column2);
                int $changed$iv$iv14 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer15, -1159599143, str33);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer15, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer15.getCurrentCompositionLocalMap();
                Composer $composer16 = $composer14;
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer15, modifier$iv11);
                Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv18 = (($changed$iv$iv14 << 6) & 896) | 6;
                Composer $composer$iv5 = $composer$iv4;
                ComposerKt.sourceInformationMarkerStart($composer15, -553112988, str31);
                if (!($composer15.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer15.startReusableNode();
                if ($composer15.getInserting()) {
                    function5 = constructor14;
                    $composer15.createNode(function5);
                } else {
                    function5 = constructor14;
                    $composer15.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.m4522constructorimpl($composer15);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                    $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                    $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv16), setCompositeKeyHash14);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                int i34 = ($changed$iv$iv$iv18 >> 6) & 14;
                Composer $composer$iv6 = $composer15;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 2093002350, str32);
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i35 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1957745329, "C333@21586L380,340@21991L29,341@22045L311:OmegaAppearance.kt#ekthvz");
                Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getCenterVertically();
                String str37 = str35;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 844473419, str37);
                Modifier modifier$iv12 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer$iv6, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv15 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1159599143, str33);
                int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv6, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer$iv6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer$iv6, modifier$iv12);
                Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv19 = (($changed$iv$iv15 << 6) & 896) | 6;
                Composer $composer17 = $composer15;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -553112988, str31);
                if (!($composer$iv6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv6.startReusableNode();
                if ($composer$iv6.getInserting()) {
                    function6 = constructor15;
                    $composer$iv6.createNode(function6);
                } else {
                    function6 = constructor15;
                    $composer$iv6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.m4522constructorimpl($composer$iv6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv15.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv17))) {
                    $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv17));
                    $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv17), setCompositeKeyHash15);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                int i36 = ($changed$iv$iv$iv19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i37 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2436 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1708471804, "C334@21668L233,338@21930L10:OmegaAppearance.kt#ekthvz");
                Modifier modifier$iv13 = RowScope.weight$default($this$invoke_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1341605231, str22);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                String str38 = str22;
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv6, $composer$iv6, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv16 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1159599143, str33);
                int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv6, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer$iv6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer$iv6, modifier$iv13);
                Function0<ComposeUiNode> constructor16 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv20 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -553112988, str31);
                if (!($composer$iv6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv6.startReusableNode();
                if ($composer$iv6.getInserting()) {
                    function7 = constructor16;
                    $composer$iv6.createNode(function7);
                } else {
                    function7 = constructor16;
                    $composer$iv6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.m4522constructorimpl($composer$iv6);
                String str39 = str31;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv16.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv16.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv18))) {
                    $this$Layout_u24lambda_u240$iv$iv16.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv18));
                    $this$Layout_u24lambda_u240$iv$iv16.apply(Integer.valueOf(compositeKeyHash$iv$iv18), setCompositeKeyHash16);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                int i38 = ($changed$iv$iv$iv20 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 2093002350, str32);
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i39 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1376114376, "C335@21730L52,336@21815L56:OmegaAppearance.kt#ekthvz");
                TextKt.m3225Text4IGK_g(st2.getTitle(), (Modifier) null, omegaSkin.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer$iv6, 0, 0, 65530);
                TextKt.m3225Text4IGK_g(st2.getDesc(), (Modifier) null, omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer$iv6, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                $composer$iv6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                OmegaAppearanceKt.Radio(sel5, $composer$iv6, 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                $composer$iv6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer$iv6, 6);
                Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv17 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1159599143, str33);
                int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv6, 0));
                CompositionLocalMap localMap$iv$iv17 = $composer$iv6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer$iv6, modifier$iv14);
                Function0<ComposeUiNode> constructor17 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Box = $changed$iv$iv17 << 6;
                int $changed$iv$iv$iv21 = ($i$f$Box & 896) | 6;
                String str40 = str32;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -553112988, str39);
                if (!($composer$iv6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv6.startReusableNode();
                if ($composer$iv6.getInserting()) {
                    function8 = constructor17;
                    $composer$iv6.createNode(function8);
                } else {
                    function8 = constructor17;
                    $composer$iv6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.m4522constructorimpl($composer$iv6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv17.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv17.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv19))) {
                    $this$Layout_u24lambda_u240$iv$iv17.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv19));
                    $this$Layout_u24lambda_u240$iv$iv17.apply(Integer.valueOf(compositeKeyHash$iv$iv19), setCompositeKeyHash17);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                int i40 = ($changed$iv$iv$iv21 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i41 = ((6 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2438 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1708040718, "C342@22104L140,343@22273L57:OmegaAppearance.kt#ekthvz");
                Modifier modifierClip2 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
                long jM9385getInk20d7_KjU2 = omegaSkin.m9385getInk20d7_KjU();
                Modifier modifier$iv15 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU2) : 0.16f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU2) : 0.0f), null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv18 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -1159599143, str33);
                int compositeKeyHash$iv$iv20 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv6, 0));
                String str41 = str33;
                CompositionLocalMap localMap$iv$iv18 = $composer$iv6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv20 = ComposedModifierKt.materializeModifier($composer$iv6, modifier$iv15);
                Function0<ComposeUiNode> constructor18 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv22 = (($changed$iv$iv18 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, -553112988, str39);
                if (!($composer$iv6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv6.startReusableNode();
                if ($composer$iv6.getInserting()) {
                    function9 = constructor18;
                    $composer$iv6.createNode(function9);
                } else {
                    function9 = constructor18;
                    $composer$iv6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.m4522constructorimpl($composer$iv6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv18.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv18.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv20))) {
                    $this$Layout_u24lambda_u240$iv$iv18.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv20));
                    $this$Layout_u24lambda_u240$iv$iv18.apply(Integer.valueOf(compositeKeyHash$iv$iv20), setCompositeKeyHash18);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv20, ComposeUiNode.INSTANCE.getSetModifier());
                int i42 = ($changed$iv$iv$iv22 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i43 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv6, 1376594845, "C342@22218L24:OmegaAppearance.kt#ekthvz");
                OmegaNavBarsKt.OmegaNavStylePreview(st2, null, $composer$iv6, 0, 2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                $composer$iv6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                BoxKt.Box(OmegaMotionKt.pressable$default($this$invoke_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439_u24lambda_u2438.matchParentSize(Modifier.INSTANCE), false, false, pick, 3, null), $composer$iv6, 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                $composer$iv6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                $composer17.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer17);
                ComposerKt.sourceInformationMarkerEnd($composer17);
                ComposerKt.sourceInformationMarkerEnd($composer17);
                $this$forEach$iv8 = $this$forEach$iv9;
                $i$f$forEach8 = $i$f$forEach9;
                $changed$iv = $changed$iv2;
                materialized$iv$iv14 = materialized$iv$iv15;
                i31 = i33;
                str34 = str36;
                $this$invoke_u24lambda_u2442_u24lambda_u2441 = $this$invoke_u24lambda_u2442_u24lambda_u2442;
                $composer$iv4 = $composer$iv5;
                $composer14 = $composer16;
                context9 = context10;
                str35 = str37;
                $composer15 = $composer17;
                str22 = str38;
                str33 = str41;
                str32 = str40;
                str31 = str39;
            }
            Composer $composer18 = $composer15;
            Composer $composer19 = $composer14;
            $composer18.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer18);
            ComposerKt.sourceInformationMarkerEnd($composer$iv4);
            $composer19.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer19);
            ComposerKt.sourceInformationMarkerEnd($composer19);
            ComposerKt.sourceInformationMarkerEnd($composer19);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer19, 6);
            OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(140759164, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$1$14
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaCard, Composer $composer20, int $changed6) {
                    Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                    ComposerKt.sourceInformation($composer20, "C350@22547L89:OmegaAppearance.kt#ekthvz");
                    if (($changed6 & 17) == 16 && $composer20.getSkipping()) {
                        $composer20.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(140759164, $changed6, -1, "com.omegabot.ui.OmegaAppearancePage.<anonymous>.<anonymous>.<anonymous> (OmegaAppearance.kt:350)");
                    }
                    OmegaFormKt.m9194OmegaListRowSW7xjeo("背景照片与更多外观", null, null, OmegaIcons.INSTANCE.getImage(), Color.m5193boximpl(omegaSkin.m9385getInk20d7_KjU()), null, null, false, false, null, function18, $composer20, 3078, 0, DescriptorProtos.Edition.EDITION_PROTO2_VALUE);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer19, 54), $composer19, 54, 0);
            ComposerKt.sourceInformationMarkerEnd($composer19);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$5$lambda$4$lambda$1$lambda$0(Context $ctx, OmegaSkin $sk) {
            OmegaPrefs.INSTANCE.setSkin($ctx, $sk);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$7$lambda$6(Map $anchors, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            long arg0$iv = LayoutCoordinatesKt.positionInParent(it);
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            $anchors.put("chat", Integer.valueOf((int) Float.intBitsToFloat(bits$iv$iv$iv)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$15$lambda$14$lambda$9$lambda$8(Context $ctx, OmegaScene $sc) {
            OmegaScenePrefs.INSTANCE.set($ctx, $sc);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(OmegaSkin $s, OmegaScene $sc, DrawScope Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            DrawScope.m5776drawRectnJ9OG0$default(Canvas, OmegaComponentsKt.omegaCanvasColor($s), 0L, 0L, 0.0f, null, null, 0, 126, null);
            OmegaOpenBotKt.drawOmegaScene(Canvas, $sc, $s);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$17$lambda$16(Map $anchors, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            long arg0$iv = LayoutCoordinatesKt.positionInParent(it);
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            $anchors.put("icons", Integer.valueOf((int) Float.intBitsToFloat(bits$iv$iv$iv)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$27$lambda$26$lambda$19$lambda$18(Context $ctx, OmegaIconStyle $st) {
            OmegaIconPrefs.INSTANCE.set($ctx, $st);
            OmegaToast.INSTANCE.show("已切换为「" + $st.getTitle() + "」图标", OmegaToastData.Tone.OK);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$29$lambda$28(Map $anchors, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            long arg0$iv = LayoutCoordinatesKt.positionInParent(it);
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            $anchors.put("size", Integer.valueOf((int) Float.intBitsToFloat(bits$iv$iv$iv)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$31$lambda$30(Map $anchors, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            long arg0$iv = LayoutCoordinatesKt.positionInParent(it);
            int bits$iv$iv$iv = (int) (4294967295L & arg0$iv);
            $anchors.put("nav", Integer.valueOf((int) Float.intBitsToFloat(bits$iv$iv$iv)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$42$lambda$32(State<Boolean> state) {
            Object thisObj$iv = state.getValue();
            return ((Boolean) thisObj$iv).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$42$lambda$41$lambda$40$lambda$34$lambda$33(Context $ctx, OmegaNavStyle $st) {
            OmegaNavPrefs.INSTANCE.set($ctx, $st);
            OmegaToast.INSTANCE.show("已切换为「" + $st.getTitle() + "」导航栏", OmegaToastData.Tone.OK);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<OmegaGlyphDef> getPREVIEW_NAV() {
        return CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{OmegaIcons.INSTANCE.getChat(), OmegaIcons.INSTANCE.getTasks(), OmegaIcons.INSTANCE.getDevices(), OmegaIcons.INSTANCE.getMe()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<OmegaGlyphDef> getPREVIEW_COMMON() {
        return CollectionsKt.listOf((Object[]) new OmegaGlyphDef[]{OmegaIcons.INSTANCE.getSearch(), OmegaIcons.INSTANCE.getMic(), OmegaIcons.INSTANCE.getSettings(), OmegaIcons.INSTANCE.getGlobe(), OmegaIcons.INSTANCE.getBell(), OmegaIcons.INSTANCE.getFile(), OmegaIcons.INSTANCE.getTrash(), OmegaIcons.INSTANCE.getPlus()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0409  */
    /* JADX WARN: Code duplicated, block: B:53:0x0411  */
    /* JADX WARN: Code duplicated, block: B:56:0x041c  */
    /* JADX WARN: Code duplicated, block: B:57:0x041e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0423  */
    /* JADX WARN: Code duplicated, block: B:61:0x042d  */
    /* JADX WARN: Code duplicated, block: B:64:0x047c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0486  */
    /* JADX WARN: Code duplicated, block: B:68:0x0504  */
    /* JADX WARN: Code duplicated, block: B:71:0x0510  */
    /* JADX WARN: Code duplicated, block: B:72:0x0514  */
    /* JADX WARN: Code duplicated, block: B:75:0x0543  */
    /* JADX WARN: Code duplicated, block: B:78:0x0556  */
    /* JADX WARN: Code duplicated, block: B:79:0x0559  */
    /* JADX WARN: Code duplicated, block: B:84:0x0755  */
    /* JADX WARN: Code duplicated, block: B:87:0x0761  */
    /* JADX WARN: Code duplicated, block: B:88:0x0765  */
    /* JADX WARN: Code duplicated, block: B:99:0x0804 A[LOOP:1: B:97:0x07fe->B:99:0x0804, LOOP_END] */
    public static final void IconStylePreview(final OmegaIconStyle style, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer$iv;
        RowScope $this$IconStylePreview_u24lambda_u2420_u24lambda_u2417;
        Composer $composer3;
        int index$iv;
        int $dirty;
        Composer $composer4;
        List labels;
        Arrangement.Horizontal horizontalArrangement$iv;
        Alignment.Vertical verticalAlignment$iv;
        MeasurePolicy measurePolicy$iv;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Modifier materialized$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer$iv2;
        Composer $composer5;
        boolean z;
        boolean sel;
        long jM5201copywmQWz5c;
        long jM5238getTransparent0d7_KjU;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String str;
        Function0<ComposeUiNode> function1;
        Composer $composer6 = $composer.startRestartGroup(-1146048961);
        ComposerKt.sourceInformation($composer6, "C(IconStylePreview)362@23169L7,364@23229L1844:OmegaAppearance.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer6.changed(style) ? 4 : 2;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 3) == 2 && $composer6.getSkipping()) {
            $composer6.skipToGroupEnd();
            $composer2 = $composer6;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1146048961, $dirty3, -1, "com.omegabot.ui.IconStylePreview (OmegaAppearance.kt:361)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer6.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer6);
            OmegaSkin s = (OmegaSkin) objConsume;
            List labels2 = CollectionsKt.listOf((Object[]) new String[]{"对话", "任务", "设备", "我的"});
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
            long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12)), "omega_icon_preview");
            String str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer6, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer6.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer6, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer6.startReusableNode();
            if ($composer6.getInserting()) {
                $composer6.createNode(constructor3);
            } else {
                $composer6.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv3 = $composer6;
            String str5 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer$iv3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            $composer2 = $composer6;
            Composer $composer7 = $composer$iv3;
            ComposerKt.sourceInformationMarkerStart($composer7, 2126348616, "C369@23500L1323,390@24832L30,391@24871L196:OmegaAppearance.kt#ekthvz");
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(30));
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.background$default(ClipKt.clip(PaddingKt.m835padding3ABfNKs(BackgroundKt.background$default(ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(58)), shape), Brush.Companion.m5151horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4286417832L)), Color.m5193boximpl(ColorKt.Color(4289307558L)), Color.m5193boximpl(ColorKt.Color(4293237346L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7946constructorimpl(2)), shape), Brush.Companion.m5151horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4279967527L)), Color.m5193boximpl(ColorKt.Color(4280624426L)), Color.m5193boximpl(ColorKt.Color(4282001953L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(5));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer7, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer7, modifier$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            String str6 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                function0 = constructor4;
                $composer7.createNode(function0);
            } else {
                function0 = constructor4;
                $composer7.useNode();
            }
            Function0<ComposeUiNode> function2 = function0;
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                $composer$iv = $composer7;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                $this$IconStylePreview_u24lambda_u2420_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                $composer3 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, 525478461, "C:OmegaAppearance.kt#ekthvz");
                $composer3.startReplaceGroup(16951290);
                ComposerKt.sourceInformation($composer3, "*380@24228L571");
                Iterable $this$forEachIndexed$iv = getPREVIEW_NAV();
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    OmegaGlyphDef g = (OmegaGlyphDef) item$iv;
                    if (index$iv == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sel = z;
                    if (sel) {
                        jM5201copywmQWz5c = ColorKt.Color(4279308564L);
                    } else {
                        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.62f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
                    }
                    int i5 = index$iv;
                    long col = jM5201copywmQWz5c;
                    Composer $composer$iv4 = $composer$iv;
                    Composer $composer$iv5 = $composer$iv3;
                    Alignment.Vertical verticalAlignment$iv3 = verticalAlignment$iv2;
                    Modifier materialized$iv$iv4 = materialized$iv$iv2;
                    Modifier modifierClip2 = ClipKt.clip(SizeKt.fillMaxHeight$default(RowScope.weight$default($this$IconStylePreview_u24lambda_u2420_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(24)));
                    if (sel) {
                        jM5238getTransparent0d7_KjU = ColorKt.Color(4293717230L);
                    } else {
                        jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                    }
                    Modifier modifier$iv$iv2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, jM5238getTransparent0d7_KjU, null, 2, null);
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, str2);
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv3 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    Composer $composer8 = $composer7;
                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor2);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    String str7 = str2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        str = str3;
                        function1 = constructor2;
                    } else {
                        str = str3;
                        function1 = constructor2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                        Composer $composer$iv6 = $composer3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv6, 2093002350, str5);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i7 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv6, 1085586248, "C384@24541L104,385@24666L29,386@24716L65:OmegaAppearance.kt#ekthvz");
                        Composer $composer9 = $composer3;
                        List labels3 = labels2;
                        OmegaIconsKt.m9205OmegaGlyphvibLBgY(g, null, null, Dp.m7946constructorimpl(22), col, sel, ColorKt.Color(4293717230L), style, false, $composer$iv6, (($dirty3 << 21) & 29360128) | 1575984, 260);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer$iv6, 6);
                        TextKt.m3225Text4IGK_g((String) labels3.get(i5), (Modifier) null, col, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTab(), $composer$iv6, 0, 3072, 57338);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv6);
                        $composer9.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer9);
                        ComposerKt.sourceInformationMarkerEnd($composer9);
                        ComposerKt.sourceInformationMarkerEnd($composer9);
                        labels2 = labels3;
                        $composer$iv3 = $composer$iv5;
                        materialized$iv$iv2 = materialized$iv$iv4;
                        verticalAlignment$iv2 = verticalAlignment$iv3;
                        $composer3 = $composer9;
                        $composer$iv = $composer$iv4;
                        index$iv = index$iv2;
                        $composer7 = $composer8;
                        str5 = str5;
                        $dirty3 = $dirty3;
                        str2 = str7;
                        str3 = str;
                        str4 = str4;
                        localMap$iv$iv = localMap$iv$iv;
                        function2 = function2;
                        str6 = str6;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    Composer $composer$iv7 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv7, 2093002350, str5);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv7, 1085586248, "C384@24541L104,385@24666L29,386@24716L65:OmegaAppearance.kt#ekthvz");
                    Composer $composer10 = $composer3;
                    List labels4 = labels2;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(g, null, null, Dp.m7946constructorimpl(22), col, sel, ColorKt.Color(4293717230L), style, false, $composer$iv7, (($dirty3 << 21) & 29360128) | 1575984, 260);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer$iv7, 6);
                    TextKt.m3225Text4IGK_g((String) labels4.get(i5), (Modifier) null, col, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTab(), $composer$iv7, 0, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv7);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv7);
                    $composer10.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    ComposerKt.sourceInformationMarkerEnd($composer10);
                    labels2 = labels4;
                    $composer$iv3 = $composer$iv5;
                    materialized$iv$iv2 = materialized$iv$iv4;
                    verticalAlignment$iv2 = verticalAlignment$iv3;
                    $composer3 = $composer10;
                    $composer$iv = $composer$iv4;
                    index$iv = index$iv2;
                    $composer7 = $composer8;
                    str5 = str5;
                    $dirty3 = $dirty3;
                    str2 = str7;
                    str3 = str;
                    str4 = str4;
                    localMap$iv$iv = localMap$iv$iv;
                    function2 = function2;
                    str6 = str6;
                }
                Composer $composer$iv8 = $composer$iv3;
                String str8 = str4;
                $dirty = $dirty3;
                $composer4 = $composer7;
                Composer $composer11 = $composer3;
                labels = labels2;
                $composer11.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer11);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, str6);
                verticalAlignment$iv = Alignment.INSTANCE.getTop();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv4 = (54 << 3) & 112;
                modifier$iv$iv = modifier$iv3;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str3);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str8);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                $composer$iv2 = $composer4;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i11 = ((54 >> 6) & 112) | 6;
                $composer5 = $composer$iv2;
                ComposerKt.sourceInformationMarkerStart($composer5, 526361496, "C:OmegaAppearance.kt#ekthvz");
                $composer5.startReplaceGroup(16979868);
                ComposerKt.sourceInformation($composer5, "*392@24993L62");
                Iterable $this$forEach$iv = getPREVIEW_COMMON();
                for (Object element$iv : $this$forEach$iv) {
                    OmegaGlyphDef g2 = (OmegaGlyphDef) element$iv;
                    int $this$dp$iv = $dirty << 21;
                    Composer $composer12 = $composer5;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(g2, null, null, Dp.m7946constructorimpl(22), s.m9384getInk0d7_KjU(), false, 0L, style, false, $composer12, ($this$dp$iv & 29360128) | 3120, 356);
                    constructor = constructor;
                    localMap$iv$iv2 = localMap$iv$iv2;
                    $composer$iv2 = $composer$iv2;
                    materialized$iv$iv = materialized$iv$iv;
                    modifier$iv$iv = modifier$iv$iv;
                    measurePolicy$iv = measurePolicy$iv;
                    verticalAlignment$iv = verticalAlignment$iv;
                    labels = labels;
                    $composer5 = $composer12;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                }
                Composer $composer13 = $composer5;
                $composer13.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer13);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv8);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = ($changed$iv$iv$iv2 >> 6) & 14;
            $composer$iv = $composer7;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i13 = ((384 >> 6) & 112) | 6;
            $this$IconStylePreview_u24lambda_u2420_u24lambda_u2417 = RowScopeInstance.INSTANCE;
            $composer3 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer3, 525478461, "C:OmegaAppearance.kt#ekthvz");
            $composer3.startReplaceGroup(16951290);
            ComposerKt.sourceInformation($composer3, "*380@24228L571");
            Iterable $this$forEachIndexed$iv2 = getPREVIEW_NAV();
            index$iv = 0;
            while (r72.hasNext()) {
                int index$iv3 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaGlyphDef g3 = (OmegaGlyphDef) item$iv;
                if (index$iv == 0) {
                    z = true;
                } else {
                    z = false;
                }
                sel = z;
                if (sel) {
                    jM5201copywmQWz5c = ColorKt.Color(4279308564L);
                } else {
                    long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU2) : 0.62f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU2) : 0.0f);
                }
                int i14 = index$iv;
                long col2 = jM5201copywmQWz5c;
                Composer $composer$iv9 = $composer$iv;
                Composer $composer$iv10 = $composer$iv3;
                Alignment.Vertical verticalAlignment$iv4 = verticalAlignment$iv2;
                Modifier materialized$iv$iv6 = materialized$iv$iv2;
                Modifier modifierClip3 = ClipKt.clip(SizeKt.fillMaxHeight$default(RowScope.weight$default($this$IconStylePreview_u24lambda_u2420_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(24)));
                if (sel) {
                    jM5238getTransparent0d7_KjU = ColorKt.Color(4293717230L);
                } else {
                    jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
                }
                Modifier modifier$iv$iv3 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, jM5238getTransparent0d7_KjU, null, 2, null);
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, str2);
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv5 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                Composer $composer14 = $composer7;
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                String str9 = str2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    str = str3;
                    function1 = constructor2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                    Composer $composer$iv11 = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv11, 2093002350, str5);
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv11, 1085586248, "C384@24541L104,385@24666L29,386@24716L65:OmegaAppearance.kt#ekthvz");
                    Composer $composer15 = $composer3;
                    List labels5 = labels2;
                    OmegaIconsKt.m9205OmegaGlyphvibLBgY(g3, null, null, Dp.m7946constructorimpl(22), col2, sel, ColorKt.Color(4293717230L), style, false, $composer$iv11, (($dirty3 << 21) & 29360128) | 1575984, 260);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer$iv11, 6);
                    TextKt.m3225Text4IGK_g((String) labels5.get(i14), (Modifier) null, col2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTab(), $composer$iv11, 0, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv11);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv11);
                    $composer15.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    ComposerKt.sourceInformationMarkerEnd($composer15);
                    labels2 = labels5;
                    $composer$iv3 = $composer$iv10;
                    materialized$iv$iv2 = materialized$iv$iv6;
                    verticalAlignment$iv2 = verticalAlignment$iv4;
                    $composer3 = $composer15;
                    $composer$iv = $composer$iv9;
                    index$iv = index$iv3;
                    $composer7 = $composer14;
                    str5 = str5;
                    $dirty3 = $dirty3;
                    str2 = str9;
                    str3 = str;
                    str4 = str4;
                    localMap$iv$iv = localMap$iv$iv;
                    function2 = function2;
                    str6 = str6;
                } else {
                    str = str3;
                    function1 = constructor2;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
                Composer $composer$iv12 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv12, 2093002350, str5);
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i18 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv12, 1085586248, "C384@24541L104,385@24666L29,386@24716L65:OmegaAppearance.kt#ekthvz");
                Composer $composer16 = $composer3;
                List labels6 = labels2;
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(g3, null, null, Dp.m7946constructorimpl(22), col2, sel, ColorKt.Color(4293717230L), style, false, $composer$iv12, (($dirty3 << 21) & 29360128) | 1575984, 260);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer$iv12, 6);
                TextKt.m3225Text4IGK_g((String) labels6.get(i14), (Modifier) null, col2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTab(), $composer$iv12, 0, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer$iv12);
                ComposerKt.sourceInformationMarkerEnd($composer$iv12);
                $composer16.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer16);
                ComposerKt.sourceInformationMarkerEnd($composer16);
                ComposerKt.sourceInformationMarkerEnd($composer16);
                labels2 = labels6;
                $composer$iv3 = $composer$iv10;
                materialized$iv$iv2 = materialized$iv$iv6;
                verticalAlignment$iv2 = verticalAlignment$iv4;
                $composer3 = $composer16;
                $composer$iv = $composer$iv9;
                index$iv = index$iv3;
                $composer7 = $composer14;
                str5 = str5;
                $dirty3 = $dirty3;
                str2 = str9;
                str3 = str;
                str4 = str4;
                localMap$iv$iv = localMap$iv$iv;
                function2 = function2;
                str6 = str6;
            }
            Composer $composer$iv13 = $composer$iv3;
            String str10 = str4;
            $dirty = $dirty3;
            $composer4 = $composer7;
            Composer $composer17 = $composer3;
            labels = labels2;
            $composer17.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer17);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, str6);
            verticalAlignment$iv = Alignment.INSTANCE.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv6 = (54 << 3) & 112;
            modifier$iv$iv = modifier$iv4;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str3);
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str10);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
            $composer$iv2 = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i110 = ((54 >> 6) & 112) | 6;
            $composer5 = $composer$iv2;
            ComposerKt.sourceInformationMarkerStart($composer5, 526361496, "C:OmegaAppearance.kt#ekthvz");
            $composer5.startReplaceGroup(16979868);
            ComposerKt.sourceInformation($composer5, "*392@24993L62");
            Iterable $this$forEach$iv2 = getPREVIEW_COMMON();
            while (r54.hasNext()) {
                OmegaGlyphDef g4 = (OmegaGlyphDef) element$iv;
                int $this$dp$iv2 = $dirty << 21;
                Composer $composer18 = $composer5;
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(g4, null, null, Dp.m7946constructorimpl(22), s.m9384getInk0d7_KjU(), false, 0L, style, false, $composer18, ($this$dp$iv2 & 29360128) | 3120, 356);
                constructor = constructor;
                localMap$iv$iv2 = localMap$iv$iv2;
                $composer$iv2 = $composer$iv2;
                materialized$iv$iv = materialized$iv$iv;
                modifier$iv$iv = modifier$iv$iv;
                measurePolicy$iv = measurePolicy$iv;
                verticalAlignment$iv = verticalAlignment$iv;
                labels = labels;
                $composer5 = $composer18;
                horizontalArrangement$iv = horizontalArrangement$iv;
            }
            Composer $composer19 = $composer5;
            $composer19.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer19);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv13);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaAppearanceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaAppearanceKt.IconStylePreview$lambda$21(style, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FontTag-RPmYEkk, reason: not valid java name */
    public static final void m9104FontTagRPmYEkk(final String text, final long color, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1088397875);
        ComposerKt.sourceInformation($composer3, "C(FontTag)P(1,0:c#ui.graphics.Color)399@25143L264:OmegaAppearance.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(color) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1088397875, $dirty2, -1, "com.omegabot.ui.FontTag (OmegaAppearance.kt:398)");
            }
            TextStyle caption = OmegaType.INSTANCE.getCaption();
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f), null, 2, null), Dp.m7946constructorimpl(7), Dp.m7946constructorimpl(1)), color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : TextUnitKt.getSp(11), (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer2, ($dirty2 & 14) | (($dirty2 << 3) & 896), 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaAppearanceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaAppearanceKt.FontTag_RPmYEkk$lambda$22(text, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Radio(final boolean on, Composer $composer, final int $changed) {
        long jM5201copywmQWz5c;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-745084909);
        ComposerKt.sourceInformation($composer2, "C(Radio)407@25483L7,408@25495L255:OmegaAppearance.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(on) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745084909, $dirty, -1, "com.omegabot.ui.Radio (OmegaAppearance.kt:406)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), RoundedCornerShapeKt.getCircleShape());
            float fM7946constructorimpl = Dp.m7946constructorimpl(2);
            if (on) {
                jM5201copywmQWz5c = s.m9377getAccent0d7_KjU();
            } else {
                long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9385getInk20d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9385getInk20d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9385getInk20d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9385getInk20d7_KjU) : 0.0f);
            }
            Modifier modifier$iv = BorderKt.m272borderxT4_qwU(modifierClip, fM7946constructorimpl, jM5201copywmQWz5c, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1330032480, "C:OmegaAppearance.kt#ekthvz");
            $composer2.startReplaceGroup(649832387);
            ComposerKt.sourceInformation($composer2, "411@25684L64");
            if (on) {
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), RoundedCornerShapeKt.getCircleShape()), s.m9377getAccent0d7_KjU(), null, 2, null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaAppearanceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaAppearanceKt.Radio$lambda$24(on, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
