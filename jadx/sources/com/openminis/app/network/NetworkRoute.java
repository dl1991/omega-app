package com.openminis.app.network;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/network/NetworkRoute;", "", "<init>", "()V", "raw", "", "getRaw", "()Ljava/lang/String;", "FollowDefault", "Direct", "Tailscale", "Proxy", "Companion", "Lcom/openminis/app/network/NetworkRoute$Direct;", "Lcom/openminis/app/network/NetworkRoute$FollowDefault;", "Lcom/openminis/app/network/NetworkRoute$Proxy;", "Lcom/openminis/app/network/NetworkRoute$Tailscale;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NetworkRoute {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ NetworkRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/network/NetworkRoute$FollowDefault;", "Lcom/openminis/app/network/NetworkRoute;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FollowDefault extends NetworkRoute {
        public static final int $stable = 0;
        public static final FollowDefault INSTANCE = new FollowDefault();

        private FollowDefault() {
            super(null);
        }
    }

    private NetworkRoute() {
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/network/NetworkRoute$Direct;", "Lcom/openminis/app/network/NetworkRoute;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Direct extends NetworkRoute {
        public static final int $stable = 0;
        public static final Direct INSTANCE = new Direct();

        private Direct() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/network/NetworkRoute$Tailscale;", "Lcom/openminis/app/network/NetworkRoute;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Tailscale extends NetworkRoute {
        public static final int $stable = 0;
        public static final Tailscale INSTANCE = new Tailscale();

        private Tailscale() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/network/NetworkRoute$Proxy;", "Lcom/openminis/app/network/NetworkRoute;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Proxy extends NetworkRoute {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Proxy copy$default(Proxy proxy, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = proxy.id;
            }
            return proxy.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Proxy copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Proxy(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Proxy) && Intrinsics.areEqual(this.id, ((Proxy) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Proxy(id=" + this.id + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Proxy(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    public final String getRaw() {
        if (Intrinsics.areEqual(this, FollowDefault.INSTANCE)) {
            return "default";
        }
        if (Intrinsics.areEqual(this, Direct.INSTANCE)) {
            return "direct";
        }
        if (Intrinsics.areEqual(this, Tailscale.INSTANCE)) {
            return "tailscale";
        }
        if (!(this instanceof Proxy)) {
            throw new NoWhenBranchMatchedException();
        }
        return "proxy:" + ((Proxy) this).getId();
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/network/NetworkRoute$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/network/NetworkRoute;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NetworkRoute parse(String raw) {
            if (Intrinsics.areEqual(raw, "direct")) {
                return Direct.INSTANCE;
            }
            if (Intrinsics.areEqual(raw, "tailscale")) {
                return Tailscale.INSTANCE;
            }
            return (raw == null || !StringsKt.startsWith$default(raw, "proxy:", false, 2, (Object) null)) ? FollowDefault.INSTANCE : new Proxy(StringsKt.removePrefix(raw, (CharSequence) "proxy:"));
        }
    }
}
