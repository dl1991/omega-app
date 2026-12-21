package com.openminis.app.tools;

import com.openminis.app.scheduled.PrefilledToolCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BatchToolOrder.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/tools/BatchToolOrder;", "", "<init>", "()V", "WRITERS", "", "", "getWRITERS", "()Ljava/util/Set;", "READERS", "getREADERS", "writersBefore", "", "", "index", "names", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BatchToolOrder {
    public static final BatchToolOrder INSTANCE = new BatchToolOrder();
    private static final Set<String> WRITERS = SetsKt.setOf((Object[]) new String[]{PrefilledToolCall.SHELL_TOOL, FileWriteTool.NAME, FileEditTool.NAME});
    private static final Set<String> READERS = SetsKt.setOf((Object[]) new String[]{ReadImageTool.NAME, FileReadTool.NAME});
    public static final int $stable = 8;

    private BatchToolOrder() {
    }

    public final Set<String> getWRITERS() {
        return WRITERS;
    }

    public final Set<String> getREADERS() {
        return READERS;
    }

    public final List<Integer> writersBefore(int index, List<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        if (!(index >= 0 && index < names.size()) || !READERS.contains(names.get(index))) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv = RangesKt.until(0, index);
        Collection destination$iv$iv = new ArrayList();
        for (Integer num : $this$filter$iv) {
            int it = num.intValue();
            if (WRITERS.contains(names.get(it))) {
                destination$iv$iv.add(num);
            }
        }
        return (List) destination$iv$iv;
    }
}
