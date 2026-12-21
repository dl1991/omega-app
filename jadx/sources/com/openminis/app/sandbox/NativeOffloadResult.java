package com.openminis.app.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeOffload.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/sandbox/NativeOffloadResult;", "", "exitCode", "", "output", "", "<init>", "(ILjava/lang/String;)V", "getExitCode", "()I", "getOutput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeOffloadResult {
    public static final int $stable = 0;
    private final int exitCode;
    private final String output;

    public static /* synthetic */ NativeOffloadResult copy$default(NativeOffloadResult nativeOffloadResult, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nativeOffloadResult.exitCode;
        }
        if ((i2 & 2) != 0) {
            str = nativeOffloadResult.output;
        }
        return nativeOffloadResult.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExitCode() {
        return this.exitCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    public final NativeOffloadResult copy(int exitCode, String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        return new NativeOffloadResult(exitCode, output);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeOffloadResult)) {
            return false;
        }
        NativeOffloadResult nativeOffloadResult = (NativeOffloadResult) other;
        return this.exitCode == nativeOffloadResult.exitCode && Intrinsics.areEqual(this.output, nativeOffloadResult.output);
    }

    public int hashCode() {
        return (Integer.hashCode(this.exitCode) * 31) + this.output.hashCode();
    }

    public String toString() {
        return "NativeOffloadResult(exitCode=" + this.exitCode + ", output=" + this.output + ")";
    }

    public NativeOffloadResult(int exitCode, String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.exitCode = exitCode;
        this.output = output;
    }

    public final int getExitCode() {
        return this.exitCode;
    }

    public final String getOutput() {
        return this.output;
    }
}
