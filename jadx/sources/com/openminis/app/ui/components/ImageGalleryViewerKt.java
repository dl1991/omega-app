package com.openminis.app.ui.components;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\r\u001a\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"ImageGalleryViewer", "", "items", "", "Lcom/openminis/app/ui/components/ImageGalleryItem;", "startIndex", "", "onDismiss", "Lkotlin/Function0;", "(Ljava/util/List;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "GalleryPage", "item", "onTapChrome", "(Lcom/openminis/app/ui/components/ImageGalleryItem;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "findDialogWindowForGallery", "Landroid/view/Window;", "root", "Landroid/view/ViewGroup;", "app_githubDebug", "showChrome", "", "sharing", "scale", "", "offsetX", "offsetY"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ImageGalleryViewerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GalleryPage$lambda$25(ImageGalleryItem imageGalleryItem, Function0 function0, int i, Composer composer, int i2) {
        GalleryPage(imageGalleryItem, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageGalleryViewer$lambda$12(List list, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        ImageGalleryViewer(list, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageGalleryViewer$lambda$3(List list, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        ImageGalleryViewer(list, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void ImageGalleryViewer(final List<ImageGalleryItem> items, int startIndex, final Function0<Unit> onDismiss, Composer $composer, final int $changed, final int i) {
        int i2;
        int startIndex2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1175097555);
        ComposerKt.sourceInformation($composer2, "C(ImageGalleryViewer)P(!1,2)102@4194L7,103@4227L7,104@4251L24,119@5123L1452,119@5100L1475,158@6854L8087,150@6581L8360:ImageGalleryViewer.kt#dpus3e");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(items) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            i2 = startIndex;
        } else if (($changed & 48) == 0) {
            i2 = startIndex;
            $dirty |= $composer2.changed(i2) ? 32 : 16;
        } else {
            i2 = startIndex;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            startIndex2 = i2;
        } else {
            startIndex2 = i3 != 0 ? 0 : i2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1175097555, $dirty2, -1, "com.openminis.app.ui.components.ImageGalleryViewer (ImageGalleryViewer.kt:92)");
            }
            $composer2.startReplaceGroup(1761005223);
            ComposerKt.sourceInformation($composer2, "95@4079L61,95@4056L84");
            if (items.isEmpty()) {
                Unit unit = Unit.INSTANCE;
                $composer2.startReplaceGroup(1761008922);
                ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 896) == 256;
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageGalleryViewerKt.ImageGalleryViewer$lambda$2$lambda$1(onDismiss, (DisposableEffectScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer2, 6);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final int i4 = startIndex2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ImageGalleryViewerKt.ImageGalleryViewer$lambda$3(items, i4, onDismiss, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume2;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit2 = Unit.INSTANCE;
            $composer2.startReplaceGroup(1761043721);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(view);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ImageGalleryViewerKt.ImageGalleryViewer$lambda$11$lambda$10(view, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer2, 6);
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(true, false, null, false, false, null, 36, null), ComposableLambdaKt.rememberComposableLambda(588526954, true, new AnonymousClass4(startIndex2, items, onDismiss, context, scope), $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final int i5 = startIndex2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ImageGalleryViewerKt.ImageGalleryViewer$lambda$12(items, i5, onDismiss, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ImageGalleryViewer$lambda$2$lambda$1(Function0 $onDismiss, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        $onDismiss.invoke();
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$lambda$2$lambda$1$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ImageGalleryViewer$lambda$11$lambda$10(View $view, DisposableEffectScope DisposableEffect) {
        WindowInsetsControllerCompat windowInsetsControllerCompat;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Context context = $view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            Window it = window;
            windowInsetsControllerCompat = new WindowInsetsControllerCompat(it, $view);
        } else {
            windowInsetsControllerCompat = null;
        }
        final WindowInsetsControllerCompat controller = windowInsetsControllerCompat;
        final Boolean prevLightStatus = controller != null ? Boolean.valueOf(controller.isAppearanceLightStatusBars()) : null;
        final Boolean prevLightNav = controller != null ? Boolean.valueOf(controller.isAppearanceLightNavigationBars()) : null;
        final Integer prevStatusBarColor = window != null ? Integer.valueOf(window.getStatusBarColor()) : null;
        final Integer prevNavBarColor = window != null ? Integer.valueOf(window.getNavigationBarColor()) : null;
        if (controller != null) {
            controller.setAppearanceLightStatusBars(false);
        }
        if (controller != null) {
            controller.setAppearanceLightNavigationBars(false);
        }
        if (window != null) {
            window.setStatusBarColor(0);
        }
        if (window != null) {
            window.setNavigationBarColor(0);
        }
        if (controller != null) {
            controller.hide(WindowInsetsCompat.Type.systemBars());
        }
        if (controller != null) {
            controller.setSystemBarsBehavior(2);
        }
        final Window window2 = window;
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$lambda$11$lambda$10$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if (controller != null) {
                    controller.show(WindowInsetsCompat.Type.systemBars());
                }
                if (prevLightStatus != null) {
                    boolean it2 = prevLightStatus.booleanValue();
                    controller.setAppearanceLightStatusBars(it2);
                }
                if (prevLightNav != null) {
                    boolean it3 = prevLightNav.booleanValue();
                    controller.setAppearanceLightNavigationBars(it3);
                }
                if (prevStatusBarColor != null) {
                    int it4 = prevStatusBarColor.intValue();
                    window2.setStatusBarColor(it4);
                }
                if (prevNavBarColor != null) {
                    int it5 = prevNavBarColor.intValue();
                    window2.setNavigationBarColor(it5);
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4, reason: invalid class name */
    /* JADX INFO: compiled from: ImageGalleryViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<ImageGalleryItem> $items;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ int $startIndex;

        AnonymousClass4(int i, List<ImageGalleryItem> list, Function0<Unit> function0, Context context, CoroutineScope coroutineScope) {
            this.$startIndex = i;
            this.$items = list;
            this.$onDismiss = function0;
            this.$context = context;
            this.$scope = coroutineScope;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C160@6961L7,161@7045L908,161@7011L942,182@8090L14,180@7980L135,184@8142L33,186@8185L6750:ImageGalleryViewer.kt#dpus3e");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(588526954, $changed, -1, "com.openminis.app.ui.components.ImageGalleryViewer.<anonymous> (ImageGalleryViewer.kt:160)");
                }
                ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localView);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ViewParent parent = ((View) objConsume).getParent();
                final ViewGroup dialogContainer = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                $composer.startReplaceGroup(1476526504);
                ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(dialogContainer);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ImageGalleryViewerKt.AnonymousClass4.invoke$lambda$4$lambda$3(dialogContainer, (DisposableEffectScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                EffectsKt.DisposableEffect(dialogContainer, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer, 0);
                int iCoerceIn = RangesKt.coerceIn(this.$startIndex, 0, this.$items.size() - 1);
                $composer.startReplaceGroup(1476559050);
                ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(this.$items);
                final List<ImageGalleryItem> list = this.$items;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(list.size());
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                PagerState pagerState = PagerStateKt.rememberPagerState(iCoerceIn, 0.0f, (Function0) it$iv2, $composer, 0, 2);
                $composer.startReplaceGroup(1476560733);
                ComposerKt.sourceInformation($composer, "CC(remember):ImageGalleryViewer.kt#9igjgp");
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                MutableState showChrome$delegate = (MutableState) it$iv3;
                $composer.endReplaceGroup();
                Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5229getBlack0d7_KjU(), null, 2, null);
                List<ImageGalleryItem> list2 = this.$items;
                final Function0<Unit> function1 = this.$onDismiss;
                Context context = this.$context;
                CoroutineScope coroutineScope = this.$scope;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -67166660, "C200@8832L174,194@8513L493,213@9293L492,208@9092L693,236@10160L4765,231@9953L4972:ImageGalleryViewer.kt#dpus3e");
                PagerKt.m1139HorizontalPager8jOkeI(pagerState, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1614866767, true, new ImageGalleryViewerKt$ImageGalleryViewer$4$2$1(list2, showChrome$delegate), $composer, 54), $composer, 48, CpioConstants.C_ISBLK, 16380);
                AnimatedVisibilityKt.AnimatedVisibility(invoke$lambda$8(showChrome$delegate), $this$invoke_u24lambda_u2410.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1938324408, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                        invoke(animatedVisibilityScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        ComposerKt.sourceInformation($composer2, "C214@9311L460:ImageGalleryViewer.kt#dpus3e");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1938324408, $changed2, -1, "com.openminis.app.ui.components.ImageGalleryViewer.<anonymous>.<anonymous>.<anonymous> (ImageGalleryViewer.kt:214)");
                        }
                        IconButtonKt.IconButton(function1, PaddingKt.m835padding3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE), Dp.m7946constructorimpl(8)), false, null, null, ComposableSingletons$ImageGalleryViewerKt.INSTANCE.m11073getLambda1$app_githubDebug(), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 200064, 16);
                ImageGalleryItem currentItem = (ImageGalleryItem) CollectionsKt.getOrNull(list2, pagerState.getCurrentPage());
                if (currentItem == null) {
                    currentItem = list2.get(0);
                }
                AnimatedVisibilityKt.AnimatedVisibility(invoke$lambda$8(showChrome$delegate), $this$invoke_u24lambda_u2410.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-351620545, true, new ImageGalleryViewerKt$ImageGalleryViewer$4$2$3(currentItem, context, coroutineScope), $composer, 54), $composer, 200064, 16);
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
        public static final DisposableEffectResult invoke$lambda$4$lambda$3(ViewGroup $dialogContainer, DisposableEffectScope DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            Window win = $dialogContainer != null ? ImageGalleryViewerKt.findDialogWindowForGallery($dialogContainer) : null;
            if (win != null) {
                Window w = win;
                w.addFlags(512);
                WindowCompat.setDecorFitsSystemWindows(w, false);
                w.setStatusBarColor(0);
                w.setNavigationBarColor(0);
                WindowInsetsControllerCompat ctrl = new WindowInsetsControllerCompat(w, w.getDecorView());
                ctrl.setAppearanceLightStatusBars(false);
                ctrl.setAppearanceLightNavigationBars(false);
                ctrl.hide(WindowInsetsCompat.Type.systemBars());
                ctrl.setSystemBarsBehavior(2);
            }
            return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$invoke$lambda$4$lambda$3$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$8(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$9(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GalleryPage(final ImageGalleryItem item, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(562021376);
        ComposerKt.sourceInformation($composer2, "C(GalleryPage)336@15288L36,337@15344L36,338@15400L36,340@15442L1713:ImageGalleryViewer.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(562021376, $dirty, -1, "com.openminis.app.ui.components.GalleryPage (ImageGalleryViewer.kt:335)");
            }
            $composer2.startReplaceGroup(-451435631);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableFloatState scale$delegate = (MutableFloatState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-451433839);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableFloatState offsetX$delegate = (MutableFloatState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-451432047);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableFloatState offsetY$delegate = (MutableFloatState) it$iv3;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1999662845, "C357@16231L443,369@16711L427,341@15491L1658:ImageGalleryViewer.kt#dpus3e");
            Object model = item.getModel();
            ContentScale fit = ContentScale.INSTANCE.getFit();
            Modifier modifierM5369graphicsLayer_6ThJ44$default = GraphicsLayerModifierKt.m5369graphicsLayer_6ThJ44$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), GalleryPage$lambda$14(scale$delegate), GalleryPage$lambda$14(scale$delegate), 0.0f, GalleryPage$lambda$17(offsetX$delegate), GalleryPage$lambda$20(offsetY$delegate), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524260, null);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1172906375);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            ImageGalleryViewerKt$GalleryPage$1$1$1 value$iv4 = $composer2.rememberedValue();
            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new ImageGalleryViewerKt$GalleryPage$1$1$1(scale$delegate, offsetX$delegate, offsetY$delegate);
                $composer2.updateRememberedValue(value$iv4);
            }
            $composer2.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM5369graphicsLayer_6ThJ44$default, unit, (PointerInputEventHandler) value$iv4);
            Unit unit2 = Unit.INSTANCE;
            $composer2.startReplaceGroup(1172921719);
            ComposerKt.sourceInformation($composer2, "CC(remember):ImageGalleryViewer.kt#9igjgp");
            boolean invalid$iv = ($dirty & 112) == 32;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (PointerInputEventHandler) new ImageGalleryViewerKt$GalleryPage$1$2$1(scale$delegate, offsetX$delegate, offsetY$delegate, function0);
                $composer2.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer2.endReplaceGroup();
            SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(model, null, SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit2, (PointerInputEventHandler) it$iv4), null, null, null, fit, 0.0f, null, 0, false, null, $composer2, 1572912, 0, 4024);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ImageGalleryViewerKt.GalleryPage$lambda$25(item, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float GalleryPage$lambda$14(MutableFloatState $scale$delegate) {
        MutableFloatState $this$getValue$iv = $scale$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float GalleryPage$lambda$17(MutableFloatState $offsetX$delegate) {
        MutableFloatState $this$getValue$iv = $offsetX$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float GalleryPage$lambda$20(MutableFloatState $offsetY$delegate) {
        MutableFloatState $this$getValue$iv = $offsetY$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window findDialogWindowForGallery(ViewGroup root) {
        ViewParent p = root.getParent();
        while (true) {
            ViewParent parent = null;
            if (p == null) {
                return null;
            }
            if (p instanceof View) {
                Context ctx = ((View) p).getContext();
                if (ctx instanceof Activity) {
                    return ((Activity) ctx).getWindow();
                }
            }
            View view = p instanceof View ? (View) p : null;
            if (view != null) {
                parent = view.getParent();
            }
            p = parent;
        }
    }
}
