package com.openminis.app.mibot.gateway;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.shell.HelperHandoff;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: Gateway.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u000223B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u000e\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u0006J\u0016\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006J,\u0010!\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0006J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006J \u0010$\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u0006J\u0016\u0010(\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006J\"\u0010*\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006J\u000e\u0010.\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0006J\u0018\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0006J \u00100\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayHealth;", "", "<init>", "()V", "map", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/mibot/gateway/GatewayHealth$State;", "version", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getVersion", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "appCtx", "Landroid/content/Context;", "loaded", "", "PREFS", "REGION_COOLDOWN_MS", "REPAIR_COOLDOWN_MS", "init", "", "ctx", "persist", "put", "id", "s", "state", "isUsable", "regionOf", "modelId", "isEntryUsable", "instanceId", "recordFailure", HelperHandoff.KEY_REASON, "recordSuccess", "recordProbe", "o", "Lcom/openminis/app/mibot/gateway/GatewayNet$Outcome;", "label", "recordCheck", "result", "setRepair", "r", "Lcom/openminis/app/mibot/gateway/GatewayHealth$Repair;", AppsAfterTask.KEY_NOTE, "reset", "mirror", "setMirror", ImagesContract.URL, "Repair", "State", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GatewayHealth {
    private static final String PREFS = "mibot_gateway";
    public static final long REGION_COOLDOWN_MS = 1800000;
    public static final long REPAIR_COOLDOWN_MS = 300000;
    private static volatile Context appCtx;
    private static volatile boolean loaded;
    public static final GatewayHealth INSTANCE = new GatewayHealth();
    private static final ConcurrentHashMap<String, State> map = new ConcurrentHashMap<>();
    private static final MutableStateFlow<Long> version = StateFlowKt.MutableStateFlow(0L);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GatewayNet.Kind.values().length];
            try {
                iArr[GatewayNet.Kind.RATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GatewayNet.Kind.OK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[GatewayNet.Kind.AUTH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[GatewayNet.Kind.QUOTA.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[GatewayNet.Kind.NETWORK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayHealth$Repair;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, DebugCoroutineInfoImplKt.RUNNING, "FIXED", "FAILED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Repair {
        NONE,
        RUNNING,
        FIXED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Repair> getEntries() {
            return $ENTRIES;
        }
    }

    private GatewayHealth() {
    }

    /* JADX INFO: compiled from: Gateway.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\u0015\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0016HÆ\u0003J©\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00062\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0016HÆ\u0001J\u0013\u0010=\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006A"}, d2 = {"Lcom/openminis/app/mibot/gateway/GatewayHealth$State;", "", "failures", "", "consecutive", "cooldownUntil", "", "dead", "", "lastError", "", "lastCheckAt", "lastCheck", "okCount", "kind", "Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "latencyMs", "repair", "Lcom/openminis/app/mibot/gateway/GatewayHealth$Repair;", "repairNote", "repairAt", "regionsDown", "", "<init>", "(IIJZLjava/lang/String;JLjava/lang/String;ILcom/openminis/app/mibot/gateway/GatewayNet$Kind;JLcom/openminis/app/mibot/gateway/GatewayHealth$Repair;Ljava/lang/String;JLjava/util/Map;)V", "getFailures", "()I", "getConsecutive", "getCooldownUntil", "()J", "getDead", "()Z", "getLastError", "()Ljava/lang/String;", "getLastCheckAt", "getLastCheck", "getOkCount", "getKind", "()Lcom/openminis/app/mibot/gateway/GatewayNet$Kind;", "getLatencyMs", "getRepair", "()Lcom/openminis/app/mibot/gateway/GatewayHealth$Repair;", "getRepairNote", "getRepairAt", "getRegionsDown", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {
        public static final int $stable = 8;
        private final int consecutive;
        private final long cooldownUntil;
        private final boolean dead;
        private final int failures;
        private final GatewayNet.Kind kind;
        private final String lastCheck;
        private final long lastCheckAt;
        private final String lastError;
        private final long latencyMs;
        private final int okCount;
        private final Map<String, Long> regionsDown;
        private final Repair repair;
        private final long repairAt;
        private final String repairNote;

        public State() {
            this(0, 0, 0L, false, null, 0L, null, 0, null, 0L, null, null, 0L, null, 16383, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, int i, int i2, long j, boolean z, String str, long j2, String str2, int i3, GatewayNet.Kind kind, long j3, Repair repair, String str3, long j4, Map map, int i4, Object obj) {
            return state.copy((i4 & 1) != 0 ? state.failures : i, (i4 & 2) != 0 ? state.consecutive : i2, (i4 & 4) != 0 ? state.cooldownUntil : j, (i4 & 8) != 0 ? state.dead : z, (i4 & 16) != 0 ? state.lastError : str, (i4 & 32) != 0 ? state.lastCheckAt : j2, (i4 & 64) != 0 ? state.lastCheck : str2, (i4 & 128) != 0 ? state.okCount : i3, (i4 & 256) != 0 ? state.kind : kind, (i4 & 512) != 0 ? state.latencyMs : j3, (i4 & 1024) != 0 ? state.repair : repair, (i4 & 2048) != 0 ? state.repairNote : str3, (i4 & 4096) != 0 ? state.repairAt : j4, (i4 & 8192) != 0 ? state.regionsDown : map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFailures() {
            return this.failures;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final long getLatencyMs() {
            return this.latencyMs;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Repair getRepair() {
            return this.repair;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getRepairNote() {
            return this.repairNote;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final long getRepairAt() {
            return this.repairAt;
        }

        public final Map<String, Long> component14() {
            return this.regionsDown;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getConsecutive() {
            return this.consecutive;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getCooldownUntil() {
            return this.cooldownUntil;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDead() {
            return this.dead;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLastError() {
            return this.lastError;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getLastCheckAt() {
            return this.lastCheckAt;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLastCheck() {
            return this.lastCheck;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getOkCount() {
            return this.okCount;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final GatewayNet.Kind getKind() {
            return this.kind;
        }

        public final State copy(int failures, int consecutive, long cooldownUntil, boolean dead, String lastError, long lastCheckAt, String lastCheck, int okCount, GatewayNet.Kind kind, long latencyMs, Repair repair, String repairNote, long repairAt, Map<String, Long> regionsDown) {
            Intrinsics.checkNotNullParameter(repair, "repair");
            Intrinsics.checkNotNullParameter(regionsDown, "regionsDown");
            return new State(failures, consecutive, cooldownUntil, dead, lastError, lastCheckAt, lastCheck, okCount, kind, latencyMs, repair, repairNote, repairAt, regionsDown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.failures == state.failures && this.consecutive == state.consecutive && this.cooldownUntil == state.cooldownUntil && this.dead == state.dead && Intrinsics.areEqual(this.lastError, state.lastError) && this.lastCheckAt == state.lastCheckAt && Intrinsics.areEqual(this.lastCheck, state.lastCheck) && this.okCount == state.okCount && this.kind == state.kind && this.latencyMs == state.latencyMs && this.repair == state.repair && Intrinsics.areEqual(this.repairNote, state.repairNote) && this.repairAt == state.repairAt && Intrinsics.areEqual(this.regionsDown, state.regionsDown);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((Integer.hashCode(this.failures) * 31) + Integer.hashCode(this.consecutive)) * 31) + Long.hashCode(this.cooldownUntil)) * 31) + Boolean.hashCode(this.dead)) * 31) + (this.lastError == null ? 0 : this.lastError.hashCode())) * 31) + Long.hashCode(this.lastCheckAt)) * 31) + (this.lastCheck == null ? 0 : this.lastCheck.hashCode())) * 31) + Integer.hashCode(this.okCount)) * 31) + (this.kind == null ? 0 : this.kind.hashCode())) * 31) + Long.hashCode(this.latencyMs)) * 31) + this.repair.hashCode()) * 31) + (this.repairNote != null ? this.repairNote.hashCode() : 0)) * 31) + Long.hashCode(this.repairAt)) * 31) + this.regionsDown.hashCode();
        }

        public String toString() {
            return "State(failures=" + this.failures + ", consecutive=" + this.consecutive + ", cooldownUntil=" + this.cooldownUntil + ", dead=" + this.dead + ", lastError=" + this.lastError + ", lastCheckAt=" + this.lastCheckAt + ", lastCheck=" + this.lastCheck + ", okCount=" + this.okCount + ", kind=" + this.kind + ", latencyMs=" + this.latencyMs + ", repair=" + this.repair + ", repairNote=" + this.repairNote + ", repairAt=" + this.repairAt + ", regionsDown=" + this.regionsDown + ")";
        }

        public State(int failures, int consecutive, long cooldownUntil, boolean dead, String lastError, long lastCheckAt, String lastCheck, int okCount, GatewayNet.Kind kind, long latencyMs, Repair repair, String repairNote, long repairAt, Map<String, Long> regionsDown) {
            Intrinsics.checkNotNullParameter(repair, "repair");
            Intrinsics.checkNotNullParameter(regionsDown, "regionsDown");
            this.failures = failures;
            this.consecutive = consecutive;
            this.cooldownUntil = cooldownUntil;
            this.dead = dead;
            this.lastError = lastError;
            this.lastCheckAt = lastCheckAt;
            this.lastCheck = lastCheck;
            this.okCount = okCount;
            this.kind = kind;
            this.latencyMs = latencyMs;
            this.repair = repair;
            this.repairNote = repairNote;
            this.repairAt = repairAt;
            this.regionsDown = regionsDown;
        }

        public /* synthetic */ State(int i, int i2, long j, boolean z, String str, long j2, String str2, int i3, GatewayNet.Kind kind, long j3, Repair repair, String str3, long j4, Map map, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0L : j, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? null : str, (i4 & 32) != 0 ? 0L : j2, (i4 & 64) != 0 ? null : str2, (i4 & 128) == 0 ? i3 : 0, (i4 & 256) != 0 ? null : kind, (i4 & 512) != 0 ? 0L : j3, (i4 & 1024) != 0 ? Repair.NONE : repair, (i4 & 2048) == 0 ? str3 : null, (i4 & 4096) != 0 ? 0L : j4, (i4 & 8192) != 0 ? MapsKt.emptyMap() : map);
        }

        public final int getFailures() {
            return this.failures;
        }

        public final int getConsecutive() {
            return this.consecutive;
        }

        public final long getCooldownUntil() {
            return this.cooldownUntil;
        }

        public final boolean getDead() {
            return this.dead;
        }

        public final String getLastError() {
            return this.lastError;
        }

        public final long getLastCheckAt() {
            return this.lastCheckAt;
        }

        public final String getLastCheck() {
            return this.lastCheck;
        }

        public final int getOkCount() {
            return this.okCount;
        }

        public final GatewayNet.Kind getKind() {
            return this.kind;
        }

        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final Repair getRepair() {
            return this.repair;
        }

        public final String getRepairNote() {
            return this.repairNote;
        }

        public final long getRepairAt() {
            return this.repairAt;
        }

        public final Map<String, Long> getRegionsDown() {
            return this.regionsDown;
        }
    }

    public final MutableStateFlow<Long> getVersion() {
        return version;
    }

    public final void init(Context ctx) {
        int i;
        Map regions;
        GatewayNet.Kind kind;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        synchronized (this) {
            int i2 = 0;
            if (loaded) {
                return;
            }
            appCtx = ctx.getApplicationContext();
            loaded = true;
            GatewayHealth gatewayHealth = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                String raw = ctx.getApplicationContext().getSharedPreferences("mibot_gateway", 0).getString("health", null);
                if (raw != null) {
                    JSONObject o = new JSONObject(raw);
                    Iterator<String> itKeys = o.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        Object element$iv = itKeys.next();
                        String id = (String) element$iv;
                        JSONObject j = o.getJSONObject(id);
                        JSONObject r = j.optJSONObject("regions");
                        if (r != null) {
                            Iterator<String> itKeys2 = r.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                            Sequence $this$associateWith$iv = SequencesKt.asSequence(itKeys2);
                            LinkedHashMap result$iv = new LinkedHashMap();
                            for (Object element$iv$iv : $this$associateWith$iv) {
                                int i3 = i2;
                                try {
                                    result$iv.put(element$iv$iv, Long.valueOf(r.getLong((String) element$iv$iv)));
                                    i2 = i3;
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            i = i2;
                            regions = result$iv;
                        } else {
                            i = i2;
                            regions = MapsKt.emptyMap();
                        }
                        ConcurrentHashMap<String, State> concurrentHashMap = map;
                        int iOptInt = j.optInt("failures");
                        boolean zOptBoolean = j.optBoolean("dead");
                        String strOptString = j.optString("lastError");
                        if (strOptString.length() == 0) {
                            strOptString = null;
                        }
                        String str = strOptString;
                        long jOptLong = j.optLong("lastCheckAt");
                        String strOptString2 = j.optString("lastCheck");
                        if (strOptString2.length() == 0) {
                            strOptString2 = null;
                        }
                        String str2 = strOptString2;
                        int iOptInt2 = j.optInt("okCount");
                        String strOptString3 = j.optString("kind");
                        if (strOptString3.length() == 0) {
                            strOptString3 = null;
                        }
                        String k = strOptString3;
                        if (k != null) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(GatewayNet.Kind.valueOf(k));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = null;
                            }
                            kind = (GatewayNet.Kind) objM13175constructorimpl2;
                        } else {
                            kind = null;
                        }
                        long jOptLong2 = j.optLong("latencyMs");
                        String r2 = j.optString("repair");
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Intrinsics.checkNotNull(r2);
                            objM13175constructorimpl = Result.m13175constructorimpl(Repair.valueOf(r2));
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        Repair repair = Repair.NONE;
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = repair;
                        }
                        Repair it = (Repair) objM13175constructorimpl;
                        Repair repair2 = it == Repair.RUNNING ? Repair.NONE : it;
                        String strOptString4 = j.optString("repairNote");
                        if (strOptString4.length() == 0) {
                            strOptString4 = null;
                        }
                        concurrentHashMap.put(id, new State(iOptInt, 0, 0L, zOptBoolean, str, jOptLong, str2, iOptInt2, kind, jOptLong2, repair2, strOptString4, j.optLong("repairAt"), regions, 6, null));
                        i2 = i;
                    }
                }
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    private final void persist() {
        String strName;
        Context ctx = appCtx;
        if (ctx == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GatewayHealth $this$persist_u24lambda_u2416 = this;
            int i = 0;
            JSONObject o = new JSONObject();
            Map $this$forEach$iv = map;
            int $i$f$forEach = 0;
            Iterator<Map.Entry<String, State>> it = $this$forEach$iv.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, State> next = it.next();
                String id = next.getKey();
                State s = next.getValue();
                JSONObject jSONObjectPut = new JSONObject().put("failures", s.getFailures()).put("dead", s.getDead());
                String lastError = s.getLastError();
                String str = "";
                if (lastError == null) {
                    lastError = "";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("lastError", lastError);
                Map $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("lastCheckAt", s.getLastCheckAt());
                String lastCheck = s.getLastCheck();
                if (lastCheck == null) {
                    lastCheck = "";
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("lastCheck", lastCheck).put("okCount", s.getOkCount());
                GatewayNet.Kind kind = s.getKind();
                if (kind == null || (strName = kind.name()) == null) {
                    strName = "";
                }
                JSONObject jSONObjectPut5 = jSONObjectPut4.put("kind", strName).put("latencyMs", s.getLatencyMs()).put("repair", s.getRepair().name());
                String repairNote = s.getRepairNote();
                if (repairNote != null) {
                    str = repairNote;
                }
                JSONObject jSONObjectPut6 = jSONObjectPut5.put("repairNote", str).put("repairAt", s.getRepairAt());
                Map<String, Long> regionsDown = s.getRegionsDown();
                GatewayHealth $this$persist_u24lambda_u2417 = $this$persist_u24lambda_u2416;
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(regionsDown.size()));
                Iterable $this$associateByTo$iv$iv$iv = regionsDown.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    int i2 = i;
                    Object key = it$iv$iv.getKey();
                    Map.Entry it2 = (Map.Entry) element$iv$iv$iv;
                    destination$iv$iv.put(key, Long.valueOf(((Number) it2.getValue()).longValue()));
                    it = it;
                    i = i2;
                }
                o.put(id, jSONObjectPut6.put("regions", new JSONObject(destination$iv$iv)));
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                $this$persist_u24lambda_u2416 = $this$persist_u24lambda_u2417;
                it = it;
                i = i;
            }
            ctx.getSharedPreferences("mibot_gateway", 0).edit().putString("health", o.toString()).apply();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void put(String id, State s) {
        map.put(id, s);
        MutableStateFlow<Long> mutableStateFlow = version;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        persist();
    }

    public final State state(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        State state = map.get(id);
        if (state != null) {
            return state;
        }
        return new State(0, 0, 0L, false, null, 0L, null, 0, null, 0L, null, null, 0L, null, 16383, null);
    }

    public final boolean isUsable(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        State s = map.get(id);
        if (s == null) {
            return true;
        }
        return !s.getDead() && System.currentTimeMillis() >= s.getCooldownUntil();
    }

    public final String regionOf(String modelId) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^([A-Za-z]{2,8}):"), modelId, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final boolean isEntryUsable(String instanceId, String modelId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        if (!isUsable(instanceId)) {
            return false;
        }
        State s = map.get(instanceId);
        if (s == null || s.getRegionsDown().isEmpty()) {
            return true;
        }
        long now = System.currentTimeMillis();
        String r = regionOf(modelId);
        if (r == null) {
            r = "";
        }
        Long l = s.getRegionsDown().get(r);
        if (l == null) {
            return true;
        }
        long until = l.longValue();
        return now >= until;
    }

    public static /* synthetic */ void recordFailure$default(GatewayHealth gatewayHealth, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        gatewayHealth.recordFailure(context, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ff  */
    public final void recordFailure(Context ctx, String id, String reason, String modelId) {
        GatewayNet.Kind kind;
        boolean z;
        GatewayNet.Kind kind2;
        GatewayNet.Kind kind3;
        String it;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (ctx != null) {
            INSTANCE.init(ctx);
        }
        State s = state(id);
        long now = System.currentTimeMillis();
        GatewayNet.Kind kind4 = GatewayNet.INSTANCE.classifyText(reason);
        if (kind4 == GatewayNet.Kind.REGION) {
            if (modelId == null || (it = INSTANCE.regionOf(modelId)) == null) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex("\\b([a-z]{2,8}):\\s*[)）]"), reason, 0, 2, null);
                it = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? "" : groupValues.get(1);
            }
            String region = it;
            put(id, State.copy$default(s, s.getFailures() + 1, 0, 0L, false, StringsKt.take(reason, 200), 0L, null, 0, null, 0L, null, null, 0L, MapsKt.plus(s.getRegionsDown(), TuplesKt.to(region, Long.valueOf(1800000 + now))), 8174, null));
            return;
        }
        int n = s.getConsecutive() + 1;
        long cool = WhenMappings.$EnumSwitchMapping$0[kind4.ordinal()] == 1 ? 120000L : RangesKt.coerceAtMost(30000 << RangesKt.coerceAtMost(n - 1, 5), 600000L);
        int failures = s.getFailures() + 1;
        long j = now + cool;
        String strTake = StringsKt.take(reason, 200);
        if (!s.getDead()) {
            kind = kind4;
            if (kind != GatewayNet.Kind.AUTH) {
                z = false;
            }
            if (kind == GatewayNet.Kind.OTHER || (kind3 = s.getKind()) == null) {
                kind2 = kind;
            } else {
                kind2 = kind3;
            }
            put(id, State.copy$default(s, failures, n, j, z, strTake, now, StringsKt.take(reason, 200), 0, kind2, 0L, null, null, 0L, null, 16000, null));
        }
        kind = kind4;
        z = true;
        if (kind == GatewayNet.Kind.OTHER) {
            kind2 = kind;
        } else {
            kind2 = kind;
        }
        put(id, State.copy$default(s, failures, n, j, z, strTake, now, StringsKt.take(reason, 200), 0, kind2, 0L, null, null, 0L, null, 16000, null));
    }

    public final void recordSuccess(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        State s = state(id);
        put(id, State.copy$default(s, 0, 0, 0L, false, null, 0L, null, s.getOkCount() + 1, GatewayNet.Kind.OK, 0L, null, null, 0L, null, 15985, null));
    }

    public static /* synthetic */ void recordProbe$default(GatewayHealth gatewayHealth, String str, GatewayNet.Outcome outcome, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = outcome.getDetail();
        }
        gatewayHealth.recordProbe(str, outcome, str2);
    }

    public final void recordProbe(String id, GatewayNet.Outcome o, String label) {
        State stateCopy$default;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(label, "label");
        State s = state(id);
        long now = System.currentTimeMillis();
        State base = State.copy$default(s, 0, 0, 0L, false, null, now, StringsKt.take(label, 200), 0, o.getKind(), o.getLatencyMs(), null, null, 0L, null, 15519, null);
        switch (WhenMappings.$EnumSwitchMapping$0[o.getKind().ordinal()]) {
            case 1:
                stateCopy$default = State.copy$default(base, 0, 0, now + 120000, false, label, 0L, null, 0, null, 0L, null, null, 0L, null, 16363, null);
                break;
            case 2:
                stateCopy$default = State.copy$default(base, 0, 0, 0L, false, null, 0L, null, s.getOkCount() + 1, null, 0L, null, null, 0L, null, 16225, null);
                break;
            case 3:
                stateCopy$default = State.copy$default(base, 0, 0, 0L, true, label, 0L, null, 0, null, 0L, null, null, 0L, null, 16359, null);
                break;
            case 4:
                stateCopy$default = State.copy$default(base, 0, 0, now + 600000, false, label, 0L, null, 0, null, 0L, null, null, 0L, null, 16363, null);
                break;
            case 5:
                stateCopy$default = State.copy$default(base, 0, 0, now + 30000, false, label, 0L, null, 0, null, 0L, null, null, 0L, null, 16363, null);
                break;
            default:
                stateCopy$default = State.copy$default(base, 0, 0, 0L, false, label, 0L, null, 0, null, 0L, null, null, 0L, null, 16367, null);
                break;
        }
        put(id, stateCopy$default);
    }

    public final void recordCheck(String id, String result) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        GatewayNet.Kind it = GatewayNet.INSTANCE.classifyText(result);
        GatewayNet.Kind kind = StringsKt.startsWith$default(result, "HTTP 2", false, 2, (Object) null) ? GatewayNet.Kind.OK : it;
        recordProbe(id, new GatewayNet.Outcome(kind, null, 0L, result, null, 16, null), result);
    }

    public static /* synthetic */ void setRepair$default(GatewayHealth gatewayHealth, String str, Repair repair, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        gatewayHealth.setRepair(str, repair, str2);
    }

    public final void setRepair(String id, Repair r, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(r, "r");
        State s = state(id);
        put(id, State.copy$default(s, 0, 0, 0L, false, null, 0L, null, 0, null, 0L, r, note, System.currentTimeMillis(), null, 9215, null));
    }

    public final void reset(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        map.remove(id);
        MutableStateFlow<Long> mutableStateFlow = version;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        persist();
    }

    public final String mirror(Context ctx, String id) {
        String string;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        String str = null;
        String string2 = ctx.getApplicationContext().getSharedPreferences("mibot_gateway", 0).getString("mirror." + id, null);
        if (string2 == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
            return null;
        }
        String str2 = string;
        if (!(str2.length() == 0)) {
            str = str2;
        }
        return str;
    }

    public final void setMirror(Context ctx, String id, String url) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        SharedPreferences.Editor $this$setMirror_u24lambda_u2421 = ctx.getApplicationContext().getSharedPreferences("mibot_gateway", 0).edit();
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            $this$setMirror_u24lambda_u2421.remove("mirror." + id);
        } else {
            $this$setMirror_u24lambda_u2421.putString("mirror." + id, StringsKt.trimEnd(StringsKt.trim((CharSequence) url).toString(), IOUtils.DIR_SEPARATOR_UNIX));
        }
        $this$setMirror_u24lambda_u2421.apply();
        MutableStateFlow<Long> mutableStateFlow = version;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
    }
}
