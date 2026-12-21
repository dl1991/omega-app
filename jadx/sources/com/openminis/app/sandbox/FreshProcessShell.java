package com.openminis.app.sandbox;

import android.content.Context;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FreshProcessShell.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 72\u00020\u0001:\u00017B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJX\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0086@¢\u0006\u0002\u0010\u0016J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0006\u0010\u001a\u001a\u00020\u0015J \u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\tH\u0002J\u0017\u0010#\u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0017\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010$J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u001dH\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0018H\u0002J \u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0.2\u0006\u0010/\u001a\u00020\u000e2\b\b\u0002\u00100\u001a\u00020\u000eH\u0002J$\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00052\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00101\u001a\u000602j\u0002`3X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/openminis/app/sandbox/FreshProcessShell;", "", "context", "Landroid/content/Context;", "sessionId", "", "sessionBindMounts", "", "useNoSeccomp", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Z)V", "execute", "Lkotlin/Pair;", "", DshToolRegistry.COMMAND_TOOL, "timeout", "", "envVars", "lineCallback", "Lkotlin/Function1;", "", "(Ljava/lang/String;JLjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spawn", "Ljava/lang/Process;", "statusGuestPath", "stop", "live", "statusHandle", "Ljava/io/File;", "stopped", "resolveExitCode", "process", "statusFile", "closedOnStatus", "readStatus", "(Ljava/io/File;)Ljava/lang/Integer;", "killCommand", "readEof", "Ljava/util/concurrent/atomic/AtomicBoolean;", "readPgid", "pidFile", "pruneStaleExitFiles", "dir", "killProcessTree", "descendantsOf", "", "root", "depth", "lineBuffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "feedLines", "text", "callback", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FreshProcessShell {
    public static final int CANCELLED_EXIT = 130;
    public static final String EXIT_DIR_NAME = ".minis-exit";
    private static final long KILL_SETTLE_MS = 1000;
    private static final int MAX_TREE_DEPTH = 8;
    public static final long OUTPUT_DRAIN_CAP_MS = 2000;
    public static final long OUTPUT_QUIET_MS = 150;
    private static final long REAP_GRACE_MS = 2000;
    public static final String SPAWN_FAILED_PREFIX = "[Failed to start shell:";
    private static final long STALE_EXIT_FILE_MS = 3600000;
    public static final long STATUS_POLL_MS = 25;
    private static final long STDERR_DRAIN_WAIT_MS = 2000;
    private static final long STDERR_SETTLE_MS = 200;
    private static final String TAG = "FreshProcessShell";
    private final Context context;
    private StringBuilder lineBuffer;
    private volatile Process live;
    private final Map<String, String> sessionBindMounts;
    private final String sessionId;
    private volatile File statusHandle;
    private volatile boolean stopped;
    private final boolean useNoSeccomp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final boolean SEPARATE_STDERR = true;

    public FreshProcessShell(Context context, String sessionId, Map<String, String> sessionBindMounts, boolean useNoSeccomp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionBindMounts, "sessionBindMounts");
        this.context = context;
        this.sessionId = sessionId;
        this.sessionBindMounts = sessionBindMounts;
        this.useNoSeccomp = useNoSeccomp;
        this.lineBuffer = new StringBuilder();
    }

    public /* synthetic */ FreshProcessShell(Context context, String str, Map map, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, map, (i & 8) != 0 ? false : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object execute$default(FreshProcessShell freshProcessShell, String str, long j, Map map, Function1 function1, Continuation continuation, int i, Object obj) {
        Map mapEmptyMap;
        Function1 function2;
        if ((i & 4) == 0) {
            mapEmptyMap = map;
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if ((i & 8) == 0) {
            function2 = function1;
        } else {
            function2 = null;
        }
        return freshProcessShell.execute(str, j, mapEmptyMap, function2, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.FreshProcessShell$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: FreshProcessShell.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.FreshProcessShell$execute$2", f = "FreshProcessShell.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
        final /* synthetic */ String $command;
        final /* synthetic */ Map<String, String> $envVars;
        final /* synthetic */ Function1<String, Unit> $lineCallback;
        final /* synthetic */ long $timeout;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, Map<String, String> map, Function1<? super String, Unit> function1, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$command = str;
            this.$envVars = map;
            this.$lineCallback = function1;
            this.$timeout = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = FreshProcessShell.this.new AnonymousClass2(this.$command, this.$envVars, this.$lineCallback, this.$timeout, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0306  */
        /* JADX WARN: Code duplicated, block: B:105:0x031b  */
        /* JADX WARN: Code duplicated, block: B:108:0x0339  */
        /* JADX WARN: Code duplicated, block: B:110:0x033f  */
        /* JADX WARN: Code duplicated, block: B:113:0x0371  */
        /* JADX WARN: Code duplicated, block: B:116:0x0391  */
        /* JADX WARN: Code duplicated, block: B:140:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x023f  */
        /* JADX WARN: Code duplicated, block: B:62:0x0242  */
        /* JADX WARN: Code duplicated, block: B:75:0x0279  */
        /* JADX WARN: Code duplicated, block: B:76:0x027b  */
        /* JADX WARN: Code duplicated, block: B:79:0x027f  */
        /* JADX WARN: Code duplicated, block: B:81:0x0282  */
        /* JADX WARN: Code duplicated, block: B:84:0x028e  */
        /* JADX WARN: Instruction removed from duplicated block: B:102:0x0306, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v63, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.io.File, java.lang.Object, java.lang.Process, java.util.concurrent.CancellationException] */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r4v25 */
        /* JADX WARN: Type inference failed for: r4v28 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            StderrDrain stderrDrainStart;
            CancellationException cancellationException;
            AtomicBoolean atomicBoolean;
            StringBuilder sb;
            ?? r14;
            ?? r10;
            int iResolveExitCode;
            int i;
            long j;
            String string;
            String str;
            ?? Finish;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    File file = new File(RootfsManager.INSTANCE.getInstance(FreshProcessShell.this.context).getRootfsDir(), FreshProcessShell.EXIT_DIR_NAME);
                    FreshProcessShell freshProcessShell = FreshProcessShell.this;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        file.mkdirs();
                        freshProcessShell.pruneStaleExitFiles(file);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    File file2 = new File(file, string2);
                    FreshProcessShell.this.statusHandle = file2;
                    try {
                        Process processSpawn = FreshProcessShell.this.spawn(this.$command, this.$envVars, "/.minis-exit/" + string2);
                        FreshProcessShell.this.live = processSpawn;
                        if (FreshProcessShell.this.stopped) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m13175constructorimpl(processSpawn.destroyForcibly());
                                break;
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            FreshProcessShell.this.live = null;
                            return new Pair("[Cancelled]", Boxing.boxInt(130));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if (FreshProcessShell.SEPARATE_STDERR) {
                            InputStream errorStream = processSpawn.getErrorStream();
                            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
                            stderrDrainStart = new StderrDrain(errorStream, new Function1() { // from class: com.openminis.app.sandbox.FreshProcessShell$execute$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return FreshProcessShell.AnonymousClass2.invokeSuspend$lambda$2((String) obj2);
                                }
                            }).start();
                        } else {
                            stderrDrainStart = null;
                        }
                        StderrDrain stderrDrain = stderrDrainStart;
                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new FreshProcessShell$execute$2$watchdog$1(this.$timeout, atomicBoolean2, FreshProcessShell.this, processSpawn, atomicBoolean3, null), 2, null);
                        AtomicLong atomicLong = new AtomicLong(System.currentTimeMillis());
                        int i2 = 0;
                        AtomicBoolean atomicBoolean4 = new AtomicBoolean(false);
                        Job job = jobLaunch$default;
                        StringBuilder sb3 = sb2;
                        Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new FreshProcessShell$execute$2$monitor$1(file2, atomicBoolean3, atomicLong, atomicBoolean4, FreshProcessShell.this, processSpawn, null), 2, null);
                        try {
                            try {
                                char[] cArr = new char[8192];
                                InputStreamReader inputStreamReader = new InputStreamReader(processSpawn.getInputStream(), StandardCharsets.UTF_8);
                                while (true) {
                                    int i3 = inputStreamReader.read(cArr);
                                    try {
                                        try {
                                            try {
                                                if (i3 < 0) {
                                                    StringBuilder sb4 = sb3;
                                                    atomicBoolean = atomicBoolean3;
                                                    try {
                                                        atomicBoolean.set(true);
                                                        iResolveExitCode = FreshProcessShell.this.resolveExitCode(processSpawn, file2, atomicBoolean4.get());
                                                        job = job;
                                                        r10 = 0;
                                                        r14 = sb4;
                                                    } catch (Exception e) {
                                                        e = e;
                                                        cancellationException = null;
                                                        sb = sb4;
                                                        atomicBoolean.set(true);
                                                        if (!atomicBoolean2.get()) {
                                                            Log.w(FreshProcessShell.TAG, "[" + FreshProcessShell.this.sessionId + "] read failed: " + e.getMessage());
                                                        }
                                                        iResolveExitCode = FreshProcessShell.this.resolveExitCode(processSpawn, file2, atomicBoolean4.get());
                                                        r10 = cancellationException;
                                                        r14 = sb;
                                                        break;
                                                    }
                                                    Job.DefaultImpls.cancel$default(job, (CancellationException) r10, 1, (Object) r10);
                                                    Job.DefaultImpls.cancel$default(jobLaunch$default2, (CancellationException) r10, 1, (Object) r10);
                                                    i = iResolveExitCode;
                                                    if (atomicBoolean4.get()) {
                                                        j = 200;
                                                    } else {
                                                        j = 2000;
                                                    }
                                                    if (atomicBoolean4.get()) {
                                                        try {
                                                            Result.Companion companion5 = Result.INSTANCE;
                                                            processSpawn.getOutputStream().close();
                                                            Result.m13175constructorimpl(Unit.INSTANCE);
                                                        } catch (Throwable th3) {
                                                            Result.Companion companion6 = Result.INSTANCE;
                                                            Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                                        }
                                                        break;
                                                    }
                                                    if (stderrDrain != null && (Finish = stderrDrain.finish(j)) != 0) {
                                                        if (((CharSequence) Finish).length() > 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (!z) {
                                                            Finish = r10;
                                                        }
                                                        if (Finish != 0) {
                                                            ?? r0 = Finish;
                                                            if ((((CharSequence) r14).length() > 0) && StringsKt.last((CharSequence) r14) != '\n') {
                                                                r14.append('\n');
                                                            }
                                                            r14.append(r0);
                                                        }
                                                    }
                                                    FreshProcessShell.this.live = r10;
                                                    FreshProcessShell.this.statusHandle = r10;
                                                    Result.Companion companion7 = Result.INSTANCE;
                                                    Result.m13175constructorimpl(Boxing.boxBoolean(file2.delete()));
                                                    Result.Companion companion8 = Result.INSTANCE;
                                                    Result.m13175constructorimpl(Boxing.boxBoolean(new File(file2.getPath() + ".pid").delete()));
                                                    if (FreshProcessShell.this.stopped) {
                                                        String string3 = r14.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                                        return new Pair(StringsKt.isBlank(string3) ? "[Cancelled]" : string3 + StringUtils.LF + "[Cancelled]", Boxing.boxInt(130));
                                                    }
                                                    if (atomicBoolean2.get()) {
                                                        return new Pair(r14.toString(), Boxing.boxInt(i));
                                                    }
                                                    string = r14.toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                    str = "[Command timed out after " + (this.$timeout / ((long) 1000)) + "s]";
                                                    if (!StringsKt.isBlank(string)) {
                                                        str = string + StringUtils.LF + str;
                                                    }
                                                    return new Pair(str, Boxing.boxInt(ConfigOffloadHandler.EXIT_TIMEOUT));
                                                }
                                                try {
                                                    try {
                                                        atomicLong.set(System.currentTimeMillis());
                                                        String str2 = new String(cArr, i2, i3);
                                                        sb3 = sb3;
                                                        try {
                                                            sb3.append(str2);
                                                            Function1<String, Unit> function1 = this.$lineCallback;
                                                            if (function1 != null) {
                                                                FreshProcessShell.this.feedLines(str2, function1);
                                                                i2 = 0;
                                                            } else {
                                                                i2 = 0;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            atomicBoolean = atomicBoolean3;
                                                            cancellationException = null;
                                                            sb = sb3;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        sb = sb3;
                                                        atomicBoolean = atomicBoolean3;
                                                        cancellationException = null;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    job = job;
                                                    cancellationException = null;
                                                    Job.DefaultImpls.cancel$default(job, cancellationException, 1, (Object) cancellationException);
                                                    Job.DefaultImpls.cancel$default(jobLaunch$default2, cancellationException, 1, (Object) cancellationException);
                                                    throw th;
                                                }
                                                Result.Companion companion9 = Result.INSTANCE;
                                                Result.m13175constructorimpl(Boxing.boxBoolean(file2.delete()));
                                            } catch (Throwable th5) {
                                                Result.Companion companion10 = Result.INSTANCE;
                                                Result.m13175constructorimpl(ResultKt.createFailure(th5));
                                            }
                                            Result.Companion companion11 = Result.INSTANCE;
                                            Result.m13175constructorimpl(Boxing.boxBoolean(new File(file2.getPath() + ".pid").delete()));
                                            break;
                                        } catch (Throwable th6) {
                                            Result.Companion companion12 = Result.INSTANCE;
                                            Result.m13175constructorimpl(ResultKt.createFailure(th6));
                                        }
                                        atomicBoolean.set(true);
                                        if (!atomicBoolean2.get() && !atomicBoolean4.get() && !FreshProcessShell.this.stopped) {
                                            Log.w(FreshProcessShell.TAG, "[" + FreshProcessShell.this.sessionId + "] read failed: " + e.getMessage());
                                        }
                                        iResolveExitCode = FreshProcessShell.this.resolveExitCode(processSpawn, file2, atomicBoolean4.get());
                                        r10 = cancellationException;
                                        r14 = sb;
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) r10, 1, (Object) r10);
                                        Job.DefaultImpls.cancel$default(jobLaunch$default2, (CancellationException) r10, 1, (Object) r10);
                                        i = iResolveExitCode;
                                        if (atomicBoolean4.get()) {
                                            j = 200;
                                        } else {
                                            j = 2000;
                                        }
                                        if (atomicBoolean4.get()) {
                                            Result.Companion companion13 = Result.INSTANCE;
                                            processSpawn.getOutputStream().close();
                                            Result.m13175constructorimpl(Unit.INSTANCE);
                                            break;
                                        }
                                        if (stderrDrain != null) {
                                            if (((CharSequence) Finish).length() > 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!z) {
                                                Finish = r10;
                                            }
                                            if (Finish != 0) {
                                                ?? r1 = Finish;
                                                if (((CharSequence) r14).length() > 0) {
                                                    r14.append('\n');
                                                }
                                                r14.append(r1);
                                            }
                                        }
                                        FreshProcessShell.this.live = r10;
                                        FreshProcessShell.this.statusHandle = r10;
                                        if (FreshProcessShell.this.stopped) {
                                            String string4 = r14.toString();
                                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                                            return new Pair(StringsKt.isBlank(string4) ? "[Cancelled]" : string4 + StringUtils.LF + "[Cancelled]", Boxing.boxInt(130));
                                        }
                                        if (atomicBoolean2.get()) {
                                            return new Pair(r14.toString(), Boxing.boxInt(i));
                                        }
                                        string = r14.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        str = "[Command timed out after " + (this.$timeout / ((long) 1000)) + "s]";
                                        if (!StringsKt.isBlank(string)) {
                                            str = string + StringUtils.LF + str;
                                        }
                                        return new Pair(str, Boxing.boxInt(ConfigOffloadHandler.EXIT_TIMEOUT));
                                    } catch (Throwable th7) {
                                        th = th7;
                                        Job.DefaultImpls.cancel$default(job, cancellationException, 1, (Object) cancellationException);
                                        Job.DefaultImpls.cancel$default(jobLaunch$default2, cancellationException, 1, (Object) cancellationException);
                                        throw th;
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                atomicBoolean = atomicBoolean3;
                                sb = sb3;
                                cancellationException = null;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            job = job;
                            cancellationException = null;
                        }
                    } catch (Exception e5) {
                        Log.e(FreshProcessShell.TAG, "[" + FreshProcessShell.this.sessionId + "] spawn failed: " + e5.getMessage());
                        return new Pair("[Failed to start shell: " + e5.getMessage() + "]", Boxing.boxInt(-1));
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(String it) {
            Log.d("PRootStderr", it);
            return Unit.INSTANCE;
        }
    }

    public final Object execute(String command, long timeout, Map<String, String> map, Function1<? super String, Unit> function1, Continuation<? super Pair<String, Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(command, map, function1, timeout, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Process spawn(String command, Map<String, String> envVars, String statusGuestPath) {
        RootfsManager rootfsManager = RootfsManager.INSTANCE.getInstance(this.context);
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
        cmd.add("--fake-netlink");
        cmd.addAll(ShellTransparentNet.INSTANCE.prootArgs(rootfsManager.getProotBinary()));
        cmd.addAll(ForegroundCommandGroup.INSTANCE.wrapForFreshProcess(command, statusGuestPath));
        ProcessBuilder pb = new ProcessBuilder((List<String>) cmd);
        INSTANCE.configureStdin$app_githubDebug(pb);
        pb.redirectErrorStream(!SEPARATE_STDERR);
        Map<String, String> mapEnvironment = pb.environment();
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
            String k = entry2.getKey();
            String v = entry2.getValue();
            mapEnvironment.put(k, v);
        }
        mapEnvironment.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
        for (Map.Entry<String, String> entry3 : envVars.entrySet()) {
            String k2 = entry3.getKey();
            String v2 = entry3.getValue();
            mapEnvironment.put(k2, v2);
        }
        if (this.useNoSeccomp) {
            mapEnvironment.put(SeccompFallbackPolicy.NO_SECCOMP_ENV, "1");
        }
        return SpawnSignalMask.INSTANCE.start(pb);
    }

    public final void stop() {
        this.stopped = true;
        final Process p = this.live;
        if (p == null) {
            return;
        }
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "FreshShellStop", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.openminis.app.sandbox.FreshProcessShell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FreshProcessShell.stop$lambda$0(this.f$0, p);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stop$lambda$0(FreshProcessShell this$0, Process $p) {
        this$0.killCommand($p, null);
        Log.i(TAG, "[" + this$0.sessionId + "] stopped by user, command killed");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int resolveExitCode(Process process, File statusFile, boolean closedOnStatus) throws InterruptedException {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (closedOnStatus) {
            Integer status = readStatus(statusFile);
            if (status != null) {
                return status.intValue();
            }
            return 0;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FreshProcessShell freshProcessShell = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(process.waitFor(2000L, TimeUnit.MILLISECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        Integer num = null;
        if (((Boolean) objM13175constructorimpl).booleanValue()) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                FreshProcessShell freshProcessShell2 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(process.exitValue()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            num = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
        }
        Integer status2 = readStatus(statusFile);
        if (status2 != null) {
            return status2.intValue();
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final Integer readStatus(File statusFile) throws InterruptedException {
        Object objM13175constructorimpl;
        for (int i = 0; i < 3; i++) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FreshProcessShell freshProcessShell = this;
                objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.toIntOrNull(StringsKt.trim((CharSequence) FilesKt.readText$default(statusFile, null, 1, null)).toString()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Integer v = (Integer) objM13175constructorimpl;
            if (v != null) {
                return v;
            }
            if (!statusFile.exists()) {
                return null;
            }
            Thread.sleep(10L);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void killCommand(Process process, AtomicBoolean readEof) {
        Integer pgid;
        long deadline;
        Object objM13175constructorimpl;
        File it = this.statusHandle;
        if (it != null) {
            pgid = readPgid(new File(it.getPath() + ".pid"));
        } else {
            pgid = null;
        }
        if (pgid == null) {
            killProcessTree(process);
            try {
                Result.Companion companion = Result.INSTANCE;
                FreshProcessShell freshProcessShell = this;
                objM13175constructorimpl = Result.m13175constructorimpl(process.destroyForcibly());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
            break;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            FreshProcessShell freshProcessShell2 = this;
            Os.kill(-pgid.intValue(), OsConstants.SIGKILL);
            Result.m13175constructorimpl(Unit.INSTANCE);
            while (true) {
                boolean z = false;
                if (readEof != null && readEof.get()) {
                    z = true;
                }
                if (z || System.currentTimeMillis() >= deadline) {
                    break;
                    break;
                }
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    FreshProcessShell freshProcessShell3 = this;
                    Thread.sleep(25L);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        deadline = System.currentTimeMillis() + 1000;
        try {
            Result.Companion companion7 = Result.INSTANCE;
            FreshProcessShell freshProcessShell4 = this;
            process.getInputStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            Result.Companion companion9 = Result.INSTANCE;
            FreshProcessShell freshProcessShell5 = this;
            process.getErrorStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th5));
        }
    }

    private final Integer readPgid(File pidFile) {
        Object objM13175constructorimpl;
        int v;
        try {
            Result.Companion companion = Result.INSTANCE;
            FreshProcessShell freshProcessShell = this;
            objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.toIntOrNull(StringsKt.trim((CharSequence) FilesKt.readText$default(pidFile, null, 1, null)).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Integer num = (Integer) objM13175constructorimpl;
        if (num == null || (v = num.intValue()) <= 1) {
            return null;
        }
        return Integer.valueOf(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pruneStaleExitFiles(File dir) {
        long cutoff = System.currentTimeMillis() - 3600000;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.lastModified() < cutoff) {
                file.delete();
            }
        }
    }

    private final void killProcessTree(Process process) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FreshProcessShell freshProcessShell = this;
            Field f = process.getClass().getDeclaredField(HelperHandoff.KEY_PID);
            f.setAccessible(true);
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(f.getInt(process)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Integer num = (Integer) objM13175constructorimpl;
        if (num == null) {
            return;
        }
        int pid = num.intValue();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            FreshProcessShell freshProcessShell2 = this;
            Process.sendSignal(-pid, 9);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Iterator it = descendantsOf$default(this, pid, 0, 2, null).iterator();
        while (it.hasNext()) {
            int child = ((Number) it.next()).intValue();
            try {
                Result.Companion companion5 = Result.INSTANCE;
                FreshProcessShell freshProcessShell3 = this;
                Process.sendSignal(child, 9);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    static /* synthetic */ List descendantsOf$default(FreshProcessShell freshProcessShell, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return freshProcessShell.descendantsOf(i, i2);
    }

    private final List<Integer> descendantsOf(int root, int depth) {
        Object objM13175constructorimpl;
        if (depth > 8) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        File procDir = new File("/proc");
        File[] entries = procDir.listFiles();
        if (entries == null) {
            return out;
        }
        for (File e : entries) {
            String name = e.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Integer intOrNull = StringsKt.toIntOrNull(name);
            if (intOrNull != null) {
                int childPid = intOrNull.intValue();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    FreshProcessShell freshProcessShell = this;
                    String raw = FilesKt.readText$default(new File(e, "stat"), null, 1, null);
                    String strSubstring = raw.substring(StringsKt.lastIndexOf$default((CharSequence) raw, ')', 0, false, 6, (Object) null) + 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(Integer.parseInt((String) StringsKt.split$default((CharSequence) strSubstring, new char[]{' '}, false, 0, 6, (Object) null).get(1))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Integer num = (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                if (num != null) {
                    int ppid = num.intValue();
                    if (ppid == root) {
                        CollectionsKt.addAll(out, descendantsOf(childPid, depth + 1));
                        out.add(Integer.valueOf(childPid));
                    }
                }
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void feedLines(String text, Function1<? super String, Unit> callback) {
        this.lineBuffer.append(text);
        int idx = this.lineBuffer.indexOf(StringUtils.LF);
        while (idx >= 0) {
            String strSubstring = this.lineBuffer.substring(0, idx);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            callback.invoke(strSubstring);
            this.lineBuffer.delete(0, idx + 1);
            idx = this.lineBuffer.indexOf(StringUtils.LF);
        }
    }

    /* JADX INFO: compiled from: FreshProcessShell.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\tJ\u001e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/sandbox/FreshProcessShell$Companion;", "", "<init>", "()V", "SPAWN_FAILED_PREFIX", "", "configureStdin", "Ljava/lang/ProcessBuilder;", "pb", "configureStdin$app_githubDebug", "TAG", "SEPARATE_STDERR", "", "STDERR_DRAIN_WAIT_MS", "", "MAX_TREE_DEPTH", "", "REAP_GRACE_MS", "EXIT_DIR_NAME", "STATUS_POLL_MS", "OUTPUT_QUIET_MS", "OUTPUT_DRAIN_CAP_MS", "STDERR_SETTLE_MS", "KILL_SETTLE_MS", "STALE_EXIT_FILE_MS", "outputSettled", MainScreenWatch.KEY_NOW, "statusSeenAt", "lastReadAt", "CANCELLED_EXIT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProcessBuilder configureStdin$app_githubDebug(ProcessBuilder pb) {
            Intrinsics.checkNotNullParameter(pb, "pb");
            ProcessBuilder processBuilderRedirectInput = pb.redirectInput(ProcessBuilder.Redirect.from(new File("/dev/null")));
            Intrinsics.checkNotNullExpressionValue(processBuilderRedirectInput, "redirectInput(...)");
            return processBuilderRedirectInput;
        }

        public final boolean outputSettled(long now, long statusSeenAt, long lastReadAt) {
            if (now - statusSeenAt >= 2000) {
                return true;
            }
            return now - statusSeenAt >= 150 && now - lastReadAt >= 150;
        }
    }
}
