package com.mibot.core.record;

import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RunEvent.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002VWBµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017B·\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001bJ\u000e\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u000206J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010C\u001a\u00020\u0010HÆ\u0003J\t\u0010D\u001a\u00020\u0010HÆ\u0003J\t\u0010E\u001a\u00020\u0010HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÂ\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0010HÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001d¨\u0006X"}, d2 = {"Lcom/mibot/core/record/RunSummary;", "", "id", "", "goal", "model", "startedAtMs", "", "endedAtMs", "outcome", "answerOrReason", "criteria", "", "verdict", "judged", "steps", "", "stepLimit", "inputTokens", "outputTokens", "cachedTokens", HttpHeaders.ReferrerPolicyValues.ORIGIN, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;IIILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;IIILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getGoal", "getModel", "getStartedAtMs", "()J", "getEndedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOutcome", "getAnswerOrReason", "getCriteria", "()Ljava/util/List;", "getVerdict", "getJudged", "getSteps", "()I", "getStepLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInputTokens", "getOutputTokens", "getCachedTokens", "getOrigin", "with", "e", "Lcom/mibot/core/record/RunEvent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;IIILjava/lang/String;)Lcom/mibot/core/record/RunSummary;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RunSummary {
    private final String answerOrReason;
    private final int cachedTokens;
    private final List<String> criteria;
    private final Long endedAtMs;
    private final String goal;
    private final String id;
    private final int inputTokens;
    private final String judged;
    private final String model;
    private final String origin;
    private final String outcome;
    private final int outputTokens;
    private final long startedAtMs;
    private final Integer stepLimit;
    private final int steps;
    private final String verdict;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null, null, null, null};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunSummary copy$default(RunSummary runSummary, String str, String str2, String str3, long j, Long l, String str4, String str5, List list, String str6, String str7, int i, Integer num, int i2, int i3, int i4, String str8, int i5, Object obj) {
        return runSummary.copy((i5 & 1) != 0 ? runSummary.id : str, (i5 & 2) != 0 ? runSummary.goal : str2, (i5 & 4) != 0 ? runSummary.model : str3, (i5 & 8) != 0 ? runSummary.startedAtMs : j, (i5 & 16) != 0 ? runSummary.endedAtMs : l, (i5 & 32) != 0 ? runSummary.outcome : str4, (i5 & 64) != 0 ? runSummary.answerOrReason : str5, (i5 & 128) != 0 ? runSummary.criteria : list, (i5 & 256) != 0 ? runSummary.verdict : str6, (i5 & 512) != 0 ? runSummary.judged : str7, (i5 & 1024) != 0 ? runSummary.steps : i, (i5 & 2048) != 0 ? runSummary.stepLimit : num, (i5 & 4096) != 0 ? runSummary.inputTokens : i2, (i5 & 8192) != 0 ? runSummary.outputTokens : i3, (i5 & 16384) != 0 ? runSummary.cachedTokens : i4, (i5 & 32768) != 0 ? runSummary.origin : str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getJudged() {
        return this.judged;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getStepLimit() {
        return this.stepLimit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCachedTokens() {
        return this.cachedTokens;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAnswerOrReason() {
        return this.answerOrReason;
    }

    public final List<String> component8() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVerdict() {
        return this.verdict;
    }

    public final RunSummary copy(String id, String goal, String model, long startedAtMs, Long endedAtMs, String outcome, String answerOrReason, List<String> criteria, String verdict, String judged, int steps, Integer stepLimit, int inputTokens, int outputTokens, int cachedTokens, String origin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        return new RunSummary(id, goal, model, startedAtMs, endedAtMs, outcome, answerOrReason, criteria, verdict, judged, steps, stepLimit, inputTokens, outputTokens, cachedTokens, origin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunSummary)) {
            return false;
        }
        RunSummary runSummary = (RunSummary) other;
        return Intrinsics.areEqual(this.id, runSummary.id) && Intrinsics.areEqual(this.goal, runSummary.goal) && Intrinsics.areEqual(this.model, runSummary.model) && this.startedAtMs == runSummary.startedAtMs && Intrinsics.areEqual(this.endedAtMs, runSummary.endedAtMs) && Intrinsics.areEqual(this.outcome, runSummary.outcome) && Intrinsics.areEqual(this.answerOrReason, runSummary.answerOrReason) && Intrinsics.areEqual(this.criteria, runSummary.criteria) && Intrinsics.areEqual(this.verdict, runSummary.verdict) && Intrinsics.areEqual(this.judged, runSummary.judged) && this.steps == runSummary.steps && Intrinsics.areEqual(this.stepLimit, runSummary.stepLimit) && this.inputTokens == runSummary.inputTokens && this.outputTokens == runSummary.outputTokens && this.cachedTokens == runSummary.cachedTokens && Intrinsics.areEqual(this.origin, runSummary.origin);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.model.hashCode()) * 31) + Long.hashCode(this.startedAtMs)) * 31) + (this.endedAtMs == null ? 0 : this.endedAtMs.hashCode())) * 31) + (this.outcome == null ? 0 : this.outcome.hashCode())) * 31) + (this.answerOrReason == null ? 0 : this.answerOrReason.hashCode())) * 31) + this.criteria.hashCode()) * 31) + (this.verdict == null ? 0 : this.verdict.hashCode())) * 31) + (this.judged == null ? 0 : this.judged.hashCode())) * 31) + Integer.hashCode(this.steps)) * 31) + (this.stepLimit == null ? 0 : this.stepLimit.hashCode())) * 31) + Integer.hashCode(this.inputTokens)) * 31) + Integer.hashCode(this.outputTokens)) * 31) + Integer.hashCode(this.cachedTokens)) * 31) + (this.origin != null ? this.origin.hashCode() : 0);
    }

    public String toString() {
        return "RunSummary(id=" + this.id + ", goal=" + this.goal + ", model=" + this.model + ", startedAtMs=" + this.startedAtMs + ", endedAtMs=" + this.endedAtMs + ", outcome=" + this.outcome + ", answerOrReason=" + this.answerOrReason + ", criteria=" + this.criteria + ", verdict=" + this.verdict + ", judged=" + this.judged + ", steps=" + this.steps + ", stepLimit=" + this.stepLimit + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", origin=" + this.origin + ")";
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunSummary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunSummary;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RunSummary> serializer() {
            return RunSummary$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RunSummary(int seen0, String id, String goal, String model, long startedAtMs, Long endedAtMs, String outcome, String answerOrReason, List criteria, String verdict, String judged, int steps, Integer stepLimit, int inputTokens, int outputTokens, int cachedTokens, String origin, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (seen0 & 11)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 11, RunSummary$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.goal = goal;
        if ((seen0 & 4) == 0) {
            this.model = "";
        } else {
            this.model = model;
        }
        this.startedAtMs = startedAtMs;
        if ((seen0 & 16) == 0) {
            this.endedAtMs = null;
        } else {
            this.endedAtMs = endedAtMs;
        }
        if ((seen0 & 32) == 0) {
            this.outcome = null;
        } else {
            this.outcome = outcome;
        }
        if ((seen0 & 64) == 0) {
            this.answerOrReason = null;
        } else {
            this.answerOrReason = answerOrReason;
        }
        if ((seen0 & 128) == 0) {
            this.criteria = CollectionsKt.emptyList();
        } else {
            this.criteria = criteria;
        }
        if ((seen0 & 256) == 0) {
            this.verdict = null;
        } else {
            this.verdict = verdict;
        }
        if ((seen0 & 512) == 0) {
            this.judged = null;
        } else {
            this.judged = judged;
        }
        if ((seen0 & 1024) == 0) {
            this.steps = 0;
        } else {
            this.steps = steps;
        }
        if ((seen0 & 2048) == 0) {
            this.stepLimit = null;
        } else {
            this.stepLimit = stepLimit;
        }
        if ((seen0 & 4096) == 0) {
            this.inputTokens = 0;
        } else {
            this.inputTokens = inputTokens;
        }
        if ((seen0 & 8192) == 0) {
            this.outputTokens = 0;
        } else {
            this.outputTokens = outputTokens;
        }
        if ((seen0 & 16384) == 0) {
            this.cachedTokens = 0;
        } else {
            this.cachedTokens = cachedTokens;
        }
        if ((seen0 & 32768) == 0) {
            this.origin = null;
        } else {
            this.origin = origin;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RunSummary self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.goal);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.model, "")) {
            output.encodeStringElement(serialDesc, 2, self.model);
        }
        output.encodeLongElement(serialDesc, 3, self.startedAtMs);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.endedAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.endedAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.outcome != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.outcome);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.answerOrReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.answerOrReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.criteria, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.criteria);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.verdict != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.verdict);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.judged != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.judged);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.steps != 0) {
            output.encodeIntElement(serialDesc, 10, self.steps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.stepLimit != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, IntSerializer.INSTANCE, self.stepLimit);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.inputTokens != 0) {
            output.encodeIntElement(serialDesc, 12, self.inputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.outputTokens != 0) {
            output.encodeIntElement(serialDesc, 13, self.outputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.cachedTokens != 0) {
            output.encodeIntElement(serialDesc, 14, self.cachedTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.origin != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.origin);
        }
    }

    public RunSummary(String id, String goal, String model, long startedAtMs, Long endedAtMs, String outcome, String answerOrReason, List<String> criteria, String verdict, String judged, int steps, Integer stepLimit, int inputTokens, int outputTokens, int cachedTokens, String origin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        this.id = id;
        this.goal = goal;
        this.model = model;
        this.startedAtMs = startedAtMs;
        this.endedAtMs = endedAtMs;
        this.outcome = outcome;
        this.answerOrReason = answerOrReason;
        this.criteria = criteria;
        this.verdict = verdict;
        this.judged = judged;
        this.steps = steps;
        this.stepLimit = stepLimit;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cachedTokens = cachedTokens;
        this.origin = origin;
    }

    public /* synthetic */ RunSummary(String str, String str2, String str3, long j, Long l, String str4, String str5, List list, String str6, String str7, int i, Integer num, int i2, int i3, int i4, String str8, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i5 & 4) != 0 ? "" : str3, j, (i5 & 16) != 0 ? null : l, (i5 & 32) != 0 ? null : str4, (i5 & 64) != 0 ? null : str5, (i5 & 128) != 0 ? CollectionsKt.emptyList() : list, (i5 & 256) != 0 ? null : str6, (i5 & 512) != 0 ? null : str7, (i5 & 1024) != 0 ? 0 : i, (i5 & 2048) != 0 ? null : num, (i5 & 4096) != 0 ? 0 : i2, (i5 & 8192) != 0 ? 0 : i3, (i5 & 16384) != 0 ? 0 : i4, (i5 & 32768) != 0 ? null : str8);
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getModel() {
        return this.model;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getAnswerOrReason() {
        return this.answerOrReason;
    }

    public final List<String> getCriteria() {
        return this.criteria;
    }

    public final String getVerdict() {
        return this.verdict;
    }

    public final String getJudged() {
        return this.judged;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final Integer getStepLimit() {
        return this.stepLimit;
    }

    public final int getInputTokens() {
        return this.inputTokens;
    }

    public final int getOutputTokens() {
        return this.outputTokens;
    }

    public final int getCachedTokens() {
        return this.cachedTokens;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final RunSummary with(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof RunEvent.TaskStarted) {
            return copy$default(this, null, null, ((RunEvent.TaskStarted) e).getModel(), 0L, null, null, null, null, null, null, 0, ((RunEvent.TaskStarted) e).getStepLimit(), 0, 0, 0, ((RunEvent.TaskStarted) e).getOrigin(), 30715, null);
        }
        if (e instanceof RunEvent.Criteria) {
            return copy$default(this, null, null, null, 0L, null, null, null, ((RunEvent.Criteria) e).getCriteria(), null, null, 0, null, 0, 0, 0, null, 65407, null);
        }
        if (e instanceof RunEvent.ModelReply) {
            int iMax = Math.max(this.steps, ((RunEvent.ModelReply) e).getStep());
            int i = this.inputTokens;
            Integer inputTokens = ((RunEvent.ModelReply) e).getInputTokens();
            int iIntValue = i + (inputTokens != null ? inputTokens.intValue() : 0);
            int i2 = this.outputTokens;
            Integer outputTokens = ((RunEvent.ModelReply) e).getOutputTokens();
            int iIntValue2 = i2 + (outputTokens != null ? outputTokens.intValue() : 0);
            int i3 = this.cachedTokens;
            Integer cachedTokens = ((RunEvent.ModelReply) e).getCachedTokens();
            return copy$default(this, null, null, null, 0L, null, null, null, null, null, null, iMax, null, iIntValue, iIntValue2, i3 + (cachedTokens != null ? cachedTokens.intValue() : 0), null, 35839, null);
        }
        if (e instanceof RunEvent.Verifier) {
            return copy$default(this, null, null, null, 0L, null, null, null, null, ((RunEvent.Verifier) e).getVerdict(), null, 0, null, 0, 0, 0, null, 65279, null);
        }
        if (e instanceof RunEvent.TaskEnded) {
            return copy$default(this, null, null, null, 0L, Long.valueOf(((RunEvent.TaskEnded) e).getAtMs()), ((RunEvent.TaskEnded) e).getOutcome(), ((RunEvent.TaskEnded) e).getAnswerOrReason(), null, null, null, 0, null, 0, 0, 0, null, 65423, null);
        }
        if (e instanceof RunEvent.OutcomeJudged) {
            return copy$default(this, null, null, null, 0L, null, null, null, null, null, ((RunEvent.OutcomeJudged) e).getOutcome(), 0, null, 0, 0, 0, null, 65023, null);
        }
        return this;
    }
}
