package com.openminis.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SwipeRowActions.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\u001aN\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"SwipeRowActions", "", "actions", "", "Lcom/openminis/app/ui/components/SwipeRowAction;", "modifier", "Landroidx/compose/ui/Modifier;", "actionWidth", "Landroidx/compose/ui/unit/Dp;", "rowColor", "Landroidx/compose/ui/graphics/Color;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "SwipeRowActions-_UE9MAk", "(Ljava/util/List;Landroidx/compose/ui/Modifier;FJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "rowHeightPx", ""}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class SwipeRowActionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRowActions__UE9MAk$lambda$1(List list, Modifier modifier, float f, long j, Function2 function2, int i, int i2, Composer composer, int i3) {
        m215SwipeRowActions_UE9MAk(list, modifier, f, j, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRowActions__UE9MAk$lambda$21(List list, Modifier modifier, float f, long j, Function2 function2, int i, int i2, Composer composer, int i3) {
        m215SwipeRowActions_UE9MAk(list, modifier, f, j, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0514  */
    /* JADX WARN: Code duplicated, block: B:149:0x051d  */
    /* JADX WARN: Code duplicated, block: B:152:0x059d  */
    /* JADX WARN: Code duplicated, block: B:155:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x05af  */
    /* JADX WARN: Code duplicated, block: B:168:0x0665  */
    /* JADX WARN: Code duplicated, block: B:178:0x076a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0776  */
    /* JADX WARN: Code duplicated, block: B:182:0x077c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0902  */
    /* JADX WARN: Code duplicated, block: B:202:0x093a  */
    /* JADX WARN: Code duplicated, block: B:205:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:208:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:209:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:220:0x0ad5  */
    /* JADX WARN: Code duplicated, block: B:225:0x08b5 A[EDGE_INSN: B:225:0x08b5->B:192:0x08b5 BREAK  A[LOOP:0: B:166:0x065d->B:191:0x07d9], SYNTHETIC] */
    /* JADX INFO: renamed from: SwipeRowActions-_UE9MAk, reason: not valid java name */
    public static final void m215SwipeRowActions_UE9MAk(final List<SwipeRowAction> list, Modifier modifier, float actionWidth, long rowColor, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        long j;
        int $dirty;
        Modifier modifier3;
        float actionWidth2;
        long rowColor2;
        float actionWidth3;
        Function0 factory$iv$iv$iv;
        Modifier modifier4;
        MeasurePolicy measurePolicy$iv;
        Modifier modifier5;
        int compositeKeyHash$iv$iv;
        Modifier materialized$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int i2;
        int $changed2;
        List<SwipeRowAction> $this$forEach$iv;
        int $i$f$forEach;
        Iterator it;
        Iterable $this$forEach$iv2;
        Object it$iv;
        boolean invalid$iv;
        Object it$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv2;
        Object it$iv3;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Function0 factory$iv$iv$iv8;
        int i3;
        Intrinsics.checkNotNullParameter(list, "actions");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(1371021073);
        ComposerKt.sourceInformation($composer2, "C(SwipeRowActions)P(1,3,0:c#ui.unit.Dp,4:c#ui.graphics.Color)101@4540L7,102@4586L7,103@4610L24,106@4725L264,118@5161L147,118@5126L182,124@5333L33,127@5429L2583:SwipeRowActions.kt#dpus3e");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 4 : 2;
        }
        int i4 = i & 2;
        if (i4 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty2 |= 384;
            f = actionWidth;
        } else if (($changed & 384) == 0) {
            f = actionWidth;
            $dirty2 |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = actionWidth;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                j = rowColor;
                if ($composer2.changed(j)) {
                    i3 = 2048;
                }
                $dirty2 |= i3;
            } else {
                j = rowColor;
            }
            i3 = ChatShareImageStrips.STRIP;
            $dirty2 |= i3;
        } else {
            j = rowColor;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            actionWidth3 = f;
            rowColor2 = j;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "93@4357L11");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier modifier6 = i4 != 0 ? (Modifier) Modifier.Companion : modifier2;
                float actionWidth4 = i5 != 0 ? Dp.constructor-impl(88) : f;
                if ((i & 8) != 0) {
                    $dirty = $dirty2 & (-7169);
                    modifier3 = modifier6;
                    actionWidth2 = actionWidth4;
                    rowColor2 = SectionDesign.INSTANCE.m182cardColorWaAFU9c($composer2, 6);
                } else {
                    $dirty = $dirty2;
                    modifier3 = modifier6;
                    actionWidth2 = actionWidth4;
                    rowColor2 = j;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty2 &= -7169;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                actionWidth2 = f;
                rowColor2 = j;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1371021073, $dirty, -1, "com.openminis.app.ui.components.SwipeRowActions (SwipeRowActions.kt:95)");
            }
            $composer2.startReplaceGroup(242543429);
            ComposerKt.sourceInformation($composer2, "97@4448L38");
            String str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            if (list.isEmpty()) {
                int $changed$iv = ($dirty >> 3) & 14;
                Modifier modifier$iv = modifier3;
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = ($changed$iv << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv9;
                    $composer2.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv9;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i7 = (($changed$iv >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1280250062, "C97@4475L9:SwipeRowActions.kt#dpus3e");
                function2.invoke($composer2, Integer.valueOf(($dirty >> 12) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier7 = modifier3;
                    final float f2 = actionWidth2;
                    final long j2 = rowColor2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$1(list, modifier7, f2, j2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int $dirty3 = $dirty;
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            HapticFeedback haptics = (HapticFeedback) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer2.rememberedValue();
            if (value$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            int other$iv = list.size();
            final float revealPx = density.toPx-0680j_4(Dp.constructor-impl(other$iv * actionWidth2));
            $composer2.startReplaceGroup(242553521);
            ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(revealPx);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv = new AnchoredDraggableState(SwipeAnchor.Resting, AnchoredDraggableKt.DraggableAnchors(new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$4$lambda$3(revealPx, (DraggableAnchorsConfig) obj);
                    }
                }));
                $composer2.updateRememberedValue(value$iv);
                it$iv4 = value$iv;
            }
            final AnchoredDraggableState state = (AnchoredDraggableState) it$iv4;
            $composer2.endReplaceGroup();
            Object settledValue = state.getSettledValue();
            $composer2.startReplaceGroup(242567356);
            ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(state) | $composer2.changedInstance(haptics);
            Object it$iv5 = $composer2.rememberedValue();
            actionWidth3 = actionWidth2;
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new SwipeRowActionsKt$SwipeRowActions$3$1(state, haptics, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv5 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(settledValue, (Function2) it$iv5, $composer2, 0);
            $composer2.startReplaceGroup(242572746);
            ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv3);
                it$iv6 = value$iv3;
            }
            final MutableIntState rowHeightPx$delegate = (MutableIntState) it$iv6;
            $composer2.endReplaceGroup();
            float rowHeight = density.toDp-u2uoSUM(SwipeRowActions__UE9MAk$lambda$7(rowHeightPx$delegate));
            Modifier modifier$iv2 = ClipKt.clipToBounds(modifier3);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            modifier4 = modifier3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i9 = ((0 >> 6) & 112) | 6;
                BoxScope $this$SwipeRowActions__UE9MAk_u24lambda_u2420 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1279028042, "C130@5633L1494,169@7237L27,172@7430L52,166@7137L869:SwipeRowActions.kt#dpus3e");
                Modifier modifierAlign = $this$SwipeRowActions__UE9MAk_u24lambda_u2420.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
                if (SwipeRowActions__UE9MAk$lambda$7(rowHeightPx$delegate) > 0) {
                    modifier5 = SizeKt.height-3ABfNKs(Modifier.Companion, rowHeight);
                } else {
                    modifier5 = Modifier.Companion;
                }
                Modifier modifier$iv3 = modifierAlign.then(modifier5);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                i2 = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                $changed2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 825181924, "C:SwipeRowActions.kt#dpus3e");
                $composer2.startReplaceGroup(-666117641);
                ComposerKt.sourceInformation($composer2, "*142@6148L313,137@5921L1182");
                $this$forEach$iv = list;
                $i$f$forEach = 0;
                it = $this$forEach$iv.iterator();
                while (true) {
                    $this$forEach$iv2 = $this$forEach$iv;
                    if (it.hasNext()) {
                        break;
                    }
                    Object element$iv = it.next();
                    final SwipeRowAction action = (SwipeRowAction) element$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    Modifier materialized$iv$iv4 = materialized$iv$iv;
                    int i11 = i2;
                    Modifier modifier8 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion, actionWidth3), 0.0f, 1, (Object) null), action.m212getContainerColor0d7_KjU(), (Shape) null, 2, (Object) null);
                    $composer2.startReplaceGroup(1048979135);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
                    final CoroutineScope scope2 = scope;
                    invalid$iv2 = $composer2.changedInstance(scope2) | $composer2.changed(state) | $composer2.changed(action);
                    it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$14$lambda$13$lambda$11$lambda$10(scope2, action, state);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        it$iv3 = value$iv4;
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv4 = ClickableKt.clickable-oSLSa3U$default(modifier8, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 15, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                    int $changed3 = $changed2;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv4 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    String str3 = str2;
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.useNode();
                    }
                    String str4 = str;
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i13 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1599561534, "C151@6637L175,158@6923L10,156@6833L252:SwipeRowActions.kt#dpus3e");
                    IconKt.Icon-ww6aTOc(action.getIcon(), action.getLabel(), (Modifier) null, action.m213getContentColor0d7_KjU(), $composer2, 0, 4);
                    TextKt.Text--4IGK_g(action.getLabel(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), action.m213getContentColor0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 48, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $this$forEach$iv = $this$forEach$iv2;
                    materialized$iv$iv = materialized$iv$iv4;
                    $i$f$forEach = $i$f$forEach2;
                    i2 = i11;
                    scope = scope2;
                    $changed2 = $changed3;
                    str2 = str3;
                    str = str4;
                }
                String str5 = str2;
                String str6 = str;
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer2.startReplaceGroup(-1980872637);
                ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$16$lambda$15(rowHeightPx$delegate, (IntSize) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer2.endReplaceGroup();
                Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxWidth$default, (Function1) it$iv);
                $composer2.startReplaceGroup(-1980866436);
                ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
                invalid$iv = $composer2.changed(state);
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$18$lambda$17(state, (Density) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv = AnchoredDraggableKt.anchoredDraggable$default(BackgroundKt.background-bw27NRU$default(OffsetKt.offset(modifierOnSizeChanged, (Function1) it$iv2), rowColor2, (Shape) null, 2, (Object) null), state, Orientation.Horizontal, false, (MutableInteractionSource) null, (OverscrollEffect) null, (FlingBehavior) null, 60, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str6);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i14 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i15 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 827236883, "C183@7987L9:SwipeRowActions.kt#dpus3e");
                function2.invoke($composer2, Integer.valueOf(($dirty3 >> 12) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i16 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i17 = ((0 >> 6) & 112) | 6;
            BoxScope $this$SwipeRowActions__UE9MAk_u24lambda_u2421 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1279028042, "C130@5633L1494,169@7237L27,172@7430L52,166@7137L869:SwipeRowActions.kt#dpus3e");
            Modifier modifierAlign2 = $this$SwipeRowActions__UE9MAk_u24lambda_u2421.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
            if (SwipeRowActions__UE9MAk$lambda$7(rowHeightPx$delegate) > 0) {
                modifier5 = SizeKt.height-3ABfNKs(Modifier.Companion, rowHeight);
            } else {
                modifier5 = Modifier.Companion;
            }
            Modifier modifier$iv5 = modifierAlign2.then(modifier5);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
            i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 825181924, "C:SwipeRowActions.kt#dpus3e");
            $composer2.startReplaceGroup(-666117641);
            ComposerKt.sourceInformation($composer2, "*142@6148L313,137@5921L1182");
            $this$forEach$iv = list;
            $i$f$forEach = 0;
            it = $this$forEach$iv.iterator();
            while (true) {
                $this$forEach$iv2 = $this$forEach$iv;
                if (it.hasNext()) {
                    break;
                    break;
                }
                Object element$iv2 = it.next();
                final SwipeRowAction action2 = (SwipeRowAction) element$iv2;
                int $i$f$forEach3 = $i$f$forEach;
                Modifier materialized$iv$iv7 = materialized$iv$iv;
                int i19 = i2;
                Modifier modifier9 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion, actionWidth3), 0.0f, 1, (Object) null), action2.m212getContainerColor0d7_KjU(), (Shape) null, 2, (Object) null);
                $composer2.startReplaceGroup(1048979135);
                ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
                final CoroutineScope scope3 = scope;
                invalid$iv2 = $composer2.changedInstance(scope3) | $composer2.changed(state) | $composer2.changed(action2);
                it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                }
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$14$lambda$13$lambda$11$lambda$10(scope3, action2, state);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv3 = value$iv7;
                $composer2.endReplaceGroup();
                Modifier modifier$iv6 = ClickableKt.clickable-oSLSa3U$default(modifier9, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 15, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                int $changed4 = $changed2;
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv7 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                String str7 = str2;
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.useNode();
                }
                String str8 = str;
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv7);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i111 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1599561534, "C151@6637L175,158@6923L10,156@6833L252:SwipeRowActions.kt#dpus3e");
                IconKt.Icon-ww6aTOc(action2.getIcon(), action2.getLabel(), (Modifier) null, action2.m213getContentColor0d7_KjU(), $composer2, 0, 4);
                TextKt.Text--4IGK_g(action2.getLabel(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), action2.m213getContentColor0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 48, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $this$forEach$iv = $this$forEach$iv2;
                materialized$iv$iv = materialized$iv$iv7;
                $i$f$forEach = $i$f$forEach3;
                i2 = i19;
                scope = scope3;
                $changed2 = $changed4;
                str2 = str7;
                str = str8;
            }
            String str9 = str2;
            String str10 = str;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(-1980872637);
            ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$16$lambda$15(rowHeightPx$delegate, (IntSize) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
                it$iv = value$iv8;
            }
            $composer2.endReplaceGroup();
            Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(modifierFillMaxWidth$default2, (Function1) it$iv);
            $composer2.startReplaceGroup(-1980866436);
            ComposerKt.sourceInformation($composer2, "CC(remember):SwipeRowActions.kt#9igjgp");
            invalid$iv = $composer2.changed(state);
            it$iv2 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$18$lambda$17(state, (Density) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv2 = value$iv9;
            } else {
                Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$20$lambda$18$lambda$17(state, (Density) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv2 = value$iv10;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv2 = AnchoredDraggableKt.anchoredDraggable$default(BackgroundKt.background-bw27NRU$default(OffsetKt.offset(modifierOnSizeChanged2, (Function1) it$iv2), rowColor2, (Shape) null, 2, (Object) null), state, Orientation.Horizontal, false, (MutableInteractionSource) null, (OverscrollEffect) null, (FlingBehavior) null, 60, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
            int $changed$iv$iv8 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str9);
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str10);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            int i113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 827236883, "C183@7987L9:SwipeRowActions.kt#dpus3e");
            function2.invoke($composer2, Integer.valueOf(($dirty3 >> 12) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier10 = modifier4;
            final float f3 = actionWidth3;
            final long j3 = rowColor2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.components.SwipeRowActionsKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeRowActionsKt.SwipeRowActions__UE9MAk$lambda$21(list, modifier10, f3, j3, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRowActions__UE9MAk$lambda$4$lambda$3(float $revealPx, DraggableAnchorsConfig $this$DraggableAnchors) {
        Intrinsics.checkNotNullParameter($this$DraggableAnchors, "$this$DraggableAnchors");
        $this$DraggableAnchors.at(SwipeAnchor.Resting, 0.0f);
        $this$DraggableAnchors.at(SwipeAnchor.Revealed, -$revealPx);
        return Unit.INSTANCE;
    }

    private static final int SwipeRowActions__UE9MAk$lambda$7(MutableIntState $rowHeightPx$delegate) {
        IntState $this$getValue$iv = (IntState) $rowHeightPx$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRowActions__UE9MAk$lambda$20$lambda$14$lambda$13$lambda$11$lambda$10(CoroutineScope $scope, SwipeRowAction $action, AnchoredDraggableState $state) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new SwipeRowActionsKt$SwipeRowActions$4$1$1$1$1$1($state, null), 3, (Object) null);
        $action.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRowActions__UE9MAk$lambda$20$lambda$16$lambda$15(MutableIntState $rowHeightPx$delegate, IntSize it) {
        long arg0$iv = it.unbox-impl();
        $rowHeightPx$delegate.setIntValue((int) (4294967295L & arg0$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset SwipeRowActions__UE9MAk$lambda$20$lambda$18$lambda$17(AnchoredDraggableState $state, Density $this$offset) {
        Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
        int x$iv = MathKt.roundToInt($state.requireOffset());
        return IntOffset.box-impl(IntOffset.constructor-impl((((long) x$iv) << 32) | (((long) 0) & 4294967295L)));
    }
}
