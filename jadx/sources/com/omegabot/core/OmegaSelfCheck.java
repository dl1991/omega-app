package com.omegabot.core;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.Verifier;
import com.omegabot.ui.OmegaRoutes;
import com.openminis.app.BuildConfig;
import com.openminis.app.MinisApp;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.auth.CopilotDeviceFlow;
import com.openminis.app.auth.KimiDeviceFlow;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.plugins.DshHostManager;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.mibot.plugins.InstalledPlugin;
import com.openminis.app.mibot.plugins.PluginRoutes;
import com.openminis.app.mibot.plugins.PluginStore;
import com.openminis.app.mibot.sandbox.SandboxRoutes;
import com.openminis.app.mibot.vault.VaultRoutes;
import com.openminis.app.mibot.vault.VaultStore;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.mikova.vd.VdScreen;
import com.openminis.app.offload.MinisNotificationListenerService;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.tools.ImageGenerateTool;
import com.openminis.app.tools.ToolExecutionResult;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaSelfCheck.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004HIJKB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u001aJ#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001fH\u0082\bJ\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020$H\u0002J$\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020)J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\"\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010/\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J$\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u001aJ\u0018\u00101\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u00105\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u00106\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001e\u00107\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00109J\u0016\u0010:\u001a\u00020;2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0005J\u000e\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\rJ\u0018\u0010>\u001a\u00020?2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\rH\u0002J\u0016\u0010@\u001a\u00020;2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\rJ\u0006\u0010A\u001a\u00020BJ\u001e\u0010C\u001a\u00020D2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00109R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010F\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/omegabot/core/OmegaSelfCheck;", "", "<init>", "()V", "TOOL", "", "ACT_SHIZUKU_GRANT", "ACT_SANDBOX_REPAIR", "ACT_PLUGINS_START", "ACT_IMAGE_TEST", "ACT_BATTERY", "_last", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/core/OmegaSelfCheck$Report;", "last", "Lkotlinx/coroutines/flow/StateFlow;", "getLast", "()Lkotlinx/coroutines/flow/StateFlow;", "_running", "", "running", "getRunning", "run", "ctx", "Landroid/content/Context;", "deep", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timed", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", "block", "Lkotlin/Function0;", "mapp", "Lcom/openminis/app/MinisApp;", "defaultBase", "t", "Lcom/openminis/app/data/model/ProviderType;", "reach", "Lkotlin/Pair;", ImagesContract.URL, "timeoutMs", "", "models", "imageModel", "imageTest", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Routes.PERMISSIONS, "virtualDisplay", "sandbox", Routes.MCP, "plugins", "vault", "scheduling", "pcLink", Routes.STORAGE, "runAction", "action", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemIntent", "Landroid/content/Intent;", "report", "r", "save", "Ljava/io/File;", "shareIntent", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "ROUTE_PROVIDERS", "ROUTE_DEVICES", "Status", "Fix", "Item", "Report", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaSelfCheck {
    public static final String ACT_BATTERY = "battery";
    public static final String ACT_IMAGE_TEST = "image_test";
    public static final String ACT_PLUGINS_START = "plugins_start";
    public static final String ACT_SANDBOX_REPAIR = "sandbox_repair";
    public static final String ACT_SHIZUKU_GRANT = "shizuku_grant";
    public static final String ROUTE_DEVICES = "omega_devices_tab";
    private static final String ROUTE_PROVIDERS = "providers";
    public static final String TOOL = "self_check";
    public static final OmegaSelfCheck INSTANCE = new OmegaSelfCheck();
    private static final MutableStateFlow<Report> _last = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Report> last = FlowKt.asStateFlow(_last);
    private static final MutableStateFlow<Boolean> _running = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> running = FlowKt.asStateFlow(_running);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck", f = "OmegaSelfCheck.kt", i = {0, 0}, l = {378}, m = "execute", n = {"this", ChatSearchUnits.TITLE}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaSelfCheck.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$sandbox$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck", f = "OmegaSelfCheck.kt", i = {}, l = {230}, m = "sandbox", n = {}, s = {})
    static final class C13631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13631(Continuation<? super C13631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaSelfCheck.this.sandbox(null, false, this);
        }
    }

    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/omegabot/core/OmegaSelfCheck$Status;", "", "zh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getZh", "()Ljava/lang/String;", "PASS", "FAIL", "UNSET", "INFO", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        PASS("通过"),
        FAIL("失败"),
        UNSET("未配置"),
        INFO("提示");

        private final String zh;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Status(String zh) {
            this.zh = zh;
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final String getZh() {
            return this.zh;
        }
    }

    private OmegaSelfCheck() {
    }

    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/omegabot/core/OmegaSelfCheck$Fix;", "", "label", "", "route", "intent", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getRoute", "getIntent", "getAction", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Fix {
        public static final int $stable = 0;
        private final String action;
        private final String intent;
        private final String label;
        private final String route;

        public static /* synthetic */ Fix copy$default(Fix fix, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fix.label;
            }
            if ((i & 2) != 0) {
                str2 = fix.route;
            }
            if ((i & 4) != 0) {
                str3 = fix.intent;
            }
            if ((i & 8) != 0) {
                str4 = fix.action;
            }
            return fix.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIntent() {
            return this.intent;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        public final Fix copy(String label, String route, String intent, String action) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Fix(label, route, intent, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fix)) {
                return false;
            }
            Fix fix = (Fix) other;
            return Intrinsics.areEqual(this.label, fix.label) && Intrinsics.areEqual(this.route, fix.route) && Intrinsics.areEqual(this.intent, fix.intent) && Intrinsics.areEqual(this.action, fix.action);
        }

        public int hashCode() {
            return (((((this.label.hashCode() * 31) + (this.route == null ? 0 : this.route.hashCode())) * 31) + (this.intent == null ? 0 : this.intent.hashCode())) * 31) + (this.action != null ? this.action.hashCode() : 0);
        }

        public String toString() {
            return "Fix(label=" + this.label + ", route=" + this.route + ", intent=" + this.intent + ", action=" + this.action + ")";
        }

        public Fix(String label, String route, String intent, String action) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.route = route;
            this.intent = intent;
            this.action = action;
        }

        public /* synthetic */ Fix(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }

        public final String getAction() {
            return this.action;
        }

        public final String getIntent() {
            return this.intent;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getRoute() {
            return this.route;
        }
    }

    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/omegabot/core/OmegaSelfCheck$Item;", "", "id", "", "group", ChatSearchUnits.TITLE, NotificationCompat.CATEGORY_STATUS, "Lcom/omegabot/core/OmegaSelfCheck$Status;", "detail", "fix", "Lcom/omegabot/core/OmegaSelfCheck$Fix;", "ms", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/omegabot/core/OmegaSelfCheck$Status;Ljava/lang/String;Lcom/omegabot/core/OmegaSelfCheck$Fix;J)V", "getId", "()Ljava/lang/String;", "getGroup", "getTitle", "getStatus", "()Lcom/omegabot/core/OmegaSelfCheck$Status;", "getDetail", "getFix", "()Lcom/omegabot/core/OmegaSelfCheck$Fix;", "getMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String detail;
        private final Fix fix;
        private final String group;
        private final String id;
        private final long ms;
        private final Status status;
        private final String title;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, Status status, String str4, Fix fix, long j, int i, Object obj) {
            return item.copy((i & 1) != 0 ? item.id : str, (i & 2) != 0 ? item.group : str2, (i & 4) != 0 ? item.title : str3, (i & 8) != 0 ? item.status : status, (i & 16) != 0 ? item.detail : str4, (i & 32) != 0 ? item.fix : fix, (i & 64) != 0 ? item.ms : j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Fix getFix() {
            return this.fix;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getMs() {
            return this.ms;
        }

        public final Item copy(String id, String group, String title, Status status, String detail, Fix fix, long ms) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Item(id, group, title, status, detail, fix, ms);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.group, item.group) && Intrinsics.areEqual(this.title, item.title) && this.status == item.status && Intrinsics.areEqual(this.detail, item.detail) && Intrinsics.areEqual(this.fix, item.fix) && this.ms == item.ms;
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.group.hashCode()) * 31) + this.title.hashCode()) * 31) + this.status.hashCode()) * 31) + this.detail.hashCode()) * 31) + (this.fix == null ? 0 : this.fix.hashCode())) * 31) + Long.hashCode(this.ms);
        }

        public String toString() {
            return "Item(id=" + this.id + ", group=" + this.group + ", title=" + this.title + ", status=" + this.status + ", detail=" + this.detail + ", fix=" + this.fix + ", ms=" + this.ms + ")";
        }

        public Item(String id, String group, String title, Status status, String detail, Fix fix, long ms) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.id = id;
            this.group = group;
            this.title = title;
            this.status = status;
            this.detail = detail;
            this.fix = fix;
            this.ms = ms;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Item(String str, String str2, String str3, Status status, String str4, Fix fix, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Fix fix2;
            long j2;
            if ((i & 32) == 0) {
                fix2 = fix;
            } else {
                fix2 = null;
            }
            if ((i & 64) == 0) {
                j2 = j;
            } else {
                j2 = 0;
            }
            this(str, str2, str3, status, str4, fix2, j2);
        }

        public final String getId() {
            return this.id;
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Status getStatus() {
            return this.status;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final Fix getFix() {
            return this.fix;
        }

        public final long getMs() {
            return this.ms;
        }
    }

    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J#\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u000eHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/omegabot/core/OmegaSelfCheck$Report;", "", "items", "", "Lcom/omegabot/core/OmegaSelfCheck$Item;", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/util/List;J)V", "getItems", "()Ljava/util/List;", "getAt", "()J", "pass", "", "getPass", "()I", "fail", "getFail", "unset", "getUnset", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final long at;
        private final List<Item> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                list = report.items;
            }
            if ((i & 2) != 0) {
                j = report.at;
            }
            return report.copy(list, j);
        }

        public final List<Item> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final Report copy(List<Item> items, long at) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Report(items, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return Intrinsics.areEqual(this.items, report.items) && this.at == report.at;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "Report(items=" + this.items + ", at=" + this.at + ")";
        }

        public Report(List<Item> items, long at) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final List<Item> getItems() {
            return this.items;
        }

        public final int getPass() {
            Iterable $this$count$iv = this.items;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Item it = (Item) element$iv;
                if ((it.getStatus() == Status.PASS) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final int getFail() {
            Iterable $this$count$iv = this.items;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Item it = (Item) element$iv;
                if ((it.getStatus() == Status.FAIL) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final int getUnset() {
            Iterable $this$count$iv = this.items;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Item it = (Item) element$iv;
                if ((it.getStatus() == Status.UNSET) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }
    }

    public final StateFlow<Report> getLast() {
        return last;
    }

    public final StateFlow<Boolean> getRunning() {
        return running;
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/omegabot/core/OmegaSelfCheck$Report;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$run$2", f = "OmegaSelfCheck.kt", i = {0, 0}, l = {88}, m = "invokeSuspend", n = {"$this$withContext", KnowledgeIndex.APP}, s = {"L$0", "L$1"})
    static final class C13612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Report>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ boolean $deep;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13612(Context context, boolean z, Continuation<? super C13612> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$deep = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13612 c13612 = new C13612(this.$ctx, this.$deep, continuation);
            c13612.L$0 = obj;
            return c13612;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Report> continuation) {
            return ((C13612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Context app;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                        app = this.$ctx.getApplicationContext();
                        OmegaSelfCheck._running.setValue(Boxing.boxBoolean(true));
                        this.L$0 = $this$withContext;
                        this.L$1 = app;
                        this.label = 1;
                        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new OmegaSelfCheck$run$2$items$1(app, this.$deep, null), this);
                        if (objCoroutineScope == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objCoroutineScope;
                        break;
                    case 1:
                        Context app2 = (Context) this.L$1;
                        ResultKt.throwOnFailure($result);
                        app = app2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    List items = (List) $result;
                    Report it = new Report(items, System.currentTimeMillis());
                    OmegaSelfCheck._last.setValue(it);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                        Intrinsics.checkNotNull(app);
                        Result.m13175constructorimpl(omegaSelfCheck.save(app, it));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    OmegaSelfCheck._running.setValue(Boxing.boxBoolean(false));
                    return it;
                } catch (Throwable th2) {
                    th = th2;
                    OmegaSelfCheck._running.setValue(Boxing.boxBoolean(false));
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static /* synthetic */ Object run$default(OmegaSelfCheck omegaSelfCheck, Context context, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return omegaSelfCheck.run(context, z, continuation);
    }

    public final Object run(Context ctx, boolean deep, Continuation<? super Report> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C13612(ctx, deep, null), continuation);
    }

    private final List<Item> timed(Function0<? extends List<Item>> block) {
        Object objM13175constructorimpl;
        long t0 = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(block.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            objM13175constructorimpl = CollectionsKt.listOf(new Item("error", "内部", "自检出错", Status.FAIL, it.getClass().getSimpleName() + ": " + it.getMessage(), null, 0L, 96, null));
        }
        Iterable r = (List) objM13175constructorimpl;
        long dt = System.currentTimeMillis() - t0;
        Iterable $this$map$iv = r;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Item it2 = (Item) item$iv$iv;
            Collection destination$iv$iv2 = destination$iv$iv;
            destination$iv$iv2.add(it2.getMs() == 0 ? Item.copy$default(it2, null, null, null, null, null, null, dt, 63, null) : it2);
            destination$iv$iv = destination$iv$iv2;
            $this$map$iv = $this$map$iv;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MinisApp mapp(Context ctx) {
        Context applicationContext = ctx.getApplicationContext();
        if (applicationContext instanceof MinisApp) {
            return (MinisApp) applicationContext;
        }
        return null;
    }

    private final String defaultBase(ProviderType t) {
        switch (WhenMappings.$EnumSwitchMapping$0[t.ordinal()]) {
            case 1:
                return "https://api.anthropic.com";
            case 2:
                return "https://generativelanguage.googleapis.com";
            case 3:
                return "https://api.openai.com";
            case 4:
                return "https://openrouter.ai/api";
            case 5:
                return "https://api.x.ai";
            case 6:
                return KimiDeviceFlow.CODING_API_BASE;
            case 7:
                return CopilotDeviceFlow.API_BASE;
            default:
                return null;
        }
    }

    public static /* synthetic */ Pair reach$default(OmegaSelfCheck omegaSelfCheck, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6000;
        }
        return omegaSelfCheck.reach(str, i);
    }

    public final Pair<Boolean, String> reach(String url, int timeoutMs) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
            c.setConnectTimeout(timeoutMs);
            c.setReadTimeout(timeoutMs);
            c.setRequestMethod(ShareTarget.METHOD_GET);
            c.setInstanceFollowRedirects(false);
            c.setRequestProperty(HttpHeaders.USER_AGENT, "OmegaBot-SelfCheck");
            try {
                int code = c.getResponseCode();
                Pair pair = TuplesKt.to(true, "HTTP " + code);
                c.disconnect();
                objM13175constructorimpl = Result.m13175constructorimpl(pair);
            } catch (Throwable th) {
                c.disconnect();
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            String simpleName = it.getClass().getSimpleName();
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            objM13175constructorimpl = TuplesKt.to(false, StringsKt.take(simpleName + ": " + message, 140));
        }
        return (Pair) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<Item> models(Context ctx, boolean deep) {
        ProviderRepository providerRepositoryOrNull;
        Object objM13175constructorimpl;
        StringBuilder sb;
        StringBuilder sbAppend;
        Item item;
        MinisApp minisAppMapp = mapp(ctx);
        if (minisAppMapp == null || (providerRepositoryOrNull = minisAppMapp.getProviderRepositoryOrNull()) == null) {
            return CollectionsKt.listOf(new Item("models", "模型", "模型服务商", Status.FAIL, "应用仍在初始化（安全模式？）", new Fix("去设置", "providers", null, null, 12, null), 0L, 64, null));
        }
        ProviderRepository providerRepository = providerRepositoryOrNull;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            List<ProviderInstance> instances = providerRepository.getInstances();
            ArrayList arrayList = new ArrayList();
            for (Object obj : instances) {
                if (((ProviderInstance) obj).isEnabled()) {
                    arrayList.add(obj);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List list = (List) objM13175constructorimpl;
        if (list.isEmpty()) {
            return CollectionsKt.listOf(new Item("models", "模型", "模型服务商", Status.UNSET, "还没有添加任何服务商", new Fix("去添加", "providers", null, null, 12, null), 0L, 64, null));
        }
        if (!deep) {
            return CollectionsKt.listOf(new Item("models", "模型", "模型服务商", Status.PASS, "已启用 " + list.size() + " 个：" + StringsKt.take(CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaSelfCheck$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OmegaSelfCheck.models$lambda$7((ProviderInstance) obj2);
                }
            }, 31, null), 80), new Fix("管理", "providers", null, null, 12, null), 0L, 64, null));
        }
        List<ProviderInstance> listTake = CollectionsKt.take(list, 6);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (ProviderInstance providerInstance : listTake) {
            String customBaseURL = providerInstance.getCustomBaseURL();
            if (customBaseURL == null) {
                customBaseURL = INSTANCE.defaultBase(providerInstance.getProviderType());
            } else {
                if (StringsKt.isBlank(customBaseURL)) {
                    customBaseURL = null;
                }
                if (customBaseURL == null) {
                    customBaseURL = INSTANCE.defaultBase(providerInstance.getProviderType());
                }
            }
            if (customBaseURL == null) {
                item = new Item("model:" + providerInstance.getId(), "模型", providerInstance.getLabel(), Status.INFO, providerInstance.getProviderType().getDisplayName() + "：无法确定地址，跳过连通性测试", new Fix("查看", "providers", null, null, 12, null), 0L, 64, 0 == true ? 1 : 0);
            } else {
                Pair pairReach$default = reach$default(INSTANCE, customBaseURL, 0, 2, null);
                boolean zBooleanValue = ((Boolean) pairReach$default.component1()).booleanValue();
                String str = (String) pairReach$default.component2();
                String str2 = "model:" + providerInstance.getId();
                String label = providerInstance.getLabel();
                Status status = zBooleanValue ? Status.PASS : Status.FAIL;
                if (zBooleanValue) {
                    sb = new StringBuilder();
                    sbAppend = sb.append("可连接（").append(str).append("）");
                } else {
                    sb = new StringBuilder();
                    sbAppend = sb.append("连不上：").append(str);
                }
                item = new Item(str2, "模型", label, status, sbAppend.toString() + ScheduledTaskDetailModel.CARD_SEPARATOR + StringsKt.take(customBaseURL, 60), new Fix(zBooleanValue ? "管理" : "去设置", "providers", null, null, 12, null), 0L, 64, null);
            }
            arrayList2.add(item);
            list = list;
            providerRepository = providerRepository;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence models$lambda$7(ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Item imageModel(Context ctx) {
        ProviderRepository repo;
        Object objM13175constructorimpl;
        MinisApp minisAppMapp = mapp(ctx);
        if (minisAppMapp == null || (repo = minisAppMapp.getProviderRepositoryOrNull()) == null) {
            return new Item(Verifier.IMAGE, "模型", "生图模型", Status.FAIL, "应用仍在初始化", null, 0L, 96, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(repo.imageGenerationEntries(ImageGenerateTool.INSTANCE.preferredEntryId(ctx)));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List list = (List) objM13175constructorimpl;
        if (list.isEmpty()) {
            return new Item(Verifier.IMAGE, "模型", "生图模型", Status.UNSET, "没有可用的生图模型（如 agnes-image-2.1-flash、gpt-image-1）", new Fix("去添加", "providers", null, null, 12, null), 0L, 64, null);
        }
        return new Item(Verifier.IMAGE, "模型", "生图模型", Status.PASS, "可用：" + CollectionsKt.joinToString$default(CollectionsKt.take(list, 3), null, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaSelfCheck$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaSelfCheck.imageModel$lambda$11((ModelEntry) obj);
            }
        }, 31, null) + "（点「测试」生成一张小图）", new Fix("测试生图", null, null, ACT_IMAGE_TEST, 6, null), 0L, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence imageModel$lambda$11(ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getModel().getId();
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$imageTest$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$imageTest$2", f = "OmegaSelfCheck.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends String>>, Object> {
        final /* synthetic */ Context $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Boolean, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws JSONException {
            ProviderRepository repo;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MinisApp minisAppMapp = OmegaSelfCheck.INSTANCE.mapp(this.$ctx);
                    if (minisAppMapp == null || (repo = minisAppMapp.getProviderRepositoryOrNull()) == null) {
                        return TuplesKt.to(Boxing.boxBoolean(false), "应用仍在初始化");
                    }
                    JSONObject args = new JSONObject().put(DshToolRegistry.TITLE, "自检生图").put(PageDialog.PROMPT, "a small orange cat icon, flat style, white background").put("size", "1K");
                    this.label = 1;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, new OmegaSelfCheck$imageTest$2$r$1(this.$ctx, repo, args, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeoutOrNull;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ToolExecutionResult r = (ToolExecutionResult) $result;
            if (r == null) {
                return TuplesKt.to(Boxing.boxBoolean(false), "超时（120 秒）");
            }
            return TuplesKt.to(Boxing.boxBoolean(r.getSuccess()), StringsKt.take((String) SequencesKt.first(StringsKt.lineSequence(r.getOutput())), 200));
        }
    }

    public final Object imageTest(Context ctx, Continuation<? super Pair<Boolean, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Item> permissions(Context ctx) {
        Object objM13175constructorimpl;
        String str;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Object objM13175constructorimpl5;
        List out = new ArrayList();
        Object obj = false;
        boolean a11y = MinisAccessibilityService.INSTANCE.getInstance() != null;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            String string = Settings.Secure.getString(ctx.getContentResolver(), "enabled_accessibility_services");
            if (string == null) {
                string = "";
            }
            String packageName = ctx.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(StringsKt.contains$default((CharSequence) string, (CharSequence) packageName, false, 2, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = obj;
        }
        boolean a11yListed = ((Boolean) objM13175constructorimpl).booleanValue();
        List list = out;
        Status status = a11y ? Status.PASS : Status.FAIL;
        if (a11y) {
            str = "运行中：Agent 可以读屏、点击、输入（phone_app 工具）";
        } else {
            str = a11yListed ? "已在系统里打开但没有连上：关掉再打开一次，或重启手机" : "未开启：Agent 读不到屏幕、点不了。侧载安装的包需要先「允许受限设置」";
        }
        list.add(new Item("a11y", "权限", "无障碍服务", status, str, new Fix(ShizukuManager.INSTANCE.isReady() ? "一键开启" : "开启引导", OmegaRoutes.A11Y_GUIDE, null, null, 12, null), 0L, 64, null));
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Boolean.valueOf(NotificationManagerCompat.getEnabledListenerPackages(ctx).contains(ctx.getPackageName())));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = obj;
        }
        boolean nls = ((Boolean) objM13175constructorimpl2).booleanValue();
        out.add(new Item("notif_listener", "权限", "通知读取", nls ? Status.PASS : Status.UNSET, nls ? "已授权" : "未授权：Agent 不能读状态栏通知", new Fix("去设置", null, MinisNotificationListenerService.SETTINGS_ACTION, null, 10, null), 0L, 64, null));
        boolean post = Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(ctx, "android.permission.POST_NOTIFICATIONS") == 0;
        out.add(new Item("post_notif", "权限", "发送通知", post ? Status.PASS : Status.FAIL, post ? "已允许" : "未允许：确认请求和后台结果收不到", new Fix("去设置", null, "android.settings.APP_NOTIFICATION_SETTINGS", null, 10, null), 0L, 64, null));
        boolean overlay = Settings.canDrawOverlays(ctx);
        out.add(new Item("overlay", "权限", "悬浮窗", overlay ? Status.PASS : Status.UNSET, overlay ? "已允许" : "未允许：后台操控时看不到进度胶囊", new Fix("去设置", null, "android.settings.action.MANAGE_OVERLAY_PERMISSION", null, 10, null), 0L, 64, null));
        try {
            Result.Companion companion5 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck3 = this;
            objM13175constructorimpl3 = Result.m13175constructorimpl(Boolean.valueOf(((PowerManager) ctx.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(ctx.getPackageName())));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
            objM13175constructorimpl3 = obj;
        }
        boolean battery = ((Boolean) objM13175constructorimpl3).booleanValue();
        out.add(new Item(ACT_BATTERY, "权限", "电池优化豁免", battery ? Status.PASS : Status.UNSET, battery ? "已豁免" : "未豁免：长任务和定时任务可能被系统暂停", new Fix("一键修复", null, null, ACT_BATTERY, 6, null), 0L, 64, null));
        out.add(new Item("projection", "权限", "屏幕录制（MediaProjection）", Status.INFO, Build.VERSION.SDK_INT >= 30 ? "Omega 不需要：截图走无障碍（Android 11+）或虚拟屏自身画面" : "Android 10 及以下截图需要 Shizuku（screencap）", null, 0L, 96, null));
        try {
            Result.Companion companion7 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck4 = this;
            objM13175constructorimpl4 = Result.m13175constructorimpl(ShizukuManager.INSTANCE.getSnapshot().getValue().getState().name());
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
            objM13175constructorimpl4 = "?";
        }
        String shizuku = (String) objM13175constructorimpl4;
        try {
            Result.Companion companion9 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck5 = this;
            objM13175constructorimpl5 = Result.m13175constructorimpl(Boolean.valueOf(ShizukuManager.INSTANCE.isReady()));
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
        }
        boolean ready = ((Boolean) (Result.m13181isFailureimpl(objM13175constructorimpl5) ? false : objM13175constructorimpl5)).booleanValue();
        out.add(new Item(Routes.SHIZUKU, "权限", "Shizuku", ready ? Status.PASS : Status.UNSET, ready ? "已就绪：可一键开启无障碍、在虚拟屏运行其他应用" : "状态 " + shizuku + "：不是必需，但有它才能一键授权和用虚拟屏", ready ? new Fix("一键授权全部", null, null, ACT_SHIZUKU_GRANT, 6, null) : new Fix("去设置", OmegaRoutes.ONBOARDING, null, null, 12, null), 0L, 64, null));
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Item virtualDisplay(Context ctx, boolean deep) {
        MikovaDisplayManager vdManager;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        MinisApp minisAppMapp = mapp(ctx);
        if (minisAppMapp == null || (vdManager = minisAppMapp.getVdManager()) == null) {
            return new Item("vd", "手机", "虚拟屏", Status.FAIL, "应用未初始化", null, 0L, 96, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(vdManager.shellAvailable()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        boolean zBooleanValue = ((Boolean) objM13175constructorimpl).booleanValue();
        if (!deep) {
            return new Item("vd", "手机", "虚拟屏", zBooleanValue ? Status.PASS : Status.UNSET, zBooleanValue ? "可用（受信任屏，能跑其他应用）" : "只有本进程屏", null, 0L, 96, null);
        }
        int size = vdManager.getScreens().getValue().size();
        if (!vdManager.canCreate()) {
            return new Item("vd", "手机", "虚拟屏", Status.PASS, "已有 " + size + " 块（已达上限）", new Fix("查看", ROUTE_DEVICES, null, null, 12, null), 0L, 64, null == true ? 1 : 0);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck2 = this;
            VdScreen vdScreenCreate = vdManager.create("自检");
            String str = vdScreenCreate.getWidth() + "×" + vdScreenCreate.getHeight() + ScheduledTaskDetailModel.CARD_SEPARATOR + vdScreenCreate.getBackend();
            vdManager.close(vdScreenCreate.getDisplayId());
            objM13175constructorimpl2 = Result.m13175constructorimpl(str);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
        if (thM13178exceptionOrNullimpl != null) {
            return new Item("vd", "手机", "虚拟屏", Status.FAIL, StringsKt.take("启动失败：" + thM13178exceptionOrNullimpl.getMessage(), 160), new Fix("查看", ROUTE_DEVICES, null, null, 12, null), 0L, 64, null);
        }
        String str2 = (String) objM13175constructorimpl2;
        return zBooleanValue ? new Item("vd", "手机", "虚拟屏", Status.PASS, "启动成功（" + str2 + "），可在虚拟屏运行其他应用", new Fix("查看", ROUTE_DEVICES, null, null, 12, null), 0L, 64, null) : new Item("vd", "手机", "虚拟屏", Status.UNSET, "能创建（" + str2 + "），但没有 Shizuku/内置助手，第三方应用只能在主屏运行", new Fix("去设置", OmegaRoutes.ONBOARDING, null, null, 12, null), 0L, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object sandbox(Context ctx, boolean deep, Continuation<? super List<Item>> continuation) {
        C13631 c13631;
        Object objWithTimeoutOrNull;
        Item sb;
        if (continuation instanceof C13631) {
            c13631 = (C13631) continuation;
            if ((c13631.label & Integer.MIN_VALUE) != 0) {
                c13631.label -= Integer.MIN_VALUE;
            } else {
                c13631 = new C13631(continuation);
            }
        } else {
            c13631 = new C13631(continuation);
        }
        Object $result = c13631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                File lib = new File(ctx.getApplicationInfo().nativeLibraryDir, "libproot.so");
                if (!deep) {
                    return CollectionsKt.listOf(new Item("sandbox", "运行环境", "沙箱（PRoot）", lib.exists() ? Status.PASS : Status.FAIL, lib.exists() ? "已安装" : "缺少 libproot.so", null, 0L, 96, null));
                }
                OmegaSelfCheck$sandbox$rep$1 omegaSelfCheck$sandbox$rep$1 = new OmegaSelfCheck$sandbox$rep$1(ctx, null);
                c13631.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(45000L, omegaSelfCheck$sandbox$rep$1, c13631);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SandboxDoctor.Report rep = (SandboxDoctor.Report) objWithTimeoutOrNull;
        if (rep == null) {
            sb = new Item("sandbox", "运行环境", "沙箱（PRoot）", Status.FAIL, "45 秒没有完成检查", new Fix("修复沙箱", null, null, ACT_SANDBOX_REPAIR, 6, null), 0L, 64, null);
        } else {
            sb = new Item("sandbox", "运行环境", "沙箱（PRoot）", rep.getHealthy() ? Status.PASS : Status.FAIL, rep.getHealthy() ? StringsKt.take(CollectionsKt.joinToString$default(rep.getSteps(), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaSelfCheck$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaSelfCheck.sandbox$lambda$21((SandboxDoctor.Step) obj);
                }
            }, 30, null), 160) : rep.getSummary(), rep.getHealthy() ? new Fix("打开", SandboxRoutes.SANDBOX, null, null, 12, null) : new Fix("修复沙箱", null, null, ACT_SANDBOX_REPAIR, 6, null), 0L, 64, null);
        }
        Item term = new Item("terminal", "运行环境", "终端", rep != null && rep.getHealthy() ? Status.PASS : Status.FAIL, rep != null && rep.getHealthy() ? "沙箱可用，终端可以打开" : "依赖沙箱：先修复沙箱", new Fix("打开终端", Routes.terminal$default(Routes.INSTANCE, null, null, 3, null), null, null, 12, null), 0L, 64, null);
        return CollectionsKt.listOf((Object[]) new Item[]{sb, term});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sandbox$lambda$21(SandboxDoctor.Step it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        String label = it.getLabel();
        if (StringsKt.isBlank(it.getDetail())) {
            str = "";
        } else {
            str = "(" + it.getDetail() + ")";
        }
        return label + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Item mcp(Context ctx, boolean deep) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        ArrayList arrayListEmptyList;
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                MinisApp minisAppMapp = mapp(ctx);
                objM13175constructorimpl = Result.m13175constructorimpl(minisAppMapp != null ? minisAppMapp.getMcpRepository() : null);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        MCPRepository mCPRepository = (MCPRepository) objM13175constructorimpl;
        if (mCPRepository == null) {
            return new Item(Routes.MCP, "能力", "MCP 服务器", Status.FAIL, "应用未初始化", null, 0L, 96, null);
        }
        MCPRepository mCPRepository2 = mCPRepository;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            List<MCPRepository.MCPServerConfig> value = mCPRepository2.getServers().getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (((MCPRepository.MCPServerConfig) obj).getEnabled()) {
                    arrayList.add(obj);
                }
            }
            objM13175constructorimpl2 = Result.m13175constructorimpl(arrayList);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = listEmptyList;
        }
        List list = (List) objM13175constructorimpl2;
        if (list.isEmpty()) {
            return new Item(Routes.MCP, "能力", "MCP 服务器", Status.UNSET, "没有配置（可选）", new Fix("去添加", Routes.MCP, null, null, 12, null), 0L, 64, null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            String url = ((MCPRepository.MCPServerConfig) obj2).getUrl();
            if (!(url == null || StringsKt.isBlank(url))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (deep) {
            List<MCPRepository.MCPServerConfig> listTake = CollectionsKt.take(arrayList3, 5);
            ArrayList arrayList4 = new ArrayList();
            for (MCPRepository.MCPServerConfig mCPServerConfig : listTake) {
                OmegaSelfCheck omegaSelfCheck2 = INSTANCE;
                String url2 = mCPServerConfig.getUrl();
                Intrinsics.checkNotNull(url2);
                MCPRepository mCPRepository3 = mCPRepository2;
                List list2 = listTake;
                Pair pairReach$default = reach$default(omegaSelfCheck2, url2, 0, 2, null);
                String str = ((Boolean) pairReach$default.component1()).booleanValue() ? null : mCPServerConfig.getId() + "：" + ((String) pairReach$default.component2());
                if (str != null) {
                    arrayList4.add(str);
                }
                listTake = list2;
                mCPRepository2 = mCPRepository3;
            }
            arrayListEmptyList = arrayList4;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return new Item(Routes.MCP, "能力", "MCP 服务器", arrayListEmptyList.isEmpty() ? Status.PASS : Status.FAIL, (arrayListEmptyList.isEmpty() ? new StringBuilder().append(list.size()).append(" 个已启用（HTTP ").append(arrayList3.size()).append(" 个可连接，stdio ").append(list.size() - arrayList3.size()).append(" 个在沙箱里启动）") : new StringBuilder().append("连不上：").append(StringsKt.take(CollectionsKt.joinToString$default(arrayListEmptyList, "；", null, null, 0, null, null, 62, null), 160))).toString(), new Fix("管理", Routes.MCP, null, null, 12, null), 0L, 64, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Item> plugins(Context ctx, boolean deep) {
        Object objM13175constructorimpl;
        int running2;
        StringBuilder sb;
        StringBuilder sbAppend;
        List out = new ArrayList();
        if (deep) {
            Pair pairReach$default = reach$default(this, "https://api.skillhub.cn/api/v1/plugins?page=1&page_size=1&scope=verified", 0, 2, null);
            boolean ok = ((Boolean) pairReach$default.component1()).booleanValue();
            String why = (String) pairReach$default.component2();
            List list = out;
            Status status = (ok && StringsKt.startsWith$default(why, "HTTP 2", false, 2, (Object) null)) ? Status.PASS : Status.FAIL;
            if (ok) {
                sb = new StringBuilder();
                sbAppend = sb.append("SkillHub 可连接（").append(why).append("）");
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append("连不上 SkillHub：").append(why);
            }
            list.add(new Item("market", "能力", "插件市场", status, sbAppend.toString(), new Fix("打开市场", PluginRoutes.MARKET, null, null, 12, null), 0L, 64, null));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.toList(PluginStore.INSTANCE.flow(ctx).getValue().values()));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List installed = (List) objM13175constructorimpl;
        if (installed.isEmpty()) {
            out.add(new Item("plugins", "能力", "已装插件", Status.UNSET, "还没有安装插件（可选）", new Fix("打开市场", PluginRoutes.MARKET, null, null, 12, null), 0L, 64, null));
        } else {
            List $this$count$iv = installed;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                running2 = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    InstalledPlugin it = (InstalledPlugin) element$iv;
                    if (DshHostManager.INSTANCE.isRunning(it.getFullName()) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                running2 = count$iv;
            }
            List $this$filter$iv = installed;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                InstalledPlugin it2 = (InstalledPlugin) element$iv$iv;
                if (OmegaPlugins.INSTANCE.shouldRestore(it2)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable wantRun = (List) destination$iv$iv;
            Iterable $this$filter$iv2 = wantRun;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                InstalledPlugin it3 = (InstalledPlugin) element$iv$iv2;
                if (!DshHostManager.INSTANCE.isRunning(it3.getFullName())) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            List down = (List) destination$iv$iv2;
            out.add(new Item("plugins", "能力", "已装插件", down.isEmpty() ? Status.PASS : Status.FAIL, "已装 " + installed.size() + " 个，运行中 " + running2 + " 个" + (!down.isEmpty() ? StringsKt.take("；未加载：" + CollectionsKt.joinToString$default(down, null, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaSelfCheck$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaSelfCheck.plugins$lambda$32((InstalledPlugin) obj);
                }
            }, 31, null), 120) : ""), !down.isEmpty() ? new Fix("一键启动", null, null, ACT_PLUGINS_START, 6, null) : new Fix("查看", PluginRoutes.MARKET, null, null, 12, null), 0L, 64, null));
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence plugins$lambda$32(InstalledPlugin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringAfter$default(it.getFullName(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Item vault(Context ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaSelfCheck omegaSelfCheck = this;
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(VaultStore.INSTANCE.entries(ctx).getValue().size()));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = -1;
        }
        int iIntValue = ((Number) objM13175constructorimpl).intValue();
        if (iIntValue < 0) {
            return new Item("vault", "账号", "账号台账 / 连接", Status.FAIL, "读取失败", new Fix("打开", VaultRoutes.LIST, null, null, 12, null), 0L, 64, null);
        }
        if (iIntValue == 0) {
            return new Item("vault", "账号", "账号台账 / 连接", Status.UNSET, "还没有保存账号（可选）", new Fix("去添加", VaultRoutes.LIST, null, null, 12, null), 0L, 64, null);
        }
        return new Item("vault", "账号", "账号台账 / 连接", Status.PASS, "已保存 " + iIntValue + " 个账号（密钥加密存储，Agent 只用占位符）", new Fix("打开", VaultRoutes.LIST, null, null, 12, null), 0L, 64, null == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    public final List<Item> scheduling(Context ctx) {
        Object objM13175constructorimpl;
        boolean z;
        AlarmManager am = (AlarmManager) ctx.getSystemService(AlarmManager.class);
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Result.Companion companion = Result.INSTANCE;
                OmegaSelfCheck omegaSelfCheck = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(am.canScheduleExactAlarms()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            z = ((Boolean) objM13175constructorimpl).booleanValue();
        }
        boolean exact = z;
        return CollectionsKt.listOf(new Item("alarms", "系统", "定时任务 / 精确闹钟", exact ? Status.PASS : Status.FAIL, exact ? "可以按时触发定时任务" : "精确闹钟权限被关闭：定时任务可能延迟", exact ? new Fix("查看定时任务", Routes.SCHEDULED_TASKS, null, null, 12, null) : new Fix("去设置", null, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM", null, 10, null), 0L, 64, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Item pcLink(Context ctx) {
        return new Item("pc", "手机与电脑", "连接电脑", Status.UNSET, "电脑连接服务还没启用（1.0.8 只有说明页）；现在可用 Tailscale + SSH / MCP", new Fix("查看方式", OmegaRoutes.PC_LINK, null, null, 12, null), 0L, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Item storage(Context ctx) {
        StatFs st = new StatFs(ctx.getFilesDir().getAbsolutePath());
        long free = st.getAvailableBytes();
        double gb = free / 1.073741824E9d;
        Status status = gb >= 1.0d ? Status.PASS : Status.FAIL;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(gb)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new Item(Routes.STORAGE, "系统", "存储空间", status, "可用 " + str + " GB" + (gb < 1.0d ? "：低于 1 GB，沙箱和插件可能装不下" : ""), new Fix("查看", Routes.STORAGE, null, null, 12, null), 0L, 64, null);
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaSelfCheck$runAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaSelfCheck$runAction$2", f = "OmegaSelfCheck.kt", i = {}, l = {314, 315}, m = "invokeSuspend", n = {}, s = {})
    static final class C13622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $action;
        final /* synthetic */ Context $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13622(Context context, String str, Continuation<? super C13622> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$action = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13622(this.$ctx, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C13622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:41:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            boolean ok;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context app = this.$ctx.getApplicationContext();
                    String str2 = this.$action;
                    switch (str2) {
                        case "image_test":
                            OmegaSelfCheck omegaSelfCheck = OmegaSelfCheck.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            this.label = 2;
                            Object objImageTest = omegaSelfCheck.imageTest(app, this);
                            if (objImageTest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objImageTest;
                            Pair pair = (Pair) $result;
                            ok = ((Boolean) pair.component1()).booleanValue();
                            String why = (String) pair.component2();
                            if (ok) {
                                str = "生图成功：";
                            } else {
                                str = "生图失败：";
                            }
                            return str + why;
                        case "shizuku_grant":
                            OmegaShizuku omegaShizuku = OmegaShizuku.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            return CollectionsKt.joinToString$default(omegaShizuku.grantAll(app), "；", null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaSelfCheck$runAction$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OmegaSelfCheck.C13622.invokeSuspend$lambda$0((OmegaShizuku.Grant) obj);
                                }
                            }, 30, null);
                        case "plugins_start":
                            OmegaPlugins omegaPlugins = OmegaPlugins.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            this.label = 1;
                            Object objRestore = omegaPlugins.restore(app, true, this);
                            if (objRestore == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objRestore;
                            return "已启动 " + $result + " 个插件宿主";
                        case "battery":
                            OmegaShizuku omegaShizuku2 = OmegaShizuku.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            omegaShizuku2.m9039requestBatteryExemptionIoAF18A(app);
                            return "已打开电池优化设置";
                        case "sandbox_repair":
                            SandboxDoctor sandboxDoctor = SandboxDoctor.INSTANCE;
                            Intrinsics.checkNotNull(app);
                            SandboxDoctor.repair$default(sandboxDoctor, app, false, null, 4, null);
                            return "正在修复沙箱（在后台进行）";
                        default:
                            if (str2.equals(OmegaSelfCheck.ACT_IMAGE_TEST)) {
                                OmegaSelfCheck omegaSelfCheck2 = OmegaSelfCheck.INSTANCE;
                                Intrinsics.checkNotNull(app);
                                this.label = 2;
                                Object objImageTest2 = omegaSelfCheck2.imageTest(app, this);
                                if (objImageTest2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result = objImageTest2;
                                Pair pair2 = (Pair) $result;
                                ok = ((Boolean) pair2.component1()).booleanValue();
                                String why2 = (String) pair2.component2();
                                if (ok) {
                                    str = "生图成功：";
                                } else {
                                    str = "生图失败：";
                                }
                                return str + why2;
                            }
                            return "未知操作";
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    return "已启动 " + $result + " 个插件宿主";
                case 2:
                    ResultKt.throwOnFailure($result);
                    Pair pair3 = (Pair) $result;
                    ok = ((Boolean) pair3.component1()).booleanValue();
                    String why3 = (String) pair3.component2();
                    if (ok) {
                        str = "生图成功：";
                    } else {
                        str = "生图失败：";
                    }
                    return str + why3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(OmegaShizuku.Grant it) {
            return it.getName() + (it.getOk() ? "✓" : "✗");
        }
    }

    public final Object runAction(Context ctx, String action, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C13622(ctx, action, null), continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    public final Intent systemIntent(Context ctx, String action) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(action, "action");
        Intent i = new Intent(action).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(i, "addFlags(...)");
        switch (action) {
            case "android.settings.REQUEST_SCHEDULE_EXACT_ALARM":
                i.setData(Uri.parse("package:" + ctx.getPackageName()));
            case "android.settings.APP_NOTIFICATION_SETTINGS":
                i.putExtra("android.provider.extra.APP_PACKAGE", ctx.getPackageName());
            case "android.settings.action.MANAGE_OVERLAY_PERMISSION":
                i.setData(Uri.parse("package:" + ctx.getPackageName()));
            default:
                if (action.equals("android.settings.REQUEST_SCHEDULE_EXACT_ALARM")) {
                    i.setData(Uri.parse("package:" + ctx.getPackageName()));
                }
                return i;
        }
    }

    public final String report(Report r) {
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(r, "r");
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        sb.append("OmegaBot 功能自检 · ").append(df.format(new Date(r.getAt()))).append('\n');
        sb.append("版本 ").append(BuildConfig.VERSION_NAME).append(" (").append(11).append(") · Android ").append(Build.VERSION.RELEASE).append(" (API ").append(Build.VERSION.SDK_INT).append(") · ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append('\n');
        sb.append("通过 ").append(r.getPass()).append(" · 失败 ").append(r.getFail()).append(" · 未配置 ").append(r.getUnset()).append("\n\n");
        Iterable $this$groupBy$iv = r.getItems();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            String group = ((Item) element$iv$iv).getGroup();
            Object value$iv$iv$iv = destination$iv$iv.get(group);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(group, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        for (Map.Entry element$iv : destination$iv$iv.entrySet()) {
            String g = (String) element$iv.getKey();
            Iterable list = (List) element$iv.getValue();
            sb.append("【").append(g).append("】\n");
            Iterable<Item> $this$forEach$iv = list;
            for (Item it : $this$forEach$iv) {
                sb.append("  [").append(it.getStatus().getZh()).append("] ").append(it.getTitle()).append("：").append(it.getDetail()).append('\n');
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File save(Context ctx, Report r) {
        File externalFilesDir = ctx.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = ctx.getFilesDir();
        }
        File f = new File(externalFilesDir, "omega-selfcheck.txt");
        FilesKt.writeText$default(f, report(r), null, 2, null);
        return f;
    }

    public final Intent shareIntent(Context ctx, Report r) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(r, "r");
        Intent intentAddFlags = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", "OmegaBot 功能自检").putExtra("android.intent.extra.TEXT", report(r)), "导出自检报告").addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(TOOL, "Run Omega's 功能自检 (self-test): probes model providers, image model, accessibility / notification / overlay / battery permissions, Shizuku, virtual display, sandbox + terminal, MCP servers, plugin market + installed plugins, account vault, scheduled-task alarms, PC link and storage. Returns each item as 通过/失败/未配置 with what to do. Use it when the user asks what works, why something fails, or before a phone-control task that keeps failing. Point the user at [功能自检](minis://settings/selfcheck) for one-tap fixes.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary shown to the user (e.g. '检查 Omega 各项功能').", null, null, 12, null)), TuplesKt.to("quick", new AgentToolParam("boolean", "true = skip network and sandbox probes (a few ms instead of up to ~45 s).", null, null, 12, null))), CollectionsKt.listOf(DshToolRegistry.TITLE), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "quick"}));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(Context context, String argsJson, Continuation<? super ToolExecutionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM13175constructorimpl;
        Object objRun;
        OmegaSelfCheck omegaSelfCheck;
        String title;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OmegaSelfCheck omegaSelfCheck2 = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(argsJson));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    objM13175constructorimpl = new JSONObject();
                }
                JSONObject args = (JSONObject) objM13175constructorimpl;
                String str = "功能自检";
                String strOptString = args.optString(DshToolRegistry.TITLE, "功能自检");
                if (!StringsKt.isBlank(strOptString)) {
                    str = strOptString;
                }
                String title2 = str;
                boolean z = args.optBoolean("quick", false) ? false : true;
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = title2;
                anonymousClass2.label = 1;
                objRun = run(context, z, anonymousClass2);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                omegaSelfCheck = this;
                title = title2;
                break;
                break;
            case 1:
                String title3 = (String) anonymousClass2.L$1;
                OmegaSelfCheck omegaSelfCheck3 = (OmegaSelfCheck) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                title = title3;
                objRun = $result;
                omegaSelfCheck = omegaSelfCheck3;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Report r = (Report) objRun;
        String str2 = omegaSelfCheck.report(r) + "\nOne-tap fixes: [功能自检](minis://settings/selfcheck)";
        Intrinsics.checkNotNull(title);
        return new ToolExecutionResult(str2, true, null, null, title, null, null, null, false, 492, null);
    }
}
