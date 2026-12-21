package com.openminis.app.ui.chat;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlankTapGeometry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"UsageCapsuleRow", "", "shown", "", "onToggle", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "currentToggle"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BlankTapGeometryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageCapsuleRow$lambda$2(boolean z, Function0 function0, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        UsageCapsuleRow(z, function0, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void UsageCapsuleRow(final boolean shown, final Function0<Unit> onToggle, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(1990046161);
        ComposerKt.sourceInformation($composer2, "C(UsageCapsuleRow)P(3,2,1)135@5880L7,136@5929L193,141@6173L30,144@6341L682,142@6233L790:BlankTapGeometry.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(shown) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onToggle) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1990046161, $dirty2, -1, "com.openminis.app.ui.chat.UsageCapsuleRow (BlankTapGeometry.kt:134)");
            }
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localViewConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final ViewConfiguration base = (ViewConfiguration) objConsume;
            $composer2.startReplaceGroup(-1649248323);
            ComposerKt.sourceInformation($composer2, "CC(remember):BlankTapGeometry.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(base);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new ViewConfiguration() { // from class: com.openminis.app.ui.chat.BlankTapGeometryKt$UsageCapsuleRow$exact$1$1
                    private final long minimumTouchTargetSize = DpSize.INSTANCE.m8054getZeroMYxV2XQ();

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public long getDoubleTapMinTimeMillis() {
                        return base.getDoubleTapMinTimeMillis();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public long getDoubleTapTimeoutMillis() {
                        return base.getDoubleTapTimeoutMillis();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public float getHandwritingGestureLineMargin() {
                        return base.getHandwritingGestureLineMargin();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public float getHandwritingSlop() {
                        return base.getHandwritingSlop();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public long getLongPressTimeoutMillis() {
                        return base.getLongPressTimeoutMillis();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public float getMaximumFlingVelocity() {
                        return base.getMaximumFlingVelocity();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public float getMinimumFlingVelocity() {
                        return base.getMinimumFlingVelocity();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    public float getTouchSlop() {
                        return base.getTouchSlop();
                    }

                    @Override // androidx.compose.ui.platform.ViewConfiguration
                    /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ, reason: from getter */
                    public long getMinimumTouchTargetSize() {
                        return this.minimumTouchTargetSize;
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            BlankTapGeometryKt$UsageCapsuleRow$exact$1$1 exact = (BlankTapGeometryKt$UsageCapsuleRow$exact$1$1) it$iv;
            $composer2.endReplaceGroup();
            final State currentToggle$delegate = SnapshotStateKt.rememberUpdatedState(onToggle, $composer2, ($dirty2 >> 3) & 14);
            final Modifier modifier5 = modifier4;
            Modifier modifier6 = modifier4;
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalViewConfiguration().provides(exact), ComposableLambdaKt.rememberComposableLambda(-1115179759, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.BlankTapGeometryKt.UsageCapsuleRow.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Modifier.Companion companionPointerInput;
                    Function0<ComposeUiNode> function0;
                    ComposerKt.sourceInformation($composer3, "C145@6386L631:BlankTapGeometry.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1115179759, $changed2, -1, "com.openminis.app.ui.chat.UsageCapsuleRow.<anonymous> (BlankTapGeometry.kt:145)");
                        }
                        Modifier modifier7 = modifier5;
                        $composer3.startReplaceGroup(610537597);
                        ComposerKt.sourceInformation($composer3, "148@6526L85");
                        if (shown) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Unit unit = Unit.INSTANCE;
                            $composer3.startReplaceGroup(610540016);
                            ComposerKt.sourceInformation($composer3, "CC(remember):BlankTapGeometry.kt#9igjgp");
                            boolean invalid$iv2 = $composer3.changed(currentToggle$delegate);
                            State<Function0<Unit>> state = currentToggle$delegate;
                            Object it$iv2 = $composer3.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = (PointerInputEventHandler) new BlankTapGeometryKt$UsageCapsuleRow$1$1$1(state);
                                $composer3.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer3.endReplaceGroup();
                            companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) it$iv2);
                        } else {
                            companionPointerInput = Modifier.INSTANCE;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv = modifier7.then(companionPointerInput);
                        ViewConfiguration viewConfiguration = base;
                        Function2<Composer, Integer, Unit> function2 = content;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1686344915, "C157@6850L157:BlankTapGeometry.kt#6dln9g");
                        CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalViewConfiguration().provides(viewConfiguration), function2, $composer3, ProvidedValue.$stable);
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
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.BlankTapGeometryKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BlankTapGeometryKt.UsageCapsuleRow$lambda$2(shown, onToggle, modifier7, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> UsageCapsuleRow$lambda$1(State<? extends Function0<Unit>> state) {
        Object thisObj$iv = state.getValue();
        return (Function0) thisObj$iv;
    }
}
