package com.mibot.core.remote;

import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.mcp.McpRpc;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: RemoteAccess.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0003#$%BW\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00170\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006H\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess;", "", HelperHandoff.KEY_TOKEN, "Lkotlin/Function0;", "", "clock", "", "maxFailures", "", "windowMs", "lockMs", "loopbackToken", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IJJLkotlin/jvm/functions/Function0;)V", "failures", "Ljava/util/HashMap;", "Lcom/mibot/core/remote/RemoteAccess$Failures;", "Lkotlin/collections/HashMap;", "check", "Lcom/mibot/core/remote/RemoteAccess$Verdict;", "req", "Lcom/mibot/core/remote/HttpRequest;", "handle", "Lcom/mibot/core/remote/HttpResponse;", HelperHandoff.KEY_NEXT, "Lkotlin/Function1;", "presented", "matches", "", "given", "expected", "fail", "", "who", MainScreenWatch.KEY_NOW, "Verdict", "Failures", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteAccess {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Long> clock;
    private final HashMap<String, Failures> failures;
    private final long lockMs;
    private final Function0<String> loopbackToken;
    private final int maxFailures;
    private final Function0<String> token;
    private final long windowMs;

    public RemoteAccess(Function0<String> token, Function0<Long> clock, int maxFailures, long windowMs, long lockMs, Function0<String> loopbackToken) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(loopbackToken, "loopbackToken");
        this.token = token;
        this.clock = clock;
        this.maxFailures = maxFailures;
        this.windowMs = windowMs;
        this.lockMs = lockMs;
        this.loopbackToken = loopbackToken;
        this.failures = new HashMap<>();
    }

    public /* synthetic */ RemoteAccess(Function0 function0, Function0 function1, int i, long j, long j2, Function0 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : function1, (i2 & 4) != 0 ? 5 : i, (i2 & 8) != 0 ? 60000L : j, (i2 & 16) == 0 ? j2 : 60000L, (i2 & 32) != 0 ? new Function0() { // from class: com.mibot.core.remote.RemoteAccess.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function2);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess$Verdict;", "", "Pass", "Reject", "Lcom/mibot/core/remote/RemoteAccess$Verdict$Pass;", "Lcom/mibot/core/remote/RemoteAccess$Verdict$Reject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Verdict {

        /* JADX INFO: compiled from: RemoteAccess.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess$Verdict$Pass;", "Lcom/mibot/core/remote/RemoteAccess$Verdict;", "owner", "", "<init>", "(Ljava/lang/String;)V", "getOwner", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Pass implements Verdict {
            private final String owner;

            public static /* synthetic */ Pass copy$default(Pass pass, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pass.owner;
                }
                return pass.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getOwner() {
                return this.owner;
            }

            public final Pass copy(String owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return new Pass(owner);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Pass) && Intrinsics.areEqual(this.owner, ((Pass) other).owner);
            }

            public int hashCode() {
                return this.owner.hashCode();
            }

            public String toString() {
                return "Pass(owner=" + this.owner + ")";
            }

            public Pass(String owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.owner = owner;
            }

            public final String getOwner() {
                return this.owner;
            }
        }

        /* JADX INFO: compiled from: RemoteAccess.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess$Verdict$Reject;", "Lcom/mibot/core/remote/RemoteAccess$Verdict;", NotificationCompat.CATEGORY_STATUS, "", "message", "", "headers", "", "<init>", "(ILjava/lang/String;Ljava/util/Map;)V", "getStatus", "()I", "getMessage", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Reject implements Verdict {
            private final Map<String, String> headers;
            private final String message;
            private final int status;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Reject copy$default(Reject reject, int i, String str, Map map, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = reject.status;
                }
                if ((i2 & 2) != 0) {
                    str = reject.message;
                }
                if ((i2 & 4) != 0) {
                    map = reject.headers;
                }
                return reject.copy(i, str, map);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Map<String, String> component3() {
                return this.headers;
            }

            public final Reject copy(int status, String message, Map<String, String> headers) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(headers, "headers");
                return new Reject(status, message, headers);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reject)) {
                    return false;
                }
                Reject reject = (Reject) other;
                return this.status == reject.status && Intrinsics.areEqual(this.message, reject.message) && Intrinsics.areEqual(this.headers, reject.headers);
            }

            public int hashCode() {
                return (((Integer.hashCode(this.status) * 31) + this.message.hashCode()) * 31) + this.headers.hashCode();
            }

            public String toString() {
                return "Reject(status=" + this.status + ", message=" + this.message + ", headers=" + this.headers + ")";
            }

            public Reject(int status, String message, Map<String, String> headers) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.status = status;
                this.message = message;
                this.headers = headers;
            }

            public /* synthetic */ Reject(int i, String str, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, str, (i2 & 4) != 0 ? MapsKt.emptyMap() : map);
            }

            public final Map<String, String> getHeaders() {
                return this.headers;
            }

            public final String getMessage() {
                return this.message;
            }

            public final int getStatus() {
                return this.status;
            }
        }
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess$Failures;", "", "count", "", "since", "", "lockedUntil", "<init>", "(IJJ)V", "getCount", "()I", "setCount", "(I)V", "getSince", "()J", "setSince", "(J)V", "getLockedUntil", "setLockedUntil", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Failures {
        private int count;
        private long lockedUntil;
        private long since;

        public Failures(int count, long since, long lockedUntil) {
            this.count = count;
            this.since = since;
            this.lockedUntil = lockedUntil;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getLockedUntil() {
            return this.lockedUntil;
        }

        public final long getSince() {
            return this.since;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setLockedUntil(long j) {
            this.lockedUntil = j;
        }

        public final void setSince(long j) {
            this.since = j;
        }
    }

    public final Verdict check(HttpRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        if (req.header(HttpHeaders.ReferrerPolicyValues.ORIGIN) != null) {
            return new Verdict.Reject(403, "Browser requests are not allowed", null, 4, null);
        }
        String who = req.getSource();
        long now = this.clock.invoke().longValue();
        synchronized (this.failures) {
            Failures f = this.failures.get(who);
            if (f != null && f.getLockedUntil() > now) {
                long wait = RangesKt.coerceAtLeast(((f.getLockedUntil() - now) + ((long) 999)) / ((long) 1000), 1L);
                return new Verdict.Reject(429, "Too many failed attempts", MapsKt.mapOf(TuplesKt.to(HttpHeaders.RETRY_AFTER, String.valueOf(wait))));
            }
            Unit unit = Unit.INSTANCE;
            String given = presented(req);
            String loopback = req.getRemote().isLoopbackAddress() ? this.loopbackToken.invoke() : null;
            boolean networkMatch = given != null && matches(given, this.token.invoke());
            boolean usbMatch = given != null && matches(given, loopback);
            if (given == null || (!networkMatch && !usbMatch)) {
                fail(who, now);
                return new Verdict.Reject(401, "Missing or wrong access token", MapsKt.mapOf(TuplesKt.to(HttpHeaders.WWW_AUTHENTICATE, "Bearer")));
            }
            synchronized (this.failures) {
                this.failures.remove(who);
            }
            return new Verdict.Pass(networkMatch ? RemoteOwnership.INSTANCE.of(given) : RemoteOwnership.USB);
        }
    }

    public final HttpResponse handle(HttpRequest req, Function1<? super HttpRequest, HttpResponse> next) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(next, "next");
        Verdict verdict = check(req);
        if (verdict instanceof Verdict.Reject) {
            if (Intrinsics.areEqual(req.getPath(), McpRpc.PATH)) {
                return McpRpc.INSTANCE.transportError(((Verdict.Reject) verdict).getStatus(), ((Verdict.Reject) verdict).getMessage(), ((Verdict.Reject) verdict).getHeaders());
            }
            return RemoteTaskApi.INSTANCE.error(((Verdict.Reject) verdict).getStatus(), "access_denied", ((Verdict.Reject) verdict).getMessage(), ((Verdict.Reject) verdict).getHeaders());
        }
        if (verdict instanceof Verdict.Pass) {
            return next.invoke(req.ownedBy(((Verdict.Pass) verdict).getOwner()));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String presented(HttpRequest req) {
        String h = req.header("authorization");
        if (h == null || h.length() <= 7) {
            return null;
        }
        String strSubstring = h.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!StringsKt.equals(strSubstring, "Bearer ", true)) {
            return null;
        }
        String strSubstring2 = h.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return StringsKt.trim((CharSequence) strSubstring2).toString();
    }

    private final boolean matches(String given, String expected) {
        String str = expected;
        return !(str == null || str.length() == 0) && INSTANCE.same(given, expected);
    }

    private final void fail(String who, long now) {
        Failures failures;
        Object minElem$iv;
        synchronized (this.failures) {
            Map $this$getOrPut$iv = this.failures;
            Failures failures2 = $this$getOrPut$iv.get(who);
            if (failures2 == null) {
                failures = new Failures(0, now, 0L);
                $this$getOrPut$iv.put(who, failures);
            } else {
                failures = failures2;
            }
            Failures f = failures;
            if (now - f.getSince() > this.windowMs) {
                f.setCount(0);
                f.setSince(now);
            }
            f.setCount(f.getCount() + 1);
            if (f.getCount() >= this.maxFailures) {
                f.setLockedUntil(this.lockMs + now);
                f.setCount(0);
                f.setSince(now);
            }
            if (this.failures.size() > 256) {
                Iterable iterableEntrySet = this.failures.entrySet();
                Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
                Iterable $this$minByOrNull$iv = iterableEntrySet;
                Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    minElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        Map.Entry it = (Map.Entry) minElem$iv;
                        long minValue$iv = ((Failures) it.getValue()).getSince();
                        do {
                            Object e$iv = iterator$iv.next();
                            Map.Entry it2 = (Map.Entry) e$iv;
                            long v$iv = ((Failures) it2.getValue()).getSince();
                            if (minValue$iv > v$iv) {
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    minElem$iv = null;
                }
                Map.Entry it3 = (Map.Entry) minElem$iv;
                if (it3 != null) {
                    this.failures.remove(it3.getKey());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/remote/RemoteAccess$Companion;", "", "<init>", "()V", "same", "", "a", "", "b", "privateAddress", "Ljava/net/InetAddress;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean same(String a, String b) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            MessageDigest d = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = a.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] x = d.digest(bytes);
            byte[] bytes2 = b.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] y = d.digest(bytes2);
            return MessageDigest.isEqual(x, y);
        }

        public final boolean privateAddress(InetAddress a) {
            byte[] v4;
            boolean z;
            Intrinsics.checkNotNullParameter(a, "a");
            if (a instanceof Inet4Address) {
                v4 = ((Inet4Address) a).getAddress();
            } else {
                byte[] bArrCopyOfRange = null;
                if (a instanceof Inet6Address) {
                    byte[] b = ((Inet6Address) a).getAddress();
                    Iterable $this$all$iv = RangesKt.until(0, 10);
                    if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                        Iterator it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                int element$iv = ((IntIterator) it).nextInt();
                                int it2 = b[element$iv] == 0 ? 1 : 0;
                                if (it2 == 0) {
                                    z = false;
                                    break;
                                }
                            } else {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = true;
                    }
                    if (z && b[10] == -1 && b[11] == -1) {
                        Intrinsics.checkNotNull(b);
                        bArrCopyOfRange = ArraysKt.copyOfRange(b, 12, 16);
                    }
                    v4 = bArrCopyOfRange;
                } else {
                    v4 = null;
                }
            }
            if (v4 != null) {
                int o0 = v4[0] & 255;
                int o1 = v4[1] & 255;
                if (o0 == 127 || o0 == 10) {
                    return true;
                }
                if (o0 == 172) {
                    if (16 <= o1 && o1 < 32) {
                        return true;
                    }
                }
                if (o0 == 192 && o1 == 168) {
                    return true;
                }
                if (o0 == 100) {
                    if (64 <= o1 && o1 < 128) {
                        return true;
                    }
                }
                return o0 == 169 && o1 == 254;
            }
            if (a.isLoopbackAddress()) {
                return true;
            }
            int b0 = a.getAddress()[0] & 255;
            int b1 = a.getAddress()[1] & 255;
            if ((b0 & 254) != 252) {
                return b0 == 254 && (b1 & 192) == 128;
            }
            return true;
        }
    }
}
