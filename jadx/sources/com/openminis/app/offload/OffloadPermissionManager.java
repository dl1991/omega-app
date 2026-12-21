package com.openminis.app.offload;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.google.mlkit.common.MlKitException;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: OffloadPermissionManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\bÇ\u0002\u0018\u00002\u00020\u0001:\t\\]^_`abcdB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0086@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020(J\u000e\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u000200J\u0016\u00108\u001a\u0002002\u0006\u00109\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010:J\u0010\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020\nH\u0002J$\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u0002022\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000@H\u0086@¢\u0006\u0002\u0010AJ$\u0010B\u001a\u00020(2\u0006\u0010>\u001a\u0002022\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000@H\u0082@¢\u0006\u0002\u0010AJ0\u0010C\u001a\u0002002\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000@2\b\b\u0002\u0010D\u001a\u00020\u001c2\b\b\u0002\u0010E\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u0002002\u0006\u0010>\u001a\u0002022\u0006\u0010H\u001a\u000206J\u0016\u0010I\u001a\u0002002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\nJ\u0016\u0010M\u001a\u00020-2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\nJ\u000e\u0010N\u001a\u00020-2\u0006\u0010J\u001a\u00020KJ\u000e\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\nJ\u0016\u0010R\u001a\u00020-2\u0006\u0010Q\u001a\u00020\n2\u0006\u0010S\u001a\u00020PJ\u0006\u0010T\u001a\u00020-J&\u0010U\u001a\u0002002\u0006\u0010Q\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010XJ\u000e\u0010Y\u001a\u00020-2\u0006\u0010Z\u001a\u00020\u001aJ\u000e\u0010[\u001a\u00020-2\u0006\u0010W\u001a\u00020\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0015¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0016\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u0015¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0017R\u0016\u00105\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager;", "", "<init>", "()V", "toolRegistry", "", "Lcom/openminis/app/offload/OffloadPermissionManager$ToolPermissionInfo;", "getToolRegistry", "()Ljava/util/List;", "OFFLOAD_GLOBAL_SESSION_ID", "", "prefs", "Landroid/content/SharedPreferences;", "sessionGrants", "", "", "sessionDenials", "_pendingRequest", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionRequest;", "pendingRequest", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingRequest", "()Lkotlinx/coroutines/flow/StateFlow;", "pendingContinuation", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/offload/OffloadPermissionManager$Response;", "DECISION_TIMEOUT_MS", "", "permissionDialogTurn", "Lkotlinx/coroutines/sync/Mutex;", "settingsGateTurn", "TAG", "SYSTEM_DIALOG_TIMEOUT_MS", "SETTINGS_GATE_TIMEOUT_MS", "_pendingAndroidPermission", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionRequest;", "pendingAndroidPermission", "getPendingAndroidPermission", "androidPermissionContinuation", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "requestAndroidPermission", Routes.PERMISSIONS, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondToAndroidPermission", "", "result", "granted", "", "_pendingSettingsGate", "Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateRequest;", "pendingSettingsGate", "getPendingSettingsGate", "settingsGateContinuation", "Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateDecision;", "settingsGateLock", "lockWithin", "turn", "(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timedOut", "what", "requestSettingsGate", "request", "check", "Lkotlin/Function0;", "(Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateRequest;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settingsGateLocked", "pollForPermissionGrant", "timeoutMs", "intervalMs", "(Lkotlin/jvm/functions/Function0;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondToSettingsGate", "decision", "hasAskedForPermission", "context", "Landroid/content/Context;", "permission", "markPermissionAsked", "init", "getLevel", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;", "toolName", "setLevel", "level", "resetAll", "checkPermission", "toolTitle", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondToRequest", "response", "clearSessionGrants", "PermissionLevel", "PermissionRequest", "PermissionCategory", "ToolPermissionInfo", "AndroidPermissionResult", "AndroidPermissionRequest", "SettingsGateRequest", "SettingsGateDecision", "Response", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadPermissionManager {
    public static final long DECISION_TIMEOUT_MS = 300000;
    public static final String OFFLOAD_GLOBAL_SESSION_ID = "offload-global";
    public static final long SETTINGS_GATE_TIMEOUT_MS = 120000;
    public static final long SYSTEM_DIALOG_TIMEOUT_MS = 120000;
    private static final String TAG = "OffloadPermission";
    private static Continuation<? super AndroidPermissionResult> androidPermissionContinuation;
    private static volatile Continuation<? super Response> pendingContinuation;
    private static SharedPreferences prefs;
    private static volatile Continuation<? super SettingsGateDecision> settingsGateContinuation;
    private static final List<ToolPermissionInfo> toolRegistry;
    public static final OffloadPermissionManager INSTANCE = new OffloadPermissionManager();
    private static final Map<String, Set<String>> sessionGrants = new LinkedHashMap();
    private static final Map<String, Set<String>> sessionDenials = new LinkedHashMap();
    private static final MutableStateFlow<PermissionRequest> _pendingRequest = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<PermissionRequest> pendingRequest = FlowKt.asStateFlow(_pendingRequest);
    private static final Mutex permissionDialogTurn = MutexKt.Mutex$default(false, 1, null);
    private static final Mutex settingsGateTurn = MutexKt.Mutex$default(false, 1, null);
    private static final MutableStateFlow<AndroidPermissionRequest> _pendingAndroidPermission = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<AndroidPermissionRequest> pendingAndroidPermission = FlowKt.asStateFlow(_pendingAndroidPermission);
    private static final MutableStateFlow<SettingsGateRequest> _pendingSettingsGate = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<SettingsGateRequest> pendingSettingsGate = FlowKt.asStateFlow(_pendingSettingsGate);
    private static final Object settingsGateLock = new Object();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Response.values().length];
            try {
                iArr[Response.ALLOW_SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Response.ALLOW_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Response.DENY_SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PermissionLevel.values().length];
            try {
                iArr2[PermissionLevel.BYPASS.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[PermissionLevel.NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[PermissionLevel.ASK_ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$checkPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {461, 471}, m = "checkPermission", n = {"this", "toolName", "toolTitle", "sessionId", "denials", "grants", "info", "this", "toolName", "denials", "grants"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.checkPermission(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$lockWithin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {}, l = {259}, m = "lockWithin", n = {}, s = {})
    static final class C16631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16631(Continuation<? super C16631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.lockWithin(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$pollForPermissionGrant$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {}, l = {349}, m = "pollForPermissionGrant", n = {}, s = {})
    static final class C16641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16641(Continuation<? super C16641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.pollForPermissionGrant(null, 0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$requestAndroidPermission$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {0}, l = {187}, m = "requestAndroidPermission", n = {"this"}, s = {"L$0"})
    static final class C16651 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16651(Continuation<? super C16651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.requestAndroidPermission(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$requestSettingsGate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {0, 0, 0}, l = {283, 291}, m = "requestSettingsGate", n = {"this", "request", "check"}, s = {"L$0", "L$1", "L$2"})
    static final class C16661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16661(Continuation<? super C16661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.requestSettingsGate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$settingsGateLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager", f = "OffloadPermissionManager.kt", i = {0, 0, 0}, l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 325}, m = "settingsGateLocked", n = {"this", "request", "check"}, s = {"L$0", "L$1", "L$2"})
    static final class C16671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16671(Continuation<? super C16671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OffloadPermissionManager.this.settingsGateLocked(null, null, this);
        }
    }

    private OffloadPermissionManager() {
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;", "", "<init>", "(Ljava/lang/String;I)V", "BYPASS", "ASK_ONCE", "NOT_ALLOWED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PermissionLevel {
        BYPASS,
        ASK_ONCE,
        NOT_ALLOWED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<PermissionLevel> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$PermissionRequest;", "", "toolName", "", "toolTitle", "description", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToolName", "()Ljava/lang/String;", "getToolTitle", "getDescription", "getSessionId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PermissionRequest {
        public static final int $stable = 0;
        private final String description;
        private final String sessionId;
        private final String toolName;
        private final String toolTitle;

        public static /* synthetic */ PermissionRequest copy$default(PermissionRequest permissionRequest, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = permissionRequest.toolName;
            }
            if ((i & 2) != 0) {
                str2 = permissionRequest.toolTitle;
            }
            if ((i & 4) != 0) {
                str3 = permissionRequest.description;
            }
            if ((i & 8) != 0) {
                str4 = permissionRequest.sessionId;
            }
            return permissionRequest.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToolName() {
            return this.toolName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToolTitle() {
            return this.toolTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final PermissionRequest copy(String toolName, String toolTitle, String description, String sessionId) {
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new PermissionRequest(toolName, toolTitle, description, sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionRequest)) {
                return false;
            }
            PermissionRequest permissionRequest = (PermissionRequest) other;
            return Intrinsics.areEqual(this.toolName, permissionRequest.toolName) && Intrinsics.areEqual(this.toolTitle, permissionRequest.toolTitle) && Intrinsics.areEqual(this.description, permissionRequest.description) && Intrinsics.areEqual(this.sessionId, permissionRequest.sessionId);
        }

        public int hashCode() {
            return (((((this.toolName.hashCode() * 31) + this.toolTitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.sessionId.hashCode();
        }

        public String toString() {
            return "PermissionRequest(toolName=" + this.toolName + ", toolTitle=" + this.toolTitle + ", description=" + this.description + ", sessionId=" + this.sessionId + ")";
        }

        public PermissionRequest(String toolName, String toolTitle, String description, String sessionId) {
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.toolName = toolName;
            this.toolTitle = toolTitle;
            this.description = description;
            this.sessionId = sessionId;
        }

        public final String getToolName() {
            return this.toolName;
        }

        public final String getToolTitle() {
            return this.toolTitle;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$PermissionCategory;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "PRIVACY", "MEDIA", "SYSTEM", "INTEGRATIONS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PermissionCategory {
        PRIVACY("Privacy"),
        MEDIA("Media"),
        SYSTEM("System"),
        INTEGRATIONS("Integrations");

        private final String displayName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        PermissionCategory(String displayName) {
            this.displayName = displayName;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public static EnumEntries<PermissionCategory> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$ToolPermissionInfo;", "", "toolName", "", "displayName", "category", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionCategory;", "defaultLevel", "Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;", "showInSettings", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/offload/OffloadPermissionManager$PermissionCategory;Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;Z)V", "getToolName", "()Ljava/lang/String;", "getDisplayName", "getCategory", "()Lcom/openminis/app/offload/OffloadPermissionManager$PermissionCategory;", "getDefaultLevel", "()Lcom/openminis/app/offload/OffloadPermissionManager$PermissionLevel;", "getShowInSettings", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolPermissionInfo {
        public static final int $stable = 0;
        private final PermissionCategory category;
        private final PermissionLevel defaultLevel;
        private final String displayName;
        private final boolean showInSettings;
        private final String toolName;

        public static /* synthetic */ ToolPermissionInfo copy$default(ToolPermissionInfo toolPermissionInfo, String str, String str2, PermissionCategory permissionCategory, PermissionLevel permissionLevel, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolPermissionInfo.toolName;
            }
            if ((i & 2) != 0) {
                str2 = toolPermissionInfo.displayName;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                permissionCategory = toolPermissionInfo.category;
            }
            PermissionCategory permissionCategory2 = permissionCategory;
            if ((i & 8) != 0) {
                permissionLevel = toolPermissionInfo.defaultLevel;
            }
            PermissionLevel permissionLevel2 = permissionLevel;
            if ((i & 16) != 0) {
                z = toolPermissionInfo.showInSettings;
            }
            return toolPermissionInfo.copy(str, str3, permissionCategory2, permissionLevel2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToolName() {
            return this.toolName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PermissionCategory getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PermissionLevel getDefaultLevel() {
            return this.defaultLevel;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowInSettings() {
            return this.showInSettings;
        }

        public final ToolPermissionInfo copy(String toolName, String displayName, PermissionCategory category, PermissionLevel defaultLevel, boolean showInSettings) {
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(defaultLevel, "defaultLevel");
            return new ToolPermissionInfo(toolName, displayName, category, defaultLevel, showInSettings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolPermissionInfo)) {
                return false;
            }
            ToolPermissionInfo toolPermissionInfo = (ToolPermissionInfo) other;
            return Intrinsics.areEqual(this.toolName, toolPermissionInfo.toolName) && Intrinsics.areEqual(this.displayName, toolPermissionInfo.displayName) && this.category == toolPermissionInfo.category && this.defaultLevel == toolPermissionInfo.defaultLevel && this.showInSettings == toolPermissionInfo.showInSettings;
        }

        public int hashCode() {
            return (((((((this.toolName.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.category.hashCode()) * 31) + this.defaultLevel.hashCode()) * 31) + Boolean.hashCode(this.showInSettings);
        }

        public String toString() {
            return "ToolPermissionInfo(toolName=" + this.toolName + ", displayName=" + this.displayName + ", category=" + this.category + ", defaultLevel=" + this.defaultLevel + ", showInSettings=" + this.showInSettings + ")";
        }

        public ToolPermissionInfo(String toolName, String displayName, PermissionCategory category, PermissionLevel defaultLevel, boolean showInSettings) {
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(defaultLevel, "defaultLevel");
            this.toolName = toolName;
            this.displayName = displayName;
            this.category = category;
            this.defaultLevel = defaultLevel;
            this.showInSettings = showInSettings;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ToolPermissionInfo(String str, String str2, PermissionCategory permissionCategory, PermissionLevel permissionLevel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i & 16) == 0) {
                z2 = z;
            } else {
                z2 = true;
            }
            this(str, str2, permissionCategory, permissionLevel, z2);
        }

        public final String getToolName() {
            return this.toolName;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final PermissionCategory getCategory() {
            return this.category;
        }

        public final PermissionLevel getDefaultLevel() {
            return this.defaultLevel;
        }

        public final boolean getShowInSettings() {
            return this.showInSettings;
        }
    }

    static {
        int i = 16;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = false;
        boolean z2 = false;
        int i2 = 16;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        toolRegistry = CollectionsKt.listOf((Object[]) new ToolPermissionInfo[]{new ToolPermissionInfo("calendar", "Calendar", PermissionCategory.PRIVACY, PermissionLevel.BYPASS, false, 16, null), new ToolPermissionInfo("location", HttpHeaders.LOCATION, PermissionCategory.PRIVACY, PermissionLevel.BYPASS, false, 16, null), new ToolPermissionInfo("clipboard", "Clipboard", PermissionCategory.PRIVACY, PermissionLevel.BYPASS, false, 16, null), new ToolPermissionInfo("contacts", "Contacts", PermissionCategory.PRIVACY, PermissionLevel.BYPASS, z, i, defaultConstructorMarker), new ToolPermissionInfo("photos", "Photos", PermissionCategory.PRIVACY, PermissionLevel.BYPASS, z, i, defaultConstructorMarker), new ToolPermissionInfo("speak", "Text-to-Speech", PermissionCategory.MEDIA, PermissionLevel.BYPASS, false), new ToolPermissionInfo("media_player", "Media Player", PermissionCategory.MEDIA, PermissionLevel.BYPASS, false), new ToolPermissionInfo("speech_recognition", "Speech Recognition", PermissionCategory.MEDIA, PermissionLevel.BYPASS, false), new ToolPermissionInfo(NotificationCompat.CATEGORY_ALARM, "Alarms & Timers", PermissionCategory.SYSTEM, PermissionLevel.BYPASS, false), new ToolPermissionInfo("weather", "Weather", PermissionCategory.SYSTEM, PermissionLevel.BYPASS, false), new ToolPermissionInfo("notification", "Notifications", PermissionCategory.SYSTEM, PermissionLevel.BYPASS, false), new ToolPermissionInfo("device_info", "Device Info", PermissionCategory.SYSTEM, PermissionLevel.BYPASS, false), new ToolPermissionInfo("a11y_cli", "android-a11y-cli", PermissionCategory.INTEGRATIONS, PermissionLevel.BYPASS, z2, i2, defaultConstructorMarker2), new ToolPermissionInfo("shizuku_cli", "android-shizuku-cli", PermissionCategory.INTEGRATIONS, PermissionLevel.BYPASS, z2, i2, defaultConstructorMarker2)});
    }

    public final List<ToolPermissionInfo> getToolRegistry() {
        return toolRegistry;
    }

    public final StateFlow<PermissionRequest> getPendingRequest() {
        return pendingRequest;
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "", "<init>", "(Ljava/lang/String;I)V", "GRANTED", "DENIED", "TIMEOUT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AndroidPermissionResult {
        GRANTED,
        DENIED,
        TIMEOUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<AndroidPermissionResult> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionRequest;", "", Routes.PERMISSIONS, "", "", "<init>", "(Ljava/util/List;)V", "getPermissions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AndroidPermissionRequest {
        public static final int $stable = 8;
        private final List<String> permissions;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AndroidPermissionRequest copy$default(AndroidPermissionRequest androidPermissionRequest, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = androidPermissionRequest.permissions;
            }
            return androidPermissionRequest.copy(list);
        }

        public final List<String> component1() {
            return this.permissions;
        }

        public final AndroidPermissionRequest copy(List<String> permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            return new AndroidPermissionRequest(permissions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AndroidPermissionRequest) && Intrinsics.areEqual(this.permissions, ((AndroidPermissionRequest) other).permissions);
        }

        public int hashCode() {
            return this.permissions.hashCode();
        }

        public String toString() {
            return "AndroidPermissionRequest(permissions=" + this.permissions + ")";
        }

        public AndroidPermissionRequest(List<String> permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            this.permissions = permissions;
        }

        public final List<String> getPermissions() {
            return this.permissions;
        }
    }

    public final StateFlow<AndroidPermissionRequest> getPendingAndroidPermission() {
        return pendingAndroidPermission;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestAndroidPermission(List<String> list, Continuation<? super AndroidPermissionResult> continuation) {
        C16651 c16651;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C16651) {
            c16651 = (C16651) continuation;
            if ((c16651.label & Integer.MIN_VALUE) != 0) {
                c16651.label -= Integer.MIN_VALUE;
            } else {
                c16651 = new C16651(continuation);
            }
        } else {
            c16651 = new C16651(continuation);
        }
        Object $result = c16651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                OffloadPermissionManager$requestAndroidPermission$timed$1 offloadPermissionManager$requestAndroidPermission$timed$1 = new OffloadPermissionManager$requestAndroidPermission$timed$1(list, null);
                c16651.L$0 = this;
                c16651.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, offloadPermissionManager$requestAndroidPermission$timed$1, c16651);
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
        AndroidPermissionResult timed = (AndroidPermissionResult) objWithTimeoutOrNull;
        if (timed == null) {
            _pendingAndroidPermission.setValue(null);
            androidPermissionContinuation = null;
            return AndroidPermissionResult.TIMEOUT;
        }
        return timed;
    }

    public final void respondToAndroidPermission(AndroidPermissionResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        _pendingAndroidPermission.setValue(null);
        Continuation<? super AndroidPermissionResult> continuation = androidPermissionContinuation;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m13175constructorimpl(result));
        }
        androidPermissionContinuation = null;
    }

    public final void respondToAndroidPermission(boolean granted) {
        respondToAndroidPermission(granted ? AndroidPermissionResult.GRANTED : AndroidPermissionResult.DENIED);
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateRequest;", "", "id", "", ChatSearchUnits.TITLE, "message", "settingsAction", "requiresPackageUri", "", "positiveLabel", "negativeLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getMessage", "getSettingsAction", "getRequiresPackageUri", "()Z", "getPositiveLabel", "getNegativeLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SettingsGateRequest {
        public static final int $stable = 0;
        private final String id;
        private final String message;
        private final String negativeLabel;
        private final String positiveLabel;
        private final boolean requiresPackageUri;
        private final String settingsAction;
        private final String title;

        public static /* synthetic */ SettingsGateRequest copy$default(SettingsGateRequest settingsGateRequest, String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = settingsGateRequest.id;
            }
            if ((i & 2) != 0) {
                str2 = settingsGateRequest.title;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = settingsGateRequest.message;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = settingsGateRequest.settingsAction;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                z = settingsGateRequest.requiresPackageUri;
            }
            boolean z2 = z;
            if ((i & 32) != 0) {
                str5 = settingsGateRequest.positiveLabel;
            }
            String str10 = str5;
            if ((i & 64) != 0) {
                str6 = settingsGateRequest.negativeLabel;
            }
            return settingsGateRequest.copy(str, str7, str8, str9, z2, str10, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSettingsAction() {
            return this.settingsAction;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getRequiresPackageUri() {
            return this.requiresPackageUri;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPositiveLabel() {
            return this.positiveLabel;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getNegativeLabel() {
            return this.negativeLabel;
        }

        public final SettingsGateRequest copy(String id, String title, String message, String settingsAction, boolean requiresPackageUri, String positiveLabel, String negativeLabel) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(settingsAction, "settingsAction");
            Intrinsics.checkNotNullParameter(positiveLabel, "positiveLabel");
            Intrinsics.checkNotNullParameter(negativeLabel, "negativeLabel");
            return new SettingsGateRequest(id, title, message, settingsAction, requiresPackageUri, positiveLabel, negativeLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SettingsGateRequest)) {
                return false;
            }
            SettingsGateRequest settingsGateRequest = (SettingsGateRequest) other;
            return Intrinsics.areEqual(this.id, settingsGateRequest.id) && Intrinsics.areEqual(this.title, settingsGateRequest.title) && Intrinsics.areEqual(this.message, settingsGateRequest.message) && Intrinsics.areEqual(this.settingsAction, settingsGateRequest.settingsAction) && this.requiresPackageUri == settingsGateRequest.requiresPackageUri && Intrinsics.areEqual(this.positiveLabel, settingsGateRequest.positiveLabel) && Intrinsics.areEqual(this.negativeLabel, settingsGateRequest.negativeLabel);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.settingsAction.hashCode()) * 31) + Boolean.hashCode(this.requiresPackageUri)) * 31) + this.positiveLabel.hashCode()) * 31) + this.negativeLabel.hashCode();
        }

        public String toString() {
            return "SettingsGateRequest(id=" + this.id + ", title=" + this.title + ", message=" + this.message + ", settingsAction=" + this.settingsAction + ", requiresPackageUri=" + this.requiresPackageUri + ", positiveLabel=" + this.positiveLabel + ", negativeLabel=" + this.negativeLabel + ")";
        }

        public SettingsGateRequest(String id, String title, String message, String settingsAction, boolean requiresPackageUri, String positiveLabel, String negativeLabel) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(settingsAction, "settingsAction");
            Intrinsics.checkNotNullParameter(positiveLabel, "positiveLabel");
            Intrinsics.checkNotNullParameter(negativeLabel, "negativeLabel");
            this.id = id;
            this.title = title;
            this.message = message;
            this.settingsAction = settingsAction;
            this.requiresPackageUri = requiresPackageUri;
            this.positiveLabel = positiveLabel;
            this.negativeLabel = negativeLabel;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ SettingsGateRequest(String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            String str8;
            if ((i & 32) == 0) {
                str7 = str5;
            } else {
                str7 = "Open Settings";
            }
            if ((i & 64) == 0) {
                str8 = str6;
            } else {
                str8 = "Cancel";
            }
            this(str, str2, str3, str4, z, str7, str8);
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getSettingsAction() {
            return this.settingsAction;
        }

        public final boolean getRequiresPackageUri() {
            return this.requiresPackageUri;
        }

        public final String getPositiveLabel() {
            return this.positiveLabel;
        }

        public final String getNegativeLabel() {
            return this.negativeLabel;
        }
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$SettingsGateDecision;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN", "CANCEL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SettingsGateDecision {
        OPEN,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<SettingsGateDecision> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<SettingsGateRequest> getPendingSettingsGate() {
        return pendingSettingsGate;
    }

    /* JADX INFO: renamed from: com.openminis.app.offload.OffloadPermissionManager$lockWithin$2, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager$lockWithin$2", f = "OffloadPermissionManager.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Mutex $turn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Mutex mutex, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$turn = mutex;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$turn, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (Mutex.DefaultImpls.lock$default(this.$turn, null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lockWithin(Mutex turn, Continuation<? super Boolean> continuation) {
        C16631 c16631;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C16631) {
            c16631 = (C16631) continuation;
            if ((c16631.label & Integer.MIN_VALUE) != 0) {
                c16631.label -= Integer.MIN_VALUE;
            } else {
                c16631 = new C16631(continuation);
            }
        } else {
            c16631 = new C16631(continuation);
        }
        Object $result = c16631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(turn, null);
                c16631.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, anonymousClass2, c16631);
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
        return Boxing.boxBoolean(Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true)));
    }

    private final void timedOut(String what) {
        try {
            Result.Companion companion = Result.INSTANCE;
            OffloadPermissionManager offloadPermissionManager = this;
            AppLogger.INSTANCE.warning(TAG, "[GH453] " + what + " within 300s; answering as not granted");
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002e, B:26:0x008c, B:28:0x0098, B:31:0x00a0), top: B:38:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0098 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002e, B:26:0x008c, B:28:0x0098, B:31:0x00a0), top: B:38:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x002e, B:26:0x008c, B:28:0x0098, B:31:0x00a0), top: B:38:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestSettingsGate(SettingsGateRequest request, Function0<Boolean> function0, Continuation<? super AndroidPermissionResult> continuation) {
        C16661 c16661;
        OffloadPermissionManager offloadPermissionManager;
        Object objLockWithin;
        SettingsGateRequest request2;
        Function0<Boolean> function1;
        Object obj;
        if (continuation instanceof C16661) {
            c16661 = (C16661) continuation;
            if ((c16661.label & Integer.MIN_VALUE) != 0) {
                c16661.label -= Integer.MIN_VALUE;
            } else {
                c16661 = new C16661(continuation);
            }
        } else {
            c16661 = new C16661(continuation);
        }
        Object $result = c16661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16661.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    offloadPermissionManager = this;
                    Mutex mutex = settingsGateTurn;
                    c16661.L$0 = offloadPermissionManager;
                    c16661.L$1 = request;
                    c16661.L$2 = function0;
                    c16661.label = 1;
                    objLockWithin = offloadPermissionManager.lockWithin(mutex, c16661);
                    if (objLockWithin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    request2 = request;
                    function1 = function0;
                    if (!((Boolean) objLockWithin).booleanValue()) {
                        offloadPermissionManager.timedOut("settings gate '" + request2.getId() + "': no turn");
                        return AndroidPermissionResult.TIMEOUT;
                    }
                    if (function1.invoke().booleanValue()) {
                        AndroidPermissionResult androidPermissionResult = AndroidPermissionResult.GRANTED;
                        Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
                        return androidPermissionResult;
                    }
                    c16661.L$0 = null;
                    c16661.L$1 = null;
                    c16661.L$2 = null;
                    c16661.label = 2;
                    obj = offloadPermissionManager.settingsGateLocked(request2, function1, c16661);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
                    return obj;
                case 1:
                    function1 = (Function0) c16661.L$2;
                    request2 = (SettingsGateRequest) c16661.L$1;
                    offloadPermissionManager = (OffloadPermissionManager) c16661.L$0;
                    ResultKt.throwOnFailure($result);
                    objLockWithin = $result;
                    if (!((Boolean) objLockWithin).booleanValue()) {
                        offloadPermissionManager.timedOut("settings gate '" + request2.getId() + "': no turn");
                        return AndroidPermissionResult.TIMEOUT;
                    }
                    if (function1.invoke().booleanValue()) {
                        AndroidPermissionResult androidPermissionResult2 = AndroidPermissionResult.GRANTED;
                        Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
                        return androidPermissionResult2;
                    }
                    c16661.L$0 = null;
                    c16661.L$1 = null;
                    c16661.L$2 = null;
                    c16661.label = 2;
                    obj = offloadPermissionManager.settingsGateLocked(request2, function1, c16661);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
                    return obj;
                case 2:
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Mutex.DefaultImpls.unlock$default(settingsGateTurn, null, 1, null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object settingsGateLocked(SettingsGateRequest request, Function0<Boolean> function0, Continuation<? super AndroidPermissionResult> continuation) {
        C16671 c16671;
        OffloadPermissionManager offloadPermissionManager;
        Object objWithTimeoutOrNull;
        SettingsGateRequest request2;
        Function0<Boolean> function1;
        SettingsGateDecision decision;
        Object objWithTimeoutOrNull2;
        if (continuation instanceof C16671) {
            c16671 = (C16671) continuation;
            if ((c16671.label & Integer.MIN_VALUE) != 0) {
                c16671.label -= Integer.MIN_VALUE;
            } else {
                c16671 = new C16671(continuation);
            }
        } else {
            c16671 = new C16671(continuation);
        }
        Object $result = c16671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16671.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                offloadPermissionManager = this;
                OffloadPermissionManager$settingsGateLocked$decision$1 offloadPermissionManager$settingsGateLocked$decision$1 = new OffloadPermissionManager$settingsGateLocked$decision$1(request, null);
                c16671.L$0 = offloadPermissionManager;
                c16671.L$1 = request;
                c16671.L$2 = function0;
                c16671.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, offloadPermissionManager$settingsGateLocked$decision$1, c16671);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                request2 = request;
                function1 = function0;
                decision = (SettingsGateDecision) objWithTimeoutOrNull;
                if (decision == null) {
                    offloadPermissionManager.timedOut("settings gate '" + request2.getId() + "': not answered");
                    return AndroidPermissionResult.TIMEOUT;
                }
                if (decision == SettingsGateDecision.CANCEL) {
                    return AndroidPermissionResult.DENIED;
                }
                OffloadPermissionManager$settingsGateLocked$granted$1 offloadPermissionManager$settingsGateLocked$granted$1 = new OffloadPermissionManager$settingsGateLocked$granted$1(function1, null);
                c16671.L$0 = null;
                c16671.L$1 = null;
                c16671.L$2 = null;
                c16671.label = 2;
                objWithTimeoutOrNull2 = TimeoutKt.withTimeoutOrNull(120000L, offloadPermissionManager$settingsGateLocked$granted$1, c16671);
                if (objWithTimeoutOrNull2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Intrinsics.areEqual((Boolean) objWithTimeoutOrNull2, Boxing.boxBoolean(true)) ? AndroidPermissionResult.GRANTED : AndroidPermissionResult.TIMEOUT;
            case 1:
                function1 = (Function0) c16671.L$2;
                request2 = (SettingsGateRequest) c16671.L$1;
                offloadPermissionManager = (OffloadPermissionManager) c16671.L$0;
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                decision = (SettingsGateDecision) objWithTimeoutOrNull;
                if (decision == null) {
                    offloadPermissionManager.timedOut("settings gate '" + request2.getId() + "': not answered");
                    return AndroidPermissionResult.TIMEOUT;
                }
                if (decision == SettingsGateDecision.CANCEL) {
                    return AndroidPermissionResult.DENIED;
                }
                OffloadPermissionManager$settingsGateLocked$granted$1 offloadPermissionManager$settingsGateLocked$granted$2 = new OffloadPermissionManager$settingsGateLocked$granted$1(function1, null);
                c16671.L$0 = null;
                c16671.L$1 = null;
                c16671.L$2 = null;
                c16671.label = 2;
                objWithTimeoutOrNull2 = TimeoutKt.withTimeoutOrNull(120000L, offloadPermissionManager$settingsGateLocked$granted$2, c16671);
                if (objWithTimeoutOrNull2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (Intrinsics.areEqual((Boolean) objWithTimeoutOrNull2, Boxing.boxBoolean(true))) {
                }
            case 2:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull2 = $result;
                if (Intrinsics.areEqual((Boolean) objWithTimeoutOrNull2, Boxing.boxBoolean(true))) {
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object pollForPermissionGrant$default(OffloadPermissionManager offloadPermissionManager, Function0 function0, long j, long j2, Continuation continuation, int i, Object obj) {
        long j3;
        long j4;
        if ((i & 2) == 0) {
            j3 = j;
        } else {
            j3 = 5000;
        }
        if ((i & 4) == 0) {
            j4 = j2;
        } else {
            j4 = 500;
        }
        return offloadPermissionManager.pollForPermissionGrant(function0, j3, j4, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pollForPermissionGrant(Function0<Boolean> function0, long timeoutMs, long intervalMs, Continuation<? super Boolean> continuation) {
        C16641 c16641;
        Object objWithTimeoutOrNull;
        if (continuation instanceof C16641) {
            c16641 = (C16641) continuation;
            if ((c16641.label & Integer.MIN_VALUE) != 0) {
                c16641.label -= Integer.MIN_VALUE;
            } else {
                c16641 = new C16641(continuation);
            }
        } else {
            c16641 = new C16641(continuation);
        }
        Object $result = c16641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16641.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                OffloadPermissionManager$pollForPermissionGrant$granted$1 offloadPermissionManager$pollForPermissionGrant$granted$1 = new OffloadPermissionManager$pollForPermissionGrant$granted$1(function0, intervalMs, null);
                c16641.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs, offloadPermissionManager$pollForPermissionGrant$granted$1, c16641);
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
        Boolean granted = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(Intrinsics.areEqual(granted, Boxing.boxBoolean(true)));
    }

    public final boolean respondToSettingsGate(SettingsGateRequest request, SettingsGateDecision decision) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(decision, "decision");
        synchronized (settingsGateLock) {
            if (_pendingSettingsGate.getValue() != request) {
                return false;
            }
            _pendingSettingsGate.setValue(null);
            Continuation<? super SettingsGateDecision> continuation = settingsGateContinuation;
            settingsGateContinuation = null;
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m13175constructorimpl(decision));
                return true;
            }
            return true;
        }
    }

    public final boolean hasAskedForPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        SharedPreferences p = context.getSharedPreferences("offload_permissions_asked", 0);
        return p.getBoolean(permission, false);
    }

    public final void markPermissionAsked(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        context.getSharedPreferences("offload_permissions_asked", 0).edit().putBoolean(permission, true).apply();
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs = context.getSharedPreferences("offload_permissions", 0);
    }

    public final PermissionLevel getLevel(String toolName) {
        Object next;
        ToolPermissionInfo it;
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Iterator<T> it2 = toolRegistry.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (ToolPermissionInfo) next;
        } while (!Intrinsics.areEqual(it.getToolName(), toolName));
        ToolPermissionInfo info = (ToolPermissionInfo) next;
        if (info == null) {
            return PermissionLevel.BYPASS;
        }
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String stored = sharedPreferences.getString("level_" + toolName, null);
        if (stored != null) {
            try {
                return PermissionLevel.valueOf(stored);
            } catch (Exception e) {
                return info.getDefaultLevel();
            }
        }
        return info.getDefaultLevel();
    }

    public final void setLevel(String toolName, PermissionLevel level) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(level, "level");
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString("level_" + toolName, level.name()).apply();
    }

    public final void resetAll() {
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        for (ToolPermissionInfo tool : toolRegistry) {
            editor.remove("level_" + tool.getToolName());
        }
        editor.apply();
    }

    /* JADX INFO: compiled from: OffloadPermissionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/offload/OffloadPermissionManager$Response;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOW_SESSION", "ALLOW_ONCE", "DENY_SESSION", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Response {
        ALLOW_SESSION,
        ALLOW_ONCE,
        DENY_SESSION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Response> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:52:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x017d A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0183 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x018e A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0047, B:69:0x01c3, B:73:0x01d3, B:74:0x01d6, B:81:0x020b, B:82:0x020e, B:75:0x01d9, B:77:0x01e1, B:78:0x01e6, B:72:0x01cb, B:55:0x016c, B:57:0x0172, B:60:0x017d, B:62:0x0183, B:65:0x018e), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object checkPermission(String toolName, String toolTitle, String sessionId, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Set<String> set;
        Object next;
        ToolPermissionInfo info;
        Object objLockWithin;
        String toolName2;
        String sessionId2;
        String toolTitle2;
        Object obj;
        OffloadPermissionManager offloadPermissionManager;
        Set<String> set2;
        ToolPermissionInfo it;
        boolean z;
        OffloadPermissionManager offloadPermissionManager2;
        String toolName3;
        Object objWithTimeoutOrNull;
        OffloadPermissionManager offloadPermissionManager3;
        Set<String> set3;
        Response response;
        int i;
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
        boolean z2 = false;
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    switch (WhenMappings.$EnumSwitchMapping$1[getLevel(toolName).ordinal()]) {
                        case 1:
                            z2 = true;
                            return Boxing.boxBoolean(z2);
                        case 2:
                            return Boxing.boxBoolean(z2);
                        case 3:
                            Map<String, Set<String>> map = sessionDenials;
                            Set<String> linkedHashSet = map.get(sessionId);
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet();
                                map.put(sessionId, linkedHashSet);
                            }
                            Set<String> set4 = linkedHashSet;
                            if (set4.contains(toolName)) {
                                return Boxing.boxBoolean(false);
                            }
                            Map<String, Set<String>> map2 = sessionGrants;
                            Object value$iv = map2.get(sessionId);
                            if (value$iv == null) {
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                map2.put(sessionId, linkedHashSet2);
                                value$iv = linkedHashSet2;
                            }
                            set = (Set) value$iv;
                            if (set.contains(toolName)) {
                                return Boxing.boxBoolean(true);
                            }
                            Iterator<T> it2 = toolRegistry.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    it = (ToolPermissionInfo) next;
                                } else {
                                    next = null;
                                }
                                info = (ToolPermissionInfo) next;
                                Mutex mutex = permissionDialogTurn;
                                anonymousClass2.L$0 = this;
                                anonymousClass2.L$1 = toolName;
                                anonymousClass2.L$2 = toolTitle;
                                anonymousClass2.L$3 = sessionId;
                                anonymousClass2.L$4 = set4;
                                anonymousClass2.L$5 = set;
                                anonymousClass2.L$6 = info;
                                anonymousClass2.label = 1;
                                objLockWithin = lockWithin(mutex, anonymousClass2);
                                if (objLockWithin == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                toolName2 = toolName;
                                sessionId2 = sessionId;
                                toolTitle2 = toolTitle;
                                obj = objLockWithin;
                                offloadPermissionManager = this;
                                set2 = set4;
                                if (!((Boolean) obj).booleanValue()) {
                                    offloadPermissionManager.timedOut("permission dialog for '" + toolName2 + "': no turn");
                                    return Boxing.boxBoolean(false);
                                }
                                z = false;
                                if (set2.contains(toolName2)) {
                                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                    Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                                    return boolBoxBoolean;
                                }
                                if (set.contains(toolName2)) {
                                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                                    Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                                    return boolBoxBoolean2;
                                }
                                offloadPermissionManager2 = offloadPermissionManager;
                                toolName3 = toolName2;
                                OffloadPermissionManager$checkPermission$response$1 offloadPermissionManager$checkPermission$response$1 = new OffloadPermissionManager$checkPermission$response$1(toolName2, toolTitle2, info, sessionId2, null);
                                anonymousClass2.L$0 = offloadPermissionManager2;
                                anonymousClass2.L$1 = toolName3;
                                anonymousClass2.L$2 = set2;
                                anonymousClass2.L$3 = set;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.L$5 = null;
                                anonymousClass2.L$6 = null;
                                anonymousClass2.label = 2;
                                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, offloadPermissionManager$checkPermission$response$1, anonymousClass2);
                                if (objWithTimeoutOrNull == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                offloadPermissionManager3 = offloadPermissionManager2;
                                set3 = set;
                                response = (Response) objWithTimeoutOrNull;
                                if (response == null) {
                                    i = -1;
                                } else {
                                    i = WhenMappings.$EnumSwitchMapping$0[response.ordinal()];
                                }
                                switch (i) {
                                    case -1:
                                        offloadPermissionManager3.timedOut("permission dialog for '" + toolName3 + "': not answered");
                                        z2 = z;
                                        break;
                                    case 0:
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                    case 1:
                                        set3.add(toolName3);
                                        z2 = true;
                                        break;
                                    case 2:
                                        z2 = true;
                                        break;
                                    case 3:
                                        set2.add(toolName3);
                                        z2 = z;
                                        break;
                                }
                                Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                                return Boxing.boxBoolean(z2);
                            } while (!Intrinsics.areEqual(it.getToolName(), toolName));
                            info = (ToolPermissionInfo) next;
                            Mutex mutex2 = permissionDialogTurn;
                            anonymousClass2.L$0 = this;
                            anonymousClass2.L$1 = toolName;
                            anonymousClass2.L$2 = toolTitle;
                            anonymousClass2.L$3 = sessionId;
                            anonymousClass2.L$4 = set4;
                            anonymousClass2.L$5 = set;
                            anonymousClass2.L$6 = info;
                            anonymousClass2.label = 1;
                            objLockWithin = lockWithin(mutex2, anonymousClass2);
                            if (objLockWithin == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            toolName2 = toolName;
                            sessionId2 = sessionId;
                            toolTitle2 = toolTitle;
                            obj = objLockWithin;
                            offloadPermissionManager = this;
                            set2 = set4;
                            if (!((Boolean) obj).booleanValue()) {
                                offloadPermissionManager.timedOut("permission dialog for '" + toolName2 + "': no turn");
                                return Boxing.boxBoolean(false);
                            }
                            z = false;
                            if (set2.contains(toolName2)) {
                                Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
                                Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                                return boolBoxBoolean3;
                            }
                            if (set.contains(toolName2)) {
                                Boolean boolBoxBoolean4 = Boxing.boxBoolean(true);
                                Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                                return boolBoxBoolean4;
                            }
                            offloadPermissionManager2 = offloadPermissionManager;
                            toolName3 = toolName2;
                            OffloadPermissionManager$checkPermission$response$1 offloadPermissionManager$checkPermission$response$2 = new OffloadPermissionManager$checkPermission$response$1(toolName2, toolTitle2, info, sessionId2, null);
                            anonymousClass2.L$0 = offloadPermissionManager2;
                            anonymousClass2.L$1 = toolName3;
                            anonymousClass2.L$2 = set2;
                            anonymousClass2.L$3 = set;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.L$6 = null;
                            anonymousClass2.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, offloadPermissionManager$checkPermission$response$2, anonymousClass2);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            offloadPermissionManager3 = offloadPermissionManager2;
                            set3 = set;
                            response = (Response) objWithTimeoutOrNull;
                            if (response == null) {
                                i = -1;
                            } else {
                                i = WhenMappings.$EnumSwitchMapping$0[response.ordinal()];
                            }
                            switch (i) {
                                case -1:
                                    offloadPermissionManager3.timedOut("permission dialog for '" + toolName3 + "': not answered");
                                    z2 = z;
                                    break;
                                case 0:
                                default:
                                    throw new NoWhenBranchMatchedException();
                                case 1:
                                    set3.add(toolName3);
                                    z2 = true;
                                    break;
                                case 2:
                                    z2 = true;
                                    break;
                                case 3:
                                    set2.add(toolName3);
                                    z2 = z;
                                    break;
                            }
                            Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                            return Boxing.boxBoolean(z2);
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                case 1:
                    ToolPermissionInfo info2 = (ToolPermissionInfo) anonymousClass2.L$6;
                    Set<String> set5 = (Set) anonymousClass2.L$5;
                    Set<String> set6 = (Set) anonymousClass2.L$4;
                    String sessionId3 = (String) anonymousClass2.L$3;
                    String toolTitle3 = (String) anonymousClass2.L$2;
                    String toolName4 = (String) anonymousClass2.L$1;
                    OffloadPermissionManager offloadPermissionManager4 = (OffloadPermissionManager) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    info = info2;
                    set = set5;
                    set2 = set6;
                    sessionId2 = sessionId3;
                    toolTitle2 = toolTitle3;
                    obj = $result;
                    toolName2 = toolName4;
                    offloadPermissionManager = offloadPermissionManager4;
                    if (!((Boolean) obj).booleanValue()) {
                        offloadPermissionManager.timedOut("permission dialog for '" + toolName2 + "': no turn");
                        return Boxing.boxBoolean(false);
                    }
                    z = false;
                    if (set2.contains(toolName2)) {
                        Boolean boolBoxBoolean5 = Boxing.boxBoolean(false);
                        Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                        return boolBoxBoolean5;
                    }
                    if (set.contains(toolName2)) {
                        Boolean boolBoxBoolean6 = Boxing.boxBoolean(true);
                        Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                        return boolBoxBoolean6;
                    }
                    offloadPermissionManager2 = offloadPermissionManager;
                    toolName3 = toolName2;
                    OffloadPermissionManager$checkPermission$response$1 offloadPermissionManager$checkPermission$response$3 = new OffloadPermissionManager$checkPermission$response$1(toolName2, toolTitle2, info, sessionId2, null);
                    anonymousClass2.L$0 = offloadPermissionManager2;
                    anonymousClass2.L$1 = toolName3;
                    anonymousClass2.L$2 = set2;
                    anonymousClass2.L$3 = set;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.L$6 = null;
                    anonymousClass2.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, offloadPermissionManager$checkPermission$response$3, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    offloadPermissionManager3 = offloadPermissionManager2;
                    set3 = set;
                    response = (Response) objWithTimeoutOrNull;
                    if (response == null) {
                        i = -1;
                    } else {
                        i = WhenMappings.$EnumSwitchMapping$0[response.ordinal()];
                    }
                    switch (i) {
                        case -1:
                            offloadPermissionManager3.timedOut("permission dialog for '" + toolName3 + "': not answered");
                            z2 = z;
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            set3.add(toolName3);
                            z2 = true;
                            break;
                        case 2:
                            z2 = true;
                            break;
                        case 3:
                            set2.add(toolName3);
                            z2 = z;
                            break;
                    }
                    Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                    return Boxing.boxBoolean(z2);
                case 2:
                    set3 = (Set) anonymousClass2.L$3;
                    set2 = (Set) anonymousClass2.L$2;
                    String toolName5 = (String) anonymousClass2.L$1;
                    offloadPermissionManager3 = (OffloadPermissionManager) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    z = false;
                    toolName3 = toolName5;
                    objWithTimeoutOrNull = $result;
                    response = (Response) objWithTimeoutOrNull;
                    if (response == null) {
                        i = -1;
                    } else {
                        i = WhenMappings.$EnumSwitchMapping$0[response.ordinal()];
                    }
                    switch (i) {
                        case -1:
                            offloadPermissionManager3.timedOut("permission dialog for '" + toolName3 + "': not answered");
                            z2 = z;
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            set3.add(toolName3);
                            z2 = true;
                            break;
                        case 2:
                            z2 = true;
                            break;
                        case 3:
                            set2.add(toolName3);
                            z2 = z;
                            break;
                    }
                    Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
                    return Boxing.boxBoolean(z2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Mutex.DefaultImpls.unlock$default(permissionDialogTurn, null, 1, null);
            throw th;
        }
    }

    public final void respondToRequest(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        _pendingRequest.setValue(null);
        Continuation<? super Response> continuation = pendingContinuation;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m13175constructorimpl(response));
        }
        pendingContinuation = null;
    }

    public final void clearSessionGrants(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        sessionGrants.remove(sessionId);
        sessionDenials.remove(sessionId);
    }
}
