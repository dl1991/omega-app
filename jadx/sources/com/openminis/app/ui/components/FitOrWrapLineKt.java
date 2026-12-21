package com.openminis.app.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.share.ChatShareImageStrips;
import com.openminis.app.ui.chat.share.ChatSharePngWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FitOrWrapLine.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0002\b\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\t¢\u0006\u0002\b\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"FitOrWrapLine", "", "modifier", "Landroidx/compose/ui/Modifier;", "spacing", "Landroidx/compose/ui/unit/Dp;", "lineSpacing", "separator", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "lead", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "tags", "FitOrWrapLine-ZUYZQmM", "(Landroidx/compose/ui/Modifier;FFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class FitOrWrapLineKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FitOrWrapLine_ZUYZQmM$lambda$1(Modifier modifier, float f, float f2, Function2 function2, Function3 function3, Function2 function4, int i, int i2, Composer composer, int i3) {
        m142FitOrWrapLineZUYZQmM(modifier, f, f2, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FitOrWrapLine-ZUYZQmM, reason: not valid java name */
    public static final void m142FitOrWrapLineZUYZQmM(Modifier modifier, float spacing, float lineSpacing, Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final float spacing2;
        final float lineSpacing2;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        Modifier modifier3;
        int $dirty;
        float spacing3;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function3, "lead");
        Intrinsics.checkNotNullParameter(function4, "tags");
        Composer $composer2 = $composer.startRestartGroup(-630116571);
        ComposerKt.sourceInformation($composer2, "C(FitOrWrapLine)P(2,4:c#ui.unit.Dp,1:c#ui.unit.Dp,3)45@2034L185,52@2271L23,57@2644L268,68@3031L2272,65@2917L2386:FitOrWrapLine.kt#dpus3e");
        int $dirty2 = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty2 |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            spacing2 = spacing;
        } else if (($changed & 48) == 0) {
            spacing2 = spacing;
            $dirty2 |= $composer2.changed(spacing2) ? 32 : 16;
        } else {
            spacing2 = spacing;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty2 |= 384;
            lineSpacing2 = lineSpacing;
        } else if (($changed & 384) == 0) {
            lineSpacing2 = lineSpacing;
            $dirty2 |= $composer2.changed(lineSpacing2) ? 256 : 128;
        } else {
            lineSpacing2 = lineSpacing;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty2 |= 3072;
            function5 = function2;
        } else if (($changed & 3072) == 0) {
            function5 = function2;
            $dirty2 |= $composer2.changedInstance(function5) ? 2048 : ChatShareImageStrips.STRIP;
        } else {
            function5 = function2;
        }
        if ((i & 16) != 0) {
            $dirty2 |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty2 |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty2 |= $composer2.changedInstance(function4) ? 131072 : ChatSharePngWriter.CHUNK;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            $dirty = $dirty3;
            spacing3 = spacing2;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (i3 != 0) {
                spacing2 = Dp.constructor-impl(4);
            }
            if (i4 != 0) {
                lineSpacing2 = Dp.constructor-impl(2);
            }
            if (i5 != 0) {
                function5 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-630116571, $dirty3, -1, "com.openminis.app.ui.components.FitOrWrapLine (FitOrWrapLine.kt:44)");
            }
            Function2 leadContent = ComposableLambdaKt.rememberComposableLambda(-467774998, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$leadContent$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv2;
                    ComposerKt.sourceInformation($composer3, "C46@2044L169:FitOrWrapLine.kt#dpus3e");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-467774998, $changed2, -1, "com.openminis.app.ui.components.FitOrWrapLine.<anonymous> (FitOrWrapLine.kt:46)");
                        }
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(spacing2);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        Function3<RowScope, Composer, Integer, Unit> function6 = function3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv3;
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
                        int i6 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        function6.invoke(RowScopeInstance.INSTANCE, $composer3, Integer.valueOf(((384 >> 6) & 112) | 6));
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
            }, $composer2, 54);
            Function2 separatorContent = ComposableLambdaKt.rememberComposableLambda(-469747853, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$separatorContent$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C52@2284L8:FitOrWrapLine.kt#dpus3e");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-469747853, $changed2, -1, "com.openminis.app.ui.components.FitOrWrapLine.<anonymous> (FitOrWrapLine.kt:52)");
                    }
                    Function2<Composer, Integer, Unit> function6 = function5;
                    if (function6 != null) {
                        function6.invoke($composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54);
            Function2 tagsContent = ComposableLambdaKt.rememberComposableLambda(-50746355, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$tagsContent$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C62@2885L10,58@2654L252:FitOrWrapLine.kt#dpus3e");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-50746355, $changed2, -1, "com.openminis.app.ui.components.FitOrWrapLine.<anonymous> (FitOrWrapLine.kt:58)");
                        }
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(spacing2);
                        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(lineSpacing2);
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        final Function2<Composer, Integer, Unit> function6 = function4;
                        FlowLayoutKt.FlowRow((Modifier) null, horizontal, vertical, centerVertically, 0, 0, ComposableLambdaKt.rememberComposableLambda(-267862798, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$tagsContent$1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(FlowRowScope $this$FlowRow, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                                ComposerKt.sourceInformation($composer4, "C62@2887L6:FitOrWrapLine.kt#dpus3e");
                                if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-267862798, $changed3, -1, "com.openminis.app.ui.components.FitOrWrapLine.<anonymous>.<anonymous> (FitOrWrapLine.kt:62)");
                                }
                                function6.invoke($composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 1575936, 49);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54);
            List contents$iv = CollectionsKt.listOf(new Function2[]{leadContent, separatorContent, tagsContent});
            $composer2.startReplaceGroup(-1148373698);
            ComposerKt.sourceInformation($composer2, "CC(remember):FitOrWrapLine.kt#9igjgp");
            boolean invalid$iv = (($dirty3 & 112) == 32) | (($dirty3 & 896) == 256);
            FitOrWrapLineKt$FitOrWrapLine$1$1 value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new FitOrWrapLineKt$FitOrWrapLine$1$1(spacing2, lineSpacing2);
                $composer2.updateRememberedValue(value$iv);
            }
            MultiContentMeasurePolicy measurePolicy$iv = (MultiContentMeasurePolicy) value$iv;
            $composer2.endReplaceGroup();
            int $changed$iv = (($dirty3 << 3) & 112) | 6;
            Modifier modifier$iv = modifier4;
            modifier3 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, 1399185516, "CC(Layout)P(!1,2)169@6976L62,166@6862L183:Layout.kt#80mrfh");
            Function2 content$iv$iv = LayoutKt.combineAsVirtualLayouts(contents$iv);
            ComposerKt.sourceInformationMarkerStart($composer2, 292529258, "CC(remember):Layout.kt#9igjgp");
            boolean invalid$iv$iv = ((($changed$iv & 896) ^ 384) > 256 && $composer2.changed(measurePolicy$iv)) || ($changed$iv & 384) == 256;
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = MultiContentMeasurePolicyKt.createMeasurePolicy(measurePolicy$iv);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            MeasurePolicy measurePolicy$iv$iv = (MeasurePolicy) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            int $changed$iv$iv = $changed$iv & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $dirty = $dirty3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            spacing3 = spacing2;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            content$iv$iv.invoke($composer2, Integer.valueOf(($changed$iv$iv$iv >> 6) & 14));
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
            final Modifier modifier5 = modifier3;
            final float f = spacing3;
            final float f2 = lineSpacing2;
            final Function2<? super Composer, ? super Integer, Unit> function6 = function5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return FitOrWrapLineKt.FitOrWrapLine_ZUYZQmM$lambda$1(modifier5, f, f2, function6, function3, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
