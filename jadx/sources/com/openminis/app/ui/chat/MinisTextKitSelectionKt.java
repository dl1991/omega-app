package com.openminis.app.ui.chat;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a;\u0010\u0010\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0000¢\u0006\u0002\u0010 \u001a$\u0010!\u001a\u00020\"*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0000\u001a\\\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00152\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020\"\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006/"}, d2 = {"LocalMinisSelectionController", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/SelectionController;", "getLocalMinisSelectionController", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ProvideSelectionController", "", "controller", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/openminis/app/ui/chat/SelectionController;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "RegisterSelectionShard", "shard", "Lcom/openminis/app/ui/chat/TextShard;", "(Lcom/openminis/app/ui/chat/TextShard;Landroidx/compose/runtime/Composer;I)V", "drawSelectionForShard", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shardId", "Lcom/openminis/app/ui/chat/TextShardId;", "result", "Landroidx/compose/ui/text/TextLayoutResult;", "selection", "Lcom/openminis/app/ui/chat/TextSelection;", "color", "Landroidx/compose/ui/graphics/Color;", "drawSelectionForShard-kKL39v8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/openminis/app/ui/chat/TextShardId;Landroidx/compose/ui/text/TextLayoutResult;Lcom/openminis/app/ui/chat/TextSelection;Lcom/openminis/app/ui/chat/SelectionController;J)V", "sameBlockOrder", "", "a", "b", "(Lcom/openminis/app/ui/chat/TextShardId;Lcom/openminis/app/ui/chat/TextShardId;)Ljava/lang/Integer;", "isShardBetween", "", "middle", "buildTextShard", "id", "plainText", "", "layoutResult", "coordinatesProvider", "Landroidx/compose/ui/layout/LayoutCoordinates;", "rawMarkdown", "renderedToRawOffset", "Lkotlin/Function1;", "isAtomicUnit", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class MinisTextKitSelectionKt {
    private static final ProvidableCompositionLocal<SelectionController> LocalMinisSelectionController = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda2
        public final Object invoke() {
            return MinisTextKitSelectionKt.LocalMinisSelectionController$lambda$0();
        }
    }, 1, (Object) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideSelectionController$lambda$1(SelectionController selectionController, Function2 function2, int i, Composer composer, int i2) {
        ProvideSelectionController(selectionController, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RegisterSelectionShard$lambda$2(TextShard textShard, int i, Composer composer, int i2) {
        RegisterSelectionShard(textShard, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RegisterSelectionShard$lambda$3(TextShard textShard, int i, Composer composer, int i2) {
        RegisterSelectionShard(textShard, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RegisterSelectionShard$lambda$7(TextShard textShard, int i, Composer composer, int i2) {
        RegisterSelectionShard(textShard, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionController LocalMinisSelectionController$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<SelectionController> getLocalMinisSelectionController() {
        return LocalMinisSelectionController;
    }

    public static final void ProvideSelectionController(final SelectionController controller, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-2139094113);
        ComposerKt.sourceInformation($composer2, "C(ProvideSelectionController)P(1)1123@52131L25,1123@52055L101:MinisTextKitSelection.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(controller) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2139094113, $dirty, -1, "com.openminis.app.ui.chat.ProvideSelectionController (MinisTextKitSelection.kt:1122)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalMinisSelectionController.provides(controller), ComposableLambdaKt.rememberComposableLambda(1334159455, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt.ProvideSelectionController.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C1124@52141L9:MinisTextKitSelection.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1334159455, $changed2, -1, "com.openminis.app.ui.chat.ProvideSelectionController.<anonymous> (MinisTextKitSelection.kt:1124)");
                    }
                    function2.invoke($composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return MinisTextKitSelectionKt.ProvideSelectionController$lambda$1(controller, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RegisterSelectionShard(final TextShard shard, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(686859175);
        ComposerKt.sourceInformation($composer2, "C(RegisterSelectionShard)1139@52677L7,1141@52775L96,1141@52729L142:MinisTextKitSelection.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(shard) : $composer2.changedInstance(shard) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(686859175, $dirty2, -1, "com.openminis.app.ui.chat.RegisterSelectionShard (MinisTextKitSelection.kt:1138)");
            }
            CompositionLocal this_$iv = LocalMinisSelectionController;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final SelectionController controller = (SelectionController) objConsume;
            if (controller == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitSelectionKt.RegisterSelectionShard$lambda$2(shard, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (shard == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitSelectionKt.RegisterSelectionShard$lambda$3(shard, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            TextShardId id = shard.getId();
            $composer2.startReplaceGroup(1116098311);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitSelection.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(controller) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(shard)));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return MinisTextKitSelectionKt.RegisterSelectionShard$lambda$6$lambda$5(controller, shard, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(controller, id, shard, (Function1) it$iv, $composer2, (TextLayoutResult.$stable << 6) | (($dirty2 << 6) & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return MinisTextKitSelectionKt.RegisterSelectionShard$lambda$7(shard, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RegisterSelectionShard$lambda$6$lambda$5(final SelectionController $controller, final TextShard $shard, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        $controller.register($shard);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$RegisterSelectionShard$lambda$6$lambda$5$$inlined$onDispose$1
            public void dispose() {
                $controller.unregister($shard.getId());
            }
        };
    }

    /* JADX INFO: renamed from: drawSelectionForShard-kKL39v8, reason: not valid java name */
    public static final void m610drawSelectionForShardkKL39v8(DrawScope $this$drawSelectionForShard_u2dkKL39v8, TextShardId shardId, TextLayoutResult result, TextSelection selection, SelectionController controller, long color) {
        Pair<TextPosition, TextPosition> pairOrderedEndpoints;
        int startLine;
        int endLine;
        boolean z;
        float lineRight;
        TextLayoutResult textLayoutResult = result;
        Intrinsics.checkNotNullParameter($this$drawSelectionForShard_u2dkKL39v8, "$this$drawSelectionForShard");
        Intrinsics.checkNotNullParameter(shardId, "shardId");
        Intrinsics.checkNotNullParameter(textLayoutResult, "result");
        Intrinsics.checkNotNullParameter(selection, "selection");
        String laidOutText = result.getLayoutInput().getText().getText();
        int maxOffset = laidOutText.length();
        int lineCount = result.getLineCount();
        if (maxOffset != 0 && lineCount != 0) {
            if (controller == null || (pairOrderedEndpoints = controller.orderedEndpoints(selection)) == null) {
                TextPosition a = selection.getStart();
                TextPosition b = selection.getEnd();
                pairOrderedEndpoints = (!Intrinsics.areEqual(a.getShard(), b.getShard()) || a.getCharOffset() <= b.getCharOffset()) ? TuplesKt.to(a, b) : TuplesKt.to(b, a);
            }
            Pair<TextPosition, TextPosition> pair = pairOrderedEndpoints;
            TextPosition first = (TextPosition) pair.component1();
            TextPosition last = (TextPosition) pair.component2();
            boolean isFirstHere = Intrinsics.areEqual(first.getShard(), shardId);
            boolean isLastHere = Intrinsics.areEqual(last.getShard(), shardId);
            if (!isFirstHere && !isLastHere) {
                if (controller == null) {
                    return;
                }
                boolean between = isShardBetween(controller, first.getShard(), last.getShard(), shardId);
                if (!between) {
                    return;
                }
            }
            boolean z2 = false;
            int from = isFirstHere ? RangesKt.coerceIn(first.getCharOffset(), 0, maxOffset) : 0;
            int to = isLastHere ? RangesKt.coerceIn(last.getCharOffset(), 0, maxOffset) : maxOffset;
            int lo = Math.min(from, to);
            int hi = Math.max(from, to);
            if (hi > lo && (endLine = RangesKt.coerceIn(textLayoutResult.getLineForOffset(RangesKt.coerceAtLeast(hi - 1, 0)), 0, lineCount - 1)) >= (startLine = RangesKt.coerceIn(textLayoutResult.getLineForOffset(lo), 0, lineCount - 1)) && startLine <= endLine) {
                int line = startLine;
                while (true) {
                    int lineStart = line == startLine ? lo : textLayoutResult.getLineStart(line);
                    int lineEndRaw = line == endLine ? hi : TextLayoutResult.getLineEnd$default(textLayoutResult, line, z2, 2, (Object) null);
                    int lineEnd = RangesKt.coerceAtMost(lineEndRaw, maxOffset);
                    if (lineEnd > lineStart) {
                        float right = Float.NEGATIVE_INFINITY;
                        float left = Float.POSITIVE_INFINITY;
                        for (int offset = lineStart; offset < lineEnd; offset++) {
                            Rect box = textLayoutResult.getBoundingBox(offset);
                            if (box.getRight() - box.getLeft() > 0.0f) {
                                if (box.getLeft() < left) {
                                    left = box.getLeft();
                                }
                                if (box.getRight() > right) {
                                    right = box.getRight();
                                }
                            }
                        }
                        if (!(Math.abs(left) <= Float.MAX_VALUE) || right <= left) {
                            z = false;
                        } else {
                            boolean isFinalLineHere = line == endLine && isLastHere;
                            if (!isFinalLineHere) {
                                float lineRight2 = textLayoutResult.getLineRight(line);
                                lineRight = Math.max(right, lineRight2);
                            } else {
                                lineRight = right;
                            }
                            float drawRight = lineRight;
                            float top = textLayoutResult.getLineTop(line);
                            float bottom = textLayoutResult.getLineBottom(line);
                            int lineEndRaw2 = Float.floatToRawIntBits(left);
                            long v1$iv$iv = lineEndRaw2;
                            long v2$iv$iv = Float.floatToRawIntBits(top);
                            long v1$iv$iv2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                            float width$iv = drawRight - left;
                            float height$iv = bottom - top;
                            long v1$iv$iv3 = Float.floatToRawIntBits(width$iv);
                            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
                            z = false;
                            DrawScope.drawRect-n-J9OG0$default($this$drawSelectionForShard_u2dkKL39v8, color, v1$iv$iv2, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, SessionEnteringDots.ENTER_DELAY_MS, (Object) null);
                        }
                    } else {
                        z = z2;
                    }
                    int endLine2 = endLine;
                    int line2 = line;
                    if (line2 == endLine2) {
                        return;
                    }
                    line = line2 + 1;
                    to = to;
                    lo = lo;
                    from = from;
                    z2 = z;
                    endLine = endLine2;
                    maxOffset = maxOffset;
                    laidOutText = laidOutText;
                    hi = hi;
                    startLine = startLine;
                    textLayoutResult = result;
                }
            }
        }
    }

    public static final Integer sameBlockOrder(TextShardId a, TextShardId b) {
        Triple<String, Integer, Integer> tripleSameBlockOrder$parse;
        Triple<String, Integer, Integer> tripleSameBlockOrder$parse2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (Intrinsics.areEqual(a.getMessageId(), b.getMessageId()) && (tripleSameBlockOrder$parse = sameBlockOrder$parse(a)) != null && (tripleSameBlockOrder$parse2 = sameBlockOrder$parse(b)) != null && Intrinsics.areEqual(tripleSameBlockOrder$parse.getFirst(), tripleSameBlockOrder$parse2.getFirst())) {
            return Integer.valueOf(ComparisonsKt.compareValuesBy(tripleSameBlockOrder$parse, tripleSameBlockOrder$parse2, new Function1[]{new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return MinisTextKitSelectionKt.sameBlockOrder$lambda$9((Triple) obj);
                }
            }, new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return MinisTextKitSelectionKt.sameBlockOrder$lambda$10((Triple) obj);
                }
            }}));
        }
        return null;
    }

    private static final Triple<String, Integer, Integer> sameBlockOrder$parse(TextShardId id) {
        String base;
        String s = id.getShardId();
        if (!StringsKt.startsWith$default(s, "mdblock:", false, 2, (Object) null)) {
            return null;
        }
        int hash = StringsKt.lastIndexOf$default(s, '#', 0, false, 6, (Object) null);
        if (hash >= 0) {
            base = s.substring(0, hash);
            Intrinsics.checkNotNullExpressionValue(base, "substring(...)");
        } else {
            base = s;
        }
        int colon = StringsKt.lastIndexOf$default(base, ':', 0, false, 6, (Object) null);
        if (colon <= 7) {
            return null;
        }
        String strSubstring = base.substring(colon + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
        if (intOrNull == null) {
            return null;
        }
        int index = intOrNull.intValue();
        String strSubstring2 = base.substring(0, colon);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new Triple<>(strSubstring2, Integer.valueOf(index), Integer.valueOf(SelectionDocumentOrderKt.shardSubIndex(s)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sameBlockOrder$lambda$10(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getThird();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sameBlockOrder$lambda$9(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getSecond();
    }

    public static final boolean isShardBetween(SelectionController $this$isShardBetween, TextShardId a, TextShardId b, TextShardId middle) {
        Intrinsics.checkNotNullParameter($this$isShardBetween, "<this>");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(middle, "middle");
        Integer numCompareShards$app_githubDebug = $this$isShardBetween.compareShards$app_githubDebug(a, b);
        if (numCompareShards$app_githubDebug == null) {
            return false;
        }
        int ab = numCompareShards$app_githubDebug.intValue();
        Pair pair = ab <= 0 ? TuplesKt.to(a, b) : TuplesKt.to(b, a);
        TextShardId lo = (TextShardId) pair.component1();
        TextShardId hi = (TextShardId) pair.component2();
        Integer numCompareShards$app_githubDebug2 = $this$isShardBetween.compareShards$app_githubDebug(lo, middle);
        if (numCompareShards$app_githubDebug2 == null) {
            return false;
        }
        int loToMiddle = numCompareShards$app_githubDebug2.intValue();
        Integer numCompareShards$app_githubDebug3 = $this$isShardBetween.compareShards$app_githubDebug(middle, hi);
        if (numCompareShards$app_githubDebug3 == null) {
            return false;
        }
        int middleToHi = numCompareShards$app_githubDebug3.intValue();
        return loToMiddle <= 0 && middleToHi <= 0;
    }

    public static final TextShard buildTextShard(TextShardId id, String plainText, TextLayoutResult layoutResult, final Function0<? extends LayoutCoordinates> function0, String rawMarkdown, Function1<? super Integer, Integer> function1, boolean isAtomicUnit) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        Intrinsics.checkNotNullParameter(function0, "coordinatesProvider");
        return new TextShard(id, plainText, layoutResult, new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda0
            public final Object invoke() {
                return MinisTextKitSelectionKt.buildTextShard$lambda$11(function0);
            }
        }, new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitSelectionKt$$ExternalSyntheticLambda1
            public final Object invoke() {
                return MinisTextKitSelectionKt.buildTextShard$lambda$12(function0);
            }
        }, function1, rawMarkdown, isAtomicUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Offset buildTextShard$lambda$11(Function0 $coordinatesProvider) {
        LayoutCoordinates c = (LayoutCoordinates) $coordinatesProvider.invoke();
        return Offset.box-impl((c == null || !c.isAttached()) ? Offset.Companion.getZero-F1C5BW0() : LayoutCoordinatesKt.positionInWindow(c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntSize buildTextShard$lambda$12(Function0 $coordinatesProvider) {
        long j;
        LayoutCoordinates c = (LayoutCoordinates) $coordinatesProvider.invoke();
        if (c != null && c.isAttached()) {
            long arg0$iv = c.getSize-YbymL2g();
            int width$iv = (int) (arg0$iv >> 32);
            long arg0$iv2 = c.getSize-YbymL2g();
            int height$iv = (int) (arg0$iv2 & 4294967295L);
            j = IntSize.constructor-impl((((long) width$iv) << 32) | (((long) height$iv) & 4294967295L));
        } else {
            j = IntSize.Companion.getZero-YbymL2g();
        }
        return IntSize.box-impl(j);
    }
}
