package com.mibot.core.selfcheck;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/selfcheck/CheckStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Pending", "Running", "Pass", "Partial", "Fail", "Skipped", "passed", "", "getPassed", "()Z", "final", "getFinal", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CheckStatus {
    Pending,
    Running,
    Pass,
    Partial,
    Fail,
    Skipped;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public final boolean getPassed() {
        return this == Pass || this == Partial;
    }

    public final boolean getFinal() {
        return (this == Pending || this == Running) ? false : true;
    }

    public static EnumEntries<CheckStatus> getEntries() {
        return $ENTRIES;
    }
}
