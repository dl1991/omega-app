package com.openminis.app.ui.quota;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.OpenInNewKt;
import androidx.compose.material.icons.filled.GroupKt;
import androidx.compose.material.icons.filled.Inventory2Kt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.MemoryKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.quota.PoolStatus;
import com.openminis.app.quota.QuotaAmounts;
import com.openminis.app.quota.QuotaBarRules;
import com.openminis.app.quota.QuotaConsoleLink;
import com.openminis.app.quota.QuotaFormat;
import com.openminis.app.quota.QuotaFreshness;
import com.openminis.app.quota.QuotaPool;
import com.openminis.app.quota.QuotaPoolBinding;
import com.openminis.app.quota.QuotaRulesKt;
import com.openminis.app.quota.QuotaStatus;
import com.openminis.app.quota.QuotaStatusRules;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.quota.QuotaStrings;
import com.openminis.app.quota.QuotaThresholds;
import com.openminis.app.quota.QuotaTone;
import com.openminis.app.quota.QuotaToneRules;
import com.openminis.app.quota.QuotaUtilization;
import com.openminis.app.quota.QuotaWindow;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadServer;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaUi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\r*\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\r*\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0011\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0007¢\u0006\u0002\u0010\u001d\u001a\u001d\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007¢\u0006\u0002\u0010#\u001a1\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010'\u001a%\u0010(\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010)\u001a\"\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0001H\u0002\u001a-\u0010-\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010\u0016\u001a\u00020\u000eH\u0003¢\u0006\u0002\u00102\u001a)\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\r2\b\b\u0002\u00107\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:\u001a\u001a\u0010;\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\r0<2\u0006\u0010=\u001a\u00020>\u001a-\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\t2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070B2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010C¨\u0006D"}, d2 = {"rememberQuotaStrings", "Lcom/openminis/app/quota/QuotaStrings;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/quota/QuotaStrings;", "currentLocale", "Ljava/util/Locale;", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Locale;", "QuotaWatch", "", "instanceId", "", "reason", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "Lcom/openminis/app/quota/QuotaTone;", "(Lcom/openminis/app/quota/QuotaTone;Landroidx/compose/runtime/Composer;I)J", "amountColor", "quotaOrange", "(Landroidx/compose/runtime/Composer;I)J", "QuotaUsageBar", "fraction", "", "tone", "modifier", "Landroidx/compose/ui/Modifier;", "(DLcom/openminis/app/quota/QuotaTone;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "QuotaStatusChip", "status", "Lcom/openminis/app/quota/PoolStatus;", "(Lcom/openminis/app/quota/PoolStatus;Landroidx/compose/runtime/Composer;I)V", "QuotaWindowLine", "window", "Lcom/openminis/app/quota/QuotaWindow;", "pool", "Lcom/openminis/app/quota/QuotaPool;", "(Lcom/openminis/app/quota/QuotaWindow;Lcom/openminis/app/quota/QuotaPool;Landroidx/compose/runtime/Composer;I)V", "QuotaPoolRow", "detailed", "", "(Lcom/openminis/app/quota/QuotaPool;Lcom/openminis/app/quota/PoolStatus;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PoolDetails", "(Lcom/openminis/app/quota/QuotaPool;Lcom/openminis/app/quota/QuotaTone;ZLandroidx/compose/runtime/Composer;I)V", "headlineAmount", "locale", "strings", "CapLine", "amounts", "Lcom/openminis/app/quota/QuotaAmounts;", "total", "Ljava/math/BigDecimal;", "(Lcom/openminis/app/quota/QuotaPool;Lcom/openminis/app/quota/QuotaAmounts;Ljava/math/BigDecimal;Lcom/openminis/app/quota/QuotaTone;Landroidx/compose/runtime/Composer;I)V", "QuotaCircleIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "size", "", "QuotaCircleIcon-3IgeMak", "(Landroidx/compose/ui/graphics/vector/ImageVector;JILandroidx/compose/runtime/Composer;II)V", "scopeIcon", "Lkotlin/Pair;", "t", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "QuotaConsoleLinkRow", "url", "onOpen", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuotaUiKt {

    /* JADX INFO: compiled from: QuotaUi.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaTone.values().length];
            try {
                iArr[QuotaTone.normal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaTone.healthy.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaTone.caution.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaTone.critical.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaTone.muted.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit CapLine$lambda$22(QuotaPool quotaPool, QuotaAmounts quotaAmounts, BigDecimal bigDecimal, QuotaTone quotaTone, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        CapLine(quotaPool, quotaAmounts, bigDecimal, quotaTone, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit CapLine$lambda$26(QuotaPool quotaPool, QuotaAmounts quotaAmounts, BigDecimal bigDecimal, QuotaTone quotaTone, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        CapLine(quotaPool, quotaAmounts, bigDecimal, quotaTone, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PoolDetails$lambda$19(QuotaPool quotaPool, QuotaTone quotaTone, boolean z, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PoolDetails(quotaPool, quotaTone, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaCircleIcon_3IgeMak$lambda$28(ImageVector imageVector, long j, int i, int i2, int i3, Composer composer, int i4) {
        m115QuotaCircleIcon3IgeMak(imageVector, j, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaConsoleLinkRow$lambda$33(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        QuotaConsoleLinkRow(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaPoolRow$lambda$16(QuotaPool quotaPool, PoolStatus poolStatus, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        QuotaPoolRow(quotaPool, poolStatus, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaStatusChip$lambda$8(PoolStatus poolStatus, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        QuotaStatusChip(poolStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaUsageBar$lambda$6(double d, QuotaTone quotaTone, Modifier modifier, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        QuotaUsageBar(d, quotaTone, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaWatch$lambda$4(String str, String str2, int i, Composer composer, int i2) {
        QuotaWatch(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaWindowLine$lambda$13(QuotaWindow quotaWindow, QuotaPool quotaPool, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        QuotaWindowLine(quotaWindow, quotaPool, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final QuotaStrings rememberQuotaStrings(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1869748193);
        ComposerKt.sourceInformation($composer, "C(rememberQuotaStrings)120@5868L7,121@5887L51:QuotaUi.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1869748193, $changed, -1, "com.openminis.app.ui.quota.rememberQuotaStrings (QuotaUi.kt:119)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(-952098492);
        ComposerKt.sourceInformation($composer, "CC(remember):QuotaUi.kt#9igjgp");
        boolean invalid$iv = $composer.changed(context);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new QuotaResourceStrings(context);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        QuotaResourceStrings quotaResourceStrings = (QuotaResourceStrings) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return quotaResourceStrings;
    }

    public static final Locale currentLocale(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1054404047);
        ComposerKt.sourceInformation($composer, "C(currentLocale)126@6023L7:QuotaUi.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1054404047, $changed, -1, "com.openminis.app.ui.quota.currentLocale (QuotaUi.kt:125)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Configuration config = ((Context) objConsume).getResources().getConfiguration();
        Locale locale = config.getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return locale;
    }

    public static final void QuotaWatch(final String instanceId, final String reason, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Composer $composer2 = $composer.startRestartGroup(1527553645);
        ComposerKt.sourceInformation($composer2, "C(QuotaWatch)140@6573L165,140@6544L194:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(reason) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1527553645, $dirty, -1, "com.openminis.app.ui.quota.QuotaWatch (QuotaUi.kt:139)");
            }
            $composer2.startReplaceGroup(1532475702);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuotaUi.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return QuotaUiKt.QuotaWatch$lambda$3$lambda$2(instanceId, reason, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(instanceId, (Function1) it$iv, $composer2, $dirty & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaWatch$lambda$4(instanceId, reason, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult QuotaWatch$lambda$3$lambda$2(final String $instanceId, String $reason, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        if ($instanceId != null) {
            QuotaStore.INSTANCE.beginWatching($instanceId, $reason);
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.quota.QuotaUiKt$QuotaWatch$lambda$3$lambda$2$$inlined$onDispose$1
            public void dispose() {
                if ($instanceId != null) {
                    QuotaStore.INSTANCE.endWatching($instanceId);
                }
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long color(QuotaTone $this$color, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long j;
        Intrinsics.checkNotNullParameter($this$color, "<this>");
        $composer.startReplaceGroup(644709248);
        ComposerKt.sourceInformation($composer, "C(color)151@6934L7:QuotaUi.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(644709248, $changed, -1, "com.openminis.app.ui.quota.color (QuotaUi.kt:150)");
        }
        CompositionLocal this_$iv = ChatColorsKt.getLocalChatPalette();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ((ChatPalette) objConsume).isDark();
        switch (WhenMappings.$EnumSwitchMapping$0[$this$color.ordinal()]) {
            case 1:
                $composer.startReplaceGroup(1080877465);
                ComposerKt.sourceInformation($composer, "153@7016L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(1080878997);
                $composer.endReplaceGroup();
                j = OmegaTokens.INSTANCE.getOk-0d7_KjU();
                break;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                $composer.startReplaceGroup(1080882393);
                $composer.endReplaceGroup();
                j = OmegaTokens.INSTANCE.getWarn-0d7_KjU();
                break;
            case 4:
                $composer.startReplaceGroup(1080885943);
                $composer.endReplaceGroup();
                j = OmegaTokens.INSTANCE.getBad-0d7_KjU();
                break;
            case 5:
                $composer.startReplaceGroup(1080890651);
                ComposerKt.sourceInformation($composer, "157@7411L11");
                j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(1080875777);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long amountColor(QuotaTone $this$amountColor, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long jColor;
        Intrinsics.checkNotNullParameter($this$amountColor, "<this>");
        $composer.startReplaceGroup(1452515720);
        ComposerKt.sourceInformation($composer, "C(amountColor):QuotaUi.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1452515720, $changed, -1, "com.openminis.app.ui.quota.amountColor (QuotaUi.kt:163)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[$this$amountColor.ordinal()]) {
            case 1:
            case 2:
                $composer.startReplaceGroup(-1087863974);
                ComposerKt.sourceInformation($composer, "164@7670L11");
                jColor = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-1087863272);
                ComposerKt.sourceInformation($composer, "165@7704L7");
                jColor = color($this$amountColor, $composer, $changed & 14);
                $composer.endReplaceGroup();
                break;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jColor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long quotaOrange(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        $composer.startReplaceGroup(377914279);
        ComposerKt.sourceInformation($composer, "C(quotaOrange)169@7781L7:QuotaUi.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(377914279, $changed, -1, "com.openminis.app.ui.quota.quotaOrange (QuotaUi.kt:169)");
        }
        long jColor = color(QuotaTone.caution, $composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jColor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void QuotaUsageBar(final double fraction, final QuotaTone tone, Modifier modifier, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(tone, "tone");
        Composer $composer2 = $composer.startRestartGroup(548000684);
        ComposerKt.sourceInformation($composer2, "C(QuotaUsageBar)P(!1,2)316@15636L7,322@15806L11,317@15648L529:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(fraction) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tone) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(548000684, $dirty2, -1, "com.openminis.app.ui.quota.QuotaUsageBar (QuotaUi.kt:315)");
            }
            long fill = color(tone, $composer2, ($dirty2 >> 3) & 14);
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), Dp.constructor-impl(6)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3))), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            modifier3 = modifier4;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1773540221, "C:QuotaUi.kt#flmudw");
            $composer2.startReplaceGroup(-1165589632);
            ComposerKt.sourceInformation($composer2, "325@15898L263");
            if (fraction > 0.0d) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 2, (Object) null), (float) fraction), Dp.constructor-impl(6)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3))), fill, (Shape) null, 2, (Object) null), $composer2, 0);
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
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaUsageBar$lambda$6(fraction, tone, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void QuotaStatusChip(final PoolStatus status, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        String label;
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(-2038946222);
        ComposerKt.sourceInformation($composer2, "C(QuotaStatusChip)340@16323L7,348@16768L7,349@16780L675:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(status) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2038946222, $dirty, -1, "com.openminis.app.ui.quota.QuotaStatusChip (QuotaUi.kt:339)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            QuotaTone tone = QuotaToneRules.INSTANCE.tone(status);
            if (status.getFreshness() == QuotaFreshness.stale && tone != QuotaTone.muted) {
                label = context.getString(R.string.quota_status_stale, QuotaText.INSTANCE.statusName(context, status.getStatus()));
            } else {
                label = status.getFreshness() == QuotaFreshness.expired ? context.getString(R.string.quota_status_expired) : QuotaText.INSTANCE.statusName(context, status.getStatus());
            }
            Intrinsics.checkNotNull(label);
            long c = color(tone, $composer2, 0);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(c, tone == QuotaTone.normal ? 0.08f : 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1610619777, "C357@17122L56,360@17246L10,358@17187L262:QuotaUi.kt#flmudw");
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), RoundedCornerShapeKt.getCircleShape()), c, (Shape) null, 2, (Object) null), $composer2, 0);
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall();
            FontWeight medium = FontWeight.Companion.getMedium();
            $composer2.startReplaceGroup(1575982634);
            ComposerKt.sourceInformation($composer2, "362@17377L11");
            long j = tone == QuotaTone.normal ? MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU() : c;
            $composer2.endReplaceGroup();
            TextKt.Text--4IGK_g(label, (Modifier) null, j, 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, labelSmall, $composer2, 196608, 3072, 57306);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaStatusChip$lambda$8(status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:51:0x0259  */
    /* JADX WARN: Code duplicated, block: B:54:0x0265  */
    /* JADX WARN: Code duplicated, block: B:55:0x026b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0363  */
    /* JADX WARN: Code duplicated, block: B:67:0x0368  */
    /* JADX WARN: Code duplicated, block: B:70:0x036d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0396  */
    /* JADX WARN: Code duplicated, block: B:73:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:75:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0468  */
    /* JADX WARN: Code duplicated, block: B:81:0x0497  */
    /* JADX WARN: Code duplicated, block: B:84:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:85:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:88:0x057f  */
    public static final void QuotaWindowLine(final QuotaWindow window, final QuotaPool pool, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        QuotaStatus quotaStatusStatus;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        QuotaAmounts amounts;
        BigDecimal remaining;
        Long resetsAt;
        Composer $composer2;
        long jColor;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Composer $composer3 = $composer.startRestartGroup(-1041972678);
        ComposerKt.sourceInformation($composer3, "C(QuotaWindowLine)P(1)371@17649L7,372@17675L22,373@17715L15,381@18045L1463:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(window) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(pool) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1041972678, $dirty, -1, "com.openminis.app.ui.quota.QuotaWindowLine (QuotaUi.kt:370)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            QuotaStrings strings = rememberQuotaStrings($composer3, 0);
            Locale locale = currentLocale($composer3, 0);
            QuotaUtilization util = QuotaRulesKt.utilization(window, pool.getKind(), pool.getUnlimited());
            Double fraction = QuotaBarRules.INSTANCE.windowFraction(window, pool);
            QuotaToneRules quotaToneRules = QuotaToneRules.INSTANCE;
            if (util == null || (quotaStatusStatus = QuotaStatusRules.INSTANCE.status(util, new QuotaThresholds((BigDecimal) null, (BigDecimal) null, (Map) null, 7, (DefaultConstructorMarker) null))) == null) {
                quotaStatusStatus = QuotaStatus.unknown;
            }
            QuotaTone tone = quotaToneRules.tone(quotaStatusStatus, QuotaFreshness.fresh, util != null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 762740500, "C382@18112L1037:QuotaUi.kt#flmudw");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$QuotaWindowLine_u24lambda_u2412_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 174268994, "C385@18280L10,383@18178L185,388@18376L27:QuotaUi.kt#flmudw");
                TextKt.Text--4IGK_g(QuotaFormat.INSTANCE.windowLabel(window, strings), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 196608, 0, 65502);
                SpacerKt.Spacer(RowScope.weight$default($this$QuotaWindowLine_u24lambda_u2412_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                amounts = window.getAmounts();
                if (amounts != null) {
                    remaining = amounts.getRemaining();
                } else {
                    remaining = null;
                }
                if (util != null) {
                    $composer3.startReplaceGroup(174556394);
                    ComposerKt.sourceInformation($composer3, "393@18626L10,391@18506L280");
                    String strPercentUsedText = QuotaFormat.INSTANCE.percentUsedText(util.getPercent(), strings);
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                    if (tone == QuotaTone.healthy) {
                        $composer3.startReplaceGroup(698375056);
                        ComposerKt.sourceInformation($composer3, "394@18721L11");
                        jColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    } else {
                        $composer3.startReplaceGroup(698375911);
                        ComposerKt.sourceInformation($composer3, "394@18760L7");
                        jColor = color(tone, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    TextKt.Text--4IGK_g(strPercentUsedText, (Modifier) null, jColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall, $composer3, 0, 0, 65530);
                    $composer3.endReplaceGroup();
                } else if (remaining != null) {
                    $composer3.startReplaceGroup(174894604);
                    ComposerKt.sourceInformation($composer3, "399@19014L10,400@19078L11,397@18847L278");
                    String string = context.getString(R.string.quota_left, QuotaFormat.INSTANCE.amount(remaining, pool.getUnit(), locale, strings));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    TextKt.Text--4IGK_g(string, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(175192514);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1222289324);
                ComposerKt.sourceInformation($composer3, "404@19180L29");
                if (fraction != null) {
                    QuotaUsageBar(fraction.doubleValue(), tone, null, $composer3, 0, 4);
                }
                $composer3.endReplaceGroup();
                resetsAt = window.getResetsAt();
                $composer3.startReplaceGroup(-1222286644);
                ComposerKt.sourceInformation($composer3, "*408@19388L10,409@19449L11,406@19253L239");
                if (resetsAt == null) {
                    $composer2 = $composer3;
                } else {
                    long it = resetsAt.longValue();
                    String string2 = context.getString(R.string.quota_resets, QuotaText.relative$default(QuotaText.INSTANCE, context, it, 0L, 4, null));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(string2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 762740500, "C382@18112L1037:QuotaUi.kt#flmudw");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$QuotaWindowLine_u24lambda_u2412_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 174268994, "C385@18280L10,383@18178L185,388@18376L27:QuotaUi.kt#flmudw");
            TextKt.Text--4IGK_g(QuotaFormat.INSTANCE.windowLabel(window, strings), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 196608, 0, 65502);
            SpacerKt.Spacer(RowScope.weight$default($this$QuotaWindowLine_u24lambda_u2412_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            amounts = window.getAmounts();
            if (amounts != null) {
                remaining = amounts.getRemaining();
            } else {
                remaining = null;
            }
            if (util != null) {
                $composer3.startReplaceGroup(174556394);
                ComposerKt.sourceInformation($composer3, "393@18626L10,391@18506L280");
                String strPercentUsedText2 = QuotaFormat.INSTANCE.percentUsedText(util.getPercent(), strings);
                TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall();
                if (tone == QuotaTone.healthy) {
                    $composer3.startReplaceGroup(698375056);
                    ComposerKt.sourceInformation($composer3, "394@18721L11");
                    jColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                } else {
                    $composer3.startReplaceGroup(698375911);
                    ComposerKt.sourceInformation($composer3, "394@18760L7");
                    jColor = color(tone, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                TextKt.Text--4IGK_g(strPercentUsedText2, (Modifier) null, jColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall2, $composer3, 0, 0, 65530);
                $composer3.endReplaceGroup();
            } else if (remaining != null) {
                $composer3.startReplaceGroup(174894604);
                ComposerKt.sourceInformation($composer3, "399@19014L10,400@19078L11,397@18847L278");
                String string3 = context.getString(R.string.quota_left, QuotaFormat.INSTANCE.amount(remaining, pool.getUnit(), locale, strings));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                TextKt.Text--4IGK_g(string3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(175192514);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1222289324);
            ComposerKt.sourceInformation($composer3, "404@19180L29");
            if (fraction != null) {
                QuotaUsageBar(fraction.doubleValue(), tone, null, $composer3, 0, 4);
            }
            $composer3.endReplaceGroup();
            resetsAt = window.getResetsAt();
            $composer3.startReplaceGroup(-1222286644);
            ComposerKt.sourceInformation($composer3, "*408@19388L10,409@19449L11,406@19253L239");
            if (resetsAt == null) {
                $composer2 = $composer3;
            } else {
                long it2 = resetsAt.longValue();
                String string4 = context.getString(R.string.quota_resets, QuotaText.relative$default(QuotaText.INSTANCE, context, it2, 0L, 4, null));
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(string4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaWindowLine$lambda$13(window, pool, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void QuotaPoolRow(final QuotaPool pool, final PoolStatus status, boolean detailed, Modifier modifier, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        boolean z;
        Modifier modifier2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        QuotaTone tone;
        boolean detailed2;
        TextStyle bodyLarge;
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(146093457);
        ComposerKt.sourceInformation($composer2, "C(QuotaPoolRow)P(2,3)423@19855L7,424@19881L22,425@19921L15,427@19984L1640:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(pool) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(status) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = detailed;
        } else if (($changed & 384) == 0) {
            z = detailed;
            $dirty |= $composer2.changed(z) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        } else {
            z = detailed;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            boolean detailed3 = i2 != 0 ? false : z;
            Modifier modifier4 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(146093457, $dirty2, -1, "com.openminis.app.ui.quota.QuotaPoolRow (QuotaUi.kt:422)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            QuotaStrings strings = rememberQuotaStrings($composer2, 0);
            Locale locale = currentLocale($composer2, 0);
            QuotaTone tone2 = QuotaToneRules.INSTANCE.tone(status);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            modifier3 = modifier4;
            Modifier modifier$iv$iv = AlphaKt.alpha(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(2), 1, (Object) null), status.getFreshness() == QuotaFreshness.stale ? 0.6f : 1.0f);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2131798210, "C434@20240L1023:QuotaUi.kt#flmudw");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv2 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((384 >> 6) & 112) | 6;
            RowScope $this$QuotaPoolRow_u24lambda_u2415_u24lambda_u2414 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 18655410, "C437@20401L10,435@20306L273,446@20719L47:QuotaUi.kt#flmudw");
            TextKt.Text--4IGK_g(QuotaText.INSTANCE.poolName(context, pool), $this$QuotaPoolRow_u24lambda_u2415_u24lambda_u2414.weight(Modifier.Companion, 1.0f, false), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 3120, 55292);
            $composer2.startReplaceGroup(1801725424);
            ComposerKt.sourceInformation($composer2, "443@20624L28,444@20669L23");
            if (detailed3) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                QuotaStatusChip(status, $composer2, ($dirty2 >> 3) & 14);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.widthIn-VpY3zN4$default(RowScope.weight$default($this$QuotaPoolRow_u24lambda_u2415_u24lambda_u2414, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(8), 0.0f, 2, (Object) null), $composer2, 0);
            String headline = headlineAmount(pool, locale, strings);
            $composer2.startReplaceGroup(1801733783);
            ComposerKt.sourceInformation($composer2, "453@21173L13,449@20930L309");
            if (status.getFreshness() == QuotaFreshness.expired || headline == null) {
                tone = tone2;
            } else {
                if (detailed3) {
                    $composer2.startReplaceGroup(1801739433);
                    ComposerKt.sourceInformation($composer2, "451@21022L10");
                    bodyLarge = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleMedium();
                } else {
                    $composer2.startReplaceGroup(1801740775);
                    ComposerKt.sourceInformation($composer2, "451@21064L10");
                    bodyLarge = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge();
                }
                $composer2.endReplaceGroup();
                TextStyle textStyle = bodyLarge;
                tone = tone2;
                TextKt.Text--4IGK_g(headline, (Modifier) null, amountColor(tone, $composer2, 0), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, textStyle, $composer2, 196608, 3072, 57306);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (status.getFreshness() == QuotaFreshness.expired) {
                $composer2.startReplaceGroup(2132834136);
                ComposerKt.sourceInformation($composer2, "461@21442L10,462@21502L11,459@21334L211");
                String string = context.getString(R.string.quota_data_expired);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                TextKt.Text--4IGK_g(string, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2133067690);
                ComposerKt.sourceInformation($composer2, "465@21575L33");
                PoolDetails(pool, tone, detailed3, $composer2, ($dirty2 & 14) | ($dirty2 & 896));
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            detailed2 = detailed3;
        } else {
            $composer2.skipToGroupEnd();
            detailed2 = z;
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = detailed2;
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaPoolRow$lambda$16(pool, status, z2, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PoolDetails(final QuotaPool pool, final QuotaTone tone, final boolean detailed, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2;
        String str;
        Composer $composer3 = $composer.startRestartGroup(1643111042);
        ComposerKt.sourceInformation($composer3, "C(PoolDetails)P(1,2)472@21750L7,473@21776L22,474@21816L15,503@23049L10,504@23105L11,501@22953L191:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(pool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(tone) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(detailed) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1643111042, $dirty2, -1, "com.openminis.app.ui.quota.PoolDetails (QuotaUi.kt:471)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            QuotaStrings strings = rememberQuotaStrings($composer3, 0);
            Locale localeCurrentLocale = currentLocale($composer3, 0);
            QuotaAmounts amounts = pool.getAmounts();
            $composer3.startReplaceGroup(-2073324);
            ComposerKt.sourceInformation($composer3, "*489@22522L10,489@22566L11,489@22491L104");
            String str2 = "getString(...)";
            if (amounts == null) {
                str2 = "getString(...)";
                context = context;
                strings = strings;
                $composer2 = $composer3;
                $dirty2 = $dirty2;
            } else {
                BigDecimal total = amounts.getTotal();
                $composer3.startReplaceGroup(-2071827);
                ComposerKt.sourceInformation($composer3, "479@22048L35");
                if ((pool.getKind() == QuotaPool.Kind.spendCap || pool.getKind() == QuotaPool.Kind.allowance) && total != null) {
                    CapLine(pool, amounts, total, tone, $composer3, ($dirty2 & 14) | (($dirty2 << 6) & 7168));
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-2066246);
                ComposerKt.sourceInformation($composer3, "484@22290L10,485@22351L11,482@22176L218");
                if (detailed && pool.getKind() == QuotaPool.Kind.prepaidBalance) {
                    String string = context.getString(R.string.quota_prepaid_no_percent);
                    Intrinsics.checkNotNullExpressionValue(string, str2);
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(string, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                String it = QuotaFormat.INSTANCE.breakdown(amounts, pool.getUnit(), localeCurrentLocale, strings);
                if (it != null) {
                    TextKt.Text--4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                }
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2049853);
            ComposerKt.sourceInformation($composer2, "495@22778L10,496@22839L7,493@22674L183");
            if (pool.getVerdict() != QuotaPool.Verdict.rejected) {
                str = str2;
            } else {
                String string2 = context.getString(R.string.quota_account_rejected);
                String str3 = str2;
                Intrinsics.checkNotNullExpressionValue(string2, str3);
                str = str3;
                TextKt.Text--4IGK_g(string2, (Modifier) null, color(QuotaTone.critical, $composer2, 6), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2041583);
            ComposerKt.sourceInformation($composer2, "*499@22891L25");
            Iterable $this$forEach$iv = pool.getWindows();
            for (Object element$iv : $this$forEach$iv) {
                QuotaWindowLine((QuotaWindow) element$iv, pool, $composer2, ($dirty2 << 3) & 112);
                strings = strings;
            }
            $composer2.endReplaceGroup();
            if (pool.getUnlimited()) {
                String string3 = context.getString(R.string.quota_no_limit);
                Intrinsics.checkNotNullExpressionValue(string3, str);
                TextKt.Text--4IGK_g(string3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.PoolDetails$lambda$19(pool, tone, detailed, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String headlineAmount(QuotaPool pool, Locale locale, QuotaStrings strings) {
        QuotaAmounts a = pool.getAmounts();
        if (a == null) {
            return null;
        }
        BigDecimal it = a.getRemaining();
        if (it != null) {
            return QuotaFormat.INSTANCE.amount(it, pool.getUnit(), locale, strings);
        }
        BigDecimal t = a.getTotal();
        BigDecimal u = a.getUsed();
        if (t == null || u == null) {
            return null;
        }
        QuotaFormat quotaFormat = QuotaFormat.INSTANCE;
        BigDecimal bigDecimalSubtract = t.subtract(u);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return quotaFormat.amount(bigDecimalSubtract, pool.getUnit(), locale, strings);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:83:0x032a  */
    private static final void CapLine(final QuotaPool pool, final QuotaAmounts amounts, final BigDecimal total, final QuotaTone tone, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        String str;
        Composer $composer3 = $composer.startRestartGroup(-528870060);
        ComposerKt.sourceInformation($composer3, "C(CapLine)P(1!1,3)521@23743L7,522@23769L22,523@23809L15,526@23986L573:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(pool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(amounts) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(total) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(tone) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-528870060, $dirty2, -1, "com.openminis.app.ui.quota.CapLine (QuotaUi.kt:520)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            QuotaStrings strings = rememberQuotaStrings($composer3, 0);
            Locale locale = currentLocale($composer3, 0);
            BigDecimal it = amounts.getUsed();
            if (it == null) {
                BigDecimal it2 = amounts.getRemaining();
                it = it2 != null ? total.subtract(it2) : null;
                if (it == null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj, Object obj2) {
                                return QuotaUiKt.CapLine$lambda$22(pool, amounts, total, tone, $changed, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            QuotaUtilization util = QuotaRulesKt.computedUtilization(amounts, pool.getKind(), pool.getUnlimited());
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1266581284, "C534@24458L10,535@24514L11,528@24127L426:QuotaUi.kt#flmudw");
            Double dPoolFraction = QuotaBarRules.INSTANCE.poolFraction(pool);
            $composer3.startReplaceGroup(-1760257238);
            ComposerKt.sourceInformation($composer3, "*527@24093L23");
            if (dPoolFraction == null) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                QuotaUsageBar(dPoolFraction.doubleValue(), tone, null, $composer2, ($dirty2 >> 6) & 112, 4);
            }
            $composer2.endReplaceGroup();
            String string = r13.getString(R.string.quota_of_used, QuotaFormat.INSTANCE.amount(it, pool.getUnit(), locale, strings), QuotaFormat.INSTANCE.amount(total, pool.getUnit(), locale, strings));
            if (util != null) {
                str = " · " + QuotaFormat.INSTANCE.percent(util.getPercent());
                if (str == null) {
                }
                Composer $composer4 = $composer2;
                TextKt.Text--4IGK_g(string + str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            str = "";
            Composer $composer5 = $composer2;
            TextKt.Text--4IGK_g(string + str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall(), $composer5, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.CapLine$lambda$26(pool, amounts, total, tone, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: QuotaCircleIcon-3IgeMak, reason: not valid java name */
    public static final void m115QuotaCircleIcon3IgeMak(final ImageVector icon, final long tint, int size, Composer $composer, final int $changed, final int i) {
        int size2;
        int size3;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer2 = $composer.startRestartGroup(-2056184025);
        ComposerKt.sourceInformation($composer2, "C(QuotaCircleIcon)P(!1,2:c#ui.graphics.Color)545@24781L240:QuotaUi.kt#flmudw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            size2 = size;
        } else if (($changed & 384) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        } else {
            size2 = size;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                size2 = 22;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2056184025, $dirty2, -1, "com.openminis.app.ui.quota.QuotaCircleIcon (QuotaUi.kt:544)");
            }
            int $this$dp$iv = size2;
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl($this$dp$iv)), RoundedCornerShapeKt.getCircleShape()), tint, (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1200342200, "C549@24914L101:QuotaUi.kt#flmudw");
            float $this$dp$iv2 = size2 * 0.6f;
            size3 = size2;
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl($this$dp$iv2)), Color.Companion.getWhite-0d7_KjU(), $composer2, ($dirty2 & 14) | 3120, 0);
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
            size3 = size2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i5 = size3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaCircleIcon_3IgeMak$lambda$28(icon, tint, i5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Pair<ImageVector, Color> scopeIcon(QuotaPoolBinding.Target t) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(t, "t");
        if (Intrinsics.areEqual(t, QuotaPoolBinding.Target.Subject.INSTANCE)) {
            return TuplesKt.to(GroupKt.getGroup(Icons.Filled.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getAccent-0d7_KjU()));
        }
        if ((t instanceof QuotaPoolBinding.Target.Model) || (t instanceof QuotaPoolBinding.Target.ModelFamily)) {
            return TuplesKt.to(MemoryKt.getMemory(Icons.Filled.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getAccent2-0d7_KjU()));
        }
        if (t instanceof QuotaPoolBinding.Target.Product) {
            return TuplesKt.to(Inventory2Kt.getInventory2(Icons.Filled.INSTANCE), Color.box-impl(OmegaTokens.INSTANCE.getAccent2-0d7_KjU()));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void QuotaConsoleLinkRow(final String url, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        int $dirty;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(function0, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(1777048213);
        ComposerKt.sourceInformation($composer2, "C(QuotaConsoleLinkRow)P(2,1)565@25732L7,572@25992L85,567@25811L1093:QuotaUi.kt#flmudw");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(url) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        } else {
            modifier2 = modifier;
        }
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1777048213, $dirty2, -1, "com.openminis.app.ui.quota.QuotaConsoleLinkRow (QuotaUi.kt:564)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            final String hint = context.getString(R.string.quota_console_link_hint);
            Intrinsics.checkNotNullExpressionValue(hint, "getString(...)");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            $dirty = $dirty2;
            Modifier modifier5 = ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            $composer2.startReplaceGroup(-862012004);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuotaUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(context) | $composer2.changed(hint);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj) {
                        return QuotaUiKt.QuotaConsoleLinkRow$lambda$30$lambda$29(context, hint, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SemanticsModifierKt.semantics$default(modifier5, false, (Function1) it$iv, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            modifier3 = modifier4;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$QuotaConsoleLinkRow_u24lambda_u2432 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 326080981, "C575@26154L85,576@26248L29,577@26286L373,588@26795L11,585@26668L230:QuotaUi.kt#flmudw");
            m115QuotaCircleIcon3IgeMak(LanguageKt.getLanguage(Icons.Filled.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), 28, $composer2, 384, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
            Modifier modifier$iv = RowScope.weight$default($this$QuotaConsoleLinkRow_u24lambda_u2432, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1334091843, "C578@26333L43,578@26400L10,578@26328L93,581@26546L10,582@26606L11,579@26434L215:QuotaUi.kt#flmudw");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.quota_console_link, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 0, 65534);
            TextKt.Text--4IGK_g(QuotaConsoleLink.INSTANCE.host(url), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            IconKt.Icon-ww6aTOc(OpenInNewKt.getOpenInNew(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 432, 0);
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
            $dirty = $dirty2;
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaUiKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaUiKt.QuotaConsoleLinkRow$lambda$33(url, function0, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaConsoleLinkRow$lambda$30$lambda$29(Context $context, String $hint, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $context.getString(R.string.quota_console_link) + ", " + $hint);
        return Unit.INSTANCE;
    }
}
