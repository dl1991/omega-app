package com.openminis.app.ui.chat.share;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import coil.Coil;
import coil.ImageLoader;
import coil.compose.ImageLoaderProvidableCompositionLocal;
import coil.compose.LocalImageLoaderKt;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.MinisTextKitSelectionKt;
import com.openminis.app.ui.theme.ThemeKt;
import java.text.BreakIterator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t\u001a\u0089\u0001\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000f2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f0\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00052\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0018\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"H\u0000\u001a\f\u0010#\u001a\u00020$*\u00020$H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"LOG", "", "ChatExportSurface", "", "dark", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ChatExportGroupView", "cells", "", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "chunks", "Lcom/openminis/app/ui/chat/share/ChatShareTableChunk;", "rowWidthDp", "", "canvasWidthDp", "pageColor", "Landroidx/compose/ui/graphics/Color;", "sink", "Lcom/openminis/app/ui/chat/share/ChatExportBreakSink;", "afterUserRow", "usageRows", "", "ChatExportGroupView-Ccamzx0", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;FFJLcom/openminis/app/ui/chat/share/ChatExportBreakSink;ZLjava/util/Set;Landroidx/compose/runtime/Composer;II)V", "takeGraphemes", "text", "max", "", "limitedParallelismCompat", "Lkotlinx/coroutines/CoroutineDispatcher;", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatExportRendererKt {
    private static final String LOG = "ChatExport";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatExportGroupView_Ccamzx0$lambda$6(List list, Map map, Map map2, float f, float f2, long j, ChatExportBreakSink chatExportBreakSink, boolean z, Set set, int i, int i2, Composer composer, int i3) {
        m80ChatExportGroupViewCcamzx0(list, map, map2, f, f2, j, chatExportBreakSink, z, set, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatExportSurface$lambda$0(boolean z, Function2 function2, int i, Composer composer, int i2) {
        ChatExportSurface(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ChatExportSurface(final boolean dark, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-1417004850);
        ComposerKt.sourceInformation($composer2, "C(ChatExportSurface)P(1)237@10138L366,237@10104L400:ChatExportRenderer.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(dark) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1417004850, $dirty, -1, "com.openminis.app.ui.chat.share.ChatExportSurface (ChatExportRenderer.kt:236)");
            }
            ThemeKt.MinisAppearance(dark, ComposableLambdaKt.rememberComposableLambda(-79298110, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatExportRendererKt.ChatExportSurface.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C238@10175L7,239@10204L83,241@10329L169:ChatExportRenderer.kt#nvadn7");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-79298110, $changed2, -1, "com.openminis.app.ui.chat.share.ChatExportSurface.<anonymous> (ChatExportRenderer.kt:238)");
                    }
                    CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer3.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Context context = (Context) objConsume;
                    $composer3.startReplaceGroup(-1076614830);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatExportRenderer.kt#9igjgp");
                    boolean invalid$iv = $composer3.changed(context);
                    Object it$iv = $composer3.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = Coil.imageLoader(context).newBuilder().allowHardware(false).build();
                        $composer3.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    ImageLoader loader = (ImageLoader) it$iv;
                    $composer3.endReplaceGroup();
                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ImageLoaderProvidableCompositionLocal.provides-impl(LocalImageLoaderKt.getLocalImageLoader(), loader), MinisTextKitSelectionKt.getLocalMinisSelectionController().provides((Object) null)}, function2, $composer3, ProvidedValue.$stable);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ($dirty & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatExportRendererKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ChatExportRendererKt.ChatExportSurface$lambda$0(dark, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: ChatExportGroupView-Ccamzx0, reason: not valid java name */
    public static final void m80ChatExportGroupViewCcamzx0(final List<ChatShareCell> list, final Map<String, ChatMessage> map, final Map<String, ? extends List<ChatShareTableChunk>> map2, final float rowWidthDp, final float canvasWidthDp, final long pageColor, ChatExportBreakSink sink, boolean afterUserRow, Set<String> set, Composer $composer, final int $changed, final int i) {
        Function0 factory$iv$iv$iv;
        Set<String> set2;
        ChatExportBreakSink sink2;
        boolean afterUserRow2;
        int $changed$iv;
        int i2;
        int $changed2;
        ChatExportBreakSink sink3;
        Function0 factory$iv$iv$iv2;
        List<ChatShareCell> list2 = list;
        Map<String, ChatMessage> map3 = map;
        Intrinsics.checkNotNullParameter(list2, "cells");
        Intrinsics.checkNotNullParameter(map3, "messages");
        Intrinsics.checkNotNullParameter(map2, "chunks");
        Composer $composer2 = $composer.startRestartGroup(147579643);
        ComposerKt.sourceInformation($composer2, "C(ChatExportGroupView)P(2,4,3,6,1,5:c#ui.graphics.Color,7)272@11567L2219:ChatExportRenderer.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list2) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(map3) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(map2) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(rowWidthDp) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(canvasWidthDp) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(pageColor) ? 131072 : ChatSharePngWriter.CHUNK;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(sink) ? 1048576 : 524288;
        }
        int i4 = i & 128;
        if (i4 != 0) {
            $dirty |= 12582912;
        } else if ((12582912 & $changed) == 0) {
            $dirty |= $composer2.changed(afterUserRow) ? 8388608 : 4194304;
        }
        int i5 = i & 256;
        if (i5 != 0) {
            $dirty |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(set) ? 67108864 : 33554432;
        }
        if (($dirty & 38347923) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            sink2 = sink;
            afterUserRow2 = afterUserRow;
            set2 = set;
        } else {
            final ChatExportBreakSink sink4 = i3 != 0 ? null : sink;
            boolean afterUserRow3 = i4 != 0 ? false : afterUserRow;
            Set<String> setEmptySet = i5 != 0 ? SetsKt.emptySet() : set;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(147579643, $dirty, -1, "com.openminis.app.ui.chat.share.ChatExportGroupView (ChatExportRenderer.kt:269)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            float $this$dp$iv = Dp.constructor-impl(2.0f);
            Arrangement.Vertical vertical = arrangement.spacedBy-0680j_4($this$dp$iv);
            Modifier modifier = Modifier.Companion;
            float $this$dp$iv2 = Dp.constructor-impl(canvasWidthDp);
            Modifier modifier$iv$iv = BackgroundKt.background-bw27NRU$default(SizeKt.width-3ABfNKs(modifier, $this$dp$iv2), pageColor, (Shape) null, 2, (Object) null);
            int $changed$iv2 = 48;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(vertical, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            int i7 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int $changed3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1051113212, "C:ChatExportRenderer.kt#nvadn7");
            $composer2.startReplaceGroup(1419380385);
            ComposerKt.sourceInformation($composer2, "");
            List<ChatShareCell> $this$forEachIndexed$iv = list2;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                ChatShareCell cell = (ChatShareCell) item$iv;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                ChatMessage message = map3.get(cell.getMessageId());
                if (message == null) {
                    setEmptySet = setEmptySet;
                    sink3 = sink4;
                    $changed$iv = $changed$iv2;
                    i2 = i7;
                    $changed2 = $changed3;
                } else {
                    $changed$iv = $changed$iv2;
                    i2 = i7;
                    final int $changed$iv3 = index$iv;
                    ChatShareCell above = (ChatShareCell) CollectionsKt.getOrNull(list2, $changed$iv3 - 1);
                    $changed2 = $changed3;
                    $composer2.startReplaceGroup(1419388203);
                    ComposerKt.sourceInformation($composer2, "282@12162L29");
                    if (above != null && !Intrinsics.areEqual(above.getMessageId(), cell.getMessageId()) && setEmptySet.contains(above.getMessageId())) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0)), $composer2, 6);
                    }
                    $composer2.endReplaceGroup();
                    final boolean solid = (cell.getKind() == ChatShareCell.Kind.TEXT || ChatShareContent.INSTANCE.spacingEdge(cell, message) == ChatShareSpacing.Edge.BUBBLE) ? false : true;
                    $composer2.startReplaceGroup(1419406596);
                    ComposerKt.sourceInformation($composer2, "289@12689L208");
                    Modifier modifierOnGloballyPositioned = Modifier.Companion;
                    if (sink4 != null) {
                        $composer2.startReplaceGroup(-2114976379);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ChatExportRenderer.kt#9igjgp");
                        boolean invalid$iv = $composer2.changedInstance(sink4) | $composer2.changed($changed$iv3) | $composer2.changed(solid);
                        Object value$iv = $composer2.rememberedValue();
                        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatExportRendererKt$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return ChatExportRendererKt.ChatExportGroupView_Ccamzx0$lambda$5$lambda$4$lambda$2$lambda$1(sink4, $changed$iv3, solid, (LayoutCoordinates) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                        }
                        $composer2.endReplaceGroup();
                        modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierOnGloballyPositioned, (Function1) value$iv);
                    }
                    $composer2.endReplaceGroup();
                    Modifier edge = modifierOnGloballyPositioned;
                    boolean keepsReadingWidth = cell.getKind() == ChatShareCell.Kind.USER || cell.getKind() == ChatShareCell.Kind.CALLBACK;
                    float width = keepsReadingWidth ? rowWidthDp : canvasWidthDp;
                    sink3 = sink4;
                    if (cell.getKind() == ChatShareCell.Kind.USER) {
                        $composer2.startReplaceGroup(-1139135486);
                        ComposerKt.sourceInformation($composer2, "299@13331L299");
                        float $this$dp$iv3 = Dp.constructor-impl(canvasWidthDp);
                        Modifier modifier$iv = SizeKt.width-3ABfNKs(edge, $this$dp$iv3);
                        Alignment contentAlignment$iv = Alignment.Companion.getTopEnd();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
                        int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i9 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1581004670, "C300@13435L177:ChatExportRenderer.kt#nvadn7");
                        float $this$dp$iv4 = width;
                        ChatShareContentKt.ChatShareCellContent(cell, message, SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl($this$dp$iv4)), null, $changed$iv3 == 0 && afterUserRow3, $composer2, 0, 8);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1138807723);
                        ComposerKt.sourceInformation($composer2, "306@13668L88");
                        float $this$dp$iv5 = width;
                        ChatShareContentKt.ChatShareCellContent(cell, message, SizeKt.width-3ABfNKs(edge, Dp.constructor-impl($this$dp$iv5)), map2.get(cell.getId()), false, $composer2, 0, 16);
                        $composer2.endReplaceGroup();
                    }
                }
                list2 = list;
                map3 = map;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $changed$iv2 = $changed$iv;
                i7 = i2;
                $changed3 = $changed2;
                setEmptySet = setEmptySet;
                sink4 = sink3;
            }
            set2 = setEmptySet;
            sink2 = sink4;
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
            afterUserRow2 = afterUserRow3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final ChatExportBreakSink chatExportBreakSink = sink2;
            final boolean z = afterUserRow2;
            final Set<String> set3 = set2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatExportRendererKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatExportRendererKt.ChatExportGroupView_Ccamzx0$lambda$6(list, map, map2, rowWidthDp, canvasWidthDp, pageColor, chatExportBreakSink, z, set3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatExportGroupView_Ccamzx0$lambda$5$lambda$4$lambda$2$lambda$1(ChatExportBreakSink $sink, int $index, boolean $solid, LayoutCoordinates c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long arg0$iv = LayoutCoordinatesKt.positionInRoot(c);
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        float top = Float.intBitsToFloat(bits$iv$iv$iv);
        HashMap<Integer, Float> itemBottoms = $sink.getItemBottoms();
        Integer numValueOf = Integer.valueOf($index);
        long arg0$iv2 = c.getSize-YbymL2g();
        itemBottoms.put(numValueOf, Float.valueOf(((int) (arg0$iv2 & 4294967295L)) + top));
        if ($solid) {
            HashMap<Integer, Pair<Float, Float>> solidSpans = $sink.getSolidSpans();
            Integer numValueOf2 = Integer.valueOf($index);
            Float fValueOf = Float.valueOf(top);
            long arg0$iv3 = c.getSize-YbymL2g();
            solidSpans.put(numValueOf2, TuplesKt.to(fValueOf, Float.valueOf(((int) (4294967295L & arg0$iv3)) + top)));
        }
        return Unit.INSTANCE;
    }

    public static final String takeGraphemes(String text, int max) {
        Intrinsics.checkNotNullParameter(text, "text");
        BreakIterator chars = BreakIterator.getCharacterInstance();
        chars.setText(text);
        int end = 0;
        for (int i = 0; i < max; i++) {
            int next = chars.next();
            if (next == -1) {
                return text;
            }
            end = next;
        }
        String strSubstring = text.substring(0, end);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineDispatcher limitedParallelismCompat(CoroutineDispatcher $this$limitedParallelismCompat) {
        return CoroutineDispatcher.limitedParallelism$default($this$limitedParallelismCompat, 1, (String) null, 2, (Object) null);
    }
}
