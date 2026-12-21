package com.openminis.app.webapp;

import android.content.Context;
import android.webkit.WebView;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.profileinstaller.ProfileVerifier;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebAppActivity.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WebAppActivity$WebAppHost$2$2 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ MutableState<Boolean> $fullscreen$delegate;
    final /* synthetic */ MutableState<Integer> $interactionTick$delegate;
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ Function1<Boolean, Unit> $onFullscreenChange;
    final /* synthetic */ MutableState<Boolean> $toolbarVisible$delegate;
    final /* synthetic */ MutableState<WebView> $webViewState$delegate;
    final /* synthetic */ WebAppActivity this$0;

    /* JADX WARN: Multi-variable type inference failed */
    WebAppActivity$WebAppHost$2$2(WebAppActivity webAppActivity, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Context context, File file, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, MutableState<WebView> mutableState4) {
        this.this$0 = webAppActivity;
        this.$onClose = function0;
        this.$onFullscreenChange = function1;
        this.$context = context;
        this.$file = file;
        this.$fullscreen$delegate = mutableState;
        this.$toolbarVisible$delegate = mutableState2;
        this.$interactionTick$delegate = mutableState3;
        this.$webViewState$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C327@13971L218,333@14229L175,338@14436L169,343@14638L161,324@13829L989:WebAppActivity.kt#1l2y65");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(712781018, $changed, -1, "com.openminis.app.webapp.WebAppActivity.WebAppHost.<anonymous>.<anonymous> (WebAppActivity.kt:324)");
        }
        WebAppActivity webAppActivity = this.this$0;
        boolean zWebAppHost$lambda$5 = WebAppActivity.WebAppHost$lambda$5(this.$fullscreen$delegate);
        Function0<Unit> function0 = this.$onClose;
        $composer.startReplaceGroup(-1673982124);
        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$onFullscreenChange);
        final Function1<Boolean, Unit> function1 = this.$onFullscreenChange;
        final MutableState<Boolean> mutableState = this.$fullscreen$delegate;
        final MutableState<Boolean> mutableState2 = this.$toolbarVisible$delegate;
        final MutableState<Integer> mutableState3 = this.$interactionTick$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.webapp.WebAppActivity$WebAppHost$2$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebAppActivity$WebAppHost$2$2.invoke$lambda$1$lambda$0(function1, mutableState, mutableState2, mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function2 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1673973911);
        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.this$0) | $composer.changedInstance(this.$context) | $composer.changedInstance(this.$file);
        final WebAppActivity webAppActivity2 = this.this$0;
        final Context context = this.$context;
        final File file = this.$file;
        final MutableState<Boolean> mutableState4 = this.$toolbarVisible$delegate;
        final MutableState<Integer> mutableState5 = this.$interactionTick$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.webapp.WebAppActivity$WebAppHost$2$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebAppActivity$WebAppHost$2$2.invoke$lambda$3$lambda$2(webAppActivity2, context, file, mutableState4, mutableState5);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function3 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1673967293);
        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.this$0) | $composer.changedInstance(this.$context) | $composer.changedInstance(this.$file);
        final WebAppActivity webAppActivity3 = this.this$0;
        final Context context2 = this.$context;
        final File file2 = this.$file;
        final MutableState<Boolean> mutableState6 = this.$toolbarVisible$delegate;
        final MutableState<Integer> mutableState7 = this.$interactionTick$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.webapp.WebAppActivity$WebAppHost$2$2$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebAppActivity$WebAppHost$2$2.invoke$lambda$5$lambda$4(webAppActivity3, context2, file2, mutableState6, mutableState7);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        Function0 function4 = (Function0) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1673960837);
        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
        final MutableState<Boolean> mutableState8 = this.$toolbarVisible$delegate;
        final MutableState<Integer> mutableState9 = this.$interactionTick$delegate;
        final MutableState<WebView> mutableState10 = this.$webViewState$delegate;
        Object it$iv4 = $composer.rememberedValue();
        if (it$iv4 == Composer.INSTANCE.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.openminis.app.webapp.WebAppActivity$WebAppHost$2$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebAppActivity$WebAppHost$2$2.invoke$lambda$7$lambda$6(mutableState8, mutableState9, mutableState10);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        webAppActivity.FloatingToolbar(zWebAppHost$lambda$5, function0, function2, function3, function4, (Function0) it$iv4, $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onFullscreenChange, MutableState $fullscreen$delegate, MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate) {
        WebAppActivity.WebAppHost$lambda$6($fullscreen$delegate, !WebAppActivity.WebAppHost$lambda$5($fullscreen$delegate));
        $onFullscreenChange.invoke(Boolean.valueOf(WebAppActivity.WebAppHost$lambda$5($fullscreen$delegate)));
        WebAppActivity.WebAppHost$lambda$9($toolbarVisible$delegate, true);
        WebAppActivity.WebAppHost$lambda$12($interactionTick$delegate, WebAppActivity.WebAppHost$lambda$11($interactionTick$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(WebAppActivity this$0, Context $context, File $file, MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate) {
        WebAppActivity.WebAppHost$lambda$9($toolbarVisible$delegate, true);
        WebAppActivity.WebAppHost$lambda$12($interactionTick$delegate, WebAppActivity.WebAppHost$lambda$11($interactionTick$delegate) + 1);
        this$0.openInExternalBrowser($context, $file);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(WebAppActivity this$0, Context $context, File $file, MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate) {
        WebAppActivity.WebAppHost$lambda$9($toolbarVisible$delegate, true);
        WebAppActivity.WebAppHost$lambda$12($interactionTick$delegate, WebAppActivity.WebAppHost$lambda$11($interactionTick$delegate) + 1);
        this$0.shareWebAppFile($context, $file);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate, MutableState $webViewState$delegate) {
        WebAppActivity.WebAppHost$lambda$9($toolbarVisible$delegate, true);
        WebAppActivity.WebAppHost$lambda$12($interactionTick$delegate, WebAppActivity.WebAppHost$lambda$11($interactionTick$delegate) + 1);
        WebView webViewWebAppHost$lambda$14 = WebAppActivity.WebAppHost$lambda$14($webViewState$delegate);
        if (webViewWebAppHost$lambda$14 != null) {
            webViewWebAppHost$lambda$14.reload();
        }
        return Unit.INSTANCE;
    }
}
