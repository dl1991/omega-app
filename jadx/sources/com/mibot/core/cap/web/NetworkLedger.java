package com.mibot.core.cap.web;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.collection.SieveCacheKt;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.WebDownloads;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: NetworkLedger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 I2\u00020\u0001:\u0004FGHIB9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ*\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0014J\u000e\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0003J\u000e\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0003J\u000e\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0003J\u0006\u0010,\u001a\u00020\"J.\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u00101\u001a\u00020*J\u0010\u00102\u001a\u0004\u0018\u00010/2\u0006\u00103\u001a\u00020\u0014J\u0010\u00104\u001a\u0004\u0018\u0001052\u0006\u00103\u001a\u00020\u0014J\u001e\u00106\u001a\u00020\"2\u0006\u00103\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020*J\u0006\u00109\u001a\u00020\u0006J\u0018\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0018\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010>\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0010\u0010?\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u0014H\u0002J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u0019H\u0002J\u0017\u0010B\u001a\u0004\u0018\u00010\u00032\u0006\u0010A\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u00142\u0006\u0010A\u001a\u00020\u0019H\u0002J\u0010\u0010E\u001a\u00020/2\u0006\u0010A\u001a\u00020\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/mibot/core/cap/web/NetworkLedger;", "", "quietMs", "", "staleMs", "maxCaptured", "", "maxBodyBytes", "maxTotalBodyBytes", "<init>", "(JJIII)V", "getQuietMs", "()J", "getStaleMs", "getMaxCaptured", "()I", "getMaxBodyBytes", "getMaxTotalBodyBytes", "flights", "Ljava/util/HashMap;", "", "Lcom/mibot/core/cap/web/NetworkLedger$Flight;", "Lkotlin/collections/HashMap;", "captured", "Ljava/util/LinkedHashMap;", "Lcom/mibot/core/cap/web/NetworkLedger$Entry;", "Lkotlin/collections/LinkedHashMap;", "bodyOrder", "Lkotlin/collections/ArrayDeque;", "bodyTotal", "lastBusyMs", "lastActionBusyMs", "actionSeq", "onEvent", "", "method", "params", "Lkotlinx/serialization/json/JsonObject;", MainScreenWatch.KEY_NOW, "sessionId", "inFlight", "isIdle", "", "actionBusy", "markAction", "list", "", "Lcom/mibot/core/cap/web/CapturedResponse;", "urlContains", "sinceLastAction", "get", "id", "bodyToFetch", "Lcom/mibot/core/cap/web/NetworkLedger$BodyFetch;", "putBody", ChatSearchUnits.BODY, "base64Encoded", "totalBodyBytes", "counts", "f", "end", "key", "pruneStale", "drop", "forgetBody", "e", "size", "(Lcom/mibot/core/cap/web/NetworkLedger$Entry;)Ljava/lang/Long;", "noBodyReason", "view", "BodyFetch", "Flight", "Entry", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkLedger {
    private static final String EVENT_STREAM = "text/event-stream";
    private static final int MAX_FLIGHTS = 512;
    private int actionSeq;
    private final ArrayDeque<String> bodyOrder;
    private int bodyTotal;
    private final LinkedHashMap<String, Entry> captured;
    private final HashMap<String, Flight> flights;
    private long lastActionBusyMs;
    private long lastBusyMs;
    private final int maxBodyBytes;
    private final int maxCaptured;
    private final int maxTotalBodyBytes;
    private final long quietMs;
    private final long staleMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> CAPTURED_TYPES = SetsKt.setOf((Object[]) new String[]{"XHR", "Fetch"});
    private static final Set<String> LONG_LIVED_TYPES = SetsKt.setOf((Object[]) new String[]{"EventSource", "WebSocket", "Media", "Ping", "Prefetch", "CSPViolationReport"});

    public NetworkLedger() {
        this(0L, 0L, 0, 0, 0, 31, null);
    }

    public NetworkLedger(long quietMs, long staleMs, int maxCaptured, int maxBodyBytes, int maxTotalBodyBytes) {
        this.quietMs = quietMs;
        this.staleMs = staleMs;
        this.maxCaptured = maxCaptured;
        this.maxBodyBytes = maxBodyBytes;
        this.maxTotalBodyBytes = maxTotalBodyBytes;
        this.flights = new HashMap<>();
        this.captured = new LinkedHashMap<>();
        this.bodyOrder = new ArrayDeque<>();
        this.lastBusyMs = SieveCacheKt.NodeMetaMask;
        this.lastActionBusyMs = SieveCacheKt.NodeMetaMask;
    }

    public /* synthetic */ NetworkLedger(long j, long j2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 500L : j, (i4 & 2) != 0 ? 10000L : j2, (i4 & 4) != 0 ? 200 : i, (i4 & 8) != 0 ? 262144 : i2, (i4 & 16) != 0 ? 2097152 : i3);
    }

    public final long getQuietMs() {
        return this.quietMs;
    }

    public final long getStaleMs() {
        return this.staleMs;
    }

    public final int getMaxCaptured() {
        return this.maxCaptured;
    }

    public final int getMaxBodyBytes() {
        return this.maxBodyBytes;
    }

    public final int getMaxTotalBodyBytes() {
        return this.maxTotalBodyBytes;
    }

    /* JADX INFO: compiled from: NetworkLedger.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/cap/web/NetworkLedger$BodyFetch;", "", "requestId", "", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getSessionId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BodyFetch {
        private final String requestId;
        private final String sessionId;

        public static /* synthetic */ BodyFetch copy$default(BodyFetch bodyFetch, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bodyFetch.requestId;
            }
            if ((i & 2) != 0) {
                str2 = bodyFetch.sessionId;
            }
            return bodyFetch.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final BodyFetch copy(String requestId, String sessionId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            return new BodyFetch(requestId, sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BodyFetch)) {
                return false;
            }
            BodyFetch bodyFetch = (BodyFetch) other;
            return Intrinsics.areEqual(this.requestId, bodyFetch.requestId) && Intrinsics.areEqual(this.sessionId, bodyFetch.sessionId);
        }

        public int hashCode() {
            return (this.requestId.hashCode() * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode());
        }

        public String toString() {
            return "BodyFetch(requestId=" + this.requestId + ", sessionId=" + this.sessionId + ")";
        }

        public BodyFetch(String requestId, String sessionId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            this.requestId = requestId;
            this.sessionId = sessionId;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: NetworkLedger.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/cap/web/NetworkLedger$Flight;", "", "startedMs", "", "longLived", "", "actionSeq", "", "<init>", "(JZI)V", "getStartedMs", "()J", "getLongLived", "()Z", "setLongLived", "(Z)V", "getActionSeq", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Flight {
        private final int actionSeq;
        private boolean longLived;
        private final long startedMs;

        public Flight(long startedMs, boolean longLived, int actionSeq) {
            this.startedMs = startedMs;
            this.longLived = longLived;
            this.actionSeq = actionSeq;
        }

        public final int getActionSeq() {
            return this.actionSeq;
        }

        public final boolean getLongLived() {
            return this.longLived;
        }

        public final long getStartedMs() {
            return this.startedMs;
        }

        public final void setLongLived(boolean z) {
            this.longLived = z;
        }
    }

    /* JADX INFO: compiled from: NetworkLedger.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0015R\u001a\u0010&\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0010\"\u0004\b>\u0010\u0015R\u001c\u0010?\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0010\"\u0004\bA\u0010\u0015R\u001a\u0010B\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00103\"\u0004\bH\u00105¨\u0006I"}, d2 = {"Lcom/mibot/core/cap/web/NetworkLedger$Entry;", "", "id", "", "requestId", "sessionId", ImagesContract.URL, "method", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "startedMs", "", "actionSeq", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "getId", "()Ljava/lang/String;", "getRequestId", "getSessionId", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getMethod", "setMethod", "getType", "getStartedMs", "()J", "getActionSeq", "()I", NotificationCompat.CATEGORY_STATUS, "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "mime", "getMime", "setMime", "decoded", "getDecoded", "setDecoded", "(J)V", "encoded", "getEncoded", "()Ljava/lang/Long;", "setEncoded", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "fromCache", "", "getFromCache", "()Z", "setFromCache", "(Z)V", "state", "Lcom/mibot/core/cap/web/CapturedResponse$State;", "getState", "()Lcom/mibot/core/cap/web/CapturedResponse$State;", "setState", "(Lcom/mibot/core/cap/web/CapturedResponse$State;)V", "error", "getError", "setError", ChatSearchUnits.BODY, "getBody", "setBody", "bodyBytes", "getBodyBytes", "setBodyBytes", "(I)V", "bodyTruncated", "getBodyTruncated", "setBodyTruncated", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final int actionSeq;
        private String body;
        private int bodyBytes;
        private boolean bodyTruncated;
        private long decoded;
        private Long encoded;
        private String error;
        private boolean fromCache;
        private final String id;
        private String method;
        private String mime;
        private final String requestId;
        private final String sessionId;
        private final long startedMs;
        private CapturedResponse.State state;
        private Integer status;
        private final String type;
        private String url;

        public Entry(String id, String requestId, String sessionId, String url, String method, String type, long startedMs, int actionSeq) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id;
            this.requestId = requestId;
            this.sessionId = sessionId;
            this.url = url;
            this.method = method;
            this.type = type;
            this.startedMs = startedMs;
            this.actionSeq = actionSeq;
            this.state = CapturedResponse.State.PENDING;
        }

        public final String getId() {
            return this.id;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public final String getMethod() {
            return this.method;
        }

        public final void setMethod(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.method = str;
        }

        public final String getType() {
            return this.type;
        }

        public final long getStartedMs() {
            return this.startedMs;
        }

        public final int getActionSeq() {
            return this.actionSeq;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public final void setStatus(Integer num) {
            this.status = num;
        }

        public final String getMime() {
            return this.mime;
        }

        public final void setMime(String str) {
            this.mime = str;
        }

        public final long getDecoded() {
            return this.decoded;
        }

        public final void setDecoded(long j) {
            this.decoded = j;
        }

        public final Long getEncoded() {
            return this.encoded;
        }

        public final void setEncoded(Long l) {
            this.encoded = l;
        }

        public final boolean getFromCache() {
            return this.fromCache;
        }

        public final void setFromCache(boolean z) {
            this.fromCache = z;
        }

        public final CapturedResponse.State getState() {
            return this.state;
        }

        public final void setState(CapturedResponse.State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }

        public final String getError() {
            return this.error;
        }

        public final void setError(String str) {
            this.error = str;
        }

        public final String getBody() {
            return this.body;
        }

        public final void setBody(String str) {
            this.body = str;
        }

        public final int getBodyBytes() {
            return this.bodyBytes;
        }

        public final void setBodyBytes(int i) {
            this.bodyBytes = i;
        }

        public final boolean getBodyTruncated() {
            return this.bodyTruncated;
        }

        public final void setBodyTruncated(boolean z) {
            this.bodyTruncated = z;
        }
    }

    public static /* synthetic */ void onEvent$default(NetworkLedger networkLedger, String str, JsonObject jsonObject, long j, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        networkLedger.onEvent(str, jsonObject, j, str2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void onEvent(String method, JsonObject params, long now, String sessionId) {
        Double doubleOrNull;
        Flight flight;
        JsonObject jsonObject;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        String str3 = INSTANCE.str(params, "requestId");
        if (str3 == null) {
            return;
        }
        String str4 = sessionId == null ? str3 : sessionId + ":" + str3;
        Integer numValueOf = null;
        numValueOf = null;
        switch (method.hashCode()) {
            case -1598938846:
                if (method.equals("Network.responseReceived")) {
                    Object obj = params.get("response");
                    JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                    if (jsonObject2 == null) {
                        return;
                    }
                    String str5 = INSTANCE.str(jsonObject2, "mimeType");
                    if (str5 != null) {
                        String lowerCase = str5.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (StringsKt.startsWith$default(lowerCase, EVENT_STREAM, false, 2, (Object) null) && (flight = this.flights.get(str4)) != null) {
                            flight.setLongLived(true);
                        }
                    }
                    Entry entry = this.captured.get(str4);
                    if (entry != null) {
                        Object obj2 = jsonObject2.get((Object) NotificationCompat.CATEGORY_STATUS);
                        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive != null && (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) != null) {
                            numValueOf = Integer.valueOf((int) doubleOrNull.doubleValue());
                        }
                        entry.setStatus(numValueOf);
                        entry.setMime(str5);
                        if (INSTANCE.bool(jsonObject2, "fromDiskCache") || INSTANCE.bool(jsonObject2, "fromPrefetchCache") || INSTANCE.bool(jsonObject2, "fromServiceWorker")) {
                            entry.setFromCache(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case -908919314:
                if (method.equals("Network.loadingFinished")) {
                    end(str4, now);
                    Entry entry2 = this.captured.get(str4);
                    if (entry2 != null) {
                        entry2.setState(CapturedResponse.State.DONE);
                        entry2.setEncoded(INSTANCE.m8699long(params, "encodedDataLength"));
                        return;
                    }
                    return;
                }
                return;
            case 47120636:
                if (method.equals("Network.requestWillBeSent")) {
                    Object obj3 = params.get("request");
                    JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    if (jsonObject3 == null || (str = INSTANCE.str((jsonObject = jsonObject3), ImagesContract.URL)) == null) {
                        return;
                    }
                    String str6 = INSTANCE.str(params, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                    if (str6 == null) {
                        str6 = "Other";
                    }
                    String str7 = str6;
                    String str8 = INSTANCE.str(jsonObject, "method");
                    if (str8 == null) {
                        str8 = ShareTarget.METHOD_GET;
                    }
                    String str9 = str8;
                    if (this.flights.get(str4) == null) {
                        pruneStale(now);
                        this.flights.put(str4, new Flight(now, LONG_LIVED_TYPES.contains(str7), this.actionSeq));
                    }
                    Flight flight2 = (Flight) MapsKt.getValue(this.flights, str4);
                    if (!flight2.getLongLived()) {
                        this.lastBusyMs = now;
                        if (flight2.getActionSeq() == this.actionSeq) {
                            this.lastActionBusyMs = now;
                        }
                    }
                    Entry entry3 = this.captured.get(str4);
                    if (entry3 != null) {
                        entry3.setUrl(str);
                        entry3.setMethod(str9);
                        return;
                    } else {
                        if (CAPTURED_TYPES.contains(str7)) {
                            this.captured.put(str4, new Entry(str4, str3, sessionId, str, str9, str7, now, this.actionSeq));
                            while (this.captured.size() > this.maxCaptured) {
                                Set<String> setKeySet = this.captured.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                                Object objFirst = CollectionsKt.first(setKeySet);
                                Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                                drop((String) objFirst);
                            }
                            return;
                        }
                        return;
                    }
                }
                break;
            case 1551285140:
                if (method.equals("Network.requestServedFromCache")) {
                    Entry entry4 = this.captured.get(str4);
                    if (entry4 != null) {
                        entry4.setFromCache(true);
                    }
                    return;
                }
                break;
            case 1622802617:
                if (method.equals("Network.loadingFailed")) {
                    end(str4, now);
                    Entry entry5 = this.captured.get(str4);
                    if (entry5 != null) {
                        entry5.setState(CapturedResponse.State.FAILED);
                        String str10 = INSTANCE.str(params, "errorText");
                        if (str10 == null) {
                            str2 = "canceled";
                            if (!INSTANCE.bool(params, "canceled") && (str2 = INSTANCE.str(params, "blockedReason")) == null) {
                                str2 = "failed";
                            }
                        } else {
                            str2 = Boolean.valueOf(true ^ StringsKt.isBlank(str10)).booleanValue() ? str10 : null;
                            if (str2 == null) {
                                str2 = "canceled";
                                if (!INSTANCE.bool(params, "canceled")) {
                                    str2 = "failed";
                                }
                            }
                        }
                        entry5.setError(str2);
                    }
                    return;
                }
                break;
            case 2092135307:
                if (method.equals("Network.dataReceived")) {
                    Entry entry6 = this.captured.get(str4);
                    if (entry6 != null) {
                        long decoded = entry6.getDecoded();
                        Long lM8699long = INSTANCE.m8699long(params, "dataLength");
                        entry6.setDecoded(decoded + (lM8699long != null ? lM8699long.longValue() : 0L));
                        return;
                    }
                    return;
                }
                break;
            default:
                return;
        }
    }

    public final int inFlight(long now) {
        Iterable iterableValues = this.flights.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$count$iv = iterableValues;
        if (((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            Flight it = (Flight) element$iv;
            Intrinsics.checkNotNull(it);
            if (counts(it, now) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final boolean isIdle(long now) {
        return inFlight(now) == 0 && now - this.lastBusyMs >= this.quietMs;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    public final boolean actionBusy(long now) {
        boolean z;
        boolean z2;
        Iterable iterableValues = this.flights.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$any$iv = iterableValues;
        if (!((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Flight it2 = (Flight) element$iv;
                    if (it2.getActionSeq() == this.actionSeq) {
                        Intrinsics.checkNotNull(it2);
                        if (counts(it2, now)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z || now - this.lastActionBusyMs < this.quietMs;
    }

    public final void markAction() {
        this.lastActionBusyMs = SieveCacheKt.NodeMetaMask;
        this.actionSeq++;
    }

    public static /* synthetic */ List list$default(NetworkLedger networkLedger, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return networkLedger.list(str, str2, z);
    }

    public final List<CapturedResponse> list(String urlContains, String method, boolean sinceLastAction) {
        Iterable iterableValues = this.captured.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Entry e = (Entry) element$iv$iv;
            boolean z = true;
            if ((urlContains != null && !StringsKt.contains((CharSequence) e.getUrl(), (CharSequence) urlContains, true)) || ((method != null && !StringsKt.equals(e.getMethod(), method, true)) || (sinceLastAction && e.getActionSeq() != this.actionSeq))) {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Entry it = (Entry) item$iv$iv;
            Intrinsics.checkNotNull(it);
            destination$iv$iv2.add(view(it));
        }
        return (List) destination$iv$iv2;
    }

    public final CapturedResponse get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Entry it = this.captured.get(id);
        if (it != null) {
            return view(it);
        }
        return null;
    }

    public final BodyFetch bodyToFetch(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Entry e = this.captured.get(id);
        if (e != null && e.getBody() == null && noBodyReason(e) == null) {
            return new BodyFetch(e.getRequestId(), e.getSessionId());
        }
        return null;
    }

    public final void putBody(String id, String body, boolean base64Encoded) {
        Object objM13175constructorimpl;
        String text;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(body, "body");
        Entry e = this.captured.get(id);
        if (e == null) {
            return;
        }
        forgetBody(e);
        if (base64Encoded) {
            try {
                Result.Companion companion = Result.INSTANCE;
                NetworkLedger networkLedger = this;
                byte[] bArrDecode = Base64.getDecoder().decode(body);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(new String(bArrDecode, Charsets.UTF_8));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            text = (String) objM13175constructorimpl;
            if (text == null) {
                return;
            }
        } else {
            text = body;
        }
        String kept = text;
        byte[] bytes = kept.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int bytes2 = bytes.length;
        if (bytes2 > this.maxBodyBytes) {
            kept = INSTANCE.cutToBytes(kept, this.maxBodyBytes);
            byte[] bytes3 = kept.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            bytes2 = bytes3.length;
            e.setBodyTruncated(true);
        }
        e.setBody(kept);
        e.setBodyBytes(bytes2);
        this.bodyOrder.addLast(id);
        this.bodyTotal += bytes2;
        while (this.bodyTotal > this.maxTotalBodyBytes && this.bodyOrder.size() > 1) {
            Entry p0 = this.captured.get(this.bodyOrder.removeFirst());
            if (p0 != null) {
                forgetBody(p0);
            }
        }
    }

    /* JADX INFO: renamed from: totalBodyBytes, reason: from getter */
    public final int getBodyTotal() {
        return this.bodyTotal;
    }

    private final boolean counts(Flight f, long now) {
        return !f.getLongLived() && now - f.getStartedMs() < this.staleMs;
    }

    private final void end(String key, long now) {
        Flight f = this.flights.remove(key);
        if (f != null && counts(f, now)) {
            this.lastBusyMs = now;
            if (f.getActionSeq() == this.actionSeq) {
                this.lastActionBusyMs = now;
            }
        }
    }

    private final void pruneStale(final long now) {
        if (this.flights.size() < 512) {
            return;
        }
        Set<Map.Entry<String, Flight>> setEntrySet = this.flights.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.mibot.core.cap.web.NetworkLedger$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NetworkLedger.pruneStale$lambda$11(now, this, (Map.Entry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pruneStale$lambda$11(long $now, NetworkLedger this$0, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $now - ((Flight) it.getValue()).getStartedMs() >= this$0.staleMs;
    }

    private final void drop(String key) {
        Entry p0 = this.captured.remove(key);
        if (p0 != null) {
            forgetBody(p0);
        }
    }

    private final void forgetBody(Entry e) {
        if (e.getBody() == null) {
            return;
        }
        this.bodyTotal -= e.getBodyBytes();
        this.bodyOrder.remove(e.getId());
        e.setBody(null);
        e.setBodyBytes(0);
        e.setBodyTruncated(false);
    }

    private final Long size(Entry e) {
        Long lValueOf = Long.valueOf(e.getDecoded());
        long it = lValueOf.longValue();
        if (!(it > 0)) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            lValueOf = e.getEncoded();
            if (lValueOf == null) {
                return null;
            }
            long it2 = lValueOf.longValue();
            if (!(it2 > 0)) {
                return null;
            }
        }
        return lValueOf;
    }

    private final String noBodyReason(Entry e) {
        if (e.getState() == CapturedResponse.State.FAILED) {
            return "failed";
        }
        if (e.getState() != CapturedResponse.State.DONE) {
            return "not_finished";
        }
        if (!INSTANCE.isText(e.getMime())) {
            return "not_text";
        }
        Long size = size(e);
        if ((size != null ? size.longValue() : 0L) > this.maxBodyBytes) {
            return WebDownloads.TOO_LARGE;
        }
        return null;
    }

    private final CapturedResponse view(Entry e) {
        return new CapturedResponse(e.getId(), e.getUrl(), e.getMethod(), e.getType(), e.getStatus(), e.getMime(), size(e), e.getFromCache(), e.getState(), e.getError(), e.getStartedMs(), e.getBody(), e.getBodyTruncated(), e.getBody() == null ? noBodyReason(e) : null);
    }

    /* JADX INFO: compiled from: NetworkLedger.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0014\u0010\u0014\u001a\u00020\f*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/web/NetworkLedger$Companion;", "", "<init>", "()V", "CAPTURED_TYPES", "", "", "LONG_LIVED_TYPES", "EVENT_STREAM", "MAX_FLIGHTS", "", "isText", "", "mime", "cutToBytes", "s", "max", "str", "Lkotlinx/serialization/json/JsonObject;", "k", "bool", "long", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isText(String mime) {
            String strSubstringBefore$default;
            String m;
            if (mime != null) {
                String lowerCase = mime.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null && (strSubstringBefore$default = StringsKt.substringBefore$default(lowerCase, ';', (String) null, 2, (Object) null)) != null && (m = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
                    return StringsKt.startsWith$default(m, "text/", false, 2, (Object) null) || StringsKt.endsWith$default(m, "json", false, 2, (Object) null) || StringsKt.endsWith$default(m, "+json", false, 2, (Object) null) || StringsKt.endsWith$default(m, "xml", false, 2, (Object) null) || Intrinsics.areEqual(m, "application/javascript");
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String cutToBytes(String s, int max) {
            int n;
            int bytes = 0;
            int i = 0;
            while (i < s.length()) {
                int cp = s.codePointAt(i);
                if (cp < 128) {
                    n = 1;
                } else if (cp < 2048) {
                    n = 2;
                } else {
                    n = cp < 65536 ? 3 : 4;
                }
                if (bytes + n > max) {
                    break;
                }
                bytes += n;
                i += Character.charCount(cp);
            }
            String strSubstring = s.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String str(JsonObject $this$str, String k) {
            Object obj = $this$str.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            JsonPrimitive it = jsonPrimitive;
            if (!it.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean bool(JsonObject $this$bool, String k) {
            Object obj = $this$bool.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: long, reason: not valid java name */
        public final Long m8699long(JsonObject $this$long, String k) {
            Double doubleOrNull;
            Object obj = $this$long.get((Object) k);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
                return null;
            }
            return Long.valueOf((long) doubleOrNull.doubleValue());
        }
    }
}
