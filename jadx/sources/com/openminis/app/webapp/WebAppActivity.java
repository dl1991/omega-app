package com.openminis.app.webapp;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FullscreenExitKt;
import androidx.compose.material.icons.outlined.FullscreenKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.core.content.FileProvider;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.profileinstaller.ProfileVerifier;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewAssetLoader;
import com.mibot.ui.theme.MikaThemeKt;
import com.omegabot.ui.OmegaPrefs;
import com.openminis.app.MainActivity;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.db.WebAppShortcutEntity;
import com.openminis.app.i18n.LocaleWrap;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WebAppActivity.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0014J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\rH\u0002J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002JS\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u001eH\u0003¢\u0006\u0002\u0010\"J[\u0010#\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0 H\u0003¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\tH\u0002J\u0018\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\tH\u0002J\u001a\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\tH\u0002J\u0010\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0007H\u0003J\u0018\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\tH\u0002J\b\u00101\u001a\u00020\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u0010\u0015\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u008e\u0002²\u0006\f\u00107\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002"}, d2 = {"Lcom/openminis/app/webapp/WebAppActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "logTag", "", "webViewRef", "Landroid/webkit/WebView;", "resolvedFile", "Ljava/io/File;", "isFullscreen", "", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "applySystemBars", "fullscreen", "renderHost", "renderSourceMissing", "sourceSessionId", "openInMinis", "WebAppHost", "file", "initialFullscreen", "onFullscreenChange", "Lkotlin/Function1;", "onClose", "Lkotlin/Function0;", "onWebViewReady", "(Ljava/io/File;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FloatingToolbar", "onToggleFullscreen", "onOpenInBrowser", "onShare", "onReload", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "openInExternalBrowser", "context", "shareWebAppFile", "stagedShareUri", "Landroid/net/Uri;", "configureWebView", "webView", "loadHtml", "onDestroy", "Companion", "app_githubDebug", "toolbarVisible", "interactionTick", "", "webViewState"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebAppActivity extends ComponentActivity {
    public static final String ACTION_OPEN_WEBAPP = "com.openminis.app.action.OPEN_WEBAPP";
    private static final String ASSET_LOADER_HOST = "appassets.androidplatform.net";
    private static final long AUTO_HIDE_MS = 4000;
    public static final String EXTRA_SHORTCUT_ID = "webapp_shortcut_id";
    public static final String EXTRA_TARGET_SESSION_ID = "target_session_id";
    private boolean isFullscreen;
    private final String logTag = "WebAppActivity";
    private File resolvedFile;
    private WebView webViewRef;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolbar$lambda$24(WebAppActivity webAppActivity, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        webAppActivity.FloatingToolbar(z, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebAppHost$lambda$22(WebAppActivity webAppActivity, File file, boolean z, Function1 function1, Function0 function0, Function1 function2, int i, Composer composer, int i2) {
        webAppActivity.WebAppHost(file, z, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(LocaleWrap.INSTANCE.wrap(newBase));
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        WindowInsetsControllerCompat $this$onCreate_u24lambda_u240 = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        $this$onCreate_u24lambda_u240.setAppearanceLightStatusBars(false);
        $this$onCreate_u24lambda_u240.setAppearanceLightNavigationBars(false);
        applySystemBars(false);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.openminis.app.webapp.WebAppActivity.onCreate.2
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (WebAppActivity.this.isFullscreen) {
                    WebAppActivity.this.isFullscreen = false;
                    WebAppActivity.this.applySystemBars(false);
                    WebAppActivity.this.renderHost();
                    return;
                }
                WebAppActivity.this.finish();
            }
        });
        Intent intent = getIntent();
        String shortcutId = intent != null ? intent.getStringExtra(EXTRA_SHORTCUT_ID) : null;
        String str = shortcutId;
        if (!(str == null || StringsKt.isBlank(str))) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(shortcutId, null), 3, null);
        } else {
            renderSourceMissing(null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.webapp.WebAppActivity$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebAppActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.webapp.WebAppActivity$onCreate$3", f = "WebAppActivity.kt", i = {1}, l = {149, TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {"shortcut"}, s = {"L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $shortcutId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$shortcutId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebAppActivity.this.new AnonymousClass3(this.$shortcutId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0053  */
        /* JADX WARN: Code duplicated, block: B:16:0x005b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0078 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x007f  */
        /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:27:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:29:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            WebAppShortcutEntity shortcut;
            Object objWithContext;
            WebAppShortcutEntity shortcut2;
            File file;
            String it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context applicationContext = WebAppActivity.this.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                    MinisApp app = (MinisApp) applicationContext;
                    this.label = 1;
                    Object objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new WebAppActivity$onCreate$3$shortcut$1(app, this.$shortcutId, null), this);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext2;
                    shortcut = (WebAppShortcutEntity) $result;
                    if (shortcut == null) {
                        WebAppActivity.this.renderSourceMissing(null);
                        return Unit.INSTANCE;
                    }
                    this.L$0 = shortcut;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new WebAppActivity$onCreate$3$file$1(WebAppActivity.this, shortcut, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    shortcut2 = shortcut;
                    $result = objWithContext;
                    file = (File) $result;
                    if (file == null) {
                        AppLogger.INSTANCE.warning(WebAppActivity.this.logTag, "WebApp source missing for shortcut " + shortcut2.getId() + ": " + shortcut2.getHtmlPath());
                        WebAppActivity.this.renderSourceMissing(shortcut2.getSourceSessionId());
                        return Unit.INSTANCE;
                    }
                    String it2 = shortcut2.getTitle();
                    it = StringsKt.isBlank(it2) ? false : true ? it2 : null;
                    if (it != null) {
                        WebAppActivity.this.setTitle(it);
                    }
                    WebAppActivity.this.resolvedFile = file;
                    WebAppActivity.this.renderHost();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    shortcut = (WebAppShortcutEntity) $result;
                    if (shortcut == null) {
                        WebAppActivity.this.renderSourceMissing(null);
                        return Unit.INSTANCE;
                    }
                    this.L$0 = shortcut;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new WebAppActivity$onCreate$3$file$1(WebAppActivity.this, shortcut, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    shortcut2 = shortcut;
                    $result = objWithContext;
                    file = (File) $result;
                    if (file == null) {
                        AppLogger.INSTANCE.warning(WebAppActivity.this.logTag, "WebApp source missing for shortcut " + shortcut2.getId() + ": " + shortcut2.getHtmlPath());
                        WebAppActivity.this.renderSourceMissing(shortcut2.getSourceSessionId());
                        return Unit.INSTANCE;
                    }
                    String it3 = shortcut2.getTitle();
                    if (StringsKt.isBlank(it3) ? false : true) {
                    }
                    if (it != null) {
                        WebAppActivity.this.setTitle(it);
                    }
                    WebAppActivity.this.resolvedFile = file;
                    WebAppActivity.this.renderHost();
                    return Unit.INSTANCE;
                case 2:
                    shortcut2 = (WebAppShortcutEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    file = (File) $result;
                    if (file == null) {
                        AppLogger.INSTANCE.warning(WebAppActivity.this.logTag, "WebApp source missing for shortcut " + shortcut2.getId() + ": " + shortcut2.getHtmlPath());
                        WebAppActivity.this.renderSourceMissing(shortcut2.getSourceSessionId());
                        return Unit.INSTANCE;
                    }
                    String it4 = shortcut2.getTitle();
                    if (StringsKt.isBlank(it4) ? false : true) {
                    }
                    if (it != null) {
                        WebAppActivity.this.setTitle(it);
                    }
                    WebAppActivity.this.resolvedFile = file;
                    WebAppActivity.this.renderHost();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        applySystemBars(this.isFullscreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applySystemBars(boolean fullscreen) {
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        if (fullscreen) {
            controller.setSystemBarsBehavior(2);
            controller.hide(WindowInsetsCompat.Type.systemBars());
        } else {
            controller.show(WindowInsetsCompat.Type.systemBars());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderHost() {
        final File file = this.resolvedFile;
        if (file == null) {
            return;
        }
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1506157670, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.WebAppActivity.renderHost.1

            /* JADX INFO: renamed from: com.openminis.app.webapp.WebAppActivity$renderHost$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: WebAppActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C03311 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ File $file;
                final /* synthetic */ WebAppActivity this$0;

                C03311(WebAppActivity webAppActivity, File file) {
                    this.this$0 = webAppActivity;
                    this.$file = file;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C194@8433L128,198@8593L12,199@8644L25,191@8293L395:WebAppActivity.kt#1l2y65");
                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1878356060, $changed, -1, "com.openminis.app.webapp.WebAppActivity.renderHost.<anonymous>.<anonymous> (WebAppActivity.kt:191)");
                        }
                        WebAppActivity webAppActivity = this.this$0;
                        File file = this.$file;
                        boolean z = this.this$0.isFullscreen;
                        $composer.startReplaceGroup(1083966531);
                        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.this$0);
                        final WebAppActivity webAppActivity2 = this.this$0;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.webapp.WebAppActivity$renderHost$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WebAppActivity.C20151.C03311.invoke$lambda$1$lambda$0(webAppActivity2, ((Boolean) obj).booleanValue());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function1 function1 = (Function1) it$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(1083971535);
                        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(this.this$0);
                        final WebAppActivity webAppActivity3 = this.this$0;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.webapp.WebAppActivity$renderHost$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WebAppActivity.C20151.C03311.invoke$lambda$3$lambda$2(webAppActivity3);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        Function0 function0 = (Function0) it$iv2;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(1083973180);
                        ComposerKt.sourceInformation($composer, "CC(remember):WebAppActivity.kt#9igjgp");
                        boolean invalid$iv3 = $composer.changedInstance(this.this$0);
                        final WebAppActivity webAppActivity4 = this.this$0;
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function1() { // from class: com.openminis.app.webapp.WebAppActivity$renderHost$1$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WebAppActivity.C20151.C03311.invoke$lambda$5$lambda$4(webAppActivity4, (WebView) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        webAppActivity.WebAppHost(file, z, function1, function0, (Function1) it$iv3, $composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(WebAppActivity this$0, boolean fs) {
                    this$0.isFullscreen = fs;
                    this$0.applySystemBars(fs);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(WebAppActivity this$0) {
                    this$0.finish();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(WebAppActivity this$0, WebView wv) {
                    Intrinsics.checkNotNullParameter(wv, "wv");
                    this$0.webViewRef = wv;
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C190@8222L480,190@8161L541:WebAppActivity.kt#1l2y65");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1506157670, $changed, -1, "com.openminis.app.webapp.WebAppActivity.renderHost.<anonymous> (WebAppActivity.kt:190)");
                    }
                    MikaThemeKt.MikaTheme(OmegaPrefs.INSTANCE.getSkin().getValue().getDark(), false, ComposableLambdaKt.rememberComposableLambda(-1878356060, true, new C03311(WebAppActivity.this, file), $composer, 54), $composer, 384, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderSourceMissing(final String sourceSessionId) {
        WebView $this$renderSourceMissing_u24lambda_u241 = this.webViewRef;
        if ($this$renderSourceMissing_u24lambda_u241 != null) {
            $this$renderSourceMissing_u24lambda_u241.stopLoading();
            ViewParent parent = $this$renderSourceMissing_u24lambda_u241.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView($this$renderSourceMissing_u24lambda_u241);
            }
            $this$renderSourceMissing_u24lambda_u241.destroy();
        }
        this.webViewRef = null;
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1702395290, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.WebAppActivity.renderSourceMissing.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C219@9252L1731,219@9191L1792:WebAppActivity.kt#1l2y65");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1702395290, $changed, -1, "com.openminis.app.webapp.WebAppActivity.renderSourceMissing.<anonymous> (WebAppActivity.kt:219)");
                    }
                    boolean dark = OmegaPrefs.INSTANCE.getSkin().getValue().getDark();
                    final WebAppActivity webAppActivity = WebAppActivity.this;
                    final String str = sourceSessionId;
                    MikaThemeKt.MikaTheme(dark, false, ComposableLambdaKt.rememberComposableLambda(912980252, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.WebAppActivity.renderSourceMissing.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C224@9505L1464,220@9323L1646:WebAppActivity.kt#1l2y65");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(912980252, $changed2, -1, "com.openminis.app.webapp.WebAppActivity.renderSourceMissing.<anonymous>.<anonymous> (WebAppActivity.kt:220)");
                                }
                                Function2<Composer, Integer, Unit> function2M12784getLambda2$app_githubDebug = ComposableSingletons$WebAppActivityKt.INSTANCE.m12784getLambda2$app_githubDebug();
                                final WebAppActivity webAppActivity2 = webAppActivity;
                                final String str2 = str;
                                ScaffoldKt.m2940ScaffoldTvnljyQ(null, function2M12784getLambda2$app_githubDebug, null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(1167822059, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.WebAppActivity.renderSourceMissing.2.1.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
                                        invoke(paddingValues, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(PaddingValues padding, Composer $composer3, int $changed3) {
                                        Function0<ComposeUiNode> function0;
                                        Intrinsics.checkNotNullParameter(padding, "padding");
                                        ComposerKt.sourceInformation($composer3, "C225@9538L1413:WebAppActivity.kt#1l2y65");
                                        int $dirty = $changed3;
                                        if (($changed3 & 6) == 0) {
                                            $dirty |= $composer3.changed(padding) ? 4 : 2;
                                        }
                                        if (($dirty & 19) != 18 || !$composer3.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1167822059, $dirty, -1, "com.openminis.app.webapp.WebAppActivity.renderSourceMissing.<anonymous>.<anonymous>.<anonymous> (WebAppActivity.kt:225)");
                                            }
                                            Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding);
                                            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                            WebAppActivity webAppActivity3 = webAppActivity2;
                                            String str3 = str2;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                            int $changed$iv$iv = (48 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer3.startReusableNode();
                                            if ($composer3.getInserting()) {
                                                function0 = constructor;
                                                $composer3.createNode(function0);
                                            } else {
                                                function0 = constructor;
                                                $composer3.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                            }
                                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            int i2 = ((48 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer3, -575544696, "C229@9769L1160,229@9728L1201:WebAppActivity.kt#1l2y65");
                                            CardKt.Card(PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(655192819, true, new WebAppActivity$renderSourceMissing$2$1$1$1$1(webAppActivity3, str3), $composer3, 54), $composer3, 196614, 30);
                                            ComposerKt.sourceInformationMarkerEnd($composer3);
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
                                }, $composer2, 54), $composer2, 805306416, 509);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 384, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openInMinis(String sourceSessionId) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(335544320);
        if (sourceSessionId != null) {
            intent.putExtra(EXTRA_TARGET_SESSION_ID, sourceSessionId);
        }
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void WebAppHost(final File file, final boolean initialFullscreen, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, final Function1<? super WebView, Unit> function2, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function3;
        int i;
        Composer $composer2 = $composer.startRestartGroup(-2070240900);
        ComposerKt.sourceInformation($composer2, "C(WebAppHost)P(!2,3)272@11612L7,273@11646L46,274@11723L33,277@11921L30,278@11980L43,280@12081L134,280@12033L182,287@12225L2617:WebAppActivity.kt#1l2y65");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(file) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(initialFullscreen) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(this) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2070240900, $dirty2, -1, "com.openminis.app.webapp.WebAppActivity.WebAppHost (WebAppActivity.kt:271)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-199064950);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(initialFullscreen), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState fullscreen$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-199062499);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState toolbarVisible$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-199056166);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState interactionTick$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-199054265);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            final MutableState webViewState$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(WebAppHost$lambda$8(toolbarVisible$delegate));
            Integer numValueOf = Integer.valueOf(WebAppHost$lambda$11(interactionTick$delegate));
            $composer2.startReplaceGroup(-199050942);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new WebAppActivity$WebAppHost$1$1(toolbarVisible$delegate, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, numValueOf, (Function2) it$iv5, $composer2, 0);
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m5229getBlack0d7_KjU(), null, 2, null);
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
                function3 = constructor;
                $composer2.createNode(function3);
            } else {
                function3 = constructor;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2081836698, "C290@12392L825,288@12302L930,314@13413L10,314@13424L17,323@13811L1021,316@13477L1355:WebAppActivity.kt#1l2y65");
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-482796844);
            ComposerKt.sourceInformation($composer2, "CC(remember):WebAppActivity.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(this) | $composer2.changedInstance(file) | ((57344 & $dirty2) == 16384);
            Object value$iv5 = $composer2.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.INSTANCE.getEmpty()) {
                i = 0;
                value$iv5 = new Function1() { // from class: com.openminis.app.webapp.WebAppActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebAppActivity.WebAppHost$lambda$21$lambda$20$lambda$19(this.f$0, file, function2, toolbarVisible$delegate, interactionTick$delegate, webViewState$delegate, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
            } else {
                i = 0;
            }
            r3.endReplaceGroup();
            AndroidView_androidKt.AndroidView((Function1) value$iv5, modifierFillMaxSize$default, null, r3, 48, 4);
            float topInset = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, $composer2, 6), $composer2, i).getTop();
            boolean zWebAppHost$lambda$8 = WebAppHost$lambda$8(toolbarVisible$delegate);
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, i, null, 6, null), 0.0f, 2, null);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, i, null, 6, null), 0.0f, 2, null);
            Modifier modifierAlign = r40.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter());
            float other$iv = Dp.m7946constructorimpl(12);
            AnimatedVisibilityKt.AnimatedVisibility(zWebAppHost$lambda$8, PaddingKt.m839paddingqDBjuR0$default(modifierAlign, 0.0f, Dp.m7946constructorimpl(topInset + other$iv), 0.0f, 0.0f, 13, null), enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(712781018, true, new WebAppActivity$WebAppHost$2$2(this, function0, function1, context, file, fullscreen$delegate, toolbarVisible$delegate, interactionTick$delegate, webViewState$delegate), $composer2, 54), $composer2, 200064, 16);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.webapp.WebAppActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebAppActivity.WebAppHost$lambda$22(this.f$0, file, initialFullscreen, function1, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WebAppHost$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebAppHost$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WebAppHost$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebAppHost$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int WebAppHost$lambda$11(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebAppHost$lambda$12(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView WebAppHost$lambda$14(MutableState<WebView> mutableState) {
        MutableState<WebView> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView WebAppHost$lambda$21$lambda$20$lambda$19(WebAppActivity this$0, File $file, Function1 $onWebViewReady, final MutableState $toolbarVisible$delegate, final MutableState $interactionTick$delegate, MutableState $webViewState$delegate, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WebView wv = new WebView(ctx);
        CookieManager $this$WebAppHost_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2417 = CookieManager.getInstance();
        $this$WebAppHost_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2417.setAcceptCookie(false);
        $this$WebAppHost_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2417.setAcceptThirdPartyCookies(wv, false);
        this$0.configureWebView(wv);
        wv.setOnTouchListener(new View.OnTouchListener() { // from class: com.openminis.app.webapp.WebAppActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return WebAppActivity.WebAppHost$lambda$21$lambda$20$lambda$19$lambda$18($toolbarVisible$delegate, $interactionTick$delegate, view, motionEvent);
            }
        });
        this$0.loadHtml(wv, $file);
        $onWebViewReady.invoke(wv);
        $webViewState$delegate.setValue(wv);
        return wv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WebAppHost$lambda$21$lambda$20$lambda$19$lambda$18(MutableState $toolbarVisible$delegate, MutableState $interactionTick$delegate, View view, MotionEvent ev) {
        if (ev.getActionMasked() == 0) {
            WebAppHost$lambda$9($toolbarVisible$delegate, true);
            WebAppHost$lambda$12($interactionTick$delegate, WebAppHost$lambda$11($interactionTick$delegate) + 1);
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FloatingToolbar(final boolean fullscreen, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1765445308);
        ComposerKt.sourceInformation($composer2, "C(FloatingToolbar)P(!2,5!1,4)362@15109L2061:WebAppActivity.kt#1l2y65");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(fullscreen) ? 4 : 2;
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
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1765445308, $dirty2, -1, "com.openminis.app.webapp.WebAppActivity.FloatingToolbar (WebAppActivity.kt:361)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(companion, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(28))), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(0));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -41105875, "C372@15519L268,379@15800L272,386@16126L449,386@16085L490,397@16588L268,404@16869L291:WebAppActivity.kt#1l2y65");
            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$WebAppActivityKt.INSTANCE.m12786getLambda4$app_githubDebug(), $composer2, (($dirty2 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            IconButtonKt.IconButton(function4, null, false, null, null, ComposableSingletons$WebAppActivityKt.INSTANCE.m12787getLambda5$app_githubDebug(), $composer2, (($dirty2 >> 15) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            IconButtonKt.IconButton(function1, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(2145675189, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.webapp.WebAppActivity$FloatingToolbar$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C390@16323L179,387@16144L417:WebAppActivity.kt#1l2y65");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2145675189, $changed2, -1, "com.openminis.app.webapp.WebAppActivity.FloatingToolbar.<anonymous>.<anonymous> (WebAppActivity.kt:387)");
                        }
                        IconKt.m2682Iconww6aTOc(fullscreen ? FullscreenExitKt.getFullscreenExit(Icons.Outlined.INSTANCE) : FullscreenKt.getFullscreen(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(fullscreen ? R.string.webapp_action_exit_fullscreen : R.string.webapp_action_fullscreen, $composer3, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), $composer3, 3072, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            IconButtonKt.IconButton(function3, null, false, null, null, ComposableSingletons$WebAppActivityKt.INSTANCE.m12788getLambda6$app_githubDebug(), $composer2, (($dirty2 >> 12) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            IconButtonKt.IconButton(function2, null, false, null, null, ComposableSingletons$WebAppActivityKt.INSTANCE.m12789getLambda7$app_githubDebug(), $composer2, (($dirty2 >> 9) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.webapp.WebAppActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebAppActivity.FloatingToolbar$lambda$24(this.f$0, fullscreen, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openInExternalBrowser(Context context, File file) {
        Uri uri = stagedShareUri(context, file);
        if (uri == null) {
            Toast.makeText(context, R.string.webapp_no_browser_app, 0).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "text/html");
        intent.addFlags(268435457);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            AppLogger.INSTANCE.warning(this.logTag, "No browser app for WebApp preview: " + e.getMessage());
            Toast.makeText(context, R.string.webapp_no_browser_app, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shareWebAppFile(Context context, File file) {
        Uri uri = stagedShareUri(context, file);
        if (uri == null) {
            Toast.makeText(context, R.string.webapp_no_browser_app, 0).show();
            return;
        }
        Intent send = new Intent("android.intent.action.SEND");
        send.setType("text/html");
        send.putExtra("android.intent.extra.STREAM", uri);
        send.addFlags(1);
        Intent chooser = Intent.createChooser(send, context.getString(R.string.webapp_share_chooser_title));
        chooser.addFlags(268435456);
        try {
            context.startActivity(chooser);
        } catch (ActivityNotFoundException e) {
            AppLogger.INSTANCE.warning(this.logTag, "Share chooser failed: " + e.getMessage());
        }
    }

    private final Uri stagedShareUri(Context context, File file) {
        try {
            File $this$stagedShareUri_u24lambda_u2430 = new File(context.getCacheDir(), "share");
            $this$stagedShareUri_u24lambda_u2430.mkdirs();
            String nameWithoutExtension = FilesKt.getNameWithoutExtension(file);
            if (StringsKt.isBlank(nameWithoutExtension)) {
                nameWithoutExtension = "webapp";
            }
            String stem = nameWithoutExtension;
            File staged = new File($this$stagedShareUri_u24lambda_u2430, stem + ".html");
            FilesKt.copyTo$default(file, staged, true, 0, 4, null);
            return FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", staged);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(this.logTag, "FileProvider staging failed: " + t.getMessage());
            return null;
        }
    }

    private final void configureWebView(WebView webView) {
        WebSettings $this$configureWebView_u24lambda_u2432 = webView.getSettings();
        $this$configureWebView_u24lambda_u2432.setJavaScriptEnabled(true);
        $this$configureWebView_u24lambda_u2432.setDomStorageEnabled(true);
        $this$configureWebView_u24lambda_u2432.setAllowFileAccess(false);
        $this$configureWebView_u24lambda_u2432.setAllowContentAccess(false);
        $this$configureWebView_u24lambda_u2432.setAllowFileAccessFromFileURLs(false);
        $this$configureWebView_u24lambda_u2432.setAllowUniversalAccessFromFileURLs(false);
        $this$configureWebView_u24lambda_u2432.setMediaPlaybackRequiresUserGesture(false);
    }

    private final void loadHtml(WebView webView, File file) {
        File parent = file.getParentFile();
        if (parent == null) {
            WebAppActivity $this$loadHtml_u24lambda_u2433 = this;
            $this$loadHtml_u24lambda_u2433.renderSourceMissing(null);
            return;
        }
        final WebViewAssetLoader loader = new WebViewAssetLoader.Builder().addPathHandler("/", new WebViewAssetLoader.InternalStoragePathHandler(this, parent)).build();
        Intrinsics.checkNotNullExpressionValue(loader, "build(...)");
        webView.setWebViewClient(new WebViewClient() { // from class: com.openminis.app.webapp.WebAppActivity.loadHtml.1
            @Override // android.webkit.WebViewClient
            public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                if (handler != null) {
                    if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                        return;
                    }
                }
                super.onReceivedHttpAuthRequest(view, handler, host, realm);
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                boolean handled = WebViewRenderProcess.INSTANCE.handle("WebAppActivity", detail);
                WebAppActivity webAppActivity = WebAppActivity.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AnonymousClass1 anonymousClass1 = this;
                    webAppActivity.finish();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return handled;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                return loader.shouldInterceptRequest(request.getUrl());
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String scheme;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                Uri url = request.getUrl();
                if (url == null) {
                    return true;
                }
                String scheme2 = url.getScheme();
                String lowerCase = null;
                if (scheme2 != null) {
                    scheme = scheme2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(scheme, "toLowerCase(...)");
                } else {
                    scheme = null;
                }
                String host = url.getHost();
                if (host != null) {
                    lowerCase = host.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                String host2 = lowerCase;
                if ((Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTPS) && Intrinsics.areEqual(host2, "appassets.androidplatform.net")) || Intrinsics.areEqual(scheme, Routes.ABOUT)) {
                    return false;
                }
                AppLogger.INSTANCE.info(WebAppActivity.this.logTag, "Blocked external navigation: " + url);
                Toast.makeText(WebAppActivity.this, R.string.webapp_external_nav_blocked, 0).show();
                return true;
            }
        });
        String url = "https://appassets.androidplatform.net/" + file.getName();
        webView.loadUrl(url);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        WebView $this$onDestroy_u24lambda_u2434 = this.webViewRef;
        if ($this$onDestroy_u24lambda_u2434 != null) {
            $this$onDestroy_u24lambda_u2434.stopLoading();
            ViewParent parent = $this$onDestroy_u24lambda_u2434.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView($this$onDestroy_u24lambda_u2434);
            }
            $this$onDestroy_u24lambda_u2434.destroy();
        }
        this.webViewRef = null;
        super.onDestroy();
    }
}
