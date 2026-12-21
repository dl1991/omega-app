package com.openminis.app.ui.chat;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.util.ExpandToggleClickableKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolGroupRow.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\f\u0010\r\"\u0016\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011\"\u0016\u0010\u0013\u001a\u00020\u000fX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011\"\u0010\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0016"}, d2 = {"ToolGroupRow", "", "item", "Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolGroup;", "onToggle", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/FlatChatItem$AssistantToolGroup;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FoldChevron", "angle", "", "color", "Landroidx/compose/ui/graphics/Color;", "FoldChevron-RPmYEkk", "(FJLandroidx/compose/runtime/Composer;I)V", "FoldChevronWidth", "Landroidx/compose/ui/unit/Dp;", "getFoldChevronWidth", "()F", "F", "FoldChevronHeight", "getFoldChevronHeight", "FoldChevronStroke", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ToolGroupRowKt {
    private static final float FoldChevronWidth = Dp.constructor-impl((float) 5.5d);
    private static final float FoldChevronHeight = Dp.constructor-impl(10);
    private static final float FoldChevronStroke = Dp.constructor-impl((float) 1.6d);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FoldChevron_RPmYEkk$lambda$16(float f, long j, int i, Composer composer, int i2) {
        m786FoldChevronRPmYEkk(f, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolGroupRow$lambda$10(FlatChatItem.AssistantToolGroup assistantToolGroup, Function0 function0, int i, Composer composer, int i2) {
        ToolGroupRow(assistantToolGroup, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:84:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:92:0x0404  */
    /* JADX WARN: Code duplicated, block: B:95:0x0483  */
    /* JADX WARN: Code duplicated, block: B:98:0x048f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0495  */
    public static final void ToolGroupRow(final FlatChatItem.AssistantToolGroup item, final Function0<Unit> function0, Composer $composer, final int $changed) {
        String toolDuration;
        String failed;
        String cancelled;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Alignment.Vertical verticalAlignment$iv;
        boolean z;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(function0, "onToggle");
        Composer $composer2 = $composer.startRestartGroup(-797162491);
        ComposerKt.sourceInformation($composer2, "C(ToolGroupRow)41@1901L62,43@2021L61,44@2103L67,46@2248L103,53@2575L79,69@3130L1320:ToolGroupRow.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-797162491, $dirty2, -1, "com.openminis.app.ui.chat.ToolGroupRow (ToolGroupRow.kt:39)");
            }
            StringResources_androidKt.stringResource(R.string.tool_fold_ran_n_tools, new Object[]{Integer.valueOf(item.getToolCount())}, $composer2, 0);
            String title = item.getToolCount() + " 个步骤";
            String failed2 = StringResources_androidKt.stringResource(R.string.tool_fold_n_failed, new Object[]{Integer.valueOf(item.getFailedCount())}, $composer2, 0);
            String cancelled2 = StringResources_androidKt.stringResource(R.string.tool_fold_n_cancelled, new Object[]{Integer.valueOf(item.getCancelledCount())}, $composer2, 0);
            Long durationMs = item.getDurationMs();
            if (durationMs != null) {
                long p0 = durationMs.longValue();
                toolDuration = ChatToolFormattingKt.formatToolDuration(p0);
            } else {
                toolDuration = null;
            }
            String duration = toolDuration;
            final String hint = StringResources_androidKt.stringResource(item.getExpanded() ? R.string.tool_fold_collapse_hint : R.string.tool_fold_expand_hint, $composer2, 0);
            List $this$ToolGroupRow_u24lambda_u241 = CollectionsKt.createListBuilder();
            $this$ToolGroupRow_u24lambda_u241.add(title);
            if (duration != null) {
                Boolean.valueOf($this$ToolGroupRow_u24lambda_u241.add(duration));
            }
            if (item.getFailedCount() > 0) {
                $this$ToolGroupRow_u24lambda_u241.add(failed2);
            }
            if (item.getCancelledCount() > 0) {
                $this$ToolGroupRow_u24lambda_u241.add(cancelled2);
            }
            final String spoken = CollectionsKt.joinToString$default(CollectionsKt.build($this$ToolGroupRow_u24lambda_u241), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            State chevronAngle = AnimateAsStateKt.animateFloatAsState(item.getExpanded() ? 90.0f : 0.0f, (AnimationSpec) null, 0.0f, "toolGroupChevron", (Function1) null, $composer2, 3072, 22);
            AnnotatedString.Builder $this$ToolGroupRow_u24lambda_u244 = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
            $this$ToolGroupRow_u24lambda_u244.append(title);
            if (duration != null) {
                $this$ToolGroupRow_u24lambda_u244.append(" · ");
                SpanStyle style$iv = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65471, (DefaultConstructorMarker) null);
                int index$iv = $this$ToolGroupRow_u24lambda_u244.pushStyle(style$iv);
                try {
                    $this$ToolGroupRow_u24lambda_u244.append(duration);
                    Unit unit = Unit.INSTANCE;
                    $this$ToolGroupRow_u24lambda_u244.pop(index$iv);
                } catch (Throwable th) {
                    $this$ToolGroupRow_u24lambda_u244.pop(index$iv);
                    throw th;
                }
            }
            if (item.getFailedCount() > 0) {
                $this$ToolGroupRow_u24lambda_u244.append(" · ");
                SpanStyle style$iv2 = new SpanStyle(ChatScreenKt.getToolErrorColor(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null);
                int index$iv2 = $this$ToolGroupRow_u24lambda_u244.pushStyle(style$iv2);
                failed = failed2;
                try {
                    $this$ToolGroupRow_u24lambda_u244.append(failed);
                    Unit unit2 = Unit.INSTANCE;
                    $this$ToolGroupRow_u24lambda_u244.pop(index$iv2);
                } catch (Throwable th2) {
                    $this$ToolGroupRow_u24lambda_u244.pop(index$iv2);
                    throw th2;
                }
            } else {
                failed = failed2;
            }
            int $i$f$buildAnnotatedString = item.getCancelledCount();
            if ($i$f$buildAnnotatedString <= 0) {
                cancelled = cancelled2;
            } else {
                $this$ToolGroupRow_u24lambda_u244.append(" · ");
                cancelled = cancelled2;
                $this$ToolGroupRow_u24lambda_u244.append(cancelled);
            }
            AnnotatedString text = $this$ToolGroupRow_u24lambda_u244.toAnnotatedString();
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                verticalAlignment$iv = verticalAlignment$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                verticalAlignment$iv = verticalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1884610415, "C81@3856L213,70@3180L1264:ToolGroupRow.kt#6dln9g");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Modifier modifier = PaddingKt.padding-qDBjuR0$default(ExpandToggleClickableKt.m965expandToggleClickableUMe6uN4(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), (10 & 1) != 0 ? null : null, (10 & 2) != 0 ? null : null, (10 & 4) != 0 ? (Shape) RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)) : null, (10 & 8) != 0 ? null : null, function0), Dp.constructor-impl(0), 0.0f, Dp.constructor-impl(8), 0.0f, 10, (Object) null);
                $composer2.startReplaceGroup(-216280199);
                ComposerKt.sourceInformation($composer2, "CC(remember):ToolGroupRow.kt#9igjgp");
                boolean zChanged = $composer2.changed(spoken) | $composer2.changed(hint);
                if (($dirty2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv = zChanged | z;
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return ToolGroupRowKt.ToolGroupRow$lambda$9$lambda$7$lambda$6(spoken, hint, function0, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv = SemanticsModifierKt.clearAndSetSemantics(modifier, (Function1) it$iv);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i4 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1809949459, "C88@4143L10,88@4095L73,89@4181L28,93@4315L10,90@4222L212:ToolGroupRow.kt#6dln9g");
                m786FoldChevronRPmYEkk(((Number) chevronAngle.getValue()).floatValue(), ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU(), $composer2, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(5)), $composer2, 6);
                TextKt.Text-IbK3jfQ(text, (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Map) null, (Function1) null, (TextStyle) null, $composer2, 3072, 3120, 251890);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            int i6 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1884610415, "C81@3856L213,70@3180L1264:ToolGroupRow.kt#6dln9g");
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(ExpandToggleClickableKt.m965expandToggleClickableUMe6uN4(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), (10 & 1) != 0 ? null : null, (10 & 2) != 0 ? null : null, (10 & 4) != 0 ? (Shape) RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)) : null, (10 & 8) != 0 ? null : null, function0), Dp.constructor-impl(0), 0.0f, Dp.constructor-impl(8), 0.0f, 10, (Object) null);
            $composer2.startReplaceGroup(-216280199);
            ComposerKt.sourceInformation($composer2, "CC(remember):ToolGroupRow.kt#9igjgp");
            boolean zChanged2 = $composer2.changed(spoken) | $composer2.changed(hint);
            if (($dirty2 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv = zChanged2 | z;
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return ToolGroupRowKt.ToolGroupRow$lambda$9$lambda$7$lambda$6(spoken, hint, function0, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            } else {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return ToolGroupRowKt.ToolGroupRow$lambda$9$lambda$7$lambda$6(spoken, hint, function0, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv2 = SemanticsModifierKt.clearAndSetSemantics(modifier2, (Function1) it$iv);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, centerVertically2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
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
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            int i8 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1809949459, "C88@4143L10,88@4095L73,89@4181L28,93@4315L10,90@4222L212:ToolGroupRow.kt#6dln9g");
            m786FoldChevronRPmYEkk(((Number) chevronAngle.getValue()).floatValue(), ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU(), $composer2, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(5)), $composer2, 6);
            TextKt.Text-IbK3jfQ(text, (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Map) null, (Function1) null, (TextStyle) null, $composer2, 3072, 3120, 251890);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ToolGroupRowKt.ToolGroupRow$lambda$10(item, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolGroupRow$lambda$9$lambda$7$lambda$6(String $spoken, String $hint, final Function0 $onToggle, SemanticsPropertyReceiver $this$clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter($this$clearAndSetSemantics, "$this$clearAndSetSemantics");
        SemanticsPropertiesKt.setContentDescription($this$clearAndSetSemantics, $spoken);
        SemanticsPropertiesKt.setStateDescription($this$clearAndSetSemantics, $hint);
        SemanticsPropertiesKt.setRole-kuIjeqM($this$clearAndSetSemantics, Role.Companion.getButton-o7Vup1c());
        SemanticsPropertiesKt.onClick($this$clearAndSetSemantics, $hint, new Function0() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda3
            public final Object invoke() {
                return Boolean.valueOf(ToolGroupRowKt.ToolGroupRow$lambda$9$lambda$7$lambda$6$lambda$5($onToggle));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ToolGroupRow$lambda$9$lambda$7$lambda$6$lambda$5(Function0 $onToggle) {
        $onToggle.invoke();
        return true;
    }

    /* JADX INFO: renamed from: FoldChevron-RPmYEkk, reason: not valid java name */
    private static final void m786FoldChevronRPmYEkk(final float angle, final long color, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1414471232);
        ComposerKt.sourceInformation($composer2, "C(FoldChevron)P(!,1:c#ui.graphics.Color)114@5145L21,115@5174L760,111@5010L924:ToolGroupRow.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(angle) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1414471232, $dirty, -1, "com.openminis.app.ui.chat.FoldChevron (ToolGroupRow.kt:110)");
            }
            Modifier modifier = SizeKt.size-VpY3zN4(Modifier.Companion, FoldChevronWidth, FoldChevronHeight);
            $composer2.startReplaceGroup(870336285);
            ComposerKt.sourceInformation($composer2, "CC(remember):ToolGroupRow.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ToolGroupRowKt.FoldChevron_RPmYEkk$lambda$12$lambda$11(angle, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) it$iv);
            $composer2.startReplaceGroup(870337952);
            ComposerKt.sourceInformation($composer2, "CC(remember):ToolGroupRow.kt#9igjgp");
            boolean invalid$iv2 = ($dirty & 112) == 32;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return ToolGroupRowKt.FoldChevron_RPmYEkk$lambda$15$lambda$14(color, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierGraphicsLayer, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ToolGroupRowKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ToolGroupRowKt.FoldChevron_RPmYEkk$lambda$16(angle, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FoldChevron_RPmYEkk$lambda$12$lambda$11(float $angle, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setRotationZ($angle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FoldChevron_RPmYEkk$lambda$15$lambda$14(long $color, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float stroke = $this$Canvas.toPx-0680j_4(FoldChevronStroke);
        float inset = stroke / 2.0f;
        Path $this$FoldChevron_RPmYEkk_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413 = AndroidPath_androidKt.Path();
        $this$FoldChevron_RPmYEkk_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413.moveTo(inset, inset);
        long arg0$iv = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv) - inset;
        long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        $this$FoldChevron_RPmYEkk_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413.lineTo(fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2) / 2.0f);
        long arg0$iv3 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
        $this$FoldChevron_RPmYEkk_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413.lineTo(inset, Float.intBitsToFloat(bits$iv$iv$iv3) - inset);
        DrawScope.drawPath-LG529CI$default($this$Canvas, $this$FoldChevron_RPmYEkk_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413, $color, 0.0f, new Stroke(stroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        return Unit.INSTANCE;
    }

    public static final float getFoldChevronWidth() {
        return FoldChevronWidth;
    }

    public static final float getFoldChevronHeight() {
        return FoldChevronHeight;
    }
}
