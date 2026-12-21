package com.openminis.app.config.confirm;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingConfigChange.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/config/confirm/PendingConfigChange;", "", "id", "", "items", "", "Lcom/openminis/app/config/confirm/PendingConfigChangeItem;", "caption", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getCaption", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingConfigChange {
    public static final int $stable = 8;
    private final String caption;
    private final String id;
    private final List<PendingConfigChangeItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingConfigChange copy$default(PendingConfigChange pendingConfigChange, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingConfigChange.id;
        }
        if ((i & 2) != 0) {
            list = pendingConfigChange.items;
        }
        if ((i & 4) != 0) {
            str2 = pendingConfigChange.caption;
        }
        return pendingConfigChange.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<PendingConfigChangeItem> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    public final PendingConfigChange copy(String id, List<PendingConfigChangeItem> items, String caption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PendingConfigChange(id, items, caption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingConfigChange)) {
            return false;
        }
        PendingConfigChange pendingConfigChange = (PendingConfigChange) other;
        return Intrinsics.areEqual(this.id, pendingConfigChange.id) && Intrinsics.areEqual(this.items, pendingConfigChange.items) && Intrinsics.areEqual(this.caption, pendingConfigChange.caption);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.items.hashCode()) * 31) + (this.caption == null ? 0 : this.caption.hashCode());
    }

    public String toString() {
        return "PendingConfigChange(id=" + this.id + ", items=" + this.items + ", caption=" + this.caption + ")";
    }

    public PendingConfigChange(String id, List<PendingConfigChangeItem> items, String caption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = id;
        this.items = items;
        this.caption = caption;
    }

    public /* synthetic */ PendingConfigChange(String str, List list, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, list, str2);
    }

    public final String getId() {
        return this.id;
    }

    public final List<PendingConfigChangeItem> getItems() {
        return this.items;
    }

    public final String getCaption() {
        return this.caption;
    }
}
