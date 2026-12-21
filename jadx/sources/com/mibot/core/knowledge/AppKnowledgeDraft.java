package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002ABBo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u007f\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0015HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J%\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0001¢\u0006\u0002\b@R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001a¨\u0006C"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeDraft;", "", "id", "", "appName", "packageName", "markdown", "sourceRun", "stage", "Lcom/mibot/core/knowledge/AppKnowledgeStage;", "createdAt", "", "trialOutcomes", "", "", "lesson", "revises", "display", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/knowledge/AppKnowledgeStage;JLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/knowledge/AppKnowledgeStage;JLjava/util/List;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getAppName", "getPackageName", "getMarkdown", "getSourceRun", "getStage", "()Lcom/mibot/core/knowledge/AppKnowledgeStage;", "getCreatedAt", "()J", "getTrialOutcomes", "()Ljava/util/List;", "getLesson", "()Z", "getRevises", "getDisplay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class AppKnowledgeDraft {
    private final String appName;
    private final long createdAt;
    private final String display;
    private final String id;
    private final boolean lesson;
    private final String markdown;
    private final String packageName;
    private final String revises;
    private final String sourceRun;
    private final AppKnowledgeStage stage;
    private final List<Boolean> trialOutcomes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, AppKnowledgeStage.INSTANCE.serializer(), null, new ArrayListSerializer(BooleanSerializer.INSTANCE), null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRevises() {
        return this.revises;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSourceRun() {
        return this.sourceRun;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AppKnowledgeStage getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final List<Boolean> component8() {
        return this.trialOutcomes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getLesson() {
        return this.lesson;
    }

    public final AppKnowledgeDraft copy(String id, String appName, String packageName, String markdown, String sourceRun, AppKnowledgeStage stage, long createdAt, List<Boolean> trialOutcomes, boolean lesson, String revises, String display) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(sourceRun, "sourceRun");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(trialOutcomes, "trialOutcomes");
        Intrinsics.checkNotNullParameter(display, "display");
        return new AppKnowledgeDraft(id, appName, packageName, markdown, sourceRun, stage, createdAt, trialOutcomes, lesson, revises, display);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppKnowledgeDraft)) {
            return false;
        }
        AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) other;
        return Intrinsics.areEqual(this.id, appKnowledgeDraft.id) && Intrinsics.areEqual(this.appName, appKnowledgeDraft.appName) && Intrinsics.areEqual(this.packageName, appKnowledgeDraft.packageName) && Intrinsics.areEqual(this.markdown, appKnowledgeDraft.markdown) && Intrinsics.areEqual(this.sourceRun, appKnowledgeDraft.sourceRun) && this.stage == appKnowledgeDraft.stage && this.createdAt == appKnowledgeDraft.createdAt && Intrinsics.areEqual(this.trialOutcomes, appKnowledgeDraft.trialOutcomes) && this.lesson == appKnowledgeDraft.lesson && Intrinsics.areEqual(this.revises, appKnowledgeDraft.revises) && Intrinsics.areEqual(this.display, appKnowledgeDraft.display);
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.appName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.markdown.hashCode()) * 31) + this.sourceRun.hashCode()) * 31) + this.stage.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.trialOutcomes.hashCode()) * 31) + Boolean.hashCode(this.lesson)) * 31) + (this.revises == null ? 0 : this.revises.hashCode())) * 31) + this.display.hashCode();
    }

    public String toString() {
        return "AppKnowledgeDraft(id=" + this.id + ", appName=" + this.appName + ", packageName=" + this.packageName + ", markdown=" + this.markdown + ", sourceRun=" + this.sourceRun + ", stage=" + this.stage + ", createdAt=" + this.createdAt + ", trialOutcomes=" + this.trialOutcomes + ", lesson=" + this.lesson + ", revises=" + this.revises + ", display=" + this.display + ")";
    }

    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeDraft$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/knowledge/AppKnowledgeDraft;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<AppKnowledgeDraft> serializer() {
            return AppKnowledgeDraft$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AppKnowledgeDraft(int seen0, String id, String appName, String packageName, String markdown, String sourceRun, AppKnowledgeStage stage, long createdAt, List trialOutcomes, boolean lesson, String revises, String display, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (seen0 & 127)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 127, AppKnowledgeDraft$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.appName = appName;
        this.packageName = packageName;
        this.markdown = markdown;
        this.sourceRun = sourceRun;
        this.stage = stage;
        this.createdAt = createdAt;
        if ((seen0 & 128) == 0) {
            this.trialOutcomes = CollectionsKt.emptyList();
        } else {
            this.trialOutcomes = trialOutcomes;
        }
        if ((seen0 & 256) == 0) {
            this.lesson = false;
        } else {
            this.lesson = lesson;
        }
        if ((seen0 & 512) == 0) {
            this.revises = null;
        } else {
            this.revises = revises;
        }
        if ((seen0 & 1024) == 0) {
            this.display = "";
        } else {
            this.display = display;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(AppKnowledgeDraft self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.appName);
        output.encodeStringElement(serialDesc, 2, self.packageName);
        output.encodeStringElement(serialDesc, 3, self.markdown);
        output.encodeStringElement(serialDesc, 4, self.sourceRun);
        output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.stage);
        output.encodeLongElement(serialDesc, 6, self.createdAt);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.trialOutcomes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.trialOutcomes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.lesson) {
            output.encodeBooleanElement(serialDesc, 8, self.lesson);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.revises != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.revises);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.display, "")) {
            output.encodeStringElement(serialDesc, 10, self.display);
        }
    }

    public AppKnowledgeDraft(String id, String appName, String packageName, String markdown, String sourceRun, AppKnowledgeStage stage, long createdAt, List<Boolean> trialOutcomes, boolean lesson, String revises, String display) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(sourceRun, "sourceRun");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(trialOutcomes, "trialOutcomes");
        Intrinsics.checkNotNullParameter(display, "display");
        this.id = id;
        this.appName = appName;
        this.packageName = packageName;
        this.markdown = markdown;
        this.sourceRun = sourceRun;
        this.stage = stage;
        this.createdAt = createdAt;
        this.trialOutcomes = trialOutcomes;
        this.lesson = lesson;
        this.revises = revises;
        this.display = display;
    }

    public /* synthetic */ AppKnowledgeDraft(String str, String str2, String str3, String str4, String str5, AppKnowledgeStage appKnowledgeStage, long j, List list, boolean z, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, appKnowledgeStage, j, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? "" : str7);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getMarkdown() {
        return this.markdown;
    }

    public final String getSourceRun() {
        return this.sourceRun;
    }

    public final AppKnowledgeStage getStage() {
        return this.stage;
    }

    public final boolean getLesson() {
        return this.lesson;
    }

    public final String getRevises() {
        return this.revises;
    }

    public final List<Boolean> getTrialOutcomes() {
        return this.trialOutcomes;
    }

    public final String getDisplay() {
        return this.display;
    }
}
