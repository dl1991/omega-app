package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoredUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/usage/StoredUsageParse;", "", "<init>", "()V", "NoUsage", "Invalid", "Valid", "Lcom/openminis/app/usage/StoredUsageParse$Invalid;", "Lcom/openminis/app/usage/StoredUsageParse$NoUsage;", "Lcom/openminis/app/usage/StoredUsageParse$Valid;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class StoredUsageParse {
    public static final int $stable = 0;

    public /* synthetic */ StoredUsageParse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StoredUsageParse() {
    }

    /* JADX INFO: compiled from: StoredUsage.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/usage/StoredUsageParse$NoUsage;", "Lcom/openminis/app/usage/StoredUsageParse;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoUsage extends StoredUsageParse {
        public static final int $stable = 0;
        public static final NoUsage INSTANCE = new NoUsage();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoUsage)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1216478698;
        }

        public String toString() {
            return "NoUsage";
        }

        private NoUsage() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StoredUsage.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/usage/StoredUsageParse$Invalid;", "Lcom/openminis/app/usage/StoredUsageParse;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Invalid extends StoredUsageParse {
        public static final int $stable = 0;
        public static final Invalid INSTANCE = new Invalid();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Invalid)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1075249025;
        }

        public String toString() {
            return "Invalid";
        }

        private Invalid() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StoredUsage.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/usage/StoredUsageParse$Valid;", "Lcom/openminis/app/usage/StoredUsageParse;", "usage", "Lcom/openminis/app/usage/StoredUsage;", "<init>", "(Lcom/openminis/app/usage/StoredUsage;)V", "getUsage", "()Lcom/openminis/app/usage/StoredUsage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Valid extends StoredUsageParse {
        public static final int $stable = 0;
        private final StoredUsage usage;

        public static /* synthetic */ Valid copy$default(Valid valid, StoredUsage storedUsage, int i, Object obj) {
            if ((i & 1) != 0) {
                storedUsage = valid.usage;
            }
            return valid.copy(storedUsage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StoredUsage getUsage() {
            return this.usage;
        }

        public final Valid copy(StoredUsage usage) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            return new Valid(usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Valid) && Intrinsics.areEqual(this.usage, ((Valid) other).usage);
        }

        public int hashCode() {
            return this.usage.hashCode();
        }

        public String toString() {
            return "Valid(usage=" + this.usage + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Valid(StoredUsage usage) {
            super(null);
            Intrinsics.checkNotNullParameter(usage, "usage");
            this.usage = usage;
        }

        public final StoredUsage getUsage() {
            return this.usage;
        }
    }
}
