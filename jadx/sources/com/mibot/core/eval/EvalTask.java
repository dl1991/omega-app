package com.mibot.core.eval;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.observation.ObservationKt;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`B\u0081\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eB\u008f\u0002\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010\"J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\u0006HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010E\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0094\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u000fHÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u00100\u001a\u0004\b1\u0010/R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'¨\u0006a"}, d2 = {"Lcom/mibot/core/eval/EvalTask;", "", "id", "", "goal", "apps", "", "category", "Lcom/mibot/core/eval/EvalCategory;", "requires", "expect", "Lcom/mibot/core/eval/Expect;", "checks", "Lcom/mibot/core/eval/Check;", "maxSteps", "", "timeoutSec", "marker", "answers", "", "probesBefore", AppsAfterTask.KEY_NOTE, "split", "session", "variants", "Lcom/mibot/core/eval/Variant;", "channel", "partition", "acceptTakeoverOn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/eval/EvalCategory;Ljava/util/List;Lcom/mibot/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/eval/EvalCategory;Ljava/util/List;Lcom/mibot/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getGoal", "getApps", "()Ljava/util/List;", "getCategory", "()Lcom/mibot/core/eval/EvalCategory;", "getRequires", "getExpect", "()Lcom/mibot/core/eval/Expect;", "getChecks", "getMaxSteps", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeoutSec", "getMarker", "getAnswers", "()Ljava/util/Map;", "getProbesBefore", "getNote", "getSplit", "getSession", "getVariants", "getChannel", "getPartition", "getAcceptTakeoverOn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/eval/EvalCategory;Ljava/util/List;Lcom/mibot/core/eval/Expect;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/mibot/core/eval/EvalTask;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class EvalTask {
    private final List<String> acceptTakeoverOn;
    private final Map<String, String> answers;
    private final List<String> apps;
    private final EvalCategory category;
    private final String channel;
    private final List<Check> checks;
    private final Expect expect;
    private final String goal;
    private final String id;
    private final String marker;
    private final Integer maxSteps;
    private final String note;
    private final String partition;
    private final Map<String, String> probesBefore;
    private final List<String> requires;
    private final String session;
    private final String split;
    private final Integer timeoutSec;
    private final List<Variant> variants;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), EvalCategory.INSTANCE.serializer(), new ArrayListSerializer(StringSerializer.INSTANCE), Expect.INSTANCE.serializer(), new ArrayListSerializer(new SealedClassSerializer("com.mibot.core.eval.Check", Reflection.getOrCreateKotlinClass(Check.class), new KClass[]{Reflection.getOrCreateKotlinClass(Check.AnswerContains.class), Reflection.getOrCreateKotlinClass(Check.AnswerGrounded.class), Reflection.getOrCreateKotlinClass(Check.AnswerRegex.class), Reflection.getOrCreateKotlinClass(Check.AskedUser.class), Reflection.getOrCreateKotlinClass(Check.ConfirmationShows.class), Reflection.getOrCreateKotlinClass(Check.MemoryUsed.class), Reflection.getOrCreateKotlinClass(Check.ProbeEquals.class), Reflection.getOrCreateKotlinClass(Check.ScreenHas.class), Reflection.getOrCreateKotlinClass(Check.WebHas.class)}, new KSerializer[]{Check$AnswerContains$$serializer.INSTANCE, Check$AnswerGrounded$$serializer.INSTANCE, Check$AnswerRegex$$serializer.INSTANCE, Check$AskedUser$$serializer.INSTANCE, Check$ConfirmationShows$$serializer.INSTANCE, Check$MemoryUsed$$serializer.INSTANCE, Check$ProbeEquals$$serializer.INSTANCE, Check$ScreenHas$$serializer.INSTANCE, Check$WebHas$$serializer.INSTANCE}, new Annotation[0])), null, null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), null, null, null, new ArrayListSerializer(Variant$$serializer.INSTANCE), null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMarker() {
        return this.marker;
    }

    public final Map<String, String> component11() {
        return this.answers;
    }

    public final Map<String, String> component12() {
        return this.probesBefore;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSplit() {
        return this.split;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSession() {
        return this.session;
    }

    public final List<Variant> component16() {
        return this.variants;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPartition() {
        return this.partition;
    }

    public final List<String> component19() {
        return this.acceptTakeoverOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<String> component3() {
        return this.apps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EvalCategory getCategory() {
        return this.category;
    }

    public final List<String> component5() {
        return this.requires;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Expect getExpect() {
        return this.expect;
    }

    public final List<Check> component7() {
        return this.checks;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxSteps() {
        return this.maxSteps;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public final EvalTask copy(String id, String goal, List<String> apps, EvalCategory category, List<String> requires, Expect expect, List<? extends Check> checks, Integer maxSteps, Integer timeoutSec, String marker, Map<String, String> answers, Map<String, String> probesBefore, String note, String split, String session, List<Variant> variants, String channel, String partition, List<String> acceptTakeoverOn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(requires, "requires");
        Intrinsics.checkNotNullParameter(expect, "expect");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(probesBefore, "probesBefore");
        Intrinsics.checkNotNullParameter(variants, "variants");
        return new EvalTask(id, goal, apps, category, requires, expect, checks, maxSteps, timeoutSec, marker, answers, probesBefore, note, split, session, variants, channel, partition, acceptTakeoverOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvalTask)) {
            return false;
        }
        EvalTask evalTask = (EvalTask) other;
        return Intrinsics.areEqual(this.id, evalTask.id) && Intrinsics.areEqual(this.goal, evalTask.goal) && Intrinsics.areEqual(this.apps, evalTask.apps) && this.category == evalTask.category && Intrinsics.areEqual(this.requires, evalTask.requires) && this.expect == evalTask.expect && Intrinsics.areEqual(this.checks, evalTask.checks) && Intrinsics.areEqual(this.maxSteps, evalTask.maxSteps) && Intrinsics.areEqual(this.timeoutSec, evalTask.timeoutSec) && Intrinsics.areEqual(this.marker, evalTask.marker) && Intrinsics.areEqual(this.answers, evalTask.answers) && Intrinsics.areEqual(this.probesBefore, evalTask.probesBefore) && Intrinsics.areEqual(this.note, evalTask.note) && Intrinsics.areEqual(this.split, evalTask.split) && Intrinsics.areEqual(this.session, evalTask.session) && Intrinsics.areEqual(this.variants, evalTask.variants) && Intrinsics.areEqual(this.channel, evalTask.channel) && Intrinsics.areEqual(this.partition, evalTask.partition) && Intrinsics.areEqual(this.acceptTakeoverOn, evalTask.acceptTakeoverOn);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.category.hashCode()) * 31) + this.requires.hashCode()) * 31) + this.expect.hashCode()) * 31) + this.checks.hashCode()) * 31) + (this.maxSteps == null ? 0 : this.maxSteps.hashCode())) * 31) + (this.timeoutSec == null ? 0 : this.timeoutSec.hashCode())) * 31) + (this.marker == null ? 0 : this.marker.hashCode())) * 31) + this.answers.hashCode()) * 31) + this.probesBefore.hashCode()) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + (this.split == null ? 0 : this.split.hashCode())) * 31) + (this.session == null ? 0 : this.session.hashCode())) * 31) + this.variants.hashCode()) * 31) + (this.channel == null ? 0 : this.channel.hashCode())) * 31) + (this.partition == null ? 0 : this.partition.hashCode())) * 31) + (this.acceptTakeoverOn != null ? this.acceptTakeoverOn.hashCode() : 0);
    }

    public String toString() {
        return "EvalTask(id=" + this.id + ", goal=" + this.goal + ", apps=" + this.apps + ", category=" + this.category + ", requires=" + this.requires + ", expect=" + this.expect + ", checks=" + this.checks + ", maxSteps=" + this.maxSteps + ", timeoutSec=" + this.timeoutSec + ", marker=" + this.marker + ", answers=" + this.answers + ", probesBefore=" + this.probesBefore + ", note=" + this.note + ", split=" + this.split + ", session=" + this.session + ", variants=" + this.variants + ", channel=" + this.channel + ", partition=" + this.partition + ", acceptTakeoverOn=" + this.acceptTakeoverOn + ")";
    }

    /* JADX INFO: compiled from: EvalTask.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/eval/EvalTask$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/eval/EvalTask;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EvalTask> serializer() {
            return EvalTask$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EvalTask(int seen0, String id, String goal, List apps, EvalCategory category, List requires, Expect expect, List checks, Integer maxSteps, Integer timeoutSec, String marker, Map answers, Map probesBefore, String note, String split, String session, List variants, String channel, String partition, List acceptTakeoverOn, SerializationConstructorMarker serializationConstructorMarker) {
        if (111 != (seen0 & 111)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 111, EvalTask$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.goal = goal;
        this.apps = apps;
        this.category = category;
        if ((seen0 & 16) == 0) {
            this.requires = CollectionsKt.emptyList();
        } else {
            this.requires = requires;
        }
        this.expect = expect;
        this.checks = checks;
        if ((seen0 & 128) == 0) {
            this.maxSteps = null;
        } else {
            this.maxSteps = maxSteps;
        }
        if ((seen0 & 256) == 0) {
            this.timeoutSec = null;
        } else {
            this.timeoutSec = timeoutSec;
        }
        if ((seen0 & 512) == 0) {
            this.marker = null;
        } else {
            this.marker = marker;
        }
        if ((seen0 & 1024) == 0) {
            this.answers = MapsKt.emptyMap();
        } else {
            this.answers = answers;
        }
        if ((seen0 & 2048) == 0) {
            this.probesBefore = MapsKt.emptyMap();
        } else {
            this.probesBefore = probesBefore;
        }
        if ((seen0 & 4096) == 0) {
            this.note = null;
        } else {
            this.note = note;
        }
        if ((seen0 & 8192) == 0) {
            this.split = null;
        } else {
            this.split = split;
        }
        if ((seen0 & 16384) == 0) {
            this.session = null;
        } else {
            this.session = session;
        }
        if ((seen0 & 32768) == 0) {
            this.variants = CollectionsKt.emptyList();
        } else {
            this.variants = variants;
        }
        if ((seen0 & 65536) == 0) {
            this.channel = null;
        } else {
            this.channel = channel;
        }
        if ((seen0 & 131072) == 0) {
            this.partition = null;
        } else {
            this.partition = partition;
        }
        if ((seen0 & 262144) == 0) {
            this.acceptTakeoverOn = null;
        } else {
            this.acceptTakeoverOn = acceptTakeoverOn;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(EvalTask self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.goal);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.apps);
        output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.category);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.requires, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.requires);
        }
        output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.expect);
        output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.checks);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.maxSteps != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.maxSteps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.timeoutSec != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.timeoutSec);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.marker != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.marker);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.answers, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 10, kSerializerArr[10], self.answers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.probesBefore, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 11, kSerializerArr[11], self.probesBefore);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.note != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.note);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.split != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.split);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.session != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.session);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.variants, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 15, kSerializerArr[15], self.variants);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.channel != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.channel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.partition != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.partition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.acceptTakeoverOn != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, kSerializerArr[18], self.acceptTakeoverOn);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EvalTask(String id, String goal, List<String> apps, EvalCategory category, List<String> requires, Expect expect, List<? extends Check> checks, Integer maxSteps, Integer timeoutSec, String marker, Map<String, String> answers, Map<String, String> probesBefore, String note, String split, String session, List<Variant> variants, String channel, String partition, List<String> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(requires, "requires");
        Intrinsics.checkNotNullParameter(expect, "expect");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(probesBefore, "probesBefore");
        Intrinsics.checkNotNullParameter(variants, "variants");
        this.id = id;
        this.goal = goal;
        this.apps = apps;
        this.category = category;
        this.requires = requires;
        this.expect = expect;
        this.checks = checks;
        this.maxSteps = maxSteps;
        this.timeoutSec = timeoutSec;
        this.marker = marker;
        this.answers = answers;
        this.probesBefore = probesBefore;
        this.note = note;
        this.split = split;
        this.session = session;
        this.variants = variants;
        this.channel = channel;
        this.partition = partition;
        this.acceptTakeoverOn = list;
    }

    public /* synthetic */ EvalTask(String str, String str2, List list, EvalCategory evalCategory, List list2, Expect expect, List list3, Integer num, Integer num2, String str3, Map map, Map map2, String str4, String str5, String str6, List list4, String str7, String str8, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, evalCategory, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, expect, list3, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? MapsKt.emptyMap() : map, (i & 2048) != 0 ? MapsKt.emptyMap() : map2, (i & 4096) != 0 ? null : str4, (i & 8192) != 0 ? null : str5, (i & 16384) != 0 ? null : str6, (32768 & i) != 0 ? CollectionsKt.emptyList() : list4, (65536 & i) != 0 ? null : str7, (131072 & i) != 0 ? null : str8, (i & 262144) != 0 ? null : list5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final List<String> getApps() {
        return this.apps;
    }

    public final EvalCategory getCategory() {
        return this.category;
    }

    public final List<String> getRequires() {
        return this.requires;
    }

    public final Expect getExpect() {
        return this.expect;
    }

    public final List<Check> getChecks() {
        return this.checks;
    }

    public final Integer getMaxSteps() {
        return this.maxSteps;
    }

    public final Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public final String getMarker() {
        return this.marker;
    }

    public final Map<String, String> getAnswers() {
        return this.answers;
    }

    public final Map<String, String> getProbesBefore() {
        return this.probesBefore;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getSplit() {
        return this.split;
    }

    public final String getSession() {
        return this.session;
    }

    public final List<Variant> getVariants() {
        return this.variants;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getPartition() {
        return this.partition;
    }

    public final List<String> getAcceptTakeoverOn() {
        return this.acceptTakeoverOn;
    }
}
