package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/db/PartsJsonRow;", "", "partsJson", "", "<init>", "(Ljava/lang/String;)V", "getPartsJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PartsJsonRow {
    public static final int $stable = 0;
    private final String partsJson;

    public static /* synthetic */ PartsJsonRow copy$default(PartsJsonRow partsJsonRow, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partsJsonRow.partsJson;
        }
        return partsJsonRow.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartsJson() {
        return this.partsJson;
    }

    public final PartsJsonRow copy(String partsJson) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        return new PartsJsonRow(partsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartsJsonRow) && Intrinsics.areEqual(this.partsJson, ((PartsJsonRow) other).partsJson);
    }

    public int hashCode() {
        return this.partsJson.hashCode();
    }

    public String toString() {
        return "PartsJsonRow(partsJson=" + this.partsJson + ")";
    }

    public PartsJsonRow(String partsJson) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        this.partsJson = partsJson;
    }

    public final String getPartsJson() {
        return this.partsJson;
    }
}
