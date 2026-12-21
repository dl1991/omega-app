package com.openminis.app.agent.jobs;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ModelTierResolver.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperModelOrigin;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "PINNED", "INHERITED", "DEFAULT_GROUP", "SUB_GROUP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum HelperModelOrigin {
    PINNED("pinned"),
    INHERITED("inherited"),
    DEFAULT_GROUP("default_group"),
    SUB_GROUP("sub_group");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    HelperModelOrigin(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    public static EnumEntries<HelperModelOrigin> getEntries() {
        return $ENTRIES;
    }
}
