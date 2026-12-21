package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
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
import com.omegabot.ui.OmegaMotionKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatIndicators.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0007\u001a#\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0002\u0010\r\u001a3\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0001¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002"}, d2 = {"BouncingDots", "", "color", "Landroidx/compose/ui/graphics/Color;", "BouncingDots-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "StreamingDotsText", "(Landroidx/compose/runtime/Composer;I)V", "CompactProgressIndicator", "progress", "Lcom/openminis/app/ui/chat/ChatViewModel$CompactProgress;", "onCancel", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/ChatViewModel$CompactProgress;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TypingIndicator", "retryAttempt", "", "retryMax", "onRetryBadgeClick", "(IILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "elapsedSec", "soulMeta", "Lcom/openminis/app/agent/SoulMetadata;"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatIndicatorsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BouncingDots_ek8zF_U$lambda$4(long j, int i, Composer composer, int i2) {
        m124BouncingDotsek8zF_U(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactProgressIndicator$lambda$16(ChatViewModel.CompactProgress compactProgress, Function0 function0, int i, Composer composer, int i2) {
        CompactProgressIndicator(compactProgress, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StreamingDotsText$lambda$9(int i, Composer composer, int i2) {
        StreamingDotsText(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypingIndicator$lambda$24(int i, int i2, Function0 function0, int i3, int i4, Composer composer, int i5) {
        TypingIndicator(i, i2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: BouncingDots-ek8zF_U, reason: not valid java name */
    public static final void m124BouncingDotsek8zF_U(final long color, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1996063928);
        ComposerKt.sourceInformation($composer2, "C(BouncingDots)P(0:c#ui.graphics.Color)55@2622L24,56@2651L459:ChatIndicators.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1996063928, $dirty, -1, "com.openminis.app.ui.chat.BouncingDots (ChatIndicators.kt:50)");
            }
            final State tick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            int $changed$iv = 48;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 491611392, "C:ChatIndicators.kt#6dln9g");
            $composer2.startReplaceGroup(-953972893);
            ComposerKt.sourceInformation($composer2, "*61@2854L173,58@2746L348");
            int i3 = 0;
            while (i3 < 3) {
                final int i4 = i3;
                int $changed$iv2 = $changed$iv;
                int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                int i5 = i2;
                Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4));
                $composer2.startReplaceGroup(-1038911060);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatIndicators.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(tick) | $composer2.changed(i4);
                int $changed3 = $changed2;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return ChatIndicatorsKt.BouncingDots_ek8zF_U$lambda$3$lambda$2$lambda$1$lambda$0(tick, i4, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                BoxKt.Box(BackgroundKt.background-bw27NRU(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) it$iv), color, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                i3++;
                $changed$iv$iv$iv = $changed$iv$iv$iv2;
                $changed$iv = $changed$iv2;
                i2 = i5;
                $changed2 = $changed3;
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
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ChatIndicatorsKt.BouncingDots_ek8zF_U$lambda$4(color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BouncingDots_ek8zF_U$lambda$3$lambda$2$lambda$1$lambda$0(State $tick, int $i, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        float p = DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase(((Number) $tick.getValue()).longValue(), 700, $i * SessionEnteringDots.ENTER_DELAY_MS));
        $this$graphicsLayer.setTranslationY((-$this$graphicsLayer.toPx-0680j_4(Dp.constructor-impl(2))) * p);
        return Unit.INSTANCE;
    }

    public static final void StreamingDotsText(Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1224268643);
        ComposerKt.sourceInformation($composer2, "C(StreamingDotsText)77@3485L24,78@3514L462:ChatIndicators.kt#6dln9g");
        if ($changed == 0 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1224268643, $changed, -1, "com.openminis.app.ui.chat.StreamingDotsText (ChatIndicators.kt:73)");
            }
            final State tick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int $changed2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1359981571, "C:ChatIndicators.kt#6dln9g");
            $composer2.startReplaceGroup(-1203055616);
            ComposerKt.sourceInformation($composer2, "*84@3711L11,85@3784L161,80@3557L403");
            int i3 = 0;
            while (i3 < 3) {
                final int i4 = i3;
                long sp = TextUnitKt.getSp(13);
                FontWeight medium = FontWeight.Companion.getMedium();
                int i5 = i2;
                int $changed3 = $changed2;
                long j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                Modifier modifier = Modifier.Companion;
                $composer2.startReplaceGroup(-64324634);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatIndicators.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(tick) | $composer2.changed(i4);
                MeasurePolicy measurePolicy$iv2 = measurePolicy$iv;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatIndicatorsKt.StreamingDotsText$lambda$8$lambda$7$lambda$6$lambda$5(tick, i4, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(".", GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) it$iv), j, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199686, 0, 131024);
                i3++;
                i2 = i5;
                $changed2 = $changed3;
                measurePolicy$iv = measurePolicy$iv2;
                tick = tick;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ChatIndicatorsKt.StreamingDotsText$lambda$9($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StreamingDotsText$lambda$8$lambda$7$lambda$6$lambda$5(State $tick, int $i, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        float p = DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase(((Number) $tick.getValue()).longValue(), 700, $i * SessionEnteringDots.ENTER_DELAY_MS));
        $this$graphicsLayer.setTranslationY((-$this$graphicsLayer.toPx-0680j_4(Dp.constructor-impl(3))) * p);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x0302  */
    /* JADX WARN: Code duplicated, block: B:64:0x0306  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x052d  */
    public static final void CompactProgressIndicator(final ChatViewModel.CompactProgress progress, final Function0<Unit> function0, Composer $composer, final int $changed) {
        MeasurePolicy measurePolicy$iv;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str;
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(function0, "onCancel");
        Composer $composer2 = $composer.startRestartGroup(-1080335391);
        ComposerKt.sourceInformation($composer2, "C(CompactProgressIndicator)P(1)121@5340L52,122@5434L178,122@5397L215,128@5626L10,129@5666L10,131@5692L2435:ChatIndicators.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(progress) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080335391, $dirty2, -1, "com.openminis.app.ui.chat.CompactProgressIndicator (ChatIndicators.kt:118)");
            }
            long startedAtMs = progress.getStartedAtMs();
            $composer2.startReplaceGroup(6649029);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatIndicators.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(startedAtMs);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState elapsedSec$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            Long lValueOf = Long.valueOf(progress.getStartedAtMs());
            $composer2.startReplaceGroup(6652163);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatIndicators.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(elapsedSec$delegate) | (($dirty2 & 14) == 4);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new ChatIndicatorsKt$CompactProgressIndicator$1$1(progress, elapsedSec$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(lValueOf, (Function2) it$iv2, $composer2, 0);
            long fg = ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU();
            long rule = ChatColorsKt.getChatColors($composer2, 0).getSeparator-0d7_KjU();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                modifier$iv$iv = modifier$iv;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$CompactProgressIndicator_u24lambda_u2415 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -2045163562, "C137@5884L65,138@5958L2089,185@8056L65:ChatIndicators.kt#6dln9g");
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(RowScope.weight$default($this$CompactProgressIndicator_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(1)), rule, (Shape) null, 2, (Object) null), $composer2, 0);
                Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 2, (Object) null);
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv2 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((438 >> 6) & 112) | 6;
                RowScope $this$CompactProgressIndicator_u24lambda_u2415_u24lambda_u2414 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 154355946, "C143@6171L155,148@6339L1286,175@7667L31,178@7820L11,174@7638L399:ChatIndicators.kt#6dln9g");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), fg, Dp.constructor-impl((float) 1.5d), 0L, 0, $composer2, 390, 24);
                if (progress.getDepth() > 0) {
                    $composer2.startReplaceGroup(154531901);
                    ComposerKt.sourceInformation($composer2, "153@6623L221");
                    String strStringResource = StringResources_androidKt.stringResource(R.string.compact_progress_split, new Object[]{Integer.valueOf(CompactProgressIndicator$lambda$11(elapsedSec$delegate)), Integer.valueOf(progress.getCallsIssued()), Integer.valueOf(progress.getCallBudget())}, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource;
                } else {
                    $composer2.startReplaceGroup(154992406);
                    ComposerKt.sourceInformation($composer2, "160@6890L53");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.compact_progress, new Object[]{Integer.valueOf(CompactProgressIndicator$lambda$11(elapsedSec$delegate))}, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource2;
                }
                TextKt.Text--4IGK_g(str, $this$CompactProgressIndicator_u24lambda_u2415_u24lambda_u2414.weight(Modifier.Companion, 1.0f, false), fg, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3120, 120784);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer2, 0), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3072, 122832);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(RowScope.weight$default($this$CompactProgressIndicator_u24lambda_u2415, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(1)), rule, (Shape) null, 2, (Object) null), $composer2, 0);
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
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((390 >> 6) & 112) | 6;
            RowScope $this$CompactProgressIndicator_u24lambda_u2416 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2045163562, "C137@5884L65,138@5958L2089,185@8056L65:ChatIndicators.kt#6dln9g");
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(RowScope.weight$default($this$CompactProgressIndicator_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(1)), rule, (Shape) null, 2, (Object) null), $composer2, 0);
            Modifier modifier$iv$iv3 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 2, (Object) null);
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontal2, centerVertically2, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv3 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((438 >> 6) & 112) | 6;
            RowScope $this$CompactProgressIndicator_u24lambda_u2415_u24lambda_u2415 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 154355946, "C143@6171L155,148@6339L1286,175@7667L31,178@7820L11,174@7638L399:ChatIndicators.kt#6dln9g");
            ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), fg, Dp.constructor-impl((float) 1.5d), 0L, 0, $composer2, 390, 24);
            if (progress.getDepth() > 0) {
                $composer2.startReplaceGroup(154531901);
                ComposerKt.sourceInformation($composer2, "153@6623L221");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.compact_progress_split, new Object[]{Integer.valueOf(CompactProgressIndicator$lambda$11(elapsedSec$delegate)), Integer.valueOf(progress.getCallsIssued()), Integer.valueOf(progress.getCallBudget())}, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource3;
            } else {
                $composer2.startReplaceGroup(154992406);
                ComposerKt.sourceInformation($composer2, "160@6890L53");
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.compact_progress, new Object[]{Integer.valueOf(CompactProgressIndicator$lambda$11(elapsedSec$delegate))}, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource4;
            }
            TextKt.Text--4IGK_g(str, $this$CompactProgressIndicator_u24lambda_u2415_u24lambda_u2415.weight(Modifier.Companion, 1.0f, false), fg, TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3120, 120784);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, $composer2, 0), PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3072, 122832);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(RowScope.weight$default($this$CompactProgressIndicator_u24lambda_u2416, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(1)), rule, (Shape) null, 2, (Object) null), $composer2, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return ChatIndicatorsKt.CompactProgressIndicator$lambda$16(progress, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int CompactProgressIndicator$lambda$11(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactProgressIndicator$lambda$12(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    public static final void TypingIndicator(int retryAttempt, int retryMax, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        int i2;
        int i3;
        Function0<Unit> function1;
        Function0 factory$iv$iv$iv;
        int retryAttempt2;
        int retryMax2;
        int retryMax3;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-1874374080);
        ComposerKt.sourceInformation($composer2, "C(TypingIndicator)P(1,2)205@8837L24,211@9287L16,214@9369L1451:ChatIndicators.kt#6dln9g");
        int $dirty = $changed;
        int i4 = i & 1;
        if (i4 != 0) {
            $dirty |= 6;
            i2 = retryAttempt;
        } else if (($changed & 6) == 0) {
            i2 = retryAttempt;
            $dirty |= $composer2.changed(i2) ? 4 : 2;
        } else {
            i2 = retryAttempt;
        }
        int i5 = i & 2;
        if (i5 != 0) {
            $dirty |= 48;
            i3 = retryMax;
        } else if (($changed & 48) == 0) {
            i3 = retryMax;
            $dirty |= $composer2.changed(i3) ? 32 : 16;
        } else {
            i3 = retryMax;
        }
        int i6 = i & 4;
        if (i6 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            retryAttempt2 = i2;
            retryMax2 = i3;
        } else {
            int retryAttempt3 = i4 != 0 ? 0 : i2;
            int retryMax4 = i5 != 0 ? 0 : i3;
            if (i6 != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1874374080, $dirty2, -1, "com.openminis.app.ui.chat.TypingIndicator (ChatIndicators.kt:202)");
            }
            State tick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
            State soulMeta$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), (CoroutineContext) null, $composer2, 0, 1);
            String string = StringsKt.trim(TypingIndicator$lambda$17(soulMeta$delegate).getName()).toString();
            if (string.length() == 0) {
                string = "Omega";
            }
            String soulName = string;
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, Dp.constructor-impl(8), 5, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getBottom();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            State tick2 = tick;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((390 >> 6) & 112) | 6;
            RowScope $this$TypingIndicator_u24lambda_u2423 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1081235068, "C225@9947L10,224@9913L117,228@10064L56,227@10039L240:ChatIndicators.kt#6dln9g");
            $composer2.startReplaceGroup(589066853);
            ComposerKt.sourceInformation($composer2, "219@9600L178");
            if (retryAttempt3 > 0 && function1 != null) {
                Modifier modifier$iv$iv = $this$TypingIndicator_u24lambda_u2423.align(Modifier.Companion, Alignment.Companion.getCenterVertically());
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1673855704, "C220@9677L87:ChatIndicators.kt#6dln9g");
                RetryBadgeKt.RetryBadge(retryAttempt3, retryMax4, function1, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | ($dirty2 & 896));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
            Brush shimmer = OmegaMotionKt.rememberShimmerBrush-Klgx-Pg(ChatColorsKt.getChatColors($composer2, 0).getTertiaryText-0d7_KjU(), OmegaTokens.INSTANCE.getInk-0d7_KjU(), 260.0f, $composer2, 384, 0);
            int i11 = 15;
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_typing_indicator, new Object[]{soulName}, $composer2, 0), TestTagKt.testTag(Modifier.Companion, "omega_typing"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, new TextStyle(shimmer, 0.0f, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 33554426, (DefaultConstructorMarker) null), $composer2, 48, 0, 65532);
            Iterable dots = CollectionsKt.listOf(new String[]{".", ".", "."});
            $composer2.startReplaceGroup(589094787);
            ComposerKt.sourceInformation($composer2, "*239@10549L10,240@10624L165,235@10411L393");
            Iterable $this$forEachIndexed$iv = dots;
            final int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String dot = (String) item$iv;
                long sp = TextUnitKt.getSp(i11);
                FontWeight bold = FontWeight.Companion.getBold();
                long j = ChatColorsKt.getChatColors($composer2, 0).getTertiaryText-0d7_KjU();
                Modifier modifier = Modifier.Companion;
                Brush shimmer2 = shimmer;
                $composer2.startReplaceGroup(361677033);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatIndicators.kt#9igjgp");
                final State tick3 = tick2;
                boolean invalid$iv = $composer2.changed(tick3) | $composer2.changed(index$iv);
                int retryAttempt4 = retryAttempt3;
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                    retryMax3 = retryMax4;
                } else {
                    retryMax3 = retryMax4;
                    if (value$iv == Composer.Companion.getEmpty()) {
                    }
                    $composer2.endReplaceGroup();
                    TextKt.Text--4IGK_g(dot, GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) value$iv), j, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 131024);
                    tick2 = tick3;
                    index$iv = index$iv2;
                    retryAttempt3 = retryAttempt4;
                    retryMax4 = retryMax3;
                    i11 = 15;
                    shimmer = shimmer2;
                }
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return ChatIndicatorsKt.TypingIndicator$lambda$23$lambda$22$lambda$21$lambda$20(tick3, index$iv, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(dot, GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) value$iv), j, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 131024);
                tick2 = tick3;
                index$iv = index$iv2;
                retryAttempt3 = retryAttempt4;
                retryMax4 = retryMax3;
                i11 = 15;
                shimmer = shimmer2;
            }
            retryAttempt2 = retryAttempt3;
            retryMax2 = retryMax4;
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i12 = retryAttempt2;
            final int i13 = retryMax2;
            final Function0<Unit> function2 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatIndicatorsKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return ChatIndicatorsKt.TypingIndicator$lambda$24(i12, i13, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SoulMetadata TypingIndicator$lambda$17(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypingIndicator$lambda$23$lambda$22$lambda$21$lambda$20(State $tick, int $index, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        float p = DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase(((Number) $tick.getValue()).longValue(), 800, $index * 150));
        $this$graphicsLayer.setTranslationY((-$this$graphicsLayer.toPx-0680j_4(Dp.constructor-impl(6))) * p);
        return Unit.INSTANCE;
    }
}
