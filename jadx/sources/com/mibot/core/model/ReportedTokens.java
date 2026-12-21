package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InferenceRequest.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/model/ReportedTokens;", "", "input", "", "output", "cached", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getInput", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOutput", "getCached", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/mibot/core/model/ReportedTokens;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReportedTokens {
    private final Integer cached;
    private final Integer input;
    private final Integer output;

    public static /* synthetic */ ReportedTokens copy$default(ReportedTokens reportedTokens, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = reportedTokens.input;
        }
        if ((i & 2) != 0) {
            num2 = reportedTokens.output;
        }
        if ((i & 4) != 0) {
            num3 = reportedTokens.cached;
        }
        return reportedTokens.copy(num, num2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCached() {
        return this.cached;
    }

    public final ReportedTokens copy(Integer input, Integer output, Integer cached) {
        return new ReportedTokens(input, output, cached);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportedTokens)) {
            return false;
        }
        ReportedTokens reportedTokens = (ReportedTokens) other;
        return Intrinsics.areEqual(this.input, reportedTokens.input) && Intrinsics.areEqual(this.output, reportedTokens.output) && Intrinsics.areEqual(this.cached, reportedTokens.cached);
    }

    public int hashCode() {
        return ((((this.input == null ? 0 : this.input.hashCode()) * 31) + (this.output == null ? 0 : this.output.hashCode())) * 31) + (this.cached != null ? this.cached.hashCode() : 0);
    }

    public String toString() {
        return "ReportedTokens(input=" + this.input + ", output=" + this.output + ", cached=" + this.cached + ")";
    }

    public ReportedTokens(Integer input, Integer output, Integer cached) {
        this.input = input;
        this.output = output;
        this.cached = cached;
    }

    public final Integer getCached() {
        return this.cached;
    }

    public final Integer getInput() {
        return this.input;
    }

    public final Integer getOutput() {
        return this.output;
    }
}
