package com.openminis.app.provider.thinking;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ThinkingRuleResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingResolveTrace;", "", "matchedRuleLabel", "", "matchedRuleKind", "Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;", "formatSource", "emittedKeys", "", "clampedFrom", "clampedTo", "<init>", "(Ljava/lang/String;Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getMatchedRuleLabel", "()Ljava/lang/String;", "getMatchedRuleKind", "()Lcom/openminis/app/provider/thinking/ThinkingRule$Kind;", "getFormatSource", "getEmittedKeys", "()Ljava/util/List;", "getClampedFrom", "getClampedTo", "logLine", "getLogLine", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThinkingResolveTrace {
    public static final int $stable = 8;
    private final String clampedFrom;
    private final String clampedTo;
    private final List<String> emittedKeys;
    private final String formatSource;
    private final ThinkingRule.Kind matchedRuleKind;
    private final String matchedRuleLabel;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThinkingResolveTrace copy$default(ThinkingResolveTrace thinkingResolveTrace, String str, ThinkingRule.Kind kind, String str2, List list, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = thinkingResolveTrace.matchedRuleLabel;
        }
        if ((i & 2) != 0) {
            kind = thinkingResolveTrace.matchedRuleKind;
        }
        ThinkingRule.Kind kind2 = kind;
        if ((i & 4) != 0) {
            str2 = thinkingResolveTrace.formatSource;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            list = thinkingResolveTrace.emittedKeys;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            str3 = thinkingResolveTrace.clampedFrom;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            str4 = thinkingResolveTrace.clampedTo;
        }
        return thinkingResolveTrace.copy(str, kind2, str5, list2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMatchedRuleLabel() {
        return this.matchedRuleLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThinkingRule.Kind getMatchedRuleKind() {
        return this.matchedRuleKind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormatSource() {
        return this.formatSource;
    }

    public final List<String> component4() {
        return this.emittedKeys;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClampedFrom() {
        return this.clampedFrom;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClampedTo() {
        return this.clampedTo;
    }

    public final ThinkingResolveTrace copy(String matchedRuleLabel, ThinkingRule.Kind matchedRuleKind, String formatSource, List<String> emittedKeys, String clampedFrom, String clampedTo) {
        Intrinsics.checkNotNullParameter(matchedRuleLabel, "matchedRuleLabel");
        Intrinsics.checkNotNullParameter(matchedRuleKind, "matchedRuleKind");
        Intrinsics.checkNotNullParameter(formatSource, "formatSource");
        Intrinsics.checkNotNullParameter(emittedKeys, "emittedKeys");
        return new ThinkingResolveTrace(matchedRuleLabel, matchedRuleKind, formatSource, emittedKeys, clampedFrom, clampedTo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThinkingResolveTrace)) {
            return false;
        }
        ThinkingResolveTrace thinkingResolveTrace = (ThinkingResolveTrace) other;
        return Intrinsics.areEqual(this.matchedRuleLabel, thinkingResolveTrace.matchedRuleLabel) && this.matchedRuleKind == thinkingResolveTrace.matchedRuleKind && Intrinsics.areEqual(this.formatSource, thinkingResolveTrace.formatSource) && Intrinsics.areEqual(this.emittedKeys, thinkingResolveTrace.emittedKeys) && Intrinsics.areEqual(this.clampedFrom, thinkingResolveTrace.clampedFrom) && Intrinsics.areEqual(this.clampedTo, thinkingResolveTrace.clampedTo);
    }

    public int hashCode() {
        return (((((((((this.matchedRuleLabel.hashCode() * 31) + this.matchedRuleKind.hashCode()) * 31) + this.formatSource.hashCode()) * 31) + this.emittedKeys.hashCode()) * 31) + (this.clampedFrom == null ? 0 : this.clampedFrom.hashCode())) * 31) + (this.clampedTo != null ? this.clampedTo.hashCode() : 0);
    }

    public String toString() {
        return "ThinkingResolveTrace(matchedRuleLabel=" + this.matchedRuleLabel + ", matchedRuleKind=" + this.matchedRuleKind + ", formatSource=" + this.formatSource + ", emittedKeys=" + this.emittedKeys + ", clampedFrom=" + this.clampedFrom + ", clampedTo=" + this.clampedTo + ")";
    }

    public ThinkingResolveTrace(String matchedRuleLabel, ThinkingRule.Kind matchedRuleKind, String formatSource, List<String> emittedKeys, String clampedFrom, String clampedTo) {
        Intrinsics.checkNotNullParameter(matchedRuleLabel, "matchedRuleLabel");
        Intrinsics.checkNotNullParameter(matchedRuleKind, "matchedRuleKind");
        Intrinsics.checkNotNullParameter(formatSource, "formatSource");
        Intrinsics.checkNotNullParameter(emittedKeys, "emittedKeys");
        this.matchedRuleLabel = matchedRuleLabel;
        this.matchedRuleKind = matchedRuleKind;
        this.formatSource = formatSource;
        this.emittedKeys = emittedKeys;
        this.clampedFrom = clampedFrom;
        this.clampedTo = clampedTo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ThinkingResolveTrace(String str, ThinkingRule.Kind kind, String str2, List list, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        if ((i & 16) == 0) {
            str5 = str3;
        } else {
            str5 = null;
        }
        if ((i & 32) == 0) {
            str6 = str4;
        } else {
            str6 = null;
        }
        this(str, kind, str2, list, str5, str6);
    }

    public final String getMatchedRuleLabel() {
        return this.matchedRuleLabel;
    }

    public final ThinkingRule.Kind getMatchedRuleKind() {
        return this.matchedRuleKind;
    }

    public final String getFormatSource() {
        return this.formatSource;
    }

    public final List<String> getEmittedKeys() {
        return this.emittedKeys;
    }

    public final String getClampedFrom() {
        return this.clampedFrom;
    }

    public final String getClampedTo() {
        return this.clampedTo;
    }

    public final String getLogLine() {
        List $this$_get_logLine__u24lambda_u240 = CollectionsKt.createListBuilder();
        $this$_get_logLine__u24lambda_u240.add("rule=" + this.matchedRuleLabel);
        $this$_get_logLine__u24lambda_u240.add("kind=" + this.matchedRuleKind);
        $this$_get_logLine__u24lambda_u240.add("src=" + this.formatSource);
        if (this.clampedFrom != null && this.clampedTo != null && !Intrinsics.areEqual(this.clampedFrom, this.clampedTo)) {
            $this$_get_logLine__u24lambda_u240.add("clamp=" + this.clampedFrom + "->" + this.clampedTo);
        }
        $this$_get_logLine__u24lambda_u240.add("keys=[" + CollectionsKt.joinToString$default(CollectionsKt.sorted(this.emittedKeys), ",", null, null, 0, null, null, 62, null) + "]");
        return CollectionsKt.joinToString$default(CollectionsKt.build($this$_get_logLine__u24lambda_u240), StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
