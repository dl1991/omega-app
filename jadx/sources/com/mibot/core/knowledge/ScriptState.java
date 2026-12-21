package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BundledScripts.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/knowledge/ScriptState;", "", "file", "", "runnable", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getFile", "()Ljava/lang/String;", "getRunnable", "()Z", "getReason", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScriptState {
    private final String file;
    private final String reason;
    private final boolean runnable;

    public static /* synthetic */ ScriptState copy$default(ScriptState scriptState, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scriptState.file;
        }
        if ((i & 2) != 0) {
            z = scriptState.runnable;
        }
        if ((i & 4) != 0) {
            str2 = scriptState.reason;
        }
        return scriptState.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRunnable() {
        return this.runnable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final ScriptState copy(String file, boolean runnable, String reason) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new ScriptState(file, runnable, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScriptState)) {
            return false;
        }
        ScriptState scriptState = (ScriptState) other;
        return Intrinsics.areEqual(this.file, scriptState.file) && this.runnable == scriptState.runnable && Intrinsics.areEqual(this.reason, scriptState.reason);
    }

    public int hashCode() {
        return (((this.file.hashCode() * 31) + Boolean.hashCode(this.runnable)) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
    }

    public String toString() {
        return "ScriptState(file=" + this.file + ", runnable=" + this.runnable + ", reason=" + this.reason + ")";
    }

    public ScriptState(String file, boolean runnable, String reason) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.runnable = runnable;
        this.reason = reason;
    }

    public final String getFile() {
        return this.file;
    }

    public final String getReason() {
        return this.reason;
    }

    public final boolean getRunnable() {
        return this.runnable;
    }
}
