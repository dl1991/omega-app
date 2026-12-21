package com.openminis.app.mibot.plugins;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/plugins/Row3;", "", "key", "", ChatSearchUnits.TITLE, "desc", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshToolRisk;)V", "getKey", "()Ljava/lang/String;", "getTitle", "getDesc", "getRisk", "()Lcom/openminis/app/mibot/plugins/DshToolRisk;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class Row3 {
    private final String desc;
    private final String key;
    private final DshToolRisk risk;
    private final String title;

    public static /* synthetic */ Row3 copy$default(Row3 row3, String str, String str2, String str3, DshToolRisk dshToolRisk, int i, Object obj) {
        if ((i & 1) != 0) {
            str = row3.key;
        }
        if ((i & 2) != 0) {
            str2 = row3.title;
        }
        if ((i & 4) != 0) {
            str3 = row3.desc;
        }
        if ((i & 8) != 0) {
            dshToolRisk = row3.risk;
        }
        return row3.copy(str, str2, str3, dshToolRisk);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DshToolRisk getRisk() {
        return this.risk;
    }

    public final Row3 copy(String key, String title, String desc, DshToolRisk risk) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(risk, "risk");
        return new Row3(key, title, desc, risk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Row3)) {
            return false;
        }
        Row3 row3 = (Row3) other;
        return Intrinsics.areEqual(this.key, row3.key) && Intrinsics.areEqual(this.title, row3.title) && Intrinsics.areEqual(this.desc, row3.desc) && this.risk == row3.risk;
    }

    public int hashCode() {
        return (((((this.key.hashCode() * 31) + this.title.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.risk.hashCode();
    }

    public String toString() {
        return "Row3(key=" + this.key + ", title=" + this.title + ", desc=" + this.desc + ", risk=" + this.risk + ")";
    }

    public Row3(String key, String title, String desc, DshToolRisk risk) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.key = key;
        this.title = title;
        this.desc = desc;
        this.risk = risk;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getKey() {
        return this.key;
    }

    public final DshToolRisk getRisk() {
        return this.risk;
    }

    public final String getTitle() {
        return this.title;
    }
}
