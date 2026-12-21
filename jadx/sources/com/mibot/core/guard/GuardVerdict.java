package com.mibot.core.guard;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: OperationGuards.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0007J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/guard/GuardVerdict;", "", "code", "", "severity", "Lcom/mibot/core/guard/Severity;", "evidence", "Lkotlinx/serialization/json/JsonObject;", "nudge", "<init>", "(Ljava/lang/String;Lcom/mibot/core/guard/Severity;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSeverity", "()Lcom/mibot/core/guard/Severity;", "getEvidence", "()Lkotlinx/serialization/json/JsonObject;", "getNudge", "toJson", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GuardVerdict {
    private final String code;
    private final JsonObject evidence;
    private final String nudge;
    private final Severity severity;

    public static /* synthetic */ GuardVerdict copy$default(GuardVerdict guardVerdict, String str, Severity severity, JsonObject jsonObject, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guardVerdict.code;
        }
        if ((i & 2) != 0) {
            severity = guardVerdict.severity;
        }
        if ((i & 4) != 0) {
            jsonObject = guardVerdict.evidence;
        }
        if ((i & 8) != 0) {
            str2 = guardVerdict.nudge;
        }
        return guardVerdict.copy(str, severity, jsonObject, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getEvidence() {
        return this.evidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNudge() {
        return this.nudge;
    }

    public final GuardVerdict copy(String code, Severity severity, JsonObject evidence, String nudge) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        return new GuardVerdict(code, severity, evidence, nudge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuardVerdict)) {
            return false;
        }
        GuardVerdict guardVerdict = (GuardVerdict) other;
        return Intrinsics.areEqual(this.code, guardVerdict.code) && this.severity == guardVerdict.severity && Intrinsics.areEqual(this.evidence, guardVerdict.evidence) && Intrinsics.areEqual(this.nudge, guardVerdict.nudge);
    }

    public int hashCode() {
        return (((((this.code.hashCode() * 31) + this.severity.hashCode()) * 31) + this.evidence.hashCode()) * 31) + (this.nudge == null ? 0 : this.nudge.hashCode());
    }

    public String toString() {
        return "GuardVerdict(code=" + this.code + ", severity=" + this.severity + ", evidence=" + this.evidence + ", nudge=" + this.nudge + ")";
    }

    public GuardVerdict(String code, Severity severity, JsonObject evidence, String nudge) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        this.code = code;
        this.severity = severity;
        this.evidence = evidence;
        this.nudge = nudge;
    }

    public /* synthetic */ GuardVerdict(String str, Severity severity, JsonObject jsonObject, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, severity, jsonObject, (i & 8) != 0 ? null : str2);
    }

    public final String getCode() {
        return this.code;
    }

    public final JsonObject getEvidence() {
        return this.evidence;
    }

    public final String getNudge() {
        return this.nudge;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public final JsonObject toJson() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "code", this.code);
        JsonElementBuildersKt.put(builder$iv, "severity", this.severity.getWire());
        builder$iv.put("evidence", this.evidence);
        String it = this.nudge;
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "nudge", it);
        }
        return builder$iv.build();
    }
}
