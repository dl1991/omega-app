package com.openminis.app.agent.jobs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobThen;", "", "<init>", "()V", "None", "FollowUpParent", "Lcom/openminis/app/agent/jobs/AgentJobThen$FollowUpParent;", "Lcom/openminis/app/agent/jobs/AgentJobThen$None;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AgentJobThen {
    public static final int $stable = 0;

    public /* synthetic */ AgentJobThen(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AgentJobThen() {
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobThen$None;", "Lcom/openminis/app/agent/jobs/AgentJobThen;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None extends AgentJobThen {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobThen$FollowUpParent;", "Lcom/openminis/app/agent/jobs/AgentJobThen;", "template", "", "<init>", "(Ljava/lang/String;)V", "getTemplate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FollowUpParent extends AgentJobThen {
        public static final int $stable = 0;
        private final String template;

        public static /* synthetic */ FollowUpParent copy$default(FollowUpParent followUpParent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = followUpParent.template;
            }
            return followUpParent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTemplate() {
            return this.template;
        }

        public final FollowUpParent copy(String template) {
            return new FollowUpParent(template);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FollowUpParent) && Intrinsics.areEqual(this.template, ((FollowUpParent) other).template);
        }

        public int hashCode() {
            if (this.template == null) {
                return 0;
            }
            return this.template.hashCode();
        }

        public String toString() {
            return "FollowUpParent(template=" + this.template + ")";
        }

        public FollowUpParent(String template) {
            super(null);
            this.template = template;
        }

        public final String getTemplate() {
            return this.template;
        }
    }
}
