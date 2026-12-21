package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H&¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/adb/LocalPortScanner;", "", "openPorts", "", "", "host", "", "ports", "Lkotlin/ranges/IntRange;", "skip", "", "budgetMs", "", "(Ljava/lang/String;Lkotlin/ranges/IntRange;Ljava/util/Set;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speaksAdbTls", "", "port", "timeoutMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LocalPortScanner {
    Object openPorts(String str, IntRange intRange, Set<Integer> set, long j, Continuation<? super List<Integer>> continuation);

    boolean speaksAdbTls(String host, int port, int timeoutMs);
}
