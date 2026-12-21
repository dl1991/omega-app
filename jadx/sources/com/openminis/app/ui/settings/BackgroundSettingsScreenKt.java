package com.openminis.app.ui.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BatteryFullKt;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material.icons.outlined.LayersKt;
import androidx.compose.material.icons.outlined.NotificationsActiveKt;
import androidx.compose.material.icons.outlined.PhoneAndroidKt;
import androidx.compose.material.icons.outlined.TimerKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import com.openminis.app.power.PowerOptimizationManager;
import com.openminis.app.service.DynamicIslandSupport;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: BackgroundSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\b\u001aM\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"BackgroundSettingsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BgSectionTitle", "text", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "BgFooter", "BgToggleRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconColor", "Landroidx/compose/ui/graphics/Color;", ChatSearchUnits.TITLE, UiStates.CHECKED, "", "onCheckedChange", "Lkotlin/Function1;", "enabled", "BgToggleRow-OadGlvw", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)V", "BgRow", "subtitle", "onClick", "BgRow-sW7UJKQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", BackgroundSettingsRepository.KEY_TASK_NOTIFICATIONS, "backgroundOverlayEnabled", BackgroundSettingsRepository.KEY_DYNAMIC_ISLAND_ENABLED, BackgroundSettingsRepository.KEY_SCHEDULED_COUNTDOWN_LEAD, "", "ignoringOptimizations", "canDrawOverlays", "dynamicIslandCapable", "countdownMenu"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackgroundSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackgroundSettingsScreen$lambda$16(Function0 function0, int i, Composer composer, int i2) {
        BackgroundSettingsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BgFooter$lambda$18(String str, int i, Composer composer, int i2) {
        BgFooter(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BgRow_sW7UJKQ$lambda$27(ImageVector imageVector, long j, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        m11836BgRowsW7UJKQ(imageVector, j, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BgSectionTitle$lambda$17(String str, int i, Composer composer, int i2) {
        BgSectionTitle(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BgToggleRow_OadGlvw$lambda$23(ImageVector imageVector, long j, String str, boolean z, Function1 function1, boolean z2, int i, int i2, Composer composer, int i3) {
        m11837BgToggleRowOadGlvw(imageVector, j, str, z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void BackgroundSettingsScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1973679215);
        ComposerKt.sourceInformation($composer3, "C(BackgroundSettingsScreen)87@3957L7,96@4465L16,97@4558L16,99@4718L16,100@4807L16,102@4858L105,105@4991L162,114@5364L142,120@5553L7,121@5596L936,121@5565L967,140@6551L54,141@6633L65,144@6731L364,154@7103L9700,143@6704L10099:BackgroundSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1973679215, $dirty2, -1, "com.openminis.app.ui.settings.BackgroundSettingsScreen (BackgroundSettingsScreen.kt:86)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
            MinisApp app = (MinisApp) applicationContext;
            BackgroundSettingsRepository backgroundRepo = app.getBackgroundSettingsRepository();
            State taskNotificationsEnabled$delegate = SnapshotStateKt.collectAsState(backgroundRepo.getTaskNotificationsEnabled(), null, $composer3, 0, 1);
            State backgroundOverlayEnabled$delegate = SnapshotStateKt.collectAsState(backgroundRepo.getBackgroundOverlayEnabled(), null, $composer3, 0, 1);
            State dynamicIslandEnabled$delegate = SnapshotStateKt.collectAsState(backgroundRepo.getDynamicIslandEnabled(), null, $composer3, 0, 1);
            State scheduledCountdownLead$delegate = SnapshotStateKt.collectAsState(backgroundRepo.getScheduledCountdownLead(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1021645133);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(PowerOptimizationManager.INSTANCE.isIgnoringBatteryOptimizations(context)), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState ignoringOptimizations$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1021649446);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Settings.canDrawOverlays(context)), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState canDrawOverlays$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1021661362);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(DynamicIslandSupport.INSTANCE.isDynamicIslandCapable(context)), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState dynamicIslandCapable$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            $composer3.startReplaceGroup(1021669580);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(context) | $composer3.changedInstance(lifecycleOwner);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1(lifecycleOwner, context, ignoringOptimizations$delegate, canDrawOverlays$delegate, dynamicIslandCapable$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(lifecycleOwner, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 0);
            $composer3.startReplaceGroup(1021699258);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = PowerOptimizationManager.Vendor.INSTANCE.current();
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            PowerOptimizationManager.Vendor vendor = (PowerOptimizationManager.Vendor) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1021701893);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = Boolean.valueOf(PowerOptimizationManager.INSTANCE.needsOemAutostartGuidance());
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            boolean needsOemGuidance = ((Boolean) it$iv6).booleanValue();
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-999920085, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt.BackgroundSettingsScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C147@6885L185,145@6761L324:BackgroundSettingsScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-999920085, $changed2, -1, "com.openminis.app.ui.settings.BackgroundSettingsScreen.<anonymous> (BackgroundSettingsScreen.kt:145)");
                        }
                        Function2<Composer, Integer, Unit> function2M11872getLambda1$app_githubDebug = ComposableSingletons$BackgroundSettingsScreenKt.INSTANCE.m11872getLambda1$app_githubDebug();
                        final Function0<Unit> function0 = onBack;
                        OmegaTokensKt.m9420OmegaAppBarGHTll3U(function2M11872getLambda1$app_githubDebug, null, ComposableLambdaKt.rememberComposableLambda(-587578651, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt.BackgroundSettingsScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C148@6907L145:BackgroundSettingsScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-587578651, $changed3, -1, "com.openminis.app.ui.settings.BackgroundSettingsScreen.<anonymous>.<anonymous> (BackgroundSettingsScreen.kt:148)");
                                    }
                                    IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$BackgroundSettingsScreenKt.INSTANCE.m11873getLambda2$app_githubDebug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1807956672, true, new AnonymousClass3(backgroundRepo, context, activity, needsOemGuidance, vendor, taskNotificationsEnabled$delegate, backgroundOverlayEnabled$delegate, canDrawOverlays$delegate, dynamicIslandEnabled$delegate, dynamicIslandCapable$delegate, scheduledCountdownLead$delegate, ignoringOptimizations$delegate), $composer3, 54), $composer3, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$16(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$0(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$1(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int BackgroundSettingsScreen$lambda$3(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundSettingsScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundSettingsScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BackgroundSettingsScreen$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackgroundSettingsScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackgroundSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ State<Boolean> $backgroundOverlayEnabled$delegate;
        final /* synthetic */ BackgroundSettingsRepository $backgroundRepo;
        final /* synthetic */ MutableState<Boolean> $canDrawOverlays$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $dynamicIslandCapable$delegate;
        final /* synthetic */ State<Boolean> $dynamicIslandEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $ignoringOptimizations$delegate;
        final /* synthetic */ boolean $needsOemGuidance;
        final /* synthetic */ State<Integer> $scheduledCountdownLead$delegate;
        final /* synthetic */ State<Boolean> $taskNotificationsEnabled$delegate;
        final /* synthetic */ PowerOptimizationManager.Vendor $vendor;

        AnonymousClass3(BackgroundSettingsRepository backgroundSettingsRepository, Context context, Activity activity, boolean z, PowerOptimizationManager.Vendor vendor, State<Boolean> state, State<Boolean> state2, MutableState<Boolean> mutableState, State<Boolean> state3, MutableState<Boolean> mutableState2, State<Integer> state4, MutableState<Boolean> mutableState3) {
            this.$backgroundRepo = backgroundSettingsRepository;
            this.$context = context;
            this.$activity = activity;
            this.$needsOemGuidance = z;
            this.$vendor = vendor;
            this.$taskNotificationsEnabled$delegate = state;
            this.$backgroundOverlayEnabled$delegate = state2;
            this.$canDrawOverlays$delegate = mutableState;
            this.$dynamicIslandEnabled$delegate = state3;
            this.$dynamicIslandCapable$delegate = mutableState2;
            this.$scheduledCountdownLead$delegate = state4;
            this.$ignoringOptimizations$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            int i;
            String strStringResource;
            int i2;
            String strStringResource2;
            Function0<ComposeUiNode> function1;
            String str;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C160@7306L21,155@7124L9673:BackgroundSettingsScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1807956672, $dirty, -1, "com.openminis.app.ui.settings.BackgroundSettingsScreen.<anonymous> (BackgroundSettingsScreen.kt:155)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.m837paddingVpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), Dp.m7946constructorimpl(16), 0.0f, 2, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            final BackgroundSettingsRepository backgroundSettingsRepository = this.$backgroundRepo;
            final Context context = this.$context;
            final Activity activity = this.$activity;
            boolean z = this.$needsOemGuidance;
            PowerOptimizationManager.Vendor vendor = this.$vendor;
            State<Boolean> state = this.$taskNotificationsEnabled$delegate;
            State<Boolean> state2 = this.$backgroundOverlayEnabled$delegate;
            final MutableState<Boolean> mutableState = this.$canDrawOverlays$delegate;
            State<Boolean> state3 = this.$dynamicIslandEnabled$delegate;
            MutableState<Boolean> mutableState2 = this.$dynamicIslandCapable$delegate;
            State<Integer> state4 = this.$scheduledCountdownLead$delegate;
            final MutableState<Boolean> mutableState3 = this.$ignoringOptimizations$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -141121496, "C162@7354L27,167@7676L55,167@7661L71,171@7905L52,173@8045L50,168@7745L365,175@8132L59,175@8123L69,182@8571L27,186@8759L44,200@9849L1349,183@8611L2602,224@11226L290,238@11967L27,242@12148L48,245@12352L46,239@12007L406,247@12426L269,258@12935L27,260@13021L57,261@13096L74,262@13188L74,263@13280L76,264@13374L60,266@13483L34,267@13530L1119,290@14671L60,290@14662L70,292@14746L28,293@14802L50,293@14787L66,297@15073L46,303@15393L206,294@14866L748,309@15636L51,309@15627L61,334@16759L28:BackgroundSettingsScreen.kt#jsbuih");
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            BackgroundSettingsScreenKt.BgSectionTitle(StringResources_androidKt.stringResource(R.string.settings_section_notifications, $composer, 0), $composer, 0);
            ImageVector notificationsActive = NotificationsActiveKt.getNotificationsActive(Icons.Outlined.INSTANCE);
            long jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.settings_task_notifications, $composer, 0);
            boolean zBackgroundSettingsScreen$lambda$0 = BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$0(state);
            $composer.startReplaceGroup(1519481076);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(backgroundSettingsRepository);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$1$lambda$0(backgroundSettingsRepository, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            BackgroundSettingsScreenKt.m11837BgToggleRowOadGlvw(notificationsActive, jM9409getAccent0d7_KjU, strStringResource3, zBackgroundSettingsScreen$lambda$0, (Function1) it$iv, false, $composer, 0, 32);
            BackgroundSettingsScreenKt.BgFooter(StringResources_androidKt.stringResource(R.string.settings_task_notifications_footer, $composer, 0), $composer, 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            ImageVector layers = LayersKt.getLayers(Icons.Outlined.INSTANCE);
            long jM9410getAccent20d7_KjU = OmegaTokens.INSTANCE.m9410getAccent20d7_KjU();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_bg_overlay, $composer, 0);
            boolean zBackgroundSettingsScreen$lambda$1 = BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$1(state2);
            $composer.startReplaceGroup(1519540103);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changedInstance(backgroundSettingsRepository);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$5$lambda$4(context, backgroundSettingsRepository, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            BackgroundSettingsScreenKt.m11837BgToggleRowOadGlvw(layers, jM9410getAccent20d7_KjU, strStringResource4, zBackgroundSettingsScreen$lambda$1, (Function1) it$iv2, false, $composer, 0, 32);
            if (BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$8(mutableState) || !BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$1(state2)) {
                $composer.startReplaceGroup(-137387547);
                ComposerKt.sourceInformation($composer, "228@11432L51");
                i = 0;
                strStringResource = StringResources_androidKt.stringResource(R.string.settings_bg_overlay_footer, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-137494342);
                ComposerKt.sourceInformation($composer, "226@11324L62");
                strStringResource = StringResources_androidKt.stringResource(R.string.settings_bg_overlay_permission_needed, $composer, 0);
                $composer.endReplaceGroup();
                i = 0;
            }
            BackgroundSettingsScreenKt.BgFooter(strStringResource, $composer, i);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            ImageVector bolt = BoltKt.getBolt(Icons.Outlined.INSTANCE);
            long jM9415getOk0d7_KjU = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.settings_dynamic_island, $composer, 0);
            boolean z2 = BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$2(state3) && BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$11(mutableState2);
            boolean zBackgroundSettingsScreen$lambda$11 = BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$11(mutableState2);
            $composer.startReplaceGroup(1519618896);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(backgroundSettingsRepository);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$7$lambda$6(backgroundSettingsRepository, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            BackgroundSettingsScreenKt.m11837BgToggleRowOadGlvw(bolt, jM9415getOk0d7_KjU, strStringResource5, z2, (Function1) it$iv3, zBackgroundSettingsScreen$lambda$11, $composer, 0, 0);
            if (BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$11(mutableState2)) {
                i2 = 0;
                $composer.startReplaceGroup(-136221823);
                ComposerKt.sourceInformation($composer, "251@12607L55");
                strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_dynamic_island_footer, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-136326820);
                ComposerKt.sourceInformation($composer, "249@12501L60");
                i2 = 0;
                strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_dynamic_island_unsupported, $composer, 0);
                $composer.endReplaceGroup();
            }
            BackgroundSettingsScreenKt.BgFooter(strStringResource2, $composer, i2);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            List countdownLabels = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.settings_scheduled_countdown_off, $composer, 0), StringResources_androidKt.pluralStringResource(R.plurals.settings_scheduled_countdown_minutes, 1, new Object[]{1}, $composer, 48), StringResources_androidKt.pluralStringResource(R.plurals.settings_scheduled_countdown_minutes, 5, new Object[]{5}, $composer, 48), StringResources_androidKt.pluralStringResource(R.plurals.settings_scheduled_countdown_minutes, 15, new Object[]{15}, $composer, 48), StringResources_androidKt.stringResource(R.string.settings_scheduled_countdown_always, $composer, 0)});
            $composer.startReplaceGroup(1519655076);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState countdownMenu$delegate = (MutableState) it$iv4;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -935278809, "C271@13702L53,273@13869L24,268@13552L360,275@13987L25,275@14014L621,275@13929L706:BackgroundSettingsScreen.kt#jsbuih");
            ImageVector timer = TimerKt.getTimer(Icons.Outlined.INSTANCE);
            long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.settings_scheduled_countdown, $composer, 0);
            String str2 = (String) CollectionsKt.getOrNull(countdownLabels, BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$3(state4));
            $composer.startReplaceGroup(246933465);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object value$iv5 = $composer.rememberedValue();
            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$15$lambda$12$lambda$11(countdownMenu$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
            }
            $composer.endReplaceGroup();
            BackgroundSettingsScreenKt.m11836BgRowsW7UJKQ(timer, jM9419getWarn0d7_KjU, strStringResource6, str2, (Function0) value$iv5, $composer, CpioConstants.C_ISBLK);
            boolean zInvoke$lambda$20$lambda$9 = invoke$lambda$20$lambda$9(countdownMenu$delegate);
            $composer.startReplaceGroup(246937242);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            Object value$iv6 = $composer.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$15$lambda$14$lambda$13(countdownMenu$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInvoke$lambda$20$lambda$9, (Function0) value$iv6, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(685834529, true, new BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$1$4$3(countdownLabels, backgroundSettingsRepository, countdownMenu$delegate, state4), $composer, 54), $composer, 48, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            BackgroundSettingsScreenKt.BgFooter(StringResources_androidKt.stringResource(R.string.settings_scheduled_countdown_footer, $composer, 0), $composer, 0);
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            BackgroundSettingsScreenKt.BgSectionTitle(StringResources_androidKt.stringResource(R.string.battery_opt_section_title, $composer, 0), $composer, 0);
            ImageVector batteryFull = BatteryFullKt.getBatteryFull(Icons.Outlined.INSTANCE);
            long jM9415getOk0d7_KjU2 = BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$5(mutableState3) ? OmegaTokens.INSTANCE.m9415getOk0d7_KjU() : OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.battery_opt_row_title, $composer, 0);
            if (BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$5(mutableState3)) {
                $composer.startReplaceGroup(-133652667);
                ComposerKt.sourceInformation($composer, "299@15197L51");
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.battery_opt_already_exempt, $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource8;
            } else {
                $composer.startReplaceGroup(-133556381);
                ComposerKt.sourceInformation($composer, "301@15294L53");
                String strStringResource9 = StringResources_androidKt.stringResource(R.string.battery_opt_request_subtitle, $composer, 0);
                $composer.endReplaceGroup();
                str = strStringResource9;
            }
            $composer.startReplaceGroup(1519716368);
            ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(activity);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$17$lambda$16(activity, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            $composer.endReplaceGroup();
            BackgroundSettingsScreenKt.m11836BgRowsW7UJKQ(batteryFull, jM9415getOk0d7_KjU2, strStringResource7, str, (Function0) it$iv5, $composer, 0);
            BackgroundSettingsScreenKt.BgFooter(StringResources_androidKt.stringResource(R.string.battery_opt_section_footer, $composer, 0), $composer, 0);
            $composer.startReplaceGroup(1519727093);
            ComposerKt.sourceInformation($composer, "312@15742L28,313@15802L52,313@15787L68,317@16029L48,318@16110L142,322@16284L289,314@15872L720,330@16639L73,329@16609L122");
            if (z) {
                SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
                BackgroundSettingsScreenKt.BgSectionTitle(StringResources_androidKt.stringResource(R.string.rom_autostart_section_title, $composer, 0), $composer, 0);
                ImageVector phoneAndroid = PhoneAndroidKt.getPhoneAndroid(Icons.Outlined.INSTANCE);
                long jM9419getWarn0d7_KjU2 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.rom_autostart_row_title, $composer, 0);
                String strStringResource11 = StringResources_androidKt.stringResource(R.string.rom_autostart_row_subtitle, new Object[]{vendor.getDisplayName()}, $composer, 0);
                $composer.startReplaceGroup(1519744963);
                ComposerKt.sourceInformation($composer, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer.changedInstance(activity);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$3$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackgroundSettingsScreenKt.AnonymousClass3.invoke$lambda$20$lambda$19$lambda$18(activity);
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                    it$iv6 = value$iv8;
                }
                $composer.endReplaceGroup();
                BackgroundSettingsScreenKt.m11836BgRowsW7UJKQ(phoneAndroid, jM9419getWarn0d7_KjU2, strStringResource10, strStringResource11, (Function0) it$iv6, $composer, 0);
                BackgroundSettingsScreenKt.BgFooter(StringResources_androidKt.stringResource(R.string.rom_autostart_section_footer, new Object[]{vendor.getDisplayName()}, $composer, 0), $composer, 0);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer, 6);
            ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$20$lambda$1$lambda$0(BackgroundSettingsRepository $backgroundRepo, boolean it) {
            $backgroundRepo.setTaskNotificationsEnabled(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$5$lambda$4(Context $context, BackgroundSettingsRepository $backgroundRepo, MutableState $canDrawOverlays$delegate, boolean wanted) {
            if (wanted && !BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$8($canDrawOverlays$delegate)) {
                try {
                    Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + $context.getPackageName()));
                    intent.addFlags(268435456);
                    $context.startActivity(intent);
                } catch (Throwable th) {
                    Intent $this$invoke_u24lambda_u2420_u24lambda_u245_u24lambda_u244_u24lambda_u243 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                    $this$invoke_u24lambda_u2420_u24lambda_u245_u24lambda_u244_u24lambda_u243.addFlags(268435456);
                    try {
                        $context.startActivity($this$invoke_u24lambda_u2420_u24lambda_u245_u24lambda_u244_u24lambda_u243);
                    } catch (Throwable th2) {
                    }
                }
                $backgroundRepo.setBackgroundOverlayEnabled(true);
            } else {
                $backgroundRepo.setBackgroundOverlayEnabled(wanted);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$7$lambda$6(BackgroundSettingsRepository $backgroundRepo, boolean it) {
            $backgroundRepo.setDynamicIslandEnabled(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$20$lambda$10(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final boolean invoke$lambda$20$lambda$9(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$15$lambda$12$lambda$11(MutableState $countdownMenu$delegate) {
            invoke$lambda$20$lambda$10($countdownMenu$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$15$lambda$14$lambda$13(MutableState $countdownMenu$delegate) {
            invoke$lambda$20$lambda$10($countdownMenu$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$17$lambda$16(Activity $activity, MutableState $ignoringOptimizations$delegate) {
            if (!BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$5($ignoringOptimizations$delegate) && $activity != null) {
                PowerOptimizationManager.INSTANCE.requestBatteryOptimizationExemption($activity);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19$lambda$18(Activity $activity) {
            if ($activity != null) {
                boolean ok = PowerOptimizationManager.INSTANCE.openOemAutostartSettings($activity);
                if (!ok) {
                    PowerOptimizationManager.INSTANCE.openAppDetailsSettings($activity);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BgSectionTitle(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(84601927);
        ComposerKt.sourceInformation($composer3, "C(BgSectionTitle)342@16892L21,344@16971L11,341@16866L218:BackgroundSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(84601927, $dirty2, -1, "com.openminis.app.ui.settings.BgSectionTitle (BackgroundSettingsScreen.kt:340)");
            }
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(text, $composer3, $dirty2 & 14), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(4), 0.0f, Dp.m7946constructorimpl(6), 4, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3120, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundSettingsScreenKt.BgSectionTitle$lambda$17(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BgFooter(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1951684129);
        ComposerKt.sourceInformation($composer3, "C(BgFooter)354@17224L11,351@17141L193:BackgroundSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1951684129, $dirty2, -1, "com.openminis.app.ui.settings.BgFooter (BackgroundSettingsScreen.kt:350)");
            }
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(4), 0.0f, 8, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundSettingsScreenKt.BgFooter$lambda$18(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:113:0x0350  */
    /* JADX WARN: Code duplicated, block: B:116:0x035c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0362  */
    /* JADX WARN: Code duplicated, block: B:128:0x051e  */
    /* JADX INFO: renamed from: BgToggleRow-OadGlvw, reason: not valid java name */
    public static final void m11837BgToggleRowOadGlvw(final ImageVector icon, final long iconColor, final String title, final boolean checked, final Function1<? super Boolean, Unit> function1, boolean enabled, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean enabled2;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Horizontal horizontalArrangement$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-581702314);
        ComposerKt.sourceInformation($composer2, "C(BgToggleRow)P(2,3:c#ui.graphics.Color,5!1,4)376@17969L11,377@18100L29,372@17797L1418:BackgroundSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(iconColor) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(title) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(checked) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z = enabled;
        } else if ((196608 & $changed) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 131072 : 65536;
        } else {
            z = enabled;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        } else {
            enabled2 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-581702314, $dirty, -1, "com.openminis.app.ui.settings.BgToggleRow (BackgroundSettingsScreen.kt:370)");
            }
            float rowAlpha = enabled2 ? 1.0f : 0.4f;
            Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
            $composer2.startReplaceGroup(123487351);
            ComposerKt.sourceInformation($composer2, "CC(remember):BackgroundSettingsScreen.kt#9igjgp");
            boolean invalid$iv = ((57344 & $dirty) == 16384) | (($dirty & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BackgroundSettingsScreenKt.BgToggleRow_OadGlvw$lambda$20$lambda$19(function1, checked);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM259backgroundbw27NRU, (15 & 1) != 0 ? true : enabled2, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                horizontalArrangement$iv = horizontalArrangement$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                horizontalArrangement$iv = horizontalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$BgToggleRow_OadGlvw_u24lambda_u2422 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -711507401, "C381@18262L472,395@18743L29,400@18921L11,396@18781L239,407@19190L8,403@19029L180:BackgroundSettingsScreen.kt#jsbuih");
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : rowAlpha * 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -928146593, "C388@18520L204:BackgroundSettingsScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : rowAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), $composer2, ($dirty & 14) | 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                long sp = TextUnitKt.getSp(15);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$BgToggleRow_OadGlvw_u24lambda_u2422, Modifier.INSTANCE, 1.0f, false, 2, null), Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : rowAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 6) & 14) | 199680, 0, 131024);
                SettingsComponentsKt.SettingsSwitch(checked, function1, null, enabled2, SwitchDefaults.INSTANCE.colors($composer2, SwitchDefaults.$stable), $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 6) & 7168), 4);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$BgToggleRow_OadGlvw_u24lambda_u2423 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -711507401, "C381@18262L472,395@18743L29,400@18921L11,396@18781L239,407@19190L8,403@19029L180:BackgroundSettingsScreen.kt#jsbuih");
            Modifier modifier$iv3 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : rowAlpha * 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -928146593, "C388@18520L204:BackgroundSettingsScreen.kt#jsbuih");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : rowAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), $composer2, ($dirty & 14) | 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            long sp2 = TextUnitKt.getSp(15);
            FontWeight medium2 = FontWeight.INSTANCE.getMedium();
            long onSurface2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$BgToggleRow_OadGlvw_u24lambda_u2423, Modifier.INSTANCE, 1.0f, false, 2, null), Color.m5201copywmQWz5c(onSurface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface2) : rowAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface2) : 0.0f), sp2, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 6) & 14) | 199680, 0, 131024);
            SettingsComponentsKt.SettingsSwitch(checked, function1, null, enabled2, SwitchDefaults.INSTANCE.colors($composer2, SwitchDefaults.$stable), $composer2, (($dirty >> 9) & 14) | (($dirty >> 9) & 112) | (($dirty >> 6) & 7168), 4);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            final boolean z2 = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundSettingsScreenKt.BgToggleRow_OadGlvw$lambda$23(icon, iconColor, title, checked, function1, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BgToggleRow_OadGlvw$lambda$20$lambda$19(Function1 $onCheckedChange, boolean $checked) {
        $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x053c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0540  */
    /* JADX WARN: Code duplicated, block: B:104:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:107:0x0600  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:82:0x043c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0448  */
    /* JADX WARN: Code duplicated, block: B:86:0x044c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0478  */
    /* JADX WARN: Code duplicated, block: B:92:0x048b  */
    /* JADX WARN: Code duplicated, block: B:93:0x048e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0532  */
    /* JADX INFO: renamed from: BgRow-sW7UJKQ, reason: not valid java name */
    public static final void m11836BgRowsW7UJKQ(final ImageVector icon, final long iconColor, final String title, final String subtitle, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Alignment.Vertical verticalAlignment$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Function0<ComposeUiNode> function2;
        String str;
        boolean z;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-789945324);
        ComposerKt.sourceInformation($composer3, "C(BgRow)P(!1,1:c#ui.graphics.Color,4,3)424@19542L11,420@19370L1436:BackgroundSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(iconColor) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(title) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(subtitle) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-789945324, $dirty, -1, "com.openminis.app.ui.settings.BgRow (BackgroundSettingsScreen.kt:419)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m259backgroundbw27NRU(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                verticalAlignment$iv = verticalAlignment$iv2;
            } else {
                verticalAlignment$iv = verticalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -993062477, "C429@19805L438,443@20252L29,444@20290L510:BackgroundSettingsScreen.kt#jsbuih");
                Modifier modifier$iv2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), null, 2, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1000880734, "C436@20052L181:BackgroundSettingsScreen.kt#jsbuih");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), iconColor, $composer3, ($dirty & 14) | 432 | (($dirty << 6) & 7168), 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 11, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv3 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    function2 = constructor2;
                } else {
                    function2 = constructor2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i6 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1000575167, "C449@20508L11,445@20352L192:BackgroundSettingsScreen.kt#jsbuih");
                    TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199680, 0, 131026);
                    $composer3.startReplaceGroup(383371733);
                    ComposerKt.sourceInformation($composer3, "455@20729L11,452@20606L170");
                    str = subtitle;
                    if (str != null || str.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        $composer2 = $composer3;
                    } else {
                        $composer2 = $composer3;
                        TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3072, 0, 131058);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r3);
                    ComposerKt.sourceInformationMarkerEnd(r3);
                    ComposerKt.sourceInformationMarkerEnd(r3);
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
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1000575167, "C449@20508L11,445@20352L192:BackgroundSettingsScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199680, 0, 131026);
                $composer3.startReplaceGroup(383371733);
                ComposerKt.sourceInformation($composer3, "455@20729L11,452@20606L170");
                str = subtitle;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer2 = $composer3;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3072, 0, 131058);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r3.endNode();
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerEnd(r3);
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
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -993062477, "C429@19805L438,443@20252L29,444@20290L510:BackgroundSettingsScreen.kt#jsbuih");
            Modifier modifier$iv4 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), Color.m5201copywmQWz5c(iconColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(iconColor) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(iconColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(iconColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(iconColor) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor;
                $composer3.createNode(function1);
            } else {
                function1 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1000880734, "C436@20052L181:BackgroundSettingsScreen.kt#jsbuih");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), iconColor, $composer3, ($dirty & 14) | 432 | (($dirty << 6) & 7168), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv5 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv5 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                function2 = constructor2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i14 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1000575167, "C449@20508L11,445@20352L192:BackgroundSettingsScreen.kt#jsbuih");
                TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199680, 0, 131026);
                $composer3.startReplaceGroup(383371733);
                ComposerKt.sourceInformation($composer3, "455@20729L11,452@20606L170");
                str = subtitle;
                if (str != null) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    $composer2 = $composer3;
                    TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3072, 0, 131058);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r3.endNode();
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerEnd(r3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                function2 = constructor2;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i16 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1000575167, "C449@20508L11,445@20352L192:BackgroundSettingsScreen.kt#jsbuih");
            TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 6) & 14) | 199680, 0, 131026);
            $composer3.startReplaceGroup(383371733);
            ComposerKt.sourceInformation($composer3, "455@20729L11,452@20606L170");
            str = subtitle;
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3072, 0, 131058);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r3.endNode();
            ComposerKt.sourceInformationMarkerEnd(r3);
            ComposerKt.sourceInformationMarkerEnd(r3);
            ComposerKt.sourceInformationMarkerEnd(r3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            $composer3 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackgroundSettingsScreenKt.BgRow_sW7UJKQ$lambda$27(icon, iconColor, title, subtitle, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
