package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvalPairing.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/eval/EvalPairing;", "", "<init>", "()V", "groups", "", "Lcom/mibot/core/eval/EvalTask;", "tasks", "n", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalPairing {
    public static final EvalPairing INSTANCE = new EvalPairing();

    private EvalPairing() {
    }

    public final List<List<EvalTask>> groups(List<EvalTask> tasks, int n) {
        boolean z;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        List left = CollectionsKt.toMutableList((Collection) tasks);
        List out = new ArrayList();
        while (!left.isEmpty()) {
            EvalTask first = (EvalTask) left.remove(0);
            List group = CollectionsKt.mutableListOf(first);
            if (!first.getApps().isEmpty()) {
                Set used = CollectionsKt.toMutableSet(first.getApps());
                Iterator it = left.iterator();
                while (group.size() < n && it.hasNext()) {
                    EvalTask t = (EvalTask) it.next();
                    if (!t.getApps().isEmpty()) {
                        Iterable $this$any$iv = t.getApps();
                        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                            z = false;
                        } else {
                            Iterator it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv = it2.next();
                                    String a = (String) element$iv;
                                    if (used.contains(a)) {
                                        z = true;
                                        break;
                                    }
                                } else {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            group.add(t);
                            CollectionsKt.addAll(used, t.getApps());
                            it.remove();
                        }
                    }
                }
            }
            out.add(group);
        }
        return out;
    }
}
