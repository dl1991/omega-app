package com.openminis.app.ui.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.power.PowerOptimizationManager;
import com.openminis.app.speech.correction.VoiceCorrectionConsent;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SystemPermissionsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"SystemPermissionsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "isAccessibilityEnabled", "", "context", "Landroid/content/Context;", "openAccessibilitySettings", "app_githubDebug", "a11yEnabled", "a11yDegraded", "a11yRevoked", "shizukuReady", "repairing", "repairFailed", "a11yRestricted", "unrestricting", "unrestrictFailed", "correctionEnabled", "showClearCorrectionConfirm"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SystemPermissionsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SystemPermissionsScreen$lambda$28(Function0 function0, int i, Composer composer, int i2) {
        SystemPermissionsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SystemPermissionsScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1121370425);
        ComposerKt.sourceInformation($composer3, "C(SystemPermissionsScreen)61@2807L7,62@2838L60,69@3396L34,74@3774L34,75@3833L34,76@3889L34,77@3948L34,83@4373L34,84@4433L34,85@4496L34,86@4547L24,88@4598L1025,88@4577L1046,110@5656L396,120@6060L13068,109@5629L13499:SystemPermissionsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121370425, $dirty2, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen (SystemPermissionsScreen.kt:60)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-1303585834);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(isAccessibilityEnabled(context)), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState a11yEnabled$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303568004);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState a11yDegraded$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303555908);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState a11yRevoked$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303554020);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState shizukuReady$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303552228);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState repairing$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303550340);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState repairFailed$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303536740);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState a11yRestricted$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303534820);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            MutableState unrestricting$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1303532804);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            MutableState unrestrictFailed$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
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
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1303528549);
            ComposerKt.sourceInformation($composer3, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new SystemPermissionsScreenKt$SystemPermissionsScreen$1$1(context, a11yEnabled$delegate, a11yDegraded$delegate, a11yRevoked$delegate, shizukuReady$delegate, a11yRestricted$delegate, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv10, $composer3, 6);
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(774142453, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt.SystemPermissionsScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C113@5817L210,111@5686L356:SystemPermissionsScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(774142453, $changed2, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen.<anonymous> (SystemPermissionsScreen.kt:111)");
                        }
                        Function2<Composer, Integer, Unit> function2M12170getLambda1$app_githubDebug = ComposableSingletons$SystemPermissionsScreenKt.INSTANCE.m12170getLambda1$app_githubDebug();
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M12170getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-1254476497, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt.SystemPermissionsScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C114@5839L170:SystemPermissionsScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1254476497, $changed3, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen.<anonymous>.<anonymous> (SystemPermissionsScreen.kt:114)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$SystemPermissionsScreenKt.INSTANCE.m12171getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), null, 0.0f, null, null, null, $composer4, 390, 250);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1604349366, true, new AnonymousClass3(context, a11yEnabled$delegate, a11yRestricted$delegate, scope, shizukuReady$delegate, unrestricting$delegate, unrestrictFailed$delegate, a11yRevoked$delegate, repairing$delegate, repairFailed$delegate, a11yDegraded$delegate), $composer3, 54), $composer3, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$28(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$4(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$22(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SystemPermissionsScreen$lambda$25(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SystemPermissionsScreen$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SystemPermissionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $a11yDegraded$delegate;
        final /* synthetic */ MutableState<Boolean> $a11yEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $a11yRestricted$delegate;
        final /* synthetic */ MutableState<Boolean> $a11yRevoked$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $repairFailed$delegate;
        final /* synthetic */ MutableState<Boolean> $repairing$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $shizukuReady$delegate;
        final /* synthetic */ MutableState<Boolean> $unrestrictFailed$delegate;
        final /* synthetic */ MutableState<Boolean> $unrestricting$delegate;

        AnonymousClass3(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, CoroutineScope coroutineScope, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9) {
            this.$context = context;
            this.$a11yEnabled$delegate = mutableState;
            this.$a11yRestricted$delegate = mutableState2;
            this.$scope = coroutineScope;
            this.$shizukuReady$delegate = mutableState3;
            this.$unrestricting$delegate = mutableState4;
            this.$unrestrictFailed$delegate = mutableState5;
            this.$a11yRevoked$delegate = mutableState6;
            this.$repairing$delegate = mutableState7;
            this.$repairFailed$delegate = mutableState8;
            this.$a11yDegraded$delegate = mutableState9;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            int i;
            Composer $composer2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C125@6218L21,121@6081L13041:SystemPermissionsScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1604349366, $dirty, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen.<anonymous> (SystemPermissionsScreen.kt:121)");
                }
                Modifier modifier$iv$iv = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                Context context = this.$context;
                MutableState<Boolean> mutableState = this.$a11yEnabled$delegate;
                MutableState<Boolean> mutableState2 = this.$a11yRestricted$delegate;
                CoroutineScope coroutineScope = this.$scope;
                MutableState<Boolean> mutableState3 = this.$shizukuReady$delegate;
                MutableState<Boolean> mutableState4 = this.$unrestricting$delegate;
                MutableState<Boolean> mutableState5 = this.$unrestrictFailed$delegate;
                MutableState<Boolean> mutableState6 = this.$a11yRevoked$delegate;
                MutableState<Boolean> mutableState7 = this.$repairing$delegate;
                MutableState<Boolean> mutableState8 = this.$repairFailed$delegate;
                MutableState<Boolean> mutableState9 = this.$a11yDegraded$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i3 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 982806269, "C128@6308L56,129@6391L55,130@6462L613,127@6266L809,299@16051L173,304@16271L34,307@16361L49,308@16437L48,309@16501L1216,306@16319L1398:SystemPermissionsScreen.kt#jsbuih");
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.system_permissions_section_a11y, $composer, 0), StringResources_androidKt.stringResource(R.string.system_permissions_a11y_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(1712628900, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$1(context, mutableState), $composer, 54), $composer, 3072, 4);
                $composer.startReplaceGroup(-2046460611);
                ComposerKt.sourceInformation($composer, "159@8098L66,160@8195L66,161@8281L2572,158@8052L2801");
                if (SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$19(mutableState2)) {
                    i = 54;
                    $composer2 = $composer;
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_header, $composer, 0), StringResources_androidKt.stringResource(R.string.system_permissions_a11y_restricted_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-1381504705, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$2(coroutineScope, context, mutableState3, mutableState4, mutableState5), $composer2, 54), $composer2, 3072, 4);
                } else {
                    i = 54;
                    $composer2 = $composer;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2046358508);
                ComposerKt.sourceInformation($composer2, "215@11309L51,216@11391L179,220@11590L1732,214@11263L2059");
                if (SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$7(mutableState6)) {
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.a11y_repair_section_header, $composer2, 0), StringResources_androidKt.stringResource(SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$10(mutableState3) ? R.string.a11y_repair_footer_shizuku : R.string.a11y_repair_footer_manual, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-1046050826, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$3(context, coroutineScope, mutableState3, mutableState7, mutableState8), $composer2, i), $composer2, 3072, 4);
                }
                $composer2.endReplaceGroup();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                $composer2.startReplaceGroup(-2046271717);
                ComposerKt.sourceInformation($composer2, "267@14190L59,268@14280L67,269@14367L1395,266@14144L1618");
                if (SystemPermissionsScreenKt.SystemPermissionsScreen$lambda$4(mutableState9) && activity != null && PowerOptimizationManager.INSTANCE.needsOemAutostartGuidance()) {
                    String vendor = PowerOptimizationManager.Vendor.INSTANCE.current().getDisplayName();
                    SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_header, $composer2, 0), StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_footer, new Object[]{vendor}, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(220019959, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4(activity), $composer2, i), $composer2, 3072, 4);
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2046206107);
                ComposerKt.sourceInformation($composer2, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
                Composer $this$cache$iv = $composer2;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(VoiceCorrectionConsent.INSTANCE.isEnabled(context)), null, 2, null);
                    $this$cache$iv.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                MutableState correctionEnabled$delegate = (MutableState) it$iv;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2046199206);
                ComposerKt.sourceInformation($composer2, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
                Composer $this$cache$iv2 = $composer2;
                Object it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    $this$cache$iv2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                final MutableState showClearCorrectionConfirm$delegate = (MutableState) it$iv2;
                $composer2.endReplaceGroup();
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.voice_correction_section, $composer2, 0), StringResources_androidKt.stringResource(R.string.voice_correction_footer, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(298974747, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$5(context, correctionEnabled$delegate, showClearCorrectionConfirm$delegate), $composer2, 54), $composer2, 3072, 4);
                $composer2.startReplaceGroup(-2046151139);
                ComposerKt.sourceInformation($composer2, "336@17833L38,338@18002L806,355@18846L233,335@17781L1317");
                if (invoke$lambda$8$lambda$4(showClearCorrectionConfirm$delegate)) {
                    $composer2.startReplaceGroup(-2046149218);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
                    Composer $this$cache$iv3 = $composer2;
                    Object it$iv3 = $this$cache$iv3.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SystemPermissionsScreenKt.AnonymousClass3.invoke$lambda$8$lambda$7$lambda$6(showClearCorrectionConfirm$delegate);
                            }
                        };
                        $this$cache$iv3.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(228475468, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$7(context, showClearCorrectionConfirm$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1707446390, true, new SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$8(showClearCorrectionConfirm$delegate), $composer2, 54), null, ComposableSingletons$SystemPermissionsScreenKt.INSTANCE.m12174getLambda5$app_githubDebug(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 199734, 0, 16340);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$8$lambda$1(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$8$lambda$2(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final boolean invoke$lambda$8$lambda$4(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$8$lambda$5(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(MutableState $showClearCorrectionConfirm$delegate) {
            invoke$lambda$8$lambda$5($showClearCorrectionConfirm$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAccessibilityEnabled(Context context) {
        String expected = context.getPackageName() + "/" + MinisAccessibilityService.class.getName();
        String enabled = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (enabled == null) {
            return false;
        }
        Iterable $this$any$iv = StringsKt.split$default((CharSequence) enabled, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.equals(it, expected, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAccessibilitySettings(Context context) {
        try {
            Intent $this$openAccessibilitySettings_u24lambda_u2430 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            $this$openAccessibilitySettings_u24lambda_u2430.addFlags(268435456);
            context.startActivity($this$openAccessibilitySettings_u24lambda_u2430);
        } catch (Throwable th) {
            try {
                Intent $this$openAccessibilitySettings_u24lambda_u2431 = new Intent("android.settings.SETTINGS");
                $this$openAccessibilitySettings_u24lambda_u2431.addFlags(268435456);
                context.startActivity($this$openAccessibilitySettings_u24lambda_u2431);
            } catch (Throwable th2) {
            }
        }
    }
}
