package com.omegabot.ui;

import android.app.Activity;
import android.content.Context;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: OmegaVoice.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0007¢\u0006\u0002\u0010\u0015\u001aA\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0003¢\u0006\u0002\u0010\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020 X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u0004X\u008a\u008e\u0002"}, d2 = {"rememberOmegaMic", "Lcom/omegabot/ui/OmegaMicController;", "onText", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lcom/omegabot/ui/OmegaMicController;", "OmegaMicButton", "c", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "OmegaMicButton-6a0pyJM", "(Lcom/omegabot/ui/OmegaMicController;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "OmegaMicStatus", "onOpenTest", "Lkotlin/Function0;", "(Lcom/omegabot/ui/OmegaMicController;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaVoiceTestScreen", "onBack", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CheckRow", ChatSearchUnits.TITLE, "detail", "ok", "", "action", "onAction", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "lvl", "", "perm", "provOk", "meterJob", "Lkotlinx/coroutines/Job;", "meterResult", "meterBad", "peakDb", "asrResult"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaVoiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckRow$lambda$54(String str, String str2, boolean z, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        CheckRow(str, str2, z, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMicButton_6a0pyJM$lambda$12(OmegaMicController omegaMicController, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9426OmegaMicButton6a0pyJM(omegaMicController, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMicStatus$lambda$18(OmegaMicController omegaMicController, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        OmegaMicStatus(omegaMicController, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaVoiceTestScreen$lambda$48(Function0 function0, int i, Composer composer, int i2) {
        OmegaVoiceTestScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final OmegaMicController rememberOmegaMic(final Function1<? super String, Unit> onText, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        $composer.startReplaceGroup(5287468);
        ComposerKt.sourceInformation($composer, "C(rememberOmegaMic)235@11294L7,236@11318L24,237@11355L33,244@11691L424,244@11612L503,254@12131L200,261@12359L37,261@12336L60:OmegaVoice.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(5287468, $changed, -1, "com.omegabot.ui.rememberOmegaMic (OmegaVoice.kt:234)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context ctx = (Context) objConsume;
        ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart($composer, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            it$iv$iv = value$iv$iv;
        }
        final CoroutineScope scope = (CoroutineScope) it$iv$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.startReplaceGroup(411168275);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaVoice.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new OmegaMicController();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final OmegaMicController c = (OmegaMicController) it$iv;
        $composer.endReplaceGroup();
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        $composer.startReplaceGroup(411179418);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaVoice.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(scope) | $composer.changedInstance(ctx) | (((($changed & 14) ^ 6) > 4 && $composer.changed(onText)) || ($changed & 6) == 4);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaVoiceKt.rememberOmegaMic$lambda$2$lambda$1(ctx, c, scope, onText, ((Boolean) obj).booleanValue());
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        final ManagedActivityResultLauncher launcher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) it$iv2, $composer, 0);
        $composer.startReplaceGroup(411193274);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaVoice.kt#9igjgp");
        boolean invalid$iv2 = (((($changed & 14) ^ 6) > 4 && $composer.changed(onText)) || ($changed & 6) == 4) | $composer.changedInstance(ctx) | $composer.changedInstance(launcher) | $composer.changedInstance(scope);
        Object value$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || value$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaVoiceKt.rememberOmegaMic$lambda$4$lambda$3(c, ctx, launcher, scope, onText);
                }
            };
            $composer.updateRememberedValue(value$iv3);
        }
        $composer.endReplaceGroup();
        c.setToggle$app_githubDebug((Function0) value$iv3);
        Unit unit = Unit.INSTANCE;
        $composer.startReplaceGroup(411200407);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaVoice.kt#9igjgp");
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaVoiceKt.rememberOmegaMic$lambda$7$lambda$6(c, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv3 = value$iv4;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv3, $composer, 54);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return c;
    }

    private static final void rememberOmegaMic$begin(CoroutineScope scope, Context ctx, OmegaMicController c, Function1<? super String, Unit> function1) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaVoiceKt$rememberOmegaMic$begin$1(ctx, c, function1, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberOmegaMic$lambda$2$lambda$1(Context $ctx, OmegaMicController $c, CoroutineScope $scope, Function1 $onText, boolean ok) {
        if (ok) {
            rememberOmegaMic$begin($scope, $ctx, $c, $onText);
        } else {
            Activity act = OmegaVoice.INSTANCE.activityOf($ctx);
            boolean permanently = (act == null || act.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) ? false : true;
            $c.setState$app_githubDebug(new OmegaVoice.State.Error(permanently ? "麦克风权限已被关闭：到系统设置 › 应用 › Omega › 权限 里打开" : "需要麦克风权限才能语音输入", permanently));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberOmegaMic$lambda$4$lambda$3(OmegaMicController $c, Context $ctx, ManagedActivityResultLauncher $launcher, CoroutineScope $scope, Function1 $onText) {
        if ($c.getListening()) {
            Function0<Unit> stopper$app_githubDebug = $c.getStopper$app_githubDebug();
            if (stopper$app_githubDebug != null) {
                stopper$app_githubDebug.invoke();
            }
        } else if (OmegaVoice.INSTANCE.hasMic($ctx)) {
            rememberOmegaMic$begin($scope, $ctx, $c, $onText);
        } else {
            $launcher.launch("android.permission.RECORD_AUDIO");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberOmegaMic$lambda$7$lambda$6(final OmegaMicController $c, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.omegabot.ui.OmegaVoiceKt$rememberOmegaMic$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Function0<Unit> stopper$app_githubDebug = $c.getStopper$app_githubDebug();
                if (stopper$app_githubDebug != null) {
                    stopper$app_githubDebug.invoke();
                }
            }
        };
    }

    /* JADX INFO: renamed from: OmegaMicButton-6a0pyJM, reason: not valid java name */
    public static final void m9426OmegaMicButton6a0pyJM(final OmegaMicController c, Modifier modifier, float size, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float size2;
        long jM9382getGlass0d7_KjU;
        float fM7946constructorimpl;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(c, "c");
        Composer $composer2 = $composer.startRestartGroup(1095197297);
        ComposerKt.sourceInformation($composer2, "C(OmegaMicButton)P(!,2:c#ui.unit.Dp)268@12618L7,270@12662L99,276@13063L13,272@12791L512:OmegaVoice.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(c) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            size2 = size;
        } else if (($changed & 384) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 256 : 128;
        } else {
            size2 = size;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            float size3 = i3 != 0 ? Dp.m7946constructorimpl(40) : size2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1095197297, $dirty, -1, "com.omegabot.ui.OmegaMicButton (OmegaVoice.kt:267)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            OmegaVoice.State st = c.getState();
            OmegaVoice.State.Listening listening = st instanceof OmegaVoice.State.Listening ? (OmegaVoice.State.Listening) st : null;
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(listening != null ? listening.getLevel() : 0.0f, AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, "micLvl", null, $composer2, 3120, 20);
            boolean on = c.getListening();
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(modifier4, size3), RoundedCornerShapeKt.getCircleShape());
            if (on) {
                long jM9379getBad0d7_KjU = s.m9379getBad0d7_KjU();
                jM9382getGlass0d7_KjU = Color.m5201copywmQWz5c(jM9379getBad0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9379getBad0d7_KjU) : (OmegaMicButton_6a0pyJM$lambda$8(stateAnimateFloatAsState) * 0.25f) + 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9379getBad0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9379getBad0d7_KjU) : 0.0f);
            } else {
                jM9382getGlass0d7_KjU = s.m9382getGlass0d7_KjU();
            }
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM9382getGlass0d7_KjU, null, 2, null);
            if (on) {
                float $this$dp$iv = (OmegaMicButton_6a0pyJM$lambda$8(stateAnimateFloatAsState) * 3.0f) + 1.5f;
                fM7946constructorimpl = Dp.m7946constructorimpl($this$dp$iv);
            } else {
                fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.8d);
            }
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, on ? s.m9379getBad0d7_KjU() : s.m9381getEdge0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(-970582204);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaVoiceKt.OmegaMicButton_6a0pyJM$lambda$10$lambda$9(c);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifierM272borderxT4_qwU, false, false, (Function0) it$iv, 3, null), "omega_mic");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            modifier3 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 738055237, "C279@13161L136:OmegaVoice.kt#ekthvz");
            OmegaIcons omegaIcons = OmegaIcons.INSTANCE;
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(on ? omegaIcons.getStop() : omegaIcons.getMic(), on ? "停止录音" : "语音输入", null, Dp.m7946constructorimpl(size3 * 0.5f), on ? s.m9379getBad0d7_KjU() : s.m9384getInk0d7_KjU(), false, 0L, null, false, $composer2, 0, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size2 = size3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaVoiceKt.OmegaMicButton_6a0pyJM$lambda$12(c, modifier5, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float OmegaMicButton_6a0pyJM$lambda$8(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMicButton_6a0pyJM$lambda$10$lambda$9(OmegaMicController $c) {
        $c.press();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x055f  */
    /* JADX WARN: Code duplicated, block: B:78:0x033e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0433  */
    /* JADX WARN: Code duplicated, block: B:89:0x0439  */
    /* JADX WARN: Code duplicated, block: B:90:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x0545  */
    /* JADX WARN: Code duplicated, block: B:94:0x0547  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v28 */
    public static final void OmegaMicStatus(final OmegaMicController c, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Modifier.Companion modifier3;
        Function0<ComposeUiNode> function2;
        String str;
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        ?? r9;
        ?? r3;
        Composer $this$cache$iv;
        Object it$iv;
        boolean invalid$iv;
        Object it$iv2;
        String partial;
        Intrinsics.checkNotNullParameter(c, "c");
        Composer $composer3 = $composer.startRestartGroup(-940533693);
        ComposerKt.sourceInformation($composer3, "C(OmegaMicStatus)286@13545L7,287@13580L7:OmegaVoice.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(c) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (($dirty & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            Function0<Unit> function3 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-940533693, $dirty, -1, "com.omegabot.ui.OmegaMicStatus (OmegaVoice.kt:285)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume2;
            OmegaVoice.State st = c.getState();
            if (st instanceof OmegaVoice.State.Listening) {
                $composer3.startReplaceGroup(-2104456122);
                ComposerKt.sourceInformation($composer3, "289@13659L197");
                if (StringsKt.isBlank(((OmegaVoice.State.Listening) st).getPartial())) {
                    partial = "正在听（" + ((OmegaVoice.State.Listening) st).getEngine().getLabel() + "）… 再点一次结束";
                } else {
                    partial = ((OmegaVoice.State.Listening) st).getPartial();
                }
                TextKt.m3225Text4IGK_g(partial, modifier3, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty & 112, 3072, 57336);
                $composer3.endReplaceGroup();
            } else if (st instanceof OmegaVoice.State.Transcribing) {
                $composer3.startReplaceGroup(-2104219158);
                ComposerKt.sourceInformation($composer3, "293@13901L97");
                TextKt.m3225Text4IGK_g("正在转写（" + ((OmegaVoice.State.Transcribing) st).getEngine().getLabel() + "）…", modifier3, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, $dirty & 112, 0, 65528);
                $composer3.endReplaceGroup();
            } else if (st instanceof OmegaVoice.State.Error) {
                $composer3.startReplaceGroup(1456147603);
                ComposerKt.sourceInformation($composer3, "294@14036L764");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                int $changed$iv = (($dirty >> 3) & 14) | 384;
                Modifier modifier$iv = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
                int $changed$iv$iv = ($changed$iv << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    function2 = constructor;
                } else {
                    function2 = constructor;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i5 = (($changed$iv >> 6) & 112) | 6;
                    RowScope $this$OmegaMicStatus_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 583154247, "C295@14112L104,298@14769L20,298@14661L129:OmegaVoice.kt#ekthvz");
                    TextKt.m3225Text4IGK_g(((OmegaVoice.State.Error) st).getMessage(), RowScope.weight$default($this$OmegaMicStatus_u24lambda_u2417, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9379getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 3072, 57336);
                    if (((OmegaVoice.State.Error) st).getFixPermission()) {
                        $composer3.startReplaceGroup(583276820);
                        ComposerKt.sourceInformation($composer3, "296@14399L35,296@14251L184");
                        TextStyle caption = OmegaType.INSTANCE.getCaption();
                        TextStyle textStyleM7406copyp1EtxEg = caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null);
                        long jM9377getAccent0d7_KjU = s.m9377getAccent0d7_KjU();
                        Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                        $composer3.startReplaceGroup(850103961);
                        ComposerKt.sourceInformation($composer3, "CC(remember):OmegaVoice.kt#9igjgp");
                        invalid$iv = $composer3.changedInstance(ctx);
                        it$iv2 = $composer3.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaVoiceKt.OmegaMicStatus$lambda$17$lambda$14$lambda$13(ctx);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                            it$iv2 = value$iv;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("去设置", OmegaMotionKt.pressable$default(modifierM839paddingqDBjuR0$default, false, false, (Function0) it$iv2, 3, null), jM9377getAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 6, 0, 65528);
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                        str = "CC(remember):OmegaVoice.kt#9igjgp";
                        factory$iv$iv$iv = null;
                    } else if (function3 != null) {
                        $composer3.startReplaceGroup(583500609);
                        ComposerKt.sourceInformation($composer3, "297@14477L171");
                        TextStyle caption2 = OmegaType.INSTANCE.getCaption();
                        str = "CC(remember):OmegaVoice.kt#9igjgp";
                        factory$iv$iv$iv = null;
                        TextKt.m3225Text4IGK_g("语音自检", OmegaMotionKt.pressable$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null), false, false, function3, 3, null), s.m9377getAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption2.platformStyle : null, (16777183 & 1048576) != 0 ? caption2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption2.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65528);
                        $composer3.endReplaceGroup();
                        $composer2 = $composer3;
                    } else {
                        str = "CC(remember):OmegaVoice.kt#9igjgp";
                        factory$iv$iv$iv = null;
                        $composer2 = $composer3;
                        $composer2.startReplaceGroup(583664940);
                        $composer2.endReplaceGroup();
                    }
                    TextStyle caption3 = OmegaType.INSTANCE.getCaption();
                    long jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                    Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null);
                    $composer2.startReplaceGroup(850115786);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty & 14) == 4) {
                        r9 = 1;
                    } else {
                        r9 = factory$iv$iv$iv;
                    }
                    r3 = r9;
                    $this$cache$iv = $composer2;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (r3 == 0 || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaVoiceKt.OmegaMicStatus$lambda$17$lambda$16$lambda$15(c);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    $composer2.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("知道了", OmegaMotionKt.pressable$default(modifierM839paddingqDBjuR0$default2, false, false, (Function0) it$iv, 3, null), jM9385getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption3, $composer2, 6, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i7 = (($changed$iv >> 6) & 112) | 6;
                RowScope $this$OmegaMicStatus_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 583154247, "C295@14112L104,298@14769L20,298@14661L129:OmegaVoice.kt#ekthvz");
                TextKt.m3225Text4IGK_g(((OmegaVoice.State.Error) st).getMessage(), RowScope.weight$default($this$OmegaMicStatus_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9379getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, 0, 3072, 57336);
                if (((OmegaVoice.State.Error) st).getFixPermission()) {
                    $composer3.startReplaceGroup(583276820);
                    ComposerKt.sourceInformation($composer3, "296@14399L35,296@14251L184");
                    TextStyle caption4 = OmegaType.INSTANCE.getCaption();
                    TextStyle textStyleM7406copyp1EtxEg2 = caption4.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption4.platformStyle : null, (16777183 & 1048576) != 0 ? caption4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption4.paragraphStyle.getTextMotion() : null);
                    long jM9377getAccent0d7_KjU2 = s.m9377getAccent0d7_KjU();
                    Modifier modifierM839paddingqDBjuR0$default3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                    $composer3.startReplaceGroup(850103961);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaVoice.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(ctx);
                    it$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaVoiceKt.OmegaMicStatus$lambda$17$lambda$14$lambda$13(ctx);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("去设置", OmegaMotionKt.pressable$default(modifierM839paddingqDBjuR0$default3, false, false, (Function0) it$iv2, 3, null), jM9377getAccent0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer3, 6, 0, 65528);
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    str = "CC(remember):OmegaVoice.kt#9igjgp";
                    factory$iv$iv$iv = null;
                } else if (function3 != null) {
                    $composer3.startReplaceGroup(583500609);
                    ComposerKt.sourceInformation($composer3, "297@14477L171");
                    TextStyle caption5 = OmegaType.INSTANCE.getCaption();
                    str = "CC(remember):OmegaVoice.kt#9igjgp";
                    factory$iv$iv$iv = null;
                    TextKt.m3225Text4IGK_g("语音自检", OmegaMotionKt.pressable$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null), false, false, function3, 3, null), s.m9377getAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption5.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption5.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption5.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? caption5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption5.platformStyle : null, (16777183 & 1048576) != 0 ? caption5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption5.paragraphStyle.getTextMotion() : null), $composer3, 6, 0, 65528);
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                } else {
                    str = "CC(remember):OmegaVoice.kt#9igjgp";
                    factory$iv$iv$iv = null;
                    $composer2 = $composer3;
                    $composer2.startReplaceGroup(583664940);
                    $composer2.endReplaceGroup();
                }
                TextStyle caption6 = OmegaType.INSTANCE.getCaption();
                long jM9385getInk20d7_KjU2 = s.m9385getInk20d7_KjU();
                Modifier modifierM839paddingqDBjuR0$default4 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(10), 0.0f, 0.0f, 0.0f, 14, null);
                $composer2.startReplaceGroup(850115786);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty & 14) == 4) {
                    r9 = 1;
                } else {
                    r9 = factory$iv$iv$iv;
                }
                r3 = r9;
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (r3 == 0) {
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaVoiceKt.OmegaMicStatus$lambda$17$lambda$16$lambda$15(c);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                } else {
                    Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaVoiceKt.OmegaMicStatus$lambda$17$lambda$16$lambda$15(c);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g("知道了", OmegaMotionKt.pressable$default(modifierM839paddingqDBjuR0$default4, false, false, (Function0) it$iv, 3, null), jM9385getInk20d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption6, $composer2, 6, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(st, OmegaVoice.State.Idle.INSTANCE)) {
                    $composer3.startReplaceGroup(1456133883);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer3.startReplaceGroup(1456172379);
                $composer3.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final Function0<Unit> function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaVoiceKt.OmegaMicStatus$lambda$18(c, modifier4, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMicStatus$lambda$17$lambda$14$lambda$13(Context $ctx) {
        OmegaVoice.INSTANCE.openAppSettings($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMicStatus$lambda$17$lambda$16$lambda$15(OmegaMicController $c) {
        $c.dismissError();
        return Unit.INSTANCE;
    }

    public static final void OmegaVoiceTestScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1435006245);
        ComposerKt.sourceInformation($composer2, "C(OmegaVoiceTestScreen)308@15000L7,309@15035L7,310@15059L24,311@15100L51,312@15168L44,313@15232L46,314@15297L43,315@15366L83,315@15345L104,316@15467L40,317@15528L39,318@15591L42,319@15654L34,320@15707L38,321@15767L42,322@15841L30,322@15824L47,323@15974L13,323@15895L92,371@18970L3139,371@18919L3190:OmegaVoice.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1435006245, $dirty2, -1, "com.omegabot.ui.OmegaVoiceTestScreen (OmegaVoice.kt:307)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(296402913);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(OmegaVoice.INSTANCE.hasMic(ctx)), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState perm$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296405082);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = Boolean.valueOf(OmegaVoice.INSTANCE.systemAvailable(ctx));
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final boolean sysOk = ((Boolean) it$iv2).booleanValue();
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296407132);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = Boolean.valueOf(OmegaVoice.INSTANCE.onDeviceAvailable(ctx));
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final boolean onDevice = ((Boolean) it$iv3).booleanValue();
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296409209);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState provOk$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(296411457);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(ctx);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new OmegaVoiceKt$OmegaVoiceTestScreen$1$1(ctx, provOk$delegate, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer2, 6);
            $composer2.startReplaceGroup(296414646);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateListOf();
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final SnapshotStateList levels = (SnapshotStateList) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296416597);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv7 = objMutableStateOf$default;
            }
            final MutableState meterJob$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296418616);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            final MutableState meterResult$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296420624);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            final MutableState meterBad$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296422324);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = PrimitiveSnapshotStateKt.mutableFloatStateOf(-90.0f);
                $composer2.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            final MutableFloatState peakDb$delegate = (MutableFloatState) it$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296424248);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            final MutableState asrResult$delegate = (MutableState) it$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(296426604);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = new Function1() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaVoiceKt.OmegaVoiceTestScreen$lambda$45$lambda$44(asrResult$delegate, (String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv11);
                it$iv12 = value$iv11;
            }
            $composer2.endReplaceGroup();
            final OmegaMicController mic = rememberOmegaMic((Function1) it$iv12, $composer2, 6);
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            $composer2.startReplaceGroup(296430843);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaVoice.kt#9igjgp");
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaVoiceKt.OmegaVoiceTestScreen$lambda$47$lambda$46(perm$delegate, ((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv12);
                it$iv13 = value$iv12;
            }
            $composer2.endReplaceGroup();
            final ManagedActivityResultLauncher permLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) it$iv13, $composer2, 48);
            OmegaFormKt.OmegaPageScaffold("语音自检", onBack, null, ComposableLambdaKt.rememberComposableLambda(-1221160547, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaVoiceKt.OmegaVoiceTestScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope OmegaPageScaffold, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(OmegaPageScaffold, "$this$OmegaPageScaffold");
                    ComposerKt.sourceInformation($composer3, "C372@19025L21,372@18980L3123:OmegaVoice.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1221160547, $changed2, -1, "com.omegabot.ui.OmegaVoiceTestScreen.<anonymous> (OmegaVoice.kt:372)");
                    }
                    Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(28), 7, null);
                    ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher = permLauncher;
                    boolean z = sysOk;
                    boolean z2 = onDevice;
                    MutableState<Boolean> mutableState = perm$delegate;
                    MutableState<Boolean> mutableState2 = provOk$delegate;
                    final OmegaSkin omegaSkin = s;
                    CoroutineScope coroutineScope = scope;
                    Context context = ctx;
                    SnapshotStateList<Float> snapshotStateList = levels;
                    MutableState<String> mutableState3 = meterResult$delegate;
                    MutableState<Job> mutableState4 = meterJob$delegate;
                    MutableFloatState mutableFloatState = peakDb$delegate;
                    MutableState<Boolean> mutableState5 = meterBad$delegate;
                    final OmegaMicController omegaMicController = mic;
                    final MutableState<String> mutableState6 = asrResult$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function0 = constructor;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1322525907, "C373@19139L24,374@19241L580,374@19176L645,383@19834L30,384@19941L1218,384@19877L1282,402@21172L26,403@21246L581,403@21211L616,415@21840L26,416@21914L179,416@21879L214:OmegaVoice.kt#ekthvz");
                    OmegaFormKt.OmegaSectionTitle("检查项", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_voice_checks"), ComposableLambdaKt.rememberComposableLambda(1421604616, true, new OmegaVoiceKt$OmegaVoiceTestScreen$2$1$1(managedActivityResultLauncher, z, z2, mutableState, mutableState2), $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("录音电平（5 秒）", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "omega_voice_meter"), ComposableLambdaKt.rememberComposableLambda(-881908865, true, new OmegaVoiceKt$OmegaVoiceTestScreen$2$1$2(omegaSkin, coroutineScope, context, snapshotStateList, mutableState3, mutableState4, mutableFloatState, mutableState5, mutableState), $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("试一次识别", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(125013824, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$2$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:43:0x02cd  */
                        /* JADX WARN: Code duplicated, block: B:44:0x02d0  */
                        /* JADX WARN: Code duplicated, block: B:48:0x034e  */
                        /* JADX WARN: Code duplicated, block: B:51:0x03a1  */
                        /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
                        public final void invoke(ColumnScope OmegaCard, Composer $composer4, int $changed3) {
                            Function0<ComposeUiNode> function1;
                            Function0<ComposeUiNode> function2;
                            CompositionLocalMap localMap$iv$iv2;
                            MeasurePolicy measurePolicy$iv2;
                            String str;
                            String it;
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer4, "C404@21264L549:OmegaVoice.kt#ekthvz");
                            if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(125013824, $changed3, -1, "com.omegabot.ui.OmegaVoiceTestScreen.<anonymous>.<anonymous>.<anonymous> (OmegaVoice.kt:404)");
                                }
                                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                                OmegaMicController omegaMicController2 = omegaMicController;
                                OmegaSkin omegaSkin2 = omegaSkin;
                                MutableState<String> mutableState7 = mutableState6;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                int $changed$iv$iv2 = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function1 = constructor2;
                                    $composer4.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i4 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -613703396, "C405@21318L301,410@21640L29,411@21690L19:OmegaVoice.kt#ekthvz");
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv3 = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv3 = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    function2 = constructor3;
                                    $composer4.createNode(function2);
                                } else {
                                    function2 = constructor3;
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    localMap$iv$iv2 = localMap$iv$iv4;
                                    measurePolicy$iv2 = measurePolicy$iv4;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i6 = ((384 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -493208879, "C406@21396L33,407@21454L29,408@21508L89:OmegaVoice.kt#ekthvz");
                                    OmegaVoiceKt.m9426OmegaMicButton6a0pyJM(omegaMicController2, null, Dp.m7946constructorimpl(48), $composer4, 384, 2);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
                                    if (omegaMicController2.getListening()) {
                                        str = "再点一次结束";
                                    } else {
                                        str = "点麦克风，说一句话";
                                    }
                                    TextKt.m3225Text4IGK_g(str, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer4, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                                    OmegaVoiceKt.OmegaMicStatus(omegaMicController2, null, null, $composer4, 0, 6);
                                    it = OmegaVoiceKt.OmegaVoiceTestScreen$lambda$42(mutableState7);
                                    $composer4.startReplaceGroup(-1266709760);
                                    ComposerKt.sourceInformation($composer4, "*412@21747L46");
                                    if (it != null) {
                                        TextKt.m3225Text4IGK_g(it, (Modifier) null, omegaSkin2.m9387getOk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer4, 0, 0, 65530);
                                    }
                                    $composer4.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                localMap$iv$iv2 = localMap$iv$iv4;
                                measurePolicy$iv2 = measurePolicy$iv4;
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                int i8 = ((384 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, -493208879, "C406@21396L33,407@21454L29,408@21508L89:OmegaVoice.kt#ekthvz");
                                OmegaVoiceKt.m9426OmegaMicButton6a0pyJM(omegaMicController2, null, Dp.m7946constructorimpl(48), $composer4, 384, 2);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer4, 6);
                                if (omegaMicController2.getListening()) {
                                    str = "再点一次结束";
                                } else {
                                    str = "点麦克风，说一句话";
                                }
                                TextKt.m3225Text4IGK_g(str, (Modifier) null, omegaSkin2.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer4, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                                OmegaVoiceKt.OmegaMicStatus(omegaMicController2, null, null, $composer4, 0, 6);
                                it = OmegaVoiceKt.OmegaVoiceTestScreen$lambda$42(mutableState7);
                                $composer4.startReplaceGroup(-1266709760);
                                ComposerKt.sourceInformation($composer4, "*412@21747L46");
                                if (it != null) {
                                    TextKt.m3225Text4IGK_g(it, (Modifier) null, omegaSkin2.m9387getOk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer4, 0, 0, 65530);
                                }
                                $composer4.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 54, 0);
                    OmegaFormKt.OmegaSectionTitle("关于虚拟屏", null, null, null, $composer3, 6, 14);
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(1131936513, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaVoiceKt$OmegaVoiceTestScreen$2$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope OmegaCard, Composer $composer4, int $changed3) {
                            Intrinsics.checkNotNullParameter(OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation($composer4, "C417@21932L147:OmegaVoice.kt#ekthvz");
                            if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1131936513, $changed3, -1, "com.omegabot.ui.OmegaVoiceTestScreen.<anonymous>.<anonymous>.<anonymous> (OmegaVoice.kt:417)");
                            }
                            TextStyle caption = OmegaType.INSTANCE.getCaption();
                            TextKt.m3225Text4IGK_g(OmegaVoice.VIRTUAL_DISPLAY_AUDIO_NOTE, PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), omegaSkin.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption.m7406copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : TextUnitKt.getSp(18), (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), $composer4, 54, 0, 65528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer3, 54), $composer3, 54, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaVoiceKt.OmegaVoiceTestScreen$lambda$48(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaVoiceTestScreen$lambda$20(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void OmegaVoiceTestScreen$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean OmegaVoiceTestScreen$lambda$25(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job OmegaVoiceTestScreen$lambda$30(MutableState<Job> mutableState) {
        MutableState<Job> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaVoiceTestScreen$lambda$33(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaVoiceTestScreen$lambda$36(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaVoiceTestScreen$lambda$37(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float OmegaVoiceTestScreen$lambda$39(MutableFloatState $peakDb$delegate) {
        MutableFloatState $this$getValue$iv = $peakDb$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaVoiceTestScreen$lambda$42(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaVoiceTestScreen$lambda$45$lambda$44(MutableState $asrResult$delegate, String t) {
        Intrinsics.checkNotNullParameter(t, "t");
        $asrResult$delegate.setValue("识别结果：" + t);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaVoiceTestScreen$lambda$47$lambda$46(MutableState $perm$delegate, boolean it) {
        OmegaVoiceTestScreen$lambda$21($perm$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaVoiceTestScreen$startMeter(SnapshotStateList<Float> snapshotStateList, CoroutineScope scope, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableFloatState peakDb$delegate, Context ctx) throws Throwable {
        Job jobOmegaVoiceTestScreen$lambda$30 = OmegaVoiceTestScreen$lambda$30(mutableState);
        if (jobOmegaVoiceTestScreen$lambda$30 != null) {
            Job.DefaultImpls.cancel$default(jobOmegaVoiceTestScreen$lambda$30, (CancellationException) null, 1, (Object) null);
        }
        snapshotStateList.clear();
        mutableState2.setValue(null);
        OmegaVoiceTestScreen$lambda$37(mutableState3, false);
        peakDb$delegate.setFloatValue(-90.0f);
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(scope, null, null, new OmegaVoiceKt$OmegaVoiceTestScreen$startMeter$1(ctx, snapshotStateList, peakDb$delegate, mutableState3, mutableState2, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0306  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x0480  */
    /* JADX WARN: Code duplicated, block: B:122:0x048c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0492  */
    /* JADX WARN: Code duplicated, block: B:134:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x060b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0266  */
    /* JADX WARN: Code duplicated, block: B:93:0x026b  */
    /* JADX WARN: Code duplicated, block: B:96:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x0300  */
    public static final void CheckRow(final String title, final String detail, final boolean ok, String action, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<Unit> function1;
        Function0<Unit> function2;
        Function0<ComposeUiNode> function3;
        Arrangement.Horizontal horizontalArrangement$iv;
        CompositionLocalMap localMap$iv$iv;
        long jM9391getWarn0d7_KjU;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $composer2;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        OmegaIcons omegaIcons;
        OmegaGlyphDef alert;
        long jM9391getWarn0d7_KjU2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String action2;
        Function0<Unit> function6;
        Composer $composer3 = $composer.startRestartGroup(147525345);
        ComposerKt.sourceInformation($composer3, "C(CheckRow)P(4,1,2)425@22238L2,426@22271L7,427@22283L717:OmegaVoice.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(detail) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(ok) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            str = action;
        } else if (($changed & 3072) == 0) {
            str = action;
            $dirty |= $composer3.changed(str) ? 2048 : 1024;
        } else {
            str = action;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function1 = function0;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if (($dirty & 9363) != 9362 || !$composer3.getSkipping()) {
            String action3 = i2 != 0 ? null : str;
            if (i3 != 0) {
                $composer3.startReplaceGroup(922476179);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaVoice.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function2 = (Function0) it$iv;
                $composer3.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(147525345, $dirty, -1, "com.omegabot.ui.CheckRow (OmegaVoice.kt:425)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor3;
                $composer3.createNode(function3);
            } else {
                function3 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                horizontalArrangement$iv = horizontalArrangement$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                horizontalArrangement$iv = horizontalArrangement$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i5 = ((390 >> 6) & 112) | 6;
                RowScope $this$CheckRow_u24lambda_u2453 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -756651343, "C428@22416L274,431@22699L29,432@22737L169:OmegaVoice.kt#ekthvz");
                Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
                if (ok) {
                    jM9391getWarn0d7_KjU = s.m9387getOk0d7_KjU();
                } else {
                    jM9391getWarn0d7_KjU = s.m9391getWarn0d7_KjU();
                }
                long j = jM9391getWarn0d7_KjU;
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(j, (14 & 1) != 0 ? Color.m5205getAlphaimpl(j) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(j) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(j) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(j) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                $composer2 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function4 = constructor;
                    $composer3.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -525666075, "C429@22569L111:OmegaVoice.kt#ekthvz");
                omegaIcons = OmegaIcons.INSTANCE;
                if (ok) {
                    alert = omegaIcons.getCheck();
                } else {
                    alert = omegaIcons.getAlert();
                }
                OmegaGlyphDef omegaGlyphDef = alert;
                if (ok) {
                    jM9391getWarn0d7_KjU2 = s.m9387getOk0d7_KjU();
                } else {
                    jM9391getWarn0d7_KjU2 = s.m9391getWarn0d7_KjU();
                }
                OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef, null, null, Dp.m7946constructorimpl(14), jM9391getWarn0d7_KjU2, false, 0L, null, false, $composer3, 3120, 484);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv3 = RowScope.weight$default($this$CheckRow_u24lambda_u2453, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function5 = constructor2;
                    $composer3.createNode(function5);
                } else {
                    function5 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -525457569, "C433@22779L49,434@22841L55:OmegaVoice.kt#ekthvz");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty & 14, 0, 65530);
                TextKt.m3225Text4IGK_g(detail, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(2053817343);
                ComposerKt.sourceInformation($composer3, "436@22935L59");
                if (action3 != null) {
                    OmegaFormKt.OmegaPillButton(action3, null, null, true, false, false, function2, $composer3, (($dirty >> 9) & 14) | 3072 | (($dirty << 6) & 3670016), 54);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                action2 = action3;
                function6 = function2;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11 = ((390 >> 6) & 112) | 6;
            RowScope $this$CheckRow_u24lambda_u2454 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -756651343, "C428@22416L274,431@22699L29,432@22737L169:OmegaVoice.kt#ekthvz");
            Modifier modifierClip2 = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
            if (ok) {
                jM9391getWarn0d7_KjU = s.m9387getOk0d7_KjU();
            } else {
                jM9391getWarn0d7_KjU = s.m9391getWarn0d7_KjU();
            }
            long j2 = jM9391getWarn0d7_KjU;
            Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(j2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(j2) : 0.2f, (14 & 2) != 0 ? Color.m5209getRedimpl(j2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(j2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(j2) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function4 = constructor;
                $composer3.createNode(function4);
            } else {
                function4 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i13 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -525666075, "C429@22569L111:OmegaVoice.kt#ekthvz");
            omegaIcons = OmegaIcons.INSTANCE;
            if (ok) {
                alert = omegaIcons.getCheck();
            } else {
                alert = omegaIcons.getAlert();
            }
            OmegaGlyphDef omegaGlyphDef2 = alert;
            if (ok) {
                jM9391getWarn0d7_KjU2 = s.m9387getOk0d7_KjU();
            } else {
                jM9391getWarn0d7_KjU2 = s.m9391getWarn0d7_KjU();
            }
            OmegaIconsKt.m9205OmegaGlyphvibLBgY(omegaGlyphDef2, null, null, Dp.m7946constructorimpl(14), jM9391getWarn0d7_KjU2, false, 0L, null, false, $composer3, 3120, 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv5 = RowScope.weight$default($this$CheckRow_u24lambda_u2454, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor2;
                $composer3.createNode(function5);
            } else {
                function5 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -525457569, "C433@22779L49,434@22841L55:OmegaVoice.kt#ekthvz");
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, $dirty & 14, 0, 65530);
            TextKt.m3225Text4IGK_g(detail, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer3, ($dirty >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(2053817343);
            ComposerKt.sourceInformation($composer3, "436@22935L59");
            if (action3 != null) {
                OmegaFormKt.OmegaPillButton(action3, null, null, true, false, false, function2, $composer3, (($dirty >> 9) & 14) | 3072 | (($dirty << 6) & 3670016), 54);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            action2 = action3;
            function6 = function2;
        } else {
            $composer3.skipToGroupEnd();
            action2 = str;
            function6 = function1;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = action2;
            final Function0<Unit> function7 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaVoiceKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaVoiceKt.CheckRow$lambda$54(title, detail, ok, str2, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
