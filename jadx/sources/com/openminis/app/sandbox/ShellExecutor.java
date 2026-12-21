package com.openminis.app.sandbox;

import android.content.Context;
import android.util.Log;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ShellExecutor.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00072\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0086@¢\u0006\u0002\u0010\u0018JX\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/sandbox/ShellExecutor;", "", "<init>", "()V", "TAG", "", "DEFAULT_TIMEOUT_MS", "", "value", "Ljava/lang/Process;", "currentProcess", "getCurrentProcess", "()Ljava/lang/Process;", "execute", "Lcom/openminis/app/sandbox/ShellExecutor$ShellResult;", "context", "Landroid/content/Context;", DshToolRegistry.COMMAND_TOOL, "timeout", "environment", "", "lineCallback", "Lkotlin/Function1;", "", "(Landroid/content/Context;Ljava/lang/String;JLjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runOnce", "noSeccomp", "", "(Landroid/content/Context;Ljava/lang/String;JLjava/util/Map;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroyCurrent", "ShellResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellExecutor {
    private static final long DEFAULT_TIMEOUT_MS = 600000;
    private static final String TAG = "ShellExecutor";
    private static volatile Process currentProcess;
    public static final ShellExecutor INSTANCE = new ShellExecutor();
    public static final int $stable = 8;

    private ShellExecutor() {
    }

    /* JADX INFO: compiled from: ShellExecutor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/sandbox/ShellExecutor$ShellResult;", "", "output", "", "exitCode", "", "durationMs", "", "<init>", "(Ljava/lang/String;IJ)V", "getOutput", "()Ljava/lang/String;", "getExitCode", "()I", "getDurationMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShellResult {
        public static final int $stable = 0;
        private final long durationMs;
        private final int exitCode;
        private final String output;

        public static /* synthetic */ ShellResult copy$default(ShellResult shellResult, String str, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = shellResult.output;
            }
            if ((i2 & 2) != 0) {
                i = shellResult.exitCode;
            }
            if ((i2 & 4) != 0) {
                j = shellResult.durationMs;
            }
            return shellResult.copy(str, i, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getExitCode() {
            return this.exitCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        public final ShellResult copy(String output, int exitCode, long durationMs) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new ShellResult(output, exitCode, durationMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShellResult)) {
                return false;
            }
            ShellResult shellResult = (ShellResult) other;
            return Intrinsics.areEqual(this.output, shellResult.output) && this.exitCode == shellResult.exitCode && this.durationMs == shellResult.durationMs;
        }

        public int hashCode() {
            return (((this.output.hashCode() * 31) + Integer.hashCode(this.exitCode)) * 31) + Long.hashCode(this.durationMs);
        }

        public String toString() {
            return "ShellResult(output=" + this.output + ", exitCode=" + this.exitCode + ", durationMs=" + this.durationMs + ")";
        }

        public ShellResult(String output, int exitCode, long durationMs) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
            this.exitCode = exitCode;
            this.durationMs = durationMs;
        }

        public final String getOutput() {
            return this.output;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }
    }

    public final Process getCurrentProcess() {
        return currentProcess;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ShellExecutor$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: ShellExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/ShellExecutor$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ShellExecutor$execute$2", f = "ShellExecutor.kt", i = {}, l = {51, 74}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShellResult>, Object> {
        final /* synthetic */ String $command;
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $environment;
        final /* synthetic */ Function1<String, Unit> $lineCallback;
        final /* synthetic */ long $timeout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Context context, String str, long j, Map<String, String> map, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$command = str;
            this.$timeout = j;
            this.$environment = map;
            this.$lineCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$command, this.$timeout, this.$environment, this.$lineCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShellResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0063  */
        /* JADX WARN: Code duplicated, block: B:20:0x006d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x006e  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ShellResult first;
            ShellResult retried;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!PRootKernel.INSTANCE.isBooted()) {
                        throw new IllegalStateException("PRootKernel must be booted before executing commands".toString());
                    }
                    this.label = 1;
                    Object objRunOnce = ShellExecutor.INSTANCE.runOnce(this.$context, this.$command, this.$timeout, this.$environment, this.$lineCallback, false, this);
                    if (objRunOnce == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRunOnce;
                    first = (ShellResult) $result;
                    if (!SeccompFallbackPolicy.INSTANCE.shouldRetryWithoutSeccomp(Boxing.boxInt(first.getExitCode()), first.getDurationMs(), first.getOutput().length() > 0, false)) {
                        return first;
                    }
                    AppLogger.INSTANCE.warning(ShellExecutor.TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(Boxing.boxInt(first.getExitCode()), first.getDurationMs(), "shell command"));
                    this.label = 2;
                    $result = ShellExecutor.INSTANCE.runOnce(this.$context, this.$command, this.$timeout, this.$environment, this.$lineCallback, true, this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    retried = (ShellResult) $result;
                    if (retried.getExitCode() == 0) {
                        AppLogger.INSTANCE.warning(ShellExecutor.TAG, "[proot-retry] succeeded with PROOT_NO_SECCOMP=1 — this device needs the seccomp workaround (GH#186)");
                    }
                    return retried;
                case 1:
                    ResultKt.throwOnFailure($result);
                    first = (ShellResult) $result;
                    if (!SeccompFallbackPolicy.INSTANCE.shouldRetryWithoutSeccomp(Boxing.boxInt(first.getExitCode()), first.getDurationMs(), first.getOutput().length() > 0, false)) {
                        return first;
                    }
                    AppLogger.INSTANCE.warning(ShellExecutor.TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(Boxing.boxInt(first.getExitCode()), first.getDurationMs(), "shell command"));
                    this.label = 2;
                    $result = ShellExecutor.INSTANCE.runOnce(this.$context, this.$command, this.$timeout, this.$environment, this.$lineCallback, true, this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    retried = (ShellResult) $result;
                    if (retried.getExitCode() == 0) {
                        AppLogger.INSTANCE.warning(ShellExecutor.TAG, "[proot-retry] succeeded with PROOT_NO_SECCOMP=1 — this device needs the seccomp workaround (GH#186)");
                    }
                    return retried;
                case 2:
                    ResultKt.throwOnFailure($result);
                    retried = (ShellResult) $result;
                    if (retried.getExitCode() == 0) {
                        AppLogger.INSTANCE.warning(ShellExecutor.TAG, "[proot-retry] succeeded with PROOT_NO_SECCOMP=1 — this device needs the seccomp workaround (GH#186)");
                    }
                    return retried;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object execute(Context context, String command, long timeout, Map<String, String> map, Function1<? super String, Unit> function1, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, command, timeout, map, function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ShellExecutor$runOnce$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ShellExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/ShellExecutor$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ShellExecutor$runOnce$2", f = "ShellExecutor.kt", i = {0, 0, 0}, l = {146}, m = "invokeSuspend", n = {"output", "exitCode", "startTime"}, s = {"L$0", "L$1", "J$0"})
    static final class C17022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShellResult>, Object> {
        final /* synthetic */ String $command;
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $environment;
        final /* synthetic */ Function1<String, Unit> $lineCallback;
        final /* synthetic */ boolean $noSeccomp;
        final /* synthetic */ long $timeout;
        long J$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17022(String str, Context context, Map<String, String> map, boolean z, long j, Function1<? super String, Unit> function1, Continuation<? super C17022> continuation) {
            super(2, continuation);
            this.$command = str;
            this.$context = context;
            this.$environment = map;
            this.$noSeccomp = z;
            this.$timeout = j;
            this.$lineCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17022(this.$command, this.$context, this.$environment, this.$noSeccomp, this.$timeout, this.$lineCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShellResult> continuation) {
            return ((C17022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:63:0x020c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            StringBuilder output;
            long startTime;
            Ref.IntRef exitCode;
            Process currentProcess;
            Process currentProcess2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List<String> listBuildProotCommand = PRootKernel.INSTANCE.buildProotCommand(this.$command);
                    Log.d(ShellExecutor.TAG, "Executing: " + this.$command);
                    long startTime2 = System.currentTimeMillis();
                    ProcessBuilder processBuilder = new ProcessBuilder(listBuildProotCommand);
                    processBuilder.redirectErrorStream(true);
                    Map<String, String> mapEnvironment = processBuilder.environment();
                    Intrinsics.checkNotNull(mapEnvironment);
                    mapEnvironment.put("PROOT_TMP_DIR", PRootKernel.INSTANCE.getProotTmpDir$app_githubDebug(this.$context).getAbsolutePath());
                    if (PRootKernel.INSTANCE.getNativeLibDir().length() > 0) {
                        mapEnvironment.put("LD_LIBRARY_PATH", PRootKernel.INSTANCE.getNativeLibDir());
                    }
                    if (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) {
                        mapEnvironment.put("PROOT_LOADER", PRootKernel.INSTANCE.getProotLoaderPath());
                    }
                    if (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0) {
                        mapEnvironment.put("PROOT_LOADER_32", PRootKernel.INSTANCE.getProotLoader32Path());
                    }
                    for (Map.Entry<String, String> entry : PRootKernel.INSTANCE.getCustomEnvironment().entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        mapEnvironment.put(key, value);
                    }
                    mapEnvironment.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
                    for (Map.Entry<String, String> entry2 : this.$environment.entrySet()) {
                        String key2 = entry2.getKey();
                        String value2 = entry2.getValue();
                        mapEnvironment.put(key2, value2);
                    }
                    if (this.$noSeccomp) {
                        mapEnvironment.put(SeccompFallbackPolicy.NO_SECCOMP_ENV, "1");
                    }
                    StringBuilder output2 = new StringBuilder();
                    Ref.IntRef exitCode2 = new Ref.IntRef();
                    exitCode2.element = -1;
                    try {
                        long j = this.$timeout;
                        output = output2;
                        try {
                            this.L$0 = output;
                            this.L$1 = exitCode2;
                            this.J$0 = startTime2;
                            this.label = 1;
                            if (TimeoutKt.withTimeout(j, new AnonymousClass1(processBuilder, exitCode2, output2, this.$lineCallback, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            startTime = startTime2;
                            exitCode = exitCode2;
                            long durationMs = System.currentTimeMillis() - startTime;
                            Log.d(ShellExecutor.TAG, "Command completed in " + durationMs + "ms with exit code " + exitCode.element);
                            String string = output.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return new ShellResult(StringsKt.trimEnd((CharSequence) string).toString(), exitCode.element, durationMs);
                        } catch (TimeoutCancellationException e) {
                            startTime = startTime2;
                            exitCode = exitCode2;
                            Log.w(ShellExecutor.TAG, "Command timed out after " + this.$timeout + "ms: " + this.$command);
                            currentProcess2 = ShellExecutor.INSTANCE.getCurrentProcess();
                            if (currentProcess2 != null) {
                                currentProcess2.destroyForcibly();
                            }
                            ShellExecutor shellExecutor = ShellExecutor.INSTANCE;
                            ShellExecutor.currentProcess = null;
                            output.append("\n[Command timed out after " + (this.$timeout / ((long) 1000)) + "s]").append('\n');
                            exitCode.element = ConfigOffloadHandler.EXIT_TIMEOUT;
                        } catch (Exception e2) {
                            e = e2;
                            startTime = startTime2;
                            exitCode = exitCode2;
                            Log.e(ShellExecutor.TAG, "Command failed: " + this.$command, e);
                            currentProcess = ShellExecutor.INSTANCE.getCurrentProcess();
                            if (currentProcess != null) {
                                currentProcess.destroyForcibly();
                            }
                            ShellExecutor shellExecutor2 = ShellExecutor.INSTANCE;
                            ShellExecutor.currentProcess = null;
                            output.append("\n[Error: " + e.getMessage() + "]").append('\n');
                            exitCode.element = -1;
                        }
                    } catch (TimeoutCancellationException e3) {
                        output = output2;
                        startTime = startTime2;
                        exitCode = exitCode2;
                    } catch (Exception e4) {
                        e = e4;
                        output = output2;
                        startTime = startTime2;
                        exitCode = exitCode2;
                    }
                    break;
                case 1:
                    startTime = this.J$0;
                    exitCode = (Ref.IntRef) this.L$1;
                    output = (StringBuilder) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        break;
                    } catch (TimeoutCancellationException e5) {
                        Log.w(ShellExecutor.TAG, "Command timed out after " + this.$timeout + "ms: " + this.$command);
                        currentProcess2 = ShellExecutor.INSTANCE.getCurrentProcess();
                        if (currentProcess2 != null) {
                            currentProcess2.destroyForcibly();
                        }
                        ShellExecutor shellExecutor3 = ShellExecutor.INSTANCE;
                        ShellExecutor.currentProcess = null;
                        output.append("\n[Command timed out after " + (this.$timeout / ((long) 1000)) + "s]").append('\n');
                        exitCode.element = ConfigOffloadHandler.EXIT_TIMEOUT;
                    } catch (Exception e6) {
                        e = e6;
                        Log.e(ShellExecutor.TAG, "Command failed: " + this.$command, e);
                        currentProcess = ShellExecutor.INSTANCE.getCurrentProcess();
                        if (currentProcess != null) {
                            currentProcess.destroyForcibly();
                        }
                        ShellExecutor shellExecutor4 = ShellExecutor.INSTANCE;
                        ShellExecutor.currentProcess = null;
                        output.append("\n[Error: " + e.getMessage() + "]").append('\n');
                        exitCode.element = -1;
                    }
                    long durationMs2 = System.currentTimeMillis() - startTime;
                    Log.d(ShellExecutor.TAG, "Command completed in " + durationMs2 + "ms with exit code " + exitCode.element);
                    String string2 = output.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    return new ShellResult(StringsKt.trimEnd((CharSequence) string2).toString(), exitCode.element, durationMs2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.sandbox.ShellExecutor$runOnce$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ShellExecutor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.sandbox.ShellExecutor$runOnce$2$1", f = "ShellExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $exitCode;
            final /* synthetic */ Function1<String, Unit> $lineCallback;
            final /* synthetic */ StringBuilder $output;
            final /* synthetic */ ProcessBuilder $processBuilder;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(ProcessBuilder processBuilder, Ref.IntRef intRef, StringBuilder sb, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$processBuilder = processBuilder;
                this.$exitCode = intRef;
                this.$output = sb;
                this.$lineCallback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$processBuilder, this.$exitCode, this.$output, this.$lineCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Process process = SpawnSignalMask.INSTANCE.start(this.$processBuilder);
                        ShellExecutor shellExecutor = ShellExecutor.INSTANCE;
                        ShellExecutor.currentProcess = process;
                        try {
                            InputStreamReader inputStreamReader = new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8);
                            StringBuilder sb = this.$output;
                            Function1<String, Unit> function1 = this.$lineCallback;
                            try {
                                InputStreamReader reader = inputStreamReader;
                                char[] buf = new char[4096];
                                StringBuilder lastLineForCallback = new StringBuilder();
                                while (true) {
                                    int it = reader.read(buf);
                                    if (it != -1) {
                                        sb.append(buf, 0, it);
                                        if (function1 != null) {
                                            for (int i = 0; i < it; i++) {
                                                char c = buf[i];
                                                if (c == '\n') {
                                                    String string = lastLineForCallback.toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                    function1.invoke(string);
                                                    StringsKt.clear(lastLineForCallback);
                                                } else if (c != '\r') {
                                                    lastLineForCallback.append(c);
                                                }
                                            }
                                        }
                                    } else {
                                        if (function1 != null) {
                                            if (lastLineForCallback.length() > 0) {
                                                String string2 = lastLineForCallback.toString();
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                function1.invoke(string2);
                                            }
                                        }
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(inputStreamReader, null);
                                        this.$exitCode.element = process.waitFor();
                                        ShellExecutor shellExecutor2 = ShellExecutor.INSTANCE;
                                        ShellExecutor.currentProcess = null;
                                        return Unit.INSTANCE;
                                    }
                                    ShellExecutor shellExecutor3 = ShellExecutor.INSTANCE;
                                    ShellExecutor.currentProcess = null;
                                    throw th;
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(inputStreamReader, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            ShellExecutor shellExecutor4 = ShellExecutor.INSTANCE;
                            ShellExecutor.currentProcess = null;
                            throw th3;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object runOnce(Context context, String command, long timeout, Map<String, String> map, Function1<? super String, Unit> function1, boolean noSeccomp, Continuation<? super ShellResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C17022(command, context, map, noSeccomp, timeout, function1, null), continuation);
    }

    public final void destroyCurrent() {
        Process process = currentProcess;
        if (process != null) {
            Log.i(TAG, "Destroying current process");
            process.destroyForcibly();
            currentProcess = null;
        }
    }
}
