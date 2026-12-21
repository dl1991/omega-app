package com.openminis.app.ui.preview;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebView;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.MoreHorizKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: WebPreviewFullscreenScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a]\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\"\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"WebPreviewFullscreenScreen", "", "holder", "Lcom/openminis/app/ui/preview/WebViewHolder;", "onDismiss", "Lkotlin/Function0;", "onCollapseToSheet", "fallbackTitle", "", "(Lcom/openminis/app/ui/preview/WebViewHolder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "FloatingMenuButton", "isLoading", "", "onClose", "onReload", "onStop", "onOpenExternal", "onCollapse", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AUTO_HIDE_MS", "", "findDialogWindow", "Landroid/view/Window;", "view", "Landroid/view/View;", "app_githubDebug", "toolbarVisible", "interactionTick", "", "menuOpen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebPreviewFullscreenScreenKt {
    private static final long AUTO_HIDE_MS = 4000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingMenuButton$lambda$20(boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        FloatingMenuButton(z, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebPreviewFullscreenScreen$lambda$10(WebViewHolder webViewHolder, Function0 function0, Function0 function1, String str, int i, int i2, Composer composer, int i3) {
        WebPreviewFullscreenScreen(webViewHolder, function0, function1, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void WebPreviewFullscreenScreen(final WebViewHolder holder, final Function0<Unit> onDismiss, Function0<Unit> function0, String fallbackTitle, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        Function0<Unit> function2;
        String fallbackTitle2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1773187252);
        ComposerKt.sourceInformation($composer2, "C(WebPreviewFullscreenScreen)P(1,3,2)75@3197L7,76@3230L7,77@3258L10,79@3304L38,79@3281L61,83@3373L65,83@3348L90,95@3871L1610,95@3837L1644,127@5522L97,137@5848L4999,126@5487L5360:WebPreviewFullscreenScreen.kt#b8y0yk");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(holder) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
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
            fallbackTitle2 = fallbackTitle;
            function2 = function1;
        } else {
            function2 = i2 != 0 ? null : function1;
            fallbackTitle2 = (i & 8) != 0 ? "" : fallbackTitle;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773187252, $dirty2, -1, "com.openminis.app.ui.preview.WebPreviewFullscreenScreen (WebPreviewFullscreenScreen.kt:74)");
            }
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
            final boolean darkTheme = ChatColorsKt.getChatColors($composer2, 0).isDark();
            $composer2.startReplaceGroup(-1829698677);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(holder);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$1$1(holder, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(holder, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, $dirty2 & 14);
            $composer2.startReplaceGroup(-1829696442);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(holder);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebPreviewFullscreenScreenKt.WebPreviewFullscreenScreen$lambda$3$lambda$2(holder, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(holder, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer2, $dirty2 & 14);
            Boolean boolValueOf = Boolean.valueOf(darkTheme);
            $composer2.startReplaceGroup(-1829678961);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(view) | $composer2.changed(darkTheme);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebPreviewFullscreenScreenKt.WebPreviewFullscreenScreen$lambda$7$lambda$6(view, darkTheme, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(view, boolValueOf, (Function1) it$iv3, $composer2, 0);
            $composer2.startReplaceGroup(-1829627642);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 112) == 32;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebPreviewFullscreenScreenKt.WebPreviewFullscreenScreen$lambda$9$lambda$8(onDismiss);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            AndroidDialog_androidKt.Dialog((Function0) it$iv4, new DialogProperties(true, false, null, false, false, null, 36, null), ComposableLambdaKt.rememberComposableLambda(2037304509, true, new AnonymousClass5(function2, onDismiss, holder, context), $composer2, 54), $composer2, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function3 = function2;
            final String str = fallbackTitle2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebPreviewFullscreenScreenKt.WebPreviewFullscreenScreen$lambda$10(holder, onDismiss, function3, str, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult WebPreviewFullscreenScreen$lambda$3$lambda$2(final WebViewHolder $holder, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $holder.detach();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult WebPreviewFullscreenScreen$lambda$7$lambda$6(View $view, final boolean $darkTheme, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Context context = $view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            final WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, $view);
            controller.setAppearanceLightStatusBars(false);
            controller.setAppearanceLightNavigationBars(false);
            controller.setSystemBarsBehavior(2);
            controller.hide(WindowInsetsCompat.Type.systemBars());
            return new DisposableEffectResult() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$lambda$7$lambda$6$$inlined$onDispose$2
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    controller.show(WindowInsetsCompat.Type.systemBars());
                    controller.setAppearanceLightStatusBars(!$darkTheme);
                    controller.setAppearanceLightNavigationBars(!$darkTheme);
                }
            };
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebPreviewFullscreenScreen$lambda$9$lambda$8(Function0 $onDismiss) {
        AppLogger.INSTANCE.info("WebPreviewFullscreen", "dismiss");
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: WebPreviewFullscreenScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ WebViewHolder $holder;
        final /* synthetic */ Function0<Unit> $onCollapseToSheet;
        final /* synthetic */ Function0<Unit> $onDismiss;

        AnonymousClass5(Function0<Unit> function0, Function0<Unit> function1, WebViewHolder webViewHolder, Context context) {
            this.$onCollapseToSheet = function0;
            this.$onDismiss = function1;
            this.$holder = webViewHolder;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C143@6209L7,144@6254L1126,144@6225L1155,168@7604L311,168@7576L339,178@7947L33,179@8012L30,181@8100L134,181@8052L182,188@8244L2597:WebPreviewFullscreenScreen.kt#b8y0yk");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2037304509, $changed, -1, "com.openminis.app.ui.preview.WebPreviewFullscreenScreen.<anonymous> (WebPreviewFullscreenScreen.kt:143)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer);
            final View dialogView = (View) objConsume;
            $composer.startReplaceGroup(1487162122);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(dialogView);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebPreviewFullscreenScreenKt.AnonymousClass5.invoke$lambda$3$lambda$2(dialogView, (DisposableEffectScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            EffectsKt.DisposableEffect(dialogView, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer, 0);
            $composer.startReplaceGroup(1487204507);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onCollapseToSheet) | $composer.changed(this.$onDismiss);
            final Function0<Unit> function0 = this.$onCollapseToSheet;
            final Function0<Unit> function1 = this.$onDismiss;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebPreviewFullscreenScreenKt.AnonymousClass5.invoke$lambda$5$lambda$4(function0, function1);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            BackHandlerKt.BackHandler(true, (Function0) it$iv2, $composer, 6, 0);
            $composer.startReplaceGroup(1487215205);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState toolbarVisible$delegate = (MutableState) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1487217282);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState interactionTick$delegate = (MutableState) it$iv4;
            $composer.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(invoke$lambda$7(toolbarVisible$delegate));
            Integer numValueOf = Integer.valueOf(invoke$lambda$10(interactionTick$delegate));
            $composer.startReplaceGroup(1487220202);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            Object it$iv5 = $composer.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$3$1(toolbarVisible$delegate, null);
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, numValueOf, (Function2) it$iv5, $composer, 0);
            Modifier modifier$iv$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5229getBlack0d7_KjU(), null, 2, null);
            final WebViewHolder webViewHolder = this.$holder;
            Function0<Unit> function2 = this.$onDismiss;
            Context context = this.$context;
            Function0<Unit> function3 = this.$onCollapseToSheet;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
            int i2 = ((6 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u2416 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2053132619, "C194@8417L472,193@8378L577,209@8997L14,209@9012L17,219@9435L1396,212@9085L1746:WebPreviewFullscreenScreen.kt#b8y0yk");
            $composer.startReplaceGroup(-349412645);
            ComposerKt.sourceInformation($composer, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(webViewHolder);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebPreviewFullscreenScreenKt.AnonymousClass5.invoke$lambda$16$lambda$15$lambda$14(webViewHolder, toolbarVisible$delegate, interactionTick$delegate, (Context) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            AndroidView_androidKt.AndroidView((Function1) it$iv6, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, $composer, 48, 4);
            float navInset = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer, 6), $composer, 0).getBottom();
            boolean zInvoke$lambda$7 = invoke$lambda$7(toolbarVisible$delegate);
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, null, 6, null), 0.0f, 2, null);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null);
            Modifier modifierAlign = $this$invoke_u24lambda_u2416.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd());
            float fM7946constructorimpl = Dp.m7946constructorimpl(16);
            float other$iv = Dp.m7946constructorimpl(16);
            AnimatedVisibilityKt.AnimatedVisibility(zInvoke$lambda$7, PaddingKt.m839paddingqDBjuR0$default(modifierAlign, 0.0f, 0.0f, fM7946constructorimpl, Dp.m7946constructorimpl(navInset + other$iv), 3, null), enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1328259359, true, new WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$4$2(webViewHolder, function2, context, function3, toolbarVisible$delegate, interactionTick$delegate), $composer, 54), $composer, 200064, 16);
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
        public static final DisposableEffectResult invoke$lambda$3$lambda$2(View $dialogView, DisposableEffectScope DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            Window win = WebPreviewFullscreenScreenKt.findDialogWindow($dialogView);
            if (win != null) {
                WindowCompat.setDecorFitsSystemWindows(win, false);
                win.addFlags(Integer.MIN_VALUE);
                win.setStatusBarColor(0);
                win.setNavigationBarColor(0);
                WindowInsetsControllerCompat ctrl = new WindowInsetsControllerCompat(win, win.getDecorView());
                ctrl.setAppearanceLightStatusBars(false);
                ctrl.setAppearanceLightNavigationBars(false);
            }
            return new DisposableEffectResult() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$invoke$lambda$3$lambda$2$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function0 $onCollapseToSheet, Function0 $onDismiss) {
            if ($onCollapseToSheet != null) {
                AppLogger.INSTANCE.info("WebPreviewFullscreen", "back → collapse to sheet");
                $onCollapseToSheet.invoke();
            } else {
                AppLogger.INSTANCE.info("WebPreviewFullscreen", "back → dismiss");
                $onDismiss.invoke();
            }
            return Unit.INSTANCE;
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$11(MutableState<Integer> mutableState, int i) {
            mutableState.setValue(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebView invoke$lambda$16$lambda$15$lambda$14(WebViewHolder $holder, final MutableState $toolbarVisible$delegate, final MutableState $interactionTick$delegate, Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            WebView wv = $holder.getWebView();
            wv.setOnTouchListener(new View.OnTouchListener() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$WebPreviewFullscreenScreen$5$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WebPreviewFullscreenScreenKt.AnonymousClass5.invoke$lambda$16$lambda$15$lambda$14$lambda$13($toolbarVisible$delegate, $interactionTick$delegate, view, motionEvent);
                }
            });
            return wv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$16$lambda$15$lambda$14$lambda$13(MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate, View view, MotionEvent ev) {
            if (ev.getActionMasked() == 0) {
                invoke$lambda$8($toolbarVisible$delegate, true);
                invoke$lambda$11($interactionTick$delegate, invoke$lambda$10($interactionTick$delegate) + 1);
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x0458  */
    /* JADX WARN: Code duplicated, block: B:80:0x0247  */
    /* JADX WARN: Code duplicated, block: B:84:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x02db  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:99:0x03db  */
    public static final void FloatingMenuButton(final boolean isLoading, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function5;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function6;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Object it$iv2;
        Composer $composer2 = $composer.startRestartGroup(1063138706);
        ComposerKt.sourceInformation($composer2, "C(FloatingMenuButton)P(!2,4,5,3)266@11081L34,267@11120L3655:WebPreviewFullscreenScreen.kt#b8y0yk");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isLoading) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if ((74899 & $dirty) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1063138706, $dirty, -1, "com.openminis.app.ui.preview.FloatingMenuButton (WebPreviewFullscreenScreen.kt:265)");
            }
            $composer2.startReplaceGroup(-960223549);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            final MutableState menuOpen$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function5 = constructor2;
                $composer2.createNode(function5);
            } else {
                function5 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -2071446928, "C275@11455L19,268@11169L662,287@11947L20,289@12008L2761,285@11872L2897:WebPreviewFullscreenScreen.kt#b8y0yk");
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(48));
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape());
                $composer2.startReplaceGroup(-343908877);
                ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebPreviewFullscreenScreenKt.FloatingMenuButton$lambda$19$lambda$15$lambda$14(menuOpen$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = ClickableKt.m300clickableoSLSa3U(modifierM259backgroundbw27NRU, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function6 = constructor;
                    $composer2.createNode(function6);
                } else {
                    function6 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -324735755, "C280@11681L40,278@11550L271:WebPreviewFullscreenScreen.kt#b8y0yk");
                IconKt.m2682Iconww6aTOc(MoreHorizKt.getMoreHoriz(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webpreview_more, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3456, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                boolean zFloatingMenuButton$lambda$12 = FloatingMenuButton$lambda$12(menuOpen$delegate);
                $composer2.startReplaceGroup(-343893132);
                ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WebPreviewFullscreenScreenKt.FloatingMenuButton$lambda$19$lambda$18$lambda$17(menuOpen$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer2.endReplaceGroup();
                MinisMenuKt.m11118MinisMenuPrWQFw(zFloatingMenuButton$lambda$12, (Function0) it$iv2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, true, ComposableLambdaKt.rememberComposableLambda(-1509174562, true, new WebPreviewFullscreenScreenKt$FloatingMenuButton$1$4(function4, isLoading, function2, function1, function3, function0, menuOpen$delegate), $composer2, 54), $composer2, 48, 3456, 4092);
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
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2071446928, "C275@11455L19,268@11169L662,287@11947L20,289@12008L2761,285@11872L2897:WebPreviewFullscreenScreen.kt#b8y0yk");
            Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(48));
            long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifierM259backgroundbw27NRU2 = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs2, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(-343908877);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebPreviewFullscreenScreenKt.FloatingMenuButton$lambda$19$lambda$15$lambda$14(menuOpen$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv3 = ClickableKt.m300clickableoSLSa3U(modifierM259backgroundbw27NRU2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function6 = constructor;
                $composer2.createNode(function6);
            } else {
                function6 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -324735755, "C280@11681L40,278@11550L271:WebPreviewFullscreenScreen.kt#b8y0yk");
            IconKt.m2682Iconww6aTOc(MoreHorizKt.getMoreHoriz(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.webpreview_more, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean zFloatingMenuButton$lambda$13 = FloatingMenuButton$lambda$12(menuOpen$delegate);
            $composer2.startReplaceGroup(-343893132);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebPreviewFullscreenScreen.kt#9igjgp");
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebPreviewFullscreenScreenKt.FloatingMenuButton$lambda$19$lambda$18$lambda$17(menuOpen$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv2 = value$iv5;
            }
            $composer2.endReplaceGroup();
            MinisMenuKt.m11118MinisMenuPrWQFw(zFloatingMenuButton$lambda$13, (Function0) it$iv2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, true, ComposableLambdaKt.rememberComposableLambda(-1509174562, true, new WebPreviewFullscreenScreenKt$FloatingMenuButton$1$4(function4, isLoading, function2, function1, function3, function0, menuOpen$delegate), $composer2, 54), $composer2, 48, 3456, 4092);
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
            $dirty = $dirty;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.preview.WebPreviewFullscreenScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebPreviewFullscreenScreenKt.FloatingMenuButton$lambda$20(isLoading, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FloatingMenuButton$lambda$12(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingMenuButton$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingMenuButton$lambda$19$lambda$15$lambda$14(MutableState $menuOpen$delegate) {
        FloatingMenuButton$lambda$13($menuOpen$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingMenuButton$lambda$19$lambda$18$lambda$17(MutableState $menuOpen$delegate) {
        FloatingMenuButton$lambda$13($menuOpen$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Window findDialogWindow(View view) {
        for (ViewParent p = view.getParent(); p != null; p = p.getParent()) {
            if (p instanceof DialogWindowProvider) {
                return ((DialogWindowProvider) p).getWindow();
            }
        }
        return null;
    }
}
