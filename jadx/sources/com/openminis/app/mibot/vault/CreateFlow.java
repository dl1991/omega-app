package com.openminis.app.mibot.vault;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0003+,-B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0017\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005J\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0005J\u0018\u0010(\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u001dH\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/openminis/app/mibot/vault/CreateFlow;", "", "budgets", "", "Lcom/openminis/app/mibot/vault/AkStep;", "", "<init>", "(Ljava/util/Map;)V", "clock", "Lcom/openminis/app/mibot/vault/StepClock;", "getClock", "()Lcom/openminis/app/mibot/vault/StepClock;", "value", "createdAt", "getCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "confirmedAt", "getConfirmedAt", "", "gaveUp", "getGaveUp", "()Z", "tries", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "lastActAt", "lastPath", "", "noCreateSeen", "s", "begin", "", MainScreenWatch.KEY_NOW, HelperHandoff.KEY_NEXT, "Lcom/openminis/app/mibot/vault/CreateFlow$Decision;", "o", "Lcom/openminis/app/mibot/vault/PageObs;", "hasFreshKey", "bump", "giveUp", "why", "Act", "Decision", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CreateFlow {
    public static final int MAX_TRIES = 3;
    public static final long REVEAL_EVERY = 3000;
    public static final long WAIT_AFTER_ACT = 1600;
    private final StepClock clock;
    private Long confirmedAt;
    private Long createdAt;
    private boolean gaveUp;
    private long lastActAt;
    private String lastPath;
    private int noCreateSeen;
    private final HashMap<AkStep, Integer> tries;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AkStep.values().length];
            try {
                iArr[AkStep.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AkStep.FILL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AkStep.CONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AkStep.READ.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreateFlow() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/vault/CreateFlow$Act;", "", "<init>", "(Ljava/lang/String;I)V", "CLICK_CREATE", "FILL_NAME", "CONFIRM", "REVEAL", "WAIT", "DONE", "NEED_USER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Act {
        CLICK_CREATE,
        FILL_NAME,
        CONFIRM,
        REVEAL,
        WAIT,
        DONE,
        NEED_USER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Act> getEntries() {
            return $ENTRIES;
        }
    }

    public CreateFlow(Map<AkStep, Long> budgets) {
        Intrinsics.checkNotNullParameter(budgets, "budgets");
        this.clock = new StepClock(budgets);
        this.tries = new HashMap<>();
    }

    public /* synthetic */ CreateFlow(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AkStep.INSTANCE.budgets(null) : map);
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/vault/CreateFlow$Decision;", "", "act", "Lcom/openminis/app/mibot/vault/CreateFlow$Act;", HelperHandoff.KEY_REASON, "", "<init>", "(Lcom/openminis/app/mibot/vault/CreateFlow$Act;Ljava/lang/String;)V", "getAct", "()Lcom/openminis/app/mibot/vault/CreateFlow$Act;", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Decision {
        public static final int $stable = 0;
        private final Act act;
        private final String reason;

        public static /* synthetic */ Decision copy$default(Decision decision, Act act, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                act = decision.act;
            }
            if ((i & 2) != 0) {
                str = decision.reason;
            }
            return decision.copy(act, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Act getAct() {
            return this.act;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Decision copy(Act act, String reason) {
            Intrinsics.checkNotNullParameter(act, "act");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Decision(act, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) other;
            return this.act == decision.act && Intrinsics.areEqual(this.reason, decision.reason);
        }

        public int hashCode() {
            return (this.act.hashCode() * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Decision(act=" + this.act + ", reason=" + this.reason + ")";
        }

        public Decision(Act act, String reason) {
            Intrinsics.checkNotNullParameter(act, "act");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.act = act;
            this.reason = reason;
        }

        public /* synthetic */ Decision(Act act, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(act, (i & 2) != 0 ? "" : str);
        }

        public final Act getAct() {
            return this.act;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    public final StepClock getClock() {
        return this.clock;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final Long getConfirmedAt() {
        return this.confirmedAt;
    }

    public final boolean getGaveUp() {
        return this.gaveUp;
    }

    public final int tries(AkStep s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Integer num = this.tries.get(s);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void begin(long now) {
        if (this.clock.getStep().ordinal() < AkStep.CREATE.ordinal()) {
            this.clock.enter(AkStep.CREATE, now);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Decision next(PageObs o, boolean hasFreshKey, long now) {
        Intrinsics.checkNotNullParameter(o, "o");
        int i = 2;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        Object[] objArr16 = 0;
        Object[] objArr17 = 0;
        Object[] objArr18 = 0;
        Object[] objArr19 = 0;
        Object[] objArr20 = 0;
        Object[] objArr21 = 0;
        Object[] objArr22 = 0;
        Object[] objArr23 = 0;
        Object[] objArr24 = 0;
        Object[] objArr25 = 0;
        Object[] objArr26 = 0;
        Object[] objArr27 = 0;
        Object[] objArr28 = 0;
        Object[] objArr29 = 0;
        Object[] objArr30 = 0;
        Object[] objArr31 = 0;
        Object[] objArr32 = 0;
        Object[] objArr33 = 0;
        if (hasFreshKey) {
            return new Decision(Act.DONE, str, i, objArr33 == true ? 1 : 0);
        }
        if (this.gaveUp) {
            return new Decision(Act.WAIT, objArr32 == true ? 1 : 0, i, objArr31 == true ? 1 : 0);
        }
        begin(now);
        if (this.lastPath != null && !Intrinsics.areEqual(o.getPath(), this.lastPath) && this.confirmedAt == null && SetsKt.setOf((Object[]) new AkStep[]{AkStep.FILL, AkStep.CONFIRM}).contains(this.clock.getStep()) && !o.getDialogOpen() && !o.getFormOnPage()) {
            this.clock.enter(AkStep.CREATE, now);
            this.lastActAt = 0L;
        }
        this.lastPath = o.getPath();
        long j = now - this.lastActAt;
        switch (WhenMappings.$EnumSwitchMapping$0[this.clock.getStep().ordinal()]) {
            case 1:
                if (this.createdAt != null && (o.getDialogOpen() || o.getFormOnPage())) {
                    this.clock.enter(AkStep.FILL, now);
                    return next(o, false, now);
                }
                if (this.createdAt == null && o.getFormOnPage() && o.getNameEmpty() && !o.getDialogOpen()) {
                    this.createdAt = Long.valueOf(now);
                    this.clock.enter(AkStep.FILL, now);
                    return next(o, false, now);
                }
                if (j < 1600) {
                    return new Decision(Act.WAIT, objArr8 == true ? 1 : 0, i, objArr7 == true ? 1 : 0);
                }
                if (!o.getCreateFound()) {
                    this.noCreateSeen++;
                    if (this.clock.expired(now)) {
                        return giveUp("没找到「创建 Key」按钮（页面可能改版）");
                    }
                    return new Decision(Act.WAIT, objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
                }
                if (tries(AkStep.CREATE) >= 3) {
                    return this.clock.expired(now) ? giveUp("点了「创建」但没有出现新建窗口") : new Decision(Act.WAIT, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                }
                bump(AkStep.CREATE, now);
                if (this.createdAt == null) {
                    this.createdAt = Long.valueOf(now);
                }
                return new Decision(Act.CLICK_CREATE, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
            case 2:
                if (o.getNameEmpty() && tries(AkStep.FILL) < 2) {
                    bump(AkStep.FILL, now);
                    return new Decision(Act.FILL_NAME, objArr12 == true ? 1 : 0, i, objArr11 == true ? 1 : 0);
                }
                this.clock.enter(AkStep.CONFIRM, now);
                this.lastActAt = (now - 1600) + ((long) 400);
                return new Decision(Act.WAIT, objArr10 == true ? 1 : 0, i, objArr9 == true ? 1 : 0);
            case 3:
                if (this.confirmedAt != null && !o.getDialogOpen() && !o.getFormOnPage()) {
                    this.clock.enter(AkStep.READ, now);
                    return new Decision(Act.WAIT, objArr24 == true ? 1 : 0, i, objArr23 == true ? 1 : 0);
                }
                if (j < 1600) {
                    return new Decision(Act.WAIT, objArr22 == true ? 1 : 0, i, objArr21 == true ? 1 : 0);
                }
                if (this.confirmedAt != null && j > 3000 && ((o.getDialogOpen() || o.getFormOnPage()) && !o.getConfirmFound())) {
                    this.clock.enter(AkStep.READ, now);
                    return new Decision(Act.WAIT, objArr20 == true ? 1 : 0, i, objArr19 == true ? 1 : 0);
                }
                if (!o.getConfirmFound()) {
                    return this.clock.expired(now) ? giveUp("没找到「确认创建」按钮") : new Decision(Act.WAIT, objArr18 == true ? 1 : 0, i, objArr17 == true ? 1 : 0);
                }
                if (tries(AkStep.CONFIRM) >= 3) {
                    this.clock.enter(AkStep.READ, now);
                    return new Decision(Act.WAIT, objArr16 == true ? 1 : 0, i, objArr15 == true ? 1 : 0);
                }
                bump(AkStep.CONFIRM, now);
                if (this.confirmedAt == null) {
                    this.confirmedAt = Long.valueOf(now);
                }
                return new Decision(Act.CONFIRM, objArr14 == true ? 1 : 0, i, objArr13 == true ? 1 : 0);
            case 4:
                if (j >= 3000 && tries(AkStep.READ) < 3) {
                    bump(AkStep.READ, now);
                    return new Decision(Act.REVEAL, objArr28 == true ? 1 : 0, i, objArr27 == true ? 1 : 0);
                }
                if (this.clock.expired(now)) {
                    return giveUp("已尝试新建 Key，但没在页面上读到它");
                }
                return new Decision(Act.WAIT, objArr26 == true ? 1 : 0, i, objArr25 == true ? 1 : 0);
            default:
                return new Decision(Act.WAIT, objArr30 == true ? 1 : 0, i, objArr29 == true ? 1 : 0);
        }
    }

    private final void bump(AkStep s, long now) {
        this.tries.put(s, Integer.valueOf(tries(s) + 1));
        this.lastActAt = now;
    }

    private final Decision giveUp(String why) {
        this.gaveUp = true;
        return new Decision(Act.NEED_USER, why);
    }
}
