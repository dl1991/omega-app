package com.mibot.core.cap.sandbox;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.knowledge.ScriptEntry;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH\u0016JJ\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u0014H¦@¢\u0006\u0002\u0010\u0016J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u0019JT\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\tH&J.\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\r\u0018\u00010'2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010!\u001a\u00020\tH&J\u001e\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\rH¦@¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u0012H&J\u0010\u0010.\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH&J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002020\u000f2\u0006\u00103\u001a\u00020\rH&J\u0016\u00104\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u00107J\u001e\u00108\u001a\u00020\t2\u0006\u00103\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0096@¢\u0006\u0002\u00109R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006:"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxPort;", "", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "getTree", "()Lcom/mibot/core/workspace/SandboxTree;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/cap/sandbox/SandboxStatus;", "networkAllowed", "", "run", "Lcom/mibot/core/cap/sandbox/CommandResult;", "workspace", "", "argv", "", "cwd", "timeoutMs", "", "onProgress", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openProcess", "Lcom/mibot/core/cap/sandbox/SandboxProcess;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithPhone", "phone", "Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hostPath", "Ljava/io/File;", "sandboxPath", "forWrite", "files", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "getFiles", "()Lcom/mibot/core/workspace/WorkspaceFileGate;", "hostRoot", "Lkotlin/Pair;", "normalized", "share", "file", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeBytes", "workspaceBytes", "saveOutput", "text", "scriptManifest", "Lcom/mibot/core/knowledge/ScriptEntry;", "skillPath", "awaitReady", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyScript", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxPort {
    Object awaitReady(long j, Continuation<? super SandboxStatus> continuation);

    long freeBytes();

    WorkspaceFileGate getFiles();

    SandboxTree getTree();

    File hostPath(String workspace, String sandboxPath, boolean forWrite);

    Pair<File, String> hostRoot(String workspace, String normalized, boolean forWrite);

    boolean networkAllowed();

    Object openProcess(String str, List<String> list, String str2, Continuation<? super SandboxProcess> continuation);

    Object prepare(Continuation<? super Unit> continuation);

    Object run(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, Continuation<? super CommandResult> continuation);

    Object runWithPhone(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, PhoneCommandHandler phoneCommandHandler, Continuation<? super CommandResult> continuation);

    String saveOutput(String workspace, String text);

    List<ScriptEntry> scriptManifest(String skillPath);

    Object share(File file, String str, Continuation<? super String> continuation);

    SandboxStatus status();

    Object verifyScript(String str, String str2, Continuation<? super Boolean> continuation);

    long workspaceBytes(String workspace);

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean networkAllowed(SandboxPort $this) {
            SandboxStatus sandboxStatusStatus = $this.status();
            SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
            return ready != null && ready.getNetwork();
        }

        public static /* synthetic */ Object openProcess$default(SandboxPort sandboxPort, String str, List list, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openProcess");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return sandboxPort.openProcess(str, list, str2, continuation);
        }

        public static Object openProcess(SandboxPort $this, String workspace, List<String> list, String cwd, Continuation<? super SandboxProcess> continuation) throws SandboxError {
            throw new SandboxError("sandbox_stdio_unsupported", "This device cannot run stdio MCP servers.", true);
        }

        public static Object runWithPhone(SandboxPort $this, String workspace, List<String> list, String cwd, long timeoutMs, Function1<? super String, Unit> function1, PhoneCommandHandler phone, Continuation<? super CommandResult> continuation) {
            return $this.run(workspace, list, cwd, timeoutMs, function1, continuation);
        }

        public static Object awaitReady(SandboxPort $this, long timeoutMs, Continuation<? super SandboxStatus> continuation) {
            return $this.status();
        }

        public static Object prepare(SandboxPort $this, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        public static Object verifyScript(SandboxPort $this, String skillPath, String file, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(true);
        }
    }
}
