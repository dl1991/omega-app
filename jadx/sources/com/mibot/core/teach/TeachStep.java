package com.mibot.core.teach;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002CDBw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0018J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u008d\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\u0007HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001e¨\u0006E"}, d2 = {"Lcom/mibot/core/teach/TeachStep;", "", "id", "", "atMs", "", "packageName", "", "window", "kind", "Lcom/mibot/core/teach/TeachKind;", "nodeName", "viewId", "insufficient", "", "sensitiveOmitted", "needsClarification", "correction", "explanation", "<init>", "(IJLjava/lang/String;Ljava/lang/String;Lcom/mibot/core/teach/TeachKind;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIJLjava/lang/String;Ljava/lang/String;Lcom/mibot/core/teach/TeachKind;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getAtMs", "()J", "getPackageName", "()Ljava/lang/String;", "getWindow", "getKind", "()Lcom/mibot/core/teach/TeachKind;", "getNodeName", "getViewId", "getInsufficient", "()Z", "getSensitiveOmitted", "getNeedsClarification", "getCorrection", "getExplanation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TeachStep {
    private final long atMs;
    private final String correction;
    private final String explanation;
    private final int id;
    private final boolean insufficient;
    private final TeachKind kind;
    private final boolean needsClarification;
    private final String nodeName;
    private final String packageName;
    private final boolean sensitiveOmitted;
    private final String viewId;
    private final String window;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, TeachKind.INSTANCE.serializer(), null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getNeedsClarification() {
        return this.needsClarification;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCorrection() {
        return this.correction;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWindow() {
        return this.window;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TeachKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNodeName() {
        return this.nodeName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getInsufficient() {
        return this.insufficient;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSensitiveOmitted() {
        return this.sensitiveOmitted;
    }

    public final TeachStep copy(int id, long atMs, String packageName, String window, TeachKind kind, String nodeName, String viewId, boolean insufficient, boolean sensitiveOmitted, boolean needsClarification, String correction, String explanation) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new TeachStep(id, atMs, packageName, window, kind, nodeName, viewId, insufficient, sensitiveOmitted, needsClarification, correction, explanation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachStep)) {
            return false;
        }
        TeachStep teachStep = (TeachStep) other;
        return this.id == teachStep.id && this.atMs == teachStep.atMs && Intrinsics.areEqual(this.packageName, teachStep.packageName) && Intrinsics.areEqual(this.window, teachStep.window) && this.kind == teachStep.kind && Intrinsics.areEqual(this.nodeName, teachStep.nodeName) && Intrinsics.areEqual(this.viewId, teachStep.viewId) && this.insufficient == teachStep.insufficient && this.sensitiveOmitted == teachStep.sensitiveOmitted && this.needsClarification == teachStep.needsClarification && Intrinsics.areEqual(this.correction, teachStep.correction) && Intrinsics.areEqual(this.explanation, teachStep.explanation);
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.id) * 31) + Long.hashCode(this.atMs)) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + (this.window == null ? 0 : this.window.hashCode())) * 31) + this.kind.hashCode()) * 31) + (this.nodeName == null ? 0 : this.nodeName.hashCode())) * 31) + (this.viewId == null ? 0 : this.viewId.hashCode())) * 31) + Boolean.hashCode(this.insufficient)) * 31) + Boolean.hashCode(this.sensitiveOmitted)) * 31) + Boolean.hashCode(this.needsClarification)) * 31) + (this.correction == null ? 0 : this.correction.hashCode())) * 31) + (this.explanation != null ? this.explanation.hashCode() : 0);
    }

    public String toString() {
        return "TeachStep(id=" + this.id + ", atMs=" + this.atMs + ", packageName=" + this.packageName + ", window=" + this.window + ", kind=" + this.kind + ", nodeName=" + this.nodeName + ", viewId=" + this.viewId + ", insufficient=" + this.insufficient + ", sensitiveOmitted=" + this.sensitiveOmitted + ", needsClarification=" + this.needsClarification + ", correction=" + this.correction + ", explanation=" + this.explanation + ")";
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/teach/TeachStep$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/teach/TeachStep;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TeachStep> serializer() {
            return TeachStep$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TeachStep(int seen0, int id, long atMs, String packageName, String window, TeachKind kind, String nodeName, String viewId, boolean insufficient, boolean sensitiveOmitted, boolean needsClarification, String correction, String explanation, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (seen0 & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1023, TeachStep$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.atMs = atMs;
        this.packageName = packageName;
        this.window = window;
        this.kind = kind;
        this.nodeName = nodeName;
        this.viewId = viewId;
        this.insufficient = insufficient;
        this.sensitiveOmitted = sensitiveOmitted;
        this.needsClarification = needsClarification;
        if ((seen0 & 1024) == 0) {
            this.correction = null;
        } else {
            this.correction = correction;
        }
        if ((seen0 & 2048) == 0) {
            this.explanation = null;
        } else {
            this.explanation = explanation;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TeachStep self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeLongElement(serialDesc, 1, self.atMs);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.packageName);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.window);
        output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.kind);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.nodeName);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.viewId);
        output.encodeBooleanElement(serialDesc, 7, self.insufficient);
        output.encodeBooleanElement(serialDesc, 8, self.sensitiveOmitted);
        output.encodeBooleanElement(serialDesc, 9, self.needsClarification);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.correction != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.correction);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.explanation != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.explanation);
        }
    }

    public TeachStep(int id, long atMs, String packageName, String window, TeachKind kind, String nodeName, String viewId, boolean insufficient, boolean sensitiveOmitted, boolean needsClarification, String correction, String explanation) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = id;
        this.atMs = atMs;
        this.packageName = packageName;
        this.window = window;
        this.kind = kind;
        this.nodeName = nodeName;
        this.viewId = viewId;
        this.insufficient = insufficient;
        this.sensitiveOmitted = sensitiveOmitted;
        this.needsClarification = needsClarification;
        this.correction = correction;
        this.explanation = explanation;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TeachStep(int i, long j, String str, String str2, TeachKind teachKind, String str3, String str4, boolean z, boolean z2, boolean z3, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i2 & 1024) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        if ((i2 & 2048) == 0) {
            str8 = str6;
        } else {
            str8 = null;
        }
        this(i, j, str, str2, teachKind, str3, str4, z, z2, z3, str7, str8);
    }

    public final int getId() {
        return this.id;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getWindow() {
        return this.window;
    }

    public final TeachKind getKind() {
        return this.kind;
    }

    public final String getNodeName() {
        return this.nodeName;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public final boolean getInsufficient() {
        return this.insufficient;
    }

    public final boolean getSensitiveOmitted() {
        return this.sensitiveOmitted;
    }

    public final boolean getNeedsClarification() {
        return this.needsClarification;
    }

    public final String getCorrection() {
        return this.correction;
    }

    public final String getExplanation() {
        return this.explanation;
    }
}
