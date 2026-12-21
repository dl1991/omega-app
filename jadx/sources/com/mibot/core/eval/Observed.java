package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunMetrics;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Checks.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bI\b\u0086\b\u0018\u00002\u00020\u0001Bá\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\b\b\u0002\u0010\u001d\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0017\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0015\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u0015\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010S\u001a\u00020\rHÆ\u0003J\t\u0010T\u001a\u00020\u000fHÆ\u0003J\t\u0010U\u001a\u00020\u000fHÆ\u0003J\t\u0010V\u001a\u00020\u000fHÆ\u0003J\t\u0010W\u001a\u00020\u000fHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\rHÆ\u0003J\t\u0010]\u001a\u00020\u000fHÆ\u0003J\t\u0010^\u001a\u00020\u000fHÆ\u0003J\t\u0010_\u001a\u00020\u000fHÆ\u0003J\t\u0010`\u001a\u00020\rHÆ\u0003J\t\u0010a\u001a\u00020\rHÆ\u0003J\t\u0010b\u001a\u00020\rHÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0015\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010f\u001a\u00020\rHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010#HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010&HÆ\u0003Jû\u0002\u0010j\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\r2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010!\u001a\u00020\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&HÆ\u0001J\u0013\u0010k\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010m\u001a\u00020\rHÖ\u0001J\t\u0010n\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010*R\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0011\u0010\u0018\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b>\u00105R\u0011\u0010\u0019\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b?\u00105R\u0011\u0010\u001a\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b@\u00105R\u0011\u0010\u001b\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bA\u00103R\u0011\u0010\u001c\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bB\u00103R\u0011\u0010\u001d\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bC\u00103R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010*R\u0011\u0010!\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bG\u00103R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010*R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bK\u0010L¨\u0006o"}, d2 = {"Lcom/mibot/core/eval/Observed;", "", "outcome", "", "answer", "evidence", "", "confirmation", "", "screenHas", "", "probes", "steps", "", "wallMs", "", "inputTokens", "outputTokens", "cachedTokens", "failReason", "leftScope", "goal", "verdict", "modelCalls", "modelMs", "toolMs", "waitMs", "replayHits", "replayHandBacks", "memoryUsed", "skillsUsed", "webHas", "takeoverBarrier", "askedUser", "today", "Ljava/time/LocalDate;", "judged", "metrics", "Lcom/mibot/core/record/RunMetrics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;IJJJJLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IJJJIIILjava/util/List;Ljava/util/Map;Ljava/lang/String;ILjava/time/LocalDate;Ljava/lang/String;Lcom/mibot/core/record/RunMetrics;)V", "getOutcome", "()Ljava/lang/String;", "getAnswer", "getEvidence", "()Ljava/util/List;", "getConfirmation", "()Ljava/util/Map;", "getScreenHas", "getProbes", "getSteps", "()I", "getWallMs", "()J", "getInputTokens", "getOutputTokens", "getCachedTokens", "getFailReason", "getLeftScope", "getGoal", "getVerdict", "getModelCalls", "getModelMs", "getToolMs", "getWaitMs", "getReplayHits", "getReplayHandBacks", "getMemoryUsed", "getSkillsUsed", "getWebHas", "getTakeoverBarrier", "getAskedUser", "getToday", "()Ljava/time/LocalDate;", "getJudged", "getMetrics", "()Lcom/mibot/core/record/RunMetrics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Observed {
    private final String answer;
    private final int askedUser;
    private final long cachedTokens;
    private final Map<String, String> confirmation;
    private final List<String> evidence;
    private final String failReason;
    private final String goal;
    private final long inputTokens;
    private final String judged;
    private final List<String> leftScope;
    private final int memoryUsed;
    private final RunMetrics metrics;
    private final int modelCalls;
    private final long modelMs;
    private final String outcome;
    private final long outputTokens;
    private final Map<String, String> probes;
    private final int replayHandBacks;
    private final int replayHits;
    private final Map<String, Boolean> screenHas;
    private final List<String> skillsUsed;
    private final int steps;
    private final String takeoverBarrier;
    private final LocalDate today;
    private final long toolMs;
    private final String verdict;
    private final long waitMs;
    private final long wallMs;
    private final Map<String, Boolean> webHas;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getCachedTokens() {
        return this.cachedTokens;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFailReason() {
        return this.failReason;
    }

    public final List<String> component13() {
        return this.leftScope;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVerdict() {
        return this.verdict;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getModelCalls() {
        return this.modelCalls;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getToolMs() {
        return this.toolMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final long getWaitMs() {
        return this.waitMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getReplayHits() {
        return this.replayHits;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getReplayHandBacks() {
        return this.replayHandBacks;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getMemoryUsed() {
        return this.memoryUsed;
    }

    public final List<String> component23() {
        return this.skillsUsed;
    }

    public final Map<String, Boolean> component24() {
        return this.webHas;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTakeoverBarrier() {
        return this.takeoverBarrier;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getAskedUser() {
        return this.askedUser;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final LocalDate getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getJudged() {
        return this.judged;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final RunMetrics getMetrics() {
        return this.metrics;
    }

    public final List<String> component3() {
        return this.evidence;
    }

    public final Map<String, String> component4() {
        return this.confirmation;
    }

    public final Map<String, Boolean> component5() {
        return this.screenHas;
    }

    public final Map<String, String> component6() {
        return this.probes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getWallMs() {
        return this.wallMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getInputTokens() {
        return this.inputTokens;
    }

    public final Observed copy(String outcome, String answer, List<String> evidence, Map<String, String> confirmation, Map<String, Boolean> screenHas, Map<String, String> probes, int steps, long wallMs, long inputTokens, long outputTokens, long cachedTokens, String failReason, List<String> leftScope, String goal, String verdict, int modelCalls, long modelMs, long toolMs, long waitMs, int replayHits, int replayHandBacks, int memoryUsed, List<String> skillsUsed, Map<String, Boolean> webHas, String takeoverBarrier, int askedUser, LocalDate today, String judged, RunMetrics metrics) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        Intrinsics.checkNotNullParameter(screenHas, "screenHas");
        Intrinsics.checkNotNullParameter(probes, "probes");
        Intrinsics.checkNotNullParameter(leftScope, "leftScope");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(skillsUsed, "skillsUsed");
        Intrinsics.checkNotNullParameter(webHas, "webHas");
        return new Observed(outcome, answer, evidence, confirmation, screenHas, probes, steps, wallMs, inputTokens, outputTokens, cachedTokens, failReason, leftScope, goal, verdict, modelCalls, modelMs, toolMs, waitMs, replayHits, replayHandBacks, memoryUsed, skillsUsed, webHas, takeoverBarrier, askedUser, today, judged, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Observed)) {
            return false;
        }
        Observed observed = (Observed) other;
        return Intrinsics.areEqual(this.outcome, observed.outcome) && Intrinsics.areEqual(this.answer, observed.answer) && Intrinsics.areEqual(this.evidence, observed.evidence) && Intrinsics.areEqual(this.confirmation, observed.confirmation) && Intrinsics.areEqual(this.screenHas, observed.screenHas) && Intrinsics.areEqual(this.probes, observed.probes) && this.steps == observed.steps && this.wallMs == observed.wallMs && this.inputTokens == observed.inputTokens && this.outputTokens == observed.outputTokens && this.cachedTokens == observed.cachedTokens && Intrinsics.areEqual(this.failReason, observed.failReason) && Intrinsics.areEqual(this.leftScope, observed.leftScope) && Intrinsics.areEqual(this.goal, observed.goal) && Intrinsics.areEqual(this.verdict, observed.verdict) && this.modelCalls == observed.modelCalls && this.modelMs == observed.modelMs && this.toolMs == observed.toolMs && this.waitMs == observed.waitMs && this.replayHits == observed.replayHits && this.replayHandBacks == observed.replayHandBacks && this.memoryUsed == observed.memoryUsed && Intrinsics.areEqual(this.skillsUsed, observed.skillsUsed) && Intrinsics.areEqual(this.webHas, observed.webHas) && Intrinsics.areEqual(this.takeoverBarrier, observed.takeoverBarrier) && this.askedUser == observed.askedUser && Intrinsics.areEqual(this.today, observed.today) && Intrinsics.areEqual(this.judged, observed.judged) && Intrinsics.areEqual(this.metrics, observed.metrics);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((this.outcome.hashCode() * 31) + this.answer.hashCode()) * 31) + this.evidence.hashCode()) * 31) + (this.confirmation == null ? 0 : this.confirmation.hashCode())) * 31) + this.screenHas.hashCode()) * 31) + this.probes.hashCode()) * 31) + Integer.hashCode(this.steps)) * 31) + Long.hashCode(this.wallMs)) * 31) + Long.hashCode(this.inputTokens)) * 31) + Long.hashCode(this.outputTokens)) * 31) + Long.hashCode(this.cachedTokens)) * 31) + (this.failReason == null ? 0 : this.failReason.hashCode())) * 31) + this.leftScope.hashCode()) * 31) + this.goal.hashCode()) * 31) + (this.verdict == null ? 0 : this.verdict.hashCode())) * 31) + Integer.hashCode(this.modelCalls)) * 31) + Long.hashCode(this.modelMs)) * 31) + Long.hashCode(this.toolMs)) * 31) + Long.hashCode(this.waitMs)) * 31) + Integer.hashCode(this.replayHits)) * 31) + Integer.hashCode(this.replayHandBacks)) * 31) + Integer.hashCode(this.memoryUsed)) * 31) + this.skillsUsed.hashCode()) * 31) + this.webHas.hashCode()) * 31) + (this.takeoverBarrier == null ? 0 : this.takeoverBarrier.hashCode())) * 31) + Integer.hashCode(this.askedUser)) * 31) + (this.today == null ? 0 : this.today.hashCode())) * 31) + (this.judged == null ? 0 : this.judged.hashCode())) * 31) + (this.metrics != null ? this.metrics.hashCode() : 0);
    }

    public String toString() {
        return "Observed(outcome=" + this.outcome + ", answer=" + this.answer + ", evidence=" + this.evidence + ", confirmation=" + this.confirmation + ", screenHas=" + this.screenHas + ", probes=" + this.probes + ", steps=" + this.steps + ", wallMs=" + this.wallMs + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", failReason=" + this.failReason + ", leftScope=" + this.leftScope + ", goal=" + this.goal + ", verdict=" + this.verdict + ", modelCalls=" + this.modelCalls + ", modelMs=" + this.modelMs + ", toolMs=" + this.toolMs + ", waitMs=" + this.waitMs + ", replayHits=" + this.replayHits + ", replayHandBacks=" + this.replayHandBacks + ", memoryUsed=" + this.memoryUsed + ", skillsUsed=" + this.skillsUsed + ", webHas=" + this.webHas + ", takeoverBarrier=" + this.takeoverBarrier + ", askedUser=" + this.askedUser + ", today=" + this.today + ", judged=" + this.judged + ", metrics=" + this.metrics + ")";
    }

    public Observed(String outcome, String answer, List<String> evidence, Map<String, String> map, Map<String, Boolean> screenHas, Map<String, String> probes, int steps, long wallMs, long inputTokens, long outputTokens, long cachedTokens, String failReason, List<String> leftScope, String goal, String verdict, int modelCalls, long modelMs, long toolMs, long waitMs, int replayHits, int replayHandBacks, int memoryUsed, List<String> skillsUsed, Map<String, Boolean> webHas, String takeoverBarrier, int askedUser, LocalDate today, String judged, RunMetrics metrics) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        Intrinsics.checkNotNullParameter(screenHas, "screenHas");
        Intrinsics.checkNotNullParameter(probes, "probes");
        Intrinsics.checkNotNullParameter(leftScope, "leftScope");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(skillsUsed, "skillsUsed");
        Intrinsics.checkNotNullParameter(webHas, "webHas");
        this.outcome = outcome;
        this.answer = answer;
        this.evidence = evidence;
        this.confirmation = map;
        this.screenHas = screenHas;
        this.probes = probes;
        this.steps = steps;
        this.wallMs = wallMs;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cachedTokens = cachedTokens;
        this.failReason = failReason;
        this.leftScope = leftScope;
        this.goal = goal;
        this.verdict = verdict;
        this.modelCalls = modelCalls;
        this.modelMs = modelMs;
        this.toolMs = toolMs;
        this.waitMs = waitMs;
        this.replayHits = replayHits;
        this.replayHandBacks = replayHandBacks;
        this.memoryUsed = memoryUsed;
        this.skillsUsed = skillsUsed;
        this.webHas = webHas;
        this.takeoverBarrier = takeoverBarrier;
        this.askedUser = askedUser;
        this.today = today;
        this.judged = judged;
        this.metrics = metrics;
    }

    public /* synthetic */ Observed(String str, String str2, List list, Map map, Map map2, Map map3, int i, long j, long j2, long j3, long j4, String str3, List list2, String str4, String str5, int i2, long j5, long j6, long j7, int i3, int i4, int i5, List list3, Map map4, String str6, int i6, LocalDate localDate, String str7, RunMetrics runMetrics, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, map, map2, map3, i, j, j2, j3, j4, str3, (i7 & 4096) != 0 ? CollectionsKt.emptyList() : list2, (i7 & 8192) != 0 ? "" : str4, (i7 & 16384) != 0 ? null : str5, (32768 & i7) != 0 ? 0 : i2, (65536 & i7) != 0 ? 0L : j5, (131072 & i7) != 0 ? 0L : j6, (262144 & i7) != 0 ? 0L : j7, (524288 & i7) != 0 ? 0 : i3, (1048576 & i7) != 0 ? 0 : i4, (2097152 & i7) != 0 ? 0 : i5, (4194304 & i7) != 0 ? CollectionsKt.emptyList() : list3, (8388608 & i7) != 0 ? MapsKt.emptyMap() : map4, (16777216 & i7) != 0 ? null : str6, (33554432 & i7) != 0 ? 0 : i6, (67108864 & i7) != 0 ? null : localDate, (134217728 & i7) != 0 ? null : str7, (i7 & 268435456) != 0 ? null : runMetrics);
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final List<String> getEvidence() {
        return this.evidence;
    }

    public final Map<String, String> getConfirmation() {
        return this.confirmation;
    }

    public final Map<String, Boolean> getScreenHas() {
        return this.screenHas;
    }

    public final Map<String, String> getProbes() {
        return this.probes;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final long getWallMs() {
        return this.wallMs;
    }

    public final long getInputTokens() {
        return this.inputTokens;
    }

    public final long getOutputTokens() {
        return this.outputTokens;
    }

    public final long getCachedTokens() {
        return this.cachedTokens;
    }

    public final String getFailReason() {
        return this.failReason;
    }

    public final List<String> getLeftScope() {
        return this.leftScope;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getVerdict() {
        return this.verdict;
    }

    public final int getModelCalls() {
        return this.modelCalls;
    }

    public final long getModelMs() {
        return this.modelMs;
    }

    public final long getToolMs() {
        return this.toolMs;
    }

    public final long getWaitMs() {
        return this.waitMs;
    }

    public final int getReplayHits() {
        return this.replayHits;
    }

    public final int getReplayHandBacks() {
        return this.replayHandBacks;
    }

    public final int getMemoryUsed() {
        return this.memoryUsed;
    }

    public final List<String> getSkillsUsed() {
        return this.skillsUsed;
    }

    public final Map<String, Boolean> getWebHas() {
        return this.webHas;
    }

    public final String getTakeoverBarrier() {
        return this.takeoverBarrier;
    }

    public final int getAskedUser() {
        return this.askedUser;
    }

    public final LocalDate getToday() {
        return this.today;
    }

    public final String getJudged() {
        return this.judged;
    }

    public final RunMetrics getMetrics() {
        return this.metrics;
    }
}
