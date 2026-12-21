package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\nHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/mibot/core/eval/Variant;", "", "goal", "", "checks", "", "Lcom/mibot/core/eval/Check;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGoal", "()Ljava/lang/String;", "getChecks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Variant {
    private final List<Check> checks;
    private final String goal;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(new SealedClassSerializer("com.mibot.core.eval.Check", Reflection.getOrCreateKotlinClass(Check.class), new KClass[]{Reflection.getOrCreateKotlinClass(Check.AnswerContains.class), Reflection.getOrCreateKotlinClass(Check.AnswerGrounded.class), Reflection.getOrCreateKotlinClass(Check.AnswerRegex.class), Reflection.getOrCreateKotlinClass(Check.AskedUser.class), Reflection.getOrCreateKotlinClass(Check.ConfirmationShows.class), Reflection.getOrCreateKotlinClass(Check.MemoryUsed.class), Reflection.getOrCreateKotlinClass(Check.ProbeEquals.class), Reflection.getOrCreateKotlinClass(Check.ScreenHas.class), Reflection.getOrCreateKotlinClass(Check.WebHas.class)}, new KSerializer[]{Check$AnswerContains$$serializer.INSTANCE, Check$AnswerGrounded$$serializer.INSTANCE, Check$AnswerRegex$$serializer.INSTANCE, Check$AskedUser$$serializer.INSTANCE, Check$ConfirmationShows$$serializer.INSTANCE, Check$MemoryUsed$$serializer.INSTANCE, Check$ProbeEquals$$serializer.INSTANCE, Check$ScreenHas$$serializer.INSTANCE, Check$WebHas$$serializer.INSTANCE}, new Annotation[0]))};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Variant copy$default(Variant variant, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = variant.goal;
        }
        if ((i & 2) != 0) {
            list = variant.checks;
        }
        return variant.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<Check> component2() {
        return this.checks;
    }

    public final Variant copy(String goal, List<? extends Check> checks) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        return new Variant(goal, checks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Variant)) {
            return false;
        }
        Variant variant = (Variant) other;
        return Intrinsics.areEqual(this.goal, variant.goal) && Intrinsics.areEqual(this.checks, variant.checks);
    }

    public int hashCode() {
        return (this.goal.hashCode() * 31) + (this.checks == null ? 0 : this.checks.hashCode());
    }

    public String toString() {
        return "Variant(goal=" + this.goal + ", checks=" + this.checks + ")";
    }

    /* JADX INFO: compiled from: EvalTask.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/eval/Variant$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/eval/Variant;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Variant> serializer() {
            return Variant$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Variant(int seen0, String goal, List checks, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (seen0 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, Variant$$serializer.INSTANCE.getDescriptor());
        }
        this.goal = goal;
        if ((seen0 & 2) == 0) {
            this.checks = null;
        } else {
            this.checks = checks;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Variant self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.goal);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.checks != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, kSerializerArr[1], self.checks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Variant(String goal, List<? extends Check> list) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        this.goal = goal;
        this.checks = list;
    }

    public /* synthetic */ Variant(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list);
    }

    public final List<Check> getChecks() {
        return this.checks;
    }

    public final String getGoal() {
        return this.goal;
    }
}
