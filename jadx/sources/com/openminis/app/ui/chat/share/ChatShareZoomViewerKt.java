package com.openminis.app.ui.chat.share;

import android.graphics.Bitmap;
import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.core.location.LocationRequestCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2H\u0010\n\u001aD\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010\u0016\u001aY\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062*\u0010\n\u001a&\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000bH\u0003¢\u0006\u0002\u0010\u001b\"\u000e\u0010\u001c\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e²\u0006\n\u0010\u0019\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002"}, d2 = {"ChatShareZoomViewer", "", "pages", "", "Lcom/openminis/app/ui/chat/share/ChatShareViewerPage;", "gapDp", "", "topClearanceDp", "centerShortContent", "", "render", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "widthPx", "Lkotlin/coroutines/Continuation;", "Landroid/graphics/Bitmap;", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;FFZLkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ViewerPage", "page", "zoom", "density", "(ILcom/openminis/app/ui/chat/share/ChatShareViewerPage;FFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "MAX_ZOOM", "DOUBLE_TAP_ZOOM", "app_githubDebug", "offsetX", "shown"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatShareZoomViewerKt {
    private static final float DOUBLE_TAP_ZOOM = 2.0f;
    private static final float MAX_ZOOM = 4.0f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareZoomViewer$lambda$0(List list, float f, float f2, boolean z, Function3 function3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatShareZoomViewer(list, f, f2, z, function3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewerPage$lambda$7(int i, ChatShareViewerPage chatShareViewerPage, float f, float f2, Function3 function3, int i2, Composer composer, int i3) {
        ViewerPage(i, chatShareViewerPage, f, f2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $centerShortContent;
        final /* synthetic */ float $gapDp;
        final /* synthetic */ List<ChatShareViewerPage> $pages;
        final /* synthetic */ Function3<Integer, Integer, Continuation<? super Bitmap>, Object> $render;
        final /* synthetic */ float $topClearanceDp;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<ChatShareViewerPage> list, float f, boolean z, float f2, Function3<? super Integer, ? super Integer, ? super Continuation<? super Bitmap>, ? extends Object> function3) {
            this.$pages = list;
            this.$gapDp = f;
            this.$centerShortContent = z;
            this.$topClearanceDp = f2;
            this.$render = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Float fValueOf;
            int i;
            final MutableFloatState offsetX$delegate;
            final List tops;
            final float vpH;
            Object value$iv;
            float vpH2;
            MutableFloatState offsetX$delegate2;
            float contentW;
            Object value$iv2;
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C90@4081L7,96@4395L43,97@4462L43,98@4530L68,99@4619L24,112@5219L129,143@6849L153,143@6825L177,148@7031L34,154@7260L1067,172@8454L427,150@7075L2757:ChatShareZoomViewer.kt#nvadn7");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1668318992, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareZoomViewer.<anonymous> (ChatShareZoomViewer.kt:90)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer);
            final float density = ((Density) objConsume).getDensity();
            final float vpW = BoxWithConstraints.mo723getMaxWidthD9Ej5fM();
            float vpH3 = BoxWithConstraints.mo722getMaxHeightD9Ej5fM();
            Iterator<T> it = this.$pages.iterator();
            if (it.hasNext()) {
                ChatShareViewerPage it2 = (ChatShareViewerPage) it.next();
                float widthDp = it2.getWidthDp();
                while (it.hasNext()) {
                    ChatShareViewerPage it3 = (ChatShareViewerPage) it.next();
                    widthDp = Math.max(widthDp, it3.getWidthDp());
                }
                fValueOf = Float.valueOf(widthDp);
            } else {
                fValueOf = null;
            }
            float contentW2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            final float fMin = Math.min(1.0f, vpW / contentW2);
            double heightDp = 0.0d;
            for (ChatShareViewerPage it4 : this.$pages) {
                heightDp += (double) it4.getHeightDp();
            }
            final float totalH = ((float) heightDp) + (this.$gapDp * Math.max(0, this.$pages.size() - 1));
            $composer.startReplaceGroup(1348241589);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$pages);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            final MutableFloatState zoom$delegate = (MutableFloatState) it$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1348243733);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$pages);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            final MutableFloatState offsetX$delegate3 = (MutableFloatState) it$iv2;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1348245934);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$pages);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new LazyListState(0, 0, 3, null);
                $composer.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            final LazyListState listState = (LazyListState) it$iv3;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
                $composer.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(1348268043);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$pages) | $composer.changed(this.$gapDp);
            Iterable iterable = this.$pages;
            float f = this.$gapDp;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                float acc = 0.0f;
                Iterable $this$map$iv = iterable;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ChatShareViewerPage p = (ChatShareViewerPage) item$iv$iv;
                    float it5 = acc + p.getHeightDp() + f;
                    destination$iv$iv.add(Float.valueOf(acc));
                    $this$map$iv = $this$map$iv;
                    acc = it5;
                }
                Object value$iv6 = (List) destination$iv$iv;
                $composer.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            List tops2 = (List) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1348320227);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(offsetX$delegate3) | $composer.changed(contentW2) | $composer.changed(vpW) | $composer.changed(density) | $composer.changed(zoom$delegate);
            Object value$iv7 = $composer.rememberedValue();
            if (invalid$iv5 || value$iv7 == Composer.INSTANCE.getEmpty()) {
                final float f2 = contentW2;
                i = 0;
                value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Float.valueOf(ChatShareZoomViewerKt.AnonymousClass1.invoke$lambda$14$lambda$13(offsetX$delegate3, zoom$delegate, f2, vpW, density, ((Float) obj).floatValue()));
                    }
                };
                $composer.updateRememberedValue(value$iv7);
            } else {
                i = 0;
            }
            $composer.endReplaceGroup();
            ScrollableState horizontal = ScrollableStateKt.rememberScrollableState((Function1) value$iv7, $composer, i);
            $composer.startReplaceGroup(1348325932);
            ComposerKt.sourceInformation($composer, r12);
            boolean invalid$iv6 = $composer.changed(this.$pages);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, null);
                $composer.updateRememberedValue(value$iv8);
                it$iv5 = value$iv8;
            }
            Animatable doubleTapZoom = (Animatable) it$iv5;
            $composer.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            List<ChatShareViewerPage> list = this.$pages;
            $composer.startReplaceGroup(1348334293);
            ComposerKt.sourceInformation($composer, r12);
            boolean invalid$iv7 = $composer.changed(zoom$delegate) | $composer.changed(fMin) | $composer.changed(density) | $composer.changed(vpW) | $composer.changed(contentW2) | $composer.changed(offsetX$delegate3) | $composer.changed(listState) | $composer.changedInstance(this.$pages) | $composer.changedInstance(tops2) | $composer.changed(totalH) | $composer.changed(this.$centerShortContent) | $composer.changed(vpH3) | $composer.changed(this.$topClearanceDp);
            final List<ChatShareViewerPage> list2 = this.$pages;
            final boolean z = this.$centerShortContent;
            final float f3 = this.$topClearanceDp;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                offsetX$delegate = offsetX$delegate3;
                tops = tops2;
                vpH = vpH3;
                final float vpH4 = contentW2;
                value$iv = new PointerInputEventHandler() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$1$1

                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$1$1$1", f = "ChatShareZoomViewer.kt", i = {0, 1}, l = {157, 159}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ boolean $centerShortContent;
                        final /* synthetic */ float $contentW;
                        final /* synthetic */ float $density;
                        final /* synthetic */ LazyListState $listState;
                        final /* synthetic */ float $minZoom;
                        final /* synthetic */ MutableFloatState $offsetX$delegate;
                        final /* synthetic */ List<ChatShareViewerPage> $pages;
                        final /* synthetic */ float $topClearanceDp;
                        final /* synthetic */ List<Float> $tops;
                        final /* synthetic */ float $totalH;
                        final /* synthetic */ float $vpH;
                        final /* synthetic */ float $vpW;
                        final /* synthetic */ MutableFloatState $zoom$delegate;
                        private /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(LazyListState lazyListState, MutableFloatState mutableFloatState, float f, float f2, float f3, List<ChatShareViewerPage> list, List<Float> list2, float f4, MutableFloatState mutableFloatState2, float f5, boolean z, float f6, float f7, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$listState = lazyListState;
                            this.$zoom$delegate = mutableFloatState;
                            this.$minZoom = f;
                            this.$density = f2;
                            this.$contentW = f3;
                            this.$pages = list;
                            this.$tops = list2;
                            this.$vpW = f4;
                            this.$offsetX$delegate = mutableFloatState2;
                            this.$totalH = f5;
                            this.$centerShortContent = z;
                            this.$vpH = f6;
                            this.$topClearanceDp = f7;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$listState, this.$zoom$delegate, this.$minZoom, this.$density, this.$contentW, this.$pages, this.$tops, this.$vpW, this.$offsetX$delegate, this.$totalH, this.$centerShortContent, this.$vpH, this.$topClearanceDp, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:66:0x01c5  */
                        /* JADX WARN: Code duplicated, block: B:76:0x01d3 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:1: B:64:0x01bf->B:77:?, LOOP_END, SYNTHETIC] */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r10v3 */
                        /* JADX WARN: Type inference failed for: r10v4 */
                        /* JADX WARN: Type inference failed for: r10v9 */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:16:0x005e). Please report as a decompilation issue!!! */
                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final java.lang.Object invokeSuspend(java.lang.Object r33) {
                            /*
                                Method dump skipped, instruction units count: 500
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(listState, zoom$delegate, fMin, density, vpH4, list2, tops, vpW, offsetX$delegate, totalH, z, vpH, f3, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
                tops = tops2;
                vpH = vpH3;
                offsetX$delegate = offsetX$delegate3;
            }
            $composer.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default, list, (PointerInputEventHandler) value$iv);
            List<ChatShareViewerPage> list3 = this.$pages;
            $composer.startReplaceGroup(1348371861);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            float contentW3 = contentW2;
            MutableFloatState offsetX$delegate4 = offsetX$delegate;
            float vpH5 = vpH;
            boolean invalid$iv8 = $composer.changed(zoom$delegate) | $composer.changedInstance(scope) | $composer.changedInstance(doubleTapZoom) | $composer.changed(fMin) | $composer.changed(density) | $composer.changed(vpW) | $composer.changed(contentW3) | $composer.changed(offsetX$delegate4) | $composer.changed(listState) | $composer.changedInstance(this.$pages) | $composer.changedInstance(tops) | $composer.changed(totalH) | $composer.changed(this.$centerShortContent) | $composer.changed(vpH5) | $composer.changed(this.$topClearanceDp);
            List<ChatShareViewerPage> list4 = this.$pages;
            boolean z2 = this.$centerShortContent;
            float f4 = this.$topClearanceDp;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                vpH2 = vpH5;
                offsetX$delegate2 = offsetX$delegate4;
                contentW = contentW3;
                value$iv2 = new ChatShareZoomViewerKt$ChatShareZoomViewer$1$2$1(scope, zoom$delegate, doubleTapZoom, fMin, density, contentW, listState, list4, tops, vpW, offsetX$delegate2, totalH, z2, vpH2, f4);
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv7;
                offsetX$delegate2 = offsetX$delegate4;
                contentW = contentW3;
                vpH2 = vpH5;
            }
            $composer.endReplaceGroup();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, list3, (PointerInputEventHandler) value$iv2);
            float contentW4 = contentW;
            Modifier modifier$iv = ScrollableKt.scrollable(modifierPointerInput2, horizontal, Orientation.Horizontal, (16 & 4) != 0 ? true : invoke$lambda$3(zoom$delegate) * contentW4 > vpW, (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : null);
            float f5 = this.$gapDp;
            final List<ChatShareViewerPage> list5 = this.$pages;
            final Function3<Integer, Integer, Continuation<? super Bitmap>, Object> function3 = this.$render;
            boolean z3 = this.$centerShortContent;
            float f6 = this.$topClearanceDp;
            ComposerKt.sourceInformationMarkerStart(r15, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart(r15, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r15, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(r15, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(r15, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1123468152, "C192@9486L39,193@9541L281,184@9042L780:ChatShareZoomViewer.kt#nvadn7");
            final float rowW = invoke$rowWidth(vpW, contentW4, invoke$lambda$3(zoom$delegate));
            float contentW5 = vpH2;
            float $this$dp$iv = invoke$topPad(totalH, z3, contentW5, f6, invoke$lambda$3(zoom$delegate));
            float fM7946constructorimpl = Dp.m7946constructorimpl($this$dp$iv);
            float $this$dp$iv2 = invoke$lambda$3(zoom$delegate);
            PaddingValues paddingValuesM832PaddingValuesa9UjIt4$default = PaddingKt.m832PaddingValuesa9UjIt4$default(0.0f, fM7946constructorimpl, 0.0f, Dp.m7946constructorimpl(invoke$bottomPad(totalH, z3, contentW5, f6, $this$dp$iv2)), 5, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            float $this$dp$iv3 = f5 * invoke$lambda$3(zoom$delegate);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = arrangement.m694spacedBy0680j_4(Dp.m7946constructorimpl($this$dp$iv3));
            Modifier modifierWrapContentWidth = SizeKt.wrapContentWidth(Modifier.INSTANCE, Alignment.INSTANCE.getStart(), true);
            float $this$dp$iv4 = Dp.m7946constructorimpl(rowW);
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(modifierWrapContentWidth, $this$dp$iv4), 0.0f, 1, null);
            $composer.startReplaceGroup(-867510256);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            final MutableFloatState offsetX$delegate5 = offsetX$delegate2;
            boolean invalid$iv9 = $composer.changed(offsetX$delegate5);
            Object value$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatShareZoomViewerKt.AnonymousClass1.invoke$lambda$24$lambda$19$lambda$18(offsetX$delegate5, (Density) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
            }
            $composer.endReplaceGroup();
            Modifier modifierOffset = OffsetKt.offset(modifierFillMaxHeight$default, (Function1) value$iv9);
            Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM694spacedBy0680j_4;
            $composer.startReplaceGroup(-867508254);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv10 = $composer.changedInstance(list5) | $composer.changed(rowW) | $composer.changed(zoom$delegate) | $composer.changed(density) | $composer.changedInstance(function3);
            Object value$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatShareZoomViewerKt.AnonymousClass1.invoke$lambda$24$lambda$23$lambda$22(list5, rowW, density, function3, zoom$delegate, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv10);
            }
            r14.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierOffset, listState, paddingValuesM832PaddingValuesa9UjIt4$default, false, horizontalOrVertical, null, null, false, null, (Function1) value$iv10, r14, 0, TarConstants.XSTAR_CTIME_OFFSET);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$3(MutableFloatState $zoom$delegate) {
            MutableFloatState $this$getValue$iv = $zoom$delegate;
            return $this$getValue$iv.getFloatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$6(MutableFloatState $offsetX$delegate) {
            MutableFloatState $this$getValue$iv = $offsetX$delegate;
            return $this$getValue$iv.getFloatValue();
        }

        private static final float invoke$rowWidth(float vpW, float contentW, float z) {
            return Math.max(vpW, contentW * z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$maxOffsetX(float contentW, float vpW, float density, float z) {
            return Math.max(0.0f, ((contentW * z) - vpW) * density);
        }

        private static final float invoke$topPad(float totalH, boolean $centerShortContent, float vpH, float $topClearanceDp, float z) {
            float h = totalH * z;
            return (!$centerShortContent || h >= vpH) ? $topClearanceDp : Math.max($topClearanceDp, (vpH - h) / 2.0f);
        }

        private static final float invoke$bottomPad(float totalH, boolean $centerShortContent, float vpH, float $topClearanceDp, float z) {
            float h = totalH * z;
            if (!$centerShortContent || h >= vpH) {
                return 8.0f;
            }
            return Math.max(0.0f, (vpH - h) - invoke$topPad(totalH, $centerShortContent, vpH, $topClearanceDp, z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$zoomAround(float minZoom, float density, float contentW, LazyListState listState, List<ChatShareViewerPage> list, List<Float> list2, MutableFloatState zoom$delegate, float vpW, MutableFloatState offsetX$delegate, float totalH, boolean $centerShortContent, float vpH, float $topClearanceDp, float target, long focus) {
            int iNextIndex;
            float z0 = invoke$lambda$3(zoom$delegate);
            float z1 = RangesKt.coerceIn(target, minZoom, 4.0f);
            if (z1 == z0) {
                return;
            }
            int bits$iv$iv$iv = (int) (focus >> 32);
            float fx = Float.intBitsToFloat(bits$iv$iv$iv) / density;
            int bits$iv$iv$iv2 = (int) (focus & 4294967295L);
            float fy = Float.intBitsToFloat(bits$iv$iv$iv2) / density;
            float left0 = (invoke$rowWidth(vpW, contentW, z0) - (contentW * z0)) / 2.0f;
            float left1 = (invoke$rowWidth(vpW, contentW, z1) - (contentW * z1)) / 2.0f;
            float cx = (((invoke$lambda$6(offsetX$delegate) / density) + fx) - left0) / z0;
            float left2 = invoke$maxOffsetX(contentW, vpW, density, z1);
            offsetX$delegate.setFloatValue(RangesKt.coerceIn((((cx * z1) + left1) - fx) * density, 0.0f, left2));
            int i = RangesKt.coerceIn(listState.getFirstVisibleItemIndex(), 0, Math.max(0, list.size() - 1));
            float o = listState.getFirstVisibleItemScrollOffset() / density;
            float y0 = list.isEmpty() ? 0.0f : (list2.get(i).floatValue() * z0) + o;
            float cy = ((y0 + fy) - invoke$topPad(totalH, $centerShortContent, vpH, $topClearanceDp, z0)) / z0;
            float want = Math.max(0.0f, ((cy * z1) - fy) + invoke$topPad(totalH, $centerShortContent, vpH, $topClearanceDp, z1));
            float unscaled = want / z1;
            ListIterator<Float> listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    float it = listIterator.previous().floatValue();
                    if (it <= unscaled) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            int j = RangesKt.coerceAtLeast(iNextIndex, 0);
            if (list.isEmpty()) {
                j = 0;
            }
            float itemOffset = list.isEmpty() ? 0.0f : (want - (list2.get(j).floatValue() * z1)) * density;
            zoom$delegate.setFloatValue(z1);
            listState.requestScrollToItem(j, MathKt.roundToInt(itemOffset));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$14$lambda$13(MutableFloatState $offsetX$delegate, MutableFloatState $zoom$delegate, float $contentW, float $vpW, float $density, float delta) {
            float before = invoke$lambda$6($offsetX$delegate);
            $offsetX$delegate.setFloatValue(RangesKt.coerceIn(invoke$lambda$6($offsetX$delegate) - delta, 0.0f, invoke$maxOffsetX($contentW, $vpW, $density, invoke$lambda$3($zoom$delegate))));
            return before - invoke$lambda$6($offsetX$delegate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final IntOffset invoke$lambda$24$lambda$19$lambda$18(MutableFloatState $offsetX$delegate, Density offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            int x$iv = -MathKt.roundToInt(invoke$lambda$6($offsetX$delegate));
            return IntOffset.m8065boximpl(IntOffset.m8068constructorimpl((((long) x$iv) << 32) | (((long) 0) & 4294967295L)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$24$lambda$23$lambda$22(final List $pages, final float $rowW, final float $density, final Function3 $render, final MutableFloatState $zoom$delegate, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            LazyColumn.items($pages.size(), null, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$invoke$lambda$24$lambda$23$lambda$22$$inlined$itemsIndexed$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    $pages.get(index);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ChatShareZoomViewer$1$invoke$lambda$24$lambda$23$lambda$22$$inlined$itemsIndexed$default$3
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    int $dirty2 = $dirty;
                    if (!$composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, $dirty2, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    int $changed2 = ($dirty2 & 14) | ($dirty2 & 112);
                    ChatShareViewerPage page = (ChatShareViewerPage) $pages.get(it);
                    $composer.startReplaceGroup(1395597231);
                    ComposerKt.sourceInformation($composer, "C*195@9616L174:ChatShareZoomViewer.kt#nvadn7");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    float $this$dp$iv = $rowW;
                    Modifier modifier$iv = SizeKt.m892width3ABfNKs(companion, Dp.m7946constructorimpl($this$dp$iv));
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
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
                        $composer.createNode(constructor);
                    } else {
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
                    int i2 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1729654320, "C196@9722L46:ChatShareZoomViewer.kt#nvadn7");
                    ChatShareZoomViewerKt.ViewerPage(it, page, ChatShareZoomViewerKt.AnonymousClass1.invoke$lambda$3($zoom$delegate), $density, $render, $composer, (($changed2 >> 3) & 14) | (($changed2 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }
    }

    public static final void ChatShareZoomViewer(final List<ChatShareViewerPage> pages, final float gapDp, final float topClearanceDp, final boolean centerShortContent, final Function3<? super Integer, ? super Integer, ? super Continuation<? super Bitmap>, ? extends Object> render, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(render, "render");
        Composer $composer2 = $composer.startRestartGroup(-722283462);
        ComposerKt.sourceInformation($composer2, "C(ChatShareZoomViewer)P(3,1,5!1,4)89@4044L5794,89@3975L5863:ChatShareZoomViewer.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(pages) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(gapDp) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(topClearanceDp) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(centerShortContent) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(render) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier2 = modifier;
        } else if ((196608 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-722283462, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareZoomViewer (ChatShareZoomViewer.kt:88)");
            }
            Modifier modifier5 = modifier4;
            BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clipToBounds(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null)), null, false, ComposableLambdaKt.rememberComposableLambda(1668318992, true, new AnonymousClass1(pages, gapDp, centerShortContent, topClearanceDp, render), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareZoomViewerKt.ChatShareZoomViewer$lambda$0(pages, gapDp, topClearanceDp, centerShortContent, render, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ViewerPage(final int index, final ChatShareViewerPage page, final float zoom, final float density, final Function3<? super Integer, ? super Integer, ? super Continuation<? super Bitmap>, ? extends Object> function3, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(1424135839);
        ComposerKt.sourceInformation($composer2, "C(ViewerPage)P(1,2,4)218@10445L49,219@10530L58,219@10499L89,222@10593L401:ChatShareZoomViewer.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(index) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(page) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(zoom) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(density) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1424135839, $dirty2, -1, "com.openminis.app.ui.chat.share.ViewerPage (ChatShareZoomViewer.kt:211)");
            }
            float want = page.getWidthDp() * zoom * density;
            float step = ((float) Math.pow(2.0d, Math.ceil((((double) ((float) Math.log(Math.max(want, 64.0f) / 64.0f))) * 2.0d) / ((double) ((float) Math.log(2.0f)))) / 2.0d)) * 64.0f;
            int widthPx = MathKt.roundToInt(step);
            $composer2.startReplaceGroup(800552019);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState shown$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(index);
            Integer numValueOf2 = Integer.valueOf(widthPx);
            $composer2.startReplaceGroup(800554748);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareZoomViewer.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(function3) | (($dirty2 & 14) == 4) | $composer2.changed(widthPx) | $composer2.changed(shown$delegate);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new ChatShareZoomViewerKt$ViewerPage$1$1(function3, index, widthPx, shown$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) value$iv2, $composer2, $dirty2 & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            float $this$dp$iv = page.getWidthDp() * zoom;
            float $this$dp$iv2 = Dp.m7946constructorimpl($this$dp$iv);
            float $this$dp$iv3 = page.getHeightDp() * zoom;
            Modifier modifier$iv = SizeKt.m889sizeVpY3zN4(companion, $this$dp$iv2, Dp.m7946constructorimpl($this$dp$iv3));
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
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1693526900, "C:ChatShareZoomViewer.kt#nvadn7");
            Bitmap it = ViewerPage$lambda$2(shown$delegate);
            $composer2.startReplaceGroup(-915201208);
            ComposerKt.sourceInformation($composer2, "*224@10711L267");
            if (it != null) {
                ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(it), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFillBounds(), 0.0f, null, FilterQuality.INSTANCE.m5303getHighfv9h1I(), $composer2, 25008, LocationRequestCompat.QUALITY_LOW_POWER);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareZoomViewerKt.ViewerPage$lambda$7(index, page, zoom, density, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Bitmap ViewerPage$lambda$2(MutableState<Bitmap> mutableState) {
        MutableState<Bitmap> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }
}
