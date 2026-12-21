package com.openminis.app.mikova.selfhost;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfHostConfig.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/mikova/selfhost/SelfHostState;", "", "enabled", "", "serverUrl", "", "hasApiKey", "<init>", "(ZLjava/lang/String;Z)V", "getEnabled", "()Z", "getServerUrl", "()Ljava/lang/String;", "getHasApiKey", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfHostState {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean hasApiKey;
    private final String serverUrl;

    public SelfHostState() {
        this(false, null, false, 7, null);
    }

    public static /* synthetic */ SelfHostState copy$default(SelfHostState selfHostState, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selfHostState.enabled;
        }
        if ((i & 2) != 0) {
            str = selfHostState.serverUrl;
        }
        if ((i & 4) != 0) {
            z2 = selfHostState.hasApiKey;
        }
        return selfHostState.copy(z, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServerUrl() {
        return this.serverUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasApiKey() {
        return this.hasApiKey;
    }

    public final SelfHostState copy(boolean enabled, String serverUrl, boolean hasApiKey) {
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        return new SelfHostState(enabled, serverUrl, hasApiKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfHostState)) {
            return false;
        }
        SelfHostState selfHostState = (SelfHostState) other;
        return this.enabled == selfHostState.enabled && Intrinsics.areEqual(this.serverUrl, selfHostState.serverUrl) && this.hasApiKey == selfHostState.hasApiKey;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + this.serverUrl.hashCode()) * 31) + Boolean.hashCode(this.hasApiKey);
    }

    public String toString() {
        return "SelfHostState(enabled=" + this.enabled + ", serverUrl=" + this.serverUrl + ", hasApiKey=" + this.hasApiKey + ")";
    }

    public SelfHostState(boolean enabled, String serverUrl, boolean hasApiKey) {
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        this.enabled = enabled;
        this.serverUrl = serverUrl;
        this.hasApiKey = hasApiKey;
    }

    public /* synthetic */ SelfHostState(boolean z, String str, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getServerUrl() {
        return this.serverUrl;
    }

    public final boolean getHasApiKey() {
        return this.hasApiKey;
    }
}
