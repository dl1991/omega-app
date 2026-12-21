package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.db.FolderEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006&"}, d2 = {"Lcom/mibot/core/adb/ConnectCandidates;", "", "property", "", "mdns", "cache", "connected", "", "scanned", "scanOpen", "scanAdb", FolderEntity.ORIGIN_MANUAL, "<init>", "(IIIZZIIZ)V", "getProperty", "()I", "getMdns", "getCache", "getConnected", "()Z", "getScanned", "getScanOpen", "getScanAdb", "getManual", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConnectCandidates {
    private final int cache;
    private final boolean connected;
    private final boolean manual;
    private final int mdns;
    private final int property;
    private final int scanAdb;
    private final int scanOpen;
    private final boolean scanned;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getProperty() {
        return this.property;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMdns() {
        return this.mdns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCache() {
        return this.cache;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getConnected() {
        return this.connected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getScanned() {
        return this.scanned;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getScanOpen() {
        return this.scanOpen;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getScanAdb() {
        return this.scanAdb;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getManual() {
        return this.manual;
    }

    public final ConnectCandidates copy(int property, int mdns, int cache, boolean connected, boolean scanned, int scanOpen, int scanAdb, boolean manual) {
        return new ConnectCandidates(property, mdns, cache, connected, scanned, scanOpen, scanAdb, manual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectCandidates)) {
            return false;
        }
        ConnectCandidates connectCandidates = (ConnectCandidates) other;
        return this.property == connectCandidates.property && this.mdns == connectCandidates.mdns && this.cache == connectCandidates.cache && this.connected == connectCandidates.connected && this.scanned == connectCandidates.scanned && this.scanOpen == connectCandidates.scanOpen && this.scanAdb == connectCandidates.scanAdb && this.manual == connectCandidates.manual;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.property) * 31) + Integer.hashCode(this.mdns)) * 31) + Integer.hashCode(this.cache)) * 31) + Boolean.hashCode(this.connected)) * 31) + Boolean.hashCode(this.scanned)) * 31) + Integer.hashCode(this.scanOpen)) * 31) + Integer.hashCode(this.scanAdb)) * 31) + Boolean.hashCode(this.manual);
    }

    public String toString() {
        return "ConnectCandidates(property=" + this.property + ", mdns=" + this.mdns + ", cache=" + this.cache + ", connected=" + this.connected + ", scanned=" + this.scanned + ", scanOpen=" + this.scanOpen + ", scanAdb=" + this.scanAdb + ", manual=" + this.manual + ")";
    }

    public ConnectCandidates(int property, int mdns, int cache, boolean connected, boolean scanned, int scanOpen, int scanAdb, boolean manual) {
        this.property = property;
        this.mdns = mdns;
        this.cache = cache;
        this.connected = connected;
        this.scanned = scanned;
        this.scanOpen = scanOpen;
        this.scanAdb = scanAdb;
        this.manual = manual;
    }

    public /* synthetic */ ConnectCandidates(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, boolean z3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, z, (i6 & 16) != 0 ? false : z2, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? false : z3);
    }

    public final int getProperty() {
        return this.property;
    }

    public final int getMdns() {
        return this.mdns;
    }

    public final int getCache() {
        return this.cache;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final boolean getScanned() {
        return this.scanned;
    }

    public final int getScanOpen() {
        return this.scanOpen;
    }

    public final int getScanAdb() {
        return this.scanAdb;
    }

    public final boolean getManual() {
        return this.manual;
    }
}
