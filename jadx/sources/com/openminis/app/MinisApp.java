package com.openminis.app;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.ui.contentcapture.ContentCaptureManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.ComponentRegistry;
import coil.ImageLoader;
import coil.ImageLoaderFactory;
import com.mibot.MikaHost;
import com.mibot.cap.phone.PhoneServices;
import com.mibot.cap.web.PageKeeper;
import com.mibot.cap.web.SiteRegistry;
import com.mibot.cap.web.TabBudget;
import com.mibot.cap.web.WebOwner;
import com.mibot.cap.web.cdp.WebDevtools;
import com.mibot.i18n.ResourceTexts;
import com.mibot.i18n.UiText;
import com.mibot.settings.AppAccessStore;
import com.mibot.teach.TeachRuntime;
import com.omegabot.core.OmegaActivityFeed;
import com.omegabot.core.OmegaPlugins;
import com.omegabot.core.OmegaPromptEscalator;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.agent.jobs.AgentCallbackLabels;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.SubAgentTerminationStore;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserTabPoolRegistry;
import com.openminis.app.browser.MikaBrowserAdapter;
import com.openminis.app.config.ConfigRegistry;
import com.openminis.app.config.MinisConfigPermissionStore;
import com.openminis.app.config.audit.ConfigAuditLog;
import com.openminis.app.config.confirm.ConfigConfirmationGate;
import com.openminis.app.config.confirm.PendingConfigChange;
import com.openminis.app.crash.CrashFrequencyDetector;
import com.openminis.app.crash.ExitInfoCollector;
import com.openminis.app.crash.NativeCrashHandler;
import com.openminis.app.data.AutoCompactPrefs;
import com.openminis.app.data.EnvVarPrivacyStore;
import com.openminis.app.data.EnvVarRedactor;
import com.openminis.app.data.FastModePrefs;
import com.openminis.app.data.MountedFoldersStore;
import com.openminis.app.data.UpdateAutoChecker;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.DatabaseVersionGuard;
import com.openminis.app.data.model.CertificateErrorText;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.data.session.OrphanChildSweeper;
import com.openminis.app.debug.DebugServer;
import com.openminis.app.debug.LoadTestDebugMethods;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.JankDiag;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.mibot.mail.MailDemo;
import com.openminis.app.mibot.mail.MailOffloadHandler;
import com.openminis.app.mibot.vault.AutoKeyDemo;
import com.openminis.app.mibot.vault.VaultOffloadHandler;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.mikova.vd.MikovaVdController;
import com.openminis.app.mikova.wechat.WeChatBridgeService;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkMonitor;
import com.openminis.app.notification.BackgroundTaskNotifier;
import com.openminis.app.notification.BackgroundTurnOutcome;
import com.openminis.app.notification.ConfigConfirmNotifier;
import com.openminis.app.notification.UserAskNotifier;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.provider.ModelReleaseIndex;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.TlsFailure;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadServer;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.sandbox.offload.AccessibilityOffloadHandler;
import com.openminis.app.sandbox.offload.AlarmOffloadHandler;
import com.openminis.app.sandbox.offload.BrowserUseOffloadHandler;
import com.openminis.app.sandbox.offload.CalendarOffloadHandler;
import com.openminis.app.sandbox.offload.ClipboardOffloadHandler;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.sandbox.offload.ContactsOffloadHandler;
import com.openminis.app.sandbox.offload.DebugOffloadHandler;
import com.openminis.app.sandbox.offload.DeviceOffloadHandler;
import com.openminis.app.sandbox.offload.LocationOffloadHandler;
import com.openminis.app.sandbox.offload.ModelUseOffloadHandler;
import com.openminis.app.sandbox.offload.NotificationOffloadHandler;
import com.openminis.app.sandbox.offload.OpenOffloadHandler;
import com.openminis.app.sandbox.offload.PhotosOffloadHandler;
import com.openminis.app.sandbox.offload.PlayerOffloadHandler;
import com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler;
import com.openminis.app.sandbox.offload.SessionsOffloadHandler;
import com.openminis.app.sandbox.offload.ShizukuOffloadHandler;
import com.openminis.app.sandbox.offload.SpeakOffloadHandler;
import com.openminis.app.sandbox.offload.SpeechCli;
import com.openminis.app.sandbox.offload.SpeechOffloadHandler;
import com.openminis.app.sandbox.offload.WeatherOffloadHandler;
import com.openminis.app.scheduled.ScheduledFiring;
import com.openminis.app.scheduled.ScheduledInAppTimer;
import com.openminis.app.scheduled.ScheduledSessionHold;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledWait;
import com.openminis.app.scheduled.ScheduledWaitModel;
import com.openminis.app.service.AgentForegroundService;
import com.openminis.app.service.OAuthWaitKeepAlive;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.service.SessionBadgeStore;
import com.openminis.app.service.SessionUnreadStore;
import com.openminis.app.speech.SpeechRecognitionManager;
import com.openminis.app.tools.AgentToolSwitch;
import com.openminis.app.ui.MinisImageFetcher;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.KatexWebViewPool;
import com.openminis.app.ui.markdown.KaTeXRendererCache;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.sessions.SessionTitleRegenerator;
import java.io.File;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.acra.ACRA;
import org.acra.ReportField;
import org.acra.config.CoreConfigurationBuilder;
import org.acra.data.StringFormat;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MinisApp.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010+\u001a\u00020\u001bJ\u0006\u0010V\u001a\u00020\u001bJ\u0018\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\H\u0002J\b\u0010k\u001a\u00020lH\u0002J\u0013\u0010\u0090\u0001\u001a\u00020X2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0014J\t\u0010\u0093\u0001\u001a\u00020XH\u0016J\t\u0010\u0094\u0001\u001a\u00020XH\u0002J\n\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016J\u0012\u0010\u0097\u0001\u001a\u00020X2\u0007\u0010\u0098\u0001\u001a\u00020UH\u0016J\t\u0010\u0099\u0001\u001a\u00020XH\u0016R\u001b\u0010\b\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001e\u0010-\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020,@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001e\u00100\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020$@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u001e\u00102\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020(@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u001e\u00105\u001a\u0002042\u0006\u0010\u001a\u001a\u000204@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001e\u00109\u001a\u0002082\u0006\u0010\u001a\u001a\u000208@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001e\u0010=\u001a\u00020<2\u0006\u0010\u001a\u001a\u00020<@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001e\u0010A\u001a\u00020@2\u0006\u0010\u001a\u001a\u00020@@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u001e\u0010E\u001a\u00020D2\u0006\u0010\u001a\u001a\u00020D@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001e\u0010I\u001a\u00020H2\u0006\u0010\u001a\u001a\u00020H@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001e\u0010M\u001a\u00020L2\u0006\u0010\u001a\u001a\u00020L@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001e\u0010Q\u001a\u00020P2\u0006\u0010\u001a\u001a\u00020P@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001b0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001b0`8F¢\u0006\u0006\u001a\u0004\b_\u0010aR\u0011\u0010b\u001a\u00020c¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR\u001b\u0010f\u001a\u00020g8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010\r\u001a\u0004\bh\u0010iR\u001b\u0010m\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010\r\u001a\u0004\bo\u0010pR\u001b\u0010r\u001a\u00020s8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bv\u0010\r\u001a\u0004\bt\u0010uR\u001b\u0010w\u001a\u00020x8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\r\u001a\u0004\by\u0010zR\u001c\u0010|\u001a\u00020}8VX\u0096\u0084\u0002¢\u0006\r\n\u0005\b\u0080\u0001\u0010\r\u001a\u0004\b~\u0010\u007fR \u0010\u0081\u0001\u001a\u00030\u0082\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010\r\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\"\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010\r\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R \u0010\u008b\u0001\u001a\u00030\u008c\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010\r\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/openminis/app/MinisApp;", "Landroid/app/Application;", "Lcoil/ImageLoaderFactory;", "Lcom/mibot/cap/web/WebOwner;", "Lcom/mibot/MikaHost;", "Lcom/mibot/cap/phone/PhoneServices$Owner;", "<init>", "()V", "phone", "Lcom/mibot/cap/phone/PhoneServices;", "getPhone", "()Lcom/mibot/cap/phone/PhoneServices;", "phone$delegate", "Lkotlin/Lazy;", "vdManager", "Lcom/openminis/app/mikova/vd/MikovaDisplayManager;", "getVdManager", "()Lcom/openminis/app/mikova/vd/MikovaDisplayManager;", "vdManager$delegate", "vdController", "Lcom/openminis/app/mikova/vd/MikovaVdController;", "getVdController", "()Lcom/openminis/app/mikova/vd/MikovaVdController;", "vdController$delegate", "mikovaBridgeScope", "Lkotlinx/coroutines/CoroutineScope;", "value", "", "subsystemsInitialized", "getSubsystemsInitialized", "()Z", "Lcom/openminis/app/data/db/DatabaseVersionGuard$Decision;", "dbVersionDecision", "getDbVersionDecision", "()Lcom/openminis/app/data/db/DatabaseVersionGuard$Decision;", "chatRepositoryOrNull", "Lcom/openminis/app/data/repository/ChatRepository;", "getChatRepositoryOrNull", "()Lcom/openminis/app/data/repository/ChatRepository;", "providerRepositoryOrNull", "Lcom/openminis/app/data/repository/ProviderRepository;", "getProviderRepositoryOrNull", "()Lcom/openminis/app/data/repository/ProviderRepository;", "subsystemsReady", "Lcom/openminis/app/data/db/AppDatabase;", "database", "getDatabase", "()Lcom/openminis/app/data/db/AppDatabase;", "chatRepository", "getChatRepository", "providerRepository", "getProviderRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "envVarRepository", "getEnvVarRepository", "()Lcom/openminis/app/data/repository/EnvVarRepository;", "Lcom/openminis/app/data/repository/SkillRepository;", "skillRepository", "getSkillRepository", "()Lcom/openminis/app/data/repository/SkillRepository;", "Lcom/openminis/app/data/repository/MCPRepository;", "mcpRepository", "getMcpRepository", "()Lcom/openminis/app/data/repository/MCPRepository;", "Lcom/openminis/app/data/repository/MemoryRepository;", "memoryRepository", "getMemoryRepository", "()Lcom/openminis/app/data/repository/MemoryRepository;", "Lcom/openminis/app/data/repository/WebAppShortcutRepository;", "webAppShortcutRepository", "getWebAppShortcutRepository", "()Lcom/openminis/app/data/repository/WebAppShortcutRepository;", "Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "backgroundSettingsRepository", "getBackgroundSettingsRepository", "()Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "Lcom/openminis/app/notification/BackgroundTaskNotifier;", "backgroundTaskNotifier", "getBackgroundTaskNotifier", "()Lcom/openminis/app/notification/BackgroundTaskNotifier;", "Lcom/openminis/app/data/MountedFoldersStore;", "mountedFoldersStore", "getMountedFoldersStore", "()Lcom/openminis/app/data/MountedFoldersStore;", "foregroundActivityCount", "", "isAppForeground", "markUnreadOnCompletion", "", "sessionId", "", "outcome", "Lcom/openminis/app/notification/BackgroundTurnOutcome;", "_isAppForegroundFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isAppForegroundFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "networkMonitor", "Lcom/openminis/app/network/NetworkMonitor;", "getNetworkMonitor", "()Lcom/openminis/app/network/NetworkMonitor;", "sharedBrowserTabPool", "Lcom/openminis/app/browser/BrowserTabPool;", "getSharedBrowserTabPool", "()Lcom/openminis/app/browser/BrowserTabPool;", "sharedBrowserTabPool$delegate", "mikaBrowserAdapter", "Lcom/openminis/app/browser/MikaBrowserAdapter;", "mikaSitesDir", "Ljava/io/File;", "getMikaSitesDir", "()Ljava/io/File;", "mikaSitesDir$delegate", "webDevtools", "Lcom/mibot/cap/web/cdp/WebDevtools;", "getWebDevtools", "()Lcom/mibot/cap/web/cdp/WebDevtools;", "webDevtools$delegate", "webSites", "Lcom/mibot/cap/web/SiteRegistry;", "getWebSites", "()Lcom/mibot/cap/web/SiteRegistry;", "webSites$delegate", "tabBudget", "Lcom/mibot/cap/web/TabBudget;", "getTabBudget", "()Lcom/mibot/cap/web/TabBudget;", "tabBudget$delegate", "pageKeeper", "Lcom/mibot/cap/web/PageKeeper;", "getPageKeeper", "()Lcom/mibot/cap/web/PageKeeper;", "pageKeeper$delegate", "appAccess", "Lcom/mibot/settings/AppAccessStore;", "getAppAccess", "()Lcom/mibot/settings/AppAccessStore;", "appAccess$delegate", "teach", "Lcom/mibot/teach/TeachRuntime;", "getTeach", "()Lcom/mibot/teach/TeachRuntime;", "teach$delegate", "attachBaseContext", "base", "Landroid/content/Context;", "onCreate", "migrateGhostAlarms", "newImageLoader", "Lcoil/ImageLoader;", "onTrimMemory", "level", "onTerminate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisApp extends Application implements ImageLoaderFactory, WebOwner, MikaHost, PhoneServices.Owner {
    public static final int $stable = 8;
    private BackgroundSettingsRepository backgroundSettingsRepository;
    private BackgroundTaskNotifier backgroundTaskNotifier;
    private ChatRepository chatRepository;
    private AppDatabase database;
    private EnvVarRepository envVarRepository;
    private volatile int foregroundActivityCount;
    private MCPRepository mcpRepository;
    private MemoryRepository memoryRepository;
    private MountedFoldersStore mountedFoldersStore;
    private ProviderRepository providerRepository;
    private SkillRepository skillRepository;
    private volatile boolean subsystemsInitialized;
    private WebAppShortcutRepository webAppShortcutRepository;

    /* JADX INFO: renamed from: phone$delegate, reason: from kotlin metadata */
    private final Lazy phone = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.phone_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: vdManager$delegate, reason: from kotlin metadata */
    private final Lazy vdManager = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.vdManager_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: vdController$delegate, reason: from kotlin metadata */
    private final Lazy vdController = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.vdController_delegate$lambda$2(this.f$0);
        }
    });
    private final CoroutineScope mikovaBridgeScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private volatile DatabaseVersionGuard.Decision dbVersionDecision = DatabaseVersionGuard.Decision.PROCEED;
    private final MutableStateFlow<Boolean> _isAppForegroundFlow = StateFlowKt.MutableStateFlow(true);
    private final NetworkMonitor networkMonitor = new NetworkMonitor();

    /* JADX INFO: renamed from: sharedBrowserTabPool$delegate, reason: from kotlin metadata */
    private final Lazy sharedBrowserTabPool = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.sharedBrowserTabPool_delegate$lambda$4(this.f$0);
        }
    });

    /* JADX INFO: renamed from: mikaSitesDir$delegate, reason: from kotlin metadata */
    private final Lazy mikaSitesDir = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.mikaSitesDir_delegate$lambda$6(this.f$0);
        }
    });

    /* JADX INFO: renamed from: webDevtools$delegate, reason: from kotlin metadata */
    private final Lazy webDevtools = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.webDevtools_delegate$lambda$7();
        }
    });

    /* JADX INFO: renamed from: webSites$delegate, reason: from kotlin metadata */
    private final Lazy webSites = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda19
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.webSites_delegate$lambda$8(this.f$0);
        }
    });

    /* JADX INFO: renamed from: tabBudget$delegate, reason: from kotlin metadata */
    private final Lazy tabBudget = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.tabBudget_delegate$lambda$9();
        }
    });

    /* JADX INFO: renamed from: pageKeeper$delegate, reason: from kotlin metadata */
    private final Lazy pageKeeper = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.pageKeeper_delegate$lambda$10(this.f$0);
        }
    });

    /* JADX INFO: renamed from: appAccess$delegate, reason: from kotlin metadata */
    private final Lazy appAccess = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.appAccess_delegate$lambda$12(this.f$0);
        }
    });

    /* JADX INFO: renamed from: teach$delegate, reason: from kotlin metadata */
    private final Lazy teach = LazyKt.lazy(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisApp.teach_delegate$lambda$13();
        }
    });

    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TlsFailure.Kind.values().length];
            try {
                iArr[TlsFailure.Kind.UNTRUSTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TlsFailure.Kind.EXPIRED_OR_CLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TlsFailure.Kind.HOSTNAME_MISMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.mibot.MikaHost
    public boolean getTeachReady() {
        return MikaHost.DefaultImpls.getTeachReady(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneServices phone_delegate$lambda$0(MinisApp this$0) {
        return new PhoneServices(this$0);
    }

    @Override // com.mibot.cap.phone.PhoneServices.Owner
    public PhoneServices getPhone() {
        return (PhoneServices) this.phone.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MikovaDisplayManager vdManager_delegate$lambda$1(MinisApp this$0) {
        return new MikovaDisplayManager(this$0);
    }

    public final MikovaDisplayManager getVdManager() {
        return (MikovaDisplayManager) this.vdManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MikovaVdController vdController_delegate$lambda$2(MinisApp this$0) {
        return new MikovaVdController(this$0, this$0.getVdManager());
    }

    public final MikovaVdController getVdController() {
        return (MikovaVdController) this.vdController.getValue();
    }

    public final boolean getSubsystemsInitialized() {
        return this.subsystemsInitialized;
    }

    public final DatabaseVersionGuard.Decision getDbVersionDecision() {
        return this.dbVersionDecision;
    }

    public final ChatRepository getChatRepositoryOrNull() {
        if (this.subsystemsInitialized) {
            return getChatRepository();
        }
        return null;
    }

    public final ProviderRepository getProviderRepositoryOrNull() {
        if (this.subsystemsInitialized) {
            return getProviderRepository();
        }
        return null;
    }

    public final boolean subsystemsReady() {
        return this.subsystemsInitialized;
    }

    public final AppDatabase getDatabase() {
        AppDatabase appDatabase = this.database;
        if (appDatabase != null) {
            return appDatabase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("database");
        return null;
    }

    public final ChatRepository getChatRepository() {
        ChatRepository chatRepository = this.chatRepository;
        if (chatRepository != null) {
            return chatRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chatRepository");
        return null;
    }

    public final ProviderRepository getProviderRepository() {
        ProviderRepository providerRepository = this.providerRepository;
        if (providerRepository != null) {
            return providerRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("providerRepository");
        return null;
    }

    public final EnvVarRepository getEnvVarRepository() {
        EnvVarRepository envVarRepository = this.envVarRepository;
        if (envVarRepository != null) {
            return envVarRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("envVarRepository");
        return null;
    }

    public final SkillRepository getSkillRepository() {
        SkillRepository skillRepository = this.skillRepository;
        if (skillRepository != null) {
            return skillRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("skillRepository");
        return null;
    }

    public final MCPRepository getMcpRepository() {
        MCPRepository mCPRepository = this.mcpRepository;
        if (mCPRepository != null) {
            return mCPRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mcpRepository");
        return null;
    }

    public final MemoryRepository getMemoryRepository() {
        MemoryRepository memoryRepository = this.memoryRepository;
        if (memoryRepository != null) {
            return memoryRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("memoryRepository");
        return null;
    }

    public final WebAppShortcutRepository getWebAppShortcutRepository() {
        WebAppShortcutRepository webAppShortcutRepository = this.webAppShortcutRepository;
        if (webAppShortcutRepository != null) {
            return webAppShortcutRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webAppShortcutRepository");
        return null;
    }

    public final BackgroundSettingsRepository getBackgroundSettingsRepository() {
        BackgroundSettingsRepository backgroundSettingsRepository = this.backgroundSettingsRepository;
        if (backgroundSettingsRepository != null) {
            return backgroundSettingsRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundSettingsRepository");
        return null;
    }

    public final BackgroundTaskNotifier getBackgroundTaskNotifier() {
        BackgroundTaskNotifier backgroundTaskNotifier = this.backgroundTaskNotifier;
        if (backgroundTaskNotifier != null) {
            return backgroundTaskNotifier;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundTaskNotifier");
        return null;
    }

    public final MountedFoldersStore getMountedFoldersStore() {
        MountedFoldersStore mountedFoldersStore = this.mountedFoldersStore;
        if (mountedFoldersStore != null) {
            return mountedFoldersStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mountedFoldersStore");
        return null;
    }

    public final boolean isAppForeground() {
        return this.foregroundActivityCount > 0;
    }

    private final void markUnreadOnCompletion(String sessionId, BackgroundTurnOutcome outcome) {
        if (outcome == BackgroundTurnOutcome.INTERRUPTED || SessionUnreadStore.INSTANCE.isViewing(sessionId)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(sessionId, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$markUnreadOnCompletion$1, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$markUnreadOnCompletion$1", f = "MinisApp.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MinisApp this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, MinisApp minisApp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.this$0 = minisApp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sessionId, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MinisApp minisApp = this.this$0;
                        String str = this.$sessionId;
                        Result.Companion companion = Result.INSTANCE;
                        ChatRepository chatRepository = minisApp.getChatRepository();
                        this.label = 1;
                        Object session = chatRepository.getSession(str, this);
                        if (session == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = session;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((ChatSessionEntity) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13181isFailureimpl($result)) {
                $result = null;
            }
            ChatSessionEntity session2 = (ChatSessionEntity) $result;
            if (session2 != null && !session2.isChild() && !AgentJobRegistry.INSTANCE.hasAgentWork(this.$sessionId)) {
                SessionUnreadStore.INSTANCE.markUnread(this.$sessionId);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    public final StateFlow<Boolean> isAppForegroundFlow() {
        return this._isAppForegroundFlow;
    }

    public final NetworkMonitor getNetworkMonitor() {
        return this.networkMonitor;
    }

    public final BrowserTabPool getSharedBrowserTabPool() {
        return (BrowserTabPool) this.sharedBrowserTabPool.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserTabPool sharedBrowserTabPool_delegate$lambda$4(MinisApp this$0) {
        BrowserTabPool it = new BrowserTabPool(this$0, this$0.mikaBrowserAdapter());
        it.setSession("minis-browser-use");
        return it;
    }

    private final MikaBrowserAdapter mikaBrowserAdapter() {
        return new MikaBrowserAdapter(this, null, null, null, 14, null);
    }

    private final File getMikaSitesDir() {
        return (File) this.mikaSitesDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File mikaSitesDir_delegate$lambda$6(MinisApp this$0) {
        File $this$mikaSitesDir_delegate_u24lambda_u246_u24lambda_u245 = new File(this$0.getFilesDir(), "mika-sites");
        $this$mikaSitesDir_delegate_u24lambda_u246_u24lambda_u245.mkdirs();
        return $this$mikaSitesDir_delegate_u24lambda_u246_u24lambda_u245;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebDevtools webDevtools_delegate$lambda$7() {
        return new WebDevtools(null);
    }

    @Override // com.mibot.cap.web.WebOwner
    public WebDevtools getWebDevtools() {
        return (WebDevtools) this.webDevtools.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final SiteRegistry webSites_delegate$lambda$8(MinisApp minisApp) {
        return new SiteRegistry(minisApp.getMikaSitesDir(), null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.mibot.cap.web.WebOwner
    public SiteRegistry getWebSites() {
        return (SiteRegistry) this.webSites.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TabBudget tabBudget_delegate$lambda$9() {
        return new TabBudget(0, 1, null);
    }

    @Override // com.mibot.cap.web.WebOwner
    public TabBudget getTabBudget() {
        return (TabBudget) this.tabBudget.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PageKeeper pageKeeper_delegate$lambda$10(MinisApp this$0) {
        return new PageKeeper(this$0, this$0.getTabBudget(), null, 4, null);
    }

    @Override // com.mibot.cap.web.WebOwner
    public PageKeeper getPageKeeper() {
        return (PageKeeper) this.pageKeeper.getValue();
    }

    @Override // com.mibot.MikaHost
    public AppAccessStore getAppAccess() {
        return (AppAccessStore) this.appAccess.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessStore appAccess_delegate$lambda$12(MinisApp this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new AppAccessStore(new File(this$0.getFilesDir(), "mika-app-access.json")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (AppAccessStore) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TeachRuntime teach_delegate$lambda$13() {
        return new TeachRuntime();
    }

    @Override // com.mibot.MikaHost
    public TeachRuntime getTeach() {
        return (TeachRuntime) this.teach.getValue();
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        UiText.INSTANCE.setSource(new ResourceTexts(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MinisApp.attachBaseContext$lambda$14(this.f$0);
            }
        }));
        ACRA.init$default((Application) this, new CoreConfigurationBuilder().withBuildConfigClass(BuildConfig.class).withReportFormat(StringFormat.JSON).withLogcatArguments(CollectionsKt.listOf((Object[]) new String[]{"-t", "200", "-v", "time"})).withReportContent(ReportField.APP_VERSION_NAME, ReportField.APP_VERSION_CODE, ReportField.ANDROID_VERSION, ReportField.BUILD, ReportField.PHONE_MODEL, ReportField.BRAND, ReportField.STACK_TRACE, ReportField.LOGCAT), false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Resources attachBaseContext$lambda$14(MinisApp this$0) {
        Resources resources = this$0.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // android.app.Application
    public void onCreate() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        NativeOffloadHandler it;
        super.onCreate();
        OAuthWaitKeepAlive.INSTANCE.install(this);
        CertificateErrorText.INSTANCE.setResolver(new Function2() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MinisApp.onCreate$lambda$15(this.f$0, (TlsFailure.Kind) obj, (String) obj2);
            }
        });
        int i = 0;
        ContentCaptureManager.INSTANCE.setEnabled(false);
        AgentToolSwitch.INSTANCE.migrateLegacyIfNeeded(this);
        if (ACRA.isACRASenderServiceProcess()) {
            Log.i("MinisApp", "skipping app init in :acra reporter process");
            return;
        }
        AppLogger.INSTANCE.primeContext(this);
        FastModePrefs.INSTANCE.prime(this);
        AutoCompactPrefs.INSTANCE.prime(this);
        try {
            NativeCrashHandler.INSTANCE.install(new File(getFilesDir(), Routes.LOGS));
        } catch (Throwable t) {
            Log.w("MinisApp", "NativeCrashHandler install failed: " + t.getMessage());
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass2(null), 3, null);
        try {
            final Thread.UncaughtExceptionHandler priorHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda6
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    MinisApp.onCreate$lambda$17(this.f$0, priorHandler, thread, th);
                }
            });
        } catch (Throwable t2) {
            Log.w("MinisApp", "install FGS-timeout handler failed: " + t2.getMessage());
        }
        CrashFrequencyDetector.INSTANCE.checkAtLaunch(this);
        Thread $this$onCreate_u24lambda_u2419 = new Thread(new Runnable() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MinisApp.onCreate$lambda$18(this.f$0);
            }
        });
        $this$onCreate_u24lambda_u2419.setDaemon(true);
        $this$onCreate_u24lambda_u2419.setName("exit-info-collect");
        $this$onCreate_u24lambda_u2419.start();
        if (CrashFrequencyDetector.isSafeMode()) {
            Log.w("MinisApp", "safe-mode ON — skipping app subsystem init");
            return;
        }
        AppLogger.INSTANCE.init(this);
        try {
            LaunchCycleBeacon.INSTANCE.recordLaunch(this);
        } catch (Throwable t3) {
            Log.w("MinisApp", "LaunchCycleBeacon.recordLaunch failed: " + t3.getMessage());
        }
        HangDetector.INSTANCE.start(this);
        JankDiag.INSTANCE.start(this);
        this.dbVersionDecision = DatabaseVersionGuard.INSTANCE.evaluate(this);
        try {
            if (this.dbVersionDecision == DatabaseVersionGuard.Decision.SHOW_NEWER_DB_GUIDANCE) {
                throw new IllegalStateException("on-disk chat schema is newer than this build (code=14); refusing to open it. The database file is left completely untouched — upgrading restores everything.".toString());
            }
            this.database = AppDatabase.INSTANCE.getInstance(this);
            this.chatRepository = new ChatRepository(getDatabase().chatDao());
            SubAgentTerminationStore.Companion companion = SubAgentTerminationStore.INSTANCE;
            File filesDir = getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            companion.install(filesDir);
            AgentJobRegistry.INSTANCE.setFollowUpDispatcher(new Function3() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MinisApp.onCreate$lambda$20(this.f$0, (String) obj, (String) obj2, (String) obj3);
                }
            });
            AgentCallbackLabels.INSTANCE.install(this);
            this.providerRepository = new ProviderRepository(this);
            try {
                Result.Companion companion2 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2421 = this;
                GatewayHealth.INSTANCE.init($this$onCreate_u24lambda_u2421);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            QuotaStore.INSTANCE.start(this, getProviderRepository());
            this.envVarRepository = new EnvVarRepository(this);
            this.skillRepository = new SkillRepository(this);
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.openminis.app.MinisApp.onCreate.8
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onStart(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    SkillRepository.requestReload$default(MinisApp.this.getSkillRepository(), "foreground", false, 2, null);
                }
            });
            this.mcpRepository = new MCPRepository(this);
            this.memoryRepository = new MemoryRepository(new File(getFilesDir(), "minis-global/memory"));
            this.webAppShortcutRepository = new WebAppShortcutRepository(getDatabase().webAppShortcutDao());
            WeChatBridgeService.INSTANCE.start(this, this.mikovaBridgeScope);
            this.subsystemsInitialized = true;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2422 = this;
                OmegaPlugins.INSTANCE.restoreOnStart($this$onCreate_u24lambda_u2422);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion6 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2423 = this;
                UpdateAutoChecker.INSTANCE.install($this$onCreate_u24lambda_u2423);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it2 != null) {
                Log.w("MinisApp", "update auto-check install failed: " + it2.getMessage());
            }
            try {
                Result.Companion companion8 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2425 = this;
                OmegaDiagLog.INSTANCE.init($this$onCreate_u24lambda_u2425);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion9 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            SoulStore.INSTANCE.ensureExists(this);
            SoulStore.INSTANCE.refreshCache(this);
            MinisConfigPermissionStore.INSTANCE.init(this);
            ConfigAuditLog.INSTANCE.init(this);
            ConfigRegistry.INSTANCE.init(this, getProviderRepository(), getEnvVarRepository(), getChatRepository());
            ModelsDevApi.INSTANCE.init(this);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass13(null), 3, null);
            RootfsManager.INSTANCE.getInstance(this);
            ExecutionCoordinator.INSTANCE.init(this);
            ExecutionCoordinator.INSTANCE.setEnvVarRepository(getEnvVarRepository());
            try {
                Result.Companion companion10 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2426 = this;
                OmegaDiagLog.INSTANCE.installCrashHandler($this$onCreate_u24lambda_u2426);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion11 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
            try {
                Result.Companion companion12 = Result.INSTANCE;
                MinisApp minisApp = this;
                OmegaActivityFeed.INSTANCE.start();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion13 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th6));
            }
            try {
                Result.Companion companion14 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2428 = this;
                OmegaPromptEscalator.INSTANCE.start($this$onCreate_u24lambda_u2428);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion15 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th7));
            }
            EnvVarPrivacyStore.INSTANCE.init(this);
            EnvVarRedactor.INSTANCE.setEnvVarRepository(getEnvVarRepository());
            int i2 = 2;
            NetworkMonitor.start$default(this.networkMonitor, this, null, 2, null);
            NetworkHub.INSTANCE.init(this);
            ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.openminis.app.MinisApp.onCreate.17
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onStart(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    NetworkHub.INSTANCE.onForeground();
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onStop(LifecycleOwner owner) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    NetworkHub.INSTANCE.onBackground();
                }
            });
            PRootKernel.INSTANCE.registerGlobalBindMounts(this);
            this.mountedFoldersStore = new MountedFoldersStore(this);
            PRootKernel.INSTANCE.setMountedFoldersStore(getMountedFoldersStore());
            getMountedFoldersStore().setOnChange(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MinisApp.onCreate$lambda$29(this.f$0);
                }
            });
            PRootKernel.INSTANCE.applyMountedFoldersSnapshot(this);
            NativeOffloadServer.INSTANCE.register("android-alarm", new AlarmOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-calendar", new CalendarOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-clipboard", new ClipboardOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-contacts", new ContactsOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-device", new DeviceOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-location", new LocationOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-notification", new NotificationOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-open", new OpenOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-photos", new PhotosOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-player", new PlayerOffloadHandler());
            NativeOffloadServer.INSTANCE.register("vault", new VaultOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("mibot-mail", new MailOffloadHandler(this));
            if (BuildConfig.DEBUG) {
                MailDemo.INSTANCE.setEnabled(true);
                AutoKeyDemo.INSTANCE.setEnabled(true);
            }
            NativeOffloadServer.INSTANCE.register("android-speak", new SpeakOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register(SpeechCli.TOOL, new SpeechOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-weather", new WeatherOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-a11y-cli", new AccessibilityOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("minis-model-use", new ModelUseOffloadHandler(this, getProviderRepository()));
            NativeOffloadServer.INSTANCE.register("minis-config", new ConfigOffloadHandler());
            NativeOffloadServer.INSTANCE.register("minis-browser-use", new BrowserUseOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("minis-sessions-cli", new SessionsOffloadHandler(getChatRepository(), null, null, new AnonymousClass19(null), 6, null));
            NativeOffloadServer.INSTANCE.register("minis-scheduled", new ScheduledTaskOffloadHandler(this));
            NativeOffloadServer.INSTANCE.register("android-shizuku-cli", new ShizukuOffloadHandler(this));
            ShizukuManager.INSTANCE.init(this);
            NativeOffloadServer.INSTANCE.register("minis-debug", new DebugOffloadHandler(this));
            for (String legacy : CollectionsKt.toList(NativeOffloadServer.INSTANCE.getRegisteredHandlers())) {
                String alias = StringsKt.startsWith$default(legacy, "minis-", false, 2, (Object) null) ? "omega-" + StringsKt.removePrefix(legacy, (CharSequence) "minis-") : Intrinsics.areEqual(legacy, "mibot-mail") ? "omega-mail" : null;
                if (alias != null && (it = NativeOffloadServer.INSTANCE.handlerFor(legacy)) != null) {
                    NativeOffloadServer.INSTANCE.register(alias, it);
                }
            }
            try {
                NativeOffloadServer.INSTANCE.start(RootfsManager.INSTANCE.getInstance(this).getRootfsDir());
            } catch (Throwable t4) {
                Log.e("MinisApp", "native offload server failed to start; continuing without it", t4);
            }
            SessionActivityTracker.INSTANCE.init(this);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new AnonymousClass21(null), 3, null);
            ScheduledInAppTimer.INSTANCE.start(this);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new AnonymousClass22(null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new AnonymousClass23(null), 3, null);
            SessionBadgeStore.INSTANCE.init(this);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass24(null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass25(null), 3, null);
            this.backgroundSettingsRepository = new BackgroundSettingsRepository(this);
            this.backgroundTaskNotifier = new BackgroundTaskNotifier(this, getChatRepository(), getBackgroundSettingsRepository(), new AnonymousClass26(this));
            SessionActivityTracker.INSTANCE.setCompletionListener(new Function2() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisApp.onCreate$lambda$31(this.f$0, (String) obj, (BackgroundTurnOutcome) obj2);
                }
            });
            final ConfigConfirmNotifier configConfirmNotifier = new ConfigConfirmNotifier(this, getBackgroundSettingsRepository(), new MinisApp$onCreate$configConfirmNotifier$1(this));
            ConfigConfirmationGate.INSTANCE.setBackgroundNotifier(new Function1() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MinisApp.onCreate$lambda$32(configConfirmNotifier, (PendingConfigChange) obj));
                }
            });
            ConfigConfirmationGate.INSTANCE.setCancelNotification(new Function1() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MinisApp.onCreate$lambda$33(configConfirmNotifier, (String) obj);
                }
            });
            UserAskNotifier.INSTANCE.install(this);
            registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.openminis.app.MinisApp.onCreate.30
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    boolean wasBackgrounded = MinisApp.this.foregroundActivityCount == 0;
                    MinisApp.this.foregroundActivityCount++;
                    if (wasBackgrounded) {
                        MinisApp.this._isAppForegroundFlow.setValue(true);
                    }
                    if (wasBackgrounded && MinisApp.this.backgroundTaskNotifier != null) {
                        MinisApp.this.getBackgroundTaskNotifier().cancelAllCompletedNotifications();
                    }
                    if (wasBackgrounded) {
                        SessionActivityTracker.INSTANCE.onAppForegrounded();
                    }
                    if (wasBackgrounded) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MinisApp$onCreate$30$onActivityStarted$1(MinisApp.this, null), 3, null);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    CrashFrequencyDetector.maybeShowOnActivity$default(CrashFrequencyDetector.INSTANCE, activity, null, null, 6, null);
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MinisApp$onCreate$30$onActivityResumed$1(MinisApp.this, null), 3, null);
                    MinisApp.this.getProviderRepository().refreshAllModelsIfNeeded(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    MinisApp.this.foregroundActivityCount = RangesKt.coerceAtLeast(MinisApp.this.foregroundActivityCount - 1, 0);
                    if (MinisApp.this.foregroundActivityCount == 0) {
                        MinisApp.this._isAppForegroundFlow.setValue(false);
                        ConfigConfirmationGate.INSTANCE.notifyPending();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }
            });
            OffloadPermissionManager.INSTANCE.init(this);
            SpeechRecognitionManager.INSTANCE.init(this);
            getProviderRepository().refreshAllModelsIfNeeded(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()));
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.openminis.app.MinisApp$onCreate$sandboxSystemReceiver$1
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context ctx, Intent intent) {
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
                    String action = intent.getAction();
                    if (action != null) {
                        switch (action.hashCode()) {
                            case 183904262:
                                if (action.equals("android.intent.action.PROXY_CHANGE")) {
                                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new MinisApp$onCreate$sandboxSystemReceiver$1$onReceive$2(null), 3, null);
                                    break;
                                }
                                break;
                            case 502473491:
                                if (action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new MinisApp$onCreate$sandboxSystemReceiver$1$onReceive$1(null), 3, null);
                                    break;
                                }
                                break;
                        }
                    }
                }
            };
            IntentFilter $this$onCreate_u24lambda_u2434 = new IntentFilter();
            $this$onCreate_u24lambda_u2434.addAction("android.intent.action.TIMEZONE_CHANGED");
            $this$onCreate_u24lambda_u2434.addAction("android.intent.action.PROXY_CHANGE");
            Unit unit = Unit.INSTANCE;
            registerReceiver(broadcastReceiver, $this$onCreate_u24lambda_u2434);
            try {
                new DebugServer(this, i, i2, defaultConstructorMarker).start();
            } catch (Exception e) {
                Log.w("MinisApp", "Failed to start debug server: " + e.getMessage());
            }
            try {
                Result.Companion companion16 = Result.INSTANCE;
                MinisApp $this$onCreate_u24lambda_u2435 = this;
                $this$onCreate_u24lambda_u2435.migrateGhostAlarms();
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th8) {
                Result.Companion companion17 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th8));
            }
            Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
            if (it3 != null) {
                Log.w("MinisApp", "ghost alarm migration failed: " + it3.getMessage());
            }
        } catch (Throwable t5) {
            Log.e("MinisApp", "subsystem init failed — app will start in degraded mode", t5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$15(MinisApp this$0, TlsFailure.Kind kind, String host) {
        int i;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(host, "host");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                i = R.string.error_tls_untrusted;
                break;
            case 2:
                i = R.string.error_tls_expired_or_clock;
                break;
            case 3:
                i = R.string.error_tls_hostname_mismatch;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return this$0.getString(i, new Object[]{host});
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$2", f = "MinisApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MinisApp.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MinisApp minisApp = MinisApp.this;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        new ScheduledTaskManager(minisApp).rescheduleAll();
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.w("MinisApp", "startup rescheduleAll failed: " + it.getMessage());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$17(MinisApp this$0, Thread.UncaughtExceptionHandler $priorHandler, Thread thread, Throwable throwable) {
        boolean z;
        try {
            String name = throwable.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt.endsWith$default(name, "RemoteServiceException$ForegroundServiceDidNotStopInTimeException", false, 2, (Object) null)) {
                String message = throwable.getMessage();
                if (message != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "foreground service of type", false, 2, (Object) null)) {
                    String message2 = throwable.getMessage();
                    z = message2 != null && StringsKt.contains$default((CharSequence) message2, (CharSequence) "did not stop within its timeout", false, 2, (Object) null);
                }
            }
            boolean isFgsTimeout = z;
            if (isFgsTimeout) {
                Log.w("MinisApp", "FGS timeout caught; stopping service before deferring to ACRA: " + throwable.getMessage());
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Intent intent = new Intent(this$0, (Class<?>) AgentForegroundService.class);
                    Result.m13175constructorimpl(Boolean.valueOf(this$0.stopService(intent)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
        } catch (Throwable t) {
            Log.w("MinisApp", "FGS-timeout handler internal failure: " + t.getMessage());
        }
        if ($priorHandler != null) {
            $priorHandler.uncaughtException(thread, throwable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$18(MinisApp this$0) {
        ExitInfoCollector.INSTANCE.collect(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$20(MinisApp this$0, String parentId, String text, String jobId) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        SubAgentTerminationStore terminations = SubAgentTerminationStore.INSTANCE.getShared();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new MinisApp$onCreate$6$1(this$0, parentId, jobId, terminations, text, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$13, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$13", f = "MinisApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass13(Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass13 anonymousClass13 = new AnonymousClass13(continuation);
            anonymousClass13.L$0 = obj;
            return anonymousClass13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass13) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ModelReleaseIndex.INSTANCE.warmUp();
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        AppLogger.INSTANCE.warning("MinisApp", "release-index warm-up failed: " + it.getMessage());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$29(MinisApp this$0) {
        PRootKernel.INSTANCE.applyMountedFoldersSnapshot(this$0);
        ExecutionCoordinator.INSTANCE.stopCurrentCommand();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$19, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "id", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$19", f = "MinisApp.kt", i = {}, l = {860}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass19 extends SuspendLambda implements Function2<String, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass19(Continuation<? super AnonymousClass19> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass19 anonymousClass19 = MinisApp.this.new AnonymousClass19(continuation);
            anonymousClass19.L$0 = obj;
            return anonymousClass19;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass19) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String id = (String) this.L$0;
                    this.label = 1;
                    Object objRegenerate = new SessionTitleRegenerator(MinisApp.this.getChatRepository(), MinisApp.this.getProviderRepository(), MinisApp.this).regenerate(id, "cli", this);
                    if (objRegenerate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objRegenerate;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$21, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$21", f = "MinisApp.kt", i = {}, l = {923}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass21 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass21(Continuation<? super AnonymousClass21> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MinisApp.this.new AnonymousClass21(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass21) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ScheduledSessionHold.INSTANCE.observe(MinisApp.this).collect(new FlowCollector() { // from class: com.openminis.app.MinisApp.onCreate.21.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Set<String>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                            SessionActivityTracker.INSTANCE.setScheduledSessions(set);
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

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$22, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$22", f = "MinisApp.kt", i = {}, l = {935}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass22 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass22(Continuation<? super AnonymousClass22> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass22 anonymousClass22 = MinisApp.this.new AnonymousClass22(continuation);
            anonymousClass22.L$0 = obj;
            return anonymousClass22;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass22) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$22$1, reason: invalid class name */
        /* JADX INFO: compiled from: MinisApp.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ MinisApp this$0;

            AnonymousClass1(CoroutineScope coroutineScope, MinisApp minisApp) {
                this.$$this$launch = coroutineScope;
                this.this$0 = minisApp;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003b, B:24:0x0067, B:26:0x006b, B:28:0x0071), top: B:52:0x003b }] */
            /* JADX WARN: Code duplicated, block: B:27:0x0070  */
            /* JADX WARN: Code duplicated, block: B:35:0x0088  */
            /* JADX WARN: Code duplicated, block: B:38:0x008d  */
            /* JADX WARN: Code duplicated, block: B:41:0x0099  */
            /* JADX WARN: Code duplicated, block: B:44:0x009d  */
            /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:7:0x0018  */
            public final Object emit(ScheduledWait scheduledWait, Continuation<? super Unit> continuation) {
                MinisApp$onCreate$22$1$emit$1 minisApp$onCreate$22$1$emit$1;
                ScheduledWait wait;
                String title;
                Object session;
                Object objM13175constructorimpl;
                String it;
                ChatSessionEntity chatSessionEntity;
                String title2;
                if (continuation instanceof MinisApp$onCreate$22$1$emit$1) {
                    minisApp$onCreate$22$1$emit$1 = (MinisApp$onCreate$22$1$emit$1) continuation;
                    if ((minisApp$onCreate$22$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        minisApp$onCreate$22$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        minisApp$onCreate$22$1$emit$1 = new MinisApp$onCreate$22$1$emit$1(this, continuation);
                    }
                } else {
                    minisApp$onCreate$22$1$emit$1 = new MinisApp$onCreate$22$1$emit$1(this, continuation);
                }
                MinisApp$onCreate$22$1$emit$1 minisApp$onCreate$22$1$emit$2 = minisApp$onCreate$22$1$emit$1;
                Object $result = minisApp$onCreate$22$1$emit$2.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (minisApp$onCreate$22$1$emit$2.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        wait = scheduledWait;
                        if (wait != null) {
                            MinisApp minisApp = this.this$0;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                ChatRepository chatRepository = minisApp.getChatRepository();
                                String sessionId = wait.getSessionId();
                                minisApp$onCreate$22$1$emit$2.L$0 = wait;
                                minisApp$onCreate$22$1$emit$2.label = 1;
                                session = chatRepository.getSession(sessionId, minisApp$onCreate$22$1$emit$2);
                                if (session == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                chatSessionEntity = (ChatSessionEntity) session;
                                if (chatSessionEntity != null) {
                                    title2 = chatSessionEntity.getTitle();
                                } else {
                                    title2 = null;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(title2);
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = null;
                                }
                                it = (String) objM13175constructorimpl;
                                if (it == null) {
                                    it = null;
                                } else {
                                    if (!(StringsKt.isBlank(it) ? false : true)) {
                                        it = null;
                                    }
                                }
                                title = it;
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } else {
                            title = null;
                        }
                        SessionActivityTracker.INSTANCE.setScheduledWait(wait != null ? ScheduledWait.copy$default(wait, null, null, null, null, null, title, 31, null) : null);
                        return Unit.INSTANCE;
                    case 1:
                        wait = (ScheduledWait) minisApp$onCreate$22$1$emit$2.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            session = $result;
                            chatSessionEntity = (ChatSessionEntity) session;
                            if (chatSessionEntity != null) {
                                title2 = chatSessionEntity.getTitle();
                            } else {
                                title2 = null;
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl(title2);
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        it = (String) objM13175constructorimpl;
                        if (it == null) {
                            it = null;
                        } else {
                            if (!(StringsKt.isBlank(it) ? false : true)) {
                                it = null;
                            }
                        }
                        title = it;
                        SessionActivityTracker.INSTANCE.setScheduledWait(wait != null ? ScheduledWait.copy$default(wait, null, null, null, null, null, title, 31, null) : null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((ScheduledWait) value, (Continuation<? super Unit>) $completion);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    this.label = 1;
                    if (ScheduledWaitModel.INSTANCE.observe(MinisApp.this).collect(new AnonymousClass1($this$launch, MinisApp.this), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$23, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$23", f = "MinisApp.kt", i = {}, l = {945}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass23 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass23(Continuation<? super AnonymousClass23> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MinisApp.this.new AnonymousClass23(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass23) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ScheduledWaitModel.INSTANCE.observeFiring(MinisApp.this).collect(new FlowCollector() { // from class: com.openminis.app.MinisApp.onCreate.23.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((ScheduledFiring) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(ScheduledFiring it, Continuation<? super Unit> continuation) {
                            SessionActivityTracker.INSTANCE.setScheduledFiring(it);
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

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$24, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$24", f = "MinisApp.kt", i = {}, l = {963}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass24 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass24(Continuation<? super AnonymousClass24> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass24 anonymousClass24 = MinisApp.this.new AnonymousClass24(continuation);
            anonymousClass24.L$0 = obj;
            return anonymousClass24;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass24) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MinisApp minisApp = MinisApp.this;
                        Result.Companion companion = Result.INSTANCE;
                        ChatRepository chatRepository = minisApp.getChatRepository();
                        this.label = 1;
                        Object objInterruptedSessionIds = chatRepository.interruptedSessionIds(this);
                        if (objInterruptedSessionIds == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objInterruptedSessionIds;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((Set) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13178exceptionOrNullimpl($result) != null) {
                $result = SetsKt.emptySet();
            }
            Set interrupted = (Set) $result;
            SessionBadgeStore.INSTANCE.reconcileInterruptedSessions(SetsKt.minus(interrupted, (Iterable) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$25, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$25", f = "MinisApp.kt", i = {}, l = {978}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass25 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass25(Continuation<? super AnonymousClass25> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass25 anonymousClass25 = MinisApp.this.new AnonymousClass25(continuation);
            anonymousClass25.L$0 = obj;
            return anonymousClass25;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass25) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MinisApp minisApp = MinisApp.this;
                        Result.Companion companion = Result.INSTANCE;
                        OrphanChildSweeper orphanChildSweeper = OrphanChildSweeper.INSTANCE;
                        MinisApp minisApp2 = minisApp;
                        ChatRepository chatRepository = minisApp.getChatRepository();
                        this.label = 1;
                        Object objSweep = orphanChildSweeper.sweep(minisApp2, chatRepository, this);
                        if (objSweep == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objSweep;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((OrphanChildSweeper.Report) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            Throwable it = Result.m13178exceptionOrNullimpl($result);
            if (it != null) {
                AppLogger.INSTANCE.warning("OrphanSweep", "sweep threw: " + it.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.MinisApp$onCreate$26, reason: invalid class name */
    /* JADX INFO: compiled from: MinisApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass26 extends FunctionReferenceImpl implements Function0<Boolean> {
        AnonymousClass26(Object obj) {
            super(0, obj, MinisApp.class, "isAppForeground", "isAppForeground()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((MinisApp) this.receiver).isAppForeground());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$31(MinisApp this$0, String sessionId, BackgroundTurnOutcome outcome) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this$0.getBackgroundTaskNotifier().notifyTaskCompleted(sessionId, outcome);
        this$0.markUnreadOnCompletion(sessionId, outcome);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$32(ConfigConfirmNotifier $configConfirmNotifier, PendingConfigChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $configConfirmNotifier.notifyIfBackgrounded(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$33(ConfigConfirmNotifier $configConfirmNotifier, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $configConfirmNotifier.cancel(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b0  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final void migrateGhostAlarms() {
        String raw;
        JSONArray arr;
        long now;
        int i;
        Object objM13175constructorimpl;
        boolean z;
        boolean migrationOk;
        boolean z2;
        boolean z3;
        MinisApp minisApp = this;
        boolean z4 = false;
        SharedPreferences prefs = minisApp.getSharedPreferences("minis_alarms_prefs", 0);
        String string = prefs.getString("alarms_json", null);
        if (string == null) {
            return;
        }
        String raw2 = string;
        if (!StringsKt.isBlank(raw2) && !Intrinsics.areEqual(raw2, "[]")) {
            JSONArray arr2 = new JSONArray(raw2);
            if (arr2.length() == 0) {
                prefs.edit().remove("alarms_json").apply();
                return;
            }
            long now2 = System.currentTimeMillis();
            int length = arr2.length();
            int i2 = 0;
            int i3 = 0;
            int skipped = 0;
            while (i2 < length) {
                JSONObject entry = arr2.optJSONObject(i2);
                if (entry == null) {
                    z = z4;
                    raw = raw2;
                    arr = arr2;
                    now = now2;
                    i = length;
                } else {
                    long triggerAt = entry.optLong("triggerAtMs", 0L);
                    raw = raw2;
                    if ((1 <= triggerAt && triggerAt <= now2) && Intrinsics.areEqual(entry.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "timer")) {
                        i3++;
                        arr = arr2;
                        now = now2;
                        i = length;
                        z = false;
                    } else {
                        if (1 <= triggerAt && triggerAt <= now2) {
                            arr = arr2;
                            if (Intrinsics.areEqual(entry.optString("repeatMode", "ONCE"), "ONCE")) {
                                i3++;
                                now = now2;
                                i = length;
                                z = false;
                            }
                        } else {
                            arr = arr2;
                        }
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            MinisApp $this$migrateGhostAlarms_u24lambda_u2439 = minisApp;
                            if (Intrinsics.areEqual(entry.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "timer")) {
                                i = length;
                                try {
                                    int secs = entry.optInt("durationSec", -1);
                                    now = now2;
                                    try {
                                        int remaining = (int) ((triggerAt - now2) / 1000);
                                        if (remaining > 0 || secs > 0) {
                                            Intent $this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437 = new Intent("android.intent.action.SET_TIMER");
                                            if (remaining <= 0) {
                                                remaining = secs;
                                            }
                                            $this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437.putExtra("android.intent.extra.alarm.LENGTH", remaining);
                                            $this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437.putExtra("android.intent.extra.alarm.MESSAGE", entry.optString("label", "Timer"));
                                            $this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                                            $this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437.addFlags(268435456);
                                            $this$migrateGhostAlarms_u24lambda_u2439.startActivity($this$migrateGhostAlarms_u24lambda_u2439_u24lambda_u2437);
                                            z2 = true;
                                            z3 = z2;
                                        } else {
                                            z3 = false;
                                        }
                                        try {
                                            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z3));
                                        } catch (Throwable th) {
                                            th = th;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        z = false;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = false;
                                        }
                                        migrationOk = ((Boolean) objM13175constructorimpl).booleanValue();
                                        if (migrationOk) {
                                            skipped++;
                                        } else {
                                            i3++;
                                        }
                                        i2++;
                                        z4 = z;
                                        arr2 = arr;
                                        raw2 = raw;
                                        length = i;
                                        now2 = now;
                                        minisApp = this;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    now = now2;
                                }
                                z = false;
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = false;
                                }
                                migrationOk = ((Boolean) objM13175constructorimpl).booleanValue();
                                if (migrationOk) {
                                    skipped++;
                                } else {
                                    i3++;
                                }
                            } else {
                                now = now2;
                                i = length;
                                try {
                                    Intent intent = new Intent("android.intent.action.SET_ALARM");
                                    intent.putExtra("android.intent.extra.alarm.HOUR", entry.optInt("hour", 0));
                                    intent.putExtra("android.intent.extra.alarm.MINUTES", entry.optInt("minute", 0));
                                    intent.putExtra("android.intent.extra.alarm.MESSAGE", entry.optString("label", "Alarm"));
                                    z2 = true;
                                    intent.putExtra("android.intent.extra.alarm.SKIP_UI", true);
                                    intent.addFlags(268435456);
                                    $this$migrateGhostAlarms_u24lambda_u2439.startActivity(intent);
                                    z3 = z2;
                                    objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z3));
                                } catch (Throwable th4) {
                                    th = th4;
                                    Result.Companion companion4 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    z = false;
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = false;
                                    }
                                    migrationOk = ((Boolean) objM13175constructorimpl).booleanValue();
                                    if (migrationOk) {
                                        skipped++;
                                    } else {
                                        i3++;
                                    }
                                    i2++;
                                    z4 = z;
                                    arr2 = arr;
                                    raw2 = raw;
                                    length = i;
                                    now2 = now;
                                    minisApp = this;
                                }
                                z = false;
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = false;
                                }
                                migrationOk = ((Boolean) objM13175constructorimpl).booleanValue();
                                if (migrationOk) {
                                    skipped++;
                                } else {
                                    i3++;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            now = now2;
                            i = length;
                        }
                    }
                }
                i2++;
                z4 = z;
                arr2 = arr;
                raw2 = raw;
                length = i;
                now2 = now;
                minisApp = this;
            }
            prefs.edit().remove("alarms_json").apply();
            Log.i("MinisApp", "T268 ghost alarm migration: migrated=" + skipped + " skipped=" + i3 + " (prefs cleared)");
        }
    }

    @Override // coil.ImageLoaderFactory
    public ImageLoader newImageLoader() {
        ImageLoader.Builder this_$iv = new ImageLoader.Builder(this).callFactory(new Function0() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MinisApp.newImageLoader$lambda$41();
            }
        });
        ComponentRegistry.Builder $this$newImageLoader_u24lambda_u2442 = new ComponentRegistry.Builder();
        $this$newImageLoader_u24lambda_u2442.add(new MinisImageFetcher.Factory(), String.class);
        $this$newImageLoader_u24lambda_u2442.add(new MinisImageFetcher.UriFactory(), Uri.class);
        $this$newImageLoader_u24lambda_u2442.add(new MinisImageFetcher.MtimeKeyer(), Uri.class);
        $this$newImageLoader_u24lambda_u2442.add(new MinisImageFetcher.StringMtimeKeyer(), String.class);
        return this_$iv.components($this$newImageLoader_u24lambda_u2442.build()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Call.Factory newImageLoader$lambda$41() {
        final OkHttpClient base = new OkHttpClient();
        return new Call.Factory() { // from class: com.openminis.app.MinisApp$$ExternalSyntheticLambda4
            @Override // okhttp3.Call.Factory
            public final Call newCall(Request request) {
                return MinisApp.newImageLoader$lambda$41$lambda$40(base, request);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Call newImageLoader$lambda$41$lambda$40(OkHttpClient $base, Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return NetworkHttp.INSTANCE.client("default", $base).newCall(request);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        boolean dropFormulaCaches;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Object objM13175constructorimpl5;
        super.onTrimMemory(level);
        LoadTestDebugMethods.INSTANCE.noteTrim(level);
        boolean dropCachedSessions = false;
        switch (level) {
            case 10:
            case 15:
            case 40:
            case 60:
            case 80:
                dropFormulaCaches = true;
                break;
            default:
                dropFormulaCaches = false;
                break;
        }
        if (dropFormulaCaches) {
            Log.i("MinisApp", "onTrimMemory(level=" + level + "): releasing formula bitmap caches");
            try {
                Result.Companion companion = Result.INSTANCE;
                MinisApp minisApp = this;
                KatexWebViewPool.INSTANCE.evictAll();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w("MinisApp", "KatexWebViewPool.evictAll failed: " + it.getMessage());
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                MinisApp minisApp2 = this;
                KaTeXRendererCache.INSTANCE.evictAll();
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
            if (it2 != null) {
                Log.w("MinisApp", "KaTeXRendererCache.evictAll failed: " + it2.getMessage());
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                MinisApp minisApp3 = this;
                objM13175constructorimpl3 = Result.m13175constructorimpl(Integer.valueOf(BrowserTabPoolRegistry.INSTANCE.handleMemoryPressure()));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
            if (it3 != null) {
                Log.w("MinisApp", "BrowserTabPoolRegistry.handleMemoryPressure failed: " + it3.getMessage());
            }
            switch (level) {
                case 15:
                case 40:
                case 60:
                case 80:
                    dropCachedSessions = true;
                    break;
            }
            if (dropCachedSessions) {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    MinisApp minisApp4 = this;
                    int freed = ChatViewModelStore.INSTANCE.handleMemoryPressure();
                    objM13175constructorimpl4 = Result.m13175constructorimpl(Integer.valueOf(Log.i("MinisApp", "onTrimMemory(level=" + level + "): released " + freed + " cached session store(s)")));
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                Throwable it4 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                if (it4 != null) {
                    Log.w("MinisApp", "ChatViewModelStore.handleMemoryPressure failed: " + it4.getMessage());
                }
            }
            if (level >= 80) {
                Log.i("MinisApp", "onTrimMemory(level=" + level + "): tearing down the offscreen KaTeX WebView");
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    MinisApp minisApp5 = this;
                    KatexWebViewPool.INSTANCE.releaseWebView();
                    objM13175constructorimpl5 = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.INSTANCE;
                    objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
                Throwable it5 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                if (it5 != null) {
                    Log.w("MinisApp", "KatexWebViewPool.releaseWebView failed: " + it5.getMessage());
                }
            }
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        try {
            LaunchCycleBeacon.INSTANCE.recordCleanExit(this);
        } catch (Throwable t) {
            Log.w("MinisApp", "LaunchCycleBeacon.recordCleanExit failed: " + t.getMessage());
        }
        super.onTerminate();
    }
}
