package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/adb/ScanResult;", "", "endpoints", "", "Lcom/mibot/core/adb/AdbEndpoint;", AbstractCircuitBreaker.PROPERTY_NAME, "", AdbTls.ALIAS, "<init>", "(Ljava/util/List;II)V", "getEndpoints", "()Ljava/util/List;", "getOpen", "()I", "getAdb", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScanResult {
    private final int adb;
    private final List<AdbEndpoint> endpoints;
    private final int open;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanResult copy$default(ScanResult scanResult, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = scanResult.endpoints;
        }
        if ((i3 & 2) != 0) {
            i = scanResult.open;
        }
        if ((i3 & 4) != 0) {
            i2 = scanResult.adb;
        }
        return scanResult.copy(list, i, i2);
    }

    public final List<AdbEndpoint> component1() {
        return this.endpoints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdb() {
        return this.adb;
    }

    public final ScanResult copy(List<AdbEndpoint> endpoints, int open, int adb) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        return new ScanResult(endpoints, open, adb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanResult)) {
            return false;
        }
        ScanResult scanResult = (ScanResult) other;
        return Intrinsics.areEqual(this.endpoints, scanResult.endpoints) && this.open == scanResult.open && this.adb == scanResult.adb;
    }

    public int hashCode() {
        return (((this.endpoints.hashCode() * 31) + Integer.hashCode(this.open)) * 31) + Integer.hashCode(this.adb);
    }

    public String toString() {
        return "ScanResult(endpoints=" + this.endpoints + ", open=" + this.open + ", adb=" + this.adb + ")";
    }

    public ScanResult(List<AdbEndpoint> endpoints, int open, int adb) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        this.endpoints = endpoints;
        this.open = open;
        this.adb = adb;
    }

    public final int getAdb() {
        return this.adb;
    }

    public final List<AdbEndpoint> getEndpoints() {
        return this.endpoints;
    }

    public final int getOpen() {
        return this.open;
    }
}
