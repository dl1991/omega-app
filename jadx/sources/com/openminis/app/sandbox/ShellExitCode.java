package com.openminis.app.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShellExitCode.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/ShellExitCode;", "", "<init>", "()V", "suffix", "", "code", "", "ensureSuffix", "output", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellExitCode {
    public static final int $stable = 0;
    public static final ShellExitCode INSTANCE = new ShellExitCode();

    private ShellExitCode() {
    }

    public final String suffix(int code) {
        return "(exit code: " + code + ")";
    }

    public final String ensureSuffix(String output, int code) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (StringsKt.endsWith$default(StringsKt.trimEnd((CharSequence) output).toString(), suffix(code), false, 2, (Object) null)) {
            return output;
        }
        return output + StringUtils.LF + suffix(code);
    }
}
