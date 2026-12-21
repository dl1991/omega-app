package com.openminis.app.sandbox;

import android.content.Context;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PersistentShell.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\n\b\u0007\u0018\u0000 F2\u00020\u0001:\u0002FGB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\b\u0010 \u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0006\u0010(\u001a\u00020\u0005J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u000bH\u0002J$\u00100\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00052\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d02H\u0002J\u0018\u00103\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002JD\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&052\u0006\u00106\u001a\u00020\u00052\b\b\u0002\u00107\u001a\u0002082\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0018\u000102H\u0086@¢\u0006\u0002\u0010:J2\u0010;\u001a\u00020\u001d2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050>H\u0086@¢\u0006\u0002\u0010?J0\u0010B\u001a\u00020\u001d2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050>H\u0082@¢\u0006\u0002\u0010?J\u000e\u0010C\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ\u0006\u0010D\u001a\u00020\u0014J\u0006\u0010E\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00060\"j\u0002`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00060\"j\u0002`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010*\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010&@BX\u0086\u000e¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050>X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/openminis/app/sandbox/PersistentShell;", "", "context", "Landroid/content/Context;", "sessionId", "", "sessionBindMounts", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", "process", "Ljava/lang/Process;", "stdinWriter", "Ljava/io/BufferedWriter;", "isStarting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingCallback", "Lcom/openminis/app/sandbox/PersistentShell$CommandCallback;", "carryOver", "setsidAvailable", "", "stripControlMarkers", "text", "marker", "isAlive", "()Z", "debugBindMount", "linuxPath", "ensureStarted", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useNoSeccomp", "startProcess", "outputHead", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "outputTail", "outputTotal", "", "appendTail", "deathTail", "value", "lastExitCode", "getLastExitCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "readLoop", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "feedLines", "callback", "Lkotlin/Function1;", "parseExitCode", "executeCommand", "Lkotlin/Pair;", DshToolRegistry.COMMAND_TOOL, "timeout", "", "lineCallback", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyEnvironment", "envVars", "previousKeys", "", "(Ljava/util/Map;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pendingEnv", "pendingEnvPreviousKeys", "writeEnvironment", "replayEnvironmentIfAny", "interruptForeground", "stop", "Companion", "CommandCallback", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersistentShell {
    private static final int MARKER_CARRY = 96;
    private static final int OUTPUT_HEAD_MAX = 1024;
    private static final int OUTPUT_TAIL_MAX = 2048;
    private static final String TAG = "PersistentShell";
    private String carryOver;
    private final Context context;
    private final AtomicBoolean isStarting;
    private volatile Integer lastExitCode;
    private final StringBuilder outputHead;
    private final StringBuilder outputTail;
    private int outputTotal;
    private volatile CommandCallback pendingCallback;
    private Map<String, String> pendingEnv;
    private Set<String> pendingEnvPreviousKeys;
    private volatile Process process;
    private final Map<String, String> sessionBindMounts;
    private final String sessionId;
    private volatile boolean setsidAvailable;
    private volatile BufferedWriter stdinWriter;
    private volatile boolean useNoSeccomp;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PersistentShell$ensureStarted$1, reason: invalid class name */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell", f = "PersistentShell.kt", i = {0, 1}, l = {122, 128, 195}, m = "ensureStarted", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersistentShell.this.ensureStarted(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PersistentShell$executeCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell", f = "PersistentShell.kt", i = {0, 0, 0, 0}, l = {565, 592}, m = "executeCommand", n = {"this", DshToolRegistry.COMMAND_TOOL, "lineCallback", "timeout"}, s = {"L$0", "L$1", "L$2", "J$0"})
    static final class C16941 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16941(Continuation<? super C16941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersistentShell.this.executeCommand(null, 0L, null, this);
        }
    }

    public PersistentShell(Context context, String sessionId, Map<String, String> sessionBindMounts) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionBindMounts, "sessionBindMounts");
        this.context = context;
        this.sessionId = sessionId;
        this.sessionBindMounts = sessionBindMounts;
        this.isStarting = new AtomicBoolean(false);
        this.carryOver = "";
        this.setsidAvailable = true;
        this.outputHead = new StringBuilder();
        this.outputTail = new StringBuilder();
        this.pendingEnv = MapsKt.emptyMap();
        this.pendingEnvPreviousKeys = SetsKt.emptySet();
    }

    private final String stripControlMarkers(String text, String marker) {
        final String prefix = ForegroundCommandGroup.INSTANCE.pgidMarkerPrefix(marker);
        return !StringsKt.contains$default((CharSequence) text, (CharSequence) prefix, false, 2, (Object) null) ? text : SequencesKt.joinToString$default(SequencesKt.filterNot(StringsKt.lineSequence(text), new Function1() { // from class: com.openminis.app.sandbox.PersistentShell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PersistentShell.stripControlMarkers$lambda$0(prefix, (String) obj));
            }
        }), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripControlMarkers$lambda$0(String $prefix, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) $prefix, false, 2, (Object) null);
    }

    public final boolean isAlive() {
        Process process = this.process;
        return process != null && process.isAlive();
    }

    public final String debugBindMount(String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        return this.sessionBindMounts.get(linuxPath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R.\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/PersistentShell$CommandCallback;", "", "marker", "", "output", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "lineCallback", "Lkotlin/Function1;", "", "onComplete", "Lkotlin/Function2;", "", "pgid", "<init>", "(Ljava/lang/String;Ljava/lang/StringBuilder;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/Integer;)V", "getMarker", "()Ljava/lang/String;", "getOutput", "()Ljava/lang/StringBuilder;", "getLineCallback", "()Lkotlin/jvm/functions/Function1;", "getOnComplete", "()Lkotlin/jvm/functions/Function2;", "setOnComplete", "(Lkotlin/jvm/functions/Function2;)V", "getPgid", "()Ljava/lang/Integer;", "setPgid", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class CommandCallback {
        private final Function1<String, Unit> lineCallback;
        private final String marker;
        private Function2<? super String, ? super Integer, Unit> onComplete;
        private final StringBuilder output;
        private volatile Integer pgid;

        /* JADX WARN: Multi-variable type inference failed */
        public CommandCallback(String marker, StringBuilder output, Function1<? super String, Unit> function1, Function2<? super String, ? super Integer, Unit> function2, Integer pgid) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            Intrinsics.checkNotNullParameter(output, "output");
            this.marker = marker;
            this.output = output;
            this.lineCallback = function1;
            this.onComplete = function2;
            this.pgid = pgid;
        }

        public /* synthetic */ CommandCallback(String str, StringBuilder sb, Function1 function1, Function2 function2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? new StringBuilder() : sb, function1, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : num);
        }

        public final String getMarker() {
            return this.marker;
        }

        public final StringBuilder getOutput() {
            return this.output;
        }

        public final Function1<String, Unit> getLineCallback() {
            return this.lineCallback;
        }

        public final Function2<String, Integer, Unit> getOnComplete() {
            return this.onComplete;
        }

        public final void setOnComplete(Function2<? super String, ? super Integer, Unit> function2) {
            this.onComplete = function2;
        }

        public final Integer getPgid() {
            return this.pgid;
        }

        public final void setPgid(Integer num) {
            this.pgid = num;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:26:0x0061
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.Object ensureStarted(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.sandbox.PersistentShell.ensureStarted(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PersistentShell$ensureStarted$2, reason: invalid class name */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell$ensureStarted$2", f = "PersistentShell.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PersistentShell.this.new AnonymousClass2(continuation);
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
                    long spawnedAt = System.currentTimeMillis();
                    PersistentShell.this.startProcess();
                    long aliveMs = System.currentTimeMillis() - spawnedAt;
                    if (!PersistentShell.this.useNoSeccomp && !PersistentShell.this.isAlive()) {
                        PersistentShell persistentShell = PersistentShell.this;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Process process = persistentShell.process;
                            objM13175constructorimpl = Result.m13175constructorimpl(process != null ? Boxing.boxInt(process.exitValue()) : null);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        Integer exit = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                        if (exit == null) {
                            exit = PersistentShell.this.getLastExitCode();
                        }
                        if (SeccompFallbackPolicy.INSTANCE.shouldRetryWithoutSeccomp(exit, aliveMs, false, false)) {
                            AppLogger.INSTANCE.warning(PersistentShell.TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(exit, aliveMs, "persistent shell startup"));
                            PersistentShell.this.useNoSeccomp = true;
                            PersistentShell.this.startProcess();
                            if (PersistentShell.this.isAlive()) {
                                AppLogger.INSTANCE.warning(PersistentShell.TAG, "[proot-retry] persistent shell came up with PROOT_NO_SECCOMP=1 — this device needs the seccomp workaround (GH#186)");
                            }
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startProcess() {
        Object objM13175constructorimpl;
        String early;
        Log.i(TAG, "Starting persistent shell process");
        RootfsManager rootfsManager = RootfsManager.INSTANCE.getInstance(this.context);
        AppLogger.INSTANCE.info(TAG, "spawn ctx: proot=" + rootfsManager.getProotBinary().exists() + " rootfs=" + new File(rootfsManager.getRootfsDir(), "bin/busybox").exists() + " loader64=" + (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) + " loader32=" + (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0));
        synchronized (this.outputTail) {
            this.outputHead.setLength(0);
            this.outputTail.setLength(0);
            this.outputTotal = 0;
            Unit unit = Unit.INSTANCE;
        }
        this.lastExitCode = null;
        List cmd = new ArrayList();
        String absolutePath = rootfsManager.getProotBinary().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        cmd.add(absolutePath);
        cmd.add("-0");
        cmd.add("--link2symlink");
        cmd.add("-r");
        String absolutePath2 = rootfsManager.getRootfsDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        cmd.add(absolutePath2);
        cmd.add("-b");
        cmd.add("/dev");
        cmd.add("-b");
        cmd.add("/proc");
        cmd.add("-b");
        cmd.add("/sys");
        cmd.add("-w");
        cmd.add("/root");
        for (Map.Entry<String, String> entry : this.sessionBindMounts.entrySet()) {
            String linuxPath = entry.getKey();
            String hostPath = entry.getValue();
            cmd.add("-b");
            cmd.add(hostPath + ":" + linuxPath);
        }
        Set<String> registeredHandlers = NativeOffloadServer.INSTANCE.getRegisteredHandlers();
        if (!registeredHandlers.isEmpty() && NativeOffloadServer.awaitListening$default(NativeOffloadServer.INSTANCE, 0L, 1, null)) {
            cmd.add("--native-offload=" + NativeOffloadServer.INSTANCE.getSocketName() + ":" + CollectionsKt.joinToString$default(registeredHandlers, ",", null, null, 0, null, null, 62, null));
        }
        cmd.addAll(ShellTransparentNet.INSTANCE.prootArgs(rootfsManager.getProotBinary()));
        cmd.add("/bin/sh");
        ProcessBuilder processBuilder = new ProcessBuilder((List<String>) cmd);
        processBuilder.redirectErrorStream(false);
        Map<String, String> mapEnvironment = processBuilder.environment();
        Intrinsics.checkNotNull(mapEnvironment);
        mapEnvironment.put("PROOT_TMP_DIR", PRootKernel.INSTANCE.getProotTmpDir$app_githubDebug(this.context).getAbsolutePath());
        if (PRootKernel.INSTANCE.getNativeLibDir().length() > 0) {
            mapEnvironment.put("LD_LIBRARY_PATH", PRootKernel.INSTANCE.getNativeLibDir());
        }
        if (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) {
            mapEnvironment.put("PROOT_LOADER", PRootKernel.INSTANCE.getProotLoaderPath());
        }
        if (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0) {
            mapEnvironment.put("PROOT_LOADER_32", PRootKernel.INSTANCE.getProotLoader32Path());
        }
        mapEnvironment.put("TERM", "dumb");
        mapEnvironment.put("PS1", "");
        mapEnvironment.put("TZ", PRootKernel.INSTANCE.posixTz());
        mapEnvironment.put("MINIS_NOFF_DEBUG", "1");
        mapEnvironment.put("MINIS_CHAT_SESSION_ID", this.sessionId);
        for (Map.Entry<String, String> entry2 : PRootKernel.INSTANCE.getCustomEnvironment().entrySet()) {
            String key = entry2.getKey();
            String value = entry2.getValue();
            mapEnvironment.put(key, value);
        }
        mapEnvironment.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
        if (this.useNoSeccomp) {
            mapEnvironment.put(SeccompFallbackPolicy.NO_SECCOMP_ENV, "1");
        }
        final Process p = SpawnSignalMask.INSTANCE.start(processBuilder);
        this.process = p;
        this.stdinWriter = new BufferedWriter(new OutputStreamWriter(p.getOutputStream(), StandardCharsets.UTF_8));
        Thread $this$startProcess_u24lambda_u243 = new Thread(new Runnable() { // from class: com.openminis.app.sandbox.PersistentShell$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.readLoop(p);
            }
        }, "PersistentShell-reader");
        $this$startProcess_u24lambda_u243.setDaemon(true);
        $this$startProcess_u24lambda_u243.start();
        Thread $this$startProcess_u24lambda_u245 = new Thread(new Runnable() { // from class: com.openminis.app.sandbox.PersistentShell$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PersistentShell.startProcess$lambda$4(p);
            }
        }, "PersistentShell-stderr");
        $this$startProcess_u24lambda_u245.setDaemon(true);
        $this$startProcess_u24lambda_u245.start();
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
        }
        boolean alive = isAlive();
        try {
            Result.Companion companion = Result.INSTANCE;
            PersistentShell $this$startProcess_u24lambda_u246 = this;
            Process process = $this$startProcess_u24lambda_u246.process;
            objM13175constructorimpl = Result.m13175constructorimpl(process != null ? Integer.valueOf(process.exitValue()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Integer exit = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        synchronized (this.outputTail) {
            String string = this.outputHead.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            early = StringsKt.take(string, 300);
        }
        AppLogger.INSTANCE.info(TAG, "spawn outcome: alive=" + alive + (exit != null ? " exit=" + exit : "") + " loader=" + (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) + " noSeccomp=" + this.useNoSeccomp + (early.length() > 0 ? " early=" + StringsKt.replace$default(early, '\n', '|', false, 4, (Object) null) : ""));
        Log.i(TAG, "Persistent shell started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProcess$lambda$4(Process $p) {
        InputStream errorStream = $p.getErrorStream();
        Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        Reader inputStreamReader = new InputStreamReader(errorStream, UTF_8);
        BufferedReader br = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            for (String line : TextStreamsKt.lineSequence(br)) {
                Log.d("PRootStderr", line);
            }
        } catch (Exception e) {
        }
    }

    private final void appendTail(String text) {
        synchronized (this.outputTail) {
            this.outputTotal += text.length();
            if (this.outputHead.length() < 1024) {
                this.outputHead.append(StringsKt.take(text, 1024 - this.outputHead.length()));
            }
            this.outputTail.append(text);
            int over = this.outputTail.length() - 2048;
            if (over > 0) {
                this.outputTail.delete(0, over);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String deathTail() {
        synchronized (this.outputTail) {
            String string = this.outputHead.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String head = StringsKt.trim((CharSequence) string).toString();
            if (this.outputTotal <= 1024) {
                return head;
            }
            int overlap = 1024 - (this.outputTotal - this.outputTail.length());
            String strSubstring = this.outputTail.substring(RangesKt.coerceIn(overlap, 0, this.outputTail.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String tail = StringsKt.trim((CharSequence) strSubstring).toString();
            if (tail.length() == 0) {
                return head;
            }
            int elided = RangesKt.coerceAtLeast(-overlap, 0);
            String sep = elided > 0 ? "\n…[" + elided + " bytes elided]…\n" : StringUtils.LF;
            return head + sep + tail;
        }
    }

    public final Integer getLastExitCode() {
        return this.lastExitCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readLoop(Process p) {
        Object objM13175constructorimpl;
        byte[] buffer;
        Integer pgid;
        int i = 0;
        try {
            byte[] buffer2 = new byte[4096];
            InputStream stream = p.getInputStream();
            Utf8StreamDecoder decoder = new Utf8StreamDecoder();
            while (true) {
                int n = stream.read(buffer2);
                String text = n < 0 ? decoder.finish() : decoder.decode(buffer2, i, n);
                if ((text.length() == 0 ? 1 : i) != 0) {
                    if (n < 0) {
                        break;
                    }
                } else {
                    appendTail(text);
                    CommandCallback cb = this.pendingCallback;
                    if (cb != null) {
                        String scan = (this.carryOver.length() == 0 ? 1 : i) != 0 ? text : this.carryOver + text;
                        int alreadyEmitted = this.carryOver.length();
                        if (cb.getPgid() == null && (pgid = ForegroundCommandGroup.INSTANCE.parsePgid(scan, cb.getMarker())) != null) {
                            int it = pgid.intValue();
                            cb.setPgid(Integer.valueOf(it));
                        }
                        String markerExitPattern = "__MINIS_DONE_" + cb.getMarker() + "_EXIT_";
                        int markerIdx = StringsKt.indexOf$default((CharSequence) scan, markerExitPattern, 0, false, 6, (Object) null);
                        if (markerIdx >= 0) {
                            this.carryOver = "";
                            String beforeMarker = scan.substring(RangesKt.coerceAtMost(alreadyEmitted, markerIdx), markerIdx);
                            Intrinsics.checkNotNullExpressionValue(beforeMarker, "substring(...)");
                            String visible = stripControlMarkers(beforeMarker, cb.getMarker());
                            cb.getOutput().append(visible);
                            if (cb.getLineCallback() != null) {
                                feedLines(visible, cb.getLineCallback());
                            }
                            String afterMarker = scan.substring(markerIdx);
                            Intrinsics.checkNotNullExpressionValue(afterMarker, "substring(...)");
                            int exitCode = parseExitCode(afterMarker, cb.getMarker());
                            buffer = buffer2;
                            Function2<String, Integer, Unit> onComplete = cb.getOnComplete();
                            if (onComplete != null) {
                                String string = cb.getOutput().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                onComplete.invoke(string, Integer.valueOf(exitCode));
                            }
                            this.pendingCallback = null;
                        } else {
                            buffer = buffer2;
                            int emitEnd = RangesKt.coerceAtLeast(scan.length() - 96, alreadyEmitted);
                            String fresh = scan.substring(alreadyEmitted, emitEnd);
                            Intrinsics.checkNotNullExpressionValue(fresh, "substring(...)");
                            String strSubstring = scan.substring(emitEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            this.carryOver = strSubstring;
                            if (fresh.length() > 0) {
                                String visible2 = stripControlMarkers(fresh, cb.getMarker());
                                cb.getOutput().append(visible2);
                                if (cb.getLineCallback() != null) {
                                    feedLines(visible2, cb.getLineCallback());
                                }
                            }
                        }
                    } else {
                        buffer = buffer2;
                        this.carryOver = "";
                    }
                    if (n < 0) {
                        break;
                    }
                    buffer2 = buffer;
                    i = 0;
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "Reader loop ended: " + e.getMessage());
        }
        CommandCallback cb2 = this.pendingCallback;
        if (cb2 != null) {
            Function2<String, Integer, Unit> onComplete2 = cb2.getOnComplete();
            if (onComplete2 != null) {
                String string2 = cb2.getOutput().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                onComplete2.invoke(string2, -1);
            }
            this.pendingCallback = null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PersistentShell persistentShell = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(p.waitFor()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Integer exit = (Integer) objM13175constructorimpl;
        this.lastExitCode = exit;
        String tail = deathTail();
        AppLogger.INSTANCE.error(TAG, "shell process exited code=" + exit + (tail.length() > 0 ? " capture=" + StringsKt.take(tail, 1200) : " capture=(no output)"));
        this.process = null;
        this.stdinWriter = null;
        Log.i(TAG, "Persistent shell process exited");
    }

    private final void feedLines(String text, Function1<? super String, Unit> callback) {
        List lines = StringsKt.split$default((CharSequence) text, new char[]{'\n'}, false, 0, 6, (Object) null);
        int size = lines.size();
        for (int i = 0; i < size; i++) {
            String line = StringsKt.replace$default((String) lines.get(i), StringUtils.CR, "", false, 4, (Object) null);
            if ((line.length() > 0) && (i < lines.size() - 1 || StringsKt.endsWith$default((CharSequence) text, '\n', false, 2, (Object) null))) {
                callback.invoke(line);
            } else if ((line.length() > 0) && i == lines.size() - 1) {
                callback.invoke(line);
            }
        }
    }

    private final int parseExitCode(String text, String marker) {
        List<String> groupValues;
        String str;
        Integer intOrNull;
        Regex regex = new Regex("__MINIS_DONE_" + Regex.INSTANCE.escape(marker) + "_EXIT_(\\d+)__");
        MatchResult match = Regex.find$default(regex, text, 0, 2, null);
        if (match == null || (groupValues = match.getGroupValues()) == null || (str = groupValues.get(1)) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return -1;
        }
        return intOrNull.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object executeCommand$default(PersistentShell persistentShell, String str, long j, Function1 function1, Continuation continuation, int i, Object obj) {
        long j2;
        Function1 function2;
        if ((i & 2) == 0) {
            j2 = j;
        } else {
            j2 = 600000;
        }
        if ((i & 4) == 0) {
            function2 = function1;
        } else {
            function2 = null;
        }
        return persistentShell.executeCommand(str, j2, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeCommand(String str, long j, Function1<? super String, Unit> function1, Continuation<? super Pair<String, Integer>> continuation) {
        C16941 c16941;
        PersistentShell persistentShell;
        long timeout;
        Function1<? super String, Unit> function2;
        String command;
        if (continuation instanceof C16941) {
            c16941 = (C16941) continuation;
            if ((c16941.label & Integer.MIN_VALUE) != 0) {
                c16941.label -= Integer.MIN_VALUE;
            } else {
                c16941 = new C16941(continuation);
            }
        } else {
            c16941 = new C16941(continuation);
        }
        Object $result = c16941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16941.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                persistentShell = this;
                timeout = j;
                function2 = function1;
                command = str;
                c16941.L$0 = persistentShell;
                c16941.L$1 = command;
                c16941.L$2 = function2;
                c16941.J$0 = timeout;
                c16941.label = 1;
                if (persistentShell.ensureStarted(c16941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                timeout = c16941.J$0;
                function2 = (Function1) c16941.L$2;
                command = (String) c16941.L$1;
                persistentShell = (PersistentShell) c16941.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BufferedWriter writer = persistentShell.stdinWriter;
        if (writer == null || !persistentShell.isAlive()) {
            Integer exit = persistentShell.lastExitCode;
            String tail = persistentShell.deathTail();
            StringBuilder $this$executeCommand_u24lambda_u2412 = new StringBuilder();
            $this$executeCommand_u24lambda_u2412.append("[Shell not running]");
            if (exit != null) {
                $this$executeCommand_u24lambda_u2412.append(" proot exit=" + exit);
            }
            if (tail.length() > 0) {
                $this$executeCommand_u24lambda_u2412.append(StringUtils.LF + StringsKt.take(tail, 300));
            }
            String detail = $this$executeCommand_u24lambda_u2412.toString();
            return new Pair(detail, Boxing.boxInt(-1));
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String marker = StringsKt.take(string, 8);
        String command2 = ForegroundCommandGroup.INSTANCE.wrap(command, marker, persistentShell.setsidAvailable);
        CoroutineDispatcher io2 = Dispatchers.getIO();
        C16952 c16952 = new C16952(timeout, persistentShell, marker, function2, writer, command2, null);
        c16941.L$0 = null;
        c16941.L$1 = null;
        c16941.L$2 = null;
        c16941.label = 2;
        Object objWithContext = BuildersKt.withContext(io2, c16952, c16941);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PersistentShell$executeCommand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell$executeCommand$2", f = "PersistentShell.kt", i = {0}, l = {593}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
    static final class C16952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
        final /* synthetic */ Function1<String, Unit> $lineCallback;
        final /* synthetic */ String $marker;
        final /* synthetic */ long $timeout;
        final /* synthetic */ String $wrappedCommand;
        final /* synthetic */ BufferedWriter $writer;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PersistentShell this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C16952(long j, PersistentShell persistentShell, String str, Function1<? super String, Unit> function1, BufferedWriter bufferedWriter, String str2, Continuation<? super C16952> continuation) {
            super(2, continuation);
            this.$timeout = j;
            this.this$0 = persistentShell;
            this.$marker = str;
            this.$lineCallback = function1;
            this.$writer = bufferedWriter;
            this.$wrappedCommand = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16952 c16952 = new C16952(this.$timeout, this.this$0, this.$marker, this.$lineCallback, this.$writer, this.$wrappedCommand, continuation);
            c16952.L$0 = obj;
            return c16952;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
            return ((C16952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Integer pgid;
            Object objM13175constructorimpl2;
            StringBuilder output;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    this.L$0 = $this$withContext;
                    this.label = 1;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeout, new PersistentShell$executeCommand$2$result$1(this.$marker, this.$lineCallback, this.this$0, this.$writer, this.$wrappedCommand, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeoutOrNull;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair result = (Pair) $result;
            if (result == null) {
                CommandCallback cb = this.this$0.pendingCallback;
                Unit unit = null;
                this.this$0.pendingCallback = null;
                String partial = (cb == null || (output = cb.getOutput()) == null) ? null : output.toString();
                if (partial == null) {
                    partial = "";
                }
                if (cb != null && (pgid = cb.getPgid()) != null) {
                    PersistentShell persistentShell = this.this$0;
                    int pgid2 = pgid.intValue();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        BufferedWriter w = persistentShell.stdinWriter;
                        if (w != null) {
                            w.write(ForegroundCommandGroup.INSTANCE.killGroupCommand(pgid2));
                            w.flush();
                            unit = Unit.INSTANCE;
                        }
                        objM13175constructorimpl2 = Result.m13175constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                    if (it != null) {
                        Log.w(PersistentShell.TAG, "timeout kill for pgid=" + pgid2 + " failed: " + it.getMessage());
                    }
                    Boxing.boxInt(Log.i(PersistentShell.TAG, "[timeout] killed foreground process group " + pgid2));
                }
                if (!ForegroundCommandGroup.INSTANCE.shellIsReusableAfterTimeout()) {
                    PersistentShell persistentShell2 = this.this$0;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        persistentShell2.stop();
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it2 != null) {
                        Log.w(PersistentShell.TAG, "timeout recycle failed: " + it2.getMessage());
                    }
                }
                String notice = "[Command timed out after " + (this.$timeout / ((long) 1000)) + "s]";
                if (!StringsKt.isBlank(partial)) {
                    notice = partial + StringUtils.LF + notice;
                }
                return new Pair(notice, Boxing.boxInt(ConfigOffloadHandler.EXIT_TIMEOUT));
            }
            return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object applyEnvironment$default(PersistentShell persistentShell, Map map, Set set, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            set = SetsKt.emptySet();
        }
        return persistentShell.applyEnvironment(map, set, continuation);
    }

    public final Object applyEnvironment(Map<String, String> map, Set<String> set, Continuation<? super Unit> continuation) {
        Object objWriteEnvironment;
        this.pendingEnv = map;
        this.pendingEnvPreviousKeys = set;
        return (isAlive() && (objWriteEnvironment = writeEnvironment(map, set, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWriteEnvironment : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.PersistentShell$writeEnvironment$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersistentShell.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.PersistentShell$writeEnvironment$2", f = "PersistentShell.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ Map<String, String> $envVars;
        final /* synthetic */ Set<String> $previousKeys;
        final /* synthetic */ BufferedWriter $writer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16962(Set<String> set, Map<String, String> map, BufferedWriter bufferedWriter, Continuation<? super C16962> continuation) {
            super(2, continuation);
            this.$previousKeys = set;
            this.$envVars = map;
            this.$writer = bufferedWriter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16962(this.$previousKeys, this.$envVars, this.$writer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C16962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        for (String key : SetsKt.minus((Set) this.$previousKeys, (Iterable) this.$envVars.keySet())) {
                            this.$writer.write("unset " + key + StringUtils.LF);
                        }
                        for (Map.Entry<String, String> entry : this.$envVars.entrySet()) {
                            String key2 = entry.getKey();
                            String value = entry.getValue();
                            String escaped = StringsKt.replace$default(value, "'", "'\\''", false, 4, (Object) null);
                            this.$writer.write("export " + key2 + "='" + escaped + "'\n");
                        }
                        this.$writer.flush();
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        return Boxing.boxInt(Log.w(PersistentShell.TAG, "Failed to apply env vars: " + e.getMessage()));
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object writeEnvironment(Map<String, String> map, Set<String> set, Continuation<? super Unit> continuation) {
        Object objWithContext;
        BufferedWriter writer = this.stdinWriter;
        return (writer != null && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C16962(set, map, writer, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object replayEnvironmentIfAny(Continuation<? super Unit> continuation) {
        Object objWriteEnvironment;
        return (!this.pendingEnv.isEmpty() && isAlive() && (objWriteEnvironment = writeEnvironment(this.pendingEnv, SetsKt.emptySet(), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWriteEnvironment : Unit.INSTANCE;
    }

    public final boolean interruptForeground() {
        Object objM13175constructorimpl;
        CommandCallback cb = this.pendingCallback;
        if (cb == null) {
            return false;
        }
        Integer pgid = cb.getPgid();
        if (pgid != null && pgid.intValue() > 1) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PersistentShell persistentShell = this;
                Os.kill(-pgid.intValue(), OsConstants.SIGKILL);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "interrupt: kill -" + pgid + " failed: " + it.getMessage());
            }
            boolean sent = Result.m13182isSuccessimpl(objM13175constructorimpl);
            if (sent) {
                Log.i(TAG, "[stop-tool] killed foreground process group " + pgid);
                return true;
            }
        }
        Log.i(TAG, "[stop-tool] no process group to kill (pgid=" + pgid + ") - recycling this shell");
        stop();
        return true;
    }

    public final void stop() {
        Function2<String, Integer, Unit> onComplete;
        try {
            BufferedWriter bufferedWriter = this.stdinWriter;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
        } catch (Exception e) {
        }
        this.stdinWriter = null;
        Process process = this.process;
        if (process != null) {
            process.destroyForcibly();
        }
        this.process = null;
        CommandCallback it = this.pendingCallback;
        if (it != null && (onComplete = it.getOnComplete()) != null) {
            String string = it.getOutput().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            onComplete.invoke(string, -1);
        }
        this.pendingCallback = null;
        Log.i(TAG, "Persistent shell stopped");
    }
}
