package com.mibot.core.device;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003Je\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/mibot/core/device/DeviceAccessResult;", "", NotificationCompat.CATEGORY_STATUS, "", "state", "Lcom/mibot/core/device/DeviceState;", "enabled", "", "credentialConfigured", "attemptBlocked", "storedKind", "Lcom/mibot/core/device/CredentialKind;", "detectedKind", "keyguardDiagnostics", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/device/DeviceState;ZZZLcom/mibot/core/device/CredentialKind;Lcom/mibot/core/device/CredentialKind;Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "getState", "()Lcom/mibot/core/device/DeviceState;", "getEnabled", "()Z", "getCredentialConfigured", "getAttemptBlocked", "getStoredKind", "()Lcom/mibot/core/device/CredentialKind;", "getDetectedKind", "getKeyguardDiagnostics", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceAccessResult {
    private final boolean attemptBlocked;
    private final boolean credentialConfigured;
    private final CredentialKind detectedKind;
    private final boolean enabled;
    private final List<String> keyguardDiagnostics;
    private final DeviceState state;
    private final String status;
    private final CredentialKind storedKind;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCredentialConfigured() {
        return this.credentialConfigured;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAttemptBlocked() {
        return this.attemptBlocked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CredentialKind getStoredKind() {
        return this.storedKind;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CredentialKind getDetectedKind() {
        return this.detectedKind;
    }

    public final List<String> component8() {
        return this.keyguardDiagnostics;
    }

    public final DeviceAccessResult copy(String status, DeviceState state, boolean enabled, boolean credentialConfigured, boolean attemptBlocked, CredentialKind storedKind, CredentialKind detectedKind, List<String> keyguardDiagnostics) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(keyguardDiagnostics, "keyguardDiagnostics");
        return new DeviceAccessResult(status, state, enabled, credentialConfigured, attemptBlocked, storedKind, detectedKind, keyguardDiagnostics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceAccessResult)) {
            return false;
        }
        DeviceAccessResult deviceAccessResult = (DeviceAccessResult) other;
        return Intrinsics.areEqual(this.status, deviceAccessResult.status) && Intrinsics.areEqual(this.state, deviceAccessResult.state) && this.enabled == deviceAccessResult.enabled && this.credentialConfigured == deviceAccessResult.credentialConfigured && this.attemptBlocked == deviceAccessResult.attemptBlocked && this.storedKind == deviceAccessResult.storedKind && this.detectedKind == deviceAccessResult.detectedKind && Intrinsics.areEqual(this.keyguardDiagnostics, deviceAccessResult.keyguardDiagnostics);
    }

    public int hashCode() {
        return (((((((((((((this.status.hashCode() * 31) + (this.state == null ? 0 : this.state.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.credentialConfigured)) * 31) + Boolean.hashCode(this.attemptBlocked)) * 31) + (this.storedKind == null ? 0 : this.storedKind.hashCode())) * 31) + (this.detectedKind != null ? this.detectedKind.hashCode() : 0)) * 31) + this.keyguardDiagnostics.hashCode();
    }

    public String toString() {
        return "DeviceAccessResult(status=" + this.status + ", state=" + this.state + ", enabled=" + this.enabled + ", credentialConfigured=" + this.credentialConfigured + ", attemptBlocked=" + this.attemptBlocked + ", storedKind=" + this.storedKind + ", detectedKind=" + this.detectedKind + ", keyguardDiagnostics=" + this.keyguardDiagnostics + ")";
    }

    public DeviceAccessResult(String status, DeviceState state, boolean enabled, boolean credentialConfigured, boolean attemptBlocked, CredentialKind storedKind, CredentialKind detectedKind, List<String> keyguardDiagnostics) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(keyguardDiagnostics, "keyguardDiagnostics");
        this.status = status;
        this.state = state;
        this.enabled = enabled;
        this.credentialConfigured = credentialConfigured;
        this.attemptBlocked = attemptBlocked;
        this.storedKind = storedKind;
        this.detectedKind = detectedKind;
        this.keyguardDiagnostics = keyguardDiagnostics;
    }

    public /* synthetic */ DeviceAccessResult(String str, DeviceState deviceState, boolean z, boolean z2, boolean z3, CredentialKind credentialKind, CredentialKind credentialKind2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, deviceState, z, z2, z3, (i & 32) != 0 ? null : credentialKind, (i & 64) != 0 ? null : credentialKind2, (i & 128) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final DeviceState getState() {
        return this.state;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getAttemptBlocked() {
        return this.attemptBlocked;
    }

    public final boolean getCredentialConfigured() {
        return this.credentialConfigured;
    }

    public final CredentialKind getDetectedKind() {
        return this.detectedKind;
    }

    public final CredentialKind getStoredKind() {
        return this.storedKind;
    }

    public final List<String> getKeyguardDiagnostics() {
        return this.keyguardDiagnostics;
    }
}
