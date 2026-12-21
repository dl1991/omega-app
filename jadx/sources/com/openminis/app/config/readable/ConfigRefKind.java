package com.openminis.app.config.readable;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind;", "", "<init>", "()V", "ModelEntry", "Group", "ProviderInstance", "ThinkingRule", "ModelSource", "SubAgent", "Lcom/openminis/app/config/readable/ConfigRefKind$Group;", "Lcom/openminis/app/config/readable/ConfigRefKind$ModelEntry;", "Lcom/openminis/app/config/readable/ConfigRefKind$ModelSource;", "Lcom/openminis/app/config/readable/ConfigRefKind$ProviderInstance;", "Lcom/openminis/app/config/readable/ConfigRefKind$SubAgent;", "Lcom/openminis/app/config/readable/ConfigRefKind$ThinkingRule;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ConfigRefKind {
    public static final int $stable = 0;

    public /* synthetic */ ConfigRefKind(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$ModelEntry;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelEntry extends ConfigRefKind {
        public static final int $stable = 0;
        public static final ModelEntry INSTANCE = new ModelEntry();

        private ModelEntry() {
            super(null);
        }
    }

    private ConfigRefKind() {
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$Group;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Group extends ConfigRefKind {
        public static final int $stable = 0;
        public static final Group INSTANCE = new Group();

        private Group() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$ProviderInstance;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ProviderInstance extends ConfigRefKind {
        public static final int $stable = 0;
        public static final ProviderInstance INSTANCE = new ProviderInstance();

        private ProviderInstance() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$ThinkingRule;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "instanceId", "", "<init>", "(Ljava/lang/String;)V", "getInstanceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ThinkingRule extends ConfigRefKind {
        public static final int $stable = 0;
        private final String instanceId;

        public static /* synthetic */ ThinkingRule copy$default(ThinkingRule thinkingRule, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thinkingRule.instanceId;
            }
            return thinkingRule.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        public final ThinkingRule copy(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            return new ThinkingRule(instanceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThinkingRule) && Intrinsics.areEqual(this.instanceId, ((ThinkingRule) other).instanceId);
        }

        public int hashCode() {
            return this.instanceId.hashCode();
        }

        public String toString() {
            return "ThinkingRule(instanceId=" + this.instanceId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThinkingRule(String instanceId) {
            super(null);
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            this.instanceId = instanceId;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$ModelSource;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelSource extends ConfigRefKind {
        public static final int $stable = 0;
        public static final ModelSource INSTANCE = new ModelSource();

        private ModelSource() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/config/readable/ConfigRefKind$SubAgent;", "Lcom/openminis/app/config/readable/ConfigRefKind;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SubAgent extends ConfigRefKind {
        public static final int $stable = 0;
        public static final SubAgent INSTANCE = new SubAgent();

        private SubAgent() {
            super(null);
        }
    }
}
