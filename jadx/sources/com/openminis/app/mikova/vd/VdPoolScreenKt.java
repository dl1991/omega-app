package com.openminis.app.mikova.vd;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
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
import com.mibot.core.tool.ToolGroups;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import com.openminis.app.ui.glass.GlassTabBarKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VdPoolScreen.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a9\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0010\u001a1\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\u0010\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010!X\u008a\u0084\u0002"}, d2 = {"VdPoolScreen", "", "onBack", "Lkotlin/Function0;", "manager", "Lcom/openminis/app/mikova/vd/MikovaDisplayManager;", "controller", "Lcom/openminis/app/mikova/vd/MikovaVdController;", "(Lkotlin/jvm/functions/Function0;Lcom/openminis/app/mikova/vd/MikovaDisplayManager;Lcom/openminis/app/mikova/vd/MikovaVdController;Landroidx/compose/runtime/Composer;I)V", "VdScreenCard", "screen", "Lcom/openminis/app/mikova/vd/VdScreen;", "focused", "", "onFocus", "onClose", "(Lcom/openminis/app/mikova/vd/VdScreen;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlassField", "value", "", "onValueChange", "Lkotlin/Function1;", "placeholder", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", ToolGroups.SCREENS, "", "focusedId", "", "newTaskName", "launchPackage", "message", "frame", "Landroid/graphics/Bitmap;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VdPoolScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassField$lambda$20(String str, Function1 function1, String str2, int i, Composer composer, int i2) {
        GlassField(str, function1, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VdPoolScreen$lambda$16(Function0 function0, MikovaDisplayManager mikovaDisplayManager, MikovaVdController mikovaVdController, int i, Composer composer, int i2) {
        VdPoolScreen(function0, mikovaDisplayManager, mikovaVdController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VdScreenCard$lambda$18(VdScreen vdScreen, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        VdScreenCard(vdScreen, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void VdPoolScreen(final Function0<Unit> onBack, MikovaDisplayManager manager, final MikovaVdController controller, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final MikovaDisplayManager mikovaDisplayManager;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Composer $composer3 = $composer.startRestartGroup(-9410854);
        ComposerKt.sourceInformation($composer3, "C(VdPoolScreen)P(2,1)70@3033L7,71@3057L24,72@3121L7,74@3185L33,75@3240L39,76@3303L31,77@3360L31,78@3411L42,79@3472L37,81@3539L177,81@3515L201,86@3770L6101,86@3722L6149:VdPoolScreen.kt#gjnew5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(manager) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(controller) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            mikovaDisplayManager = manager;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-9410854, $dirty2, -1, "com.openminis.app.mikova.vd.VdPoolScreen (VdPoolScreen.kt:69)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            ProvidableCompositionLocal<Dp> localGlassBottomInset = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localGlassBottomInset);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float bottom = ((Dp) objConsume2).m7960unboximpl();
            State<List<VdScreen>> screens = manager.getScreens();
            $composer3.startReplaceGroup(-2061942198);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = Integer.valueOf(manager.maxScreens());
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            int maxScreens = ((Number) it$iv).intValue();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2061940432);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState focusedId$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2061938424);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            MutableState newTaskName$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2061936600);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState launchPackage$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2061934957);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState message$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2061933010);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = Boolean.valueOf(manager.shellAvailable());
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            boolean shellUp = ((Boolean) it$iv6).booleanValue();
            $composer3.endReplaceGroup();
            List<VdScreen> listVdPoolScreen$lambda$0 = VdPoolScreen$lambda$0(screens);
            $composer3.startReplaceGroup(-2061930726);
            ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(screens);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new VdPoolScreenKt$VdPoolScreen$1$1(focusedId$delegate, screens, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listVdPoolScreen$lambda$0, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            mikovaDisplayManager = manager;
            MibotUiKt.m9842MibotScaffoldWHejsw("虚拟屏多开", onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1908338329, true, new AnonymousClass2(maxScreens, shellUp, bottom, screens, newTaskName$delegate, manager, focusedId$delegate, message$delegate, launchPackage$delegate, scope, controller), $composer3, 54), $composer2, (($dirty2 << 3) & 112) | 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VdPoolScreenKt.VdPoolScreen$lambda$16(onBack, mikovaDisplayManager, controller, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<VdScreen> VdPoolScreen$lambda$0(State<? extends List<VdScreen>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer VdPoolScreen$lambda$3(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VdPoolScreen$lambda$4(MutableState<Integer> mutableState, Integer num) {
        mutableState.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VdPoolScreen$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VdPoolScreen$lambda$7(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VdPoolScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VdPoolScreen$lambda$9(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VdPoolScreen$lambda$12(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VdPoolScreen$lambda$13(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: VdPoolScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ float $bottom;
        final /* synthetic */ MikovaVdController $controller;
        final /* synthetic */ MutableState<Integer> $focusedId$delegate;
        final /* synthetic */ MutableState<String> $launchPackage$delegate;
        final /* synthetic */ MikovaDisplayManager $manager;
        final /* synthetic */ int $maxScreens;
        final /* synthetic */ MutableState<String> $message$delegate;
        final /* synthetic */ MutableState<String> $newTaskName$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<List<VdScreen>> $screens$delegate;
        final /* synthetic */ boolean $shellUp;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(int i, boolean z, float f, State<? extends List<VdScreen>> state, MutableState<String> mutableState, MikovaDisplayManager mikovaDisplayManager, MutableState<Integer> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, CoroutineScope coroutineScope, MikovaVdController mikovaVdController) {
            this.$maxScreens = i;
            this.$shellUp = z;
            this.$bottom = f;
            this.$screens$delegate = state;
            this.$newTaskName$delegate = mutableState;
            this.$manager = mikovaDisplayManager;
            this.$focusedId$delegate = mutableState2;
            this.$message$delegate = mutableState3;
            this.$launchPackage$delegate = mutableState4;
            this.$scope = coroutineScope;
            this.$controller = mikovaVdController;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            String str;
            int i;
            String str2;
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C88@3795L600,113@4756L37,114@4802L25,115@4846L1516,115@4836L1526,152@6392L37,153@6438L97,154@6554L1880,154@6544L1890,197@8462L37,198@8508L42,228@9514L37,229@9560L265,236@9834L31:VdPoolScreen.kt#gjnew5");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1908338329, $changed, -1, "com.openminis.app.mikova.vd.VdPoolScreen.<anonymous> (VdPoolScreen.kt:88)");
                }
                Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9791getScreenD9Ej5fM(), 0.0f, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                int i2 = this.$maxScreens;
                boolean z = this.$shellUp;
                State<List<VdScreen>> state = this.$screens$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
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
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1378812628, "C93@4025L76,94@4114L155:VdPoolScreen.kt#gjnew5");
                MibotUiKt.StatusChip(VdPoolScreenKt.VdPoolScreen$lambda$0(state).size() + " / " + i2 + " 块", ChipKind.ACCENT, $composer, 48);
                MibotUiKt.StatusChip(z ? "可信屏(助手)" : "本进程屏", z ? ChipKind.OK : ChipKind.NEUTRAL, $composer, 0);
                $composer.startReplaceGroup(460127790);
                ComposerKt.sourceInformation($composer, "99@4314L57");
                if (!z) {
                    MibotUiKt.StatusChip("无焦点·不能跑第三方 App", ChipKind.WARN, $composer, 54);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-2085595057);
                ComposerKt.sourceInformation($composer, "103@4439L37,108@4695L11,104@4489L232");
                if (this.$maxScreens != 1) {
                    str = null;
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer, 6);
                    str = null;
                    TextKt.m3225Text4IGK_g("低内存设备:并行上限自动降为 1 块。", PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, MibotSpace.INSTANCE.m9791getScreenD9Ej5fM(), 0.0f, 2, null), MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer, 6), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3126, 0, 131056);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
                MibotUiKt.MibotSectionHeader("新建屏", null, null, $composer, 6, 6);
                boolean z2 = true;
                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1524857814, true, new C02052(this.$newTaskName$delegate, this.$screens$delegate, this.$manager, this.$maxScreens, this.$focusedId$delegate, this.$message$delegate), $composer, 54), $composer, 3072, 7);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
                MibotUiKt.MibotSectionHeader("启动应用到焦点屏", VdPoolScreenKt.VdPoolScreen$lambda$3(this.$focusedId$delegate) != null ? "焦点 d" + VdPoolScreenKt.VdPoolScreen$lambda$3(this.$focusedId$delegate) : str, null, $composer, 6, 4);
                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1655333107, true, new AnonymousClass3(this.$launchPackage$delegate, this.$scope, this.$controller, this.$shellUp, this.$focusedId$delegate, this.$message$delegate), $composer, 54), $composer, 3072, 7);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer, 6);
                MibotUiKt.MibotSectionHeader("屏幕池(" + VdPoolScreenKt.VdPoolScreen$lambda$0(this.$screens$delegate).size() + ")", null, null, $composer, 0, 6);
                $composer.startReplaceGroup(-2085461743);
                ComposerKt.sourceInformation($composer, "*203@8729L32,204@8789L128,200@8599L333,209@8945L37");
                Iterable $this$forEach$iv = VdPoolScreenKt.VdPoolScreen$lambda$0(this.$screens$delegate);
                final MikovaDisplayManager mikovaDisplayManager = this.$manager;
                final MutableState<Integer> mutableState = this.$focusedId$delegate;
                final MutableState<String> mutableState2 = this.$message$delegate;
                for (Object element$iv : $this$forEach$iv) {
                    final VdScreen screen = (VdScreen) element$iv;
                    int displayId = screen.getDisplayId();
                    Integer numVdPoolScreen$lambda$3 = VdPoolScreenKt.VdPoolScreen$lambda$3(mutableState);
                    boolean z3 = (numVdPoolScreen$lambda$3 != null && displayId == numVdPoolScreen$lambda$3.intValue()) ? z2 : false;
                    $composer.startReplaceGroup(460270023);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(screen);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.invoke$lambda$5$lambda$2$lambda$1(screen, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function1 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(460272039);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(mikovaDisplayManager) | $composer.changedInstance(screen);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3(mikovaDisplayManager, screen, mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    VdPoolScreenKt.VdScreenCard(screen, z3, function1, (Function0) it$iv2, $composer, 0);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer, 6);
                    z2 = true;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-2085447859);
                ComposerKt.sourceInformation($composer, "213@9039L342");
                if (VdPoolScreenKt.VdPoolScreen$lambda$0(this.$screens$delegate).isEmpty()) {
                    MibotUiKt.MibotCard(null, null, null, ComposableSingletons$VdPoolScreenKt.INSTANCE.m10090getLambda1$app_githubDebug(), $composer, 3072, 7);
                }
                $composer.endReplaceGroup();
                String it = VdPoolScreenKt.VdPoolScreen$lambda$12(this.$message$delegate);
                $composer.startReplaceGroup(-2085435097);
                ComposerKt.sourceInformation($composer, "*225@9428L37,226@9478L17");
                if (it == null) {
                    i = 0;
                } else {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
                    i = 0;
                    MibotUiKt.MibotFootnote(it, $composer, 0);
                    Unit unit = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
                if (this.$shellUp) {
                    str2 = "可信屏:由内置助手(uid 2000)经无线调试拉起,能托管第三方 App、跨屏注入、逐屏截屏。";
                } else {
                    str2 = "本进程屏:没接手机控制运行时(PhoneServices.Owner)时只有 own-content 屏,能渲染本应用内容,不能跑第三方 App。见模块 INTEGRATION.md。";
                }
                MibotUiKt.MibotFootnote(str2, $composer, i);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, this.$bottom), $composer, i);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VdPoolScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02052 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Integer> $focusedId$delegate;
            final /* synthetic */ MikovaDisplayManager $manager;
            final /* synthetic */ int $maxScreens;
            final /* synthetic */ MutableState<String> $message$delegate;
            final /* synthetic */ MutableState<String> $newTaskName$delegate;
            final /* synthetic */ State<List<VdScreen>> $screens$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            C02052(MutableState<String> mutableState, State<? extends List<VdScreen>> state, MikovaDisplayManager mikovaDisplayManager, int i, MutableState<Integer> mutableState2, MutableState<String> mutableState3) {
                this.$newTaskName$delegate = mutableState;
                this.$screens$delegate = state;
                this.$manager = mikovaDisplayManager;
                this.$maxScreens = i;
                this.$focusedId$delegate = mutableState2;
                this.$message$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                boolean z;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C116@4860L1492:VdPoolScreen.kt#gjnew5");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1524857814, $changed, -1, "com.openminis.app.mikova.vd.VdPoolScreen.<anonymous>.<anonymous> (VdPoolScreen.kt:116)");
                    }
                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM());
                    final MutableState<String> mutableState = this.$newTaskName$delegate;
                    final State<List<VdScreen>> state = this.$screens$delegate;
                    final MikovaDisplayManager mikovaDisplayManager = this.$manager;
                    int i = this.$maxScreens;
                    final MutableState<Integer> mutableState2 = this.$focusedId$delegate;
                    final MutableState<String> mutableState3 = this.$message$delegate;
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
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i3 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -142982096, "C119@5006L20,117@4917L178,122@5112L37,123@5166L1172:VdPoolScreen.kt#gjnew5");
                    String strVdPoolScreen$lambda$6 = VdPoolScreenKt.VdPoolScreen$lambda$6(mutableState);
                    $composer.startReplaceGroup(826673114);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    Object value$iv = $composer.rememberedValue();
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VdPoolScreenKt.AnonymousClass2.C02052.invoke$lambda$10$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    VdPoolScreenKt.GlassField(strVdPoolScreen$lambda$6, (Function1) value$iv, "任务名(留空则自动命名)", $composer, 432);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int $changed2 = ((48 >> 6) & 112) | 6;
                    final RowScope $this$invoke_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -897465238, "C126@5331L519,124@5244L690,139@6041L162,137@5955L365:VdPoolScreen.kt#gjnew5");
                    $composer.startReplaceGroup(663788396);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv = (((($changed2 & 14) ^ 6) > 4 && $composer.changed($this$invoke_u24lambda_u2410_u24lambda_u249)) || ($changed2 & 6) == 4) | $composer.changed(state) | $composer.changedInstance(mikovaDisplayManager);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        z = false;
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.C02052.invoke$lambda$10$lambda$9$lambda$6$lambda$5($this$invoke_u24lambda_u2410_u24lambda_u249, mikovaDisplayManager, mutableState, state, mutableState2, mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    } else {
                        z = false;
                    }
                    Function0 function2 = (Function0) it$iv;
                    r6.endReplaceGroup();
                    MibotUiKt.MibotButton("新建虚拟屏", function2, null, VdPoolScreenKt.VdPoolScreen$lambda$0(state).size() < i ? true : z, false, false, r6, 6, 52);
                    boolean z2 = !VdPoolScreenKt.VdPoolScreen$lambda$0(state).isEmpty();
                    $composer.startReplaceGroup(663810759);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(mikovaDisplayManager);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.C02052.invoke$lambda$10$lambda$9$lambda$8$lambda$7(mikovaDisplayManager, mutableState2, mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("全部关闭", (Function0) it$iv2, null, z2, true, false, $composer, 24582, 36);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    r7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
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
            public static final Unit invoke$lambda$10$lambda$1$lambda$0(MutableState $newTaskName$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VdPoolScreenKt.VdPoolScreen$lambda$7($newTaskName$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9$lambda$6$lambda$5(RowScope $this_Row, MikovaDisplayManager $manager, MutableState $newTaskName$delegate, State $screens$delegate, MutableState $focusedId$delegate, MutableState $message$delegate) {
                Object objM13175constructorimpl;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    String strVdPoolScreen$lambda$6 = VdPoolScreenKt.VdPoolScreen$lambda$6($newTaskName$delegate);
                    if (StringsKt.isBlank(strVdPoolScreen$lambda$6)) {
                        strVdPoolScreen$lambda$6 = "任务 " + (VdPoolScreenKt.VdPoolScreen$lambda$0($screens$delegate).size() + 1);
                    }
                    String name = strVdPoolScreen$lambda$6;
                    VdScreen s = $manager.create(name);
                    VdPoolScreenKt.VdPoolScreen$lambda$7($newTaskName$delegate, "");
                    VdPoolScreenKt.VdPoolScreen$lambda$4($focusedId$delegate, Integer.valueOf(s.getDisplayId()));
                    VdPoolScreenKt.VdPoolScreen$lambda$13($message$delegate, "已建屏 displayId=" + s.getDisplayId() + "(" + (s.getBackend() == VdBackend.SHELL ? "可信" : "本进程") + ")");
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    VdPoolScreenKt.VdPoolScreen$lambda$13($message$delegate, it.getMessage());
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$7(MikovaDisplayManager $manager, MutableState $focusedId$delegate, MutableState $message$delegate) {
                $manager.closeAll();
                VdPoolScreenKt.VdPoolScreen$lambda$4($focusedId$delegate, null);
                VdPoolScreenKt.VdPoolScreen$lambda$13($message$delegate, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: VdPoolScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikovaVdController $controller;
            final /* synthetic */ MutableState<Integer> $focusedId$delegate;
            final /* synthetic */ MutableState<String> $launchPackage$delegate;
            final /* synthetic */ MutableState<String> $message$delegate;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ boolean $shellUp;

            AnonymousClass3(MutableState<String> mutableState, CoroutineScope coroutineScope, MikovaVdController mikovaVdController, boolean z, MutableState<Integer> mutableState2, MutableState<String> mutableState3) {
                this.$launchPackage$delegate = mutableState;
                this.$scope = coroutineScope;
                this.$controller = mikovaVdController;
                this.$shellUp = z;
                this.$focusedId$delegate = mutableState2;
                this.$message$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                Function0<ComposeUiNode> function1;
                boolean z;
                Object value$iv;
                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                ComposerKt.sourceInformation($composer, "C155@6568L1856:VdPoolScreen.kt#gjnew5");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1655333107, $changed, -1, "com.openminis.app.mikova.vd.VdPoolScreen.<anonymous>.<anonymous> (VdPoolScreen.kt:155)");
                    }
                    Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM());
                    final MutableState<String> mutableState = this.$launchPackage$delegate;
                    final CoroutineScope coroutineScope = this.$scope;
                    final MikovaVdController mikovaVdController = this.$controller;
                    boolean z2 = this.$shellUp;
                    final MutableState<Integer> mutableState2 = this.$focusedId$delegate;
                    final MutableState<String> mutableState3 = this.$message$delegate;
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
                    ComposerKt.sourceInformationMarkerStart($composer, -141276476, "C158@6716L22,156@6625L198,161@6840L37,162@6894L1516:VdPoolScreen.kt#gjnew5");
                    String strVdPoolScreen$lambda$9 = VdPoolScreenKt.VdPoolScreen$lambda$9(mutableState);
                    $composer.startReplaceGroup(826727836);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    Object value$iv2 = $composer.rememberedValue();
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VdPoolScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$7$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    VdPoolScreenKt.GlassField(strVdPoolScreen$lambda$9, (Function1) value$iv2, "包名,如 com.android.calculator2", $composer, 432);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, 6);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
                    ComposerKt.sourceInformationMarkerStart($composer, -895740398, "C165@7056L803,163@6972L1004,185@8082L196,183@7997L395:VdPoolScreen.kt#gjnew5");
                    $composer.startReplaceGroup(663843880);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(mikovaVdController);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        z = false;
                        value$iv = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$3$lambda$2(coroutineScope, mutableState2, mutableState3, mikovaVdController, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        z = false;
                        value$iv = it$iv;
                    }
                    Function0 function2 = (Function0) value$iv;
                    r9.endReplaceGroup();
                    MibotUiKt.MibotButton("启动", function2, null, (StringsKt.isBlank(VdPoolScreenKt.VdPoolScreen$lambda$9(mutableState)) || VdPoolScreenKt.VdPoolScreen$lambda$3(mutableState2) == null || !z2) ? z : true, false, false, r9, 6, 52);
                    boolean z3 = VdPoolScreenKt.VdPoolScreen$lambda$3(mutableState2) != null ? true : z;
                    $composer.startReplaceGroup(663876105);
                    ComposerKt.sourceInformation($composer, "CC(remember):VdPoolScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(mikovaVdController);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$3$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VdPoolScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$4(coroutineScope, mutableState2, mikovaVdController);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    MibotUiKt.MibotButton("返回键", (Function0) it$iv2, null, z3, true, false, $composer, 24582, 36);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    r7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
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
            public static final Unit invoke$lambda$7$lambda$1$lambda$0(MutableState $launchPackage$delegate, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VdPoolScreenKt.VdPoolScreen$lambda$10($launchPackage$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(CoroutineScope $scope, MutableState $focusedId$delegate, MutableState $message$delegate, MikovaVdController $controller, MutableState $launchPackage$delegate) {
                Integer id = VdPoolScreenKt.VdPoolScreen$lambda$3($focusedId$delegate);
                if (id == null) {
                    VdPoolScreenKt.VdPoolScreen$lambda$13($message$delegate, "先选一块焦点屏");
                } else {
                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1($controller, id, $launchPackage$delegate, $message$delegate, null), 3, null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(CoroutineScope $scope, MutableState $focusedId$delegate, MikovaVdController $controller) {
                Integer numVdPoolScreen$lambda$3 = VdPoolScreenKt.VdPoolScreen$lambda$3($focusedId$delegate);
                if (numVdPoolScreen$lambda$3 != null) {
                    int id = numVdPoolScreen$lambda$3.intValue();
                    BuildersKt__Builders_commonKt.launch$default($scope, null, null, new VdPoolScreenKt$VdPoolScreen$2$3$1$2$2$1$1($controller, id, null), 3, null);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(VdScreen $screen, MutableState $focusedId$delegate) {
            VdPoolScreenKt.VdPoolScreen$lambda$4($focusedId$delegate, Integer.valueOf($screen.getDisplayId()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(MikovaDisplayManager $manager, VdScreen $screen, MutableState $message$delegate) {
            $manager.close($screen.getDisplayId());
            VdPoolScreenKt.VdPoolScreen$lambda$13($message$delegate, "已关闭 d" + $screen.getDisplayId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VdScreenCard(final VdScreen screen, final boolean focused, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(840422757);
        ComposerKt.sourceInformation($composer2, "C(VdScreenCard)P(3!1,2)248@10095L16,252@10242L3090,249@10116L3216:VdPoolScreen.kt#gjnew5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(screen) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(840422757, $dirty2, -1, "com.openminis.app.mikova.vd.VdScreenCard (VdPoolScreen.kt:247)");
            }
            final State frame$delegate = SnapshotStateKt.collectAsState(screen.getFrames(), null, $composer2, 0, 1);
            MibotUiKt.MibotCard(null, function0, PaddingKt.m828PaddingValues0680j_4(MibotSpace.INSTANCE.m9788getMD9Ej5fM()), ComposableLambdaKt.rememberComposableLambda(-1575463006, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt.VdScreenCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotCard, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function2;
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    Function0<ComposeUiNode> function5;
                    Function0<ComposeUiNode> function6;
                    Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                    ComposerKt.sourceInformation($composer3, "C253@10252L3074:VdPoolScreen.kt#gjnew5");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1575463006, $changed2, -1, "com.openminis.app.mikova.vd.VdScreenCard.<anonymous> (VdPoolScreen.kt:253)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        final Function0<Unit> function7 = function1;
                        VdScreen vdScreen = screen;
                        State<Bitmap> state = frame$delegate;
                        boolean z = focused;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                            function2 = constructor;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i2 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 770661446, "C258@10516L7,258@10446L78,255@10338L846,273@11197L35,274@11245L1425,306@12801L51,307@12893L229,303@12703L613:VdPoolScreen.kt#gjnew5");
                        Modifier modifier$iv2 = FrostKt.m11207frostedvM50KUM(SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(56), Dp.m7946constructorimpl(96)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)), FrostLevel.Card, false, 0.0f, null, MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer3, 6), $composer3, 390, 28);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor2;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1458284442, "C:VdPoolScreen.kt#gjnew5");
                        Bitmap bmp = VdPoolScreenKt.VdScreenCard$lambda$17(state);
                        if (bmp != null) {
                            $composer3.startReplaceGroup(1458327345);
                            ComposerKt.sourceInformation($composer3, "263@10682L335");
                            ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), "display " + vdScreen.getDisplayId() + " 预览", AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), bmp.getWidth() / bmp.getHeight(), false, 2, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, $composer3, CpioConstants.C_ISBLK, 232);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1458697671);
                            ComposerKt.sourceInformation($composer3, "270@11123L11,270@11063L89");
                            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getMonitor(), null, Dp.m7946constructorimpl(22), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor3;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1458983988, "C275@11291L469,284@11777L29,288@12011L11,285@11823L235,290@12075L37,291@12129L527:VdPoolScreen.kt#gjnew5");
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv4 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function5 = constructor4;
                            $composer3.createNode(function5);
                        } else {
                            function5 = constructor4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 504464229, "C280@11617L11,276@11417L244:VdPoolScreen.kt#gjnew5");
                        TextKt.m3225Text4IGK_g(vdScreen.getTaskName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        $composer3.startReplaceGroup(-1646286731);
                        ComposerKt.sourceInformation($composer3, "282@11695L47");
                        if (z) {
                            MibotUiKt.StatusChip("焦点", ChipKind.ACCENT, $composer3, 54);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer3, 6);
                        TextKt.m3225Text4IGK_g("displayId " + vdScreen.getDisplayId() + ScheduledTaskDetailModel.CARD_SEPARATOR + vdScreen.getWidth() + "×" + vdScreen.getHeight(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer3, 6);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv5 = Modifier.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv5 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function6 = constructor5;
                            $composer3.createNode(function6);
                        } else {
                            function6 = constructor5;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i10 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 505251195, "C292@12207L226,296@12454L184:VdPoolScreen.kt#gjnew5");
                        MibotUiKt.StatusChip(vdScreen.getBackend() == VdBackend.SHELL ? "可信屏" : "本进程", vdScreen.getBackend() == VdBackend.SHELL ? ChipKind.OK : ChipKind.NEUTRAL, $composer3, 0);
                        MibotUiKt.StatusChip(VdPoolScreenKt.VdScreenCard$lambda$17(state) != null ? "有画面" : "等待画面", VdPoolScreenKt.VdScreenCard$lambda$17(state) != null ? ChipKind.OK : ChipKind.WARN, $composer3, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Modifier modifierM11207frostedvM50KUM = FrostKt.m11207frostedvM50KUM(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, MibotIcon.INSTANCE.m9780getTopButtonD9Ej5fM()), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)), FrostLevel.Card, false, 0.0f, null, 0L, $composer3, 390, 60);
                        Unit unit = Unit.INSTANCE;
                        $composer3.startReplaceGroup(-1637628928);
                        ComposerKt.sourceInformation($composer3, "CC(remember):VdPoolScreen.kt#9igjgp");
                        boolean invalid$iv = $composer3.changed(function7);
                        Object it$iv = $composer3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$VdScreenCard$1$1$3$1

                                /* JADX INFO: renamed from: com.openminis.app.mikova.vd.VdPoolScreenKt$VdScreenCard$1$1$3$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: VdPoolScreen.kt */
                                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.openminis.app.mikova.vd.VdPoolScreenKt$VdScreenCard$1$1$3$1$1", f = "VdPoolScreen.kt", i = {0}, l = {310, 311}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ Function0<Unit> $onClose;
                                    private /* synthetic */ Object L$0;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$onClose = function0;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onClose, continuation);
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
                                                this.$onClose.invoke();
                                                return Unit.INSTANCE;
                                            case 1:
                                                $this$awaitEachGesture = (AwaitPointerEventScope) this.L$0;
                                                ResultKt.throwOnFailure($result);
                                                this.L$0 = null;
                                                this.label = 2;
                                                if (TapGestureDetectorKt.waitForUpOrCancellation$default($this$awaitEachGesture, null, this, 1, null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                this.$onClose.invoke();
                                                return Unit.INSTANCE;
                                            case 2:
                                                ResultKt.throwOnFailure($result);
                                                this.$onClose.invoke();
                                                return Unit.INSTANCE;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                    }
                                }

                                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                                    Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(function7, null), continuation);
                                    return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv6 = SuspendingPointerInputFilterKt.pointerInput(modifierM11207frostedvM50KUM, unit, (PointerInputEventHandler) it$iv);
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv6 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor6);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i12 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1460847212, "C316@13273L11,316@13209L93:VdPoolScreen.kt#gjnew5");
                        MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getX(), null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, 384, 50);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 112) | 3456, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VdPoolScreenKt.VdScreenCard$lambda$18(screen, focused, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap VdScreenCard$lambda$17(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GlassField(final String value, final Function1<? super String, Unit> function1, final String placeholder, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3;
        Composer $composer4 = $composer.startRestartGroup(-428132534);
        ComposerKt.sourceInformation($composer4, "C(GlassField)P(2)333@13688L7,333@13585L111,329@13487L875:VdPoolScreen.kt#gjnew5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(placeholder) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer4.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-428132534, $dirty2, -1, "com.openminis.app.mikova.vd.GlassField (VdPoolScreen.kt:328)");
            }
            $composer2 = $composer4;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(FrostKt.m11207frostedvM50KUM(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(40), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(MibotTokens.INSTANCE.m9809getRowRadiusD9Ej5fM()), FrostLevel.Card, false, 0.0f, null, MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer4, 6), $composer4, 3462, 24), MibotSpace.INSTANCE.m9788getMD9Ej5fM(), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
                $composer2.createNode(constructor);
            } else {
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1535890854, "C345@14187L11,348@14325L11,339@13937L419:VdPoolScreen.kt#gjnew5");
            $composer2.startReplaceGroup(-742281955);
            ComposerKt.sourceInformation($composer2, "337@13889L11,337@13822L96");
            if (StringsKt.isBlank(value)) {
                $composer3 = $composer2;
                TextKt.m3225Text4IGK_g(placeholder, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 0, 131058);
            } else {
                $composer3 = $composer2;
            }
            $composer3.endReplaceGroup();
            Composer $composer5 = $composer3;
            BasicTextFieldKt.BasicTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, MibotType.INSTANCE.m9825getBodyLineXSAIIZE(), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) new SolidColor(MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getPrimary(), null), (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer5, ($dirty2 & 14) | 384 | ($dirty2 & 112), 0, 49112);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer4.skipToGroupEnd();
            $composer2 = $composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.vd.VdPoolScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VdPoolScreenKt.GlassField$lambda$20(value, function1, placeholder, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
