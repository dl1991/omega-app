package com.openminis.app.ui.components;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InAppBrowserLauncher.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003\u001a(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\"#\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002"}, d2 = {"LocalInAppBrowserLauncher", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function1;", "", "", "getLocalInAppBrowserLauncher", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "openExternalUrl", "context", "Landroid/content/Context;", ImagesContract.URL, "InAppBrowserHost", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "previewUrl"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InAppBrowserLauncherKt {
    private static final ProvidableCompositionLocal<Function1<String, Unit>> LocalInAppBrowserLauncher = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InAppBrowserLauncherKt.LocalInAppBrowserLauncher$lambda$1();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InAppBrowserHost$lambda$12(Context context, Function2 function2, int i, Composer composer, int i2) {
        InAppBrowserHost(context, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Function1<String, Unit>> getLocalInAppBrowserLauncher() {
        return LocalInAppBrowserLauncher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalInAppBrowserLauncher$lambda$1() {
        return new Function1() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InAppBrowserLauncherKt.LocalInAppBrowserLauncher$lambda$1$lambda$0((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalInAppBrowserLauncher$lambda$1$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final void openExternalUrl(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            context.startActivity(intent);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void InAppBrowserHost(final Context context, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1436837158);
        ComposerKt.sourceInformation($composer2, "C(InAppBrowserHost)P(1)57@2158L42,59@2221L300,72@2637L25,70@2552L110,*79@2765L21,77@2701L96:InAppBrowserLauncher.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(context) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1436837158, $dirty, -1, "com.openminis.app.ui.components.InAppBrowserHost (InAppBrowserLauncher.kt:56)");
            }
            $composer2.startReplaceGroup(-1998256814);
            ComposerKt.sourceInformation($composer2, "CC(remember):InAppBrowserLauncher.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState previewUrl$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1998254540);
            ComposerKt.sourceInformation($composer2, "CC(remember):InAppBrowserLauncher.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(context);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InAppBrowserLauncherKt.InAppBrowserHost$lambda$8$lambda$7(context, previewUrl$delegate, (String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(LocalInAppBrowserLauncher.provides((Function1) it$iv2), ComposableLambdaKt.rememberComposableLambda(1209851418, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt.InAppBrowserHost.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C73@2647L9:InAppBrowserLauncher.kt#dpus3e");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1209851418, $changed2, -1, "com.openminis.app.ui.components.InAppBrowserHost.<anonymous> (InAppBrowserLauncher.kt:73)");
                    }
                    content.invoke($composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            String url = InAppBrowserHost$lambda$5(previewUrl$delegate);
            if (url != null) {
                $composer2.startReplaceGroup(47101724);
                ComposerKt.sourceInformation($composer2, "CC(remember):InAppBrowserLauncher.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InAppBrowserLauncherKt.InAppBrowserHost$lambda$11$lambda$10$lambda$9(previewUrl$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                UrlPreviewSheetKt.UrlPreviewSheet(url, (Function0) it$iv3, $composer2, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.InAppBrowserLauncherKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InAppBrowserLauncherKt.InAppBrowserHost$lambda$12(context, content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String InAppBrowserHost$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InAppBrowserHost$lambda$8$lambda$7(Context $context, MutableState $previewUrl$delegate, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String lower = StringsKt.trim((CharSequence) url).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (!StringsKt.startsWith$default(lower, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(lower, "https://", false, 2, (Object) null)) {
            openExternalUrl($context, url);
        } else {
            $previewUrl$delegate.setValue(url);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InAppBrowserHost$lambda$11$lambda$10$lambda$9(MutableState $previewUrl$delegate) {
        $previewUrl$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
