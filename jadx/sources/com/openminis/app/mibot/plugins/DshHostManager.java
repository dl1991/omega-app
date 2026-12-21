package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.skills.PersonalSkill;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.mibot.feed.Feed;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.sandbox.ShellExecutor;
import com.openminis.app.ui.chat.FallbackPulseGateKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003ghiB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u001e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005J\u0018\u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0016\u0010(\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010)\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020*2\u0006\u0010-\u001a\u00020.J \u00102\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020*J\u0016\u00104\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005J \u00105\u001a\u0004\u0018\u0001062\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00107J \u00108\u001a\u0004\u0018\u0001062\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00107J\u001e\u00109\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010=J:\u0010>\u001a\u00020?2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020?2\b\u0010B\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010C\u001a\u00020DH\u0086@¢\u0006\u0002\u0010EJ&\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001d0G2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0004\bH\u00107J\u001e\u0010I\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00107J(\u0010J\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u00052\b\b\u0002\u0010A\u001a\u00020?H\u0086@¢\u0006\u0002\u0010LJ0\u0010M\u001a\u0002062\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010N\u001a\u0002062\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0002J \u0010P\u001a\u0002062\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u0005H\u0002J,\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0UH\u0082@¢\u0006\u0002\u0010VJ\u0018\u0010W\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010X\u001a\u00020YH\u0002J \u0010Z\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020&H\u0002J\u0012\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010!\u001a\u00020\"H\u0002J \u0010_\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010-\u001a\u00020.2\u0006\u0010`\u001a\u00020&J\u0010\u0010a\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013*\u0004\u0018\u00010cH\u0002J\u0010\u0010d\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u0005H\u0002J\b\u0010f\u001a\u00020DH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R&\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\f0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostManager;", "", "<init>", "()V", "TAG", "", "KIT_ASSET", "KIT_IN", "MIN_NODE", "", "_live", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/plugins/DshHostManager$Live;", "live", "Lkotlinx/coroutines/flow/StateFlow;", "getLive", "()Lkotlinx/coroutines/flow/StateFlow;", "_logs", "", Routes.LOGS, "getLogs", "bridges", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/openminis/app/mibot/plugins/DshHostBridge;", "nodeLock", "Lkotlinx/coroutines/sync/Mutex;", "nodeVersion", "setLive", "", "fullName", "l", "log", "ctx", "Landroid/content/Context;", "line", "logLines", "logFile", "Ljava/io/File;", "loadLog", "clearLog", "isRunning", "", "readLocal", "Lcom/openminis/app/mibot/plugins/DshHostManager$Local;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "isDshPlugin", "scope", "Lkotlinx/coroutines/CoroutineScope;", "launchStart", "restart", "launchStop", RootControl.KEY_START, "Lcom/openminis/app/mibot/plugins/HostResult;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startInner", "seedTools", "bridge", "(Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshHostBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeTool", "Lorg/json/JSONObject;", "tool", "args", "callId", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "Lkotlin/Result;", "stop-0E7RQCE", "forget", "runCommand", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RunFacts.LEGACY_FINISH, "r", RootControl.KEY_COMMANDS, "fail", "why", "nodeError", "ensureNode", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "installKit", "rf", "Lcom/openminis/app/sandbox/RootfsManager;", "copyAssets", "path", "dest", "skillRepo", "Lcom/openminis/app/data/repository/SkillRepository;", "importSkill", "dir", "appLocale", "strings", "Lorg/json/JSONArray;", "shq", "s", MainScreenWatch.KEY_NOW, "Live", "Phase", "Local", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshHostManager {
    private static final String KIT_ASSET = "mibot/dsh-host";
    private static final String KIT_IN = "/root/.mibot/dsh/kit";
    private static final int MIN_NODE = 22;
    private static final String TAG = "DshHost";
    private static volatile String nodeError;
    private static volatile String nodeVersion;
    public static final DshHostManager INSTANCE = new DshHostManager();
    private static final MutableStateFlow<Map<String, Live>> _live = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final MutableStateFlow<Map<String, List<String>>> _logs = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final ConcurrentHashMap<String, DshHostBridge> bridges = new ConcurrentHashMap<>();
    private static final Mutex nodeLock = MutexKt.Mutex$default(false, 1, null);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$ensureNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {559, 482, 485, 490}, m = "ensureNode", n = {"ctx", NotificationCompat.CATEGORY_PROGRESS, "$this$withLock_u24default$iv", "ctx", NotificationCompat.CATEGORY_PROGRESS, "$this$withLock_u24default$iv", "ctx", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.ensureNode(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$executeTool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {}, l = {410}, m = "executeTool", n = {}, s = {})
    static final class C16211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16211(Continuation<? super C16211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.executeTool(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$runCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {}, l = {448}, m = "runCommand", n = {}, s = {})
    static final class C16241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16241(Continuation<? super C16241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.runCommand(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$seedTools$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {0, 0, 0, 1}, l = {387, 389}, m = "seedTools", n = {"this", "fullName", "bridge", "fullName"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C16251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16251(Continuation<? super C16251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.seedTools(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {255, 260}, m = RootControl.KEY_START, n = {"this", "ctx", "fullName", "this", "ctx", "fullName", "e"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C16261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C16261(Continuation<? super C16261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.start(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$webUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {}, l = {401}, m = "webUrl", n = {}, s = {})
    static final class C16281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16281(Continuation<? super C16281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostManager.this.webUrl(null, this);
        }
    }

    private DshHostManager() {
    }

    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostManager$Live;", "", "phase", "Lcom/openminis/app/mibot/plugins/DshHostManager$Phase;", NotificationCompat.CATEGORY_PROGRESS, "", RootControl.KEY_COMMANDS, "", "<init>", "(Lcom/openminis/app/mibot/plugins/DshHostManager$Phase;Ljava/lang/String;Ljava/util/List;)V", "getPhase", "()Lcom/openminis/app/mibot/plugins/DshHostManager$Phase;", "getProgress", "()Ljava/lang/String;", "getCommands", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Live {
        public static final int $stable = 8;
        private final List<String> commands;
        private final Phase phase;
        private final String progress;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Live copy$default(Live live, Phase phase, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                phase = live.phase;
            }
            if ((i & 2) != 0) {
                str = live.progress;
            }
            if ((i & 4) != 0) {
                list = live.commands;
            }
            return live.copy(phase, str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Phase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProgress() {
            return this.progress;
        }

        public final List<String> component3() {
            return this.commands;
        }

        public final Live copy(Phase phase, String progress, List<String> commands) {
            Intrinsics.checkNotNullParameter(phase, "phase");
            Intrinsics.checkNotNullParameter(commands, "commands");
            return new Live(phase, progress, commands);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Live)) {
                return false;
            }
            Live live = (Live) other;
            return this.phase == live.phase && Intrinsics.areEqual(this.progress, live.progress) && Intrinsics.areEqual(this.commands, live.commands);
        }

        public int hashCode() {
            return (((this.phase.hashCode() * 31) + (this.progress == null ? 0 : this.progress.hashCode())) * 31) + this.commands.hashCode();
        }

        public String toString() {
            return "Live(phase=" + this.phase + ", progress=" + this.progress + ", commands=" + this.commands + ")";
        }

        public Live(Phase phase, String progress, List<String> commands) {
            Intrinsics.checkNotNullParameter(phase, "phase");
            Intrinsics.checkNotNullParameter(commands, "commands");
            this.phase = phase;
            this.progress = progress;
            this.commands = commands;
        }

        public /* synthetic */ Live(Phase phase, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(phase, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final Phase getPhase() {
            return this.phase;
        }

        public final String getProgress() {
            return this.progress;
        }

        public final List<String> getCommands() {
            return this.commands;
        }
    }

    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostManager$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", DebugCoroutineInfoImplKt.RUNNING, "PENDING", "FAILED", "BLOCKED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        IDLE,
        PREPARING,
        RUNNING,
        PENDING,
        FAILED,
        BLOCKED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<Map<String, Live>> getLive() {
        return _live;
    }

    public final StateFlow<Map<String, List<String>>> getLogs() {
        return _logs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLive(String fullName, Live l) {
        _live.setValue(MapsKt.plus(_live.getValue(), TuplesKt.to(fullName, l)));
    }

    public final void log(Context ctx, String fullName, String line) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(line, "line");
        String ts = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        String l = ts + StringUtils.SPACE + line;
        MutableStateFlow<Map<String, List<String>>> mutableStateFlow = _logs;
        Map<String, List<String>> value = _logs.getValue();
        List<String> listLoadLog = _logs.getValue().get(fullName);
        if (listLoadLog == null) {
            listLoadLog = loadLog(ctx, fullName);
        }
        mutableStateFlow.setValue(MapsKt.plus(value, TuplesKt.to(fullName, CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) listLoadLog, l), 400))));
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager $this$log_u24lambda_u240 = this;
            FilesKt.appendText$default($this$log_u24lambda_u240.logFile(ctx, fullName), l + StringUtils.LF, null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final List<String> logLines(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        List<String> list = _logs.getValue().get(fullName);
        return list == null ? loadLog(ctx, fullName) : list;
    }

    private final File logFile(Context ctx, String fullName) {
        File fileStoreDir = PluginStore.INSTANCE.storeDir(ctx);
        String lowerCase = StringsKt.replace$default(fullName, IOUtils.DIR_SEPARATOR_UNIX, '_', false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new File(fileStoreDir, lowerCase + ".host.log");
    }

    private final List<String> loadLog(Context ctx, String fullName) {
        Object objM13175constructorimpl;
        List keep;
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager $this$loadLog_u24lambda_u241 = this;
            try {
                File f = $this$loadLog_u24lambda_u241.logFile(ctx, fullName);
                if (f.length() > 256000) {
                    keep = CollectionsKt.takeLast(FilesKt.readLines$default(f, null, 1, null), 400);
                    FilesKt.writeText$default(f, CollectionsKt.joinToString$default(keep, StringUtils.LF, null, StringUtils.LF, 0, null, null, 58, null), null, 2, null);
                } else {
                    keep = CollectionsKt.takeLast(FilesKt.readLines$default(f, null, 1, null), 400);
                }
                objM13175constructorimpl = Result.m13175constructorimpl(keep);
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
        return (List) objM13175constructorimpl;
    }

    public final void clearLog(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        _logs.setValue(MapsKt.plus(_logs.getValue(), TuplesKt.to(fullName, CollectionsKt.emptyList())));
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager $this$clearLog_u24lambda_u242 = this;
            Result.m13175constructorimpl(Boolean.valueOf($this$clearLog_u24lambda_u242.logFile(ctx, fullName).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean isRunning(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        DshHostBridge dshHostBridge = bridges.get(fullName);
        return dshHostBridge != null && dshHostBridge.isAlive();
    }

    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostManager$Local;", "", "pkg", "Lorg/json/JSONObject;", "pkgText", "", "patchText", "patch", "Lcom/openminis/app/mibot/plugins/DshPatch$Info;", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshPatch$Info;)V", "getPkg", "()Lorg/json/JSONObject;", "getPkgText", "()Ljava/lang/String;", "getPatchText", "getPatch", "()Lcom/openminis/app/mibot/plugins/DshPatch$Info;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Local {
        public static final int $stable = 8;
        private final DshPatch.Info patch;
        private final String patchText;
        private final JSONObject pkg;
        private final String pkgText;

        public static /* synthetic */ Local copy$default(Local local, JSONObject jSONObject, String str, String str2, DshPatch.Info info, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = local.pkg;
            }
            if ((i & 2) != 0) {
                str = local.pkgText;
            }
            if ((i & 4) != 0) {
                str2 = local.patchText;
            }
            if ((i & 8) != 0) {
                info = local.patch;
            }
            return local.copy(jSONObject, str, str2, info);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JSONObject getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPkgText() {
            return this.pkgText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPatchText() {
            return this.patchText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DshPatch.Info getPatch() {
            return this.patch;
        }

        public final Local copy(JSONObject pkg, String pkgText, String patchText, DshPatch.Info patch) {
            return new Local(pkg, pkgText, patchText, patch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Local)) {
                return false;
            }
            Local local = (Local) other;
            return Intrinsics.areEqual(this.pkg, local.pkg) && Intrinsics.areEqual(this.pkgText, local.pkgText) && Intrinsics.areEqual(this.patchText, local.patchText) && Intrinsics.areEqual(this.patch, local.patch);
        }

        public int hashCode() {
            return ((((((this.pkg == null ? 0 : this.pkg.hashCode()) * 31) + (this.pkgText == null ? 0 : this.pkgText.hashCode())) * 31) + (this.patchText == null ? 0 : this.patchText.hashCode())) * 31) + (this.patch != null ? this.patch.hashCode() : 0);
        }

        public String toString() {
            return "Local(pkg=" + this.pkg + ", pkgText=" + this.pkgText + ", patchText=" + this.patchText + ", patch=" + this.patch + ")";
        }

        public Local(JSONObject pkg, String pkgText, String patchText, DshPatch.Info patch) {
            this.pkg = pkg;
            this.pkgText = pkgText;
            this.patchText = patchText;
            this.patch = patch;
        }

        public final DshPatch.Info getPatch() {
            return this.patch;
        }

        public final String getPatchText() {
            return this.patchText;
        }

        public final JSONObject getPkg() {
            return this.pkg;
        }

        public final String getPkgText() {
            return this.pkgText;
        }
    }

    public final Local readLocal(InstalledPlugin p) throws IOException {
        JSONObject pkg;
        String rel;
        String patchText;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(p, "p");
        File dir = new File(p.getDir());
        File it = new File(dir, "package.json");
        if (!it.isFile()) {
            it = null;
        }
        String pkgText = it != null ? FilesKt.readText$default(it, null, 1, null) : null;
        if (pkgText != null) {
            DshHostManager dshHostManager = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(pkgText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            pkg = (JSONObject) objM13175constructorimpl;
        } else {
            pkg = null;
        }
        if (pkg == null || (jSONObjectOptJSONObject = pkg.optJSONObject("dsh")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("bundle")) == null || (strOptString = jSONObjectOptJSONObject2.optString("patch")) == null) {
            rel = null;
        } else {
            String str = strOptString;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            rel = str;
        }
        if (rel != null) {
            File f = new File(dir, StringsKt.removePrefix(rel, (CharSequence) "./"));
            boolean z = false;
            if (f.isFile()) {
                String canonicalPath = f.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                String canonicalPath2 = dir.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                if (StringsKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, (Object) null)) {
                    z = true;
                }
            }
            if (!z) {
                f = null;
            }
            patchText = f != null ? FilesKt.readText$default(f, null, 1, null) : null;
        } else {
            patchText = null;
        }
        return new Local(pkg, pkgText, patchText, patchText != null ? DshPatch.INSTANCE.analyze(patchText) : null);
    }

    public final boolean isDshPlugin(InstalledPlugin p) {
        Intrinsics.checkNotNullParameter(p, "p");
        JSONObject pkg = readLocal(p).getPkg();
        return pkg != null && pkg.has("dsh");
    }

    public static /* synthetic */ void launchStart$default(DshHostManager dshHostManager, Context context, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dshHostManager.launchStart(context, str, z);
    }

    public final void launchStart(Context ctx, String fullName, boolean restart) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Live live = _live.getValue().get(fullName);
        if ((live != null ? live.getPhase() : null) == Phase.PREPARING) {
            return;
        }
        setLive(fullName, new Live(Phase.PREPARING, "准备中…", null, 4, null));
        Context app = ctx.getApplicationContext();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16221(restart, app, fullName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$launchStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager$launchStart$1", f = "DshHost.kt", i = {}, l = {246, 247}, m = "invokeSuspend", n = {}, s = {})
    static final class C16221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $fullName;
        final /* synthetic */ boolean $restart;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16221(boolean z, Context context, String str, Continuation<? super C16221> continuation) {
            super(2, continuation);
            this.$restart = z;
            this.$app = context;
            this.$fullName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16221(this.$restart, this.$app, this.$fullName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0052 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            DshHostManager dshHostManager;
            Context context;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$restart) {
                        DshHostManager dshHostManager2 = DshHostManager.INSTANCE;
                        Context context2 = this.$app;
                        Intrinsics.checkNotNull(context2);
                        this.label = 1;
                        if (dshHostManager2.m9958stop0E7RQCE(context2, this.$fullName, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    dshHostManager = DshHostManager.INSTANCE;
                    context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 2;
                    if (dshHostManager.start(context, this.$fullName, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    dshHostManager = DshHostManager.INSTANCE;
                    context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 2;
                    if (dshHostManager.start(context, this.$fullName, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$launchStop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager$launchStop$1", f = "DshHost.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    static final class C16231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $fullName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16231(Context context, String str, Continuation<? super C16231> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$fullName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16231(this.$app, this.$fullName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DshHostManager dshHostManager = DshHostManager.INSTANCE;
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 1;
                    if (dshHostManager.m9958stop0E7RQCE(context, this.$fullName, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).getValue();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void launchStop(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Context app = ctx.getApplicationContext();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16231(app, fullName, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f A[Catch: all -> 0x009d, CancellationException -> 0x011d, TryCatch #4 {CancellationException -> 0x011d, all -> 0x009d, blocks: (B:18:0x005b, B:24:0x0079, B:26:0x007f, B:27:0x0099, B:21:0x0069), top: B:52:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object start(Context context, String str, Continuation<? super HostResult> continuation) {
        C16261 c16261;
        Throwable e;
        Unit unit;
        DshHostManager dshHostManager;
        Context ctx;
        String fullName;
        Object objStartInner;
        HostResult it;
        if (continuation instanceof C16261) {
            c16261 = (C16261) continuation;
            if ((c16261.label & Integer.MIN_VALUE) != 0) {
                c16261.label -= Integer.MIN_VALUE;
            } else {
                c16261 = new C16261(continuation);
            }
        } else {
            c16261 = new C16261(continuation);
        }
        C16261 c16262 = c16261;
        Object $result = c16262.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16262.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    dshHostManager = this;
                    fullName = str;
                    ctx = context;
                    c16262.L$0 = dshHostManager;
                    c16262.L$1 = ctx;
                    c16262.L$2 = fullName;
                    c16262.label = 1;
                    objStartInner = dshHostManager.startInner(ctx, fullName, c16262);
                    if (objStartInner == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (HostResult) objStartInner;
                    if (it == null) {
                        INSTANCE.setLive(fullName, new Live(Phase.IDLE, null, null, 6, null));
                    }
                    return (HostResult) objStartInner;
                case 1:
                    fullName = (String) c16262.L$2;
                    ctx = (Context) c16262.L$1;
                    dshHostManager = (DshHostManager) c16262.L$0;
                    ResultKt.throwOnFailure($result);
                    objStartInner = $result;
                    it = (HostResult) objStartInner;
                    if (it == null) {
                        INSTANCE.setLive(fullName, new Live(Phase.IDLE, null, null, 6, null));
                    }
                    return (HostResult) objStartInner;
                case 2:
                    e = (Throwable) c16262.L$3;
                    fullName = (String) c16262.L$2;
                    ctx = (Context) c16262.L$1;
                    dshHostManager = (DshHostManager) c16262.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        unit = Unit.INSTANCE;
                        Result.m13175constructorimpl(unit);
                        break;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return dshHostManager.fail(ctx, fullName, "宿主异常：" + e.getClass().getSimpleName() + ": " + e.getMessage());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable e3) {
            Log.w(TAG, "start " + fullName, e3);
            try {
                Result.Companion companion2 = Result.INSTANCE;
                DshHostBridge dshHostBridgeRemove = bridges.remove(fullName);
                if (dshHostBridgeRemove != null) {
                    c16262.L$0 = dshHostManager;
                    c16262.L$1 = ctx;
                    c16262.L$2 = fullName;
                    c16262.L$3 = e3;
                    c16262.label = 2;
                    if (dshHostBridgeRemove.stop(c16262) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    e = e3;
                } else {
                    unit = null;
                    e = e3;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th2) {
                th = th2;
                e = e3;
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return dshHostManager.fail(ctx, fullName, "宿主异常：" + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$startInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/plugins/HostResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager$startInner$2", f = "DshHost.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9}, l = {283, 285, 306, 349, FallbackPulseGateKt.FALLBACK_PULSE_HALF_MS, 372, 377, 378, 379, 381}, m = "invokeSuspend", n = {"$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ImagesContract.LOCAL, "pkg", "pkgName", "rf", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ImagesContract.LOCAL, "pkg", "pkgName", "rf", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "rf", "node", "profileIn", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "rf", "node", "bridge", "it", "node", "bridge", "st", "requested", PersonalSkill.SOURCE_IMPORTED, "node", "bridge", "st", "missing", "requested", "error", PersonalSkill.SOURCE_IMPORTED, "node", "bridge", "st", "requested", "error", "node", "bridge", "st", "missing", "requested", "error", PersonalSkill.SOURCE_IMPORTED, "st", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1"})
    static final class C16272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HostResult>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $fullName;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16272(Context context, String str, Continuation<? super C16272> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$fullName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16272 c16272 = new C16272(this.$ctx, this.$fullName, continuation);
            c16272.L$0 = obj;
            return c16272;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HostResult> continuation) {
            return ((C16272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:103:0x04ef  */
        /* JADX WARN: Code duplicated, block: B:105:0x050e  */
        /* JADX WARN: Code duplicated, block: B:107:0x0516  */
        /* JADX WARN: Code duplicated, block: B:114:0x0532  */
        /* JADX WARN: Code duplicated, block: B:116:0x0535  */
        /* JADX WARN: Code duplicated, block: B:119:0x053f  */
        /* JADX WARN: Code duplicated, block: B:122:0x0548  */
        /* JADX WARN: Code duplicated, block: B:124:0x054b  */
        /* JADX WARN: Code duplicated, block: B:132:0x05fc  */
        /* JADX WARN: Code duplicated, block: B:142:0x06ee  */
        /* JADX WARN: Code duplicated, block: B:145:0x0721 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:146:0x0722  */
        /* JADX WARN: Code duplicated, block: B:155:0x0752  */
        /* JADX WARN: Code duplicated, block: B:157:0x079b  */
        /* JADX WARN: Code duplicated, block: B:160:0x07b1  */
        /* JADX WARN: Code duplicated, block: B:161:0x07e1  */
        /* JADX WARN: Code duplicated, block: B:164:0x0802  */
        /* JADX WARN: Code duplicated, block: B:165:0x0805  */
        /* JADX WARN: Code duplicated, block: B:168:0x080a  */
        /* JADX WARN: Code duplicated, block: B:170:0x080d  */
        /* JADX WARN: Code duplicated, block: B:171:0x0846  */
        /* JADX WARN: Code duplicated, block: B:173:0x084b  */
        /* JADX WARN: Code duplicated, block: B:176:0x087b  */
        /* JADX WARN: Code duplicated, block: B:178:0x0885  */
        /* JADX WARN: Code duplicated, block: B:180:0x088f  */
        /* JADX WARN: Code duplicated, block: B:181:0x0898  */
        /* JADX WARN: Code duplicated, block: B:185:0x08ac  */
        /* JADX WARN: Code duplicated, block: B:187:0x08d4  */
        /* JADX WARN: Code duplicated, block: B:191:0x08fe  */
        /* JADX WARN: Code duplicated, block: B:194:0x0909  */
        /* JADX WARN: Code duplicated, block: B:197:0x0940  */
        /* JADX WARN: Code duplicated, block: B:200:0x0949  */
        /* JADX WARN: Code duplicated, block: B:203:0x0952  */
        /* JADX WARN: Code duplicated, block: B:204:0x097e  */
        /* JADX WARN: Code duplicated, block: B:206:0x0986  */
        /* JADX WARN: Code duplicated, block: B:207:0x098e  */
        /* JADX WARN: Code duplicated, block: B:209:0x09ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:210:0x09ad  */
        /* JADX WARN: Code duplicated, block: B:212:0x09e2  */
        /* JADX WARN: Code duplicated, block: B:214:0x09ee  */
        /* JADX WARN: Code duplicated, block: B:215:0x09f2  */
        /* JADX WARN: Code duplicated, block: B:217:0x0a0e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:218:0x0a0f  */
        /* JADX WARN: Code duplicated, block: B:220:0x0a3e  */
        /* JADX WARN: Code duplicated, block: B:223:0x0a4e  */
        /* JADX WARN: Code duplicated, block: B:225:0x0a67 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:226:0x0a68  */
        /* JADX WARN: Code duplicated, block: B:229:0x0a7b  */
        /* JADX WARN: Code duplicated, block: B:230:0x0aa2  */
        /* JADX WARN: Code duplicated, block: B:231:0x0ac6  */
        /* JADX WARN: Code duplicated, block: B:234:0x0ae7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:235:0x0ae8  */
        /* JADX WARN: Code duplicated, block: B:238:0x0afb  */
        /* JADX WARN: Code duplicated, block: B:239:0x0b00  */
        /* JADX WARN: Code duplicated, block: B:243:0x0b27  */
        /* JADX WARN: Code duplicated, block: B:245:0x0b47 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:247:0x0b49  */
        /* JADX WARN: Code duplicated, block: B:250:0x0b67  */
        /* JADX WARN: Code duplicated, block: B:252:0x0b84 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:253:0x0b85  */
        /* JADX WARN: Code duplicated, block: B:256:0x0bae  */
        /* JADX WARN: Code duplicated, block: B:277:0x08df A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x0321  */
        /* JADX WARN: Code duplicated, block: B:70:0x0369 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x036a  */
        /* JADX WARN: Code duplicated, block: B:74:0x0377  */
        /* JADX WARN: Code duplicated, block: B:76:0x0383  */
        /* JADX WARN: Code duplicated, block: B:79:0x038a  */
        /* JADX WARN: Code duplicated, block: B:86:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:88:0x03d9  */
        /* JADX WARN: Code duplicated, block: B:91:0x044e A[Catch: all -> 0x04d8, TryCatch #5 {all -> 0x04d8, blocks: (B:89:0x0426, B:91:0x044e, B:92:0x0455), top: B:268:0x0426 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object objM13175constructorimpl;
            CoroutineScope $this$withContext;
            InstalledPlugin p;
            Local local;
            JSONObject pkg;
            String pkgName;
            RootfsManager rf;
            Object $result2;
            RootfsManager rf2;
            String pkgName2;
            JSONObject pkg2;
            Local local2;
            Object objEnsureNode;
            JSONObject pkg3;
            Local local3;
            InstalledPlugin p2;
            CoroutineScope $this$withContext2;
            RootfsManager rf3;
            Object $result3;
            Context context;
            String str;
            Throwable it;
            String node;
            Object objM13175constructorimpl2;
            Context context2;
            String str2;
            Throwable it2;
            String profileIn;
            Object $result4;
            CharSequence charSequence;
            Object obj;
            Object objM13175constructorimpl3;
            Context context3;
            String str3;
            Throwable it3;
            JSONObject jSONObjectOptJSONObject;
            List deps;
            DshPatch.Info patch;
            boolean z;
            RootfsManager rf4;
            String node2;
            Object $result5;
            Object $result6;
            Object $result7;
            String profileIn2;
            Iterator<String> itKeys;
            Sequence sequenceAsSequence;
            Sequence sequenceFilterNot;
            File parentFile;
            String str4;
            final CompletableDeferred statusLatch;
            Object objM13175constructorimpl4;
            Context context4;
            String str5;
            Throwable it4;
            DshHostBridge bridge;
            Object objWithTimeout;
            Object $result8;
            DshHostBridge bridge2;
            ShellExecutor.ShellResult r;
            Object objM13175constructorimpl5;
            DshHostBridge bridge3;
            RootfsManager rf5;
            String node3;
            String str6;
            Context context5;
            Throwable thM13178exceptionOrNullimpl;
            Object obj2;
            Throwable it5;
            String str7;
            Context context6;
            JSONObject st;
            List missing;
            List requested;
            String state;
            String strOptString;
            String error;
            String str8;
            Object obj3;
            List it6;
            boolean z2;
            String str9;
            ArrayList imported;
            JSONArray a;
            String error2;
            Object obj4;
            List requested2;
            List missing2;
            List requested3;
            DshHostBridge bridge4;
            List missing3;
            List requested4;
            String error3;
            DshHostBridge bridge5;
            List requested5;
            HostResult result;
            JSONObject st2;
            Context context7;
            int i;
            int i2;
            int length;
            JSONObject jSONObjectOptJSONObject2;
            JSONArray a2;
            int $i$f$forEach;
            String it7;
            String str10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $result2 = $result;
                        $this$withContext = (CoroutineScope) this.L$0;
                        InstalledPlugin installedPlugin = PluginStore.INSTANCE.get(this.$ctx, this.$fullName);
                        if (installedPlugin == null) {
                            return null;
                        }
                        p = installedPlugin;
                        if (DshHostManager.INSTANCE.isRunning(this.$fullName)) {
                            return p.getHost();
                        }
                        local = DshHostManager.INSTANCE.readLocal(p);
                        String why = DshPolicy.INSTANCE.blockReason(this.$fullName, local.getPkgText(), local.getPatchText());
                        if (why != null) {
                            Context context8 = this.$ctx;
                            String str11 = this.$fullName;
                            DshHostManager.INSTANCE.log(context8, str11, "不支持：" + why);
                            return DshHostManager.finish$default(DshHostManager.INSTANCE, context8, str11, new HostResult("BLOCKED", CollectionsKt.emptyList(), CollectionsKt.emptyList(), why, CollectionsKt.emptyList(), null, DshHostManager.INSTANCE.now(), null, 128, null), null, 8, null);
                        }
                        JSONObject pkg4 = local.getPkg();
                        if (pkg4 == null) {
                            return DshHostManager.finish$default(DshHostManager.INSTANCE, this.$ctx, this.$fullName, new HostResult("FAILED", CollectionsKt.emptyList(), CollectionsKt.emptyList(), "缺少 package.json（不是 DSH 插件）", CollectionsKt.emptyList(), null, DshHostManager.INSTANCE.now(), null, 128, null), null, 8, null);
                        }
                        pkg = pkg4;
                        String strOptString2 = pkg.optString(HintConstants.AUTOFILL_HINT_NAME);
                        if (StringsKt.isBlank(strOptString2)) {
                            strOptString2 = null;
                        }
                        String str12 = strOptString2;
                        if (str12 == null) {
                            return DshHostManager.finish$default(DshHostManager.INSTANCE, this.$ctx, this.$fullName, new HostResult("FAILED", CollectionsKt.emptyList(), CollectionsKt.emptyList(), "package.json 没有 name", CollectionsKt.emptyList(), null, DshHostManager.INSTANCE.now(), null, 128, null), null, 8, null);
                        }
                        pkgName = str12;
                        if (pkg.optJSONObject("dsh") == null) {
                            return DshHostManager.finish$default(DshHostManager.INSTANCE, this.$ctx, this.$fullName, new HostResult("FAILED", CollectionsKt.emptyList(), CollectionsKt.emptyList(), "package.json 没有 dsh 清单，不是 DSH 插件", CollectionsKt.emptyList(), null, DshHostManager.INSTANCE.now(), null, 128, null), null, 8, null);
                        }
                        invokeSuspend$prog(this.$fullName, this.$ctx, "检查 Linux 沙箱 …");
                        rf = RootfsManager.INSTANCE.getInstance(this.$ctx);
                        if (!rf.isInstalled()) {
                            return DshHostManager.INSTANCE.fail(this.$ctx, this.$fullName, "Linux 沙箱未初始化：请先在「设置 → 沙箱」完成初始化");
                        }
                        if (!PRootKernel.INSTANCE.isBooted()) {
                            Context context9 = this.$ctx;
                            Result.Companion companion = Result.INSTANCE;
                            PRootKernel pRootKernel = PRootKernel.INSTANCE;
                            this.L$0 = $this$withContext;
                            this.L$1 = p;
                            this.L$2 = local;
                            this.L$3 = pkg;
                            this.L$4 = pkgName;
                            this.L$5 = rf;
                            this.label = 1;
                            if (pRootKernel.boot(context9, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            context = this.$ctx;
                            str = this.$fullName;
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                return DshHostManager.INSTANCE.fail(context, str, "沙箱启动失败：" + it.getMessage());
                            }
                        }
                        rf2 = rf;
                        pkgName2 = pkgName;
                        pkg2 = pkg;
                        local2 = local;
                        DshHostManager dshHostManager = DshHostManager.INSTANCE;
                        Context context10 = this.$ctx;
                        final String str13 = this.$fullName;
                        final Context context11 = this.$ctx;
                        this.L$0 = $this$withContext;
                        this.L$1 = p;
                        this.L$2 = local2;
                        this.L$3 = pkg2;
                        this.L$4 = pkgName2;
                        this.L$5 = rf2;
                        this.label = 2;
                        objEnsureNode = dshHostManager.ensureNode(context10, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$4(str13, context11, (String) obj5);
                            }
                        }, this);
                        if (objEnsureNode == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pkg3 = pkg2;
                        local3 = local2;
                        p2 = p;
                        $this$withContext2 = $this$withContext;
                        rf3 = rf2;
                        $result3 = objEnsureNode;
                        node = (String) $result3;
                        if (node == null) {
                            DshHostManager dshHostManager2 = DshHostManager.INSTANCE;
                            Context context12 = this.$ctx;
                            String str14 = this.$fullName;
                            str4 = DshHostManager.nodeError;
                            if (str4 == null) {
                                str4 = "Node 22 安装失败";
                            }
                            return dshHostManager2.fail(context12, str14, str4);
                        }
                        invokeSuspend$prog(this.$fullName, this.$ctx, "准备宿主套件 …");
                        Context context13 = this.$ctx;
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            DshHostManager.INSTANCE.installKit(context13, rf3);
                            objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        context2 = this.$ctx;
                        str2 = this.$fullName;
                        it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                        if (it2 != null) {
                            return DshHostManager.INSTANCE.fail(context2, str2, "宿主套件安装失败：" + it2.getMessage());
                        }
                        profileIn = "/root/.mibot/dsh/p/" + p2.getId();
                        File profile = new File(rf3.getRootfsDir(), StringsKt.removePrefix(profileIn, (CharSequence) "/"));
                        $result4 = $result2;
                        charSequence = "/";
                        invokeSuspend$prog(this.$fullName, this.$ctx, "同步插件到 " + profileIn + " …");
                        Context context14 = this.$ctx;
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            File dest = new File(profile, "node_modules/" + pkgName2);
                            FilesKt.deleteRecursively(dest);
                            parentFile = dest.getParentFile();
                            if (parentFile != null) {
                                Boxing.boxBoolean(parentFile.mkdirs());
                            }
                            FilesKt.copyRecursively$default(new File(p2.getDir()), dest, true, null, 4, null);
                            new File(profile, ".data").mkdirs();
                            File file = new File(profile, "host.json");
                            obj = coroutine_suspended;
                            try {
                                String string = new JSONObject().put("id", p2.getId()).put("pkg", pkgName2).put(Scopes.PROFILE, profileIn).put("dataDir", profileIn + "/.data").put("locale", DshHostManager.INSTANCE.appLocale(context14)).toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                FilesKt.writeText$default(file, string, null, 2, null);
                                objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion5 = Result.INSTANCE;
                                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = coroutine_suspended;
                        }
                        context3 = this.$ctx;
                        str3 = this.$fullName;
                        it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
                        if (it3 != null) {
                            return DshHostManager.INSTANCE.fail(context3, str3, "同步失败：" + it3.getMessage());
                        }
                        jSONObjectOptJSONObject = pkg3.optJSONObject("dependencies");
                        if (jSONObjectOptJSONObject != null || (itKeys = jSONObjectOptJSONObject.keys()) == null || (sequenceAsSequence = SequencesKt.asSequence(itKeys)) == null || (sequenceFilterNot = SequencesKt.filterNot(sequenceAsSequence, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return Boolean.valueOf(DshHostManager.C16272.invokeSuspend$lambda$9((String) obj5));
                            }
                        })) == null) {
                            deps = null;
                        } else {
                            deps = SequencesKt.toList(sequenceFilterNot);
                        }
                        if (deps == null) {
                            deps = CollectionsKt.emptyList();
                        }
                        patch = local3.getPatch();
                        if (patch == null && patch.getSkillOnly()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z || deps.isEmpty()) {
                            coroutine_suspended = obj;
                            rf4 = rf3;
                            node2 = node;
                            $result5 = $result4;
                        } else {
                            invokeSuspend$prog(this.$fullName, this.$ctx, "安装依赖（npm --ignore-scripts，" + deps.size() + " 个）…");
                            ShellExecutor shellExecutor = ShellExecutor.INSTANCE;
                            Context context15 = this.$ctx;
                            String str15 = "cd " + DshHostManager.INSTANCE.shq(profileIn + "/node_modules/" + pkgName2) + " && (command -v npm >/dev/null || apk add --no-cache npm >/dev/null 2>&1) && npm install --omit=dev --omit=peer --ignore-scripts --no-audit --no-fund --registry=https://registry.npmmirror.com/ 2>&1 | tail -n 6";
                            final Context context16 = this.$ctx;
                            final String str16 = this.$fullName;
                            Function1 function1 = new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return DshHostManager.C16272.invokeSuspend$lambda$10(context16, str16, (String) obj5);
                                }
                            };
                            this.L$0 = $this$withContext2;
                            this.L$1 = p2;
                            this.L$2 = rf3;
                            this.L$3 = node;
                            this.L$4 = profileIn;
                            this.L$5 = null;
                            this.label = 3;
                            $result6 = shellExecutor.execute(context15, str15, (16 & 4) != 0 ? 600000L : 420000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : function1, this);
                            coroutine_suspended = obj;
                            if ($result6 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result7 = $result4;
                            rf4 = rf3;
                            node2 = node;
                            profileIn2 = profileIn;
                            r = (ShellExecutor.ShellResult) $result6;
                            if (r.getExitCode() != 0) {
                                DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "依赖安装退出码 " + r.getExitCode() + "（继续尝试加载）");
                            }
                            profileIn = profileIn2;
                            $result5 = $result7;
                        }
                        invokeSuspend$prog(this.$fullName, this.$ctx, "启动 Node " + node2 + " 宿主 …");
                        statusLatch = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        String cmd = "cd " + DshHostManager.INSTANCE.shq(profileIn) + " && export HOME=" + DshHostManager.INSTANCE.shq(profileIn + "/.data/home") + " NODE_PATH=/root/.mibot/dsh/kit/node_modules LANG=C.UTF-8 && mkdir -p \"$HOME\" && exec node --import /root/.mibot/dsh/kit/bootstrap.mjs /root/.mibot/dsh/kit/host.mjs " + DshHostManager.INSTANCE.shq(profileIn + "/host.json");
                        final Context context17 = this.$ctx;
                        final String str17 = this.$fullName;
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl4 = Result.m13175constructorimpl(DshHostBridge.INSTANCE.spawn(context17, cmd, new Function2() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$17(context17, str17, statusLatch, (String) obj5, (JSONObject) obj6);
                                }
                            }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$18(context17, str17, (String) obj5);
                                }
                            }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$19(str17, context17, statusLatch, ((Integer) obj5).intValue());
                                }
                            }));
                        } catch (Throwable th4) {
                            Result.Companion companion7 = Result.INSTANCE;
                            objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                        }
                        context4 = this.$ctx;
                        str5 = this.$fullName;
                        it4 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                        if (it4 == null) {
                            return DshHostManager.INSTANCE.fail(context4, str5, "无法启动宿主：" + it4.getMessage());
                        }
                        bridge = (DshHostBridge) objM13175constructorimpl4;
                        DshHostManager.bridges.put(this.$fullName, bridge);
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            DshHostManager$startInner$2$st$1$1 dshHostManager$startInner$2$st$1$1 = new DshHostManager$startInner$2$st$1$1(statusLatch, null);
                            this.L$0 = p2;
                            this.L$1 = rf4;
                            this.L$2 = node2;
                            this.L$3 = bridge;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 4;
                            objWithTimeout = TimeoutKt.withTimeout(90000L, dshHostManager$startInner$2$st$1$1, this);
                            if (objWithTimeout == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result8 = $result5;
                            $result5 = objWithTimeout;
                            bridge2 = bridge;
                            try {
                                objM13175constructorimpl5 = Result.m13175constructorimpl((JSONObject) $result5);
                                $result5 = $result8;
                                rf5 = rf4;
                                node3 = node2;
                                bridge3 = bridge2;
                            } catch (Throwable th5) {
                                th = th5;
                                $result5 = $result8;
                                bridge = bridge2;
                                Result.Companion companion9 = Result.INSTANCE;
                                objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                String str18 = node2;
                                bridge3 = bridge;
                                rf5 = rf4;
                                node3 = str18;
                            }
                            str6 = this.$fullName;
                            context5 = this.$ctx;
                            thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                            if (thM13178exceptionOrNullimpl != null) {
                                obj2 = coroutine_suspended;
                                it5 = thM13178exceptionOrNullimpl;
                                this.L$0 = str6;
                                this.L$1 = context5;
                                this.L$2 = it5;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.label = 5;
                                if (bridge3.stop(this) == obj2) {
                                    return obj2;
                                }
                                str7 = str6;
                                context6 = context5;
                                DshHostManager.bridges.remove(str7);
                                return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                            }
                            st = (JSONObject) objM13175constructorimpl5;
                            missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                            requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                            state = st.optString("state");
                            strOptString = st.optString("error");
                            if (StringsKt.isBlank(strOptString)) {
                                strOptString = null;
                            }
                            error = strOptString;
                            DshHostManager dshHostManager3 = DshHostManager.INSTANCE;
                            Context context18 = this.$ctx;
                            String str19 = this.$fullName;
                            if (missing.isEmpty()) {
                                str8 = "";
                            } else {
                                str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                            }
                            obj3 = coroutine_suspended;
                            it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                            if (it6.isEmpty()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                it6 = null;
                            }
                            if (it6 != null) {
                                str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                            } else {
                                str9 = null;
                            }
                            if (str9 == null) {
                                str9 = "";
                            }
                            dshHostManager3.log(context18, str19, "宿主报告：" + state + str8 + str9);
                            imported = new ArrayList();
                            a = st.optJSONArray(Routes.SKILLS);
                            if (a != null) {
                                context7 = this.$ctx;
                                i = 0;
                                i2 = 0;
                                length = a.length();
                                while (i2 < length) {
                                    DshHostManager dshHostManager4 = DshHostManager.INSTANCE;
                                    int i3 = i;
                                    jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                    } else {
                                        a2 = null;
                                    }
                                    Iterable $this$forEach$iv = dshHostManager4.strings(a2);
                                    $i$f$forEach = 0;
                                    for (Object element$iv : $this$forEach$iv) {
                                        String inPath = (String) element$iv;
                                        int $i$f$forEach2 = $i$f$forEach;
                                        int i4 = length;
                                        RootfsManager rf6 = rf5;
                                        File hostDir = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath, charSequence));
                                        it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir);
                                        if (it7 != null) {
                                            imported.add(it7);
                                            Unit unit = Unit.INSTANCE;
                                        }
                                        $i$f$forEach = $i$f$forEach2;
                                        length = i4;
                                        rf5 = rf6;
                                    }
                                    i2++;
                                    i = i3;
                                    a = a;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                            if (!imported.isEmpty()) {
                                DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                            }
                            if (state != null) {
                                switch (state.hashCode()) {
                                    case -1847233470:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (state.equals("SKILLS")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = imported;
                                            this.L$5 = null;
                                            this.label = 6;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested3 = requested;
                                            bridge4 = bridge3;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (imported.isEmpty()) {
                                                result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            } else {
                                                result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            }
                                        }
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 35394935:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (!state.equals("PENDING")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        } else {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing3;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 7;
                                            if (bridge3.stop(this) == obj4) {
                                                missing3 = missing;
                                                return obj4;
                                            }
                                            missing3 = missing;
                                            requested4 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            st2 = st;
                                            result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        }
                                        break;
                                    case 696544716:
                                        if (state.equals("BLOCKED")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = error;
                                            this.L$5 = null;
                                            this.label = 8;
                                            obj4 = obj3;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            error3 = error;
                                            bridge5 = bridge3;
                                            requested5 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge5;
                                            st2 = st;
                                        }
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 1925346054:
                                        if (state.equals("ACTIVE")) {
                                            result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                            st2 = st;
                                            obj4 = obj3;
                                        } else {
                                            error2 = error;
                                            obj4 = obj3;
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        }
                                        break;
                                    default:
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                }
                            } else {
                                error2 = error;
                                obj4 = obj3;
                                this.L$0 = node3;
                                this.L$1 = bridge3;
                                this.L$2 = st;
                                this.L$3 = missing;
                                this.L$4 = requested;
                                this.L$5 = error2;
                                this.L$6 = imported;
                                this.label = 9;
                                if (bridge3.stop(this) == obj4) {
                                    return obj4;
                                }
                                requested2 = requested;
                                missing2 = missing;
                                DshHostManager.bridges.remove(this.$fullName);
                                if (error2 == null) {
                                    str10 = "加载失败（见日志）";
                                } else {
                                    str10 = error2;
                                }
                                result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                st2 = st;
                            }
                            if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                                this.L$0 = st2;
                                this.L$1 = result;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 10;
                                if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                    return obj4;
                                }
                            } else {
                                DshToolRegistry.INSTANCE.clear(this.$fullName);
                            }
                            return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                        } catch (Throwable th6) {
                            th = th6;
                            Result.Companion companion10 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            String str110 = node2;
                            bridge3 = bridge;
                            rf5 = rf4;
                            node3 = str110;
                            str6 = this.$fullName;
                            context5 = this.$ctx;
                            thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                            if (thM13178exceptionOrNullimpl != null) {
                                obj2 = coroutine_suspended;
                                it5 = thM13178exceptionOrNullimpl;
                                this.L$0 = str6;
                                this.L$1 = context5;
                                this.L$2 = it5;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.label = 5;
                                if (bridge3.stop(this) == obj2) {
                                    return obj2;
                                }
                                str7 = str6;
                                context6 = context5;
                                DshHostManager.bridges.remove(str7);
                                return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                            }
                            st = (JSONObject) objM13175constructorimpl5;
                            missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                            requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                            state = st.optString("state");
                            strOptString = st.optString("error");
                            if (StringsKt.isBlank(strOptString)) {
                                strOptString = null;
                            }
                            error = strOptString;
                            DshHostManager dshHostManager5 = DshHostManager.INSTANCE;
                            Context context19 = this.$ctx;
                            String str111 = this.$fullName;
                            if (missing.isEmpty()) {
                                str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                            } else {
                                str8 = "";
                            }
                            obj3 = coroutine_suspended;
                            it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                            if (it6.isEmpty()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                it6 = null;
                            }
                            if (it6 != null) {
                                str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                            } else {
                                str9 = null;
                            }
                            if (str9 == null) {
                                str9 = "";
                            }
                            dshHostManager5.log(context19, str111, "宿主报告：" + state + str8 + str9);
                            imported = new ArrayList();
                            a = st.optJSONArray(Routes.SKILLS);
                            if (a != null) {
                                context7 = this.$ctx;
                                i = 0;
                                i2 = 0;
                                length = a.length();
                                while (i2 < length) {
                                    DshHostManager dshHostManager6 = DshHostManager.INSTANCE;
                                    int i5 = i;
                                    jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                    } else {
                                        a2 = null;
                                    }
                                    Iterable $this$forEach$iv2 = dshHostManager6.strings(a2);
                                    $i$f$forEach = 0;
                                    while (r15.hasNext()) {
                                        String inPath2 = (String) element$iv;
                                        int $i$f$forEach3 = $i$f$forEach;
                                        int i6 = length;
                                        RootfsManager rf7 = rf5;
                                        File hostDir2 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath2, charSequence));
                                        it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir2);
                                        if (it7 != null) {
                                            imported.add(it7);
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                        $i$f$forEach = $i$f$forEach3;
                                        length = i6;
                                        rf5 = rf7;
                                    }
                                    i2++;
                                    i = i5;
                                    a = a;
                                }
                                Unit unit4 = Unit.INSTANCE;
                            }
                            if (!imported.isEmpty()) {
                                DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                            }
                            if (state != null) {
                                switch (state.hashCode()) {
                                    case -1847233470:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (state.equals("SKILLS")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = imported;
                                            this.L$5 = null;
                                            this.label = 6;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested3 = requested;
                                            bridge4 = bridge3;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (imported.isEmpty()) {
                                                result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            } else {
                                                result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            }
                                        }
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 35394935:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (!state.equals("PENDING")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing3;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 7;
                                            if (bridge3.stop(this) == obj4) {
                                                missing3 = missing;
                                                return obj4;
                                            }
                                            missing3 = missing;
                                            requested4 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            st2 = st;
                                            result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        } else {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        }
                                        break;
                                    case 696544716:
                                        if (state.equals("BLOCKED")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = error;
                                            this.L$5 = null;
                                            this.label = 8;
                                            obj4 = obj3;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            error3 = error;
                                            bridge5 = bridge3;
                                            requested5 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge5;
                                            st2 = st;
                                        }
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 1925346054:
                                        if (state.equals("ACTIVE")) {
                                            result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                            st2 = st;
                                            obj4 = obj3;
                                        } else {
                                            error2 = error;
                                            obj4 = obj3;
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        }
                                        break;
                                    default:
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                }
                            } else {
                                error2 = error;
                                obj4 = obj3;
                                this.L$0 = node3;
                                this.L$1 = bridge3;
                                this.L$2 = st;
                                this.L$3 = missing;
                                this.L$4 = requested;
                                this.L$5 = error2;
                                this.L$6 = imported;
                                this.label = 9;
                                if (bridge3.stop(this) == obj4) {
                                    return obj4;
                                }
                                requested2 = requested;
                                missing2 = missing;
                                DshHostManager.bridges.remove(this.$fullName);
                                if (error2 == null) {
                                    str10 = "加载失败（见日志）";
                                } else {
                                    str10 = error2;
                                }
                                result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                st2 = st;
                            }
                            if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                                this.L$0 = st2;
                                this.L$1 = result;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 10;
                                if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                    return obj4;
                                }
                            } else {
                                DshToolRegistry.INSTANCE.clear(this.$fullName);
                            }
                            return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                        }
                        break;
                        break;
                    case 1:
                        $result2 = $result;
                        rf = (RootfsManager) this.L$5;
                        pkgName = (String) this.L$4;
                        pkg = (JSONObject) this.L$3;
                        local = (Local) this.L$2;
                        p = (InstalledPlugin) this.L$1;
                        $this$withContext = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        context = this.$ctx;
                        str = this.$fullName;
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            return DshHostManager.INSTANCE.fail(context, str, "沙箱启动失败：" + it.getMessage());
                        }
                        rf2 = rf;
                        pkgName2 = pkgName;
                        pkg2 = pkg;
                        local2 = local;
                        DshHostManager dshHostManager7 = DshHostManager.INSTANCE;
                        Context context110 = this.$ctx;
                        final String str112 = this.$fullName;
                        final Context context111 = this.$ctx;
                        this.L$0 = $this$withContext;
                        this.L$1 = p;
                        this.L$2 = local2;
                        this.L$3 = pkg2;
                        this.L$4 = pkgName2;
                        this.L$5 = rf2;
                        this.label = 2;
                        objEnsureNode = dshHostManager7.ensureNode(context110, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$4(str112, context111, (String) obj5);
                            }
                        }, this);
                        if (objEnsureNode == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pkg3 = pkg2;
                        local3 = local2;
                        p2 = p;
                        $this$withContext2 = $this$withContext;
                        rf3 = rf2;
                        $result3 = objEnsureNode;
                        node = (String) $result3;
                        if (node == null) {
                            DshHostManager dshHostManager8 = DshHostManager.INSTANCE;
                            Context context112 = this.$ctx;
                            String str113 = this.$fullName;
                            str4 = DshHostManager.nodeError;
                            if (str4 == null) {
                                str4 = "Node 22 安装失败";
                            }
                            return dshHostManager8.fail(context112, str113, str4);
                        }
                        invokeSuspend$prog(this.$fullName, this.$ctx, "准备宿主套件 …");
                        Context context113 = this.$ctx;
                        Result.Companion companion11 = Result.INSTANCE;
                        DshHostManager.INSTANCE.installKit(context113, rf3);
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                        context2 = this.$ctx;
                        str2 = this.$fullName;
                        it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                        if (it2 != null) {
                            return DshHostManager.INSTANCE.fail(context2, str2, "宿主套件安装失败：" + it2.getMessage());
                        }
                        profileIn = "/root/.mibot/dsh/p/" + p2.getId();
                        File profile2 = new File(rf3.getRootfsDir(), StringsKt.removePrefix(profileIn, (CharSequence) "/"));
                        $result4 = $result2;
                        charSequence = "/";
                        invokeSuspend$prog(this.$fullName, this.$ctx, "同步插件到 " + profileIn + " …");
                        Context context114 = this.$ctx;
                        Result.Companion companion12 = Result.INSTANCE;
                        File dest2 = new File(profile2, "node_modules/" + pkgName2);
                        FilesKt.deleteRecursively(dest2);
                        parentFile = dest2.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        FilesKt.copyRecursively$default(new File(p2.getDir()), dest2, true, null, 4, null);
                        new File(profile2, ".data").mkdirs();
                        File file2 = new File(profile2, "host.json");
                        obj = coroutine_suspended;
                        String string2 = new JSONObject().put("id", p2.getId()).put("pkg", pkgName2).put(Scopes.PROFILE, profileIn).put("dataDir", profileIn + "/.data").put("locale", DshHostManager.INSTANCE.appLocale(context114)).toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        FilesKt.writeText$default(file2, string2, null, 2, null);
                        objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
                        context3 = this.$ctx;
                        str3 = this.$fullName;
                        it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
                        if (it3 != null) {
                            return DshHostManager.INSTANCE.fail(context3, str3, "同步失败：" + it3.getMessage());
                        }
                        jSONObjectOptJSONObject = pkg3.optJSONObject("dependencies");
                        if (jSONObjectOptJSONObject != null) {
                            deps = null;
                        } else {
                            deps = null;
                        }
                        if (deps == null) {
                            deps = CollectionsKt.emptyList();
                        }
                        patch = local3.getPatch();
                        if (patch == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        }
                        coroutine_suspended = obj;
                        rf4 = rf3;
                        node2 = node;
                        $result5 = $result4;
                        invokeSuspend$prog(this.$fullName, this.$ctx, "启动 Node " + node2 + " 宿主 …");
                        statusLatch = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        String cmd2 = "cd " + DshHostManager.INSTANCE.shq(profileIn) + " && export HOME=" + DshHostManager.INSTANCE.shq(profileIn + "/.data/home") + " NODE_PATH=/root/.mibot/dsh/kit/node_modules LANG=C.UTF-8 && mkdir -p \"$HOME\" && exec node --import /root/.mibot/dsh/kit/bootstrap.mjs /root/.mibot/dsh/kit/host.mjs " + DshHostManager.INSTANCE.shq(profileIn + "/host.json");
                        final Context context115 = this.$ctx;
                        final String str114 = this.$fullName;
                        Result.Companion companion13 = Result.INSTANCE;
                        objM13175constructorimpl4 = Result.m13175constructorimpl(DshHostBridge.INSTANCE.spawn(context115, cmd2, new Function2() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$17(context115, str114, statusLatch, (String) obj5, (JSONObject) obj6);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$18(context115, str114, (String) obj5);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$19(str114, context115, statusLatch, ((Integer) obj5).intValue());
                            }
                        }));
                        context4 = this.$ctx;
                        str5 = this.$fullName;
                        it4 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                        if (it4 == null) {
                            return DshHostManager.INSTANCE.fail(context4, str5, "无法启动宿主：" + it4.getMessage());
                        }
                        bridge = (DshHostBridge) objM13175constructorimpl4;
                        DshHostManager.bridges.put(this.$fullName, bridge);
                        Result.Companion companion14 = Result.INSTANCE;
                        DshHostManager$startInner$2$st$1$1 dshHostManager$startInner$2$st$1$2 = new DshHostManager$startInner$2$st$1$1(statusLatch, null);
                        this.L$0 = p2;
                        this.L$1 = rf4;
                        this.L$2 = node2;
                        this.L$3 = bridge;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        objWithTimeout = TimeoutKt.withTimeout(90000L, dshHostManager$startInner$2$st$1$2, this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result8 = $result5;
                        $result5 = objWithTimeout;
                        bridge2 = bridge;
                        objM13175constructorimpl5 = Result.m13175constructorimpl((JSONObject) $result5);
                        $result5 = $result8;
                        rf5 = rf4;
                        node3 = node2;
                        bridge3 = bridge2;
                        str6 = this.$fullName;
                        context5 = this.$ctx;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                        if (thM13178exceptionOrNullimpl != null) {
                            obj2 = coroutine_suspended;
                            it5 = thM13178exceptionOrNullimpl;
                            this.L$0 = str6;
                            this.L$1 = context5;
                            this.L$2 = it5;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 5;
                            if (bridge3.stop(this) == obj2) {
                                return obj2;
                            }
                            str7 = str6;
                            context6 = context5;
                            DshHostManager.bridges.remove(str7);
                            return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                        }
                        st = (JSONObject) objM13175constructorimpl5;
                        missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                        requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                        state = st.optString("state");
                        strOptString = st.optString("error");
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        error = strOptString;
                        DshHostManager dshHostManager9 = DshHostManager.INSTANCE;
                        Context context116 = this.$ctx;
                        String str115 = this.$fullName;
                        if (missing.isEmpty()) {
                            str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                        } else {
                            str8 = "";
                        }
                        obj3 = coroutine_suspended;
                        it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                        if (it6.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            it6 = null;
                        }
                        if (it6 != null) {
                            str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            str9 = "";
                        }
                        dshHostManager9.log(context116, str115, "宿主报告：" + state + str8 + str9);
                        imported = new ArrayList();
                        a = st.optJSONArray(Routes.SKILLS);
                        if (a != null) {
                            context7 = this.$ctx;
                            i = 0;
                            i2 = 0;
                            length = a.length();
                            while (i2 < length) {
                                DshHostManager dshHostManager10 = DshHostManager.INSTANCE;
                                int i7 = i;
                                jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                if (jSONObjectOptJSONObject2 != null) {
                                    a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                } else {
                                    a2 = null;
                                }
                                Iterable $this$forEach$iv3 = dshHostManager10.strings(a2);
                                $i$f$forEach = 0;
                                while (r15.hasNext()) {
                                    String inPath3 = (String) element$iv;
                                    int $i$f$forEach4 = $i$f$forEach;
                                    int i8 = length;
                                    RootfsManager rf8 = rf5;
                                    File hostDir3 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath3, charSequence));
                                    it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir3);
                                    if (it7 != null) {
                                        imported.add(it7);
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    $i$f$forEach = $i$f$forEach4;
                                    length = i8;
                                    rf5 = rf8;
                                }
                                i2++;
                                i = i7;
                                a = a;
                            }
                            Unit unit6 = Unit.INSTANCE;
                        }
                        if (!imported.isEmpty()) {
                            DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                        }
                        if (state != null) {
                            switch (state.hashCode()) {
                                case -1847233470:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (state.equals("SKILLS")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = imported;
                                        this.L$5 = null;
                                        this.label = 6;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested3 = requested;
                                        bridge4 = bridge3;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (imported.isEmpty()) {
                                            result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        } else {
                                            result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        }
                                    }
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 35394935:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (!state.equals("PENDING")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing3;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 7;
                                        if (bridge3.stop(this) == obj4) {
                                            missing3 = missing;
                                            return obj4;
                                        }
                                        missing3 = missing;
                                        requested4 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        st2 = st;
                                        result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    } else {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                case 696544716:
                                    if (state.equals("BLOCKED")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = error;
                                        this.L$5 = null;
                                        this.label = 8;
                                        obj4 = obj3;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        error3 = error;
                                        bridge5 = bridge3;
                                        requested5 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        bridge3 = bridge5;
                                        st2 = st;
                                    }
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 1925346054:
                                    if (state.equals("ACTIVE")) {
                                        result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                        st2 = st;
                                        obj4 = obj3;
                                    } else {
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                default:
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                            }
                        } else {
                            error2 = error;
                            obj4 = obj3;
                            this.L$0 = node3;
                            this.L$1 = bridge3;
                            this.L$2 = st;
                            this.L$3 = missing;
                            this.L$4 = requested;
                            this.L$5 = error2;
                            this.L$6 = imported;
                            this.label = 9;
                            if (bridge3.stop(this) == obj4) {
                                return obj4;
                            }
                            requested2 = requested;
                            missing2 = missing;
                            DshHostManager.bridges.remove(this.$fullName);
                            if (error2 == null) {
                                str10 = "加载失败（见日志）";
                            } else {
                                str10 = error2;
                            }
                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            st2 = st;
                        }
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 2:
                        $result3 = $result;
                        RootfsManager rf9 = (RootfsManager) this.L$5;
                        pkgName2 = (String) this.L$4;
                        JSONObject pkg5 = (JSONObject) this.L$3;
                        Local local4 = (Local) this.L$2;
                        InstalledPlugin p3 = (InstalledPlugin) this.L$1;
                        CoroutineScope $this$withContext3 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result3);
                        rf3 = rf9;
                        pkg3 = pkg5;
                        local3 = local4;
                        p2 = p3;
                        $this$withContext2 = $this$withContext3;
                        $result2 = $result3;
                        node = (String) $result3;
                        if (node == null) {
                            DshHostManager dshHostManager11 = DshHostManager.INSTANCE;
                            Context context117 = this.$ctx;
                            String str116 = this.$fullName;
                            str4 = DshHostManager.nodeError;
                            if (str4 == null) {
                                str4 = "Node 22 安装失败";
                            }
                            return dshHostManager11.fail(context117, str116, str4);
                        }
                        invokeSuspend$prog(this.$fullName, this.$ctx, "准备宿主套件 …");
                        Context context118 = this.$ctx;
                        Result.Companion companion15 = Result.INSTANCE;
                        DshHostManager.INSTANCE.installKit(context118, rf3);
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                        context2 = this.$ctx;
                        str2 = this.$fullName;
                        it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                        if (it2 != null) {
                            return DshHostManager.INSTANCE.fail(context2, str2, "宿主套件安装失败：" + it2.getMessage());
                        }
                        profileIn = "/root/.mibot/dsh/p/" + p2.getId();
                        File profile3 = new File(rf3.getRootfsDir(), StringsKt.removePrefix(profileIn, (CharSequence) "/"));
                        $result4 = $result2;
                        charSequence = "/";
                        invokeSuspend$prog(this.$fullName, this.$ctx, "同步插件到 " + profileIn + " …");
                        Context context119 = this.$ctx;
                        Result.Companion companion16 = Result.INSTANCE;
                        File dest3 = new File(profile3, "node_modules/" + pkgName2);
                        FilesKt.deleteRecursively(dest3);
                        parentFile = dest3.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        FilesKt.copyRecursively$default(new File(p2.getDir()), dest3, true, null, 4, null);
                        new File(profile3, ".data").mkdirs();
                        File file3 = new File(profile3, "host.json");
                        obj = coroutine_suspended;
                        String string3 = new JSONObject().put("id", p2.getId()).put("pkg", pkgName2).put(Scopes.PROFILE, profileIn).put("dataDir", profileIn + "/.data").put("locale", DshHostManager.INSTANCE.appLocale(context119)).toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        FilesKt.writeText$default(file3, string3, null, 2, null);
                        objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
                        context3 = this.$ctx;
                        str3 = this.$fullName;
                        it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
                        if (it3 != null) {
                            return DshHostManager.INSTANCE.fail(context3, str3, "同步失败：" + it3.getMessage());
                        }
                        jSONObjectOptJSONObject = pkg3.optJSONObject("dependencies");
                        if (jSONObjectOptJSONObject != null) {
                            deps = null;
                        } else {
                            deps = null;
                        }
                        if (deps == null) {
                            deps = CollectionsKt.emptyList();
                        }
                        patch = local3.getPatch();
                        if (patch == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        }
                        coroutine_suspended = obj;
                        rf4 = rf3;
                        node2 = node;
                        $result5 = $result4;
                        invokeSuspend$prog(this.$fullName, this.$ctx, "启动 Node " + node2 + " 宿主 …");
                        statusLatch = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        String cmd3 = "cd " + DshHostManager.INSTANCE.shq(profileIn) + " && export HOME=" + DshHostManager.INSTANCE.shq(profileIn + "/.data/home") + " NODE_PATH=/root/.mibot/dsh/kit/node_modules LANG=C.UTF-8 && mkdir -p \"$HOME\" && exec node --import /root/.mibot/dsh/kit/bootstrap.mjs /root/.mibot/dsh/kit/host.mjs " + DshHostManager.INSTANCE.shq(profileIn + "/host.json");
                        final Context context1110 = this.$ctx;
                        final String str117 = this.$fullName;
                        Result.Companion companion17 = Result.INSTANCE;
                        objM13175constructorimpl4 = Result.m13175constructorimpl(DshHostBridge.INSTANCE.spawn(context1110, cmd3, new Function2() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$17(context1110, str117, statusLatch, (String) obj5, (JSONObject) obj6);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$18(context1110, str117, (String) obj5);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$19(str117, context1110, statusLatch, ((Integer) obj5).intValue());
                            }
                        }));
                        context4 = this.$ctx;
                        str5 = this.$fullName;
                        it4 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                        if (it4 == null) {
                            return DshHostManager.INSTANCE.fail(context4, str5, "无法启动宿主：" + it4.getMessage());
                        }
                        bridge = (DshHostBridge) objM13175constructorimpl4;
                        DshHostManager.bridges.put(this.$fullName, bridge);
                        Result.Companion companion18 = Result.INSTANCE;
                        DshHostManager$startInner$2$st$1$1 dshHostManager$startInner$2$st$1$3 = new DshHostManager$startInner$2$st$1$1(statusLatch, null);
                        this.L$0 = p2;
                        this.L$1 = rf4;
                        this.L$2 = node2;
                        this.L$3 = bridge;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        objWithTimeout = TimeoutKt.withTimeout(90000L, dshHostManager$startInner$2$st$1$3, this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result8 = $result5;
                        $result5 = objWithTimeout;
                        bridge2 = bridge;
                        objM13175constructorimpl5 = Result.m13175constructorimpl((JSONObject) $result5);
                        $result5 = $result8;
                        rf5 = rf4;
                        node3 = node2;
                        bridge3 = bridge2;
                        str6 = this.$fullName;
                        context5 = this.$ctx;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                        if (thM13178exceptionOrNullimpl != null) {
                            obj2 = coroutine_suspended;
                            it5 = thM13178exceptionOrNullimpl;
                            this.L$0 = str6;
                            this.L$1 = context5;
                            this.L$2 = it5;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 5;
                            if (bridge3.stop(this) == obj2) {
                                return obj2;
                            }
                            str7 = str6;
                            context6 = context5;
                            DshHostManager.bridges.remove(str7);
                            return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                        }
                        st = (JSONObject) objM13175constructorimpl5;
                        missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                        requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                        state = st.optString("state");
                        strOptString = st.optString("error");
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        error = strOptString;
                        DshHostManager dshHostManager12 = DshHostManager.INSTANCE;
                        Context context1111 = this.$ctx;
                        String str118 = this.$fullName;
                        if (missing.isEmpty()) {
                            str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                        } else {
                            str8 = "";
                        }
                        obj3 = coroutine_suspended;
                        it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                        if (it6.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            it6 = null;
                        }
                        if (it6 != null) {
                            str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            str9 = "";
                        }
                        dshHostManager12.log(context1111, str118, "宿主报告：" + state + str8 + str9);
                        imported = new ArrayList();
                        a = st.optJSONArray(Routes.SKILLS);
                        if (a != null) {
                            context7 = this.$ctx;
                            i = 0;
                            i2 = 0;
                            length = a.length();
                            while (i2 < length) {
                                DshHostManager dshHostManager13 = DshHostManager.INSTANCE;
                                int i9 = i;
                                jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                if (jSONObjectOptJSONObject2 != null) {
                                    a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                } else {
                                    a2 = null;
                                }
                                Iterable $this$forEach$iv4 = dshHostManager13.strings(a2);
                                $i$f$forEach = 0;
                                while (r15.hasNext()) {
                                    String inPath4 = (String) element$iv;
                                    int $i$f$forEach5 = $i$f$forEach;
                                    int i10 = length;
                                    RootfsManager rf10 = rf5;
                                    File hostDir4 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath4, charSequence));
                                    it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir4);
                                    if (it7 != null) {
                                        imported.add(it7);
                                        Unit unit7 = Unit.INSTANCE;
                                    }
                                    $i$f$forEach = $i$f$forEach5;
                                    length = i10;
                                    rf5 = rf10;
                                }
                                i2++;
                                i = i9;
                                a = a;
                            }
                            Unit unit8 = Unit.INSTANCE;
                        }
                        if (!imported.isEmpty()) {
                            DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                        }
                        if (state != null) {
                            switch (state.hashCode()) {
                                case -1847233470:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (state.equals("SKILLS")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = imported;
                                        this.L$5 = null;
                                        this.label = 6;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested3 = requested;
                                        bridge4 = bridge3;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (imported.isEmpty()) {
                                            result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        } else {
                                            result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        }
                                    }
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 35394935:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (!state.equals("PENDING")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing3;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 7;
                                        if (bridge3.stop(this) == obj4) {
                                            missing3 = missing;
                                            return obj4;
                                        }
                                        missing3 = missing;
                                        requested4 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        st2 = st;
                                        result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    } else {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                case 696544716:
                                    if (state.equals("BLOCKED")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = error;
                                        this.L$5 = null;
                                        this.label = 8;
                                        obj4 = obj3;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        error3 = error;
                                        bridge5 = bridge3;
                                        requested5 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        bridge3 = bridge5;
                                        st2 = st;
                                    }
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 1925346054:
                                    if (state.equals("ACTIVE")) {
                                        result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                        st2 = st;
                                        obj4 = obj3;
                                    } else {
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                default:
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                            }
                        } else {
                            error2 = error;
                            obj4 = obj3;
                            this.L$0 = node3;
                            this.L$1 = bridge3;
                            this.L$2 = st;
                            this.L$3 = missing;
                            this.L$4 = requested;
                            this.L$5 = error2;
                            this.L$6 = imported;
                            this.label = 9;
                            if (bridge3.stop(this) == obj4) {
                                return obj4;
                            }
                            requested2 = requested;
                            missing2 = missing;
                            DshHostManager.bridges.remove(this.$fullName);
                            if (error2 == null) {
                                str10 = "加载失败（见日志）";
                            } else {
                                str10 = error2;
                            }
                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            st2 = st;
                        }
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 3:
                        $result6 = $result;
                        profileIn2 = (String) this.L$4;
                        node2 = (String) this.L$3;
                        rf4 = (RootfsManager) this.L$2;
                        p2 = (InstalledPlugin) this.L$1;
                        ResultKt.throwOnFailure($result6);
                        charSequence = "/";
                        $result7 = $result6;
                        r = (ShellExecutor.ShellResult) $result6;
                        if (r.getExitCode() != 0) {
                            DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "依赖安装退出码 " + r.getExitCode() + "（继续尝试加载）");
                        }
                        profileIn = profileIn2;
                        $result5 = $result7;
                        invokeSuspend$prog(this.$fullName, this.$ctx, "启动 Node " + node2 + " 宿主 …");
                        statusLatch = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        String cmd4 = "cd " + DshHostManager.INSTANCE.shq(profileIn) + " && export HOME=" + DshHostManager.INSTANCE.shq(profileIn + "/.data/home") + " NODE_PATH=/root/.mibot/dsh/kit/node_modules LANG=C.UTF-8 && mkdir -p \"$HOME\" && exec node --import /root/.mibot/dsh/kit/bootstrap.mjs /root/.mibot/dsh/kit/host.mjs " + DshHostManager.INSTANCE.shq(profileIn + "/host.json");
                        final Context context1112 = this.$ctx;
                        final String str119 = this.$fullName;
                        Result.Companion companion19 = Result.INSTANCE;
                        objM13175constructorimpl4 = Result.m13175constructorimpl(DshHostBridge.INSTANCE.spawn(context1112, cmd4, new Function2() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$17(context1112, str119, statusLatch, (String) obj5, (JSONObject) obj6);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$18(context1112, str119, (String) obj5);
                            }
                        }, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$startInner$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return DshHostManager.C16272.invokeSuspend$lambda$20$lambda$19(str119, context1112, statusLatch, ((Integer) obj5).intValue());
                            }
                        }));
                        context4 = this.$ctx;
                        str5 = this.$fullName;
                        it4 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                        if (it4 == null) {
                            return DshHostManager.INSTANCE.fail(context4, str5, "无法启动宿主：" + it4.getMessage());
                        }
                        bridge = (DshHostBridge) objM13175constructorimpl4;
                        DshHostManager.bridges.put(this.$fullName, bridge);
                        Result.Companion companion110 = Result.INSTANCE;
                        DshHostManager$startInner$2$st$1$1 dshHostManager$startInner$2$st$1$4 = new DshHostManager$startInner$2$st$1$1(statusLatch, null);
                        this.L$0 = p2;
                        this.L$1 = rf4;
                        this.L$2 = node2;
                        this.L$3 = bridge;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 4;
                        objWithTimeout = TimeoutKt.withTimeout(90000L, dshHostManager$startInner$2$st$1$4, this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result8 = $result5;
                        $result5 = objWithTimeout;
                        bridge2 = bridge;
                        objM13175constructorimpl5 = Result.m13175constructorimpl((JSONObject) $result5);
                        $result5 = $result8;
                        rf5 = rf4;
                        node3 = node2;
                        bridge3 = bridge2;
                        str6 = this.$fullName;
                        context5 = this.$ctx;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                        if (thM13178exceptionOrNullimpl != null) {
                            obj2 = coroutine_suspended;
                            it5 = thM13178exceptionOrNullimpl;
                            this.L$0 = str6;
                            this.L$1 = context5;
                            this.L$2 = it5;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 5;
                            if (bridge3.stop(this) == obj2) {
                                return obj2;
                            }
                            str7 = str6;
                            context6 = context5;
                            DshHostManager.bridges.remove(str7);
                            return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                        }
                        st = (JSONObject) objM13175constructorimpl5;
                        missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                        requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                        state = st.optString("state");
                        strOptString = st.optString("error");
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        error = strOptString;
                        DshHostManager dshHostManager14 = DshHostManager.INSTANCE;
                        Context context1113 = this.$ctx;
                        String str1110 = this.$fullName;
                        if (missing.isEmpty()) {
                            str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                        } else {
                            str8 = "";
                        }
                        obj3 = coroutine_suspended;
                        it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                        if (it6.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            it6 = null;
                        }
                        if (it6 != null) {
                            str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            str9 = "";
                        }
                        dshHostManager14.log(context1113, str1110, "宿主报告：" + state + str8 + str9);
                        imported = new ArrayList();
                        a = st.optJSONArray(Routes.SKILLS);
                        if (a != null) {
                            context7 = this.$ctx;
                            i = 0;
                            i2 = 0;
                            length = a.length();
                            while (i2 < length) {
                                DshHostManager dshHostManager15 = DshHostManager.INSTANCE;
                                int i11 = i;
                                jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                if (jSONObjectOptJSONObject2 != null) {
                                    a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                } else {
                                    a2 = null;
                                }
                                Iterable $this$forEach$iv5 = dshHostManager15.strings(a2);
                                $i$f$forEach = 0;
                                while (r15.hasNext()) {
                                    String inPath5 = (String) element$iv;
                                    int $i$f$forEach6 = $i$f$forEach;
                                    int i12 = length;
                                    RootfsManager rf11 = rf5;
                                    File hostDir5 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath5, charSequence));
                                    it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir5);
                                    if (it7 != null) {
                                        imported.add(it7);
                                        Unit unit9 = Unit.INSTANCE;
                                    }
                                    $i$f$forEach = $i$f$forEach6;
                                    length = i12;
                                    rf5 = rf11;
                                }
                                i2++;
                                i = i11;
                                a = a;
                            }
                            Unit unit10 = Unit.INSTANCE;
                        }
                        if (!imported.isEmpty()) {
                            DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                        }
                        if (state != null) {
                            switch (state.hashCode()) {
                                case -1847233470:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (state.equals("SKILLS")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = imported;
                                        this.L$5 = null;
                                        this.label = 6;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested3 = requested;
                                        bridge4 = bridge3;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (imported.isEmpty()) {
                                            result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        } else {
                                            result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        }
                                    }
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 35394935:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (!state.equals("PENDING")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing3;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 7;
                                        if (bridge3.stop(this) == obj4) {
                                            missing3 = missing;
                                            return obj4;
                                        }
                                        missing3 = missing;
                                        requested4 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        st2 = st;
                                        result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    } else {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                case 696544716:
                                    if (state.equals("BLOCKED")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = error;
                                        this.L$5 = null;
                                        this.label = 8;
                                        obj4 = obj3;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        error3 = error;
                                        bridge5 = bridge3;
                                        requested5 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        bridge3 = bridge5;
                                        st2 = st;
                                    }
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 1925346054:
                                    if (state.equals("ACTIVE")) {
                                        result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                        st2 = st;
                                        obj4 = obj3;
                                    } else {
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                default:
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                            }
                        } else {
                            error2 = error;
                            obj4 = obj3;
                            this.L$0 = node3;
                            this.L$1 = bridge3;
                            this.L$2 = st;
                            this.L$3 = missing;
                            this.L$4 = requested;
                            this.L$5 = error2;
                            this.L$6 = imported;
                            this.label = 9;
                            if (bridge3.stop(this) == obj4) {
                                return obj4;
                            }
                            requested2 = requested;
                            missing2 = missing;
                            DshHostManager.bridges.remove(this.$fullName);
                            if (error2 == null) {
                                str10 = "加载失败（见日志）";
                            } else {
                                str10 = error2;
                            }
                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            st2 = st;
                        }
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 4:
                        $result5 = $result;
                        bridge = (DshHostBridge) this.L$3;
                        node2 = (String) this.L$2;
                        rf4 = (RootfsManager) this.L$1;
                        p2 = (InstalledPlugin) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result5);
                            charSequence = "/";
                            bridge2 = bridge;
                            $result8 = $result5;
                            objM13175constructorimpl5 = Result.m13175constructorimpl((JSONObject) $result5);
                            $result5 = $result8;
                            rf5 = rf4;
                            node3 = node2;
                            bridge3 = bridge2;
                        } catch (Throwable th7) {
                            th = th7;
                            charSequence = "/";
                            Result.Companion companion111 = Result.INSTANCE;
                            objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            String str1111 = node2;
                            bridge3 = bridge;
                            rf5 = rf4;
                            node3 = str1111;
                            str6 = this.$fullName;
                            context5 = this.$ctx;
                            thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                            if (thM13178exceptionOrNullimpl != null) {
                                obj2 = coroutine_suspended;
                                it5 = thM13178exceptionOrNullimpl;
                                this.L$0 = str6;
                                this.L$1 = context5;
                                this.L$2 = it5;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.label = 5;
                                if (bridge3.stop(this) == obj2) {
                                    return obj2;
                                }
                                str7 = str6;
                                context6 = context5;
                                DshHostManager.bridges.remove(str7);
                                return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                            }
                            st = (JSONObject) objM13175constructorimpl5;
                            missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                            requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                            state = st.optString("state");
                            strOptString = st.optString("error");
                            if (StringsKt.isBlank(strOptString)) {
                                strOptString = null;
                            }
                            error = strOptString;
                            DshHostManager dshHostManager16 = DshHostManager.INSTANCE;
                            Context context1114 = this.$ctx;
                            String str1112 = this.$fullName;
                            if (missing.isEmpty()) {
                                str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                            } else {
                                str8 = "";
                            }
                            obj3 = coroutine_suspended;
                            it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                            if (it6.isEmpty()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                it6 = null;
                            }
                            if (it6 != null) {
                                str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                            } else {
                                str9 = null;
                            }
                            if (str9 == null) {
                                str9 = "";
                            }
                            dshHostManager16.log(context1114, str1112, "宿主报告：" + state + str8 + str9);
                            imported = new ArrayList();
                            a = st.optJSONArray(Routes.SKILLS);
                            if (a != null) {
                                context7 = this.$ctx;
                                i = 0;
                                i2 = 0;
                                length = a.length();
                                while (i2 < length) {
                                    DshHostManager dshHostManager17 = DshHostManager.INSTANCE;
                                    int i13 = i;
                                    jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                    } else {
                                        a2 = null;
                                    }
                                    Iterable $this$forEach$iv6 = dshHostManager17.strings(a2);
                                    $i$f$forEach = 0;
                                    while (r15.hasNext()) {
                                        String inPath6 = (String) element$iv;
                                        int $i$f$forEach7 = $i$f$forEach;
                                        int i14 = length;
                                        RootfsManager rf12 = rf5;
                                        File hostDir6 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath6, charSequence));
                                        it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir6);
                                        if (it7 != null) {
                                            imported.add(it7);
                                            Unit unit11 = Unit.INSTANCE;
                                        }
                                        $i$f$forEach = $i$f$forEach7;
                                        length = i14;
                                        rf5 = rf12;
                                    }
                                    i2++;
                                    i = i13;
                                    a = a;
                                }
                                Unit unit12 = Unit.INSTANCE;
                            }
                            if (!imported.isEmpty()) {
                                DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                            }
                            if (state != null) {
                                switch (state.hashCode()) {
                                    case -1847233470:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (state.equals("SKILLS")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = imported;
                                            this.L$5 = null;
                                            this.label = 6;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested3 = requested;
                                            bridge4 = bridge3;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (imported.isEmpty()) {
                                                result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            } else {
                                                result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                                bridge3 = bridge4;
                                                st2 = st;
                                            }
                                        }
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 35394935:
                                        error2 = error;
                                        obj4 = obj3;
                                        if (!state.equals("PENDING")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing3;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 7;
                                            if (bridge3.stop(this) == obj4) {
                                                missing3 = missing;
                                                return obj4;
                                            }
                                            missing3 = missing;
                                            requested4 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            st2 = st;
                                            result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        } else {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        }
                                        break;
                                    case 696544716:
                                        if (state.equals("BLOCKED")) {
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = requested;
                                            this.L$4 = error;
                                            this.L$5 = null;
                                            this.label = 8;
                                            obj4 = obj3;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            error3 = error;
                                            bridge5 = bridge3;
                                            requested5 = requested;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge5;
                                            st2 = st;
                                        }
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                    case 1925346054:
                                        if (state.equals("ACTIVE")) {
                                            result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                            st2 = st;
                                            obj4 = obj3;
                                        } else {
                                            error2 = error;
                                            obj4 = obj3;
                                            this.L$0 = node3;
                                            this.L$1 = bridge3;
                                            this.L$2 = st;
                                            this.L$3 = missing;
                                            this.L$4 = requested;
                                            this.L$5 = error2;
                                            this.L$6 = imported;
                                            this.label = 9;
                                            if (bridge3.stop(this) == obj4) {
                                                return obj4;
                                            }
                                            requested2 = requested;
                                            missing2 = missing;
                                            DshHostManager.bridges.remove(this.$fullName);
                                            if (error2 == null) {
                                                str10 = "加载失败（见日志）";
                                            } else {
                                                str10 = error2;
                                            }
                                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            st2 = st;
                                        }
                                        break;
                                    default:
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                        break;
                                        break;
                                }
                            } else {
                                error2 = error;
                                obj4 = obj3;
                                this.L$0 = node3;
                                this.L$1 = bridge3;
                                this.L$2 = st;
                                this.L$3 = missing;
                                this.L$4 = requested;
                                this.L$5 = error2;
                                this.L$6 = imported;
                                this.label = 9;
                                if (bridge3.stop(this) == obj4) {
                                    return obj4;
                                }
                                requested2 = requested;
                                missing2 = missing;
                                DshHostManager.bridges.remove(this.$fullName);
                                if (error2 == null) {
                                    str10 = "加载失败（见日志）";
                                } else {
                                    str10 = error2;
                                }
                                result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                st2 = st;
                            }
                            if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                                this.L$0 = st2;
                                this.L$1 = result;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 10;
                                if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                    return obj4;
                                }
                            } else {
                                DshToolRegistry.INSTANCE.clear(this.$fullName);
                            }
                            return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                        }
                        str6 = this.$fullName;
                        context5 = this.$ctx;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                        if (thM13178exceptionOrNullimpl != null) {
                            obj2 = coroutine_suspended;
                            it5 = thM13178exceptionOrNullimpl;
                            this.L$0 = str6;
                            this.L$1 = context5;
                            this.L$2 = it5;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 5;
                            if (bridge3.stop(this) == obj2) {
                                return obj2;
                            }
                            str7 = str6;
                            context6 = context5;
                            DshHostManager.bridges.remove(str7);
                            return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                        }
                        st = (JSONObject) objM13175constructorimpl5;
                        missing = CollectionsKt.distinct(CollectionsKt.plus((Collection) DshHostManager.INSTANCE.strings(st.optJSONArray("missing")), (Iterable) DshHostManager.INSTANCE.strings(st.optJSONArray("missingPackages"))));
                        requested = DshHostManager.INSTANCE.strings(st.optJSONArray("requested"));
                        state = st.optString("state");
                        strOptString = st.optString("error");
                        if (StringsKt.isBlank(strOptString)) {
                            strOptString = null;
                        }
                        error = strOptString;
                        DshHostManager dshHostManager18 = DshHostManager.INSTANCE;
                        Context context1115 = this.$ctx;
                        String str1113 = this.$fullName;
                        if (missing.isEmpty()) {
                            str8 = " · 缺少 " + CollectionsKt.joinToString$default(missing, null, null, null, 0, null, null, 63, null);
                        } else {
                            str8 = "";
                        }
                        obj3 = coroutine_suspended;
                        it6 = DshHostManager.INSTANCE.strings(st.optJSONArray("degraded"));
                        if (it6.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            it6 = null;
                        }
                        if (it6 != null) {
                            str9 = " · 部分可用（界面服务空实现：" + CollectionsKt.joinToString$default(it6, null, null, null, 0, null, null, 63, null) + "）";
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            str9 = "";
                        }
                        dshHostManager18.log(context1115, str1113, "宿主报告：" + state + str8 + str9);
                        imported = new ArrayList();
                        a = st.optJSONArray(Routes.SKILLS);
                        if (a != null) {
                            context7 = this.$ctx;
                            i = 0;
                            i2 = 0;
                            length = a.length();
                            while (i2 < length) {
                                DshHostManager dshHostManager19 = DshHostManager.INSTANCE;
                                int i15 = i;
                                jSONObjectOptJSONObject2 = a.optJSONObject(i2);
                                if (jSONObjectOptJSONObject2 != null) {
                                    a2 = jSONObjectOptJSONObject2.optJSONArray("entries");
                                } else {
                                    a2 = null;
                                }
                                Iterable $this$forEach$iv7 = dshHostManager19.strings(a2);
                                $i$f$forEach = 0;
                                while (r15.hasNext()) {
                                    String inPath7 = (String) element$iv;
                                    int $i$f$forEach8 = $i$f$forEach;
                                    int i16 = length;
                                    RootfsManager rf13 = rf5;
                                    File hostDir7 = new File(rf5.getRootfsDir(), StringsKt.removePrefix(inPath7, charSequence));
                                    it7 = DshHostManager.INSTANCE.importSkill(context7, p2, hostDir7);
                                    if (it7 != null) {
                                        imported.add(it7);
                                        Unit unit13 = Unit.INSTANCE;
                                    }
                                    $i$f$forEach = $i$f$forEach8;
                                    length = i16;
                                    rf5 = rf13;
                                }
                                i2++;
                                i = i15;
                                a = a;
                            }
                            Unit unit14 = Unit.INSTANCE;
                        }
                        if (!imported.isEmpty()) {
                            DshHostManager.INSTANCE.log(this.$ctx, this.$fullName, "已导入技能：" + CollectionsKt.joinToString$default(imported, null, null, null, 0, null, null, 63, null));
                        }
                        if (state != null) {
                            switch (state.hashCode()) {
                                case -1847233470:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (state.equals("SKILLS")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = imported;
                                        this.L$5 = null;
                                        this.label = 6;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested3 = requested;
                                        bridge4 = bridge3;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (imported.isEmpty()) {
                                            result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        } else {
                                            result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                            bridge3 = bridge4;
                                            st2 = st;
                                        }
                                    }
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 35394935:
                                    error2 = error;
                                    obj4 = obj3;
                                    if (!state.equals("PENDING")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing3;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 7;
                                        if (bridge3.stop(this) == obj4) {
                                            missing3 = missing;
                                            return obj4;
                                        }
                                        missing3 = missing;
                                        requested4 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        st2 = st;
                                        result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    } else {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                case 696544716:
                                    if (state.equals("BLOCKED")) {
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = requested;
                                        this.L$4 = error;
                                        this.L$5 = null;
                                        this.label = 8;
                                        obj4 = obj3;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        error3 = error;
                                        bridge5 = bridge3;
                                        requested5 = requested;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        bridge3 = bridge5;
                                        st2 = st;
                                    }
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                                case 1925346054:
                                    if (state.equals("ACTIVE")) {
                                        result = new HostResult(DebugCoroutineInfoImplKt.RUNNING, CollectionsKt.emptyList(), requested, null, imported, node3, DshHostManager.INSTANCE.now(), DshHostManager.INSTANCE.strings(st.optJSONArray("degraded")));
                                        st2 = st;
                                        obj4 = obj3;
                                    } else {
                                        error2 = error;
                                        obj4 = obj3;
                                        this.L$0 = node3;
                                        this.L$1 = bridge3;
                                        this.L$2 = st;
                                        this.L$3 = missing;
                                        this.L$4 = requested;
                                        this.L$5 = error2;
                                        this.L$6 = imported;
                                        this.label = 9;
                                        if (bridge3.stop(this) == obj4) {
                                            return obj4;
                                        }
                                        requested2 = requested;
                                        missing2 = missing;
                                        DshHostManager.bridges.remove(this.$fullName);
                                        if (error2 == null) {
                                            str10 = "加载失败（见日志）";
                                        } else {
                                            str10 = error2;
                                        }
                                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                        st2 = st;
                                    }
                                    break;
                                default:
                                    error2 = error;
                                    obj4 = obj3;
                                    this.L$0 = node3;
                                    this.L$1 = bridge3;
                                    this.L$2 = st;
                                    this.L$3 = missing;
                                    this.L$4 = requested;
                                    this.L$5 = error2;
                                    this.L$6 = imported;
                                    this.label = 9;
                                    if (bridge3.stop(this) == obj4) {
                                        return obj4;
                                    }
                                    requested2 = requested;
                                    missing2 = missing;
                                    DshHostManager.bridges.remove(this.$fullName);
                                    if (error2 == null) {
                                        str10 = "加载失败（见日志）";
                                    } else {
                                        str10 = error2;
                                    }
                                    result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                                    st2 = st;
                                    break;
                                    break;
                            }
                        } else {
                            error2 = error;
                            obj4 = obj3;
                            this.L$0 = node3;
                            this.L$1 = bridge3;
                            this.L$2 = st;
                            this.L$3 = missing;
                            this.L$4 = requested;
                            this.L$5 = error2;
                            this.L$6 = imported;
                            this.label = 9;
                            if (bridge3.stop(this) == obj4) {
                                return obj4;
                            }
                            requested2 = requested;
                            missing2 = missing;
                            DshHostManager.bridges.remove(this.$fullName);
                            if (error2 == null) {
                                str10 = "加载失败（见日志）";
                            } else {
                                str10 = error2;
                            }
                            result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            st2 = st;
                        }
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 5:
                        it5 = (Throwable) this.L$2;
                        context6 = (Context) this.L$1;
                        str7 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        DshHostManager.bridges.remove(str7);
                        return DshHostManager.INSTANCE.fail(context6, str7, "宿主未返回状态：" + it5.getMessage());
                    case 6:
                        imported = (List) this.L$4;
                        requested3 = (List) this.L$3;
                        JSONObject st3 = (JSONObject) this.L$2;
                        bridge4 = (DshHostBridge) this.L$1;
                        String node4 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        node3 = node4;
                        st = st3;
                        obj4 = coroutine_suspended;
                        DshHostManager.bridges.remove(this.$fullName);
                        if (imported.isEmpty()) {
                            result = new HostResult("FAILED", CollectionsKt.emptyList(), requested3, "没有可导入的 SKILL.md", CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            bridge3 = bridge4;
                            st2 = st;
                        } else {
                            result = new HostResult("SKILLS", CollectionsKt.emptyList(), requested3, null, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                            bridge3 = bridge4;
                            st2 = st;
                        }
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 7:
                        imported = (List) this.L$6;
                        error2 = (String) this.L$5;
                        List requested6 = (List) this.L$4;
                        missing3 = (List) this.L$3;
                        st = (JSONObject) this.L$2;
                        bridge3 = (DshHostBridge) this.L$1;
                        node3 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        obj4 = coroutine_suspended;
                        requested4 = requested6;
                        DshHostManager.bridges.remove(this.$fullName);
                        st2 = st;
                        result = new HostResult("PENDING", missing3, requested4, error2, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 8:
                        error3 = (String) this.L$4;
                        requested5 = (List) this.L$3;
                        JSONObject st4 = (JSONObject) this.L$2;
                        bridge5 = (DshHostBridge) this.L$1;
                        String node5 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        node3 = node5;
                        st = st4;
                        obj4 = coroutine_suspended;
                        DshHostManager.bridges.remove(this.$fullName);
                        result = new HostResult("BLOCKED", CollectionsKt.emptyList(), requested5, error3, CollectionsKt.emptyList(), node3, DshHostManager.INSTANCE.now(), null, 128, null);
                        bridge3 = bridge5;
                        st2 = st;
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 9:
                        imported = (List) this.L$6;
                        error2 = (String) this.L$5;
                        List requested7 = (List) this.L$4;
                        List missing4 = (List) this.L$3;
                        st = (JSONObject) this.L$2;
                        bridge3 = (DshHostBridge) this.L$1;
                        node3 = (String) this.L$0;
                        ResultKt.throwOnFailure($result);
                        requested2 = requested7;
                        missing2 = missing4;
                        obj4 = coroutine_suspended;
                        DshHostManager.bridges.remove(this.$fullName);
                        if (error2 == null) {
                            str10 = "加载失败（见日志）";
                        } else {
                            str10 = error2;
                        }
                        result = new HostResult("FAILED", missing2, requested2, str10, imported, node3, DshHostManager.INSTANCE.now(), null, 128, null);
                        st2 = st;
                        if (Intrinsics.areEqual(result.getState(), DebugCoroutineInfoImplKt.RUNNING)) {
                            this.L$0 = st2;
                            this.L$1 = result;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 10;
                            if (DshHostManager.INSTANCE.seedTools(this.$fullName, bridge3, this) == obj4) {
                                return obj4;
                            }
                        } else {
                            DshToolRegistry.INSTANCE.clear(this.$fullName);
                        }
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    case 10:
                        result = (HostResult) this.L$1;
                        st2 = (JSONObject) this.L$0;
                        ResultKt.throwOnFailure($result);
                        return DshHostManager.INSTANCE.finish(this.$ctx, this.$fullName, result, DshHostManager.INSTANCE.strings(st2.optJSONArray(RootControl.KEY_COMMANDS)));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th8) {
                Result.Companion companion20 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th8));
            }
        }

        private static final void invokeSuspend$prog(String $fullName, Context $ctx, String s) {
            DshHostManager.INSTANCE.setLive($fullName, new Live(Phase.PREPARING, s, null, 4, null));
            DshHostManager.INSTANCE.log($ctx, $fullName, s);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(String $fullName, Context $ctx, String it) {
            invokeSuspend$prog($fullName, $ctx, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$9(String it) {
            Intrinsics.checkNotNull(it);
            return StringsKt.startsWith$default(it, "@deepseek-ai/", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$10(Context $ctx, String $fullName, String it) {
            DshHostManager.INSTANCE.log($ctx, $fullName, "npm: " + it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final Unit invokeSuspend$lambda$20$lambda$17(Context $ctx, String $fullName, CompletableDeferred $statusLatch, String m, JSONObject params) {
            ArrayList arrayListEmptyList;
            DshCommandSpec dshCommandSpec;
            switch (m.hashCode()) {
                case -1818071452:
                    if (m.equals("tools/change")) {
                        DshToolRegistry.updateTools$default(DshToolRegistry.INSTANCE, $fullName, DshToolSpec.INSTANCE.listFrom(params != null ? params.optJSONArray("tools") : null), null, 4, null);
                    }
                    break;
                case -892481550:
                    if (m.equals(NotificationCompat.CATEGORY_STATUS) && params != null) {
                        if (!Intrinsics.areEqual(params.optString("phase"), RemoteStatus.STARTING)) {
                            $statusLatch.complete(params);
                        }
                        JSONArray a = params.optJSONArray(RootControl.KEY_COMMANDS);
                        if (a != null) {
                            int length = a.length();
                            ArrayList arrayList = new ArrayList(length);
                            for (int it = 0; it < length; it++) {
                                arrayList.add(a.optString(it));
                            }
                            arrayListEmptyList = arrayList;
                        } else {
                            arrayListEmptyList = CollectionsKt.emptyList();
                        }
                        List cmds = arrayListEmptyList;
                        Live it2 = (Live) ((Map) DshHostManager._live.getValue()).get($fullName);
                        if (it2 != null && it2.getPhase() == Phase.RUNNING) {
                            DshHostManager.INSTANCE.setLive($fullName, Live.copy$default(it2, null, null, cmds, 3, null));
                        }
                        if (DshHostManager.bridges.containsKey($fullName) && Intrinsics.areEqual(params.optString("phase"), "loaded")) {
                            Iterable $this$associateBy$iv = DshToolRegistry.INSTANCE.commandsOf($fullName);
                            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                            for (Object element$iv$iv : $this$associateBy$iv) {
                                destination$iv$iv.put(((DshCommandSpec) element$iv$iv).getName(), element$iv$iv);
                            }
                            DshToolRegistry dshToolRegistry = DshToolRegistry.INSTANCE;
                            List $this$filter$iv = cmds;
                            Collection destination$iv$iv2 = new ArrayList();
                            for (Object element$iv$iv2 : $this$filter$iv) {
                                String it3 = (String) element$iv$iv2;
                                Intrinsics.checkNotNull(it3);
                                if (!StringsKt.isBlank(it3)) {
                                    destination$iv$iv2.add(element$iv$iv2);
                                }
                            }
                            Iterable $this$map$iv = (List) destination$iv$iv2;
                            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                String it4 = (String) item$iv$iv;
                                DshCommandSpec dshCommandSpec2 = (DshCommandSpec) destination$iv$iv.get(it4);
                                if (dshCommandSpec2 == null) {
                                    Intrinsics.checkNotNull(it4);
                                    dshCommandSpec = new DshCommandSpec(it4, null, 2, null);
                                } else {
                                    dshCommandSpec = dshCommandSpec2;
                                }
                                destination$iv$iv3.add(dshCommandSpec);
                                $this$map$iv = $this$map$iv;
                            }
                            DshToolRegistry.updateCommands$default(dshToolRegistry, $fullName, (List) destination$iv$iv3, null, 4, null);
                        }
                    }
                    break;
                case 107332:
                    if (m.equals("log")) {
                        DshHostManager.INSTANCE.log($ctx, $fullName, "[" + (params != null ? params.optString("level") : null) + "] " + (params != null ? params.optString(HintConstants.AUTOFILL_HINT_NAME) : null) + ": " + (params != null ? params.optString("text") : null));
                    }
                    break;
                case 99162322:
                    if (m.equals("hello")) {
                        DshHostManager.INSTANCE.log($ctx, $fullName, "宿主就绪：Node " + (params != null ? params.optString("node") : null) + " · cordis " + (params != null ? params.optString("cordis") : null));
                    }
                    break;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$20$lambda$18(Context $ctx, String $fullName, String it) {
            DshHostManager.INSTANCE.log($ctx, $fullName, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$20$lambda$19(String $fullName, Context $ctx, CompletableDeferred $statusLatch, int code) {
            DshHostManager.bridges.remove($fullName);
            DshToolRegistry.INSTANCE.clear($fullName);
            DshHostManager.INSTANCE.log($ctx, $fullName, "宿主进程退出（" + code + "）");
            $statusLatch.completeExceptionally(new IllegalStateException("宿主进程退出（" + code + "）"));
            Live cur = (Live) ((Map) DshHostManager._live.getValue()).get($fullName);
            if ((cur != null ? cur.getPhase() : null) == Phase.RUNNING) {
                DshHostManager.INSTANCE.setLive($fullName, new Live(code == 0 ? Phase.IDLE : Phase.FAILED, null, null, 6, null));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object startInner(Context ctx, String fullName, Continuation<? super HostResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16272(ctx, fullName, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 A[Catch: all -> 0x00ee, TryCatch #5 {all -> 0x00ee, blocks: (B:29:0x00d2, B:31:0x00d6, B:33:0x00db, B:25:0x00c5), top: B:76:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:42:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0174  */
    /* JADX WARN: Code duplicated, block: B:52:0x017e A[Catch: all -> 0x0196, TryCatch #3 {all -> 0x0196, blocks: (B:50:0x017a, B:52:0x017e, B:54:0x0183, B:46:0x016d), top: B:72:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0182  */
    /* JADX WARN: Code duplicated, block: B:63:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object seedTools(String fullName, DshHostBridge bridge, Continuation<? super Unit> continuation) {
        C16251 c16251;
        JSONArray jSONArray;
        String fullName2;
        DshHostBridge bridge2;
        DshHostManager dshHostManager;
        String fullName3;
        DshHostBridge bridge3;
        DshHostManager dshHostManager2;
        Object objRequest$default;
        String str;
        DshToolSpec.Companion companion;
        DshToolRegistry dshToolRegistry;
        Object objM13175constructorimpl;
        String fullName4;
        Throwable it;
        String fullName5;
        DshToolRegistry dshToolRegistry2;
        DshCommandSpec.Companion companion2;
        String fullName6;
        Object objRequest$default2;
        String str2;
        DshCommandSpec.Companion companion3;
        DshToolRegistry dshToolRegistry3;
        JSONArray jSONArray2;
        Object objM13175constructorimpl2;
        Throwable it2;
        JSONArray jSONArray3;
        if (continuation instanceof C16251) {
            c16251 = (C16251) continuation;
            if ((c16251.label & Integer.MIN_VALUE) != 0) {
                c16251.label -= Integer.MIN_VALUE;
            } else {
                c16251 = new C16251(continuation);
            }
        } else {
            c16251 = new C16251(continuation);
        }
        C16251 c16252 = c16251;
        Object $result = c16252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16252.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    DshHostManager dshHostManager3 = this;
                    DshToolRegistry dshToolRegistry4 = DshToolRegistry.INSTANCE;
                    DshToolSpec.Companion companion5 = DshToolSpec.INSTANCE;
                    c16252.L$0 = this;
                    c16252.L$1 = fullName;
                    c16252.L$2 = bridge;
                    c16252.L$3 = companion5;
                    c16252.L$4 = fullName;
                    c16252.L$5 = dshToolRegistry4;
                    c16252.label = 1;
                    fullName3 = fullName;
                    bridge3 = bridge;
                    dshHostManager2 = this;
                    jSONArray = null;
                    try {
                        objRequest$default = DshHostBridge.request$default(bridge, "tools.list", null, 10000L, c16252, 2, null);
                        if (objRequest$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = fullName3;
                        companion = companion5;
                        dshToolRegistry = dshToolRegistry4;
                        if (objRequest$default instanceof JSONArray) {
                            jSONArray2 = (JSONArray) objRequest$default;
                        } else {
                            jSONArray2 = jSONArray;
                        }
                        DshToolRegistry.updateTools$default(dshToolRegistry, str, companion.listFrom(jSONArray2), null, 4, null);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        fullName4 = fullName3;
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.w(TAG, "tools.list " + fullName4 + ": " + it.getMessage());
                        }
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            dshToolRegistry2 = DshToolRegistry.INSTANCE;
                            companion2 = DshCommandSpec.INSTANCE;
                            c16252.L$0 = fullName4;
                            c16252.L$1 = companion2;
                            c16252.L$2 = fullName4;
                            c16252.L$3 = dshToolRegistry2;
                            c16252.L$4 = jSONArray;
                            c16252.L$5 = jSONArray;
                            c16252.label = 2;
                            fullName6 = fullName4;
                            try {
                                objRequest$default2 = DshHostBridge.request$default(bridge3, "commands.list", null, 10000L, c16252, 2, null);
                                if (objRequest$default2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                str2 = fullName6;
                                companion3 = companion2;
                                dshToolRegistry3 = dshToolRegistry2;
                                if (objRequest$default2 instanceof JSONArray) {
                                    jSONArray3 = (JSONArray) objRequest$default2;
                                } else {
                                    jSONArray3 = jSONArray;
                                }
                                DshToolRegistry.updateCommands$default(dshToolRegistry3, str2, companion3.listFrom(jSONArray3), null, 4, null);
                                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                                fullName5 = fullName6;
                                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                if (it2 != null) {
                                    Log.w(TAG, "commands.list " + fullName5 + ": " + it2.getMessage());
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                fullName5 = fullName6;
                                Result.Companion companion7 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fullName5 = fullName4;
                            Result.Companion companion8 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fullName2 = fullName3;
                        bridge2 = bridge3;
                        dshHostManager = dshHostManager2;
                        Result.Companion companion9 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        bridge3 = bridge2;
                        fullName4 = fullName2;
                        dshHostManager2 = dshHostManager;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    jSONArray = null;
                    fullName2 = fullName;
                    bridge2 = bridge;
                    dshHostManager = this;
                    Result.Companion companion10 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    bridge3 = bridge2;
                    fullName4 = fullName2;
                    dshHostManager2 = dshHostManager;
                }
                break;
            case 1:
                DshToolRegistry dshToolRegistry5 = (DshToolRegistry) c16252.L$5;
                String str3 = (String) c16252.L$4;
                DshToolSpec.Companion companion11 = (DshToolSpec.Companion) c16252.L$3;
                bridge2 = (DshHostBridge) c16252.L$2;
                fullName2 = (String) c16252.L$1;
                dshHostManager = (DshHostManager) c16252.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    bridge3 = bridge2;
                    fullName3 = fullName2;
                    dshHostManager2 = dshHostManager;
                    jSONArray = null;
                    companion = companion11;
                    str = str3;
                    dshToolRegistry = dshToolRegistry5;
                    objRequest$default = $result;
                    if (objRequest$default instanceof JSONArray) {
                        jSONArray2 = (JSONArray) objRequest$default;
                    } else {
                        jSONArray2 = jSONArray;
                    }
                    DshToolRegistry.updateTools$default(dshToolRegistry, str, companion.listFrom(jSONArray2), null, 4, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    fullName4 = fullName3;
                } catch (Throwable th5) {
                    th = th5;
                    jSONArray = null;
                    Result.Companion companion12 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    bridge3 = bridge2;
                    fullName4 = fullName2;
                    dshHostManager2 = dshHostManager;
                }
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.w(TAG, "tools.list " + fullName4 + ": " + it.getMessage());
                }
                Result.Companion companion13 = Result.INSTANCE;
                dshToolRegistry2 = DshToolRegistry.INSTANCE;
                companion2 = DshCommandSpec.INSTANCE;
                c16252.L$0 = fullName4;
                c16252.L$1 = companion2;
                c16252.L$2 = fullName4;
                c16252.L$3 = dshToolRegistry2;
                c16252.L$4 = jSONArray;
                c16252.L$5 = jSONArray;
                c16252.label = 2;
                fullName6 = fullName4;
                objRequest$default2 = DshHostBridge.request$default(bridge3, "commands.list", null, 10000L, c16252, 2, null);
                if (objRequest$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = fullName6;
                companion3 = companion2;
                dshToolRegistry3 = dshToolRegistry2;
                if (objRequest$default2 instanceof JSONArray) {
                    jSONArray3 = (JSONArray) objRequest$default2;
                } else {
                    jSONArray3 = jSONArray;
                }
                DshToolRegistry.updateCommands$default(dshToolRegistry3, str2, companion3.listFrom(jSONArray3), null, 4, null);
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                fullName5 = fullName6;
                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                if (it2 != null) {
                    Log.w(TAG, "commands.list " + fullName5 + ": " + it2.getMessage());
                }
                return Unit.INSTANCE;
            case 2:
                DshToolRegistry dshToolRegistry6 = (DshToolRegistry) c16252.L$3;
                String str4 = (String) c16252.L$2;
                DshCommandSpec.Companion companion14 = (DshCommandSpec.Companion) c16252.L$1;
                fullName5 = (String) c16252.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    fullName6 = fullName5;
                    jSONArray = null;
                    companion3 = companion14;
                    str2 = str4;
                    dshToolRegistry3 = dshToolRegistry6;
                    objRequest$default2 = $result;
                    if (objRequest$default2 instanceof JSONArray) {
                        jSONArray3 = (JSONArray) objRequest$default2;
                    } else {
                        jSONArray3 = jSONArray;
                    }
                    DshToolRegistry.updateCommands$default(dshToolRegistry3, str2, companion3.listFrom(jSONArray3), null, 4, null);
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                    fullName5 = fullName6;
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion15 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                if (it2 != null) {
                    Log.w(TAG, "commands.list " + fullName5 + ": " + it2.getMessage());
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object webUrl(String fullName, Continuation<? super String> continuation) {
        C16281 c16281;
        Object objM13175constructorimpl;
        JSONObject st;
        int port;
        Object objRequest;
        if (continuation instanceof C16281) {
            c16281 = (C16281) continuation;
            if ((c16281.label & Integer.MIN_VALUE) != 0) {
                c16281.label -= Integer.MIN_VALUE;
            } else {
                c16281 = new C16281(continuation);
            }
        } else {
            c16281 = new C16281(continuation);
        }
        Object $result = c16281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16281.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DshHostBridge b = bridges.get(fullName);
                    if (b != null) {
                        if (!b.isAlive()) {
                            b = null;
                        }
                        if (b != null) {
                            Result.Companion companion = Result.INSTANCE;
                            DshHostManager dshHostManager = this;
                            c16281.label = 1;
                            objRequest = b.request(NotificationCompat.CATEGORY_STATUS, null, 5000L, c16281);
                            if (objRequest == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return null;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objRequest = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl(objRequest instanceof JSONObject ? (JSONObject) objRequest : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject st2 = (JSONObject) objM13175constructorimpl;
        if (st2 == null || (st = st2.optJSONObject(WebToolKt.WEB)) == null || (port = st.optInt("port")) <= 0) {
            return null;
        }
        return "http://127.0.0.1:" + port + "/";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object executeTool(String fullName, String tool, JSONObject args, String callId, long timeoutMs, Continuation<? super JSONObject> continuation) throws Exception {
        C16211 c16211;
        Object objRequest;
        if (continuation instanceof C16211) {
            c16211 = (C16211) continuation;
            if ((c16211.label & Integer.MIN_VALUE) != 0) {
                c16211.label -= Integer.MIN_VALUE;
            } else {
                c16211 = new C16211(continuation);
            }
        } else {
            c16211 = new C16211(continuation);
        }
        Object $result = c16211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DshHostBridge it = bridges.get(fullName);
                if (it != null) {
                    DshHostBridge b = it.isAlive() ? it : null;
                    if (b != null) {
                        JSONObject params = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, tool).put("args", args).put("timeoutMs", timeoutMs);
                        if (callId != null) {
                            params.put("callId", callId);
                        }
                        c16211.label = 1;
                        objRequest = b.request("tools.execute", params, timeoutMs + ((long) 5000), c16211);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                throw new IllegalStateException("插件未运行");
            case 1:
                ResultKt.throwOnFailure($result);
                objRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject jSONObject = objRequest instanceof JSONObject ? (JSONObject) objRequest : null;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("output", "宿主没有返回结果");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: stop-0E7RQCE, reason: not valid java name */
    public final Object m9958stop0E7RQCE(Context ctx, String fullName, Continuation<? super Result<Unit>> continuation) {
        DshHostManager$stop$1 dshHostManager$stop$1;
        Object objWithContext;
        if (continuation instanceof DshHostManager$stop$1) {
            dshHostManager$stop$1 = (DshHostManager$stop$1) continuation;
            if ((dshHostManager$stop$1.label & Integer.MIN_VALUE) != 0) {
                dshHostManager$stop$1.label -= Integer.MIN_VALUE;
            } else {
                dshHostManager$stop$1 = new DshHostManager$stop$1(this, continuation);
            }
        } else {
            dshHostManager$stop$1 = new DshHostManager$stop$1(this, continuation);
        }
        Object $result = dshHostManager$stop$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (dshHostManager$stop$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                DshHostManager$stop$2 dshHostManager$stop$2 = new DshHostManager$stop$2(fullName, ctx, null);
                dshHostManager$stop$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, dshHostManager$stop$2, dshHostManager$stop$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostManager$forget$2, reason: invalid class name */
    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager$forget$2", f = "DshHost.kt", i = {0}, l = {434}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $fullName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fullName = str;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$fullName, this.$ctx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0065  */
        /* JADX WARN: Code duplicated, block: B:26:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0073  */
        /* JADX WARN: Code duplicated, block: B:31:0x0076  */
        /* JADX WARN: Code duplicated, block: B:35:0x0089  */
        /* JADX WARN: Code duplicated, block: B:38:0x009b A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:36:0x0090, B:38:0x009b, B:40:0x00a2), top: B:55:0x0090 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:48:0x00c3 A[Catch: all -> 0x00ed, TryCatch #2 {all -> 0x00ed, blocks: (B:46:0x00b4, B:48:0x00c3, B:49:0x00e6), top: B:59:0x00b4 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            InstalledPlugin p;
            HostResult host;
            Iterable iterableEmptyList;
            Context context;
            RootfsManager rf;
            String id;
            SkillRepository skillRepositorySkillRepo;
            Unit unit;
            Unit unit2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                        String str = this.$fullName;
                        Result.Companion companion = Result.INSTANCE;
                        DshHostBridge dshHostBridge = (DshHostBridge) DshHostManager.bridges.remove(str);
                        if (dshHostBridge != null) {
                            this.L$0 = $this$withContext;
                            this.label = 1;
                            if (dshHostBridge.stop(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.m13175constructorimpl(unit2);
                        DshToolRegistry.INSTANCE.clear(this.$fullName);
                        p = PluginStore.INSTANCE.get(this.$ctx, this.$fullName);
                        if (p == null) {
                            return Unit.INSTANCE;
                        }
                        host = p.getHost();
                        if (host != null) {
                            iterableEmptyList = host.getSkills();
                        } else {
                            iterableEmptyList = null;
                        }
                        if (iterableEmptyList == null) {
                            iterableEmptyList = CollectionsKt.emptyList();
                        }
                        Iterable $this$forEach$iv = iterableEmptyList;
                        context = this.$ctx;
                        for (Object element$iv : $this$forEach$iv) {
                            id = (String) element$iv;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                skillRepositorySkillRepo = DshHostManager.INSTANCE.skillRepo(context);
                                if (skillRepositorySkillRepo != null) {
                                    skillRepositorySkillRepo.delete(id);
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m13175constructorimpl(unit);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Context context2 = this.$ctx;
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            rf = RootfsManager.INSTANCE.getInstance(context2);
                            if (rf.isInstalled()) {
                                FilesKt.deleteRecursively(new File(rf.getRootfsDir(), "root/.mibot/dsh/p/" + p.getId()));
                            }
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                        DshHostManager._live.setValue(MapsKt.minus((Map<? extends String, ? extends V>) DshHostManager._live.getValue(), this.$fullName));
                        DshHostManager.INSTANCE.clearLog(this.$ctx, this.$fullName);
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        unit2 = Unit.INSTANCE;
                        Result.m13175constructorimpl(unit2);
                        DshToolRegistry.INSTANCE.clear(this.$fullName);
                        p = PluginStore.INSTANCE.get(this.$ctx, this.$fullName);
                        if (p == null) {
                            return Unit.INSTANCE;
                        }
                        host = p.getHost();
                        if (host != null) {
                            iterableEmptyList = host.getSkills();
                        } else {
                            iterableEmptyList = null;
                        }
                        if (iterableEmptyList == null) {
                            iterableEmptyList = CollectionsKt.emptyList();
                        }
                        Iterable $this$forEach$iv2 = iterableEmptyList;
                        context = this.$ctx;
                        while (r6.hasNext()) {
                            id = (String) element$iv;
                            Result.Companion companion6 = Result.INSTANCE;
                            skillRepositorySkillRepo = DshHostManager.INSTANCE.skillRepo(context);
                            if (skillRepositorySkillRepo != null) {
                                skillRepositorySkillRepo.delete(id);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m13175constructorimpl(unit);
                        }
                        Context context3 = this.$ctx;
                        Result.Companion companion7 = Result.INSTANCE;
                        rf = RootfsManager.INSTANCE.getInstance(context3);
                        if (rf.isInstalled()) {
                            FilesKt.deleteRecursively(new File(rf.getRootfsDir(), "root/.mibot/dsh/p/" + p.getId()));
                        }
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        DshHostManager._live.setValue(MapsKt.minus((Map<? extends String, ? extends V>) DshHostManager._live.getValue(), this.$fullName));
                        DshHostManager.INSTANCE.clearLog(this.$ctx, this.$fullName);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    public final Object forget(Context ctx, String fullName, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(fullName, ctx, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object runCommand$default(DshHostManager dshHostManager, String str, String str2, JSONObject jSONObject, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            jSONObject = new JSONObject();
        }
        return dshHostManager.runCommand(str, str2, jSONObject, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object runCommand(String fullName, String name, JSONObject args, Continuation<? super String> continuation) throws Exception {
        C16241 c16241;
        Object r;
        Object r2;
        if (continuation instanceof C16241) {
            c16241 = (C16241) continuation;
            if ((c16241.label & Integer.MIN_VALUE) != 0) {
                c16241.label -= Integer.MIN_VALUE;
            } else {
                c16241 = new C16241(continuation);
            }
        } else {
            c16241 = new C16241(continuation);
        }
        Object $result = c16241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16241.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DshHostBridge b = bridges.get(fullName);
                if (b == null) {
                    throw new IllegalStateException("插件未运行");
                }
                JSONObject jSONObjectPut = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, name).put("args", args);
                c16241.label = 1;
                r = b.request("commands.run", jSONObjectPut, 60000L, c16241);
                if (r == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                r = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (r == null || (r2 = r.toString()) == null) ? "（无返回）" : r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ HostResult finish$default(DshHostManager dshHostManager, Context context, String str, HostResult hostResult, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return dshHostManager.finish(context, str, hostResult, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    public final HostResult finish(Context ctx, String fullName, final HostResult r, List<String> commands) {
        final Phase phase;
        switch (r.getState()) {
            case "RUNNING":
            case "SKILLS":
                phase = Phase.RUNNING;
                break;
            case "PENDING":
                phase = Phase.PENDING;
                break;
            case "BLOCKED":
                phase = Phase.BLOCKED;
                break;
            default:
                phase = Phase.FAILED;
                break;
        }
        Phase phase2 = phase;
        setLive(fullName, new Live(phase2, null, commands, 2, null));
        PluginStore.INSTANCE.update(ctx, fullName, new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DshHostManager.finish$lambda$19(phase, r, (InstalledPlugin) obj);
            }
        });
        Feed.INSTANCE.m9856pluginHostStateBWLJW6A(ctx, fullName, r.getState(), r.getError());
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstalledPlugin finish$lambda$19(Phase $phase, HostResult $r, InstalledPlugin it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginStatus pluginStatus = $phase == Phase.RUNNING ? PluginStatus.RUNNING : PluginStatus.IDLE;
        String state = $r.getState();
        if (Intrinsics.areEqual(state, "SKILLS")) {
            str = "运行中 · 已导入 " + $r.getSkills().size() + " 个技能";
        } else {
            Intrinsics.areEqual(state, DebugCoroutineInfoImplKt.RUNNING);
            str = null;
        }
        return it.copy((7039 & 1) != 0 ? it.fullName : null, (7039 & 2) != 0 ? it.id : null, (7039 & 4) != 0 ? it.installedAt : 0L, (7039 & 8) != 0 ? it.pushedAt : 0L, (7039 & 16) != 0 ? it.ref : null, (7039 & 32) != 0 ? it.dir : null, (7039 & 64) != 0 ? it.sizeBytes : 0L, (7039 & 128) != 0 ? it.status : pluginStatus, (7039 & 256) != 0 ? it.perms : null, (7039 & 512) != 0 ? it.conversion : null, (7039 & 1024) != 0 ? it.note : str, (7039 & 2048) != 0 ? it.host : $r, (7039 & 4096) != 0 ? it.toolPolicy : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostResult fail(Context ctx, String fullName, String why) {
        log(ctx, fullName, "失败：" + why);
        return finish$default(this, ctx, fullName, new HostResult("FAILED", CollectionsKt.emptyList(), CollectionsKt.emptyList(), why, CollectionsKt.emptyList(), nodeVersion, now(), null, 128, null), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:112:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x0170 A[Catch: all -> 0x025f, TRY_LEAVE, TryCatch #13 {all -> 0x025f, blocks: (B:58:0x0168, B:60:0x0170), top: B:132:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e9 A[Catch: all -> 0x0241, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0241, blocks: (B:73:0x01e9, B:76:0x01f1, B:78:0x01ff), top: B:111:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01f1 A[Catch: all -> 0x0241, TRY_ENTER, TryCatch #2 {all -> 0x0241, blocks: (B:73:0x01e9, B:76:0x01f1, B:78:0x01ff), top: B:111:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #2 {all -> 0x0241, blocks: (B:73:0x01e9, B:76:0x01f1, B:78:0x01ff), top: B:111:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0222  */
    public final Object ensureNode(Context ctx, Function1<? super String, Unit> function1, Continuation<? super String> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        Function1<? super String, Unit> function2;
        Context ctx2;
        int $i$f$withLock;
        int i;
        String str;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv2;
        Function1<? super String, Unit> function3;
        Context ctx3;
        Object objExecute;
        final Function1<? super String, Unit> function4;
        Mutex $this$withLock_u24default$iv3;
        Context ctx4;
        Pair<String, Integer> pairEnsureNode$lambda$23$parse;
        Object owner$iv3;
        Object obj;
        Context ctx5;
        Mutex $this$withLock_u24default$iv4;
        Object objExecute2;
        Mutex $this$withLock_u24default$iv5;
        ShellExecutor.ShellResult r;
        Mutex $this$withLock_u24default$iv6;
        Object objExecute3;
        int i2;
        Mutex $this$withLock_u24default$iv7;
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
        Object obj2 = null;
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withLock_u24default$iv = nodeLock;
                owner$iv = null;
                anonymousClass2.L$0 = ctx;
                anonymousClass2.L$1 = function1;
                anonymousClass2.L$2 = $this$withLock_u24default$iv;
                anonymousClass2.label = 1;
                if ($this$withLock_u24default$iv.lock(null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function2 = function1;
                ctx2 = ctx;
                $i$f$withLock = 0;
                i = 0;
                try {
                    str = nodeVersion;
                    if (str != null) {
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return str;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv2 = owner$iv;
                    try {
                        nodeError = null;
                        ShellExecutor shellExecutor = ShellExecutor.INSTANCE;
                        anonymousClass2.L$0 = ctx2;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv2;
                        anonymousClass2.label = 2;
                        function3 = function2;
                        ctx3 = ctx2;
                        try {
                            objExecute = shellExecutor.execute(ctx2, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                            if (objExecute == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            function4 = function3;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                            ctx4 = ctx3;
                            try {
                                pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute).getOutput());
                                try {
                                    if (pairEnsureNode$lambda$23$parse != null) {
                                        try {
                                            if (pairEnsureNode$lambda$23$parse.getSecond().intValue() >= 22) {
                                                owner$iv3 = owner$iv2;
                                                obj = null;
                                            }
                                            try {
                                                if (pairEnsureNode$lambda$23$parse == null) {
                                                    nodeError = "沙箱里没有可用的 node";
                                                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                                                    return obj;
                                                }
                                                if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                                                    nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                                                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                                                    return obj;
                                                }
                                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                                try {
                                                    nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                                                    String first = pairEnsureNode$lambda$23$parse.getFirst();
                                                    $this$withLock_u24default$iv7.unlock(owner$iv3);
                                                    return first;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    owner$iv = owner$iv3;
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv7;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                owner$iv = owner$iv3;
                                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                            owner$iv = owner$iv2;
                                        }
                                    }
                                    objExecute2 = shellExecutor.execute(ctx4, "apk add --no-cache --progress nodejs 2>&1", (16 & 4) != 0 ? 600000L : 600000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : function1, anonymousClass2);
                                    if (objExecute2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    obj2 = owner$iv2;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                                    try {
                                        r = (ShellExecutor.ShellResult) objExecute2;
                                        if (r.getExitCode() != 0) {
                                            nodeError = "apk add nodejs 失败（退出码 " + r.getExitCode() + "）：" + StringsKt.takeLast(StringsKt.trim((CharSequence) r.getOutput()).toString(), 200);
                                            $this$withLock_u24default$iv5.unlock(obj2);
                                            return obj;
                                        }
                                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                        owner$iv2 = obj2;
                                        try {
                                            ShellExecutor shellExecutor2 = ShellExecutor.INSTANCE;
                                            anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                            anonymousClass2.L$1 = obj;
                                            anonymousClass2.label = 4;
                                            $this$withLock_u24default$iv4 = $this$withLock_u24default$iv6;
                                            objExecute3 = shellExecutor2.execute(ctx5, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                                            if (objExecute3 == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            i2 = i;
                                            obj2 = owner$iv2;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                            try {
                                                pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute3).getOutput());
                                                Object obj3 = obj2;
                                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                                                owner$iv3 = obj3;
                                                if (pairEnsureNode$lambda$23$parse == null) {
                                                    nodeError = "沙箱里没有可用的 node";
                                                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                                                    return obj;
                                                }
                                                if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                                                    nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                                                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                                                    return obj;
                                                }
                                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                                nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                                                String first2 = pairEnsureNode$lambda$23$parse.getFirst();
                                                $this$withLock_u24default$iv7.unlock(owner$iv3);
                                                return first2;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                owner$iv = obj2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            owner$iv = owner$iv2;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv5;
                                        owner$iv = obj2;
                                    }
                                    $this$withLock_u24default$iv.unlock(owner$iv);
                                    throw th;
                                } catch (Throwable th7) {
                                    th = th7;
                                    owner$iv = owner$iv2;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                }
                                function4.invoke("首次使用：在沙箱安装 Node 22（约 17 MB）…");
                                ShellExecutor shellExecutor3 = ShellExecutor.INSTANCE;
                                Function1 function5 = new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return DshHostManager.ensureNode$lambda$23$lambda$22(function4, (String) obj4);
                                    }
                                };
                                anonymousClass2.L$0 = ctx4;
                                anonymousClass2.L$1 = $this$withLock_u24default$iv3;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.label = 3;
                                obj = null;
                                ctx5 = ctx4;
                                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                            } catch (Throwable th8) {
                                th = th8;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            owner$iv = owner$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$2;
                Function1<? super String, Unit> function6 = (Function1) anonymousClass2.L$1;
                Context ctx6 = (Context) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                $i$f$withLock = 0;
                function2 = function6;
                ctx2 = ctx6;
                owner$iv = null;
                i = 0;
                str = nodeVersion;
                if (str != null) {
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return str;
                }
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                owner$iv2 = owner$iv;
                nodeError = null;
                ShellExecutor shellExecutor4 = ShellExecutor.INSTANCE;
                anonymousClass2.L$0 = ctx2;
                anonymousClass2.L$1 = function2;
                anonymousClass2.L$2 = $this$withLock_u24default$iv2;
                anonymousClass2.label = 2;
                function3 = function2;
                ctx3 = ctx2;
                objExecute = shellExecutor4.execute(ctx2, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function4 = function3;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                ctx4 = ctx3;
                pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute).getOutput());
                if (pairEnsureNode$lambda$23$parse != null) {
                    if (pairEnsureNode$lambda$23$parse.getSecond().intValue() >= 22) {
                        owner$iv3 = owner$iv2;
                        obj = null;
                    }
                    if (pairEnsureNode$lambda$23$parse == null) {
                        nodeError = "沙箱里没有可用的 node";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                        nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                    nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                    String first3 = pairEnsureNode$lambda$23$parse.getFirst();
                    $this$withLock_u24default$iv7.unlock(owner$iv3);
                    return first3;
                }
                function4.invoke("首次使用：在沙箱安装 Node 22（约 17 MB）…");
                ShellExecutor shellExecutor5 = ShellExecutor.INSTANCE;
                Function1 function7 = new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return DshHostManager.ensureNode$lambda$23$lambda$22(function4, (String) obj4);
                    }
                };
                anonymousClass2.L$0 = ctx4;
                anonymousClass2.L$1 = $this$withLock_u24default$iv3;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 3;
                obj = null;
                ctx5 = ctx4;
                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                objExecute2 = shellExecutor5.execute(ctx4, "apk add --no-cache --progress nodejs 2>&1", (16 & 4) != 0 ? 600000L : 600000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : function7, anonymousClass2);
                if (objExecute2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = owner$iv2;
                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                r = (ShellExecutor.ShellResult) objExecute2;
                if (r.getExitCode() != 0) {
                    nodeError = "apk add nodejs 失败（退出码 " + r.getExitCode() + "）：" + StringsKt.takeLast(StringsKt.trim((CharSequence) r.getOutput()).toString(), 200);
                    $this$withLock_u24default$iv5.unlock(obj2);
                    return obj;
                }
                $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                owner$iv2 = obj2;
                ShellExecutor shellExecutor6 = ShellExecutor.INSTANCE;
                anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                anonymousClass2.L$1 = obj;
                anonymousClass2.label = 4;
                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv6;
                objExecute3 = shellExecutor6.execute(ctx5, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                if (objExecute3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i;
                obj2 = owner$iv2;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute3).getOutput());
                Object obj4 = obj2;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                owner$iv3 = obj4;
                if (pairEnsureNode$lambda$23$parse == null) {
                    nodeError = "沙箱里没有可用的 node";
                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                    return obj;
                }
                if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                    nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                    return obj;
                }
                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                String first4 = pairEnsureNode$lambda$23$parse.getFirst();
                $this$withLock_u24default$iv7.unlock(owner$iv3);
                return first4;
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            case 2:
                owner$iv = null;
                Mutex $this$withLock_u24default$iv8 = (Mutex) anonymousClass2.L$2;
                Function1<? super String, Unit> function8 = (Function1) anonymousClass2.L$1;
                Context ctx7 = (Context) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    $i$f$withLock = 0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv8;
                    function4 = function8;
                    ctx4 = ctx7;
                    objExecute = $result;
                    pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute).getOutput());
                    if (pairEnsureNode$lambda$23$parse != null) {
                        if (pairEnsureNode$lambda$23$parse.getSecond().intValue() >= 22) {
                            owner$iv3 = owner$iv2;
                            obj = null;
                        }
                        if (pairEnsureNode$lambda$23$parse == null) {
                            nodeError = "沙箱里没有可用的 node";
                            $this$withLock_u24default$iv3.unlock(owner$iv3);
                            return obj;
                        }
                        if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                            nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                            $this$withLock_u24default$iv3.unlock(owner$iv3);
                            return obj;
                        }
                        $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                        nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                        String first5 = pairEnsureNode$lambda$23$parse.getFirst();
                        $this$withLock_u24default$iv7.unlock(owner$iv3);
                        return first5;
                    }
                    function4.invoke("首次使用：在沙箱安装 Node 22（约 17 MB）…");
                    ShellExecutor shellExecutor7 = ShellExecutor.INSTANCE;
                    Function1 function9 = new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return DshHostManager.ensureNode$lambda$23$lambda$22(function4, (String) obj5);
                        }
                    };
                    anonymousClass2.L$0 = ctx4;
                    anonymousClass2.L$1 = $this$withLock_u24default$iv3;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 3;
                    obj = null;
                    ctx5 = ctx4;
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                    objExecute2 = shellExecutor7.execute(ctx4, "apk add --no-cache --progress nodejs 2>&1", (16 & 4) != 0 ? 600000L : 600000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : function9, anonymousClass2);
                    if (objExecute2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = owner$iv2;
                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                    r = (ShellExecutor.ShellResult) objExecute2;
                    if (r.getExitCode() != 0) {
                        nodeError = "apk add nodejs 失败（退出码 " + r.getExitCode() + "）：" + StringsKt.takeLast(StringsKt.trim((CharSequence) r.getOutput()).toString(), 200);
                        $this$withLock_u24default$iv5.unlock(obj2);
                        return obj;
                    }
                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                    owner$iv2 = obj2;
                    ShellExecutor shellExecutor8 = ShellExecutor.INSTANCE;
                    anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                    anonymousClass2.L$1 = obj;
                    anonymousClass2.label = 4;
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv6;
                    objExecute3 = shellExecutor8.execute(ctx5, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    obj2 = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute3).getOutput());
                    Object obj5 = obj2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    owner$iv3 = obj5;
                    if (pairEnsureNode$lambda$23$parse == null) {
                        nodeError = "沙箱里没有可用的 node";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                        nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                    nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                    String first6 = pairEnsureNode$lambda$23$parse.getFirst();
                    $this$withLock_u24default$iv7.unlock(owner$iv3);
                    return first6;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                } catch (Throwable th12) {
                    th = th12;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv8;
                }
                break;
            case 3:
                $this$withLock_u24default$iv5 = (Mutex) anonymousClass2.L$1;
                Context ctx8 = (Context) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    $i$f$withLock = 0;
                    ctx5 = ctx8;
                    obj = null;
                    objExecute2 = $result;
                    r = (ShellExecutor.ShellResult) objExecute2;
                    if (r.getExitCode() != 0) {
                        nodeError = "apk add nodejs 失败（退出码 " + r.getExitCode() + "）：" + StringsKt.takeLast(StringsKt.trim((CharSequence) r.getOutput()).toString(), 200);
                        $this$withLock_u24default$iv5.unlock(obj2);
                        return obj;
                    }
                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                    owner$iv2 = obj2;
                    ShellExecutor shellExecutor9 = ShellExecutor.INSTANCE;
                    anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                    anonymousClass2.L$1 = obj;
                    anonymousClass2.label = 4;
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv6;
                    objExecute3 = shellExecutor9.execute(ctx5, "node --version 2>/dev/null", (16 & 4) != 0 ? 600000L : 30000L, (16 & 8) != 0 ? MapsKt.emptyMap() : null, (16 & 16) != 0 ? null : null, anonymousClass2);
                    if (objExecute3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    obj2 = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute3).getOutput());
                    Object obj6 = obj2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    owner$iv3 = obj6;
                    if (pairEnsureNode$lambda$23$parse == null) {
                        nodeError = "沙箱里没有可用的 node";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                        nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                    nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                    String first7 = pairEnsureNode$lambda$23$parse.getFirst();
                    $this$withLock_u24default$iv7.unlock(owner$iv3);
                    return first7;
                } catch (Throwable th13) {
                    th = th13;
                    owner$iv = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv5;
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            case 4:
                i2 = 0;
                $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    obj = null;
                    objExecute3 = $result;
                    pairEnsureNode$lambda$23$parse = ensureNode$lambda$23$parse(((ShellExecutor.ShellResult) objExecute3).getOutput());
                    Object obj7 = obj2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    owner$iv3 = obj7;
                    if (pairEnsureNode$lambda$23$parse == null) {
                        nodeError = "沙箱里没有可用的 node";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    if (pairEnsureNode$lambda$23$parse.getSecond().intValue() < 22) {
                        nodeError = "沙箱的 Node 版本 " + ((Object) pairEnsureNode$lambda$23$parse.getFirst()) + " 太旧（需要 ≥ 22）";
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return obj;
                    }
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                    nodeVersion = pairEnsureNode$lambda$23$parse.getFirst();
                    String first8 = pairEnsureNode$lambda$23$parse.getFirst();
                    $this$withLock_u24default$iv7.unlock(owner$iv3);
                    return first8;
                } catch (Throwable th14) {
                    th = th14;
                    owner$iv = null;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final Pair<String, Integer> ensureNode$lambda$23$parse(String out) {
        MatchResult it = Regex.find$default(new Regex("v(\\d+)\\.(\\d+)\\.(\\d+)"), out, 0, 2, null);
        if (it != null) {
            return TuplesKt.to(StringsKt.removePrefix(it.getValue(), (CharSequence) "v"), Integer.valueOf(Integer.parseInt(it.getGroupValues().get(1))));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureNode$lambda$23$lambda$22(Function1 $progress, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        String l = StringsKt.trim((CharSequence) line).toString();
        if (l.length() > 0) {
            $progress.invoke("安装 Node：" + StringsKt.takeLast(l, 60));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installKit(Context ctx, RootfsManager rf) throws IOException {
        Object objM13175constructorimpl;
        File dest = new File(rf.getRootfsDir(), StringsKt.removePrefix(KIT_IN, (CharSequence) "/"));
        File stamp = new File(dest, ".mibot-kit-stamp");
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager dshHostManager = this;
            InputStream inputStreamOpen = ctx.getAssets().open("mibot/dsh-host/package.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)).hashCode()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 0;
        }
        String want = "11:" + objM13175constructorimpl;
        if (stamp.isFile() && Intrinsics.areEqual(FilesKt.readText$default(stamp, null, 1, null), want) && new File(dest, "host.mjs").isFile()) {
            return;
        }
        FilesKt.deleteRecursively(dest);
        dest.mkdirs();
        copyAssets(ctx, KIT_ASSET, dest);
        FilesKt.writeText$default(stamp, want, null, 2, null);
    }

    private final void copyAssets(Context ctx, String path, File dest) throws IOException {
        String[] kids = ctx.getAssets().list(path);
        if (kids == null) {
            kids = new String[0];
        }
        if (!(kids.length == 0)) {
            dest.mkdirs();
            for (String str : kids) {
                INSTANCE.copyAssets(ctx, path + "/" + str, new File(dest, str));
            }
            return;
        }
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        InputStream inputStreamOpen = ctx.getAssets().open(path);
        try {
            InputStream i = inputStreamOpen;
            FileOutputStream fileOutputStream = new FileOutputStream(dest);
            try {
                FileOutputStream o = fileOutputStream;
                Intrinsics.checkNotNull(i);
                ByteStreamsKt.copyTo$default(i, o, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpen, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SkillRepository skillRepo(Context ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager dshHostManager = this;
            Context applicationContext = ctx.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
            objM13175constructorimpl = Result.m13175constructorimpl(((MinisApp) applicationContext).getSkillRepository());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (SkillRepository) objM13175constructorimpl;
    }

    public final String importSkill(Context ctx, InstalledPlugin p, File dir) {
        String md;
        Object objM13175constructorimpl;
        String str;
        final File dir2 = dir;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(dir2, "dir");
        SkillRepository repo = skillRepo(ctx);
        if (repo == null) {
            return null;
        }
        String str2 = "SKILL.md";
        File it = new File(dir2, "SKILL.md");
        if (!it.isFile()) {
            it = null;
        }
        if (it == null || (md = FilesKt.readText$default(it, null, 1, null)) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager dshHostManager = this;
            objM13175constructorimpl = Result.m13175constructorimpl(repo.importFromContent(md, SkillRepository.ImportSource.URL, "https://github.com/" + p.getFullName()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 != null) {
            Log.w(TAG, "skill import: " + it2.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        SkillRepository.Skill skill = (SkillRepository.Skill) objM13175constructorimpl;
        if (skill == null) {
            return null;
        }
        long budget = 20971520;
        Sequence $this$forEach$iv = FilesKt.walkTopDown(dir).onEnter(new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DshHostManager.importSkill$lambda$32(dir2, (File) obj));
            }
        });
        for (Object element$iv : $this$forEach$iv) {
            File f = (File) element$iv;
            if (!f.isFile() || Intrinsics.areEqual(f.getName(), str2)) {
                str = str2;
            } else {
                String name = f.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                str = str2;
                if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null) && f.length() <= 2097152 && f.length() <= budget) {
                    String rel = FilesKt.relativeTo(f, dir2).getPath();
                    Intrinsics.checkNotNull(rel);
                    if (!StringsKt.contains$default((CharSequence) rel, (CharSequence) "..", false, 2, (Object) null)) {
                        DshHostManager dshHostManager2 = INSTANCE;
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            File out = new File(repo.skillFileHostPath(skill.getId(), rel));
                            File parentFile = out.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FilesKt.copyTo$default(f, out, true, 0, 4, null);
                            budget -= f.length();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                }
            }
            dir2 = dir;
            str2 = str;
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            DshHostManager dshHostManager3 = this;
            repo.setEnabled(skill.getId(), true);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return skill.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean importSkill$lambda$32(File $dir, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it, $dir)) {
            String name = it.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, ".", false, 2, (Object) null) || Intrinsics.areEqual(it.getName(), "node_modules")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String appLocale(Context ctx) {
        Object objM13175constructorimpl;
        String languageTag;
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostManager dshHostManager = this;
            Locale l = ctx.getResources().getConfiguration().getLocales().get(0);
            if (Intrinsics.areEqual(l.getLanguage(), "zh")) {
                languageTag = (Intrinsics.areEqual(l.getCountry(), "TW") || Intrinsics.areEqual(l.getCountry(), "HK") || Intrinsics.areEqual(l.getScript(), "Hant")) ? "zh-TW" : "zh-CN";
            } else {
                languageTag = l.toLanguageTag();
            }
            objM13175constructorimpl = Result.m13175constructorimpl(languageTag);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? "zh-CN" : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> strings(JSONArray $this$strings) {
        if ($this$strings == null) {
            return CollectionsKt.emptyList();
        }
        int length = $this$strings.length();
        ArrayList arrayList = new ArrayList(length);
        for (int it = 0; it < length; it++) {
            arrayList.add($this$strings.optString(it));
        }
        ArrayList $this$filter$iv = arrayList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            Intrinsics.checkNotNull(it2);
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shq(String s) {
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long now() {
        return System.currentTimeMillis();
    }
}
