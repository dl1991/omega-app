package com.openminis.app;

import android.app.AlertDialog;
import android.app.Application;
import android.app.LocaleManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.a11y.StillFrameRead;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.omegabot.core.OmegaControl;
import com.omegabot.core.OmegaImageGenDemo;
import com.omegabot.core.OmegaPhoneDemo;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.OmegaProactiveService;
import com.omegabot.core.OmegaPromptEscalator;
import com.omegabot.core.ProactiveEngine;
import com.omegabot.core.SandboxDoctor;
import com.omegabot.ui.OmegaActivityPanelKt;
import com.omegabot.ui.OmegaPrefs;
import com.omegabot.ui.OmegaRoutes;
import com.omegabot.ui.OmegaSandboxInstallKt;
import com.omegabot.ui.OmegaShellDebug;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaWindow;
import com.openminis.app.accessibility.AccessibilityRecoveryManager;
import com.openminis.app.crash.CrashFrequencyDetector;
import com.openminis.app.data.db.DatabaseVersionGuard;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.debug.DebugRPCHandler;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import com.openminis.app.deeplink.DeepLinkHandler;
import com.openminis.app.i18n.LocaleWrap;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.gateway.GatewayDemo;
import com.openminis.app.mibot.mail.MailDemo;
import com.openminis.app.mibot.vault.AutoKeyDemo;
import com.openminis.app.mibot.vault.ConnectUiKt;
import com.openminis.app.mibot.vault.OAuthPkce;
import com.openminis.app.mibot.vault.VaultBrokerKt;
import com.openminis.app.mibot.vault.VaultStore;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.ui.NewerDatabaseGuidanceScreenKt;
import com.openminis.app.ui.chat.OffloadPermissionDialogKt;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.GlassDemo;
import com.openminis.app.ui.glass.GlassPrefs;
import com.openminis.app.ui.glass.GlassSettings;
import com.openminis.app.ui.navigation.AppNavigationKt;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import com.openminis.app.ui.settings.ConfigConfirmDialogKt;
import com.openminis.app.ui.settings.NetworkAlertBannerKt;
import com.openminis.app.ui.settings.SubAgentsScreenKt;
import com.openminis.app.ui.theme.ThemeKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u0014H\u0014J\b\u0010\u001f\u001a\u00020\u0014H\u0014J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\nH\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\u0012\u0010%\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010'\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000fH\u0014J\u0012\u0010)\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\nH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r0\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006.²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u000200X\u008a\u008e\u0002"}, d2 = {"Lcom/openminis/app/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "navController", "Landroidx/navigation/NavHostController;", "currentChatSessionId", "", "restoredChatSessionId", "hasResumedFromBackground", "", "permissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "settingsLauncher", "Landroid/content/Intent;", "pendingCrashZip", "Ljava/io/File;", "pendingCrashSaveOnClosed", "Lkotlin/Function0;", "", "attachBaseContext", "newBase", "Landroid/content/Context;", "finishAndRestartProcess", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onStart", "onDestroy", "applyKeepScreenAwakeFlag", "hasActiveSession", "applySavedLanguage", "promptFlagJob", "Lkotlinx/coroutines/Job;", "applyPromptWindowFlags", "intent", "applyCiExtras", "onNewIntent", "handleDeepLink", "uri", "Landroid/net/Uri;", "onWindowFocusChanged", "hasFocus", "app_githubDebug", "themeMode", "", "appBaseLevel"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;
    private String currentChatSessionId;
    private boolean hasResumedFromBackground;
    private NavHostController navController;
    private Function0<Unit> pendingCrashSaveOnClosed;
    private File pendingCrashZip;
    private ActivityResultLauncher<String[]> permissionLauncher;
    private Job promptFlagJob;
    private String restoredChatSessionId;
    private ActivityResultLauncher<Intent> settingsLauncher;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(LocaleWrap.INSTANCE.wrap(newBase));
    }

    private final void finishAndRestartProcess() {
        try {
            Toast.makeText(this, getString(R.string.crash_safe_mode_restart_needed), 1).show();
        } catch (Throwable t) {
            Log.w("MainActivity", "restart toast failed: " + t.getMessage());
        }
        finish();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.finishAndRestartProcess$lambda$0();
            }
        }, StillFrameRead.STILL_CAP_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishAndRestartProcess$lambda$0() {
        Process.killProcess(Process.myPid());
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        DeepLinkAction.Unknown explicitDeepLink;
        String it;
        super.onCreate(savedInstanceState);
        try {
            Result.Companion companion = Result.INSTANCE;
            MainActivity $this$onCreate_u24lambda_u241 = this;
            OmegaControl.INSTANCE.init($this$onCreate_u24lambda_u241);
            OmegaPlanner.INSTANCE.init($this$onCreate_u24lambda_u241);
            ProactiveEngine.INSTANCE.init($this$onCreate_u24lambda_u241);
            if (ProactiveEngine.INSTANCE.enabled($this$onCreate_u24lambda_u241)) {
                OmegaProactiveService.INSTANCE.m9035startIoAF18A($this$onCreate_u24lambda_u241);
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        applyPromptWindowFlags(getIntent());
        applyCiExtras(getIntent());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            MainActivity $this$onCreate_u24lambda_u243 = this;
            Application application = $this$onCreate_u24lambda_u243.getApplication();
            final MinisApp minisApp = application instanceof MinisApp ? (MinisApp) application : null;
            SandboxDoctor.prewarm$default(SandboxDoctor.INSTANCE, $this$onCreate_u24lambda_u243, 0L, 2, null);
            SandboxDoctor.INSTANCE.startWatchdog($this$onCreate_u24lambda_u243, new Function0() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(MainActivity.onCreate$lambda$3$lambda$2(minisApp));
                }
            });
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        boolean z = false;
        if (BuildConfig.DEBUG) {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("glass_demo", false)) {
                GlassDemo.INSTANCE.setEnabled(true);
            }
        }
        if (BuildConfig.DEBUG) {
            SharedPreferences ciPrefs = getSharedPreferences(AppearanceScreenKt.PREF_APPEARANCE, 0);
            Intent intent2 = getIntent();
            if (intent2 != null && (it = intent2.getStringExtra("ci_lang")) != null) {
                ciPrefs.edit().putString(AppearanceScreenKt.KEY_LANGUAGE, it).commit();
                if (Build.VERSION.SDK_INT >= 33) {
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        MainActivity $this$onCreate_u24lambda_u245_u24lambda_u244 = this;
                        LocaleManager localeManager = (LocaleManager) $this$onCreate_u24lambda_u245_u24lambda_u244.getSystemService(LocaleManager.class);
                        if (localeManager != null) {
                            localeManager.setApplicationLocales(LocaleList.forLanguageTags(it));
                        }
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                }
            }
            Intent intent3 = getIntent();
            if (intent3 != null && intent3.hasExtra("ci_theme")) {
                ciPrefs.edit().putInt(AppearanceScreenKt.KEY_THEME_MODE, getIntent().getIntExtra("ci_theme", 0)).commit();
            }
            Intent intent4 = getIntent();
            if (intent4 != null && intent4.getBooleanExtra("ci_vault_demo", false)) {
                z = true;
            }
            if (z) {
                VaultStore.INSTANCE.seedDemo(this);
                GatewayDemo.INSTANCE.seed(this);
                MailDemo.INSTANCE.setEnabled(true);
                AutoKeyDemo.INSTANCE.setEnabled(true);
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    MainActivity $this$onCreate_u24lambda_u246 = this;
                    MailDemo.INSTANCE.seed($this$onCreate_u24lambda_u246);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    MainActivity $this$onCreate_u24lambda_u247 = this;
                    AutoKeyDemo.INSTANCE.seed($this$onCreate_u24lambda_u247);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
            }
        }
        final ActivityResultLauncher crashSaveLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.onCreate$lambda$11(this.f$0, (ActivityResult) obj);
            }
        });
        Application application2 = getApplication();
        MinisApp minisApp2 = application2 instanceof MinisApp ? (MinisApp) application2 : null;
        if (minisApp2 != null && minisApp2.getDbVersionDecision() == DatabaseVersionGuard.Decision.SHOW_NEWER_DB_GUIDANCE) {
            Log.w("MainActivity", "showing newer-database guidance screen");
            ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1147441389, true, new AnonymousClass6()), 1, null);
            return;
        }
        if (minisApp2 == null || !minisApp2.getSubsystemsInitialized()) {
            Log.w("MainActivity", "app subsystems not initialized (safeMode=" + CrashFrequencyDetector.isSafeMode() + ") — showing crash share dialog and finishing");
            CrashFrequencyDetector.INSTANCE.maybeShowOnActivity(this, new Function0() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.onCreate$lambda$12(this.f$0);
                }
            }, new Function2() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivity.onCreate$lambda$14(this.f$0, crashSaveLauncher, (File) obj, (Function0) obj2);
                }
            });
            return;
        }
        if (savedInstanceState == null || (string = savedInstanceState.getString("minis.current_chat_session_id")) == null || CrashFrequencyDetector.shouldForceHomeOnLaunch(this)) {
            string = null;
        }
        this.restoredChatSessionId = string;
        this.permissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.onCreate$lambda$17((Map) obj);
            }
        });
        this.settingsLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda9
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                Intrinsics.checkNotNullParameter((ActivityResult) obj, "it");
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C138812(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C138913(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass14(null), 3, null);
        applySavedLanguage();
        ShareCoordinator.INSTANCE.processPendingShare(this);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass15(null), 3, null);
        DebugRPCHandler.INSTANCE.setCurrentActivity(new WeakReference<>(this));
        Application application3 = getApplication();
        MinisApp app = application3 instanceof MinisApp ? (MinisApp) application3 : null;
        if (app == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        OAuthPkce oAuthPkce = OAuthPkce.INSTANCE;
        Intent intent5 = getIntent();
        boolean pkceCallback = oAuthPkce.onDeepLink(intent5 != null ? intent5.getData() : null);
        if (pkceCallback) {
            explicitDeepLink = DeepLinkAction.Unknown.INSTANCE;
        } else {
            DeepLinkHandler deepLinkHandler = DeepLinkHandler.INSTANCE;
            Intent intent6 = getIntent();
            explicitDeepLink = deepLinkHandler.parse(intent6 != null ? intent6.getData() : null);
        }
        DeepLinkAction launchDeepLink = explicitDeepLink;
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1855710752, true, new AnonymousClass16(app, launchDeepLink)), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$3$lambda$2(MinisApp $minisApp) {
        return ($minisApp != null && $minisApp.isAppForeground()) || !SessionActivityTracker.INSTANCE.getProcessingSessions().getValue().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[PHI: r0
      0x00ca: PHI (r0v5 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r0v4 kotlin.jvm.functions.Function0<kotlin.Unit>), (r0v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:41:0x00c8, B:24:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.Unit] */
    public static final void onCreate$lambda$11(MainActivity this$0, ActivityResult result) {
        Function0<Unit> function0;
        String str = "MainActivity";
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        Uri targetUri = data != null ? data.getData() : null;
        File zip = this$0.pendingCrashZip;
        this$0.pendingCrashZip = null;
        if (result.getResultCode() != -1 || targetUri == null || zip == null) {
            Function0<Unit> function1 = this$0.pendingCrashSaveOnClosed;
            if (function1 != null) {
                function1.invoke();
            }
            this$0.pendingCrashSaveOnClosed = null;
            return;
        }
        try {
            OutputStream outputStreamOpenOutputStream = this$0.getContentResolver().openOutputStream(targetUri);
            if (outputStreamOpenOutputStream != null) {
                OutputStream outputStream = outputStreamOpenOutputStream;
                try {
                    OutputStream out = outputStream;
                    FileInputStream fileInputStream = new FileInputStream(zip);
                    try {
                        FileInputStream input = fileInputStream;
                        ByteStreamsKt.copyTo$default(input, out, 0, 2, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                        CloseableKt.closeFinally(outputStream, null);
                        try {
                            Intent view = new Intent("android.intent.action.VIEW");
                            view.setDataAndType(targetUri, "application/zip");
                            view.addFlags(1);
                            view.addFlags(268435456);
                            this$0.startActivity(view);
                            str = Unit.INSTANCE;
                        } catch (Throwable t) {
                            Integer.valueOf(Log.w("MainActivity", "ACTION_VIEW after save failed: " + t.getMessage()));
                        }
                        function0 = this$0.pendingCrashSaveOnClosed;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(outputStream, th3);
                        throw th4;
                    }
                }
            } else {
                throw new IOException("openOutputStream returned null");
            }
        } catch (Throwable t2) {
            try {
                Log.w(str, "crash zip save failed: " + t2.getMessage());
                function0 = this$0.pendingCrashSaveOnClosed;
                if (function0 != null) {
                    function0.invoke();
                }
            } finally {
                Function0<Unit> function2 = this$0.pendingCrashSaveOnClosed;
                if (function2 != null) {
                    function2.invoke();
                }
                this$0.pendingCrashSaveOnClosed = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$6, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MainActivity this$0) {
            this$0.finishAndRemoveTask();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C304@15730L25,304@15693L63:MainActivity.kt#xf6kjs");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1147441389, $changed, -1, "com.openminis.app.MainActivity.onCreate.<anonymous> (MainActivity.kt:304)");
            }
            $composer.startReplaceGroup(513958403);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(MainActivity.this);
            final MainActivity mainActivity = MainActivity.this;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.MainActivity$onCreate$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.AnonymousClass6.invoke$lambda$1$lambda$0(mainActivity);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            NewerDatabaseGuidanceScreenKt.NewerDatabaseGuidanceScreen((Function0) it$iv, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12(MainActivity this$0) {
        this$0.finishAndRestartProcess();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$14(MainActivity this$0, ActivityResultLauncher $crashSaveLauncher, File zip, Function0 onSaveDone) {
        Intrinsics.checkNotNullParameter(zip, "zip");
        Intrinsics.checkNotNullParameter(onSaveDone, "onSaveDone");
        this$0.pendingCrashZip = zip;
        this$0.pendingCrashSaveOnClosed = onSaveDone;
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/zip");
        intent.putExtra("android.intent.extra.TITLE", zip.getName());
        try {
            $crashSaveLauncher.launch(intent);
        } catch (Throwable t) {
            Log.w("MainActivity", "CREATE_DOCUMENT launch failed: " + t.getMessage());
            this$0.pendingCrashZip = null;
            this$0.pendingCrashSaveOnClosed = null;
            onSaveDone.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$17(Map results) {
        boolean z;
        Intrinsics.checkNotNullParameter(results, "results");
        boolean z2 = false;
        if (!results.isEmpty()) {
            Iterable $this$all$iv = results.values();
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it = $this$all$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        boolean it2 = ((Boolean) element$iv).booleanValue();
                        if (!it2) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                z2 = true;
            }
        }
        boolean allGranted = z2;
        OffloadPermissionManager.INSTANCE.respondToAndroidPermission(allGranted);
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$12, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$onCreate$12", f = "MainActivity.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
    static final class C138812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C138812(Continuation<? super C138812> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new C138812(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C138812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowFilterNotNull = FlowKt.filterNotNull(OffloadPermissionManager.INSTANCE.getPendingAndroidPermission());
                    final MainActivity mainActivity = MainActivity.this;
                    this.label = 1;
                    if (flowFilterNotNull.collect(new FlowCollector() { // from class: com.openminis.app.MainActivity.onCreate.12.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((OffloadPermissionManager.AndroidPermissionRequest) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(OffloadPermissionManager.AndroidPermissionRequest req, Continuation<? super Unit> continuation) {
                            boolean z;
                            String permission;
                            MainActivity mainActivity2;
                            Iterable $this$any$iv = req.getPermissions();
                            MainActivity mainActivity3 = mainActivity;
                            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                Iterator<T> it = $this$any$iv.iterator();
                                do {
                                    if (it.hasNext()) {
                                        Object element$iv = it.next();
                                        permission = (String) element$iv;
                                        mainActivity2 = mainActivity3;
                                        z = true;
                                    } else {
                                        z = false;
                                        break;
                                    }
                                } while (!((ContextCompat.checkSelfPermission(mainActivity2, permission) == 0 || ActivityCompat.shouldShowRequestPermissionRationale(mainActivity3, permission) || !OffloadPermissionManager.INSTANCE.hasAskedForPermission(mainActivity2, permission)) ? false : true));
                            } else {
                                z = false;
                            }
                            boolean permanentlyDenied = z;
                            if (permanentlyDenied) {
                                OffloadPermissionManager.INSTANCE.respondToAndroidPermission(OffloadPermissionManager.AndroidPermissionResult.DENIED);
                            } else {
                                for (String p : req.getPermissions()) {
                                    OffloadPermissionManager.INSTANCE.markPermissionAsked(mainActivity, p);
                                }
                                ActivityResultLauncher activityResultLauncher = mainActivity.permissionLauncher;
                                if (activityResultLauncher == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("permissionLauncher");
                                    activityResultLauncher = null;
                                }
                                Collection $this$toTypedArray$iv = req.getPermissions();
                                activityResultLauncher.launch($this$toTypedArray$iv.toArray(new String[0]));
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$13, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$onCreate$13", f = "MainActivity.kt", i = {}, l = {418}, m = "invokeSuspend", n = {}, s = {})
    static final class C138913 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C138913(Continuation<? super C138913> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new C138913(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C138913) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Ref.ObjectRef shown = new Ref.ObjectRef();
                    this.label = 1;
                    if (OffloadPermissionManager.INSTANCE.getPendingSettingsGate().collect(new AnonymousClass1(shown, MainActivity.this), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$13$1, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ Ref.ObjectRef<AlertDialog> $shown;
            final /* synthetic */ MainActivity this$0;

            AnonymousClass1(Ref.ObjectRef<AlertDialog> objectRef, MainActivity mainActivity) {
                this.$shown = objectRef;
                this.this$0 = mainActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((OffloadPermissionManager.SettingsGateRequest) value, (Continuation<? super Unit>) $completion);
            }

            public final Object emit(final OffloadPermissionManager.SettingsGateRequest settingsGateRequest, Continuation<? super Unit> continuation) {
                AlertDialog alertDialog = this.$shown.element;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                this.$shown.element = null;
                if (settingsGateRequest == null) {
                    return Unit.INSTANCE;
                }
                Ref.ObjectRef<AlertDialog> objectRef = this.$shown;
                AlertDialog.Builder cancelable = new AlertDialog.Builder(this.this$0).setTitle(settingsGateRequest.getTitle()).setMessage(settingsGateRequest.getMessage()).setCancelable(false);
                String positiveLabel = settingsGateRequest.getPositiveLabel();
                final MainActivity mainActivity = this.this$0;
                objectRef.element = (T) cancelable.setPositiveButton(positiveLabel, new DialogInterface.OnClickListener() { // from class: com.openminis.app.MainActivity$onCreate$13$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MainActivity.C138913.AnonymousClass1.emit$lambda$1(settingsGateRequest, mainActivity, dialogInterface, i);
                    }
                }).setNegativeButton(settingsGateRequest.getNegativeLabel(), new DialogInterface.OnClickListener() { // from class: com.openminis.app.MainActivity$onCreate$13$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MainActivity.C138913.AnonymousClass1.emit$lambda$2(settingsGateRequest, dialogInterface, i);
                    }
                }).show();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1(OffloadPermissionManager.SettingsGateRequest $gate, MainActivity this$0, DialogInterface d, int i) {
                d.dismiss();
                if (!OffloadPermissionManager.INSTANCE.respondToSettingsGate($gate, OffloadPermissionManager.SettingsGateDecision.OPEN)) {
                    return;
                }
                Intent intent = new Intent($gate.getSettingsAction());
                ActivityResultLauncher activityResultLauncher = null;
                if ($gate.getRequiresPackageUri()) {
                    intent.setData(Uri.fromParts(MainScreenWatch.KEY_PACKAGE, this$0.getPackageName(), null));
                }
                intent.addFlags(268435456);
                try {
                    ActivityResultLauncher activityResultLauncher2 = this$0.settingsLauncher;
                    if (activityResultLauncher2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsLauncher");
                    } else {
                        activityResultLauncher = activityResultLauncher2;
                    }
                    activityResultLauncher.launch(intent);
                } catch (Throwable th) {
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$2(OffloadPermissionManager.SettingsGateRequest $gate, DialogInterface d, int i) {
                d.dismiss();
                OffloadPermissionManager.INSTANCE.respondToSettingsGate($gate, OffloadPermissionManager.SettingsGateDecision.CANCEL);
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$14, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$onCreate$14", f = "MainActivity.kt", i = {}, l = {469}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass14 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass14(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass14) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.filterNotNull(AccessibilityRecoveryManager.INSTANCE.getPendingPrompt()).collect(new AnonymousClass1(MainActivity.this), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$14$1, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ MainActivity this$0;

            AnonymousClass1(MainActivity mainActivity) {
                this.this$0 = mainActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((AccessibilityRecoveryManager.RepairPrompt) value, (Continuation<? super Unit>) $completion);
            }

            public final Object emit(AccessibilityRecoveryManager.RepairPrompt prompt, Continuation<? super Unit> continuation) {
                AlertDialog.Builder b = new AlertDialog.Builder(this.this$0).setTitle(this.this$0.getString(R.string.a11y_repair_dialog_title)).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.openminis.app.MainActivity$onCreate$14$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        MainActivity.AnonymousClass14.AnonymousClass1.emit$lambda$0(dialogInterface);
                    }
                }).setNegativeButton(R.string.a11y_repair_cancel, new DialogInterface.OnClickListener() { // from class: com.openminis.app.MainActivity$onCreate$14$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MainActivity.AnonymousClass14.AnonymousClass1.emit$lambda$1(dialogInterface, i);
                    }
                });
                if (prompt.getShizukuAvailable()) {
                    b.setMessage(this.this$0.getString(R.string.a11y_repair_dialog_message_shizuku)).setPositiveButton(R.string.a11y_repair_action_repair, new DialogInterface.OnClickListener() { // from class: com.openminis.app.MainActivity$onCreate$14$1$$ExternalSyntheticLambda2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            MainActivity.AnonymousClass14.AnonymousClass1.emit$lambda$2(dialogInterface, i);
                        }
                    });
                } else {
                    AlertDialog.Builder message = b.setMessage(this.this$0.getString(R.string.a11y_repair_dialog_message_manual));
                    int i = R.string.a11y_repair_action_open_settings;
                    final MainActivity mainActivity = this.this$0;
                    message.setPositiveButton(i, new DialogInterface.OnClickListener() { // from class: com.openminis.app.MainActivity$onCreate$14$1$$ExternalSyntheticLambda3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            MainActivity.AnonymousClass14.AnonymousClass1.emit$lambda$4(mainActivity, dialogInterface, i2);
                        }
                    });
                }
                b.show();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$0(DialogInterface it) {
                AccessibilityRecoveryManager.INSTANCE.respond(AccessibilityRecoveryManager.Decision.CANCEL);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$1(DialogInterface d, int i) {
                d.dismiss();
                AccessibilityRecoveryManager.INSTANCE.respond(AccessibilityRecoveryManager.Decision.CANCEL);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$2(DialogInterface d, int i) {
                d.dismiss();
                AccessibilityRecoveryManager.INSTANCE.respond(AccessibilityRecoveryManager.Decision.REPAIR);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void emit$lambda$4(MainActivity this$0, DialogInterface d, int i) {
                d.dismiss();
                try {
                    Intent $this$emit_u24lambda_u244_u24lambda_u243 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                    $this$emit_u24lambda_u244_u24lambda_u243.addFlags(268435456);
                    this$0.startActivity($this$emit_u24lambda_u244_u24lambda_u243);
                } catch (Throwable th) {
                }
                AccessibilityRecoveryManager.INSTANCE.respond(AccessibilityRecoveryManager.Decision.OPEN_SETTINGS);
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$15, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$onCreate$15", f = "MainActivity.kt", i = {}, l = {549}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass15(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass15) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<Set<String>> activeSessions = SessionActivityTracker.INSTANCE.getActiveSessions();
                    final MainActivity mainActivity = MainActivity.this;
                    this.label = 1;
                    if (activeSessions.collect(new FlowCollector() { // from class: com.openminis.app.MainActivity.onCreate.15.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Set<String>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                            mainActivity.applyKeepScreenAwakeFlag(!set.isEmpty());
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$16, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass16 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MinisApp $app;
        final /* synthetic */ DeepLinkAction $launchDeepLink;

        AnonymousClass16(MinisApp minisApp, DeepLinkAction deepLinkAction) {
            this.$app = minisApp;
            this.$launchDeepLink = deepLinkAction;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            boolean zIsSystemInDarkTheme;
            ComposerKt.sourceInformation($composer, "C577@30679L37,578@30746L63,579@30842L66,581@30946L706,581@30922L730,605@32194L16,606@32240L2221,606@32229L2232,639@34514L61,640@34593L16,641@34710L4825,641@34636L4899:MainActivity.kt#xf6kjs");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1855710752, $changed, -1, "com.openminis.app.MainActivity.onCreate.<anonymous> (MainActivity.kt:577)");
            }
            $composer.startReplaceGroup(514436783);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            MainActivity mainActivity = MainActivity.this;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = AppearanceScreenKt.getAppearancePrefs(mainActivity);
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final SharedPreferences prefs = (SharedPreferences) it$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(514438953);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(AppearanceScreenKt.KEY_THEME_MODE, 0));
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableIntState themeMode$delegate = (MutableIntState) it$iv2;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(514442028);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(prefs.getInt(AppearanceScreenKt.KEY_FONT_APP_BASE, 0));
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableIntState appBaseLevel$delegate = (MutableIntState) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(514445996);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(MainActivity.this) | $composer.changedInstance(prefs);
            final MainActivity mainActivity2 = MainActivity.this;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.MainActivity$onCreate$16$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivity.AnonymousClass16.invoke$lambda$10$lambda$9(prefs, mainActivity2, themeMode$delegate, appBaseLevel$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            EffectsKt.DisposableEffect(prefs, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer, 0);
            int iInvoke$lambda$2 = invoke$lambda$2(themeMode$delegate);
            $composer.startReplaceGroup(514468973);
            ComposerKt.sourceInformation($composer, "598@31778L21");
            switch (iInvoke$lambda$2) {
                case 1:
                    zIsSystemInDarkTheme = false;
                    break;
                case 2:
                    zIsSystemInDarkTheme = true;
                    break;
                default:
                    zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme($composer, 0);
                    break;
            }
            $composer.endReplaceGroup();
            final boolean darkTheme = zIsSystemInDarkTheme;
            float fontScale = AppearanceScreenKt.fontScaleForLevel(invoke$lambda$5(appBaseLevel$delegate));
            OmegaPrefs.INSTANCE.init(MainActivity.this);
            final OmegaSkin omegaSkinNow = (OmegaSkin) SnapshotStateKt.collectAsState(OmegaPrefs.INSTANCE.getSkin(), null, $composer, 0, 1).getValue();
            $composer.startReplaceGroup(514488919);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(MainActivity.this) | $composer.changed(omegaSkinNow) | $composer.changed(darkTheme);
            final MainActivity mainActivity3 = MainActivity.this;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.MainActivity$onCreate$16$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivity.AnonymousClass16.invoke$lambda$13$lambda$12(mainActivity3, omegaSkinNow, darkTheme);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            EffectsKt.SideEffect((Function0) it$iv5, $composer, 0);
            $composer.startReplaceGroup(514559527);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            MainActivity mainActivity4 = MainActivity.this;
            Object it$iv6 = $composer.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = GlassPrefs.INSTANCE.flow(mainActivity4);
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            final boolean mibotOn = ((GlassSettings) SnapshotStateKt.collectAsState((StateFlow) it$iv6, null, $composer, 0, 1).getValue()).getEnabled();
            final MainActivity mainActivity5 = MainActivity.this;
            final MinisApp minisApp = this.$app;
            final DeepLinkAction deepLinkAction = this.$launchDeepLink;
            ThemeKt.MinisTheme(darkTheme, fontScale, mibotOn, ComposableLambdaKt.rememberComposableLambda(-1390434749, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.MainActivity.onCreate.16.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.openminis.app.MainActivity$onCreate$16$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: MainActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ MinisApp $app;
                    final /* synthetic */ DeepLinkAction $launchDeepLink;
                    final /* synthetic */ MainActivity this$0;

                    AnonymousClass1(MainActivity mainActivity, MinisApp minisApp, DeepLinkAction deepLinkAction) {
                        this.this$0 = mainActivity;
                        this.$app = minisApp;
                        this.$launchDeepLink = deepLinkAction;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "C*644@34909L23,654@35554L1328,654@35522L1360,678@36900L495,696@37923L25,699@38050L37,701@38202L27,708@38667L18,709@38728L25,713@38952L37,721@39488L17:MainActivity.kt#xf6kjs");
                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-198588925, $changed, -1, "com.openminis.app.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:644)");
                            }
                            final NavHostController it = NavHostControllerKt.rememberNavController(new Navigator[0], $composer, 0);
                            this.this$0.navController = it;
                            $composer.startReplaceGroup(236106904);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.this$0) | $composer.changedInstance(it);
                            final MainActivity mainActivity = this.this$0;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.MainActivity$onCreate$16$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MainActivity.AnonymousClass16.AnonymousClass3.AnonymousClass1.invoke$lambda$3$lambda$2(mainActivity, it, (DisposableEffectScope) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            EffectsKt.DisposableEffect(it, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer, 0);
                            AppNavigationKt.AppNavigation(this.$app.getChatRepository(), this.$app.getProviderRepository(), this.$app.getEnvVarRepository(), this.$app.getSkillRepository(), this.$app.getMcpRepository(), this.$app.getMemoryRepository(), it, this.$launchDeepLink, $composer, 0, 0);
                            ConfigConfirmDialogKt.ConfigConfirmDialogHost($composer, 0);
                            OmegaActivityPanelKt.OmegaActivityPanelHost(it, $composer, 0);
                            OmegaSandboxInstallKt.OmegaSandboxInstallBanner($composer, 0);
                            VaultBrokerKt.VaultConfirmHost($composer, 0);
                            OffloadPermissionDialogKt.OffloadPermissionDialog($composer, 0);
                            NetworkAlertBannerKt.NetworkAlertBannerHost(it, $composer, 0);
                            ConnectUiKt.ConnectWebLayer($composer, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final DisposableEffectResult invoke$lambda$3$lambda$2(MainActivity this$0, NavHostController $navController, DisposableEffectScope DisposableEffect) {
                        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                        final Job job = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new MainActivity$onCreate$16$3$1$1$1$job$1($navController, this$0, null), 3, null);
                        return new DisposableEffectResult() { // from class: com.openminis.app.MainActivity$onCreate$16$3$1$invoke$lambda$3$lambda$2$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                        };
                    }
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C643@34871L4650,643@34842L4679:MainActivity.kt#xf6kjs");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1390434749, $changed2, -1, "com.openminis.app.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:643)");
                        }
                        FrostKt.FrostHost(mibotOn, ComposableLambdaKt.rememberComposableLambda(-198588925, true, new AnonymousClass1(mainActivity5, minisApp, deepLinkAction), $composer2, 54), $composer2, 48, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final int invoke$lambda$2(MutableIntState $themeMode$delegate) {
            MutableIntState $this$getValue$iv = $themeMode$delegate;
            return $this$getValue$iv.getIntValue();
        }

        private static final int invoke$lambda$5(MutableIntState $appBaseLevel$delegate) {
            MutableIntState $this$getValue$iv = $appBaseLevel$delegate;
            return $this$getValue$iv.getIntValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DisposableEffectResult invoke$lambda$10$lambda$9(final SharedPreferences $prefs, final MainActivity this$0, final MutableIntState $themeMode$delegate, final MutableIntState $appBaseLevel$delegate, DisposableEffectScope DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.MainActivity$onCreate$16$$ExternalSyntheticLambda0
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    MainActivity.AnonymousClass16.invoke$lambda$10$lambda$9$lambda$7(this$0, $themeMode$delegate, $appBaseLevel$delegate, sharedPreferences, str);
                }
            };
            $prefs.registerOnSharedPreferenceChangeListener(listener);
            return new DisposableEffectResult() { // from class: com.openminis.app.MainActivity$onCreate$16$invoke$lambda$10$lambda$9$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    $prefs.unregisterOnSharedPreferenceChangeListener(listener);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invoke$lambda$10$lambda$9$lambda$7(MainActivity this$0, MutableIntState $themeMode$delegate, MutableIntState $appBaseLevel$delegate, SharedPreferences sp, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 549040729:
                        if (key.equals(AppearanceScreenKt.KEY_THEME_MODE)) {
                            $themeMode$delegate.setIntValue(sp.getInt(AppearanceScreenKt.KEY_THEME_MODE, 0));
                            break;
                        }
                        break;
                    case 1421869087:
                        if (key.equals(AppearanceScreenKt.KEY_FONT_APP_BASE)) {
                            $appBaseLevel$delegate.setIntValue(sp.getInt(AppearanceScreenKt.KEY_FONT_APP_BASE, 0));
                            break;
                        }
                        break;
                    case 1780146553:
                        if (key.equals(AppearanceScreenKt.KEY_KEEP_SCREEN_AWAKE)) {
                            this$0.applyKeepScreenAwakeFlag(!SessionActivityTracker.INSTANCE.getActiveSessions().getValue().isEmpty());
                            break;
                        }
                        break;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(MainActivity this$0, OmegaSkin $omegaSkinNow, boolean $darkTheme) {
            SystemBarStyle barStyle;
            this$0.getWindow().setBackgroundDrawable(new ColorDrawable(OmegaWindow.INSTANCE.bg($omegaSkinNow)));
            if ($omegaSkinNow.getDark()) {
                barStyle = SystemBarStyle.INSTANCE.dark(0);
            } else {
                barStyle = SystemBarStyle.Companion.auto$default(SystemBarStyle.INSTANCE, 0, 0, null, 4, null);
            }
            EdgeToEdge.enable(this$0, barStyle, barStyle);
            WindowInsetsControllerCompat $this$invoke_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411 = WindowCompat.getInsetsController(this$0.getWindow(), this$0.getWindow().getDecorView());
            OmegaPrefs.INSTANCE.init(this$0);
            boolean omegaDark = GlassPrefs.INSTANCE.flow(this$0).getValue().getEnabled() ? OmegaPrefs.INSTANCE.getSkin().getValue().getDark() : $darkTheme;
            $this$invoke_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411.setAppearanceLightStatusBars(!omegaDark);
            $this$invoke_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411.setAppearanceLightNavigationBars(omegaDark ? false : true);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        String it = this.currentChatSessionId;
        if (it != null) {
            outState.putString("minis.current_chat_session_id", it);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (!this.hasResumedFromBackground) {
            this.hasResumedFromBackground = true;
        }
    }

    private static final Unit onStart$lambda$21(NavOptionsBuilder safeNavigate) {
        Intrinsics.checkNotNullParameter(safeNavigate, "$this$safeNavigate");
        safeNavigate.popUpTo(OmegaRoutes.HOME, new Function1() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.onStart$lambda$21$lambda$20((PopUpToBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStart$lambda$21$lambda$20(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        String it = this.currentChatSessionId;
        if (it != null) {
            SessionActivityTracker.INSTANCE.setAbsent(it);
        }
        this.currentChatSessionId = null;
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyKeepScreenAwakeFlag(boolean hasActiveSession) {
        boolean want = AppearanceScreenKt.keepScreenAwakeEnabled(this) && hasActiveSession;
        if (MainActivityKt.keepScreenOnNeedsChange(getWindow().getAttributes().flags, want)) {
            if (want) {
                getWindow().addFlags(128);
                AppLogger.INSTANCE.info("KeepScreenAwake", "screen-on lock acquired (active sessions present)");
            } else {
                getWindow().clearFlags(128);
                AppLogger.INSTANCE.info("KeepScreenAwake", "screen-on lock released (toggle=" + AppearanceScreenKt.keepScreenAwakeEnabled(this) + ", active=" + hasActiveSession + ")");
            }
        }
    }

    private final void applySavedLanguage() {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        String string = getSharedPreferences(AppearanceScreenKt.PREF_APPEARANCE, 0).getString(AppearanceScreenKt.KEY_LANGUAGE, "");
        String code = string != null ? string : "";
        LocaleManager localeManager = (LocaleManager) getSystemService(LocaleManager.class);
        if (localeManager == null) {
            return;
        }
        LocaleList desired = code.length() == 0 ? LocaleList.getEmptyLocaleList() : LocaleList.forLanguageTags(code);
        Intrinsics.checkNotNull(desired);
        if (!Intrinsics.areEqual(localeManager.getApplicationLocales().toLanguageTags(), desired.toLanguageTags())) {
            localeManager.setApplicationLocales(desired);
        }
    }

    private final void applyPromptWindowFlags(Intent intent) {
        boolean z = false;
        if (intent != null && intent.getBooleanExtra(OmegaPromptEscalator.EXTRA_PROMPT, false)) {
            z = true;
        }
        if (z) {
            if (Build.VERSION.SDK_INT >= 27) {
                setShowWhenLocked(true);
                setTurnScreenOn(true);
            }
            Job job = this.promptFlagJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.promptFlagJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$applyPromptWindowFlags$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$applyPromptWindowFlags$1", f = "MainActivity.kt", i = {}, l = {847}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<String> pending = OmegaPromptEscalator.INSTANCE.getPending();
                    final MainActivity mainActivity = MainActivity.this;
                    this.label = 1;
                    if (pending.collect(new FlowCollector() { // from class: com.openminis.app.MainActivity.applyPromptWindowFlags.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((String) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(String p, Continuation<? super Unit> continuation) {
                            if (p == null && Build.VERSION.SDK_INT >= 27) {
                                mainActivity.setShowWhenLocked(false);
                                mainActivity.setTurnScreenOn(false);
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v6 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r10v6 'element$iv' java.lang.Object) from 0x00d2: PHI (r10 I:??) = (r10v4 'element$iv' java.lang.Object), (r10v6 'element$iv' java.lang.Object) binds: [B:43:0x00d1, B:116:0x00d2] A[DONT_GENERATE, DONT_INLINE]
          (r10v6 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x00c3: CHECK_CAST (com.omegabot.core.OmegaEngine$Status) (r10v6 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private final void applyCiExtras(android.content.Intent r15) {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.MainActivity.applyCiExtras(android.content.Intent):void");
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$applyCiExtras$11, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$applyCiExtras$11", f = "MainActivity.kt", i = {}, l = {922, 927}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatRepository $repo;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(ChatRepository chatRepository, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$repo = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = MainActivity.this.new AnonymousClass11(this.$repo, continuation);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0051 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code duplicated, block: B:24:0x0079  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Throwable it;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MainActivity mainActivity = MainActivity.this;
                        ChatRepository chatRepository = this.$repo;
                        Result.Companion companion = Result.INSTANCE;
                        i = 0;
                        MainActivity$applyCiExtras$11$1$1 mainActivity$applyCiExtras$11$1$1 = new MainActivity$applyCiExtras$11$1$1(chatRepository, null);
                        MainActivity$applyCiExtras$11$1$2 mainActivity$applyCiExtras$11$1$2 = new MainActivity$applyCiExtras$11$1$2(chatRepository, null);
                        this.label = 1;
                        if (OmegaImageGenDemo.INSTANCE.run(mainActivity, mainActivity$applyCiExtras$11$1$1, mainActivity$applyCiExtras$11$1$2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 2;
                        if (DelayKt.delay(400L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        OmegaShellDebug.INSTANCE.getOpenChat().setValue(Boxing.boxBoolean(true));
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaImageCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    case 1:
                        i = 0;
                        ResultKt.throwOnFailure($result);
                        this.label = 2;
                        if (DelayKt.delay(400L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        OmegaShellDebug.INSTANCE.getOpenChat().setValue(Boxing.boxBoolean(true));
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaImageCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        OmegaShellDebug.INSTANCE.getOpenChat().setValue(Boxing.boxBoolean(true));
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaImageCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$applyCiExtras$12, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$applyCiExtras$12", f = "MainActivity.kt", i = {}, l = {938, 939}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatRepository $repo;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass12(ChatRepository chatRepository, Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
            this.$repo = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass12 anonymousClass12 = MainActivity.this.new AnonymousClass12(this.$repo, continuation);
            anonymousClass12.L$0 = obj;
            return anonymousClass12;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0062  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Throwable it;
            MainActivity mainActivity;
            ChatRepository chatRepository;
            int i;
            MainActivity$applyCiExtras$12$1$1 mainActivity$applyCiExtras$12$1$1;
            MainActivity$applyCiExtras$12$1$2 mainActivity$applyCiExtras$12$1$2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        mainActivity = MainActivity.this;
                        chatRepository = this.$repo;
                        Result.Companion companion = Result.INSTANCE;
                        i = 0;
                        this.L$0 = mainActivity;
                        this.L$1 = chatRepository;
                        this.label = 1;
                        if (DelayKt.delay(2500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mainActivity$applyCiExtras$12$1$1 = new MainActivity$applyCiExtras$12$1$1(chatRepository, null);
                        mainActivity$applyCiExtras$12$1$2 = new MainActivity$applyCiExtras$12$1$2(chatRepository, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        if (OmegaPhoneDemo.INSTANCE.run(mainActivity, mainActivity$applyCiExtras$12$1$1, mainActivity$applyCiExtras$12$1$2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaPhoneCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    case 1:
                        i = 0;
                        chatRepository = (ChatRepository) this.L$1;
                        mainActivity = (MainActivity) this.L$0;
                        ResultKt.throwOnFailure($result);
                        mainActivity$applyCiExtras$12$1$1 = new MainActivity$applyCiExtras$12$1$1(chatRepository, null);
                        mainActivity$applyCiExtras$12$1$2 = new MainActivity$applyCiExtras$12$1$2(chatRepository, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        if (OmegaPhoneDemo.INSTANCE.run(mainActivity, mainActivity$applyCiExtras$12$1$1, mainActivity$applyCiExtras$12$1$2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaPhoneCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.e("OmegaPhoneCI", "FAIL demo crashed: " + it.getMessage(), it);
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MainActivity$applyCiExtras$13, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MainActivity$applyCiExtras$13", f = "MainActivity.kt", i = {1, 1, 2, 2, 3, 3, 4, 4, 5, 6, 7}, l = {952, 954, 955, 959, 960, 963, 964, 965, 966}, m = "invokeSuspend", n = {"t", "src", "t", "se", "t", "se", "t", "se", "se", "se", "se"}, s = {"L$2", "L$3", "L$2", "L$3", "L$2", "L$3", "L$2", "L$3", "L$2", "L$2", "L$2"})
    static final class AnonymousClass13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatRepository $repo;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass13(ChatRepository chatRepository, Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
            this.$repo = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass13 anonymousClass13 = new AnonymousClass13(this.$repo, continuation);
            anonymousClass13.L$0 = obj;
            return anonymousClass13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass13) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0171 A[Catch: all -> 0x033a, TRY_LEAVE, TryCatch #5 {all -> 0x033a, blocks: (B:44:0x016b, B:46:0x0171), top: B:121:0x016b }] */
        /* JADX WARN: Code duplicated, block: B:50:0x01bb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:54:0x01cd A[Catch: all -> 0x0330, TryCatch #0 {all -> 0x0330, blocks: (B:52:0x01c9, B:54:0x01cd, B:60:0x01f6, B:62:0x01fc), top: B:112:0x01c9 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01e7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:57:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:59:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:62:0x01fc A[Catch: all -> 0x0330, TRY_LEAVE, TryCatch #0 {all -> 0x0330, blocks: (B:52:0x01c9, B:54:0x01cd, B:60:0x01f6, B:62:0x01fc), top: B:112:0x01c9 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0227 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:65:0x0228  */
        /* JADX WARN: Code duplicated, block: B:68:0x0257 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:72:0x025e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0267 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #7 {all -> 0x025b, blocks: (B:66:0x022c, B:73:0x0261, B:75:0x0267, B:103:0x0341), top: B:125:0x022c }] */
        /* JADX WARN: Code duplicated, block: B:77:0x0293 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:78:0x0294  */
        /* JADX WARN: Code duplicated, block: B:81:0x02c2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:84:0x02ed A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:87:0x0319 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x031a  */
        /* JADX WARN: Code duplicated, block: B:92:0x0325  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x031a -> B:89:0x031c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0325 -> B:93:0x0326). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r31) {
            /*
                Method dump skipped, instruction units count: 882
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.MainActivity.AnonymousClass13.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        private static final String invokeSuspend$lambda$1$lambda$0$part(String s) {
            String string = new JSONArray().put(new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("value", s)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        applyPromptWindowFlags(intent);
        applyCiExtras(intent);
        if (intent.getBooleanExtra("shared_content", false)) {
            ShareCoordinator.INSTANCE.processPendingShare(this);
        }
        if (OAuthPkce.INSTANCE.onDeepLink(intent.getData())) {
            return;
        }
        handleDeepLink(intent.getData());
    }

    private final void handleDeepLink(Uri uri) {
        DeepLinkAction action = DeepLinkHandler.INSTANCE.parse(uri);
        NavHostController nav = this.navController;
        if (nav == null) {
            return;
        }
        if (action instanceof DeepLinkAction.OpenTerminal) {
            NavController.navigate$default((NavController) nav, Routes.terminal$default(Routes.INSTANCE, ((DeepLinkAction.OpenTerminal) action).getInitCommand(), null, 2, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return;
        }
        if (action instanceof DeepLinkAction.OpenSession) {
            nav.navigate(Routes.INSTANCE.chat(((DeepLinkAction.OpenSession) action).getSessionId()), new Function1() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.handleDeepLink$lambda$35((NavOptionsBuilder) obj);
                }
            });
            return;
        }
        if (action instanceof DeepLinkAction.CreateEnvironmentVariable) {
            DeepLinkCoordinator.INSTANCE.setPendingEnvVarCreate(((DeepLinkAction.CreateEnvironmentVariable) action).getKey(), ((DeepLinkAction.CreateEnvironmentVariable) action).getValue(), ((DeepLinkAction.CreateEnvironmentVariable) action).getNote());
            NavController.navigate$default((NavController) nav, Routes.ENV_VARS, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return;
        }
        if (action instanceof DeepLinkAction.OpenSettingsScreen) {
            NavController.navigate$default((NavController) nav, ((DeepLinkAction.OpenSettingsScreen) action).getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return;
        }
        if (action instanceof DeepLinkAction.OpenPermissionSettings) {
            NavController.navigate$default((NavController) nav, Routes.PERMISSIONS, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return;
        }
        if (action instanceof DeepLinkAction.OpenHtmlPreview) {
            DeepLinkCoordinator.INSTANCE.setPendingHtmlPreview(((DeepLinkAction.OpenHtmlPreview) action).getSessionId(), ((DeepLinkAction.OpenHtmlPreview) action).getResourcePath(), ((DeepLinkAction.OpenHtmlPreview) action).getTitle());
            NavController.navigate$default((NavController) nav, Routes.INSTANCE.chat(((DeepLinkAction.OpenHtmlPreview) action).getSessionId()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return;
        }
        if ((action instanceof DeepLinkAction.NewChat) || (action instanceof DeepLinkAction.NewVoiceChat) || (action instanceof DeepLinkAction.NewCameraChat)) {
            if (action instanceof DeepLinkAction.NewVoiceChat) {
                DeepLinkCoordinator.INSTANCE.setPendingChatAction(DeepLinkCoordinator.ChatAction.START_VOICE);
            } else if (action instanceof DeepLinkAction.NewCameraChat) {
                DeepLinkCoordinator.INSTANCE.setPendingChatAction(DeepLinkCoordinator.ChatAction.OPEN_CAMERA);
            }
            String newRoute = Routes.INSTANCE.chat(SubAgentsScreenKt.DRAFT_AGENT_ID + UUID.randomUUID());
            nav.navigate(newRoute, new Function1() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivity.handleDeepLink$lambda$37((NavOptionsBuilder) obj);
                }
            });
            return;
        }
        if (action instanceof DeepLinkAction.OpenAlarmList) {
            Intent showAlarms = new Intent("android.intent.action.SHOW_ALARMS").addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(showAlarms, "addFlags(...)");
            try {
                startActivity(showAlarms);
            } catch (ActivityNotFoundException e) {
                AppLogger.INSTANCE.warning("DeepLink", "OpenAlarmList: no Clock app handles SHOW_ALARMS");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$35(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(OmegaRoutes.HOME, new Function1() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.handleDeepLink$lambda$35$lambda$34((PopUpToBuilder) obj);
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$35$lambda$34(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$37(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(OmegaRoutes.HOME, new Function1() { // from class: com.openminis.app.MainActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivity.handleDeepLink$lambda$37$lambda$36((PopUpToBuilder) obj);
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$37$lambda$36(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MainActivity $this$onWindowFocusChanged_u24lambda_u2438 = this;
                ProactiveEngine.INSTANCE.onAppForeground($this$onWindowFocusChanged_u24lambda_u2438);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
