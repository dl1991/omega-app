package com.openminis.app.ui.chat.voice;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import com.openminis.app.speech.VoiceOutputState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechPlayerCapsule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ float $additionalObstructionDp;
    final /* synthetic */ int $bottomObstructionPx;
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ MutableIntState $idleToken$delegate;
    final /* synthetic */ State<String> $modelLabel$delegate;
    final /* synthetic */ State<Boolean> $muted$delegate;
    final /* synthetic */ MutableState<Boolean> $showModelPicker$delegate;
    final /* synthetic */ MutableState<Boolean> $showVolume$delegate;
    final /* synthetic */ State<Float> $speed$delegate;
    final /* synthetic */ State<Boolean> $synthesizing$delegate;
    final /* synthetic */ State<String> $systemVoiceLabel$delegate;
    final /* synthetic */ State<Float> $volume$delegate;

    SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5(int i, float f, MutableState<Boolean> mutableState, MutableIntState mutableIntState, State<Boolean> state, MutableState<Boolean> mutableState2, State<Float> state2, State<Boolean> state3, State<Float> state4, State<String> state5, State<String> state6, MutableState<Boolean> mutableState3) {
        this.$bottomObstructionPx = i;
        this.$additionalObstructionDp = f;
        this.$expanded$delegate = mutableState;
        this.$idleToken$delegate = mutableIntState;
        this.$muted$delegate = state;
        this.$showVolume$delegate = mutableState2;
        this.$volume$delegate = state2;
        this.$synthesizing$delegate = state3;
        this.$speed$delegate = state4;
        this.$modelLabel$delegate = state5;
        this.$systemVoiceLabel$delegate = state6;
        this.$showModelPicker$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) throws Throwable {
        invoke(boxWithConstraintsScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) throws Throwable {
        float other$iv;
        float arg0$iv;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation($composer, "C*235@12255L7,246@12915L123,262@13861L7,263@13890L31,264@13948L34,269@14312L30,307@16611L16,308@16694L239,308@16636L297,321@17186L31,322@17256L29,339@18383L1380,316@16943L5842:SpeechPlayerCapsule.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1819188969, $dirty2, -1, "com.openminis.app.ui.chat.voice.SpeechPlayerCapsule.<anonymous> (SpeechPlayerCapsule.kt:223)");
        }
        $composer.startReplaceGroup(-1555378589);
        ComposerKt.sourceInformation($composer, "227@11770L42,224@11665L162");
        if (SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$10(this.$expanded$delegate)) {
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(-1555374491);
            ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            MutableState<Boolean> mutableState = this.$expanded$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (PointerInputEventHandler) new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$1$1(mutableState);
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default, unit, (PointerInputEventHandler) it$iv), $composer, 0);
        }
        $composer.endReplaceGroup();
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Density $this$invoke_u24lambda_u241 = (Density) objConsume;
        float liftDp = $this$invoke_u24lambda_u241.mo419toDpu2uoSUM(this.$bottomObstructionPx);
        if (this.$bottomObstructionPx > 0) {
            float other$iv2 = Dp.m7946constructorimpl(8);
            other$iv = Dp.m7946constructorimpl(liftDp + other$iv2);
        } else {
            other$iv = Dp.m7946constructorimpl(0);
        }
        float toolbarLift = other$iv;
        if (Dp.m7945compareTo0680j_4(this.$additionalObstructionDp, Dp.m7946constructorimpl(0)) > 0) {
            float arg0$iv2 = this.$additionalObstructionDp;
            float other$iv3 = Dp.m7946constructorimpl(8);
            float arg0$iv3 = Dp.m7946constructorimpl(arg0$iv2 + other$iv3);
            float other$iv4 = Dp.m7946constructorimpl(12);
            arg0$iv = Dp.m7946constructorimpl(arg0$iv3 - other$iv4);
        } else {
            arg0$iv = Dp.m7946constructorimpl(0);
        }
        float fabLift = arg0$iv;
        State<Dp> stateM143animateDpAsStateAjpBEmI = AnimateAsStateKt.m143animateDpAsStateAjpBEmI(((Dp) ComparisonsKt.maxOf(Dp.m7944boximpl(toolbarLift), Dp.m7944boximpl(fabLift), Dp.m7944boximpl(Dp.m7946constructorimpl(0)))).m7960unboximpl(), null, "capsuleLift", null, $composer, 384, 10);
        ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(localDensity2);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Density density = (Density) objConsume2;
        $composer.startReplaceGroup(-1555306662);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
            $composer.updateRememberedValue(objMutableStateOf$default);
            it$iv2 = objMutableStateOf$default;
        }
        final MutableState dragY$delegate = (MutableState) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1555304803);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $composer.updateRememberedValue(objMutableStateOf$default2);
            it$iv3 = objMutableStateOf$default2;
        }
        MutableState isDragging$delegate = (MutableState) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1555293159);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object it$iv4 = $composer.rememberedValue();
        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv4 = value$iv2;
        }
        final MutableState capsuleH$delegate = (MutableState) it$iv4;
        $composer.endReplaceGroup();
        float edgeMarginPx = density.mo422toPx0680j_4(Dp.m7946constructorimpl(16));
        float arg0$iv4 = Dp.m7946constructorimpl(12);
        float other$iv5 = invoke$lambda$2(stateM143animateDpAsStateAjpBEmI);
        float restBottomPx = density.mo422toPx0680j_4(Dp.m7946constructorimpl(arg0$iv4 + other$iv5));
        float maxHPx = density.mo422toPx0680j_4(BoxWithConstraints.mo722getMaxHeightD9Ej5fM());
        State savedOffset$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getDragOffsetDp(), null, $composer, 0, 1);
        Object[] objArr = {invoke$lambda$15(savedOffset$delegate), Integer.valueOf(invoke$lambda$10(capsuleH$delegate)), Float.valueOf(maxHPx), Boolean.valueOf(invoke$lambda$7(isDragging$delegate))};
        $composer.startReplaceGroup(-1555216726);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        boolean invalid$iv = $composer.changed(savedOffset$delegate) | $composer.changed(density) | $composer.changed(maxHPx) | $composer.changed(restBottomPx) | $composer.changed(edgeMarginPx);
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = (Function2) new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1(isDragging$delegate, capsuleH$delegate, savedOffset$delegate, density, maxHPx, restBottomPx, edgeMarginPx, dragY$delegate, null);
            $composer.updateRememberedValue(value$iv3);
            it$iv5 = value$iv3;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer, 0);
        Modifier modifierAlign = BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd());
        float fM7946constructorimpl = Dp.m7946constructorimpl(16);
        float arg0$iv5 = Dp.m7946constructorimpl(12);
        float other$iv6 = invoke$lambda$2(stateM143animateDpAsStateAjpBEmI);
        Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(modifierAlign, 0.0f, 0.0f, fM7946constructorimpl, Dp.m7946constructorimpl(arg0$iv5 + other$iv6), 3, null);
        $composer.startReplaceGroup(-1555201190);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object value$iv4 = $composer.rememberedValue();
        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
            value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$18$lambda$17(dragY$delegate, (Density) obj);
                }
            };
            $composer.updateRememberedValue(value$iv4);
        }
        $composer.endReplaceGroup();
        Modifier modifierOffset = OffsetKt.offset(modifierM839paddingqDBjuR0$default, (Function1) value$iv4);
        $composer.startReplaceGroup(-1555198952);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object it$iv6 = $composer.rememberedValue();
        if (it$iv6 == Composer.INSTANCE.getEmpty()) {
            Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$20$lambda$19(capsuleH$delegate, (LayoutCoordinates) obj);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv6 = value$iv5;
        }
        $composer.endReplaceGroup();
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierOffset, (Function1) it$iv6);
        Boolean boolValueOf = Boolean.valueOf(SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$10(this.$expanded$delegate));
        $composer.startReplaceGroup(-1555161537);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(density) | $composer.changed(maxHPx) | $composer.changed(restBottomPx) | $composer.changed(edgeMarginPx);
        MutableIntState mutableIntState = this.$idleToken$delegate;
        Object it$iv7 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
            Object value$iv6 = (PointerInputEventHandler) new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$5$1(isDragging$delegate, density, mutableIntState, dragY$delegate, maxHPx, restBottomPx, edgeMarginPx, capsuleH$delegate);
            $composer.updateRememberedValue(value$iv6);
            it$iv7 = value$iv6;
        }
        $composer.endReplaceGroup();
        Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierOnGloballyPositioned, boolValueOf, (PointerInputEventHandler) it$iv7);
        MutableState<Boolean> mutableState2 = this.$expanded$delegate;
        State<Boolean> state = this.$muted$delegate;
        MutableState<Boolean> mutableState3 = this.$showVolume$delegate;
        State<Float> state2 = this.$volume$delegate;
        MutableIntState mutableIntState2 = this.$idleToken$delegate;
        State<Boolean> state3 = this.$synthesizing$delegate;
        State<Float> state4 = this.$speed$delegate;
        State<String> state5 = this.$modelLabel$delegate;
        State<String> state6 = this.$systemVoiceLabel$delegate;
        MutableState<Boolean> mutableState4 = this.$showModelPicker$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
        int i = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        int i2 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1599881919, "C369@19879L161,374@20091L2684,367@19789L2986:SpeechPlayerCapsule.kt#ntidds");
        Boolean boolValueOf2 = Boolean.valueOf(SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$10(mutableState2));
        $composer.startReplaceGroup(2129819131);
        ComposerKt.sourceInformation($composer, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
        Object it$iv8 = $composer.rememberedValue();
        if (it$iv8 == Composer.INSTANCE.getEmpty()) {
            Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$24$lambda$23$lambda$22((AnimatedContentTransitionScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv7);
            it$iv8 = value$iv7;
        }
        $composer.endReplaceGroup();
        AnimatedContentKt.AnimatedContent(boolValueOf2, null, (Function1) it$iv8, null, "capsule", null, ComposableLambdaKt.rememberComposableLambda(-1105508818, true, new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$6$2(state, mutableState3, density, state2, mutableIntState2, state3, state4, state5, state6, mutableState4, mutableState2), $composer, 54), $composer, 1597824, 42);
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

    private static final float invoke$lambda$2(State<Dp> state) {
        Object thisObj$iv = state.getValue();
        return ((Dp) thisObj$iv).m7960unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$4(MutableState<Float> mutableState) {
        MutableState<Float> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$5(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$10(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    private static final void invoke$lambda$11(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$clampY(float maxHPx, float restBottomPx, float edgeMarginPx, MutableState<Integer> mutableState, float py) {
        if (invoke$lambda$10(mutableState) <= 0 || maxHPx <= 0.0f) {
            return py;
        }
        float restTop = (maxHPx - restBottomPx) - invoke$lambda$10(mutableState);
        float minY = edgeMarginPx - restTop;
        float maxY = ((maxHPx - edgeMarginPx) - invoke$lambda$10(mutableState)) - restTop;
        if (minY <= maxY) {
            return RangesKt.coerceIn(py, minY, maxY);
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Float, Float> invoke$lambda$15(State<Pair<Float, Float>> state) {
        Object thisObj$iv = state.getValue();
        return (Pair) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset invoke$lambda$18$lambda$17(MutableState $dragY$delegate, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        int y$iv = (int) invoke$lambda$4($dragY$delegate);
        return IntOffset.m8065boximpl(IntOffset.m8068constructorimpl((((long) 0) << 32) | (((long) y$iv) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19(MutableState $capsuleH$delegate, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long arg0$iv = it.mo6629getSizeYbymL2g();
        invoke$lambda$11($capsuleH$delegate, (int) (4294967295L & arg0$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform invoke$lambda$24$lambda$23$lambda$22(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.m89scaleInL8ZKhE$default(null, 0.6f, 0L, 5, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.m91scaleOutL8ZKhE$default(null, 0.6f, 0L, 5, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)));
    }
}
