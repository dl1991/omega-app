package com.openminis.app.mikova.voice;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import com.openminis.app.ui.glass.GlassTabBarKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceScreen.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aI\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"VoiceScreen", "", "onBack", "Lkotlin/Function0;", "onSend", "Lkotlin/Function1;", "", "prefer", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "onOpenSettings", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/mikova/voice/VoiceEngineId;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "transcript", "live", MainScreenWatch.KEY_LISTENING, "", NotificationCompat.CATEGORY_STATUS, "level", "", "speakText", "speakBusy", "micGranted"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceScreen$lambda$36(Function0 function0, Function1 function1, VoiceEngineId voiceEngineId, Function0 function2, int i, int i2, Composer composer, int i3) {
        VoiceScreen(function0, function1, voiceEngineId, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void VoiceScreen(final Function0<Unit> onBack, final Function1<? super String, Unit> onSend, VoiceEngineId prefer, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        VoiceEngineId prefer2;
        Function0<Unit> function1;
        final Function0<Unit> function2;
        VoiceEngineId prefer3;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Composer $composer2 = $composer.startRestartGroup(386121439);
        ComposerKt.sourceInformation($composer2, "C(VoiceScreen)P(!1,2,3)73@3241L2,75@3276L7,76@3323L7,78@3349L58,79@3430L31,80@3478L31,81@3531L34,82@3584L43,83@3645L31,84@3698L31,85@3751L34,86@3808L158,92@4071L92,92@3992L171,96@4180L24,98@4233L35,98@4210L58,101@4351L66,115@4786L1161,150@6035L97,150@6012L120,180@6837L647,197@7492L6716,177@6757L7451:VoiceScreen.kt#xrn5zv");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onSend) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            prefer2 = prefer;
        } else if (($changed & 384) == 0) {
            prefer2 = prefer;
            $dirty |= $composer2.changed(prefer2) ? 256 : 128;
        } else {
            prefer2 = prefer;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            prefer3 = prefer2;
        } else {
            if (i2 != 0) {
                prefer2 = VoiceEngineId.SHERPA;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(-240437641);
                ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function2 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(386121439, $dirty, -1, "com.openminis.app.mikova.voice.VoiceScreen (VoiceScreen.kt:74)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<Dp> localGlassBottomInset = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localGlassBottomInset);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            float bottom = ((Dp) objConsume2).m7960unboximpl();
            $composer2.startReplaceGroup(-240434129);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty & 896) == 256;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = VoiceEngineFactory.INSTANCE.build(prefer2, ctx);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final VoiceEngine engine = (VoiceEngine) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240431564);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default);
                it$iv3 = objMutableStateOf$default;
            }
            MutableState transcript$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240430028);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(objMutableStateOf$default2);
                it$iv4 = objMutableStateOf$default2;
            }
            MutableState live$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240428329);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            MutableState listening$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240426624);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("按住说话 · 松手转文字", null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final MutableState status$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240424684);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            MutableState level$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240422988);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv8 = value$iv6;
            }
            MutableState speakText$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240421289);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv9 = value$iv7;
            }
            MutableState speakBusy$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240419341);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ctx.checkSelfPermission("android.permission.RECORD_AUDIO") == 0), null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv10 = value$iv8;
            }
            final MutableState micGranted$delegate = (MutableState) it$iv10;
            $composer2.endReplaceGroup();
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            $composer2.startReplaceGroup(-240410991);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceScreenKt.VoiceScreen$lambda$28$lambda$27(micGranted$delegate, status$delegate, ((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv11 = value$iv9;
            }
            $composer2.endReplaceGroup();
            ManagedActivityResultLauncher reqPermission = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) it$iv11, $composer2, 48);
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-240405864);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(engine);
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function1() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceScreenKt.VoiceScreen$lambda$31$lambda$30(engine, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv12 = value$iv10;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv12, $composer2, 6);
            $composer2.startReplaceGroup(-240402057);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = new Handler(Looper.getMainLooper());
                $composer2.updateRememberedValue(value$iv11);
                it$iv13 = value$iv11;
            }
            Handler main = (Handler) it$iv13;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240387042);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = new VoiceScreenKt$VoiceScreen$listener$1$1(live$delegate, status$delegate, main, transcript$delegate, listening$delegate, level$delegate);
                $composer2.updateRememberedValue(value$iv12);
                it$iv14 = value$iv12;
            }
            VoiceScreenKt$VoiceScreen$listener$1$1 listener = (VoiceScreenKt$VoiceScreen$listener$1$1) it$iv14;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-240348138);
            ComposerKt.sourceInformation($composer2, "CC(remember):VoiceScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(engine) | $composer2.changedInstance(main);
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                Object value$iv13 = (Function2) new VoiceScreenKt$VoiceScreen$3$1(engine, live$delegate, status$delegate, transcript$delegate, main, null);
                $composer2.updateRememberedValue(value$iv13);
                it$iv15 = value$iv13;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(engine, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv15, $composer2, 0);
            Function0<Unit> function3 = function2;
            prefer3 = prefer2;
            MibotUiKt.m9842MibotScaffoldWHejsw("语音", onBack, ComposableLambdaKt.rememberComposableLambda(-1520525173, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt.VoiceScreen.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope MibotScaffold, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function4;
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer3, "C184@6949L54,185@7044L236,181@6851L623:VoiceScreen.kt#xrn5zv");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1520525173, $changed2, -1, "com.openminis.app.mikova.voice.VoiceScreen.<anonymous> (VoiceScreen.kt:181)");
                        }
                        Modifier modifierM11207frostedvM50KUM = FrostKt.m11207frostedvM50KUM(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, MibotIcon.INSTANCE.m9780getTopButtonD9Ej5fM()), RoundedCornerShapeKt.getCircleShape(), FrostLevel.Bar, false, Dp.m7946constructorimpl(2), null, 0L, $composer3, 24966, 52);
                        Unit unit2 = Unit.INSTANCE;
                        $composer3.startReplaceGroup(-1163002560);
                        ComposerKt.sourceInformation($composer3, "CC(remember):VoiceScreen.kt#9igjgp");
                        boolean invalid$iv4 = $composer3.changed(function2);
                        final Function0<Unit> function5 = function2;
                        Object it$iv16 = $composer3.rememberedValue();
                        if (invalid$iv4 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv14 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$4$1$1

                                /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$4$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: VoiceScreen.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$4$1$1$1", f = "VoiceScreen.kt", i = {0}, l = {188, 189}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ Function0<Unit> $onOpenSettings;
                                    private /* synthetic */ Object L$0;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$onOpenSettings = function0;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onOpenSettings, continuation);
                                        anonymousClass1.L$0 = obj;
                                        return anonymousClass1;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                        return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x0047 A[RETURN] */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object $result) {
                                        AwaitPointerEventScope $this$awaitEachGesture;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0:
                                                ResultKt.throwOnFailure($result);
                                                $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                                                this.L$0 = $this$awaitEachGesture;
                                                this.label = 1;
                                                if (TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, this, 3, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                this.L$0 = null;
                                                this.label = 2;
                                                if (TapGestureDetectorKt.waitForUpOrCancellation$default($this$awaitEachGesture, null, this, 1, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                this.$onOpenSettings.invoke();
                                                return Unit.INSTANCE;
                                            case 1:
                                                $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                                                ResultKt.throwOnFailure($result);
                                                this.L$0 = null;
                                                this.label = 2;
                                                if (TapGestureDetectorKt.waitForUpOrCancellation$default($this$awaitEachGesture, null, this, 1, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                this.$onOpenSettings.invoke();
                                                return Unit.INSTANCE;
                                            case 2:
                                                ResultKt.throwOnFailure($result);
                                                this.$onOpenSettings.invoke();
                                                return Unit.INSTANCE;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                    }
                                }

                                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                                    Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(function5, null), continuation);
                                    return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv14);
                            it$iv16 = value$iv14;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierM11207frostedvM50KUM, unit2, (PointerInputEventHandler) it$iv16);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (48 << 3) & 112;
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
                            function4 = constructor;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor;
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
                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i5 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 963172595, "C194@7438L11,194@7367L93:VoiceScreen.kt#xrn5zv");
                        MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getSettings(), null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), false, null, $composer3, 384, 50);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), false, 0.0f, ComposableLambdaKt.rememberComposableLambda(480320448, true, new AnonymousClass5(onSend, engine, bottom, prefer2, reqPermission, listening$delegate, listener, micGranted$delegate, status$delegate, live$delegate, level$delegate, transcript$delegate, speakText$delegate, scope, speakBusy$delegate), $composer2, 54), $composer2, (($dirty << 3) & 112) | 196998, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final VoiceEngineId voiceEngineId = prefer3;
            final Function0<Unit> function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceScreenKt.VoiceScreen$lambda$36(onBack, onSend, voiceEngineId, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceScreen$lambda$4(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceScreen$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VoiceScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceScreen$lambda$13(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float VoiceScreen$lambda$16(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$lambda$17(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VoiceScreen$lambda$19(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$lambda$20(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VoiceScreen$lambda$22(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean VoiceScreen$lambda$25(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void VoiceScreen$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceScreen$lambda$28$lambda$27(MutableState $micGranted$delegate, MutableState $status$delegate, boolean granted) {
        VoiceScreen$lambda$26($micGranted$delegate, granted);
        if (!granted) {
            $status$delegate.setValue("需要麦克风权限才能识别");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult VoiceScreen$lambda$31$lambda$30(final VoiceEngine $engine, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$lambda$31$lambda$30$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $engine.shutdown();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$onMain(Handler main, final Function0<Unit> function0) {
        main.post(new Runnable() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$finalize(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, String text) {
        String str;
        mutableState.setValue("");
        if (!StringsKt.isBlank(text)) {
            if (StringsKt.isBlank(VoiceScreen$lambda$4(mutableState3))) {
                str = text;
            } else {
                str = VoiceScreen$lambda$4(mutableState3) + StringUtils.SPACE + text;
            }
            mutableState3.setValue(str);
            mutableState2.setValue("已转文字");
            return;
        }
        mutableState2.setValue("没听清,再按一次");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$beginListen(ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, VoiceEngine engine, VoiceEngineId $prefer, VoiceScreenKt$VoiceScreen$listener$1$1 listener, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        if (VoiceScreen$lambda$10(mutableState)) {
            return;
        }
        if (!VoiceScreen$lambda$25(mutableState2)) {
            managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
            return;
        }
        if (engine.isAvailable()) {
            mutableState4.setValue("");
            mutableState3.setValue("在听…");
            VoiceScreen$lambda$11(mutableState, true);
            engine.startListen(new VoiceEngine.LocaleCompat("zh-CN"), listener);
            return;
        }
        mutableState3.setValue($prefer == VoiceEngineId.SHERPA ? "离线引擎未就绪,请到设置下载模型" : "这台设备不支持语音识别");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceScreen$endListen(VoiceEngine engine, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
        if (VoiceScreen$lambda$10(mutableState)) {
            VoiceScreen$lambda$11(mutableState, false);
            mutableState2.setValue("识别中…");
            engine.stopListen();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ float $bottom;
        final /* synthetic */ VoiceEngine $engine;
        final /* synthetic */ MutableState<Float> $level$delegate;
        final /* synthetic */ VoiceScreenKt$VoiceScreen$listener$1$1 $listener;
        final /* synthetic */ MutableState<Boolean> $listening$delegate;
        final /* synthetic */ MutableState<String> $live$delegate;
        final /* synthetic */ MutableState<Boolean> $micGranted$delegate;
        final /* synthetic */ Function1<String, Unit> $onSend;
        final /* synthetic */ VoiceEngineId $prefer;
        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $reqPermission;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $speakBusy$delegate;
        final /* synthetic */ MutableState<String> $speakText$delegate;
        final /* synthetic */ MutableState<String> $status$delegate;
        final /* synthetic */ MutableState<String> $transcript$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(Function1<? super String, Unit> function1, VoiceEngine voiceEngine, float f, VoiceEngineId voiceEngineId, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, MutableState<Boolean> mutableState, VoiceScreenKt$VoiceScreen$listener$1$1 voiceScreenKt$VoiceScreen$listener$1$1, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Float> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, CoroutineScope coroutineScope, MutableState<Boolean> mutableState8) {
            this.$onSend = function1;
            this.$engine = voiceEngine;
            this.$bottom = f;
            this.$prefer = voiceEngineId;
            this.$reqPermission = managedActivityResultLauncher;
            this.$listening$delegate = mutableState;
            this.$listener = voiceScreenKt$VoiceScreen$listener$1$1;
            this.$micGranted$delegate = mutableState2;
            this.$status$delegate = mutableState3;
            this.$live$delegate = mutableState4;
            this.$level$delegate = mutableState5;
            this.$transcript$delegate = mutableState6;
            this.$speakText$delegate = mutableState7;
            this.$scope = coroutineScope;
            this.$speakBusy$delegate = mutableState8;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            int $changed$iv$iv$iv;
            Function0 function4;
            Function0<ComposeUiNode> function5;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C199@7519L939,220@8468L37,223@8544L1911,263@10484L37,264@10530L238,271@10787L1002,271@10777L1012,297@11814L37,298@11860L29,299@11908L1974,299@11898L1984,343@13892L37,344@13938L224,351@14171L31:VoiceScreen.kt#xrn5zv");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(480320448, $changed, -1, "com.openminis.app.mikova.voice.VoiceScreen.<anonymous> (VoiceScreen.kt:199)");
            }
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9791getScreenD9Ej5fM(), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            VoiceEngine voiceEngine = this.$engine;
            VoiceEngineId voiceEngineId = this.$prefer;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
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
            int i = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((438 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 963570325, "C205@7835L165,212@8200L27,216@8405L11,213@8240L208:VoiceScreen.kt#xrn5zv");
            boolean usingSherpa = voiceEngine.getId() == VoiceEngineId.SHERPA && voiceEngine.isAvailable();
            MibotUiKt.StatusChip(usingSherpa ? "离线 sherpa" : "系统识别", usingSherpa ? ChipKind.OK : ChipKind.NEUTRAL, $composer, 0);
            $composer.startReplaceGroup(446732833);
            ComposerKt.sourceInformation($composer, "210@8090L83");
            if (voiceEngineId == VoiceEngineId.SHERPA && !voiceEngine.isAvailable()) {
                String fallbackNotice = VoiceEngineFactory.INSTANCE.getFallbackNotice();
                if (fallbackNotice == null) {
                    fallbackNotice = "已降级";
                }
                MibotUiKt.StatusChip(fallbackNotice, ChipKind.WARN, $composer, 48);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
            TextKt.m3225Text4IGK_g(voiceEngine.isAvailable() ? voiceEngine.getDisplayName() : "引擎不可用", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9791getScreenD9Ej5fM(), 0.0f, 2, null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            final VoiceEngine voiceEngine2 = this.$engine;
            final ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher = this.$reqPermission;
            final VoiceEngineId voiceEngineId2 = this.$prefer;
            final MutableState<Boolean> mutableState = this.$listening$delegate;
            final VoiceScreenKt$VoiceScreen$listener$1$1 voiceScreenKt$VoiceScreen$listener$1$1 = this.$listener;
            final MutableState<Boolean> mutableState2 = this.$micGranted$delegate;
            final MutableState<String> mutableState3 = this.$status$delegate;
            final MutableState<String> mutableState4 = this.$live$delegate;
            MutableState<Float> mutableState5 = this.$level$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            int i3 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 964562480, "C230@8929L10,230@8829L111,231@8995L273,227@8717L1569,258@10299L37,259@10416L11,259@10349L96:VoiceScreen.kt#xrn5zv");
            Modifier modifierM11207frostedvM50KUM = FrostKt.m11207frostedvM50KUM(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, VoiceScreenKt.VoiceScreen$lambda$10(mutableState) ? Dp.m7946constructorimpl(132) : Dp.m7946constructorimpl(112)), RoundedCornerShapeKt.getCircleShape(), FrostLevel.Card, false, VoiceScreenKt.VoiceScreen$lambda$10(mutableState) ? Dp.m7946constructorimpl(6) : Dp.m7946constructorimpl(2), null, MibotTokens.INSTANCE.m9820selectedWaAFU9c($composer, 6), $composer, 384, 20);
            Boolean boolValueOf = Boolean.valueOf(voiceEngine2.isAvailable());
            $composer.startReplaceGroup(446764356);
            ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(voiceEngine2) | $composer.changed(voiceEngineId2);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$2$1$1

                    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$2$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: VoiceScreen.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$2$1$1$1", f = "VoiceScreen.kt", i = {0}, l = {234, 236}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ VoiceEngine $engine;
                        final /* synthetic */ VoiceScreenKt$VoiceScreen$listener$1$1 $listener;
                        final /* synthetic */ MutableState<Boolean> $listening$delegate;
                        final /* synthetic */ MutableState<String> $live$delegate;
                        final /* synthetic */ MutableState<Boolean> $micGranted$delegate;
                        final /* synthetic */ VoiceEngineId $prefer;
                        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $reqPermission;
                        final /* synthetic */ MutableState<String> $status$delegate;
                        private /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, VoiceEngine voiceEngine, VoiceEngineId voiceEngineId, VoiceScreenKt$VoiceScreen$listener$1$1 voiceScreenKt$VoiceScreen$listener$1$1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$reqPermission = managedActivityResultLauncher;
                            this.$engine = voiceEngine;
                            this.$prefer = voiceEngineId;
                            this.$listener = voiceScreenKt$VoiceScreen$listener$1$1;
                            this.$listening$delegate = mutableState;
                            this.$micGranted$delegate = mutableState2;
                            this.$status$delegate = mutableState3;
                            this.$live$delegate = mutableState4;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$reqPermission, this.$engine, this.$prefer, this.$listener, this.$listening$delegate, this.$micGranted$delegate, this.$status$delegate, this.$live$delegate, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:13:0x005a A[RETURN] */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object $result) {
                            AwaitPointerEventScope $this$awaitEachGesture;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                                    this.L$0 = $this$awaitEachGesture;
                                    this.label = 1;
                                    if (TapGestureDetectorKt.awaitFirstDown$default($this$awaitEachGesture, false, null, this, 3, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    VoiceScreenKt.VoiceScreen$beginListen(this.$reqPermission, this.$engine, this.$prefer, this.$listener, this.$listening$delegate, this.$micGranted$delegate, this.$status$delegate, this.$live$delegate);
                                    this.L$0 = null;
                                    this.label = 2;
                                    if (TapGestureDetectorKt.waitForUpOrCancellation$default($this$awaitEachGesture, null, this, 1, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    VoiceScreenKt.VoiceScreen$endListen(this.$engine, this.$listening$delegate, this.$status$delegate);
                                    return Unit.INSTANCE;
                                case 1:
                                    $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                                    ResultKt.throwOnFailure($result);
                                    VoiceScreenKt.VoiceScreen$beginListen(this.$reqPermission, this.$engine, this.$prefer, this.$listener, this.$listening$delegate, this.$micGranted$delegate, this.$status$delegate, this.$live$delegate);
                                    this.L$0 = null;
                                    this.label = 2;
                                    if (TapGestureDetectorKt.waitForUpOrCancellation$default($this$awaitEachGesture, null, this, 1, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    VoiceScreenKt.VoiceScreen$endListen(this.$engine, this.$listening$delegate, this.$status$delegate);
                                    return Unit.INSTANCE;
                                case 2:
                                    ResultKt.throwOnFailure($result);
                                    VoiceScreenKt.VoiceScreen$endListen(this.$engine, this.$listening$delegate, this.$status$delegate);
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(managedActivityResultLauncher, voiceEngine2, voiceEngineId2, voiceScreenKt$VoiceScreen$listener$1$1, mutableState, mutableState2, mutableState3, mutableState4, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv2 = SuspendingPointerInputFilterKt.pointerInput(modifierM11207frostedvM50KUM, boolValueOf, (PointerInputEventHandler) it$iv);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 559015580, "C241@9355L917:VoiceScreen.kt#xrn5zv");
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv4 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor4;
                $composer.createNode(function3);
            } else {
                function3 = constructor4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1015538336, "C242@9492L11,242@9436L97:VoiceScreen.kt#xrn5zv");
            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getMic(), null, Dp.m7946constructorimpl(40), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), VoiceScreenKt.VoiceScreen$lambda$10(mutableState), null, $composer, 384, 34);
            $composer.startReplaceGroup(244339021);
            ComposerKt.sourceInformation($composer, "244@9595L29,246@9733L499");
            if (VoiceScreenKt.VoiceScreen$lambda$10(mutableState)) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                int bars = RangesKt.coerceIn((int) (((VoiceScreenKt.VoiceScreen$lambda$16(mutableState5) + 60.0f) / 60.0f) * 5), 1, 5);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                int $i$f$Row = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Row);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function5 = constructor5;
                    $composer.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 260011184, "C:VoiceScreen.kt#xrn5zv");
                $composer.startReplaceGroup(1670955443);
                ComposerKt.sourceInformation($composer, "*251@10132L8,251@10059L82,248@9868L308");
                int i11 = 0;
                while (i11 < 5) {
                    int i12 = i11;
                    int $changed$iv$iv$iv7 = $changed$iv$iv$iv6;
                    Modifier materialized$iv$iv6 = materialized$iv$iv5;
                    BoxKt.Box(FrostKt.m11207frostedvM50KUM(SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(5), i12 < bars ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(6)), RoundedCornerShapeKt.getCircleShape(), FrostLevel.Card, false, 0.0f, null, MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6), $composer, 3456, 24), $composer, 0);
                    i11++;
                    bars = bars;
                    $changed$iv$iv$iv6 = $changed$iv$iv$iv7;
                    materialized$iv$iv5 = materialized$iv$iv6;
                }
                $changed$iv$iv$iv = 0;
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                $changed$iv$iv$iv = 0;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
            TextKt.m3225Text4IGK_g(VoiceScreenKt.VoiceScreen$lambda$13(mutableState3), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
            String str = !StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$4(this.$transcript$delegate)) ? "发出" : null;
            $composer.startReplaceGroup(-1162886863);
            ComposerKt.sourceInformation($composer, "268@10711L22");
            if (StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$4(this.$transcript$delegate))) {
                function4 = null;
            } else {
                $composer.startReplaceGroup(-1162885430);
                ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(this.$onSend);
                final Function1<String, Unit> function6 = this.$onSend;
                final MutableState<String> mutableState6 = this.$transcript$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceScreenKt.AnonymousClass5.invoke$lambda$8$lambda$7(function6, mutableState6);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                function4 = (Function0) it$iv2;
            }
            $composer.endReplaceGroup();
            int i13 = $changed$iv$iv$iv;
            MibotUiKt.MibotSectionHeader("识别文本", str, function4, $composer, 6, 0);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-855737245, true, new AnonymousClass4(this.$transcript$delegate, this.$live$delegate), $composer, 54), $composer, 3072, 7);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
            MibotUiKt.MibotSectionHeader("朗读(TTS)", null, null, $composer, 6, 6);
            MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(638776012, true, new C02065(this.$speakText$delegate, this.$scope, this.$engine, this.$speakBusy$delegate), $composer, 54), $composer, 3072, 7);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
            MibotUiKt.MibotFootnote(this.$engine.isAvailable() ? "离线模式:识别与合成都在本机完成,不出网。切换引擎或管理模型请点右上角设置。" : "离线引擎未就绪(缺 native so 或模型)。当前用系统识别兜底;到设置页下载模型后可切回离线。", $composer, i13);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, this.$bottom), $composer, i13);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(Function1 $onSend, MutableState $transcript$delegate) {
            $onSend.invoke(VoiceScreenKt.VoiceScreen$lambda$4($transcript$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$4, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $live$delegate;
            final /* synthetic */ MutableState<String> $transcript$delegate;

            AnonymousClass4(MutableState<String> mutableState, MutableState<String> mutableState2) {
                this.$transcript$delegate = mutableState;
                this.$live$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C272@10801L978:VoiceScreen.kt#xrn5zv");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-855737245, $changed, -1, "com.openminis.app.mikova.voice.VoiceScreen.<anonymous>.<anonymous> (VoiceScreen.kt:272)");
                    }
                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM());
                    final MutableState<String> mutableState = this.$transcript$delegate;
                    MutableState<String> mutableState2 = this.$live$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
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
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 560506246, "C275@10950L19,279@11189L11,282@11351L11,273@10858L532:VoiceScreen.kt#xrn5zv");
                    String strVoiceScreen$lambda$4 = VoiceScreenKt.VoiceScreen$lambda$4(mutableState);
                    $composer.startReplaceGroup(-1644485083);
                    ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
                    Object value$iv = $composer.rememberedValue();
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceScreenKt.AnonymousClass5.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    BasicTextFieldKt.BasicTextField(strVoiceScreen$lambda$4, (Function1<? super String, Unit>) value$iv, SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(72), 0.0f, 2, null), false, false, new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer, 432, 0, 49112);
                    $composer.startReplaceGroup(-1644470120);
                    ComposerKt.sourceInformation($composer, "285@11452L29,289@11640L11,286@11502L245");
                    if (!StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$7(mutableState2))) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer, 6);
                        TextKt.m3225Text4IGK_g(VoiceScreenKt.VoiceScreen$lambda$7(mutableState2), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $transcript$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceScreenKt.VoiceScreen$lambda$5($transcript$delegate, it);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$5, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02065 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceEngine $engine;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ MutableState<Boolean> $speakBusy$delegate;
            final /* synthetic */ MutableState<String> $speakText$delegate;

            C02065(MutableState<String> mutableState, CoroutineScope coroutineScope, VoiceEngine voiceEngine, MutableState<Boolean> mutableState2) {
                this.$speakText$delegate = mutableState;
                this.$scope = coroutineScope;
                this.$engine = voiceEngine;
                this.$speakBusy$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C300@11922L1950:VoiceScreen.kt#xrn5zv");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(638776012, $changed, -1, "com.openminis.app.mikova.voice.VoiceScreen.<anonymous>.<anonymous> (VoiceScreen.kt:300)");
                    }
                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM());
                    final MutableState<String> mutableState = this.$speakText$delegate;
                    final CoroutineScope coroutineScope = this.$scope;
                    final VoiceEngine voiceEngine = this.$engine;
                    final MutableState<Boolean> mutableState2 = this.$speakBusy$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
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
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 561648410, "C303@12070L18,307@12308L11,310@12470L11,311@12528L480,301@11979L1048,324@13044L37,325@13098L760:VoiceScreen.kt#xrn5zv");
                    String strVoiceScreen$lambda$19 = VoiceScreenKt.VoiceScreen$lambda$19(mutableState);
                    $composer.startReplaceGroup(-1644449244);
                    ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
                    Object value$iv = $composer.rememberedValue();
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceScreenKt.AnonymousClass5.C02065.invoke$lambda$7$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    BasicTextFieldKt.BasicTextField(strVoiceScreen$lambda$19, (Function1<? super String, Unit>) value$iv, SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(48), 0.0f, 2, null), false, false, new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-710651265, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$5$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer, Integer num) {
                            invoke((Function2<? super Composer, ? super Integer, Unit>) function2, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer $composer2, int $changed2) {
                            Function0<ComposeUiNode> function2;
                            Intrinsics.checkNotNullParameter(inner, "inner");
                            ComposerKt.sourceInformation($composer2, "C312@12563L423:VoiceScreen.kt#xrn5zv");
                            int $dirty = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty |= $composer2.changedInstance(inner) ? 4 : 2;
                            }
                            if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-710651265, $dirty, -1, "com.openminis.app.mikova.voice.VoiceScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceScreen.kt:312)");
                                }
                                MutableState<String> mutableState3 = mutableState;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Modifier modifier$iv2 = Modifier.INSTANCE;
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv2 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $i$f$Box = $changed$iv$iv2 << 6;
                                int $changed$iv$iv$iv2 = ($i$f$Box & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function2 = constructor2;
                                    $composer2.createNode(function2);
                                } else {
                                    function2 = constructor2;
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
                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i4 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 262766216, "C320@12953L7:VoiceScreen.kt#xrn5zv");
                                $composer2.startReplaceGroup(1671044279);
                                ComposerKt.sourceInformation($composer2, "317@12831L11,314@12656L238");
                                if (StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$19(mutableState3))) {
                                    TextKt.m3225Text4IGK_g("输入要朗读的文字", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131058);
                                }
                                $composer2.endReplaceGroup();
                                inner.invoke($composer2, Integer.valueOf($dirty & 14));
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 432, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16344);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    int $i$f$Row = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $i$f$Row);
                    int $changed$iv$iv2 = (48 << 3) & 112;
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
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1011833030, "C328@13287L341,326@13176L569,338@13800L25,338@13766L74:VoiceScreen.kt#xrn5zv");
                    String str = VoiceScreenKt.VoiceScreen$lambda$22(mutableState2) ? "合成中…" : "说话";
                    $composer.startReplaceGroup(244458118);
                    ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(voiceEngine);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$5$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceScreenKt.AnonymousClass5.C02065.invoke$lambda$7$lambda$6$lambda$3$lambda$2(coroutineScope, mutableState, mutableState2, voiceEngine);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    Function0 function2 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton(str, function2, null, (StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$19(mutableState)) || VoiceScreenKt.VoiceScreen$lambda$22(mutableState2) || !voiceEngine.isAvailable()) ? false : true, false, false, $composer, 0, 52);
                    $composer.startReplaceGroup(244474218);
                    ComposerKt.sourceInformation($composer, "CC(remember):VoiceScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(voiceEngine);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$5$5$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceScreenKt.AnonymousClass5.C02065.invoke$lambda$7$lambda$6$lambda$5$lambda$4(voiceEngine);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("停", (Function0) it$iv2, null, false, true, false, $composer, 24582, 44);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
            public static final Unit invoke$lambda$7$lambda$1$lambda$0(MutableState $speakText$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceScreenKt.VoiceScreen$lambda$20($speakText$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(CoroutineScope $scope, MutableState $speakText$delegate, MutableState $speakBusy$delegate, VoiceEngine $engine) {
                if (StringsKt.isBlank(VoiceScreenKt.VoiceScreen$lambda$19($speakText$delegate))) {
                    return Unit.INSTANCE;
                }
                VoiceScreenKt.VoiceScreen$lambda$23($speakBusy$delegate, true);
                BuildersKt__Builders_commonKt.launch$default($scope, null, null, new VoiceScreenKt$VoiceScreen$5$5$1$3$1$1$1($engine, $speakText$delegate, $speakBusy$delegate, null), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(VoiceEngine $engine) {
                $engine.stopSpeaking();
                return Unit.INSTANCE;
            }
        }
    }
}
