package com.mibot.core.replay;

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

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006."}, d2 = {"Lcom/mibot/core/replay/RouteStep;", "", "tool", "", "argsJson", "target", "Lcom/mibot/core/replay/Selector;", "before", "Lcom/mibot/core/replay/Anchors;", "after", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/replay/Selector;Lcom/mibot/core/replay/Anchors;Lcom/mibot/core/replay/Anchors;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/replay/Selector;Lcom/mibot/core/replay/Anchors;Lcom/mibot/core/replay/Anchors;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTool", "()Ljava/lang/String;", "getArgsJson", "getTarget", "()Lcom/mibot/core/replay/Selector;", "getBefore", "()Lcom/mibot/core/replay/Anchors;", "getAfter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RouteStep {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Anchors after;
    private final String argsJson;
    private final Anchors before;
    private final Selector target;
    private final String tool;

    public static /* synthetic */ RouteStep copy$default(RouteStep routeStep, String str, String str2, Selector selector, Anchors anchors, Anchors anchors2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = routeStep.tool;
        }
        if ((i & 2) != 0) {
            str2 = routeStep.argsJson;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            selector = routeStep.target;
        }
        Selector selector2 = selector;
        if ((i & 8) != 0) {
            anchors = routeStep.before;
        }
        Anchors anchors3 = anchors;
        if ((i & 16) != 0) {
            anchors2 = routeStep.after;
        }
        return routeStep.copy(str, str3, selector2, anchors3, anchors2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArgsJson() {
        return this.argsJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Selector getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Anchors getBefore() {
        return this.before;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Anchors getAfter() {
        return this.after;
    }

    public final RouteStep copy(String tool, String argsJson, Selector target, Anchors before, Anchors after) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        return new RouteStep(tool, argsJson, target, before, after);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteStep)) {
            return false;
        }
        RouteStep routeStep = (RouteStep) other;
        return Intrinsics.areEqual(this.tool, routeStep.tool) && Intrinsics.areEqual(this.argsJson, routeStep.argsJson) && Intrinsics.areEqual(this.target, routeStep.target) && Intrinsics.areEqual(this.before, routeStep.before) && Intrinsics.areEqual(this.after, routeStep.after);
    }

    public int hashCode() {
        return (((((((this.tool.hashCode() * 31) + this.argsJson.hashCode()) * 31) + (this.target == null ? 0 : this.target.hashCode())) * 31) + this.before.hashCode()) * 31) + this.after.hashCode();
    }

    public String toString() {
        return "RouteStep(tool=" + this.tool + ", argsJson=" + this.argsJson + ", target=" + this.target + ", before=" + this.before + ", after=" + this.after + ")";
    }

    /* JADX INFO: compiled from: Route.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/replay/RouteStep$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/replay/RouteStep;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RouteStep> serializer() {
            return RouteStep$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RouteStep(int seen0, String tool, String argsJson, Selector target, Anchors before, Anchors after, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (seen0 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, RouteStep$$serializer.INSTANCE.getDescriptor());
        }
        this.tool = tool;
        this.argsJson = argsJson;
        this.target = target;
        this.before = before;
        this.after = after;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RouteStep self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.tool);
        output.encodeStringElement(serialDesc, 1, self.argsJson);
        output.encodeNullableSerializableElement(serialDesc, 2, Selector$$serializer.INSTANCE, self.target);
        output.encodeSerializableElement(serialDesc, 3, Anchors$$serializer.INSTANCE, self.before);
        output.encodeSerializableElement(serialDesc, 4, Anchors$$serializer.INSTANCE, self.after);
    }

    public RouteStep(String tool, String argsJson, Selector target, Anchors before, Anchors after) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        this.tool = tool;
        this.argsJson = argsJson;
        this.target = target;
        this.before = before;
        this.after = after;
    }

    public final Anchors getAfter() {
        return this.after;
    }

    public final String getArgsJson() {
        return this.argsJson;
    }

    public final Anchors getBefore() {
        return this.before;
    }

    public final Selector getTarget() {
        return this.target;
    }

    public final String getTool() {
        return this.tool;
    }
}
