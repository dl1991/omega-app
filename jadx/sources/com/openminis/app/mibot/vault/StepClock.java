package com.openminis.app.mibot.vault;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/vault/StepClock;", "", "budgets", "", "Lcom/openminis/app/mibot/vault/AkStep;", "", "<init>", "(Ljava/util/Map;)V", "value", "step", "getStep", "()Lcom/openminis/app/mibot/vault/AkStep;", "since", "getSince", "()J", "flagged", "", "enter", "", "s", MainScreenWatch.KEY_NOW, "elapsed", "expired", "expiredOnce", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StepClock {
    public static final int $stable = 8;
    private final Map<AkStep, Long> budgets;
    private boolean flagged;
    private long since;
    private AkStep step;

    public StepClock(Map<AkStep, Long> budgets) {
        Intrinsics.checkNotNullParameter(budgets, "budgets");
        this.budgets = budgets;
        this.step = AkStep.OPEN;
    }

    public final AkStep getStep() {
        return this.step;
    }

    public final long getSince() {
        return this.since;
    }

    public final void enter(AkStep s, long now) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s != this.step || this.since == 0) {
            this.step = s;
            this.since = now;
            this.flagged = false;
        }
    }

    public final long elapsed(long now) {
        return now - this.since;
    }

    public final boolean expired(long now) {
        if (this.since > 0) {
            long j = now - this.since;
            Long l = this.budgets.get(this.step);
            if (j > (l != null ? l.longValue() : this.step.getBudgetMs())) {
                return true;
            }
        }
        return false;
    }

    public final boolean expiredOnce(long now) {
        if (this.flagged || !expired(now)) {
            return false;
        }
        this.flagged = true;
        return true;
    }
}
