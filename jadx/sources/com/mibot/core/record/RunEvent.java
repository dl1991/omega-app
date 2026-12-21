package com.mibot.core.record;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.agent.HistoryPruner;
import com.mibot.core.agent.ModelCaller;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Place$$serializer;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.observation.Trust;
import com.mibot.core.replay.Anchors;
import com.mibot.core.replay.Anchors$$serializer;
import com.mibot.core.replay.Selector;
import com.mibot.core.replay.Selector$$serializer;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.verify.AnswerSource;
import com.mibot.core.verify.AnswerSource$$serializer;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: RunEvent.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \"2\u00020\u0001:\u001d\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u001b#$%&'()*+,-./0123456789:;<=¨\u0006>"}, d2 = {"Lcom/mibot/core/record/RunEvent;", "", "atMs", "", "getAtMs", "()J", "TaskStarted", "PromptVersion", "Progress", "Criteria", "ModelReply", "ToolResult", "Replay", "Batch", "ActionTarget", "Media", "Observed", "Activity", "State", "Confirmation", "Approval", "Takeover", "Barrier", "AnswerCheck", "Unconfirmed", "Sources", "Verifier", "MemoryUsed", "MemorySaved", "SkillUsed", "Compressed", "TaskEnded", "ModelCalls", "OutcomeJudged", "Companion", "Lcom/mibot/core/record/RunEvent$ActionTarget;", "Lcom/mibot/core/record/RunEvent$Activity;", "Lcom/mibot/core/record/RunEvent$AnswerCheck;", "Lcom/mibot/core/record/RunEvent$Approval;", "Lcom/mibot/core/record/RunEvent$Barrier;", "Lcom/mibot/core/record/RunEvent$Batch;", "Lcom/mibot/core/record/RunEvent$Compressed;", "Lcom/mibot/core/record/RunEvent$Confirmation;", "Lcom/mibot/core/record/RunEvent$Criteria;", "Lcom/mibot/core/record/RunEvent$Media;", "Lcom/mibot/core/record/RunEvent$MemorySaved;", "Lcom/mibot/core/record/RunEvent$MemoryUsed;", "Lcom/mibot/core/record/RunEvent$ModelCalls;", "Lcom/mibot/core/record/RunEvent$ModelReply;", "Lcom/mibot/core/record/RunEvent$Observed;", "Lcom/mibot/core/record/RunEvent$OutcomeJudged;", "Lcom/mibot/core/record/RunEvent$PromptVersion;", "Lcom/mibot/core/record/RunEvent$Replay;", "Lcom/mibot/core/record/RunEvent$SkillUsed;", "Lcom/mibot/core/record/RunEvent$Sources;", "Lcom/mibot/core/record/RunEvent$State;", "Lcom/mibot/core/record/RunEvent$Takeover;", "Lcom/mibot/core/record/RunEvent$TaskEnded;", "Lcom/mibot/core/record/RunEvent$TaskStarted;", "Lcom/mibot/core/record/RunEvent$ToolResult;", "Lcom/mibot/core/record/RunEvent$Unconfirmed;", "Lcom/mibot/core/record/RunEvent$Verifier;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public interface RunEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_FIELD = 2000;
    public static final int MAX_RESULT = 100000;

    long getAtMs();

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017JD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u00060"}, d2 = {"Lcom/mibot/core/record/RunEvent$TaskStarted;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "goal", "", "model", HttpHeaders.ReferrerPolicyValues.ORIGIN, "stepLimit", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getGoal", "()Ljava/lang/String;", "getModel", "getOrigin", "getStepLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/mibot/core/record/RunEvent$TaskStarted;", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("task_started")
    public static final /* data */ class TaskStarted implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String goal;
        private final String model;
        private final String origin;
        private final Integer stepLimit;

        public static /* synthetic */ TaskStarted copy$default(TaskStarted taskStarted, long j, String str, String str2, String str3, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = taskStarted.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = taskStarted.goal;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = taskStarted.model;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = taskStarted.origin;
            }
            String str6 = str3;
            if ((i & 16) != 0) {
                num = taskStarted.stepLimit;
            }
            return taskStarted.copy(j2, str4, str5, str6, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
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
        public final String getOrigin() {
            return this.origin;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getStepLimit() {
            return this.stepLimit;
        }

        public final TaskStarted copy(long atMs, String goal, String model, String origin, Integer stepLimit) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(model, "model");
            return new TaskStarted(atMs, goal, model, origin, stepLimit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskStarted)) {
                return false;
            }
            TaskStarted taskStarted = (TaskStarted) other;
            return this.atMs == taskStarted.atMs && Intrinsics.areEqual(this.goal, taskStarted.goal) && Intrinsics.areEqual(this.model, taskStarted.model) && Intrinsics.areEqual(this.origin, taskStarted.origin) && Intrinsics.areEqual(this.stepLimit, taskStarted.stepLimit);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.atMs) * 31) + this.goal.hashCode()) * 31) + this.model.hashCode()) * 31) + (this.origin == null ? 0 : this.origin.hashCode())) * 31) + (this.stepLimit != null ? this.stepLimit.hashCode() : 0);
        }

        public String toString() {
            return "TaskStarted(atMs=" + this.atMs + ", goal=" + this.goal + ", model=" + this.model + ", origin=" + this.origin + ", stepLimit=" + this.stepLimit + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$TaskStarted$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$TaskStarted;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<TaskStarted> serializer() {
                return RunEvent$TaskStarted$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TaskStarted(int seen0, long atMs, String goal, String model, String origin, Integer stepLimit, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$TaskStarted$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.goal = goal;
            this.model = model;
            if ((seen0 & 8) == 0) {
                this.origin = null;
            } else {
                this.origin = origin;
            }
            if ((seen0 & 16) == 0) {
                this.stepLimit = null;
            } else {
                this.stepLimit = stepLimit;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(TaskStarted self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.goal);
            output.encodeStringElement(serialDesc, 2, self.model);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.origin != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.origin);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.stepLimit != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.stepLimit);
            }
        }

        public TaskStarted(long atMs, String goal, String model, String origin, Integer stepLimit) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(model, "model");
            this.atMs = atMs;
            this.goal = goal;
            this.model = model;
            this.origin = origin;
            this.stepLimit = stepLimit;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ TaskStarted(long j, String str, String str2, String str3, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str4;
            Integer num2;
            if ((i & 8) == 0) {
                str4 = str3;
            } else {
                str4 = null;
            }
            if ((i & 16) == 0) {
                num2 = num;
            } else {
                num2 = null;
            }
            this(j, str, str2, str4, num2);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getGoal() {
            return this.goal;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getOrigin() {
            return this.origin;
        }

        public final Integer getStepLimit() {
            return this.stepLimit;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/mibot/core/record/RunEvent$PromptVersion;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "hash", "", "<init>", "(JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getHash", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("prompt_version")
    public static final /* data */ class PromptVersion implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String hash;

        public static /* synthetic */ PromptVersion copy$default(PromptVersion promptVersion, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = promptVersion.atMs;
            }
            if ((i & 2) != 0) {
                str = promptVersion.hash;
            }
            return promptVersion.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHash() {
            return this.hash;
        }

        public final PromptVersion copy(long atMs, String hash) {
            Intrinsics.checkNotNullParameter(hash, "hash");
            return new PromptVersion(atMs, hash);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromptVersion)) {
                return false;
            }
            PromptVersion promptVersion = (PromptVersion) other;
            return this.atMs == promptVersion.atMs && Intrinsics.areEqual(this.hash, promptVersion.hash);
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + this.hash.hashCode();
        }

        public String toString() {
            return "PromptVersion(atMs=" + this.atMs + ", hash=" + this.hash + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$PromptVersion$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$PromptVersion;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<PromptVersion> serializer() {
                return RunEvent$PromptVersion$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PromptVersion(int seen0, long atMs, String hash, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$PromptVersion$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.hash = hash;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(PromptVersion self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.hash);
        }

        public PromptVersion(long atMs, String hash) {
            Intrinsics.checkNotNullParameter(hash, "hash");
            this.atMs = atMs;
            this.hash = hash;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getHash() {
            return this.hash;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006*"}, d2 = {"Lcom/mibot/core/record/RunEvent$Progress;", "", HintConstants.AUTOFILL_HINT_NAME, "", "done", "", "total", "boundary", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDone", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getBoundary", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mibot/core/record/RunEvent$Progress;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Progress {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String boundary;
        private final Integer done;
        private final String name;
        private final Integer total;

        public static /* synthetic */ Progress copy$default(Progress progress, String str, Integer num, Integer num2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = progress.name;
            }
            if ((i & 2) != 0) {
                num = progress.done;
            }
            if ((i & 4) != 0) {
                num2 = progress.total;
            }
            if ((i & 8) != 0) {
                str2 = progress.boundary;
            }
            return progress.copy(str, num, num2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBoundary() {
            return this.boundary;
        }

        public final Progress copy(String name, Integer done, Integer total, String boundary) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Progress(name, done, total, boundary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return Intrinsics.areEqual(this.name, progress.name) && Intrinsics.areEqual(this.done, progress.done) && Intrinsics.areEqual(this.total, progress.total) && Intrinsics.areEqual(this.boundary, progress.boundary);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + (this.done == null ? 0 : this.done.hashCode())) * 31) + (this.total == null ? 0 : this.total.hashCode())) * 31) + (this.boundary != null ? this.boundary.hashCode() : 0);
        }

        public String toString() {
            return "Progress(name=" + this.name + ", done=" + this.done + ", total=" + this.total + ", boundary=" + this.boundary + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Progress$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Progress;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Progress> serializer() {
                return RunEvent$Progress$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Progress(int seen0, String name, Integer done, Integer total, String boundary, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (seen0 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 1, RunEvent$Progress$$serializer.INSTANCE.getDescriptor());
            }
            this.name = name;
            if ((seen0 & 2) == 0) {
                this.done = null;
            } else {
                this.done = done;
            }
            if ((seen0 & 4) == 0) {
                this.total = null;
            } else {
                this.total = total;
            }
            if ((seen0 & 8) == 0) {
                this.boundary = null;
            } else {
                this.boundary = boundary;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Progress self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.name);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.done != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.done);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.total != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.total);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.boundary != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.boundary);
            }
        }

        public Progress(String name, Integer done, Integer total, String boundary) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.done = done;
            this.total = total;
            this.boundary = boundary;
        }

        public /* synthetic */ Progress(String str, Integer num, Integer num2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : str2);
        }

        public final String getBoundary() {
            return this.boundary;
        }

        public final Integer getDone() {
            return this.done;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fBg\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J]\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0011HÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001d¨\u00068"}, d2 = {"Lcom/mibot/core/record/RunEvent$Criteria;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "criteria", "", "", "ambiguities", "kind", "fallback", "", NotificationCompat.CATEGORY_PROGRESS, "Lcom/mibot/core/record/RunEvent$Progress;", "complete", "<init>", "(JLjava/util/List;Ljava/util/List;Ljava/lang/String;ZLcom/mibot/core/record/RunEvent$Progress;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/util/List;Ljava/util/List;Ljava/lang/String;ZLcom/mibot/core/record/RunEvent$Progress;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getCriteria", "()Ljava/util/List;", "getAmbiguities", "getKind", "()Ljava/lang/String;", "getFallback", "()Z", "getProgress", "()Lcom/mibot/core/record/RunEvent$Progress;", "getComplete", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("criteria")
    public static final /* data */ class Criteria implements RunEvent {
        private final List<String> ambiguities;
        private final long atMs;
        private final boolean complete;
        private final List<String> criteria;
        private final boolean fallback;
        private final String kind;
        private final Progress progress;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null};

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        public final List<String> component2() {
            return this.criteria;
        }

        public final List<String> component3() {
            return this.ambiguities;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFallback() {
            return this.fallback;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Progress getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getComplete() {
            return this.complete;
        }

        public final Criteria copy(long atMs, List<String> criteria, List<String> ambiguities, String kind, boolean fallback, Progress progress, boolean complete) {
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(ambiguities, "ambiguities");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Criteria(atMs, criteria, ambiguities, kind, fallback, progress, complete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Criteria)) {
                return false;
            }
            Criteria criteria = (Criteria) other;
            return this.atMs == criteria.atMs && Intrinsics.areEqual(this.criteria, criteria.criteria) && Intrinsics.areEqual(this.ambiguities, criteria.ambiguities) && Intrinsics.areEqual(this.kind, criteria.kind) && this.fallback == criteria.fallback && Intrinsics.areEqual(this.progress, criteria.progress) && this.complete == criteria.complete;
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.atMs) * 31) + this.criteria.hashCode()) * 31) + this.ambiguities.hashCode()) * 31) + this.kind.hashCode()) * 31) + Boolean.hashCode(this.fallback)) * 31) + (this.progress == null ? 0 : this.progress.hashCode())) * 31) + Boolean.hashCode(this.complete);
        }

        public String toString() {
            return "Criteria(atMs=" + this.atMs + ", criteria=" + this.criteria + ", ambiguities=" + this.ambiguities + ", kind=" + this.kind + ", fallback=" + this.fallback + ", progress=" + this.progress + ", complete=" + this.complete + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Criteria$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Criteria;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Criteria> serializer() {
                return RunEvent$Criteria$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Criteria(int seen0, long atMs, List criteria, List ambiguities, String kind, boolean fallback, Progress progress, boolean complete, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$Criteria$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.criteria = criteria;
            this.ambiguities = ambiguities;
            if ((seen0 & 8) == 0) {
                this.kind = "";
            } else {
                this.kind = kind;
            }
            if ((seen0 & 16) == 0) {
                this.fallback = false;
            } else {
                this.fallback = fallback;
            }
            if ((seen0 & 32) == 0) {
                this.progress = null;
            } else {
                this.progress = progress;
            }
            if ((seen0 & 64) == 0) {
                this.complete = false;
            } else {
                this.complete = complete;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Criteria self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.criteria);
            output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.ambiguities);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.kind, "")) {
                output.encodeStringElement(serialDesc, 3, self.kind);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.fallback) {
                output.encodeBooleanElement(serialDesc, 4, self.fallback);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.progress != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, RunEvent$Progress$$serializer.INSTANCE, self.progress);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.complete) {
                output.encodeBooleanElement(serialDesc, 6, self.complete);
            }
        }

        public Criteria(long atMs, List<String> criteria, List<String> ambiguities, String kind, boolean fallback, Progress progress, boolean complete) {
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(ambiguities, "ambiguities");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.atMs = atMs;
            this.criteria = criteria;
            this.ambiguities = ambiguities;
            this.kind = kind;
            this.fallback = fallback;
            this.progress = progress;
            this.complete = complete;
        }

        public /* synthetic */ Criteria(long j, List list, List list2, String str, boolean z, Progress progress, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, list, list2, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : progress, (i & 64) != 0 ? false : z2);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final List<String> getCriteria() {
            return this.criteria;
        }

        public final List<String> getAmbiguities() {
            return this.ambiguities;
        }

        public final String getKind() {
            return this.kind;
        }

        public final boolean getFallback() {
            return this.fallback;
        }

        public final Progress getProgress() {
            return this.progress;
        }

        public final boolean getComplete() {
            return this.complete;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002LMB\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013B\u0095\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010*J \u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020-2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020\u0005HÖ\u0001J\t\u0010C\u001a\u00020\u0007HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006N"}, d2 = {"Lcom/mibot/core/record/RunEvent$ModelReply;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "text", "", "tool", "argsJson", "inputTokens", "outputTokens", "cachedTokens", "latencyMs", "model", InterfacesKt.DESCRIBED_ROLE, "retryWaitMs", "repliedAtMs", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getText", "()Ljava/lang/String;", "getTool", "getArgsJson", "getInputTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOutputTokens", "getCachedTokens", "getLatencyMs", "getModel", "getRole", "getRetryWaitMs", "getRepliedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "acted", "", "getActed", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;)Lcom/mibot/core/record/RunEvent$ModelReply;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("model_reply")
    public static final /* data */ class ModelReply implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String argsJson;
        private final long atMs;
        private final Integer cachedTokens;
        private final Integer inputTokens;
        private final long latencyMs;
        private final String model;
        private final Integer outputTokens;
        private final Long repliedAtMs;
        private final long retryWaitMs;
        private final String role;
        private final int step;
        private final String text;
        private final String tool;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final long getRetryWaitMs() {
            return this.retryWaitMs;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Long getRepliedAtMs() {
            return this.repliedAtMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getInputTokens() {
            return this.inputTokens;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getOutputTokens() {
            return this.outputTokens;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getCachedTokens() {
            return this.cachedTokens;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final ModelReply copy(long atMs, int step, String text, String tool, String argsJson, Integer inputTokens, Integer outputTokens, Integer cachedTokens, long latencyMs, String model, String role, long retryWaitMs, Long repliedAtMs) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new ModelReply(atMs, step, text, tool, argsJson, inputTokens, outputTokens, cachedTokens, latencyMs, model, role, retryWaitMs, repliedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelReply)) {
                return false;
            }
            ModelReply modelReply = (ModelReply) other;
            return this.atMs == modelReply.atMs && this.step == modelReply.step && Intrinsics.areEqual(this.text, modelReply.text) && Intrinsics.areEqual(this.tool, modelReply.tool) && Intrinsics.areEqual(this.argsJson, modelReply.argsJson) && Intrinsics.areEqual(this.inputTokens, modelReply.inputTokens) && Intrinsics.areEqual(this.outputTokens, modelReply.outputTokens) && Intrinsics.areEqual(this.cachedTokens, modelReply.cachedTokens) && this.latencyMs == modelReply.latencyMs && Intrinsics.areEqual(this.model, modelReply.model) && Intrinsics.areEqual(this.role, modelReply.role) && this.retryWaitMs == modelReply.retryWaitMs && Intrinsics.areEqual(this.repliedAtMs, modelReply.repliedAtMs);
        }

        public int hashCode() {
            return (((((((((((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.text.hashCode()) * 31) + (this.tool == null ? 0 : this.tool.hashCode())) * 31) + (this.argsJson == null ? 0 : this.argsJson.hashCode())) * 31) + (this.inputTokens == null ? 0 : this.inputTokens.hashCode())) * 31) + (this.outputTokens == null ? 0 : this.outputTokens.hashCode())) * 31) + (this.cachedTokens == null ? 0 : this.cachedTokens.hashCode())) * 31) + Long.hashCode(this.latencyMs)) * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + (this.role == null ? 0 : this.role.hashCode())) * 31) + Long.hashCode(this.retryWaitMs)) * 31) + (this.repliedAtMs != null ? this.repliedAtMs.hashCode() : 0);
        }

        public String toString() {
            return "ModelReply(atMs=" + this.atMs + ", step=" + this.step + ", text=" + this.text + ", tool=" + this.tool + ", argsJson=" + this.argsJson + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", latencyMs=" + this.latencyMs + ", model=" + this.model + ", role=" + this.role + ", retryWaitMs=" + this.retryWaitMs + ", repliedAtMs=" + this.repliedAtMs + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$ModelReply$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$ModelReply;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ModelReply> serializer() {
                return RunEvent$ModelReply$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ModelReply(int seen0, long atMs, int step, String text, String tool, String argsJson, Integer inputTokens, Integer outputTokens, Integer cachedTokens, long latencyMs, String model, String role, long retryWaitMs, Long repliedAtMs, SerializationConstructorMarker serializationConstructorMarker) {
            if (255 != (seen0 & 255)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 255, RunEvent$ModelReply$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.text = text;
            this.tool = tool;
            this.argsJson = argsJson;
            this.inputTokens = inputTokens;
            this.outputTokens = outputTokens;
            this.cachedTokens = cachedTokens;
            if ((seen0 & 256) == 0) {
                this.latencyMs = 0L;
            } else {
                this.latencyMs = latencyMs;
            }
            if ((seen0 & 512) == 0) {
                this.model = null;
            } else {
                this.model = model;
            }
            if ((seen0 & 1024) == 0) {
                this.role = null;
            } else {
                this.role = role;
            }
            if ((seen0 & 2048) == 0) {
                this.retryWaitMs = 0L;
            } else {
                this.retryWaitMs = retryWaitMs;
            }
            if ((seen0 & 4096) == 0) {
                this.repliedAtMs = null;
            } else {
                this.repliedAtMs = repliedAtMs;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(ModelReply self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.text);
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.tool);
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.argsJson);
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.inputTokens);
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.outputTokens);
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.cachedTokens);
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.latencyMs != 0) {
                output.encodeLongElement(serialDesc, 8, self.latencyMs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.model != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.model);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.role != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.role);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.retryWaitMs != 0) {
                output.encodeLongElement(serialDesc, 11, self.retryWaitMs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || self.repliedAtMs != null) {
                output.encodeNullableSerializableElement(serialDesc, 12, LongSerializer.INSTANCE, self.repliedAtMs);
            }
        }

        public ModelReply(long atMs, int step, String text, String tool, String argsJson, Integer inputTokens, Integer outputTokens, Integer cachedTokens, long latencyMs, String model, String role, long retryWaitMs, Long repliedAtMs) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.atMs = atMs;
            this.step = step;
            this.text = text;
            this.tool = tool;
            this.argsJson = argsJson;
            this.inputTokens = inputTokens;
            this.outputTokens = outputTokens;
            this.cachedTokens = cachedTokens;
            this.latencyMs = latencyMs;
            this.model = model;
            this.role = role;
            this.retryWaitMs = retryWaitMs;
            this.repliedAtMs = repliedAtMs;
        }

        public /* synthetic */ ModelReply(long j, int i, String str, String str2, String str3, Integer num, Integer num2, Integer num3, long j2, String str4, String str5, long j3, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, str2, str3, num, num2, num3, (i2 & 256) != 0 ? 0L : j2, (i2 & 512) != 0 ? null : str4, (i2 & 1024) != 0 ? null : str5, (i2 & 2048) != 0 ? 0L : j3, (i2 & 4096) != 0 ? null : l);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final Integer getInputTokens() {
            return this.inputTokens;
        }

        public final Integer getOutputTokens() {
            return this.outputTokens;
        }

        public final Integer getCachedTokens() {
            return this.cachedTokens;
        }

        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getRole() {
            return this.role;
        }

        public final long getRetryWaitMs() {
            return this.retryWaitMs;
        }

        public final Long getRepliedAtMs() {
            return this.repliedAtMs;
        }

        public final boolean getActed() {
            return !Intrinsics.areEqual(this.role, ModelCaller.ROLE_LIGHT_REJECTED);
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABe\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011Bw\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010!J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jx\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u0005HÖ\u0001J\t\u00107\u001a\u00020\u0007HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001b¨\u0006B"}, d2 = {"Lcom/mibot/core/record/RunEvent$ToolResult;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "tool", "", "resultJson", "changed", "", "screenshotId", "durationMs", "waitMs", "source", "callId", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;JJLjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;JJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getTool", "()Ljava/lang/String;", "getResultJson", "getChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getScreenshotId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDurationMs", "getWaitMs", "getSource", "getCallId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;JJLjava/lang/String;Ljava/lang/String;)Lcom/mibot/core/record/RunEvent$ToolResult;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("tool_result")
    public static final /* data */ class ToolResult implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String callId;
        private final Boolean changed;
        private final long durationMs;
        private final String resultJson;
        private final Integer screenshotId;
        private final String source;
        private final int step;
        private final String tool;
        private final long waitMs;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getResultJson() {
            return this.resultJson;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getChanged() {
            return this.changed;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getScreenshotId() {
            return this.screenshotId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getWaitMs() {
            return this.waitMs;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final ToolResult copy(long atMs, int step, String tool, String resultJson, Boolean changed, Integer screenshotId, long durationMs, long waitMs, String source, String callId) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(resultJson, "resultJson");
            Intrinsics.checkNotNullParameter(source, "source");
            return new ToolResult(atMs, step, tool, resultJson, changed, screenshotId, durationMs, waitMs, source, callId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolResult)) {
                return false;
            }
            ToolResult toolResult = (ToolResult) other;
            return this.atMs == toolResult.atMs && this.step == toolResult.step && Intrinsics.areEqual(this.tool, toolResult.tool) && Intrinsics.areEqual(this.resultJson, toolResult.resultJson) && Intrinsics.areEqual(this.changed, toolResult.changed) && Intrinsics.areEqual(this.screenshotId, toolResult.screenshotId) && this.durationMs == toolResult.durationMs && this.waitMs == toolResult.waitMs && Intrinsics.areEqual(this.source, toolResult.source) && Intrinsics.areEqual(this.callId, toolResult.callId);
        }

        public int hashCode() {
            return (((((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.tool.hashCode()) * 31) + this.resultJson.hashCode()) * 31) + (this.changed == null ? 0 : this.changed.hashCode())) * 31) + (this.screenshotId == null ? 0 : this.screenshotId.hashCode())) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.waitMs)) * 31) + this.source.hashCode()) * 31) + (this.callId != null ? this.callId.hashCode() : 0);
        }

        public String toString() {
            return "ToolResult(atMs=" + this.atMs + ", step=" + this.step + ", tool=" + this.tool + ", resultJson=" + this.resultJson + ", changed=" + this.changed + ", screenshotId=" + this.screenshotId + ", durationMs=" + this.durationMs + ", waitMs=" + this.waitMs + ", source=" + this.source + ", callId=" + this.callId + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$ToolResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$ToolResult;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ToolResult> serializer() {
                return RunEvent$ToolResult$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ToolResult(int seen0, long atMs, int step, String tool, String resultJson, Boolean changed, Integer screenshotId, long durationMs, long waitMs, String source, String callId, SerializationConstructorMarker serializationConstructorMarker) {
            if (63 != (seen0 & 63)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 63, RunEvent$ToolResult$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.tool = tool;
            this.resultJson = resultJson;
            this.changed = changed;
            this.screenshotId = screenshotId;
            if ((seen0 & 64) == 0) {
                this.durationMs = 0L;
            } else {
                this.durationMs = durationMs;
            }
            if ((seen0 & 128) == 0) {
                this.waitMs = 0L;
            } else {
                this.waitMs = waitMs;
            }
            if ((seen0 & 256) == 0) {
                this.source = "model";
            } else {
                this.source = source;
            }
            if ((seen0 & 512) == 0) {
                this.callId = null;
            } else {
                this.callId = callId;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(ToolResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.tool);
            output.encodeStringElement(serialDesc, 3, self.resultJson);
            output.encodeNullableSerializableElement(serialDesc, 4, BooleanSerializer.INSTANCE, self.changed);
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.screenshotId);
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.durationMs != 0) {
                output.encodeLongElement(serialDesc, 6, self.durationMs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.waitMs != 0) {
                output.encodeLongElement(serialDesc, 7, self.waitMs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.source, "model")) {
                output.encodeStringElement(serialDesc, 8, self.source);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.callId != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.callId);
            }
        }

        public ToolResult(long atMs, int step, String tool, String resultJson, Boolean changed, Integer screenshotId, long durationMs, long waitMs, String source, String callId) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(resultJson, "resultJson");
            Intrinsics.checkNotNullParameter(source, "source");
            this.atMs = atMs;
            this.step = step;
            this.tool = tool;
            this.resultJson = resultJson;
            this.changed = changed;
            this.screenshotId = screenshotId;
            this.durationMs = durationMs;
            this.waitMs = waitMs;
            this.source = source;
            this.callId = callId;
        }

        public /* synthetic */ ToolResult(long j, int i, String str, String str2, Boolean bool, Integer num, long j2, long j3, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, str2, bool, num, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) != 0 ? 0L : j3, (i2 & 256) != 0 ? "model" : str3, (i2 & 512) != 0 ? null : str4);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getResultJson() {
            return this.resultJson;
        }

        public final Boolean getChanged() {
            return this.changed;
        }

        public final Integer getScreenshotId() {
            return this.screenshotId;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getCallId() {
            return this.callId;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u00062"}, d2 = {"Lcom/mibot/core/record/RunEvent$Replay;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "routeId", "", "step", "", "total", "matched", "", "detail", "<init>", "(JLjava/lang/String;IIZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;IIZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getRouteId", "()Ljava/lang/String;", "getStep", "()I", "getTotal", "getMatched", "()Z", "getDetail", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("replay")
    public static final /* data */ class Replay implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String detail;
        private final boolean matched;
        private final String routeId;
        private final int step;
        private final int total;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRouteId() {
            return this.routeId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getMatched() {
            return this.matched;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Replay copy(long atMs, String routeId, int step, int total, boolean matched, String detail) {
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Replay(atMs, routeId, step, total, matched, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Replay)) {
                return false;
            }
            Replay replay = (Replay) other;
            return this.atMs == replay.atMs && Intrinsics.areEqual(this.routeId, replay.routeId) && this.step == replay.step && this.total == replay.total && this.matched == replay.matched && Intrinsics.areEqual(this.detail, replay.detail);
        }

        public int hashCode() {
            return (((((((((Long.hashCode(this.atMs) * 31) + this.routeId.hashCode()) * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.total)) * 31) + Boolean.hashCode(this.matched)) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Replay(atMs=" + this.atMs + ", routeId=" + this.routeId + ", step=" + this.step + ", total=" + this.total + ", matched=" + this.matched + ", detail=" + this.detail + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Replay$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Replay;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Replay> serializer() {
                return RunEvent$Replay$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Replay(int seen0, long atMs, String routeId, int step, int total, boolean matched, String detail, SerializationConstructorMarker serializationConstructorMarker) {
            if (63 != (seen0 & 63)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 63, RunEvent$Replay$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.routeId = routeId;
            this.step = step;
            this.total = total;
            this.matched = matched;
            this.detail = detail;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Replay self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.routeId);
            output.encodeIntElement(serialDesc, 2, self.step);
            output.encodeIntElement(serialDesc, 3, self.total);
            output.encodeBooleanElement(serialDesc, 4, self.matched);
            output.encodeStringElement(serialDesc, 5, self.detail);
        }

        public Replay(long atMs, String routeId, int step, int total, boolean matched, String detail) {
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.atMs = atMs;
            this.routeId = routeId;
            this.step = step;
            this.total = total;
            this.matched = matched;
            this.detail = detail;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final boolean getMatched() {
            return this.matched;
        }

        public final String getRouteId() {
            return this.routeId;
        }

        public final int getStep() {
            return this.step;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/mibot/core/record/RunEvent$Batch;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "total", "stopped", "", HelperHandoff.KEY_REASON, "", "<init>", "(JIIZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIIZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getTotal", "getStopped", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("batch")
    public static final /* data */ class Batch implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String reason;
        private final int step;
        private final boolean stopped;
        private final int total;

        public static /* synthetic */ Batch copy$default(Batch batch, long j, int i, int i2, boolean z, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = batch.atMs;
            }
            long j2 = j;
            if ((i3 & 2) != 0) {
                i = batch.step;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                i2 = batch.total;
            }
            int i5 = i2;
            if ((i3 & 8) != 0) {
                z = batch.stopped;
            }
            boolean z2 = z;
            if ((i3 & 16) != 0) {
                str = batch.reason;
            }
            return batch.copy(j2, i4, i5, z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getStopped() {
            return this.stopped;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Batch copy(long atMs, int step, int total, boolean stopped, String reason) {
            return new Batch(atMs, step, total, stopped, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Batch)) {
                return false;
            }
            Batch batch = (Batch) other;
            return this.atMs == batch.atMs && this.step == batch.step && this.total == batch.total && this.stopped == batch.stopped && Intrinsics.areEqual(this.reason, batch.reason);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.total)) * 31) + Boolean.hashCode(this.stopped)) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
        }

        public String toString() {
            return "Batch(atMs=" + this.atMs + ", step=" + this.step + ", total=" + this.total + ", stopped=" + this.stopped + ", reason=" + this.reason + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Batch$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Batch;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Batch> serializer() {
                return RunEvent$Batch$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Batch(int seen0, long atMs, int step, int total, boolean stopped, String reason, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (seen0 & 31)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 31, RunEvent$Batch$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.total = total;
            this.stopped = stopped;
            this.reason = reason;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Batch self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeIntElement(serialDesc, 2, self.total);
            output.encodeBooleanElement(serialDesc, 3, self.stopped);
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.reason);
        }

        public Batch(long atMs, int step, int total, boolean stopped, String reason) {
            this.atMs = atMs;
            this.step = step;
            this.total = total;
            this.stopped = stopped;
            this.reason = reason;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int getStep() {
            return this.step;
        }

        public final boolean getStopped() {
            return this.stopped;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGBs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\u0085\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u000fHÆ\u0001J\u0013\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020\u0005HÖ\u0001J\t\u0010=\u001a\u00020\u0007HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'¨\u0006H"}, d2 = {"Lcom/mibot/core/record/RunEvent$ActionTarget;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "tool", "", "argsJson", "target", "Lcom/mibot/core/replay/Selector;", "before", "Lcom/mibot/core/replay/Anchors;", "after", "effective", "", "callId", "protected", "source", "incomplete", "<init>", "(JILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/replay/Selector;Lcom/mibot/core/replay/Anchors;Lcom/mibot/core/replay/Anchors;ZLjava/lang/String;ZLjava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/replay/Selector;Lcom/mibot/core/replay/Anchors;Lcom/mibot/core/replay/Anchors;ZLjava/lang/String;ZLjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getTool", "()Ljava/lang/String;", "getArgsJson", "getTarget", "()Lcom/mibot/core/replay/Selector;", "getBefore", "()Lcom/mibot/core/replay/Anchors;", "getAfter", "getEffective", "()Z", "getCallId", "getProtected", "getSource", "getIncomplete", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("action_target")
    public static final /* data */ class ActionTarget implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Anchors after;
        private final String argsJson;
        private final long atMs;
        private final Anchors before;
        private final String callId;
        private final boolean effective;
        private final boolean incomplete;
        private final boolean protected;
        private final String source;
        private final int step;
        private final Selector target;
        private final String tool;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getProtected() {
            return this.protected;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getIncomplete() {
            return this.incomplete;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Selector getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Anchors getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Anchors getAfter() {
            return this.after;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getEffective() {
            return this.effective;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        public final ActionTarget copy(long atMs, int step, String tool, String argsJson, Selector target, Anchors before, Anchors after, boolean effective, String callId, boolean z, String source, boolean incomplete) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(after, "after");
            Intrinsics.checkNotNullParameter(source, "source");
            return new ActionTarget(atMs, step, tool, argsJson, target, before, after, effective, callId, z, source, incomplete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTarget)) {
                return false;
            }
            ActionTarget actionTarget = (ActionTarget) other;
            return this.atMs == actionTarget.atMs && this.step == actionTarget.step && Intrinsics.areEqual(this.tool, actionTarget.tool) && Intrinsics.areEqual(this.argsJson, actionTarget.argsJson) && Intrinsics.areEqual(this.target, actionTarget.target) && Intrinsics.areEqual(this.before, actionTarget.before) && Intrinsics.areEqual(this.after, actionTarget.after) && this.effective == actionTarget.effective && Intrinsics.areEqual(this.callId, actionTarget.callId) && this.protected == actionTarget.protected && Intrinsics.areEqual(this.source, actionTarget.source) && this.incomplete == actionTarget.incomplete;
        }

        public int hashCode() {
            return (((((((((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.tool.hashCode()) * 31) + this.argsJson.hashCode()) * 31) + (this.target == null ? 0 : this.target.hashCode())) * 31) + this.before.hashCode()) * 31) + this.after.hashCode()) * 31) + Boolean.hashCode(this.effective)) * 31) + (this.callId != null ? this.callId.hashCode() : 0)) * 31) + Boolean.hashCode(this.protected)) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.incomplete);
        }

        public String toString() {
            return "ActionTarget(atMs=" + this.atMs + ", step=" + this.step + ", tool=" + this.tool + ", argsJson=" + this.argsJson + ", target=" + this.target + ", before=" + this.before + ", after=" + this.after + ", effective=" + this.effective + ", callId=" + this.callId + ", protected=" + this.protected + ", source=" + this.source + ", incomplete=" + this.incomplete + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$ActionTarget$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$ActionTarget;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ActionTarget> serializer() {
                return RunEvent$ActionTarget$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ActionTarget(int seen0, long atMs, int step, String tool, String argsJson, Selector target, Anchors before, Anchors after, boolean effective, String callId, boolean z, String source, boolean incomplete, SerializationConstructorMarker serializationConstructorMarker) {
            if (255 != (seen0 & 255)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 255, RunEvent$ActionTarget$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.tool = tool;
            this.argsJson = argsJson;
            this.target = target;
            this.before = before;
            this.after = after;
            this.effective = effective;
            if ((seen0 & 256) == 0) {
                this.callId = null;
            } else {
                this.callId = callId;
            }
            if ((seen0 & 512) == 0) {
                this.protected = false;
            } else {
                this.protected = z;
            }
            if ((seen0 & 1024) == 0) {
                this.source = "model";
            } else {
                this.source = source;
            }
            if ((seen0 & 2048) == 0) {
                this.incomplete = false;
            } else {
                this.incomplete = incomplete;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(ActionTarget self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.tool);
            output.encodeStringElement(serialDesc, 3, self.argsJson);
            output.encodeNullableSerializableElement(serialDesc, 4, Selector$$serializer.INSTANCE, self.target);
            output.encodeSerializableElement(serialDesc, 5, Anchors$$serializer.INSTANCE, self.before);
            output.encodeSerializableElement(serialDesc, 6, Anchors$$serializer.INSTANCE, self.after);
            output.encodeBooleanElement(serialDesc, 7, self.effective);
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.callId != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.callId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.protected) {
                output.encodeBooleanElement(serialDesc, 9, self.protected);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.source, "model")) {
                output.encodeStringElement(serialDesc, 10, self.source);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.incomplete) {
                output.encodeBooleanElement(serialDesc, 11, self.incomplete);
            }
        }

        public ActionTarget(long atMs, int step, String tool, String argsJson, Selector target, Anchors before, Anchors after, boolean effective, String callId, boolean z, String source, boolean incomplete) {
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(after, "after");
            Intrinsics.checkNotNullParameter(source, "source");
            this.atMs = atMs;
            this.step = step;
            this.tool = tool;
            this.argsJson = argsJson;
            this.target = target;
            this.before = before;
            this.after = after;
            this.effective = effective;
            this.callId = callId;
            this.protected = z;
            this.source = source;
            this.incomplete = incomplete;
        }

        public /* synthetic */ ActionTarget(long j, int i, String str, String str2, Selector selector, Anchors anchors, Anchors anchors2, boolean z, String str3, boolean z2, String str4, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, str2, selector, anchors, anchors2, z, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? "model" : str4, (i2 & 2048) != 0 ? false : z3);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final Selector getTarget() {
            return this.target;
        }

        public final Anchors getBefore() {
            return this.before;
        }

        public final Anchors getAfter() {
            return this.after;
        }

        public final boolean getEffective() {
            return this.effective;
        }

        public final String getCallId() {
            return this.callId;
        }

        public final boolean getProtected() {
            return this.protected;
        }

        public final String getSource() {
            return this.source;
        }

        public final boolean getIncomplete() {
            return this.incomplete;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/mibot/core/record/RunEvent$Media;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "mediaId", "", "step", "place", "", "<init>", "(JIILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getMediaId", "()I", "getStep", "getPlace", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName(SessionStorage.MEDIA_DIR)
    public static final /* data */ class Media implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final int mediaId;
        private final String place;
        private final int step;

        public static /* synthetic */ Media copy$default(Media media, long j, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = media.atMs;
            }
            long j2 = j;
            if ((i3 & 2) != 0) {
                i = media.mediaId;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                i2 = media.step;
            }
            int i5 = i2;
            if ((i3 & 8) != 0) {
                str = media.place;
            }
            return media.copy(j2, i4, i5, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMediaId() {
            return this.mediaId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPlace() {
            return this.place;
        }

        public final Media copy(long atMs, int mediaId, int step, String place) {
            return new Media(atMs, mediaId, step, place);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            Media media = (Media) other;
            return this.atMs == media.atMs && this.mediaId == media.mediaId && this.step == media.step && Intrinsics.areEqual(this.place, media.place);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.mediaId)) * 31) + Integer.hashCode(this.step)) * 31) + (this.place == null ? 0 : this.place.hashCode());
        }

        public String toString() {
            return "Media(atMs=" + this.atMs + ", mediaId=" + this.mediaId + ", step=" + this.step + ", place=" + this.place + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Media$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Media;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Media> serializer() {
                return RunEvent$Media$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Media(int seen0, long atMs, int mediaId, int step, String place, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (seen0 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 15, RunEvent$Media$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.mediaId = mediaId;
            this.step = step;
            this.place = place;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Media self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.mediaId);
            output.encodeIntElement(serialDesc, 2, self.step);
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.place);
        }

        public Media(long atMs, int mediaId, int step, String place) {
            this.atMs = atMs;
            this.mediaId = mediaId;
            this.step = step;
            this.place = place;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getMediaId() {
            return this.mediaId;
        }

        public final String getPlace() {
            return this.place;
        }

        public final int getStep() {
            return this.step;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002EFB\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0018J\u0006\u0010*\u001a\u00020+J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\u0087\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00108\u001a\u00020\u00122\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\t\u0010<\u001a\u00020\u0007HÖ\u0001J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001¢\u0006\u0002\bDR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006G"}, d2 = {"Lcom/mibot/core/record/RunEvent$Observed;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "text", "", "id", "kind", "source", "place", "Lcom/mibot/core/observation/Place;", ChatSearchUnits.TITLE, "inputs", "", "focused", "untrusted", "", "<init>", "(JILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/observation/Place;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/observation/Place;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getText", "()Ljava/lang/String;", "getId", "getKind", "getSource", "getPlace", "()Lcom/mibot/core/observation/Place;", "getTitle", "getInputs", "()Ljava/util/List;", "getFocused", "getUntrusted", "()Z", "observation", "Lcom/mibot/core/observation/Observation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("observed")
    public static final /* data */ class Observed implements RunEvent {
        private final long atMs;
        private final String focused;
        private final int id;
        private final List<String> inputs;
        private final String kind;
        private final Place place;
        private final String source;
        private final int step;
        private final String text;
        private final String title;
        private final boolean untrusted;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null};

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getFocused() {
            return this.focused;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getUntrusted() {
            return this.untrusted;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Place getPlace() {
            return this.place;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<String> component9() {
            return this.inputs;
        }

        public final Observed copy(long atMs, int step, String text, int id, String kind, String source, Place place, String title, List<String> inputs, String focused, boolean untrusted) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Observed(atMs, step, text, id, kind, source, place, title, inputs, focused, untrusted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Observed)) {
                return false;
            }
            Observed observed = (Observed) other;
            return this.atMs == observed.atMs && this.step == observed.step && Intrinsics.areEqual(this.text, observed.text) && this.id == observed.id && Intrinsics.areEqual(this.kind, observed.kind) && Intrinsics.areEqual(this.source, observed.source) && Intrinsics.areEqual(this.place, observed.place) && Intrinsics.areEqual(this.title, observed.title) && Intrinsics.areEqual(this.inputs, observed.inputs) && Intrinsics.areEqual(this.focused, observed.focused) && this.untrusted == observed.untrusted;
        }

        public int hashCode() {
            return (((((((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + this.kind.hashCode()) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.place == null ? 0 : this.place.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.inputs == null ? 0 : this.inputs.hashCode())) * 31) + (this.focused != null ? this.focused.hashCode() : 0)) * 31) + Boolean.hashCode(this.untrusted);
        }

        public String toString() {
            return "Observed(atMs=" + this.atMs + ", step=" + this.step + ", text=" + this.text + ", id=" + this.id + ", kind=" + this.kind + ", source=" + this.source + ", place=" + this.place + ", title=" + this.title + ", inputs=" + this.inputs + ", focused=" + this.focused + ", untrusted=" + this.untrusted + ")";
        }

        public /* synthetic */ Observed(int seen0, long atMs, int step, String text, int id, String kind, String source, Place place, String title, List inputs, String focused, boolean untrusted, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$Observed$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.text = text;
            if ((seen0 & 8) == 0) {
                this.id = 0;
            } else {
                this.id = id;
            }
            if ((seen0 & 16) == 0) {
                this.kind = ObsKind.Read.getWire();
            } else {
                this.kind = kind;
            }
            if ((seen0 & 32) == 0) {
                this.source = null;
            } else {
                this.source = source;
            }
            if ((seen0 & 64) == 0) {
                this.place = null;
            } else {
                this.place = place;
            }
            if ((seen0 & 128) == 0) {
                this.title = null;
            } else {
                this.title = title;
            }
            if ((seen0 & 256) == 0) {
                this.inputs = null;
            } else {
                this.inputs = inputs;
            }
            if ((seen0 & 512) == 0) {
                this.focused = null;
            } else {
                this.focused = focused;
            }
            if ((seen0 & 1024) == 0) {
                this.untrusted = false;
            } else {
                this.untrusted = untrusted;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Observed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.text);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.id != 0) {
                output.encodeIntElement(serialDesc, 3, self.id);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.kind, ObsKind.Read.getWire())) {
                output.encodeStringElement(serialDesc, 4, self.kind);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.source != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.source);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.place != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, Place$$serializer.INSTANCE, self.place);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.title != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.title);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.inputs != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, kSerializerArr[8], self.inputs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.focused != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.focused);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.untrusted) {
                output.encodeBooleanElement(serialDesc, 10, self.untrusted);
            }
        }

        public Observed(long atMs, int step, String text, int id, String kind, String source, Place place, String title, List<String> list, String focused, boolean untrusted) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.atMs = atMs;
            this.step = step;
            this.text = text;
            this.id = id;
            this.kind = kind;
            this.source = source;
            this.place = place;
            this.title = title;
            this.inputs = list;
            this.focused = focused;
            this.untrusted = untrusted;
        }

        public /* synthetic */ Observed(long j, int i, String str, int i2, String str2, String str3, Place place, String str4, List list, String str5, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ObsKind.Read.getWire() : str2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : place, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : list, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? false : z);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getId() {
            return this.id;
        }

        public final String getKind() {
            return this.kind;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getText() {
            return this.text;
        }

        public final Place getPlace() {
            return this.place;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getFocused() {
            return this.focused;
        }

        public final List<String> getInputs() {
            return this.inputs;
        }

        public final boolean getUntrusted() {
            return this.untrusted;
        }

        public final Observation observation() {
            ObsKind obsKindOfWire = ObsKind.INSTANCE.ofWire(this.kind);
            if (obsKindOfWire == null) {
                obsKindOfWire = ObsKind.Read;
            }
            ObsKind obsKind = obsKindOfWire;
            String str = this.text;
            String str2 = this.source;
            Place place = this.place;
            String str3 = this.title;
            Trust trust = this.untrusted ? Trust.Untrusted : Trust.Trusted;
            List<String> list = this.inputs;
            return new Observation(obsKind, str, str2, place, str3, null, trust, null, list != null ? new InputHints(list, this.focused) : null, this.step, getAtMs(), this.id, 160, null);
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/record/RunEvent$Observed$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/record/RunEvent$Observed;", "o", "Lcom/mibot/core/observation/Observation;", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Observed> serializer() {
                return RunEvent$Observed$$serializer.INSTANCE;
            }

            public final Observed of(Observation o) {
                Intrinsics.checkNotNullParameter(o, "o");
                long atMs = o.getAtMs();
                int step = o.getStep();
                String text = o.getText();
                int id = o.getId();
                String wire = o.getKind().getWire();
                String source = o.getSource();
                Place place = o.getPlace();
                String title = o.getTitle();
                InputHints inputs = o.getInputs();
                List<String> names = inputs != null ? inputs.getNames() : null;
                InputHints inputs2 = o.getInputs();
                return new Observed(atMs, step, text, id, wire, source, place, title, names, inputs2 != null ? inputs2.getFocused() : null, o.getTrust() == Trust.Untrusted);
            }
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEB\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u0091\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0018J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\u008f\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001J\u0013\u00107\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0005HÖ\u0001J\t\u0010;\u001a\u00020\u0007HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(¨\u0006F"}, d2 = {"Lcom/mibot/core/record/RunEvent$Activity;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "kind", "", "label", "target", "effect", HistoryPruner.OBS_IDS, "", "source", "callId", ChatSearchUnits.TITLE, "failed", "", "outward", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getKind", "()Ljava/lang/String;", "getLabel", "getTarget", "getEffect", "getObsIds", "()Ljava/util/List;", "getSource", "getCallId", "getTitle", "getFailed", "()Z", "getOutward", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName(MainScreenWatch.KEY_ACTIVITY)
    public static final /* data */ class Activity implements RunEvent {
        private final long atMs;
        private final String callId;
        private final String effect;
        private final boolean failed;
        private final String kind;
        private final String label;
        private final List<Integer> obsIds;
        private final boolean outward;
        private final String source;
        private final int step;
        private final String target;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), null, null, null, null, null};

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getFailed() {
            return this.failed;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getOutward() {
            return this.outward;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getEffect() {
            return this.effect;
        }

        public final List<Integer> component7() {
            return this.obsIds;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        public final Activity copy(long atMs, int step, String kind, String label, String target, String effect, List<Integer> obsIds, String source, String callId, String title, boolean failed, boolean outward) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(obsIds, "obsIds");
            Intrinsics.checkNotNullParameter(source, "source");
            return new Activity(atMs, step, kind, label, target, effect, obsIds, source, callId, title, failed, outward);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return this.atMs == activity.atMs && this.step == activity.step && Intrinsics.areEqual(this.kind, activity.kind) && Intrinsics.areEqual(this.label, activity.label) && Intrinsics.areEqual(this.target, activity.target) && Intrinsics.areEqual(this.effect, activity.effect) && Intrinsics.areEqual(this.obsIds, activity.obsIds) && Intrinsics.areEqual(this.source, activity.source) && Intrinsics.areEqual(this.callId, activity.callId) && Intrinsics.areEqual(this.title, activity.title) && this.failed == activity.failed && this.outward == activity.outward;
        }

        public int hashCode() {
            return (((((((((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.kind.hashCode()) * 31) + this.label.hashCode()) * 31) + (this.target == null ? 0 : this.target.hashCode())) * 31) + (this.effect == null ? 0 : this.effect.hashCode())) * 31) + this.obsIds.hashCode()) * 31) + this.source.hashCode()) * 31) + (this.callId == null ? 0 : this.callId.hashCode())) * 31) + (this.title != null ? this.title.hashCode() : 0)) * 31) + Boolean.hashCode(this.failed)) * 31) + Boolean.hashCode(this.outward);
        }

        public String toString() {
            return "Activity(atMs=" + this.atMs + ", step=" + this.step + ", kind=" + this.kind + ", label=" + this.label + ", target=" + this.target + ", effect=" + this.effect + ", obsIds=" + this.obsIds + ", source=" + this.source + ", callId=" + this.callId + ", title=" + this.title + ", failed=" + this.failed + ", outward=" + this.outward + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Activity$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Activity;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Activity> serializer() {
                return RunEvent$Activity$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Activity(int seen0, long atMs, int step, String kind, String label, String target, String effect, List obsIds, String source, String callId, String title, boolean failed, boolean outward, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (seen0 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 15, RunEvent$Activity$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.kind = kind;
            this.label = label;
            if ((seen0 & 16) == 0) {
                this.target = null;
            } else {
                this.target = target;
            }
            if ((seen0 & 32) == 0) {
                this.effect = null;
            } else {
                this.effect = effect;
            }
            if ((seen0 & 64) == 0) {
                this.obsIds = CollectionsKt.emptyList();
            } else {
                this.obsIds = obsIds;
            }
            if ((seen0 & 128) == 0) {
                this.source = "model";
            } else {
                this.source = source;
            }
            if ((seen0 & 256) == 0) {
                this.callId = null;
            } else {
                this.callId = callId;
            }
            if ((seen0 & 512) == 0) {
                this.title = null;
            } else {
                this.title = title;
            }
            if ((seen0 & 1024) == 0) {
                this.failed = false;
            } else {
                this.failed = failed;
            }
            if ((seen0 & 2048) == 0) {
                this.outward = false;
            } else {
                this.outward = outward;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Activity self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.kind);
            output.encodeStringElement(serialDesc, 3, self.label);
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.target != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.target);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.effect != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.effect);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.obsIds, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.obsIds);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.source, "model")) {
                output.encodeStringElement(serialDesc, 7, self.source);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.callId != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.callId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.title != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.title);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.failed) {
                output.encodeBooleanElement(serialDesc, 10, self.failed);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || self.outward) {
                output.encodeBooleanElement(serialDesc, 11, self.outward);
            }
        }

        public Activity(long atMs, int step, String kind, String label, String target, String effect, List<Integer> obsIds, String source, String callId, String title, boolean failed, boolean outward) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(obsIds, "obsIds");
            Intrinsics.checkNotNullParameter(source, "source");
            this.atMs = atMs;
            this.step = step;
            this.kind = kind;
            this.label = label;
            this.target = target;
            this.effect = effect;
            this.obsIds = obsIds;
            this.source = source;
            this.callId = callId;
            this.title = title;
            this.failed = failed;
            this.outward = outward;
        }

        public /* synthetic */ Activity(long j, int i, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, str, str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) != 0 ? "model" : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? false : z, (i2 & 2048) != 0 ? false : z2);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getTarget() {
            return this.target;
        }

        public final String getEffect() {
            return this.effect;
        }

        public final List<Integer> getObsIds() {
            return this.obsIds;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getCallId() {
            return this.callId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getFailed() {
            return this.failed;
        }

        public final boolean getOutward() {
            return this.outward;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006'"}, d2 = {"Lcom/mibot/core/record/RunEvent$State;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", HintConstants.AUTOFILL_HINT_NAME, "", "detail", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getName", "()Ljava/lang/String;", "getDetail", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("state")
    public static final /* data */ class State implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String detail;
        private final String name;

        public static /* synthetic */ State copy$default(State state, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = state.atMs;
            }
            if ((i & 2) != 0) {
                str = state.name;
            }
            if ((i & 4) != 0) {
                str2 = state.detail;
            }
            return state.copy(j, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final State copy(long atMs, String name, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new State(atMs, name, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.atMs == state.atMs && Intrinsics.areEqual(this.name, state.name) && Intrinsics.areEqual(this.detail, state.detail);
        }

        public int hashCode() {
            return (((Long.hashCode(this.atMs) * 31) + this.name.hashCode()) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "State(atMs=" + this.atMs + ", name=" + this.name + ", detail=" + this.detail + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$State$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$State;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<State> serializer() {
                return RunEvent$State$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ State(int seen0, long atMs, String name, String detail, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$State$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.name = name;
            this.detail = detail;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(State self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.name);
            output.encodeStringElement(serialDesc, 2, self.detail);
        }

        public State(long atMs, String name, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.atMs = atMs;
            this.name = name;
            this.detail = detail;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\rHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u00060"}, d2 = {"Lcom/mibot/core/record/RunEvent$Confirmation;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "action", "", "target", "content", "amount", "decision", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getAction", "()Ljava/lang/String;", "getTarget", "getContent", "getAmount", "getDecision", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("confirmation")
    public static final /* data */ class Confirmation implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String action;
        private final String amount;
        private final long atMs;
        private final String content;
        private final String decision;
        private final String target;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDecision() {
            return this.decision;
        }

        public final Confirmation copy(long atMs, String action, String target, String content, String amount, String decision) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Confirmation(atMs, action, target, content, amount, decision);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirmation)) {
                return false;
            }
            Confirmation confirmation = (Confirmation) other;
            return this.atMs == confirmation.atMs && Intrinsics.areEqual(this.action, confirmation.action) && Intrinsics.areEqual(this.target, confirmation.target) && Intrinsics.areEqual(this.content, confirmation.content) && Intrinsics.areEqual(this.amount, confirmation.amount) && Intrinsics.areEqual(this.decision, confirmation.decision);
        }

        public int hashCode() {
            return (((((((((Long.hashCode(this.atMs) * 31) + this.action.hashCode()) * 31) + (this.target == null ? 0 : this.target.hashCode())) * 31) + (this.content == null ? 0 : this.content.hashCode())) * 31) + (this.amount == null ? 0 : this.amount.hashCode())) * 31) + (this.decision != null ? this.decision.hashCode() : 0);
        }

        public String toString() {
            return "Confirmation(atMs=" + this.atMs + ", action=" + this.action + ", target=" + this.target + ", content=" + this.content + ", amount=" + this.amount + ", decision=" + this.decision + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Confirmation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Confirmation;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Confirmation> serializer() {
                return RunEvent$Confirmation$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Confirmation(int seen0, long atMs, String action, String target, String content, String amount, String decision, SerializationConstructorMarker serializationConstructorMarker) {
            if (63 != (seen0 & 63)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 63, RunEvent$Confirmation$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.action = action;
            this.target = target;
            this.content = content;
            this.amount = amount;
            this.decision = decision;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Confirmation self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.action);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.target);
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.content);
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.amount);
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.decision);
        }

        public Confirmation(long atMs, String action, String target, String content, String amount, String decision) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.atMs = atMs;
            this.action = action;
            this.target = target;
            this.content = content;
            this.amount = amount;
            this.decision = decision;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getTarget() {
            return this.target;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getDecision() {
            return this.decision;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010Bo\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0007HÆ\u0001J\u0013\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001a¨\u0006;"}, d2 = {"Lcom/mibot/core/record/RunEvent$Approval;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "source", "", "tool", "action", "matched", "risk", "payment", "", "decision", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getSource", "()Ljava/lang/String;", "getTool", "getAction", "getMatched", "getRisk", "getPayment", "()Z", "getDecision", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("approval")
    public static final /* data */ class Approval implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String action;
        private final long atMs;
        private final String decision;
        private final String matched;
        private final boolean payment;
        private final String risk;
        private final String source;
        private final int step;
        private final String tool;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMatched() {
            return this.matched;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getRisk() {
            return this.risk;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getPayment() {
            return this.payment;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDecision() {
            return this.decision;
        }

        public final Approval copy(long atMs, int step, String source, String tool, String action, String matched, String risk, boolean payment, String decision) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(matched, "matched");
            Intrinsics.checkNotNullParameter(risk, "risk");
            Intrinsics.checkNotNullParameter(decision, "decision");
            return new Approval(atMs, step, source, tool, action, matched, risk, payment, decision);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Approval)) {
                return false;
            }
            Approval approval = (Approval) other;
            return this.atMs == approval.atMs && this.step == approval.step && Intrinsics.areEqual(this.source, approval.source) && Intrinsics.areEqual(this.tool, approval.tool) && Intrinsics.areEqual(this.action, approval.action) && Intrinsics.areEqual(this.matched, approval.matched) && Intrinsics.areEqual(this.risk, approval.risk) && this.payment == approval.payment && Intrinsics.areEqual(this.decision, approval.decision);
        }

        public int hashCode() {
            return (((((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.source.hashCode()) * 31) + this.tool.hashCode()) * 31) + this.action.hashCode()) * 31) + this.matched.hashCode()) * 31) + this.risk.hashCode()) * 31) + Boolean.hashCode(this.payment)) * 31) + this.decision.hashCode();
        }

        public String toString() {
            return "Approval(atMs=" + this.atMs + ", step=" + this.step + ", source=" + this.source + ", tool=" + this.tool + ", action=" + this.action + ", matched=" + this.matched + ", risk=" + this.risk + ", payment=" + this.payment + ", decision=" + this.decision + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Approval$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Approval;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Approval> serializer() {
                return RunEvent$Approval$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Approval(int seen0, long atMs, int step, String source, String tool, String action, String matched, String risk, boolean payment, String decision, SerializationConstructorMarker serializationConstructorMarker) {
            if (383 != (seen0 & 383)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 383, RunEvent$Approval$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.source = source;
            this.tool = tool;
            this.action = action;
            this.matched = matched;
            this.risk = risk;
            if ((seen0 & 128) == 0) {
                this.payment = false;
            } else {
                this.payment = payment;
            }
            this.decision = decision;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Approval self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeStringElement(serialDesc, 2, self.source);
            output.encodeStringElement(serialDesc, 3, self.tool);
            output.encodeStringElement(serialDesc, 4, self.action);
            output.encodeStringElement(serialDesc, 5, self.matched);
            output.encodeStringElement(serialDesc, 6, self.risk);
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.payment) {
                output.encodeBooleanElement(serialDesc, 7, self.payment);
            }
            output.encodeStringElement(serialDesc, 8, self.decision);
        }

        public Approval(long atMs, int step, String source, String tool, String action, String matched, String risk, boolean payment, String decision) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(matched, "matched");
            Intrinsics.checkNotNullParameter(risk, "risk");
            Intrinsics.checkNotNullParameter(decision, "decision");
            this.atMs = atMs;
            this.step = step;
            this.source = source;
            this.tool = tool;
            this.action = action;
            this.matched = matched;
            this.risk = risk;
            this.payment = payment;
            this.decision = decision;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Approval(long j, int i, String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i2 & 128) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(j, i, str, str2, str3, str4, str5, z2, str6);
        }

        public final String getAction() {
            return this.action;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getMatched() {
            return this.matched;
        }

        public final String getSource() {
            return this.source;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getDecision() {
            return this.decision;
        }

        public final boolean getPayment() {
            return this.payment;
        }

        public final String getRisk() {
            return this.risk;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019JF\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u00062"}, d2 = {"Lcom/mibot/core/record/RunEvent$Takeover;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", HelperHandoff.KEY_REASON, "", "outcome", "durationMs", "inputCount", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getReason", "()Ljava/lang/String;", "getOutcome", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInputCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/mibot/core/record/RunEvent$Takeover;", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("takeover")
    public static final /* data */ class Takeover implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final Long durationMs;
        private final Integer inputCount;
        private final String outcome;
        private final String reason;

        public static /* synthetic */ Takeover copy$default(Takeover takeover, long j, String str, String str2, Long l, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = takeover.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = takeover.reason;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = takeover.outcome;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                l = takeover.durationMs;
            }
            Long l2 = l;
            if ((i & 16) != 0) {
                num = takeover.inputCount;
            }
            return takeover.copy(j2, str3, str4, l2, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getInputCount() {
            return this.inputCount;
        }

        public final Takeover copy(long atMs, String reason, String outcome, Long durationMs, Integer inputCount) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Takeover(atMs, reason, outcome, durationMs, inputCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Takeover)) {
                return false;
            }
            Takeover takeover = (Takeover) other;
            return this.atMs == takeover.atMs && Intrinsics.areEqual(this.reason, takeover.reason) && Intrinsics.areEqual(this.outcome, takeover.outcome) && Intrinsics.areEqual(this.durationMs, takeover.durationMs) && Intrinsics.areEqual(this.inputCount, takeover.inputCount);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.atMs) * 31) + this.reason.hashCode()) * 31) + (this.outcome == null ? 0 : this.outcome.hashCode())) * 31) + (this.durationMs == null ? 0 : this.durationMs.hashCode())) * 31) + (this.inputCount != null ? this.inputCount.hashCode() : 0);
        }

        public String toString() {
            return "Takeover(atMs=" + this.atMs + ", reason=" + this.reason + ", outcome=" + this.outcome + ", durationMs=" + this.durationMs + ", inputCount=" + this.inputCount + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Takeover$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Takeover;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Takeover> serializer() {
                return RunEvent$Takeover$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Takeover(int seen0, long atMs, String reason, String outcome, Long durationMs, Integer inputCount, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (seen0 & 31)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 31, RunEvent$Takeover$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.reason = reason;
            this.outcome = outcome;
            this.durationMs = durationMs;
            this.inputCount = inputCount;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Takeover self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.reason);
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.outcome);
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.durationMs);
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.inputCount);
        }

        public Takeover(long atMs, String reason, String outcome, Long durationMs, Integer inputCount) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.atMs = atMs;
            this.reason = reason;
            this.outcome = outcome;
            this.durationMs = durationMs;
            this.inputCount = inputCount;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final Long getDurationMs() {
            return this.durationMs;
        }

        public final Integer getInputCount() {
            return this.inputCount;
        }

        public final String getOutcome() {
            return this.outcome;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/mibot/core/record/RunEvent$Barrier;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "kind", "", "<init>", "(JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getKind", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("barrier")
    public static final /* data */ class Barrier implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String kind;

        public static /* synthetic */ Barrier copy$default(Barrier barrier, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = barrier.atMs;
            }
            if ((i & 2) != 0) {
                str = barrier.kind;
            }
            return barrier.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        public final Barrier copy(long atMs, String kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Barrier(atMs, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Barrier)) {
                return false;
            }
            Barrier barrier = (Barrier) other;
            return this.atMs == barrier.atMs && Intrinsics.areEqual(this.kind, barrier.kind);
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + this.kind.hashCode();
        }

        public String toString() {
            return "Barrier(atMs=" + this.atMs + ", kind=" + this.kind + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Barrier$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Barrier;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Barrier> serializer() {
                return RunEvent$Barrier$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Barrier(int seen0, long atMs, String kind, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$Barrier$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.kind = kind;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Barrier self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.kind);
        }

        public Barrier(long atMs, String kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.atMs = atMs;
            this.kind = kind;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getKind() {
            return this.kind;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JA\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/mibot/core/record/RunEvent$AnswerCheck;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "claims", "unmatched", "", "", "outward", "", "<init>", "(JIILjava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getClaims", "getUnmatched", "()Ljava/util/List;", "getOutward", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("answer_check")
    public static final /* data */ class AnswerCheck implements RunEvent {
        private final long atMs;
        private final int claims;
        private final boolean outward;
        private final int step;
        private final List<String> unmatched;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnswerCheck copy$default(AnswerCheck answerCheck, long j, int i, int i2, List list, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = answerCheck.atMs;
            }
            long j2 = j;
            if ((i3 & 2) != 0) {
                i = answerCheck.step;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                i2 = answerCheck.claims;
            }
            int i5 = i2;
            if ((i3 & 8) != 0) {
                list = answerCheck.unmatched;
            }
            List list2 = list;
            if ((i3 & 16) != 0) {
                z = answerCheck.outward;
            }
            return answerCheck.copy(j2, i4, i5, list2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getClaims() {
            return this.claims;
        }

        public final List<String> component4() {
            return this.unmatched;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getOutward() {
            return this.outward;
        }

        public final AnswerCheck copy(long atMs, int step, int claims, List<String> unmatched, boolean outward) {
            Intrinsics.checkNotNullParameter(unmatched, "unmatched");
            return new AnswerCheck(atMs, step, claims, unmatched, outward);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnswerCheck)) {
                return false;
            }
            AnswerCheck answerCheck = (AnswerCheck) other;
            return this.atMs == answerCheck.atMs && this.step == answerCheck.step && this.claims == answerCheck.claims && Intrinsics.areEqual(this.unmatched, answerCheck.unmatched) && this.outward == answerCheck.outward;
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.claims)) * 31) + this.unmatched.hashCode()) * 31) + Boolean.hashCode(this.outward);
        }

        public String toString() {
            return "AnswerCheck(atMs=" + this.atMs + ", step=" + this.step + ", claims=" + this.claims + ", unmatched=" + this.unmatched + ", outward=" + this.outward + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$AnswerCheck$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$AnswerCheck;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AnswerCheck> serializer() {
                return RunEvent$AnswerCheck$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AnswerCheck(int seen0, long atMs, int step, int claims, List unmatched, boolean outward, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (seen0 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 15, RunEvent$AnswerCheck$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.claims = claims;
            this.unmatched = unmatched;
            if ((seen0 & 16) == 0) {
                this.outward = false;
            } else {
                this.outward = outward;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(AnswerCheck self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeIntElement(serialDesc, 2, self.claims);
            output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.unmatched);
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.outward) {
                output.encodeBooleanElement(serialDesc, 4, self.outward);
            }
        }

        public AnswerCheck(long atMs, int step, int claims, List<String> unmatched, boolean outward) {
            Intrinsics.checkNotNullParameter(unmatched, "unmatched");
            this.atMs = atMs;
            this.step = step;
            this.claims = claims;
            this.unmatched = unmatched;
            this.outward = outward;
        }

        public /* synthetic */ AnswerCheck(long j, int i, int i2, List list, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i, i2, list, (i3 & 16) != 0 ? false : z);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getClaims() {
            return this.claims;
        }

        public final boolean getOutward() {
            return this.outward;
        }

        public final int getStep() {
            return this.step;
        }

        public final List<String> getUnmatched() {
            return this.unmatched;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nB;\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/mibot/core/record/RunEvent$Unconfirmed;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "step", "", "items", "", "", "<init>", "(JILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getStep", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("unconfirmed")
    public static final /* data */ class Unconfirmed implements RunEvent {
        private final long atMs;
        private final List<String> items;
        private final int step;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Unconfirmed copy$default(Unconfirmed unconfirmed, long j, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = unconfirmed.atMs;
            }
            if ((i2 & 2) != 0) {
                i = unconfirmed.step;
            }
            if ((i2 & 4) != 0) {
                list = unconfirmed.items;
            }
            return unconfirmed.copy(j, i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final List<String> component3() {
            return this.items;
        }

        public final Unconfirmed copy(long atMs, int step, List<String> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Unconfirmed(atMs, step, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unconfirmed)) {
                return false;
            }
            Unconfirmed unconfirmed = (Unconfirmed) other;
            return this.atMs == unconfirmed.atMs && this.step == unconfirmed.step && Intrinsics.areEqual(this.items, unconfirmed.items);
        }

        public int hashCode() {
            return (((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.step)) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "Unconfirmed(atMs=" + this.atMs + ", step=" + this.step + ", items=" + this.items + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Unconfirmed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Unconfirmed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Unconfirmed> serializer() {
                return RunEvent$Unconfirmed$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Unconfirmed(int seen0, long atMs, int step, List items, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$Unconfirmed$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.step = step;
            this.items = items;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Unconfirmed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.step);
            output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.items);
        }

        public Unconfirmed(long atMs, int step, List<String> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.atMs = atMs;
            this.step = step;
            this.items = items;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final List<String> getItems() {
            return this.items;
        }

        public final int getStep() {
            return this.step;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/mibot/core/record/RunEvent$Sources;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "items", "", "Lcom/mibot/core/verify/AnswerSource;", "<init>", "(JLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("sources")
    public static final /* data */ class Sources implements RunEvent {
        private final long atMs;
        private final List<AnswerSource> items;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(AnswerSource$$serializer.INSTANCE)};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Sources copy$default(Sources sources, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = sources.atMs;
            }
            if ((i & 2) != 0) {
                list = sources.items;
            }
            return sources.copy(j, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        public final List<AnswerSource> component2() {
            return this.items;
        }

        public final Sources copy(long atMs, List<AnswerSource> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Sources(atMs, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sources)) {
                return false;
            }
            Sources sources = (Sources) other;
            return this.atMs == sources.atMs && Intrinsics.areEqual(this.items, sources.items);
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "Sources(atMs=" + this.atMs + ", items=" + this.items + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Sources$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Sources;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Sources> serializer() {
                return RunEvent$Sources$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Sources(int seen0, long atMs, List items, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$Sources$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.items = items;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Sources self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.items);
        }

        public Sources(long atMs, List<AnswerSource> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.atMs = atMs;
            this.items = items;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final List<AnswerSource> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/mibot/core/record/RunEvent$Verifier;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "verdict", "", "detailJson", "step", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getVerdict", "()Ljava/lang/String;", "getDetailJson", "getStep", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/mibot/core/record/RunEvent$Verifier;", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("verifier")
    public static final /* data */ class Verifier implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String detailJson;
        private final Integer step;
        private final String verdict;

        public static /* synthetic */ Verifier copy$default(Verifier verifier, long j, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = verifier.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = verifier.verdict;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = verifier.detailJson;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                num = verifier.step;
            }
            return verifier.copy(j2, str3, str4, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVerdict() {
            return this.verdict;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetailJson() {
            return this.detailJson;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getStep() {
            return this.step;
        }

        public final Verifier copy(long atMs, String verdict, String detailJson, Integer step) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(detailJson, "detailJson");
            return new Verifier(atMs, verdict, detailJson, step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Verifier)) {
                return false;
            }
            Verifier verifier = (Verifier) other;
            return this.atMs == verifier.atMs && Intrinsics.areEqual(this.verdict, verifier.verdict) && Intrinsics.areEqual(this.detailJson, verifier.detailJson) && Intrinsics.areEqual(this.step, verifier.step);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + this.verdict.hashCode()) * 31) + this.detailJson.hashCode()) * 31) + (this.step == null ? 0 : this.step.hashCode());
        }

        public String toString() {
            return "Verifier(atMs=" + this.atMs + ", verdict=" + this.verdict + ", detailJson=" + this.detailJson + ", step=" + this.step + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Verifier$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Verifier;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Verifier> serializer() {
                return RunEvent$Verifier$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Verifier(int seen0, long atMs, String verdict, String detailJson, Integer step, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$Verifier$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.verdict = verdict;
            this.detailJson = detailJson;
            if ((seen0 & 8) == 0) {
                this.step = null;
            } else {
                this.step = step;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Verifier self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.verdict);
            output.encodeStringElement(serialDesc, 2, self.detailJson);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.step != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.step);
            }
        }

        public Verifier(long atMs, String verdict, String detailJson, Integer step) {
            Intrinsics.checkNotNullParameter(verdict, "verdict");
            Intrinsics.checkNotNullParameter(detailJson, "detailJson");
            this.atMs = atMs;
            this.verdict = verdict;
            this.detailJson = detailJson;
            this.step = step;
        }

        public /* synthetic */ Verifier(long j, String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, (i & 8) != 0 ? null : num);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getDetailJson() {
            return this.detailJson;
        }

        public final Integer getStep() {
            return this.step;
        }

        public final String getVerdict() {
            return this.verdict;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/mibot/core/record/RunEvent$MemoryUsed;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "ids", "", "", "<init>", "(JLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("memory_used")
    public static final /* data */ class MemoryUsed implements RunEvent {
        private final long atMs;
        private final List<String> ids;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(StringSerializer.INSTANCE)};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MemoryUsed copy$default(MemoryUsed memoryUsed, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = memoryUsed.atMs;
            }
            if ((i & 2) != 0) {
                list = memoryUsed.ids;
            }
            return memoryUsed.copy(j, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        public final List<String> component2() {
            return this.ids;
        }

        public final MemoryUsed copy(long atMs, List<String> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return new MemoryUsed(atMs, ids);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemoryUsed)) {
                return false;
            }
            MemoryUsed memoryUsed = (MemoryUsed) other;
            return this.atMs == memoryUsed.atMs && Intrinsics.areEqual(this.ids, memoryUsed.ids);
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + this.ids.hashCode();
        }

        public String toString() {
            return "MemoryUsed(atMs=" + this.atMs + ", ids=" + this.ids + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$MemoryUsed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$MemoryUsed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<MemoryUsed> serializer() {
                return RunEvent$MemoryUsed$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ MemoryUsed(int seen0, long atMs, List ids, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$MemoryUsed$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.ids = ids;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(MemoryUsed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.ids);
        }

        public MemoryUsed(long atMs, List<String> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            this.atMs = atMs;
            this.ids = ids;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final List<String> getIds() {
            return this.ids;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006*"}, d2 = {"Lcom/mibot/core/record/RunEvent$MemorySaved;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "id", "", "kind", NotificationCompat.CATEGORY_STATUS, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getId", "()Ljava/lang/String;", "getKind", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("memory_saved")
    public static final /* data */ class MemorySaved implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String id;
        private final String kind;
        private final String status;

        public static /* synthetic */ MemorySaved copy$default(MemorySaved memorySaved, long j, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = memorySaved.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = memorySaved.id;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = memorySaved.kind;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = memorySaved.status;
            }
            return memorySaved.copy(j2, str4, str5, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        public final MemorySaved copy(long atMs, String id, String kind, String status) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(status, "status");
            return new MemorySaved(atMs, id, kind, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemorySaved)) {
                return false;
            }
            MemorySaved memorySaved = (MemorySaved) other;
            return this.atMs == memorySaved.atMs && Intrinsics.areEqual(this.id, memorySaved.id) && Intrinsics.areEqual(this.kind, memorySaved.kind) && Intrinsics.areEqual(this.status, memorySaved.status);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + this.id.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.status.hashCode();
        }

        public String toString() {
            return "MemorySaved(atMs=" + this.atMs + ", id=" + this.id + ", kind=" + this.kind + ", status=" + this.status + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$MemorySaved$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$MemorySaved;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<MemorySaved> serializer() {
                return RunEvent$MemorySaved$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ MemorySaved(int seen0, long atMs, String id, String kind, String status, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (seen0 & 15)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 15, RunEvent$MemorySaved$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.id = id;
            this.kind = kind;
            this.status = status;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(MemorySaved self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.id);
            output.encodeStringElement(serialDesc, 2, self.kind);
            output.encodeStringElement(serialDesc, 3, self.status);
        }

        public MemorySaved(long atMs, String id, String kind, String status) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(status, "status");
            this.atMs = atMs;
            this.id = id;
            this.kind = kind;
            this.status = status;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getId() {
            return this.id;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006'"}, d2 = {"Lcom/mibot/core/record/RunEvent$SkillUsed;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", HintConstants.AUTOFILL_HINT_NAME, "", "how", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getName", "()Ljava/lang/String;", "getHow", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("skill_used")
    public static final /* data */ class SkillUsed implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String how;
        private final String name;

        public static /* synthetic */ SkillUsed copy$default(SkillUsed skillUsed, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = skillUsed.atMs;
            }
            if ((i & 2) != 0) {
                str = skillUsed.name;
            }
            if ((i & 4) != 0) {
                str2 = skillUsed.how;
            }
            return skillUsed.copy(j, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHow() {
            return this.how;
        }

        public final SkillUsed copy(long atMs, String name, String how) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(how, "how");
            return new SkillUsed(atMs, name, how);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkillUsed)) {
                return false;
            }
            SkillUsed skillUsed = (SkillUsed) other;
            return this.atMs == skillUsed.atMs && Intrinsics.areEqual(this.name, skillUsed.name) && Intrinsics.areEqual(this.how, skillUsed.how);
        }

        public int hashCode() {
            return (((Long.hashCode(this.atMs) * 31) + this.name.hashCode()) * 31) + this.how.hashCode();
        }

        public String toString() {
            return "SkillUsed(atMs=" + this.atMs + ", name=" + this.name + ", how=" + this.how + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$SkillUsed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$SkillUsed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SkillUsed> serializer() {
                return RunEvent$SkillUsed$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ SkillUsed(int seen0, long atMs, String name, String how, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$SkillUsed$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.name = name;
            this.how = how;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(SkillUsed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.name);
            output.encodeStringElement(serialDesc, 2, self.how);
        }

        public SkillUsed(long atMs, String name, String how) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(how, "how");
            this.atMs = atMs;
            this.name = name;
            this.how = how;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getHow() {
            return this.how;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006$"}, d2 = {"Lcom/mibot/core/record/RunEvent$Compressed;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "foldedSteps", "", "<init>", "(JI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getFoldedSteps", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("compressed")
    public static final /* data */ class Compressed implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final int foldedSteps;

        public static /* synthetic */ Compressed copy$default(Compressed compressed, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = compressed.atMs;
            }
            if ((i2 & 2) != 0) {
                i = compressed.foldedSteps;
            }
            return compressed.copy(j, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFoldedSteps() {
            return this.foldedSteps;
        }

        public final Compressed copy(long atMs, int foldedSteps) {
            return new Compressed(atMs, foldedSteps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Compressed)) {
                return false;
            }
            Compressed compressed = (Compressed) other;
            return this.atMs == compressed.atMs && this.foldedSteps == compressed.foldedSteps;
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.foldedSteps);
        }

        public String toString() {
            return "Compressed(atMs=" + this.atMs + ", foldedSteps=" + this.foldedSteps + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$Compressed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$Compressed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Compressed> serializer() {
                return RunEvent$Compressed$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Compressed(int seen0, long atMs, int foldedSteps, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$Compressed$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.foldedSteps = foldedSteps;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(Compressed self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.foldedSteps);
        }

        public Compressed(long atMs, int foldedSteps) {
            this.atMs = atMs;
            this.foldedSteps = foldedSteps;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final int getFoldedSteps() {
            return this.foldedSteps;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006*"}, d2 = {"Lcom/mibot/core/record/RunEvent$TaskEnded;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "outcome", "", "answerOrReason", "kind", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getOutcome", "()Ljava/lang/String;", "getAnswerOrReason", "getKind", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("task_ended")
    public static final /* data */ class TaskEnded implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String answerOrReason;
        private final long atMs;
        private final String kind;
        private final String outcome;

        public static /* synthetic */ TaskEnded copy$default(TaskEnded taskEnded, long j, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = taskEnded.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = taskEnded.outcome;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = taskEnded.answerOrReason;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = taskEnded.kind;
            }
            return taskEnded.copy(j2, str4, str5, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAnswerOrReason() {
            return this.answerOrReason;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        public final TaskEnded copy(long atMs, String outcome, String answerOrReason, String kind) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(answerOrReason, "answerOrReason");
            return new TaskEnded(atMs, outcome, answerOrReason, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TaskEnded)) {
                return false;
            }
            TaskEnded taskEnded = (TaskEnded) other;
            return this.atMs == taskEnded.atMs && Intrinsics.areEqual(this.outcome, taskEnded.outcome) && Intrinsics.areEqual(this.answerOrReason, taskEnded.answerOrReason) && Intrinsics.areEqual(this.kind, taskEnded.kind);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + this.outcome.hashCode()) * 31) + this.answerOrReason.hashCode()) * 31) + (this.kind == null ? 0 : this.kind.hashCode());
        }

        public String toString() {
            return "TaskEnded(atMs=" + this.atMs + ", outcome=" + this.outcome + ", answerOrReason=" + this.answerOrReason + ", kind=" + this.kind + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$TaskEnded$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$TaskEnded;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<TaskEnded> serializer() {
                return RunEvent$TaskEnded$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TaskEnded(int seen0, long atMs, String outcome, String answerOrReason, String kind, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (seen0 & 7)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 7, RunEvent$TaskEnded$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.outcome = outcome;
            this.answerOrReason = answerOrReason;
            if ((seen0 & 8) == 0) {
                this.kind = null;
            } else {
                this.kind = kind;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(TaskEnded self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.outcome);
            output.encodeStringElement(serialDesc, 2, self.answerOrReason);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.kind != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.kind);
            }
        }

        public TaskEnded(long atMs, String outcome, String answerOrReason, String kind) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(answerOrReason, "answerOrReason");
            this.atMs = atMs;
            this.outcome = outcome;
            this.answerOrReason = answerOrReason;
            this.kind = kind;
        }

        public /* synthetic */ TaskEnded(long j, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, (i & 8) != 0 ? null : str3);
        }

        public final String getAnswerOrReason() {
            return this.answerOrReason;
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getOutcome() {
            return this.outcome;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rB_\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJb\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001b¨\u00069"}, d2 = {"Lcom/mibot/core/record/RunEvent$ModelCalls;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "calls", "", "unreported", "inputTokens", "outputTokens", "cachedTokens", "httpCalls", "httpUnreported", "<init>", "(JIIJJJLjava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIIJJJLjava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getCalls", "()I", "getUnreported", "getInputTokens", "getOutputTokens", "getCachedTokens", "getHttpCalls", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHttpUnreported", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JIIJJJLjava/lang/Integer;Ljava/lang/Integer;)Lcom/mibot/core/record/RunEvent$ModelCalls;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("model_calls")
    public static final /* data */ class ModelCalls implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final long cachedTokens;
        private final int calls;
        private final Integer httpCalls;
        private final Integer httpUnreported;
        private final long inputTokens;
        private final long outputTokens;
        private final int unreported;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCalls() {
            return this.calls;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUnreported() {
            return this.unreported;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getInputTokens() {
            return this.inputTokens;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getOutputTokens() {
            return this.outputTokens;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getCachedTokens() {
            return this.cachedTokens;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getHttpCalls() {
            return this.httpCalls;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getHttpUnreported() {
            return this.httpUnreported;
        }

        public final ModelCalls copy(long atMs, int calls, int unreported, long inputTokens, long outputTokens, long cachedTokens, Integer httpCalls, Integer httpUnreported) {
            return new ModelCalls(atMs, calls, unreported, inputTokens, outputTokens, cachedTokens, httpCalls, httpUnreported);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelCalls)) {
                return false;
            }
            ModelCalls modelCalls = (ModelCalls) other;
            return this.atMs == modelCalls.atMs && this.calls == modelCalls.calls && this.unreported == modelCalls.unreported && this.inputTokens == modelCalls.inputTokens && this.outputTokens == modelCalls.outputTokens && this.cachedTokens == modelCalls.cachedTokens && Intrinsics.areEqual(this.httpCalls, modelCalls.httpCalls) && Intrinsics.areEqual(this.httpUnreported, modelCalls.httpUnreported);
        }

        public int hashCode() {
            return (((((((((((((Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.calls)) * 31) + Integer.hashCode(this.unreported)) * 31) + Long.hashCode(this.inputTokens)) * 31) + Long.hashCode(this.outputTokens)) * 31) + Long.hashCode(this.cachedTokens)) * 31) + (this.httpCalls == null ? 0 : this.httpCalls.hashCode())) * 31) + (this.httpUnreported != null ? this.httpUnreported.hashCode() : 0);
        }

        public String toString() {
            return "ModelCalls(atMs=" + this.atMs + ", calls=" + this.calls + ", unreported=" + this.unreported + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", httpCalls=" + this.httpCalls + ", httpUnreported=" + this.httpUnreported + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$ModelCalls$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$ModelCalls;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ModelCalls> serializer() {
                return RunEvent$ModelCalls$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ModelCalls(int seen0, long atMs, int calls, int unreported, long inputTokens, long outputTokens, long cachedTokens, Integer httpCalls, Integer httpUnreported, SerializationConstructorMarker serializationConstructorMarker) {
            if (63 != (seen0 & 63)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 63, RunEvent$ModelCalls$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.calls = calls;
            this.unreported = unreported;
            this.inputTokens = inputTokens;
            this.outputTokens = outputTokens;
            this.cachedTokens = cachedTokens;
            if ((seen0 & 64) == 0) {
                this.httpCalls = null;
            } else {
                this.httpCalls = httpCalls;
            }
            if ((seen0 & 128) == 0) {
                this.httpUnreported = null;
            } else {
                this.httpUnreported = httpUnreported;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(ModelCalls self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeIntElement(serialDesc, 1, self.calls);
            output.encodeIntElement(serialDesc, 2, self.unreported);
            output.encodeLongElement(serialDesc, 3, self.inputTokens);
            output.encodeLongElement(serialDesc, 4, self.outputTokens);
            output.encodeLongElement(serialDesc, 5, self.cachedTokens);
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.httpCalls != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.httpCalls);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.httpUnreported != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.httpUnreported);
            }
        }

        public ModelCalls(long atMs, int calls, int unreported, long inputTokens, long outputTokens, long cachedTokens, Integer httpCalls, Integer httpUnreported) {
            this.atMs = atMs;
            this.calls = calls;
            this.unreported = unreported;
            this.inputTokens = inputTokens;
            this.outputTokens = outputTokens;
            this.cachedTokens = cachedTokens;
            this.httpCalls = httpCalls;
            this.httpUnreported = httpUnreported;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ModelCalls(long j, int i, int i2, long j2, long j3, long j4, Integer num, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num3;
            Integer num4;
            if ((i3 & 64) == 0) {
                num3 = num;
            } else {
                num3 = null;
            }
            if ((i3 & 128) == 0) {
                num4 = num2;
            } else {
                num4 = null;
            }
            this(j, i, i2, j2, j3, j4, num3, num4);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final long getCachedTokens() {
            return this.cachedTokens;
        }

        public final int getCalls() {
            return this.calls;
        }

        public final long getInputTokens() {
            return this.inputTokens;
        }

        public final long getOutputTokens() {
            return this.outputTokens;
        }

        public final int getUnreported() {
            return this.unreported;
        }

        public final Integer getHttpCalls() {
            return this.httpCalls;
        }

        public final Integer getHttpUnreported() {
            return this.httpUnreported;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006*"}, d2 = {"Lcom/mibot/core/record/RunEvent$OutcomeJudged;", "Lcom/mibot/core/record/RunEvent;", "atMs", "", "outcome", "", HelperHandoff.KEY_REASON, "model", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAtMs", "()J", "getOutcome", "()Ljava/lang/String;", "getReason", "getModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    @SerialName("outcome")
    public static final /* data */ class OutcomeJudged implements RunEvent {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long atMs;
        private final String model;
        private final String outcome;
        private final String reason;

        public static /* synthetic */ OutcomeJudged copy$default(OutcomeJudged outcomeJudged, long j, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = outcomeJudged.atMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = outcomeJudged.outcome;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = outcomeJudged.reason;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = outcomeJudged.model;
            }
            return outcomeJudged.copy(j2, str4, str5, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        public final OutcomeJudged copy(long atMs, String outcome, String reason, String model) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new OutcomeJudged(atMs, outcome, reason, model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OutcomeJudged)) {
                return false;
            }
            OutcomeJudged outcomeJudged = (OutcomeJudged) other;
            return this.atMs == outcomeJudged.atMs && Intrinsics.areEqual(this.outcome, outcomeJudged.outcome) && Intrinsics.areEqual(this.reason, outcomeJudged.reason) && Intrinsics.areEqual(this.model, outcomeJudged.model);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.atMs) * 31) + this.outcome.hashCode()) * 31) + this.reason.hashCode()) * 31) + (this.model == null ? 0 : this.model.hashCode());
        }

        public String toString() {
            return "OutcomeJudged(atMs=" + this.atMs + ", outcome=" + this.outcome + ", reason=" + this.reason + ", model=" + this.model + ")";
        }

        /* JADX INFO: compiled from: RunEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/record/RunEvent$OutcomeJudged$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/record/RunEvent$OutcomeJudged;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<OutcomeJudged> serializer() {
                return RunEvent$OutcomeJudged$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ OutcomeJudged(int seen0, long atMs, String outcome, String reason, String model, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, RunEvent$OutcomeJudged$$serializer.INSTANCE.getDescriptor());
            }
            this.atMs = atMs;
            this.outcome = outcome;
            if ((seen0 & 4) == 0) {
                this.reason = "";
            } else {
                this.reason = reason;
            }
            if ((seen0 & 8) == 0) {
                this.model = null;
            } else {
                this.model = model;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$core(OutcomeJudged self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.getAtMs());
            output.encodeStringElement(serialDesc, 1, self.outcome);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.reason, "")) {
                output.encodeStringElement(serialDesc, 2, self.reason);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.model != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.model);
            }
        }

        public OutcomeJudged(long atMs, String outcome, String reason, String model) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.atMs = atMs;
            this.outcome = outcome;
            this.reason = reason;
            this.model = model;
        }

        public /* synthetic */ OutcomeJudged(long j, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3);
        }

        @Override // com.mibot.core.record.RunEvent
        public long getAtMs() {
            return this.atMs;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getOutcome() {
            return this.outcome;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: RunEvent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/record/RunEvent$Companion;", "", "<init>", "()V", "MAX_FIELD", "", "MAX_RESULT", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "encode", "", "e", "Lcom/mibot/core/record/RunEvent;", "decode", "line", "placeLabel", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/observation/Place;", "clip", "s", "clipResult", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final int MAX_FIELD = 2000;
        public static final int MAX_RESULT = 100000;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.record.RunEvent$Companion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunEvent.Companion.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);

        private Companion() {
        }

        public final KSerializer<RunEvent> serializer() {
            return new SealedClassSerializer("com.mibot.core.record.RunEvent", Reflection.getOrCreateKotlinClass(RunEvent.class), new KClass[]{Reflection.getOrCreateKotlinClass(ActionTarget.class), Reflection.getOrCreateKotlinClass(Activity.class), Reflection.getOrCreateKotlinClass(AnswerCheck.class), Reflection.getOrCreateKotlinClass(Approval.class), Reflection.getOrCreateKotlinClass(Barrier.class), Reflection.getOrCreateKotlinClass(Batch.class), Reflection.getOrCreateKotlinClass(Compressed.class), Reflection.getOrCreateKotlinClass(Confirmation.class), Reflection.getOrCreateKotlinClass(Criteria.class), Reflection.getOrCreateKotlinClass(Media.class), Reflection.getOrCreateKotlinClass(MemorySaved.class), Reflection.getOrCreateKotlinClass(MemoryUsed.class), Reflection.getOrCreateKotlinClass(ModelCalls.class), Reflection.getOrCreateKotlinClass(ModelReply.class), Reflection.getOrCreateKotlinClass(Observed.class), Reflection.getOrCreateKotlinClass(OutcomeJudged.class), Reflection.getOrCreateKotlinClass(PromptVersion.class), Reflection.getOrCreateKotlinClass(Replay.class), Reflection.getOrCreateKotlinClass(SkillUsed.class), Reflection.getOrCreateKotlinClass(Sources.class), Reflection.getOrCreateKotlinClass(State.class), Reflection.getOrCreateKotlinClass(Takeover.class), Reflection.getOrCreateKotlinClass(TaskEnded.class), Reflection.getOrCreateKotlinClass(TaskStarted.class), Reflection.getOrCreateKotlinClass(ToolResult.class), Reflection.getOrCreateKotlinClass(Unconfirmed.class), Reflection.getOrCreateKotlinClass(Verifier.class)}, new KSerializer[]{RunEvent$ActionTarget$$serializer.INSTANCE, RunEvent$Activity$$serializer.INSTANCE, RunEvent$AnswerCheck$$serializer.INSTANCE, RunEvent$Approval$$serializer.INSTANCE, RunEvent$Barrier$$serializer.INSTANCE, RunEvent$Batch$$serializer.INSTANCE, RunEvent$Compressed$$serializer.INSTANCE, RunEvent$Confirmation$$serializer.INSTANCE, RunEvent$Criteria$$serializer.INSTANCE, RunEvent$Media$$serializer.INSTANCE, RunEvent$MemorySaved$$serializer.INSTANCE, RunEvent$MemoryUsed$$serializer.INSTANCE, RunEvent$ModelCalls$$serializer.INSTANCE, RunEvent$ModelReply$$serializer.INSTANCE, RunEvent$Observed$$serializer.INSTANCE, RunEvent$OutcomeJudged$$serializer.INSTANCE, RunEvent$PromptVersion$$serializer.INSTANCE, RunEvent$Replay$$serializer.INSTANCE, RunEvent$SkillUsed$$serializer.INSTANCE, RunEvent$Sources$$serializer.INSTANCE, RunEvent$State$$serializer.INSTANCE, RunEvent$Takeover$$serializer.INSTANCE, RunEvent$TaskEnded$$serializer.INSTANCE, RunEvent$TaskStarted$$serializer.INSTANCE, RunEvent$ToolResult$$serializer.INSTANCE, RunEvent$Unconfirmed$$serializer.INSTANCE, RunEvent$Verifier$$serializer.INSTANCE}, new Annotation[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit json$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setClassDiscriminator(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }

        public final Json getJson() {
            return json;
        }

        public final String encode(RunEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return json.encodeToString(serializer(), e);
        }

        public final RunEvent decode(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            return (RunEvent) json.decodeFromJsonElement(serializer(), LegacyEvents.INSTANCE.upgrade(json.parseToJsonElement(line)));
        }

        public final String placeLabel(Place p) {
            if (p == null) {
                return null;
            }
            if (p.getKind() != PlaceKind.Site) {
                return p.getName();
            }
            return "网站 " + p.getName();
        }

        public final String clip(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (s.length() <= 2000) {
                return s;
            }
            return StringsKt.take(s, 2000) + "…(已截短)";
        }

        public final String clipResult(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (s.length() <= 100000) {
                return s;
            }
            return StringsKt.take(s, 100000) + "…(已截短,原长 " + s.length() + " 字)";
        }
    }
}
