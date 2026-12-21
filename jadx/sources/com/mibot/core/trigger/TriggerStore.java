package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\nH&J,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H&J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH&J$\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\bH&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/trigger/TriggerStore;", "", "upsert", "", "trigger", "Lcom/mibot/core/trigger/TriggerDefinition;", "get", "id", "", "all", "", "windows", "Lcom/mibot/core/trigger/TriggerWindow;", "claimDue", "nowMs", "", "eligible", "Lkotlin/Function1;", "", "claimNow", "mark", "key", "state", "Lcom/mibot/core/trigger/TriggerWindowState;", HelperHandoff.KEY_REASON, "retireDeliveredOneShots", "remove", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TriggerStore {
    List<TriggerDefinition> all();

    List<TriggerWindow> claimDue(long nowMs, Function1<? super TriggerDefinition, Boolean> eligible);

    TriggerWindow claimNow(String id, long nowMs);

    TriggerDefinition get(String id);

    boolean mark(String key, TriggerWindowState state, String reason);

    void remove(String id);

    void retireDeliveredOneShots();

    void upsert(TriggerDefinition trigger);

    List<TriggerWindow> windows();

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List claimDue$default(TriggerStore triggerStore, long j, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: claimDue");
            }
            if ((i & 2) != 0) {
                function1 = new Function1() { // from class: com.mibot.core.trigger.TriggerStore$DefaultImpls$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(TriggerStore.DefaultImpls.claimDue$lambda$0((TriggerDefinition) obj2));
                    }
                };
            }
            return triggerStore.claimDue(j, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean claimDue$lambda$0(TriggerDefinition it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return true;
        }

        public static /* synthetic */ boolean mark$default(TriggerStore triggerStore, String str, TriggerWindowState triggerWindowState, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mark");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return triggerStore.mark(str, triggerWindowState, str2);
        }
    }
}
