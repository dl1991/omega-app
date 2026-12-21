package com.openminis.app.ui.quota;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.ErrorKt;
import androidx.compose.material.icons.filled.TimerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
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
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.quota.PoolStatus;
import com.openminis.app.quota.QuotaFreshness;
import com.openminis.app.quota.QuotaLevel;
import com.openminis.app.quota.QuotaLowRules;
import com.openminis.app.quota.QuotaPickerHintRules;
import com.openminis.app.quota.QuotaPool;
import com.openminis.app.quota.QuotaState;
import com.openminis.app.quota.QuotaStatus;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.quota.QuotaStrings;
import com.openminis.app.quota.QuotaTone;
import com.openminis.app.quota.QuotaToneRules;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.sandbox.NativeOffloadServer;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: QuotaPickerHints.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\t\u001a\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a\u001d\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0010\u001a\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a)\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0002\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0003X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"QuotaSectionHeaderBadge", "", "instanceId", "", "onTap", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ModelQuotaMemberPill", "modelId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "memberPillSpoken", "context", "Landroid/content/Context;", "p", "Lcom/openminis/app/quota/QuotaPickerHintRules$MemberPill;", "ModelQuotaHintView", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "statusWord", "s", "Lcom/openminis/app/quota/QuotaStatus;", "rememberQuotaLow", "", "isAuthed", "(ZLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Z", "quotaDotColor", "Landroidx/compose/ui/graphics/Color;", "quotaLow", "(ZZ)J", "ModelQuotaStatusDot", "activeEntryId", "Lkotlinx/coroutines/flow/StateFlow;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(ZLkotlinx/coroutines/flow/StateFlow;Lcom/openminis/app/data/repository/ProviderRepository;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "st", "Lcom/openminis/app/quota/QuotaState;", "entryId", "config", "Lcom/openminis/app/data/model/ProviderConfig;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuotaPickerHintsKt {

    /* JADX INFO: compiled from: QuotaPickerHints.kt */
    @Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QuotaLevel.values().length];
            try {
                iArr[QuotaLevel.normal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaLevel.low.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaLevel.depleted.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QuotaStatus.values().length];
            try {
                iArr2[QuotaStatus.exhausted.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[QuotaStatus.rateLimited.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[QuotaStatus.low.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[QuotaStatus.available.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[QuotaStatus.unknown.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ModelQuotaHintView$lambda$16(String str, String str2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ModelQuotaHintView(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ModelQuotaHintView$lambda$20(String str, String str2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ModelQuotaHintView(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ModelQuotaMemberPill$lambda$14(String str, String str2, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ModelQuotaMemberPill(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ModelQuotaMemberPill$lambda$9(String str, String str2, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ModelQuotaMemberPill(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelQuotaStatusDot$lambda$28(boolean z, StateFlow stateFlow, ProviderRepository providerRepository, int i, Composer composer, int i2) {
        ModelQuotaStatusDot(z, stateFlow, providerRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaSectionHeaderBadge$lambda$1(String str, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        QuotaSectionHeaderBadge(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaSectionHeaderBadge$lambda$2(String str, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        QuotaSectionHeaderBadge(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit QuotaSectionHeaderBadge$lambda$7(String str, Function0 function0, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        QuotaSectionHeaderBadge(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void QuotaSectionHeaderBadge(final String instanceId, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Composer $composer3 = $composer.startRestartGroup(-267689842);
        ComposerKt.sourceInformation($composer3, "C(QuotaSectionHeaderBadge)87@3912L40,88@3984L16,89@4019L22,90@4059L15,91@4106L7,96@4408L7,96@4385L31,104@4777L17,106@4927L133,99@4559L1063:QuotaPickerHints.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267689842, $dirty2, -1, "com.openminis.app.ui.quota.QuotaSectionHeaderBadge (QuotaPickerHints.kt:86)");
            }
            QuotaUiKt.QuotaWatch(instanceId, "pickerAppeared", $composer3, ($dirty2 & 14) | 48);
            State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            QuotaStrings strings = QuotaUiKt.rememberQuotaStrings($composer3, 0);
            Locale locale = QuotaUiKt.currentLocale($composer3, 0);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            Pair head = QuotaState.headline$default(QuotaSectionHeaderBadge$lambda$0(st$delegate), instanceId, 0L, 2, (Object) null);
            if (head == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj, Object obj2) {
                            return QuotaPickerHintsKt.QuotaSectionHeaderBadge$lambda$1(instanceId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String text = QuotaPickerHintRules.INSTANCE.headerText((QuotaPool) head.getFirst(), (PoolStatus) head.getSecond(), locale, strings);
            if (text == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj, Object obj2) {
                            return QuotaPickerHintsKt.QuotaSectionHeaderBadge$lambda$2(instanceId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            QuotaTone tone = QuotaToneRules.INSTANCE.pillTone((PoolStatus) head.getSecond());
            QuotaLevel level = QuotaState.subjectLevel$default(QuotaSectionHeaderBadge$lambda$0(st$delegate), instanceId, 0L, 2, (Object) null);
            long fg = QuotaTagStyle.INSTANCE.m113foregroundF_KgnUc(level, QuotaUiKt.color(tone, $composer3, 0), $composer3, 384);
            final String label = context.getString(R.string.quota_account_quota_a11y, text);
            Intrinsics.checkNotNullExpressionValue(label, "getString(...)");
            final String hint = context.getString(R.string.quota_shows_details);
            Intrinsics.checkNotNullExpressionValue(hint, "getString(...)");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
            Modifier modifierThen = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), QuotaTagStyle.INSTANCE.m112backgroundXeAY9LY(level, $composer3, 48), (Shape) null, 2, (Object) null).then(function0 != null ? ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), (MutableInteractionSource) null, function0, 11, (Object) null) : Modifier.Companion);
            $composer2 = $composer3;
            $composer2.startReplaceGroup(-1086846348);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuotaPickerHints.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(label) | (($dirty2 & 112) == 32) | $composer2.changed(hint);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj) {
                        return QuotaPickerHintsKt.QuotaSectionHeaderBadge$lambda$5$lambda$4(label, function0, hint, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SemanticsModifierKt.semantics$default(modifierThen, false, (Function1) it$iv, 1, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(1));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1275945108, "C120@5395L10,112@5135L327:QuotaPickerHints.kt#flmudw");
            TextKt.Text--4IGK_g(text, (Modifier) null, fg, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (Object) null), $composer2, 199680, 3126, 54226);
            $composer2.startReplaceGroup(-513019393);
            ComposerKt.sourceInformation($composer2, "123@5504L102");
            if (function0 != null) {
                IconKt.Icon-ww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), fg, $composer2, 432, 0);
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
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            $changed = $changed;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaPickerHintsKt.QuotaSectionHeaderBadge$lambda$7(instanceId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final QuotaState QuotaSectionHeaderBadge$lambda$0(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuotaSectionHeaderBadge$lambda$5$lambda$4(String $label, final Function0 $onTap, String $hint, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $label);
        if ($onTap != null) {
            SemanticsPropertiesKt.onClick($this$semantics, $hint, new Function0() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Boolean.valueOf(QuotaPickerHintsKt.QuotaSectionHeaderBadge$lambda$5$lambda$4$lambda$3($onTap));
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean QuotaSectionHeaderBadge$lambda$5$lambda$4$lambda$3(Function0 $onTap) {
        $onTap.invoke();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void ModelQuotaMemberPill(final String instanceId, final String modelId, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Composer $composer2;
        final Function0<Unit> function1;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(function0, "onTap");
        Composer $composer3 = $composer.startRestartGroup(614186744);
        ComposerKt.sourceInformation($composer3, "C(ModelQuotaMemberPill)137@6110L45,138@6187L16,139@6222L22,140@6262L15,141@6309L7,143@6496L7,143@6463L41,151@6839L22,153@6946L115,146@6621L1060:QuotaPickerHints.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(modelId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(614186744, $dirty2, -1, "com.openminis.app.ui.quota.ModelQuotaMemberPill (QuotaPickerHints.kt:136)");
            }
            QuotaUiKt.QuotaWatch(instanceId, "groupMemberAppeared", $composer3, ($dirty2 & 14) | 48);
            State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            QuotaStrings strings = QuotaUiKt.rememberQuotaStrings($composer3, 0);
            Locale locale = QuotaUiKt.currentLocale($composer3, 0);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            QuotaPickerHintRules.MemberPill pill = QuotaPickerHintRules.INSTANCE.memberPill(QuotaState.modelView$default(ModelQuotaMemberPill$lambda$8(st$delegate), instanceId, modelId, 0L, 4, (Object) null), ModelQuotaMemberPill$lambda$8(st$delegate).getPools(), locale, strings);
            if (pill == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj, Object obj2) {
                            return QuotaPickerHintsKt.ModelQuotaMemberPill$lambda$9(instanceId, modelId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            long fg = QuotaTagStyle.INSTANCE.m113foregroundF_KgnUc(pill.getLevel(), QuotaUiKt.color(pill.getTone(), $composer3, 0), $composer3, 384);
            final String spoken = memberPillSpoken(context, pill);
            final String hint = context.getString(R.string.quota_shows_details);
            Intrinsics.checkNotNullExpressionValue(hint, "getString(...)");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            Modifier modifier = ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), QuotaTagStyle.INSTANCE.m112backgroundXeAY9LY(pill.getLevel(), $composer3, 48), (Shape) null, 2, (Object) null), false, (String) null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), (MutableInteractionSource) null, function0, 11, (Object) null);
            $composer2 = $composer3;
            $composer2.startReplaceGroup(-44821425);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuotaPickerHints.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(spoken) | $composer2.changed(hint) | (($dirty2 & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                function1 = function0;
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj) {
                        return QuotaPickerHintsKt.ModelQuotaMemberPill$lambda$12$lambda$11(spoken, hint, function1, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            } else {
                function1 = function0;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(SemanticsModifierKt.semantics$default(modifier, false, (Function1) it$iv, 1, (Object) null), Dp.constructor-impl(5), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -1135088227, "C168@7498L10,161@7280L285,170@7574L101:QuotaPickerHints.kt#flmudw");
            TextKt.Text--4IGK_g(pill.getText(), (Modifier) null, fg, TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (Object) null), $composer2, 199680, 3078, 56274);
            IconKt.Icon-ww6aTOc(ChevronRightKt.getChevronRight(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), fg, $composer2, 432, 0);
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
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function1 = function0;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaPickerHintsKt.ModelQuotaMemberPill$lambda$14(instanceId, modelId, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final QuotaState ModelQuotaMemberPill$lambda$8(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelQuotaMemberPill$lambda$12$lambda$11(String $spoken, String $hint, final Function0 $onTap, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $spoken);
        SemanticsPropertiesKt.onClick($this$semantics, $hint, new Function0() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda4
            public final Object invoke() {
                return Boolean.valueOf(QuotaPickerHintsKt.ModelQuotaMemberPill$lambda$12$lambda$11$lambda$10($onTap));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelQuotaMemberPill$lambda$12$lambda$11$lambda$10(Function0 $onTap) {
        $onTap.invoke();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String memberPillSpoken(Context context, QuotaPickerHintRules.MemberPill p) throws NoWhenBranchMatchedException {
        String value = p.getText();
        switch (WhenMappings.$EnumSwitchMapping$0[p.getLevel().ordinal()]) {
            case 1:
                break;
            case 2:
                value = value + context.getString(R.string.quota_low_suffix);
                break;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                value = value + ", " + context.getString(R.string.quota_used_up);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (p.isModelSpecific()) {
            String string = context.getString(R.string.quota_model_own_a11y, value);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.quota_account_quota_a11y, value);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void ModelQuotaHintView(final String instanceId, final String modelId, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Composer $composer2 = $composer.startRestartGroup(-2133792949);
        ComposerKt.sourceInformation($composer2, "C(ModelQuotaHintView)195@8569L16,196@8617L7,200@8952L7,205@9220L31,202@9036L756:QuotaPickerHints.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modelId) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133792949, $dirty2, -1, "com.openminis.app.ui.quota.ModelQuotaHintView (QuotaPickerHints.kt:194)");
            }
            State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer2, 0, 1);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            QuotaPickerHintRules.ModelSpecificHint hint = QuotaPickerHintRules.INSTANCE.modelRow(QuotaState.modelView$default(ModelQuotaHintView$lambda$15(st$delegate), instanceId, modelId, 0L, 4, (Object) null));
            if (hint == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return QuotaPickerHintsKt.ModelQuotaHintView$lambda$16(instanceId, modelId, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String detail = hint.getDetail();
            if (detail == null) {
                detail = statusWord(context, hint.getStatus());
            }
            String word = detail;
            long color = QuotaUiKt.color(QuotaToneRules.INSTANCE.tone(hint.getStatus(), QuotaFreshness.fresh, false), $composer2, 0);
            final String spoken = context.getString(R.string.quota_model_own_a11y, word);
            Intrinsics.checkNotNullExpressionValue(spoken, "getString(...)");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            Modifier modifier = Modifier.Companion;
            $composer2.startReplaceGroup(995783444);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuotaPickerHints.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(spoken);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return QuotaPickerHintsKt.ModelQuotaHintView$lambda$18$lambda$17(spoken, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = SemanticsModifierKt.semantics(modifier, true, (Function1) value$iv);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -779354742, "C207@9269L225,220@9719L10,213@9503L283:QuotaPickerHints.kt#flmudw");
            IconKt.Icon-ww6aTOc(hint.getStatus() == QuotaStatus.rateLimited ? TimerKt.getTimer(Icons.Filled.INSTANCE) : ErrorKt.getError(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), color, $composer2, 432, 0);
            TextKt.Text--4IGK_g(word, (Modifier) null, color, TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (Object) null), $composer2, 199680, 3078, 56274);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaPickerHintsKt.ModelQuotaHintView$lambda$20(instanceId, modelId, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final QuotaState ModelQuotaHintView$lambda$15(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelQuotaHintView$lambda$18$lambda$17(String $spoken, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $spoken);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String statusWord(Context context, QuotaStatus s) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$1[s.ordinal()]) {
            case 1:
                String string = context.getString(R.string.quota_used_up);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R.string.quota_status_rate_limited);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case ContainerDns.RESOLVER_MAX_SERVERS /* 3 */:
                String string3 = context.getString(R.string.quota_low);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
            case 5:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean rememberQuotaLow(boolean isAuthed, String instanceId, String modelId, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-171840095);
        ComposerKt.sourceInformation($composer, "C(rememberQuotaLow)P(1)244@10730L36,245@10798L16:QuotaPickerHints.kt#flmudw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-171840095, $changed, -1, "com.openminis.app.ui.quota.rememberQuotaLow (QuotaPickerHints.kt:243)");
        }
        QuotaUiKt.QuotaWatch(instanceId, "chatNavBar", $composer, (($changed >> 3) & 14) | 48);
        State st$delegate = SnapshotStateKt.collectAsState(QuotaStore.INSTANCE.getState(), (CoroutineContext) null, $composer, 0, 1);
        if (!isAuthed || instanceId == null || modelId == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return false;
        }
        boolean zIsLow = QuotaLowRules.INSTANCE.isLow(QuotaState.modelView$default(rememberQuotaLow$lambda$21(st$delegate), instanceId, modelId, 0L, 4, (Object) null), rememberQuotaLow$lambda$21(st$delegate).getPools());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return zIsLow;
    }

    private static final QuotaState rememberQuotaLow$lambda$21(State<QuotaState> state) {
        Object thisObj$iv = state.getValue();
        return (QuotaState) thisObj$iv;
    }

    public static final long quotaDotColor(boolean isAuthed, boolean quotaLow) {
        if (isAuthed && !quotaLow) {
            return OmegaTokens.INSTANCE.getOk-0d7_KjU();
        }
        return OmegaTokens.INSTANCE.getWarn-0d7_KjU();
    }

    public static final void ModelQuotaStatusDot(final boolean isAuthed, final StateFlow<String> stateFlow, final ProviderRepository providerRepository, Composer $composer, final int $changed) {
        ModelEntry modelEntry;
        final String lowLabel;
        int i;
        Modifier modifierSemantics$default;
        LLMModel model;
        Object next;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(stateFlow, "activeEntryId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Composer $composer2 = $composer.startRestartGroup(1070065054);
        ComposerKt.sourceInformation($composer2, "C(ModelQuotaStatusDot)P(1)267@11655L16,268@11716L16,270@11827L71,272@12027L238:QuotaPickerHints.kt#flmudw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isAuthed) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(stateFlow) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(providerRepository) ? 256 : NativeOffloadServer.MAX_CONCURRENT_CALLS;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1070065054, $dirty, -1, "com.openminis.app.ui.quota.ModelQuotaStatusDot (QuotaPickerHints.kt:266)");
            }
            State entryId$delegate = SnapshotStateKt.collectAsState(stateFlow, (CoroutineContext) null, $composer2, ($dirty >> 3) & 14, 1);
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer2, 0, 1);
            String id = ModelQuotaStatusDot$lambda$22(entryId$delegate);
            if (id != null) {
                Iterator it2 = ModelQuotaStatusDot$lambda$23(config$delegate).getModelEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        it = (ModelEntry) next;
                    }
                } while (!Intrinsics.areEqual(it.getId(), id));
                modelEntry = (ModelEntry) next;
            } else {
                modelEntry = null;
            }
            ModelEntry entry = modelEntry;
            boolean low = rememberQuotaLow(isAuthed, entry != null ? entry.getProviderInstanceId() : null, (entry == null || (model = entry.getModel()) == null) ? null : model.getId(), $composer2, $dirty & 14);
            $composer2.startReplaceGroup(68075955);
            ComposerKt.sourceInformation($composer2, "271@11940L7");
            if (low) {
                CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                lowLabel = ((Context) objConsume).getString(R.string.quota_low);
            } else {
                lowLabel = null;
            }
            $composer2.endReplaceGroup();
            Modifier modifier = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), quotaDotColor(isAuthed, low), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(68084006);
            ComposerKt.sourceInformation($composer2, "276@12210L33");
            if (lowLabel != null) {
                Modifier modifier2 = Modifier.Companion;
                $composer2.startReplaceGroup(68085263);
                ComposerKt.sourceInformation($composer2, "CC(remember):QuotaPickerHints.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(lowLabel);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return QuotaPickerHintsKt.ModelQuotaStatusDot$lambda$27$lambda$26(lowLabel, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                i = 0;
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) it$iv, 1, (Object) null);
            } else {
                i = 0;
                modifierSemantics$default = Modifier.Companion;
            }
            $composer2.endReplaceGroup();
            BoxKt.Box(modifier.then(modifierSemantics$default), $composer2, i);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.quota.QuotaPickerHintsKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return QuotaPickerHintsKt.ModelQuotaStatusDot$lambda$28(isAuthed, stateFlow, providerRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String ModelQuotaStatusDot$lambda$22(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final ProviderConfig ModelQuotaStatusDot$lambda$23(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelQuotaStatusDot$lambda$27$lambda$26(String $lowLabel, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $lowLabel);
        return Unit.INSTANCE;
    }
}
