package com.mibot.core.record;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RunMetrics.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 z2\u00020\u0001:\u0003yz{B£\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010\"B\u0087\u0002\b\u0010\u0012\u0006\u0010#\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\f\u0012\u0006\u0010\u001c\u001a\u00020\f\u0012\u0006\u0010\u001d\u001a\u00020\f\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010%¢\u0006\u0004\b!\u0010&J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0006HÆ\u0003J\t\u0010S\u001a\u00020\u0006HÆ\u0003J\t\u0010T\u001a\u00020\tHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00100J\t\u0010V\u001a\u00020\fHÆ\u0003J\t\u0010W\u001a\u00020\fHÆ\u0003J\t\u0010X\u001a\u00020\fHÆ\u0003J\t\u0010Y\u001a\u00020\u0006HÆ\u0003J\t\u0010Z\u001a\u00020\u0006HÆ\u0003J\t\u0010[\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010:J\u0010\u0010]\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010:J\u0010\u0010^\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010_\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00100J\t\u0010`\u001a\u00020\u0006HÆ\u0003J\t\u0010a\u001a\u00020\u0006HÆ\u0003J\t\u0010b\u001a\u00020\u0006HÆ\u0003J\t\u0010c\u001a\u00020\u0006HÆ\u0003J\t\u0010d\u001a\u00020\u0006HÆ\u0003J\t\u0010e\u001a\u00020\fHÆ\u0003J\t\u0010f\u001a\u00020\fHÆ\u0003J\t\u0010g\u001a\u00020\fHÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jª\u0002\u0010k\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010lJ\u0013\u0010m\u001a\u00020\t2\b\u0010n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010o\u001a\u00020\fHÖ\u0001J\t\u0010p\u001a\u00020\u0003HÖ\u0001J%\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00002\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020wH\u0001¢\u0006\u0002\bxR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u0010+R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010;\u001a\u0004\b<\u0010:R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00101\u001a\u0004\b=\u00100R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00101\u001a\u0004\b>\u00100R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b@\u0010+R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010+R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bB\u0010+R\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010+R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bD\u00103R\u0011\u0010\u001c\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bE\u00103R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010(R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010(R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010(R\u0011\u0010J\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bK\u0010+R\u0011\u0010L\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bM\u0010+R\u0011\u0010N\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bO\u0010.¨\u0006|"}, d2 = {"Lcom/mibot/core/record/RunMetrics;", "", "runId", "", "goal", "startedAtMs", "", "totalMs", "ended", "", "firstFeedbackMs", "modelCalls", "", "lightCalls", "callsWithoutUsage", "inputTokens", "outputTokens", "cachedTokens", "allCalls", "allHttpCalls", "allInputTokens", "allOutputTokens", "modelMs", "retryWaitMs", "observeMs", "actMs", "uiWaitMs", "observeCalls", "actCalls", "steps", "outcome", "failKind", "judged", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRunId", "()Ljava/lang/String;", "getGoal", "getStartedAtMs", "()J", "getTotalMs", "getEnded", "()Z", "getFirstFeedbackMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModelCalls", "()I", "getLightCalls", "getCallsWithoutUsage", "getInputTokens", "getOutputTokens", "getCachedTokens", "getAllCalls", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAllHttpCalls", "getAllInputTokens", "getAllOutputTokens", "getModelMs", "getRetryWaitMs", "getObserveMs", "getActMs", "getUiWaitMs", "getObserveCalls", "getActCalls", "getSteps", "getOutcome", "getFailKind", "getJudged", "otherMs", "getOtherMs", "tokens", "getTokens", "succeeded", "getSucceeded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mibot/core/record/RunMetrics;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Builder", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RunMetrics {
    private static final String ACT = "act";
    public static final int GOAL_MAX = 80;
    private static final String OBSERVE = "observe";
    private static final String ROLE_LIGHT = "light";
    public static final String UNFINISHED = "unfinished";
    private final int actCalls;
    private final long actMs;
    private final Integer allCalls;
    private final Integer allHttpCalls;
    private final Long allInputTokens;
    private final Long allOutputTokens;
    private final long cachedTokens;
    private final int callsWithoutUsage;
    private final boolean ended;
    private final String failKind;
    private final Long firstFeedbackMs;
    private final String goal;
    private final long inputTokens;
    private final String judged;
    private final int lightCalls;
    private final int modelCalls;
    private final long modelMs;
    private final int observeCalls;
    private final long observeMs;
    private final String outcome;
    private final long outputTokens;
    private final long retryWaitMs;
    private final String runId;
    private final long startedAtMs;
    private final int steps;
    private final long totalMs;
    private final long uiWaitMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NESTED = SetsKt.setOf((Object[]) new String[]{"batch", "script"});
    private static final Set<String> SUCCESS = SetsKt.setOf((Object[]) new String[]{"succeeded", "unverified"});
    private static final Set<String> NOT_DONE = SetsKt.setOf((Object[]) new String[]{RcloneChunkedUpload.PARTIAL_SUFFIX, "not_possible"});

    public RunMetrics() {
        this((String) null, (String) null, 0L, 0L, false, (Long) null, 0, 0, 0, 0L, 0L, 0L, (Integer) null, (Integer) null, (Long) null, (Long) null, 0L, 0L, 0L, 0L, 0L, 0, 0, 0, (String) null, (String) null, (String) null, 134217727, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getCachedTokens() {
        return this.cachedTokens;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getAllCalls() {
        return this.allCalls;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getAllHttpCalls() {
        return this.allHttpCalls;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getAllInputTokens() {
        return this.allInputTokens;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getAllOutputTokens() {
        return this.allOutputTokens;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getRetryWaitMs() {
        return this.retryWaitMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final long getObserveMs() {
        return this.observeMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final long getActMs() {
        return this.actMs;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final long getUiWaitMs() {
        return this.uiWaitMs;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getObserveCalls() {
        return this.observeCalls;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getActCalls() {
        return this.actCalls;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getFailKind() {
        return this.failKind;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getJudged() {
        return this.judged;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTotalMs() {
        return this.totalMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnded() {
        return this.ended;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getFirstFeedbackMs() {
        return this.firstFeedbackMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getModelCalls() {
        return this.modelCalls;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLightCalls() {
        return this.lightCalls;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCallsWithoutUsage() {
        return this.callsWithoutUsage;
    }

    public final RunMetrics copy(String runId, String goal, long startedAtMs, long totalMs, boolean ended, Long firstFeedbackMs, int modelCalls, int lightCalls, int callsWithoutUsage, long inputTokens, long outputTokens, long cachedTokens, Integer allCalls, Integer allHttpCalls, Long allInputTokens, Long allOutputTokens, long modelMs, long retryWaitMs, long observeMs, long actMs, long uiWaitMs, int observeCalls, int actCalls, int steps, String outcome, String failKind, String judged) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new RunMetrics(runId, goal, startedAtMs, totalMs, ended, firstFeedbackMs, modelCalls, lightCalls, callsWithoutUsage, inputTokens, outputTokens, cachedTokens, allCalls, allHttpCalls, allInputTokens, allOutputTokens, modelMs, retryWaitMs, observeMs, actMs, uiWaitMs, observeCalls, actCalls, steps, outcome, failKind, judged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunMetrics)) {
            return false;
        }
        RunMetrics runMetrics = (RunMetrics) other;
        return Intrinsics.areEqual(this.runId, runMetrics.runId) && Intrinsics.areEqual(this.goal, runMetrics.goal) && this.startedAtMs == runMetrics.startedAtMs && this.totalMs == runMetrics.totalMs && this.ended == runMetrics.ended && Intrinsics.areEqual(this.firstFeedbackMs, runMetrics.firstFeedbackMs) && this.modelCalls == runMetrics.modelCalls && this.lightCalls == runMetrics.lightCalls && this.callsWithoutUsage == runMetrics.callsWithoutUsage && this.inputTokens == runMetrics.inputTokens && this.outputTokens == runMetrics.outputTokens && this.cachedTokens == runMetrics.cachedTokens && Intrinsics.areEqual(this.allCalls, runMetrics.allCalls) && Intrinsics.areEqual(this.allHttpCalls, runMetrics.allHttpCalls) && Intrinsics.areEqual(this.allInputTokens, runMetrics.allInputTokens) && Intrinsics.areEqual(this.allOutputTokens, runMetrics.allOutputTokens) && this.modelMs == runMetrics.modelMs && this.retryWaitMs == runMetrics.retryWaitMs && this.observeMs == runMetrics.observeMs && this.actMs == runMetrics.actMs && this.uiWaitMs == runMetrics.uiWaitMs && this.observeCalls == runMetrics.observeCalls && this.actCalls == runMetrics.actCalls && this.steps == runMetrics.steps && Intrinsics.areEqual(this.outcome, runMetrics.outcome) && Intrinsics.areEqual(this.failKind, runMetrics.failKind) && Intrinsics.areEqual(this.judged, runMetrics.judged);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((this.runId.hashCode() * 31) + this.goal.hashCode()) * 31) + Long.hashCode(this.startedAtMs)) * 31) + Long.hashCode(this.totalMs)) * 31) + Boolean.hashCode(this.ended)) * 31) + (this.firstFeedbackMs == null ? 0 : this.firstFeedbackMs.hashCode())) * 31) + Integer.hashCode(this.modelCalls)) * 31) + Integer.hashCode(this.lightCalls)) * 31) + Integer.hashCode(this.callsWithoutUsage)) * 31) + Long.hashCode(this.inputTokens)) * 31) + Long.hashCode(this.outputTokens)) * 31) + Long.hashCode(this.cachedTokens)) * 31) + (this.allCalls == null ? 0 : this.allCalls.hashCode())) * 31) + (this.allHttpCalls == null ? 0 : this.allHttpCalls.hashCode())) * 31) + (this.allInputTokens == null ? 0 : this.allInputTokens.hashCode())) * 31) + (this.allOutputTokens == null ? 0 : this.allOutputTokens.hashCode())) * 31) + Long.hashCode(this.modelMs)) * 31) + Long.hashCode(this.retryWaitMs)) * 31) + Long.hashCode(this.observeMs)) * 31) + Long.hashCode(this.actMs)) * 31) + Long.hashCode(this.uiWaitMs)) * 31) + Integer.hashCode(this.observeCalls)) * 31) + Integer.hashCode(this.actCalls)) * 31) + Integer.hashCode(this.steps)) * 31) + this.outcome.hashCode()) * 31) + (this.failKind == null ? 0 : this.failKind.hashCode())) * 31) + (this.judged != null ? this.judged.hashCode() : 0);
    }

    public String toString() {
        return "RunMetrics(runId=" + this.runId + ", goal=" + this.goal + ", startedAtMs=" + this.startedAtMs + ", totalMs=" + this.totalMs + ", ended=" + this.ended + ", firstFeedbackMs=" + this.firstFeedbackMs + ", modelCalls=" + this.modelCalls + ", lightCalls=" + this.lightCalls + ", callsWithoutUsage=" + this.callsWithoutUsage + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", allCalls=" + this.allCalls + ", allHttpCalls=" + this.allHttpCalls + ", allInputTokens=" + this.allInputTokens + ", allOutputTokens=" + this.allOutputTokens + ", modelMs=" + this.modelMs + ", retryWaitMs=" + this.retryWaitMs + ", observeMs=" + this.observeMs + ", actMs=" + this.actMs + ", uiWaitMs=" + this.uiWaitMs + ", observeCalls=" + this.observeCalls + ", actCalls=" + this.actCalls + ", steps=" + this.steps + ", outcome=" + this.outcome + ", failKind=" + this.failKind + ", judged=" + this.judged + ")";
    }

    public /* synthetic */ RunMetrics(int seen0, String runId, String goal, long startedAtMs, long totalMs, boolean ended, Long firstFeedbackMs, int modelCalls, int lightCalls, int callsWithoutUsage, long inputTokens, long outputTokens, long cachedTokens, Integer allCalls, Integer allHttpCalls, Long allInputTokens, Long allOutputTokens, long modelMs, long retryWaitMs, long observeMs, long actMs, long uiWaitMs, int observeCalls, int actCalls, int steps, String outcome, String failKind, String judged, SerializationConstructorMarker serializationConstructorMarker) {
        int i;
        if ((seen0 & 1) == 0) {
            this.runId = "";
        } else {
            this.runId = runId;
        }
        if ((seen0 & 2) == 0) {
            this.goal = "";
        } else {
            this.goal = goal;
        }
        if ((seen0 & 4) == 0) {
            this.startedAtMs = 0L;
        } else {
            this.startedAtMs = startedAtMs;
        }
        if ((seen0 & 8) == 0) {
            this.totalMs = 0L;
        } else {
            this.totalMs = totalMs;
        }
        if ((seen0 & 16) == 0) {
            this.ended = false;
        } else {
            this.ended = ended;
        }
        if ((seen0 & 32) == 0) {
            this.firstFeedbackMs = null;
        } else {
            this.firstFeedbackMs = firstFeedbackMs;
        }
        if ((seen0 & 64) == 0) {
            this.modelCalls = 0;
        } else {
            this.modelCalls = modelCalls;
        }
        if ((seen0 & 128) == 0) {
            this.lightCalls = 0;
        } else {
            this.lightCalls = lightCalls;
        }
        if ((seen0 & 256) == 0) {
            this.callsWithoutUsage = 0;
        } else {
            this.callsWithoutUsage = callsWithoutUsage;
        }
        if ((seen0 & 512) == 0) {
            this.inputTokens = 0L;
        } else {
            this.inputTokens = inputTokens;
        }
        if ((seen0 & 1024) == 0) {
            this.outputTokens = 0L;
        } else {
            this.outputTokens = outputTokens;
        }
        if ((seen0 & 2048) == 0) {
            this.cachedTokens = 0L;
        } else {
            this.cachedTokens = cachedTokens;
        }
        if ((seen0 & 4096) == 0) {
            this.allCalls = null;
        } else {
            this.allCalls = allCalls;
        }
        if ((seen0 & 8192) == 0) {
            this.allHttpCalls = null;
        } else {
            this.allHttpCalls = allHttpCalls;
        }
        if ((seen0 & 16384) == 0) {
            this.allInputTokens = null;
        } else {
            this.allInputTokens = allInputTokens;
        }
        if ((seen0 & 32768) == 0) {
            this.allOutputTokens = null;
        } else {
            this.allOutputTokens = allOutputTokens;
        }
        if ((seen0 & 65536) == 0) {
            this.modelMs = 0L;
        } else {
            this.modelMs = modelMs;
        }
        if ((seen0 & 131072) == 0) {
            this.retryWaitMs = 0L;
        } else {
            this.retryWaitMs = retryWaitMs;
        }
        if ((seen0 & 262144) == 0) {
            this.observeMs = 0L;
        } else {
            this.observeMs = observeMs;
        }
        if ((seen0 & 524288) == 0) {
            this.actMs = 0L;
        } else {
            this.actMs = actMs;
        }
        if ((seen0 & 1048576) == 0) {
            this.uiWaitMs = 0L;
        } else {
            this.uiWaitMs = uiWaitMs;
        }
        if ((seen0 & 2097152) == 0) {
            i = 0;
            this.observeCalls = 0;
        } else {
            i = 0;
            this.observeCalls = observeCalls;
        }
        if ((seen0 & 4194304) == 0) {
            this.actCalls = i;
        } else {
            this.actCalls = actCalls;
        }
        if ((seen0 & 8388608) == 0) {
            this.steps = 0;
        } else {
            this.steps = steps;
        }
        if ((seen0 & 16777216) == 0) {
            this.outcome = UNFINISHED;
        } else {
            this.outcome = outcome;
        }
        if ((seen0 & 33554432) == 0) {
            this.failKind = null;
        } else {
            this.failKind = failKind;
        }
        if ((seen0 & 67108864) == 0) {
            this.judged = null;
        } else {
            this.judged = judged;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RunMetrics self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.runId, "")) {
            output.encodeStringElement(serialDesc, 0, self.runId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.goal, "")) {
            output.encodeStringElement(serialDesc, 1, self.goal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.startedAtMs != 0) {
            output.encodeLongElement(serialDesc, 2, self.startedAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.totalMs != 0) {
            output.encodeLongElement(serialDesc, 3, self.totalMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.ended) {
            output.encodeBooleanElement(serialDesc, 4, self.ended);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.firstFeedbackMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.firstFeedbackMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.modelCalls != 0) {
            output.encodeIntElement(serialDesc, 6, self.modelCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.lightCalls != 0) {
            output.encodeIntElement(serialDesc, 7, self.lightCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.callsWithoutUsage != 0) {
            output.encodeIntElement(serialDesc, 8, self.callsWithoutUsage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.inputTokens != 0) {
            output.encodeLongElement(serialDesc, 9, self.inputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.outputTokens != 0) {
            output.encodeLongElement(serialDesc, 10, self.outputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.cachedTokens != 0) {
            output.encodeLongElement(serialDesc, 11, self.cachedTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.allCalls != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, IntSerializer.INSTANCE, self.allCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.allHttpCalls != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, IntSerializer.INSTANCE, self.allHttpCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.allInputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LongSerializer.INSTANCE, self.allInputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.allOutputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, LongSerializer.INSTANCE, self.allOutputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.modelMs != 0) {
            output.encodeLongElement(serialDesc, 16, self.modelMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.retryWaitMs != 0) {
            output.encodeLongElement(serialDesc, 17, self.retryWaitMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.observeMs != 0) {
            output.encodeLongElement(serialDesc, 18, self.observeMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.actMs != 0) {
            output.encodeLongElement(serialDesc, 19, self.actMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.uiWaitMs != 0) {
            output.encodeLongElement(serialDesc, 20, self.uiWaitMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.observeCalls != 0) {
            output.encodeIntElement(serialDesc, 21, self.observeCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.actCalls != 0) {
            output.encodeIntElement(serialDesc, 22, self.actCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.steps != 0) {
            output.encodeIntElement(serialDesc, 23, self.steps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || !Intrinsics.areEqual(self.outcome, UNFINISHED)) {
            output.encodeStringElement(serialDesc, 24, self.outcome);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.failKind != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.failKind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.judged != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.judged);
        }
    }

    public RunMetrics(String runId, String goal, long startedAtMs, long totalMs, boolean ended, Long firstFeedbackMs, int modelCalls, int lightCalls, int callsWithoutUsage, long inputTokens, long outputTokens, long cachedTokens, Integer allCalls, Integer allHttpCalls, Long allInputTokens, Long allOutputTokens, long modelMs, long retryWaitMs, long observeMs, long actMs, long uiWaitMs, int observeCalls, int actCalls, int steps, String outcome, String failKind, String judged) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.runId = runId;
        this.goal = goal;
        this.startedAtMs = startedAtMs;
        this.totalMs = totalMs;
        this.ended = ended;
        this.firstFeedbackMs = firstFeedbackMs;
        this.modelCalls = modelCalls;
        this.lightCalls = lightCalls;
        this.callsWithoutUsage = callsWithoutUsage;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cachedTokens = cachedTokens;
        this.allCalls = allCalls;
        this.allHttpCalls = allHttpCalls;
        this.allInputTokens = allInputTokens;
        this.allOutputTokens = allOutputTokens;
        this.modelMs = modelMs;
        this.retryWaitMs = retryWaitMs;
        this.observeMs = observeMs;
        this.actMs = actMs;
        this.uiWaitMs = uiWaitMs;
        this.observeCalls = observeCalls;
        this.actCalls = actCalls;
        this.steps = steps;
        this.outcome = outcome;
        this.failKind = failKind;
        this.judged = judged;
    }

    public /* synthetic */ RunMetrics(String str, String str2, long j, long j2, boolean z, Long l, int i, int i2, int i3, long j3, long j4, long j5, Integer num, Integer num2, Long l2, Long l3, long j6, long j7, long j8, long j9, long j10, int i4, int i5, int i6, String str3, String str4, String str5, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) == 0 ? str2 : "", (i7 & 4) != 0 ? 0L : j, (i7 & 8) != 0 ? 0L : j2, (i7 & 16) != 0 ? false : z, (i7 & 32) != 0 ? null : l, (i7 & 64) != 0 ? 0 : i, (i7 & 128) != 0 ? 0 : i2, (i7 & 256) != 0 ? 0 : i3, (i7 & 512) != 0 ? 0L : j3, (i7 & 1024) != 0 ? 0L : j4, (i7 & 2048) != 0 ? 0L : j5, (i7 & 4096) != 0 ? null : num, (i7 & 8192) != 0 ? null : num2, (i7 & 16384) != 0 ? null : l2, (i7 & 32768) != 0 ? null : l3, (i7 & 65536) != 0 ? 0L : j6, (i7 & 131072) != 0 ? 0L : j7, (i7 & 262144) != 0 ? 0L : j8, (i7 & 524288) != 0 ? 0L : j9, (i7 & 1048576) != 0 ? 0L : j10, (i7 & 2097152) != 0 ? 0 : i4, (i7 & 4194304) != 0 ? 0 : i5, (i7 & 8388608) != 0 ? 0 : i6, (i7 & 16777216) != 0 ? UNFINISHED : str3, (i7 & 33554432) != 0 ? null : str4, (i7 & 67108864) != 0 ? null : str5);
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final long getTotalMs() {
        return this.totalMs;
    }

    public final boolean getEnded() {
        return this.ended;
    }

    public final Long getFirstFeedbackMs() {
        return this.firstFeedbackMs;
    }

    public final int getModelCalls() {
        return this.modelCalls;
    }

    public final int getLightCalls() {
        return this.lightCalls;
    }

    public final int getCallsWithoutUsage() {
        return this.callsWithoutUsage;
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

    public final Integer getAllCalls() {
        return this.allCalls;
    }

    public final Integer getAllHttpCalls() {
        return this.allHttpCalls;
    }

    public final Long getAllInputTokens() {
        return this.allInputTokens;
    }

    public final Long getAllOutputTokens() {
        return this.allOutputTokens;
    }

    public final long getModelMs() {
        return this.modelMs;
    }

    public final long getRetryWaitMs() {
        return this.retryWaitMs;
    }

    public final long getObserveMs() {
        return this.observeMs;
    }

    public final long getActMs() {
        return this.actMs;
    }

    public final long getUiWaitMs() {
        return this.uiWaitMs;
    }

    public final int getObserveCalls() {
        return this.observeCalls;
    }

    public final int getActCalls() {
        return this.actCalls;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getFailKind() {
        return this.failKind;
    }

    public final String getJudged() {
        return this.judged;
    }

    public final long getOtherMs() {
        return RangesKt.coerceAtLeast(((this.totalMs - this.modelMs) - this.observeMs) - this.actMs, 0L);
    }

    public final long getTokens() {
        return this.inputTokens + this.outputTokens;
    }

    public final boolean getSucceeded() {
        return SUCCESS.contains(this.outcome) && !CollectionsKt.contains(NOT_DONE, this.judged);
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\bH\u0002J\b\u0010(\u001a\u0004\u0018\u00010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000RR\u0010\u001e\u001aF\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00030 \u0012\u0004\u0012\u00020\u00030\u001fj\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00030 \u0012\u0004\u0012\u00020\u0003`!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mibot/core/record/RunMetrics$Builder;", "", "runId", "", "<init>", "(Ljava/lang/String;)V", "goal", "started", "", "Ljava/lang/Long;", "last", "ended", "Lcom/mibot/core/record/RunEvent$TaskEnded;", "firstFeedback", "calls", "", "light", "noUsage", "input", "output", "cached", "all", "Lcom/mibot/core/record/RunEvent$ModelCalls;", "modelMs", "retryMs", "steps", "judged", "tools", "", "Lcom/mibot/core/record/RunMetrics$Builder$Tool;", "kinds", "Ljava/util/HashMap;", "Lkotlin/Triple;", "Lkotlin/collections/HashMap;", "add", "", "e", "Lcom/mibot/core/record/RunEvent;", "feedback", MainScreenWatch.KEY_AT, "build", "Lcom/mibot/core/record/RunMetrics;", "Tool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private RunEvent.ModelCalls all;
        private long cached;
        private int calls;
        private RunEvent.TaskEnded ended;
        private Long firstFeedback;
        private String goal;
        private long input;
        private String judged;
        private final HashMap<Triple<String, Integer, String>, String> kinds;
        private long last;
        private int light;
        private long modelMs;
        private int noUsage;
        private long output;
        private long retryMs;
        private final String runId;
        private Long started;
        private int steps;
        private final List<Tool> tools;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: RunMetrics.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/record/RunMetrics$Builder$Tool;", "", "step", "", "source", "", "callId", "durationMs", "", "waitMs", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJ)V", "getStep", "()I", "getSource", "()Ljava/lang/String;", "getCallId", "getDurationMs", "()J", "getWaitMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        static final class Tool {
            private final String callId;
            private final long durationMs;
            private final String source;
            private final int step;
            private final long waitMs;

            public Tool(int step, String source, String callId, long durationMs, long waitMs) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.step = step;
                this.source = source;
                this.callId = callId;
                this.durationMs = durationMs;
                this.waitMs = waitMs;
            }

            public final String getCallId() {
                return this.callId;
            }

            public final long getDurationMs() {
                return this.durationMs;
            }

            public final String getSource() {
                return this.source;
            }

            public final int getStep() {
                return this.step;
            }

            public final long getWaitMs() {
                return this.waitMs;
            }
        }

        public Builder(String runId) {
            Intrinsics.checkNotNullParameter(runId, "runId");
            this.runId = runId;
            this.goal = "";
            this.tools = new ArrayList();
            this.kinds = new HashMap<>();
        }

        public /* synthetic */ Builder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final void add(RunEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            this.last = Math.max(this.last, e.getAtMs());
            if (e instanceof RunEvent.TaskStarted) {
                if (this.started == null) {
                    this.started = Long.valueOf(((RunEvent.TaskStarted) e).getAtMs());
                    this.goal = StringsKt.take(((RunEvent.TaskStarted) e).getGoal(), 80);
                    return;
                }
                return;
            }
            if (e instanceof RunEvent.ModelReply) {
                this.calls++;
                if (Intrinsics.areEqual(((RunEvent.ModelReply) e).getRole(), "light") || !((RunEvent.ModelReply) e).getActed()) {
                    this.light++;
                }
                if (((RunEvent.ModelReply) e).getInputTokens() == null && ((RunEvent.ModelReply) e).getOutputTokens() == null) {
                    this.noUsage++;
                }
                long j = this.input;
                Integer inputTokens = ((RunEvent.ModelReply) e).getInputTokens();
                this.input = j + ((long) (inputTokens != null ? inputTokens.intValue() : 0));
                long j2 = this.output;
                Integer outputTokens = ((RunEvent.ModelReply) e).getOutputTokens();
                this.output = j2 + ((long) (outputTokens != null ? outputTokens.intValue() : 0));
                long j3 = this.cached;
                Integer cachedTokens = ((RunEvent.ModelReply) e).getCachedTokens();
                this.cached = j3 + ((long) (cachedTokens != null ? cachedTokens.intValue() : 0));
                this.modelMs += RangesKt.coerceAtLeast(((RunEvent.ModelReply) e).getLatencyMs(), 0L);
                this.retryMs += RangesKt.coerceAtLeast(((RunEvent.ModelReply) e).getRetryWaitMs(), 0L);
                if (((RunEvent.ModelReply) e).getActed()) {
                    this.steps = Math.max(this.steps, ((RunEvent.ModelReply) e).getStep());
                    Long repliedAtMs = ((RunEvent.ModelReply) e).getRepliedAtMs();
                    feedback(repliedAtMs != null ? repliedAtMs.longValue() : ((RunEvent.ModelReply) e).getAtMs());
                    return;
                }
                return;
            }
            if (!(e instanceof RunEvent.ToolResult)) {
                if (e instanceof RunEvent.Activity) {
                    this.kinds.put(new Triple<>(((RunEvent.Activity) e).getSource(), Integer.valueOf(((RunEvent.Activity) e).getStep()), ((RunEvent.Activity) e).getCallId()), ((RunEvent.Activity) e).getKind());
                    feedback(((RunEvent.Activity) e).getAtMs());
                    return;
                }
                if (e instanceof RunEvent.TaskEnded) {
                    if (this.ended == null) {
                        this.ended = (RunEvent.TaskEnded) e;
                        return;
                    }
                    return;
                } else {
                    if (!(e instanceof RunEvent.ModelCalls)) {
                        if (e instanceof RunEvent.OutcomeJudged) {
                            this.judged = ((RunEvent.OutcomeJudged) e).getOutcome();
                            return;
                        }
                        return;
                    }
                    this.all = (RunEvent.ModelCalls) e;
                    return;
                }
            }
            this.tools.add(new Tool(((RunEvent.ToolResult) e).getStep(), ((RunEvent.ToolResult) e).getSource(), ((RunEvent.ToolResult) e).getCallId(), RangesKt.coerceAtLeast(((RunEvent.ToolResult) e).getDurationMs(), 0L), RangesKt.coerceAtLeast(((RunEvent.ToolResult) e).getWaitMs(), 0L)));
        }

        private final void feedback(long at) {
            if (this.firstFeedback != null) {
                Long l = this.firstFeedback;
                Intrinsics.checkNotNull(l);
                if (at >= l.longValue()) {
                    return;
                }
            }
            this.firstFeedback = Long.valueOf(at);
        }

        public final RunMetrics build() {
            Long lValueOf;
            int i;
            int i2;
            int i3;
            String outcome;
            Long l = this.started;
            if (l == null) {
                return null;
            }
            long start = l.longValue();
            RunEvent.TaskEnded end = this.ended;
            Function1 kindOf = new Function1() { // from class: com.mibot.core.record.RunMetrics$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunMetrics.Builder.build$lambda$0(this.f$0, (RunMetrics.Builder.Tool) obj);
                }
            };
            Iterable $this$partition$iv = this.tools;
            ArrayList first$iv = new ArrayList();
            ArrayList second$iv = new ArrayList();
            for (Object element$iv : $this$partition$iv) {
                Tool it = (Tool) element$iv;
                if (RunMetrics.NESTED.contains(it.getSource())) {
                    second$iv.add(element$iv);
                } else {
                    first$iv.add(element$iv);
                }
            }
            Pair pair = new Pair(first$iv, second$iv);
            List<Tool> top = (List) pair.component1();
            Iterable nested = (List) pair.component2();
            Iterator it2 = top.iterator();
            long observe = 0;
            long act = 0;
            while (it2.hasNext()) {
                Tool t = (Tool) it2.next();
                String kind = (String) kindOf.invoke(t);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : nested) {
                    Tool it3 = (Tool) element$iv$iv;
                    if (it3.getStep() == t.getStep()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable inner = (List) destination$iv$iv;
                Iterable $this$filter$iv = inner;
                int $i$f$filter = 0;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv) {
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    int $i$f$filter2 = $i$f$filter;
                    Tool it4 = (Tool) element$iv$iv2;
                    Iterator it5 = it2;
                    if (Intrinsics.areEqual(kindOf.invoke(it4), RunMetrics.OBSERVE)) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter = $i$f$filter2;
                    it2 = it5;
                }
                it2 = it2;
                long durationMs = 0;
                for (Tool it6 : (List) destination$iv$iv2) {
                    durationMs += it6.getDurationMs();
                }
                long innerObserve = RangesKt.coerceAtMost(durationMs, t.getDurationMs());
                if (Intrinsics.areEqual(kind, RunMetrics.OBSERVE)) {
                    observe += t.getDurationMs();
                } else if (!((Collection) inner).isEmpty()) {
                    observe += innerObserve;
                    act += RangesKt.coerceAtLeast((t.getDurationMs() - innerObserve) - t.getWaitMs(), 0L);
                } else if (kind != null) {
                    act += RangesKt.coerceAtLeast(t.getDurationMs() - t.getWaitMs(), 0L);
                }
            }
            Collection counted = this.kinds.values();
            Intrinsics.checkNotNullExpressionValue(counted, "<get-values>(...)");
            String str = this.runId;
            String str2 = this.goal;
            long jCoerceAtLeast = RangesKt.coerceAtLeast((end != null ? end.getAtMs() : this.last) - start, 0L);
            boolean z = end != null;
            Long l2 = this.firstFeedback;
            if (l2 != null) {
                long it7 = l2.longValue();
                lValueOf = Long.valueOf(RangesKt.coerceAtLeast(it7 - start, 0L));
            } else {
                lValueOf = null;
            }
            int i4 = this.calls;
            int i5 = this.light;
            int i6 = this.noUsage;
            long j = this.input;
            long j2 = this.output;
            long j3 = this.cached;
            RunEvent.ModelCalls modelCalls = this.all;
            Integer numValueOf = modelCalls != null ? Integer.valueOf(modelCalls.getCalls()) : null;
            RunEvent.ModelCalls modelCalls2 = this.all;
            Integer httpCalls = modelCalls2 != null ? modelCalls2.getHttpCalls() : null;
            RunEvent.ModelCalls modelCalls3 = this.all;
            Long lValueOf2 = modelCalls3 != null ? Long.valueOf(modelCalls3.getInputTokens()) : null;
            RunEvent.ModelCalls modelCalls4 = this.all;
            Long lValueOf3 = modelCalls4 != null ? Long.valueOf(modelCalls4.getOutputTokens()) : null;
            long j4 = this.modelMs;
            long j5 = this.retryMs;
            long waitMs = 0;
            for (Tool it8 : top) {
                waitMs += it8.getWaitMs();
            }
            Collection $this$count$iv = counted;
            if ($this$count$iv.isEmpty()) {
                i = i6;
                i2 = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv2 : $this$count$iv) {
                    i6 = i6;
                    String it9 = (String) element$iv2;
                    if (Intrinsics.areEqual(it9, RunMetrics.OBSERVE)) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = i6;
                i2 = count$iv;
            }
            Collection $this$count$iv2 = counted;
            if ($this$count$iv2.isEmpty()) {
                i3 = 0;
            } else {
                int count$iv2 = 0;
                for (Object element$iv3 : $this$count$iv2) {
                    counted = counted;
                    String it10 = (String) element$iv3;
                    $this$count$iv2 = $this$count$iv2;
                    if (Intrinsics.areEqual(it10, RunMetrics.ACT)) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i3 = count$iv2;
            }
            int count$iv3 = this.steps;
            if (end == null || (outcome = end.getOutcome()) == null) {
                outcome = RunMetrics.UNFINISHED;
            }
            return new RunMetrics(str, str2, start, jCoerceAtLeast, z, lValueOf, i4, i5, i, j, j2, j3, numValueOf, httpCalls, lValueOf2, lValueOf3, j4, j5, observe, act, waitMs, i2, i3, count$iv3, outcome, end != null ? end.getKind() : null, this.judged);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String build$lambda$0(Builder this$0, Tool t) {
            Intrinsics.checkNotNullParameter(t, "t");
            return this$0.kinds.get(new Triple(t.getSource(), Integer.valueOf(t.getStep()), t.getCallId()));
        }
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0005J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/record/RunMetrics$Companion;", "", "<init>", "()V", "UNFINISHED", "", "GOAL_MAX", "", "OBSERVE", "ACT", "ROLE_LIGHT", "NESTED", "", "SUCCESS", "NOT_DONE", "of", "Lcom/mibot/core/record/RunMetrics;", "events", "", "Lcom/mibot/core/record/RunEvent;", "runId", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RunMetrics> serializer() {
            return new GeneratedSerializer<RunMetrics>() { // from class: com.mibot.core.record.RunMetrics$$serializer
                private static final SerialDescriptor descriptor;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.mibot.core.record.RunMetrics", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.mibot.core.record.RunMetrics$$serializer:0x0002: SGET  A[WRAPPED] (LINE:181) com.mibot.core.record.RunMetrics$$serializer.INSTANCE com.mibot.core.record.RunMetrics$$serializer)
                         (LINE:181) in method: com.mibot.core.record.RunMetrics.Companion.serializer():kotlinx.serialization.KSerializer<com.mibot.core.record.RunMetrics>, file: classes13.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:348)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: CONSTRUCTOR (r0v1 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.mibot.core.record.RunMetrics")
                          (wrap com.mibot.core.record.RunMetrics$$serializer:0x0009: SGET  A[WRAPPED] com.mibot.core.record.RunMetrics$$serializer.INSTANCE com.mibot.core.record.RunMetrics$$serializer)
                          (27 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:27) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.mibot.core.record.RunMetrics$$serializer.<clinit>():void, file: classes13.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.mibot.core.record.RunMetrics$$serializer
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                        	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:782)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.mibot.core.record.RunMetrics$$serializer r0 = com.mibot.core.record.RunMetrics$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.record.RunMetrics.Companion.serializer():kotlinx.serialization.KSerializer");
                }

                public static /* synthetic */ RunMetrics of$default(Companion companion, List list, String str, int i, Object obj) {
                    if ((i & 2) != 0) {
                        str = "";
                    }
                    return companion.of(list, str);
                }

                public final RunMetrics of(List<? extends RunEvent> events, String runId) {
                    Intrinsics.checkNotNullParameter(events, "events");
                    Intrinsics.checkNotNullParameter(runId, "runId");
                    Builder $this$of_u24lambda_u240 = new Builder(runId);
                    List<? extends RunEvent> $this$forEach$iv = events;
                    for (Object element$iv : $this$forEach$iv) {
                        RunEvent p0 = (RunEvent) element$iv;
                        $this$of_u24lambda_u240.add(p0);
                    }
                    return $this$of_u24lambda_u240.build();
                }
            }
        }
