package com.mibot.cap.sandbox;

import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProotDevices.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/ProotDevices;", "", "<init>", "()V", "DEVICE_BINDS", "", "", "getDEVICE_BINDS", "()Ljava/util/List;", "DEV_SYMLINKS", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "getDEV_SYMLINKS", "()Ljava/util/LinkedHashMap;", "bindArgs", "exists", "Lkotlin/Function1;", "", "prepareRootfsDev", "", "rootfs", "Ljava/io/File;", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProotDevices {
    public static final ProotDevices INSTANCE = new ProotDevices();
    private static final List<String> DEVICE_BINDS = CollectionsKt.listOf((Object[]) new String[]{"/dev/null", "/dev/zero", "/dev/random", "/dev/urandom", "/dev/tty", "/dev/ptmx", "/dev/pts"});
    private static final LinkedHashMap<String, String> DEV_SYMLINKS = MapsKt.linkedMapOf(TuplesKt.to("fd", "/proc/self/fd"), TuplesKt.to("stdin", "/proc/self/fd/0"), TuplesKt.to("stdout", "/proc/self/fd/1"), TuplesKt.to("stderr", "/proc/self/fd/2"));
    public static final int $stable = 8;

    private ProotDevices() {
    }

    public final List<String> getDEVICE_BINDS() {
        return DEVICE_BINDS;
    }

    public final LinkedHashMap<String, String> getDEV_SYMLINKS() {
        return DEV_SYMLINKS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List bindArgs$default(ProotDevices prootDevices, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.mibot.cap.sandbox.ProotDevices$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(ProotDevices.bindArgs$lambda$0((String) obj2));
                }
            };
        }
        return prootDevices.bindArgs(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindArgs$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new File(it).exists();
    }

    public final List<String> bindArgs(Function1<? super String, Boolean> exists) {
        Intrinsics.checkNotNullParameter(exists, "exists");
        Iterable $this$filter$iv = DEVICE_BINDS;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (exists.invoke(element$iv$iv).booleanValue()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable<String> $this$flatMap$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (String it : $this$flatMap$iv) {
            Iterable list$iv$iv = CollectionsKt.listOf((Object[]) new String[]{"-b", it});
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        return (List) destination$iv$iv2;
    }

    public final void prepareRootfsDev(File rootfs, WorkspaceFileGate gate) throws SandboxError {
        Intrinsics.checkNotNullParameter(rootfs, "rootfs");
        Intrinsics.checkNotNullParameter(gate, "gate");
        for (Map.Entry<String, String> entry : DEV_SYMLINKS.entrySet()) {
            String name = entry.getKey();
            String target = entry.getValue();
            gate.symlink(rootfs, "dev/" + name, target);
        }
    }
}
