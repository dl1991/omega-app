package com.mibot.core.guard;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OperationGuards.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\"\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005JI\u00101\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\r2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010:J/\u0010;\u001a\u00020<\"\u0004\b\u0000\u0010=*\b\u0012\u0004\u0012\u0002H=0\u001a2\u0006\u0010>\u001a\u0002H=2\b\b\u0002\u0010?\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010@J0\u0010A\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020%2\b\b\u0002\u0010D\u001a\u00020\r2\b\b\u0002\u0010E\u001a\u00020\u001fJ\u0006\u0010F\u001a\u00020<J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010H\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\rJ\b\u0010J\u001a\u00020<H\u0002J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020'02H\u0002J\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\nJ\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010N\u001a\u00020\nH\u0002J\u000e\u0010P\u001a\b\u0012\u0004\u0012\u00020'02H\u0002J\u000e\u0010Q\u001a\b\u0012\u0004\u0012\u00020'02H\u0002J7\u0010R\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010B\u001a\u00020\b2\u0006\u0010S\u001a\u00020\r2\b\b\u0002\u0010T\u001a\u00020\u001f2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010VJ\u0018\u0010W\u001a\u00020\r2\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010T\u001a\u00020\u001fJ\u0006\u0010X\u001a\u00020<J\b\u0010Y\u001a\u00020<H\u0002J&\u0010Z\u001a\b\u0012\u0004\u0012\u00020'022\u0006\u0010B\u001a\u00020\b2\u0006\u0010[\u001a\u00020%2\b\b\u0002\u0010\\\u001a\u00020\rR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0013j\b\u0012\u0004\u0012\u00020\n`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0016j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0016j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\n0\u0013j\b\u0012\u0004\u0012\u00020\n`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010(\u001a\u0004\u0018\u00010'2\b\u0010&\u001a\u0004\u0018\u00010'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006^"}, d2 = {"Lcom/mibot/core/guard/OperationGuards;", "", "stepBudget", "", "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "frameId", "", "frameHash", "", "Ljava/lang/Long;", "acted", "", "effectNoted", "unchanged", "unchangedWarnedAt", "treeBlindActions", "seenStates", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "visits", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "visitsWarnedAt", "trail", "Lkotlin/collections/ArrayDeque;", "cycleWarnedAt", "sinceNewState", "sinceNewWarnedAt", "reads", "Lcom/mibot/core/guard/GuardScope;", "taskReads", "epoch", "consecutiveFailures", "unrecoverableFailures", "recentFailures", "Lkotlinx/serialization/json/JsonObject;", "value", "Lcom/mibot/core/guard/GuardVerdict;", "stop", "getStop", "()Lcom/mibot/core/guard/GuardVerdict;", "unchangedFrames", "getUnchangedFrames", "()I", "progressVersion", "getProgressVersion", "()J", "verdict", "", "code", "severity", "Lcom/mibot/core/guard/Severity;", "evidence", "count", "waysOut", "period", "(Ljava/lang/String;Lcom/mibot/core/guard/Severity;Lkotlinx/serialization/json/JsonObject;IZLjava/lang/Integer;)Ljava/util/List;", "pushCapped", "", ExifInterface.GPS_DIRECTION_TRUE, "v", "cap", "(Lkotlin/collections/ArrayDeque;Ljava/lang/Object;I)V", "beforeAction", "tool", "args", "diagnostic", "scope", "noteAction", "effect", "kind", "treeBlind", "resetNoEffect", "noProgress", "frame", "id", "hash", "arrived", "cycle", "noNewState", "read", "fresh", "window", "fingerprint", "(Ljava/lang/String;ZLcom/mibot/core/guard/GuardScope;Ljava/lang/Long;)Ljava/util/List;", "firstSeen", "pageChanged", NotificationCompat.CATEGORY_PROGRESS, "result", "content", "neutral", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperationGuards {
    private static final Companion Companion = new Companion(null);
    private static final Map<String, String> LEADS = MapsKt.mapOf(TuplesKt.to("repeating_action", "guard.repeating_action"), TuplesKt.to("no_progress", "guard.no_progress"), TuplesKt.to("same_state", "guard.same_state"), TuplesKt.to("state_cycle", "guard.state_cycle"), TuplesKt.to("no_new_state", "guard.no_new_state"), TuplesKt.to("read_loop", "guard.read_loop"), TuplesKt.to("too_many_failures", "guard.too_many_failures"));

    @Deprecated
    public static final String NO_EFFECT = "no_effect";

    @Deprecated
    public static final int TRAIL_KEEP = 64;
    private boolean acted;
    private int consecutiveFailures;
    private int cycleWarnedAt;
    private boolean effectNoted;
    private int epoch;
    private Long frameHash;
    private String frameId;
    private long progressVersion;
    private final GuardScope reads;
    private final ArrayDeque<JsonObject> recentFailures;
    private final HashSet<Long> seenStates;
    private int sinceNewState;
    private int sinceNewWarnedAt;
    private final Integer stepBudget;
    private GuardVerdict stop;
    private final HashSet<Long> taskReads;
    private final ArrayDeque<Long> trail;
    private int treeBlindActions;
    private int unchanged;
    private int unchangedWarnedAt;
    private int unrecoverableFailures;
    private final HashMap<Long, Integer> visits;
    private final HashMap<Long, Integer> visitsWarnedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public OperationGuards() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OperationGuards(Integer stepBudget) {
        this.stepBudget = stepBudget;
        this.seenStates = new HashSet<>();
        this.visits = new HashMap<>();
        this.visitsWarnedAt = new HashMap<>();
        this.trail = new ArrayDeque<>();
        this.reads = new GuardScope(true);
        this.taskReads = new HashSet<>();
        this.recentFailures = new ArrayDeque<>();
    }

    public /* synthetic */ OperationGuards(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    public final GuardVerdict getStop() {
        return this.stop;
    }

    /* JADX INFO: renamed from: getUnchangedFrames, reason: from getter */
    public final int getUnchanged() {
        return this.unchanged;
    }

    public final long getProgressVersion() {
        return this.progressVersion;
    }

    static /* synthetic */ List verdict$default(OperationGuards operationGuards, String str, Severity severity, JsonObject jsonObject, int i, boolean z, Integer num, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 32) != 0) {
            num = null;
        }
        return operationGuards.verdict(str, severity, jsonObject, i, z2, num);
    }

    private final List<GuardVerdict> verdict(String code, Severity severity, JsonObject evidence, int count, boolean waysOut, Integer period) {
        String strJoinToString$default = null;
        if (severity == Severity.Warn) {
            String[] strArr = new String[2];
            strArr[0] = period != null ? Feedback.INSTANCE.format((String) MapsKt.getValue(LEADS, code), TuplesKt.to("count", Integer.valueOf(count)), TuplesKt.to("states", period)) : Feedback.INSTANCE.format((String) MapsKt.getValue(LEADS, code), TuplesKt.to("count", Integer.valueOf(count)));
            strArr[1] = waysOut ? Feedback.INSTANCE.get("guard.ways_out") : null;
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        }
        String nudge = strJoinToString$default;
        GuardVerdict v = new GuardVerdict(code, severity, evidence, nudge);
        if (severity == Severity.Stop) {
            this.stop = v;
        }
        return CollectionsKt.listOf(v);
    }

    private final <T> void pushCapped(ArrayDeque<T> arrayDeque, T t, int cap) {
        arrayDeque.addLast(t);
        if (arrayDeque.size() > cap) {
            arrayDeque.removeFirst();
        }
    }

    static /* synthetic */ void pushCapped$default(OperationGuards operationGuards, ArrayDeque arrayDeque, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            i = 10;
        }
        operationGuards.pushCapped(arrayDeque, obj, i);
    }

    public static /* synthetic */ List beforeAction$default(OperationGuards operationGuards, String str, JsonObject jsonObject, boolean z, GuardScope guardScope, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            guardScope = operationGuards.reads;
        }
        return operationGuards.beforeAction(str, jsonObject, z, guardScope);
    }

    public final List<GuardVerdict> beforeAction(String tool, JsonObject args, boolean diagnostic, GuardScope scope) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return CollectionsKt.emptyList();
    }

    public final void noteAction() {
        this.acted = true;
        this.effectNoted = false;
        this.sinceNewState++;
    }

    public static /* synthetic */ List effect$default(OperationGuards operationGuards, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return operationGuards.effect(str, z);
    }

    public final List<GuardVerdict> effect(String kind, boolean treeBlind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.effectNoted = true;
        if (Intrinsics.areEqual(kind, NO_EFFECT)) {
            this.unchanged++;
            if (treeBlind) {
                this.treeBlindActions++;
            }
            return noProgress();
        }
        resetNoEffect();
        return CollectionsKt.emptyList();
    }

    private final void resetNoEffect() {
        this.unchanged = 0;
        this.unchangedWarnedAt = 0;
        this.treeBlindActions = 0;
    }

    private final List<GuardVerdict> noProgress() {
        if (this.treeBlindActions >= 2) {
            Severity severity = this.unchanged >= 3 ? Severity.Stop : Severity.Warn;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "unchanged", Integer.valueOf(this.unchanged));
            JsonElementBuildersKt.put(builder$iv, "treeBlind", (Boolean) true);
            JsonElementBuildersKt.put(builder$iv, "treeBlindActions", Integer.valueOf(this.treeBlindActions));
            Unit unit = Unit.INSTANCE;
            return verdict$default(this, "no_progress", severity, builder$iv.build(), this.unchanged, false, null, 48, null);
        }
        GuardRules.Rung rung = GuardRules.INSTANCE.climb(this.unchanged, GuardRules.INSTANCE.getNO_EFFECT_LADDER(), this.unchangedWarnedAt, true);
        if (rung == null) {
            return CollectionsKt.emptyList();
        }
        this.unchangedWarnedAt = rung.getThreshold();
        Severity severity2 = rung.getSeverity();
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "unchanged", Integer.valueOf(this.unchanged));
        Unit unit2 = Unit.INSTANCE;
        return verdict$default(this, "no_progress", severity2, builder$iv2.build(), this.unchanged, false, null, 48, null);
    }

    public final List<GuardVerdict> frame(String id, long hash) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(this.frameId, id)) {
            return CollectionsKt.emptyList();
        }
        Long l = this.frameHash;
        boolean same = l != null && l.longValue() == hash;
        boolean didAct = this.acted;
        boolean noted = this.effectNoted;
        this.acted = false;
        this.effectNoted = false;
        this.frameId = id;
        this.frameHash = Long.valueOf(hash);
        List out = new ArrayList();
        if (!same) {
            pageChanged();
            if (this.seenStates.add(Long.valueOf(hash))) {
                progress();
            }
        }
        if (didAct && !noted) {
            if (same) {
                this.unchanged++;
                CollectionsKt.addAll(out, noProgress());
            } else {
                resetNoEffect();
            }
        }
        if (didAct) {
            CollectionsKt.addAll(out, noNewState());
        }
        return out;
    }

    private final List<GuardVerdict> arrived(long hash) {
        Integer num = this.visits.get(Long.valueOf(hash));
        int n = (num != null ? num.intValue() : 1) + 1;
        this.visits.put(Long.valueOf(hash), Integer.valueOf(n));
        if (GuardRules.INSTANCE.cycle(CollectionsKt.toList(this.trail)) != null) {
            return CollectionsKt.emptyList();
        }
        GuardRules guardRules = GuardRules.INSTANCE;
        List<Integer> listSameStateLadder = GuardRules.INSTANCE.sameStateLadder(this.stepBudget);
        Integer num2 = this.visitsWarnedAt.get(Long.valueOf(hash));
        GuardRules.Rung rung = guardRules.climb(n, listSameStateLadder, num2 != null ? num2.intValue() : 0, true);
        if (rung == null) {
            return CollectionsKt.emptyList();
        }
        this.visitsWarnedAt.put(Long.valueOf(hash), Integer.valueOf(rung.getThreshold()));
        Severity severity = rung.getSeverity();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "visits", Integer.valueOf(n));
        Unit unit = Unit.INSTANCE;
        return verdict$default(this, "same_state", severity, builder$iv.build(), n, false, null, 48, null);
    }

    private final List<GuardVerdict> cycle() {
        GuardRules.Cycle c = GuardRules.INSTANCE.cycle(CollectionsKt.toList(this.trail));
        if (c == null) {
            this.cycleWarnedAt = 0;
            return CollectionsKt.emptyList();
        }
        GuardRules.Rung rung = GuardRules.INSTANCE.climb(c.getRounds(), GuardRules.INSTANCE.cycleLadder(this.stepBudget), this.cycleWarnedAt, true);
        if (rung == null) {
            return CollectionsKt.emptyList();
        }
        this.cycleWarnedAt = rung.getThreshold();
        Severity severity = rung.getSeverity();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "states", Integer.valueOf(c.getPeriod()));
        JsonElementBuildersKt.put(builder$iv, "rounds", Integer.valueOf(c.getRounds()));
        Unit unit = Unit.INSTANCE;
        return verdict$default(this, "state_cycle", severity, builder$iv.build(), c.getRounds(), false, Integer.valueOf(c.getPeriod()), 16, null);
    }

    private final List<GuardVerdict> noNewState() {
        GuardRules.Rung rung = GuardRules.INSTANCE.climb(this.sinceNewState, GuardRules.INSTANCE.noNewStateLadder(this.stepBudget), this.sinceNewWarnedAt, false);
        if (rung == null) {
            return CollectionsKt.emptyList();
        }
        this.sinceNewWarnedAt = rung.getThreshold();
        Severity severity = rung.getSeverity();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "actions", Integer.valueOf(this.sinceNewState));
        Unit unit = Unit.INSTANCE;
        return verdict$default(this, "no_new_state", severity, builder$iv.build(), this.sinceNewState, false, null, 48, null);
    }

    public static /* synthetic */ List read$default(OperationGuards operationGuards, String str, boolean z, GuardScope guardScope, Long l, int i, Object obj) {
        if ((i & 4) != 0) {
            guardScope = operationGuards.reads;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        return operationGuards.read(str, z, guardScope, l);
    }

    public final List<GuardVerdict> read(String tool, boolean fresh, GuardScope window, Long fingerprint) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(window, "window");
        if (fresh) {
            if (fingerprint == null || this.taskReads.add(fingerprint)) {
                progress();
            }
            return CollectionsKt.emptyList();
        }
        window.sync$core(this.epoch);
        window.setRereads$core(window.getRereads() + 1);
        int n = window.getRereads();
        GuardRules.Rung rung = GuardRules.INSTANCE.climb(n, GuardRules.INSTANCE.getREREAD_LADDER(), window.getWarnedAt(), window.getCanStop());
        if (rung == null) {
            return CollectionsKt.emptyList();
        }
        window.setWarnedAt$core(rung.getThreshold());
        Severity severity = rung.getSeverity();
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "tool", tool);
        JsonElementBuildersKt.put(builder$iv, "rereadsOfUnchangedPage", Integer.valueOf(n));
        Unit unit = Unit.INSTANCE;
        return verdict$default(this, "read_loop", severity, builder$iv.build(), n, false, null, 48, null);
    }

    public static /* synthetic */ boolean firstSeen$default(OperationGuards operationGuards, long j, GuardScope guardScope, int i, Object obj) {
        if ((i & 2) != 0) {
            guardScope = operationGuards.reads;
        }
        return operationGuards.firstSeen(j, guardScope);
    }

    public final boolean firstSeen(long fingerprint, GuardScope window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.sync$core(this.epoch);
        return window.getSeen$core().add(Long.valueOf(fingerprint));
    }

    public final void pageChanged() {
        this.epoch++;
    }

    private final void progress() {
        this.progressVersion++;
        resetNoEffect();
        this.sinceNewState = 0;
        this.sinceNewWarnedAt = 0;
        GuardVerdict guardVerdict = this.stop;
        if (!Intrinsics.areEqual(guardVerdict != null ? guardVerdict.getCode() : null, "no_progress")) {
            GuardVerdict guardVerdict2 = this.stop;
            if (!Intrinsics.areEqual(guardVerdict2 != null ? guardVerdict2.getCode() : null, "read_loop")) {
                return;
            }
        }
        this.stop = null;
    }

    public static /* synthetic */ List result$default(OperationGuards operationGuards, String str, JsonObject jsonObject, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return operationGuards.result(str, jsonObject, z);
    }

    public final List<GuardVerdict> result(String tool, JsonObject content, boolean neutral) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(content, "content");
        Object obj = content.get("ok");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        Boolean ok = jsonPrimitive != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive) : null;
        Object obj2 = content.get("counts_as_failure");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        Boolean countsAsFailure = jsonPrimitive2 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive2) : null;
        if (neutral || Intrinsics.areEqual((Object) countsAsFailure, (Object) false) || !Intrinsics.areEqual((Object) ok, (Object) false)) {
            this.consecutiveFailures = 0;
            this.unrecoverableFailures = 0;
            return CollectionsKt.emptyList();
        }
        Object obj3 = content.get("recoverable");
        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        boolean recoverable = !(jsonPrimitive3 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive3), (Object) false) : false);
        this.consecutiveFailures++;
        if (!recoverable) {
            this.unrecoverableFailures++;
        }
        ArrayDeque<JsonObject> arrayDeque = this.recentFailures;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "tool", tool);
        JsonElementBuildersKt.put(builder$iv, "recoverable", Boolean.valueOf(recoverable));
        Object obj4 = content.get("error");
        JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        if (jsonPrimitive4 != null) {
            JsonPrimitive it = jsonPrimitive4;
            JsonPrimitive jsonPrimitive5 = it.getIsString() ? jsonPrimitive4 : null;
            if (jsonPrimitive5 != null) {
                JsonPrimitive it2 = jsonPrimitive5;
                JsonElementBuildersKt.put(builder$iv, "error", it2.getContent());
            }
        }
        Unit unit = Unit.INSTANCE;
        pushCapped$default(this, arrayDeque, builder$iv.build(), 0, 2, null);
        Severity severity = GuardRules.INSTANCE.failures(this.consecutiveFailures, this.unrecoverableFailures);
        if (severity == null) {
            return CollectionsKt.emptyList();
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "consecutive", Integer.valueOf(this.consecutiveFailures));
        JsonElementBuildersKt.put(builder$iv2, "unrecoverable", Integer.valueOf(this.unrecoverableFailures));
        builder$iv2.put("recent", new JsonArray(CollectionsKt.takeLast(CollectionsKt.toList(this.recentFailures), 5)));
        Unit unit2 = Unit.INSTANCE;
        return verdict$default(this, "too_many_failures", severity, builder$iv2.build(), this.consecutiveFailures, this.consecutiveFailures >= 4 || this.unrecoverableFailures > 0, null, 32, null);
    }

    /* JADX INFO: compiled from: OperationGuards.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/guard/OperationGuards$Companion;", "", "<init>", "()V", "NO_EFFECT", "", "TRAIL_KEEP", "", "LEADS", "", "getLEADS", "()Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, String> getLEADS() {
            return OperationGuards.LEADS;
        }
    }
}
