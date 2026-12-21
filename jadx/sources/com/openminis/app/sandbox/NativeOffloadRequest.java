package com.openminis.app.sandbox;

import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeOffload.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/openminis/app/sandbox/NativeOffloadRequest;", "", HelperHandoff.KEY_PID, "", "argv", "", "", "env", "", "cwd", "sessionId", "<init>", "(ILjava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getPid", "()I", "getArgv", "()Ljava/util/List;", "getEnv", "()Ljava/util/Map;", "getCwd", "()Ljava/lang/String;", "getSessionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeOffloadRequest {
    public static final int $stable = 8;
    private final List<String> argv;
    private final String cwd;
    private final Map<String, String> env;
    private final int pid;
    private final String sessionId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeOffloadRequest copy$default(NativeOffloadRequest nativeOffloadRequest, int i, List list, Map map, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nativeOffloadRequest.pid;
        }
        if ((i2 & 2) != 0) {
            list = nativeOffloadRequest.argv;
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            map = nativeOffloadRequest.env;
        }
        Map map2 = map;
        if ((i2 & 8) != 0) {
            str = nativeOffloadRequest.cwd;
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            str2 = nativeOffloadRequest.sessionId;
        }
        return nativeOffloadRequest.copy(i, list2, map2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPid() {
        return this.pid;
    }

    public final List<String> component2() {
        return this.argv;
    }

    public final Map<String, String> component3() {
        return this.env;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCwd() {
        return this.cwd;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final NativeOffloadRequest copy(int pid, List<String> argv, Map<String, String> env, String cwd, String sessionId) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        return new NativeOffloadRequest(pid, argv, env, cwd, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeOffloadRequest)) {
            return false;
        }
        NativeOffloadRequest nativeOffloadRequest = (NativeOffloadRequest) other;
        return this.pid == nativeOffloadRequest.pid && Intrinsics.areEqual(this.argv, nativeOffloadRequest.argv) && Intrinsics.areEqual(this.env, nativeOffloadRequest.env) && Intrinsics.areEqual(this.cwd, nativeOffloadRequest.cwd) && Intrinsics.areEqual(this.sessionId, nativeOffloadRequest.sessionId);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.pid) * 31) + this.argv.hashCode()) * 31) + this.env.hashCode()) * 31) + this.cwd.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode());
    }

    public String toString() {
        return "NativeOffloadRequest(pid=" + this.pid + ", argv=" + this.argv + ", env=" + this.env + ", cwd=" + this.cwd + ", sessionId=" + this.sessionId + ")";
    }

    public NativeOffloadRequest(int pid, List<String> argv, Map<String, String> env, String cwd, String sessionId) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        this.pid = pid;
        this.argv = argv;
        this.env = env;
        this.cwd = cwd;
        this.sessionId = sessionId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NativeOffloadRequest(int i, List list, Map map, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        if ((i2 & 16) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        this(i, list, map, str, str3);
    }

    public final int getPid() {
        return this.pid;
    }

    public final List<String> getArgv() {
        return this.argv;
    }

    public final Map<String, String> getEnv() {
        return this.env;
    }

    public final String getCwd() {
        return this.cwd;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
