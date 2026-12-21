package com.openminis.app.mibot.vault;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/vault/NullEvals;", "", "showAt", "", "failAt", "<init>", "(II)V", "value", "streak", "getStreak", "()I", "onResult", "Lcom/openminis/app/mibot/vault/NullEvals$Verdict;", "ok", "", "Verdict", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NullEvals {
    public static final int $stable = 8;
    private final int failAt;
    private final int showAt;
    private int streak;

    /* JADX WARN: Illegal instructions before constructor call */
    public NullEvals() {
        int i = 0;
        this(i, i, 3, null);
    }

    public NullEvals(int showAt, int failAt) {
        this.showAt = showAt;
        this.failAt = failAt;
    }

    public /* synthetic */ NullEvals(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 5 : i, (i3 & 2) != 0 ? 40 : i2);
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/NullEvals$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "KEEP_WAITING", "SHOW_STUCK", "FAIL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Verdict {
        OK,
        KEEP_WAITING,
        SHOW_STUCK,
        FAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    public final int getStreak() {
        return this.streak;
    }

    public final Verdict onResult(boolean ok) {
        if (ok) {
            this.streak = 0;
            return Verdict.OK;
        }
        this.streak++;
        if (this.streak >= this.failAt) {
            return Verdict.FAIL;
        }
        return this.streak == this.showAt ? Verdict.SHOW_STUCK : Verdict.KEEP_WAITING;
    }
}
