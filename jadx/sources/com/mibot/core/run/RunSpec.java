package com.mibot.core.run;

import com.mibot.core.agent.Turn;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RunContracts.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010&\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b'\u0010\u0016J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u0012\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010\u0016J\u0010\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010$J|\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0012HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\"\u0010\u0016R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/mibot/core/run/RunSpec;", "", "id", "Lcom/mibot/core/run/RunId;", "goal", "", "threadId", "priorTurns", "", "Lcom/mibot/core/agent/Turn;", "provenance", "Lcom/mibot/core/run/RunProvenance;", "capabilities", "", "readOnly", "", "parent", "stepBudget", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/run/RunProvenance;Ljava/util/Set;ZLjava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-EeC5-jE", "()Ljava/lang/String;", "Ljava/lang/String;", "getGoal", "getThreadId", "getPriorTurns", "()Ljava/util/List;", "getProvenance", "()Lcom/mibot/core/run/RunProvenance;", "getCapabilities", "()Ljava/util/Set;", "getReadOnly", "()Z", "getParent-qnZ8zcw", "getStepBudget", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component1-EeC5-jE", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component8-qnZ8zcw", "component9", "copy", "copy-KUR8zHE", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/run/RunProvenance;Ljava/util/Set;ZLjava/lang/String;Ljava/lang/Integer;)Lcom/mibot/core/run/RunSpec;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunSpec {
    private final Set<String> capabilities;
    private final String goal;
    private final String id;
    private final String parent;
    private final List<Turn> priorTurns;
    private final RunProvenance provenance;
    private final boolean readOnly;
    private final Integer stepBudget;
    private final String threadId;

    public /* synthetic */ RunSpec(String str, String str2, String str3, List list, RunProvenance runProvenance, Set set, boolean z, String str4, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, runProvenance, set, z, str4, num);
    }

    /* JADX INFO: renamed from: component1-EeC5-jE, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThreadId() {
        return this.threadId;
    }

    public final List<Turn> component4() {
        return this.priorTurns;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    public final Set<String> component6() {
        return this.capabilities;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: component8-qnZ8zcw, reason: not valid java name and from getter */
    public final String getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getStepBudget() {
        return this.stepBudget;
    }

    /* JADX INFO: renamed from: copy-KUR8zHE, reason: not valid java name */
    public final RunSpec m8834copyKUR8zHE(String id, String goal, String threadId, List<Turn> priorTurns, RunProvenance provenance, Set<String> capabilities, boolean readOnly, String parent, Integer stepBudget) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(priorTurns, "priorTurns");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        return new RunSpec(id, goal, threadId, priorTurns, provenance, capabilities, readOnly, parent, stepBudget, null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    public boolean equals(Object other) {
        boolean zM8827equalsimpl0;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunSpec)) {
            return false;
        }
        RunSpec runSpec = (RunSpec) other;
        if (!RunId.m8827equalsimpl0(this.id, runSpec.id) || !Intrinsics.areEqual(this.goal, runSpec.goal) || !Intrinsics.areEqual(this.threadId, runSpec.threadId) || !Intrinsics.areEqual(this.priorTurns, runSpec.priorTurns) || !Intrinsics.areEqual(this.provenance, runSpec.provenance) || !Intrinsics.areEqual(this.capabilities, runSpec.capabilities) || this.readOnly != runSpec.readOnly) {
            return false;
        }
        String str = this.parent;
        String str2 = runSpec.parent;
        if (str == null) {
            if (str2 == null) {
                zM8827equalsimpl0 = true;
            } else {
                zM8827equalsimpl0 = false;
            }
        } else if (str2 == null) {
            zM8827equalsimpl0 = false;
        } else {
            zM8827equalsimpl0 = RunId.m8827equalsimpl0(str, str2);
        }
        return zM8827equalsimpl0 && Intrinsics.areEqual(this.stepBudget, runSpec.stepBudget);
    }

    public int hashCode() {
        return (((((((((((((((RunId.m8828hashCodeimpl(this.id) * 31) + this.goal.hashCode()) * 31) + this.threadId.hashCode()) * 31) + this.priorTurns.hashCode()) * 31) + this.provenance.hashCode()) * 31) + (this.capabilities == null ? 0 : this.capabilities.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31) + (this.parent == null ? 0 : RunId.m8828hashCodeimpl(this.parent))) * 31) + (this.stepBudget != null ? this.stepBudget.hashCode() : 0);
    }

    public String toString() {
        String strM8829toStringimpl = RunId.m8829toStringimpl(this.id);
        String str = this.goal;
        String str2 = this.threadId;
        List<Turn> list = this.priorTurns;
        RunProvenance runProvenance = this.provenance;
        Set<String> set = this.capabilities;
        boolean z = this.readOnly;
        String str3 = this.parent;
        return "RunSpec(id=" + strM8829toStringimpl + ", goal=" + str + ", threadId=" + str2 + ", priorTurns=" + list + ", provenance=" + runProvenance + ", capabilities=" + set + ", readOnly=" + z + ", parent=" + (str3 == null ? AbstractJsonLexerKt.NULL : RunId.m8829toStringimpl(str3)) + ", stepBudget=" + this.stepBudget + ")";
    }

    private RunSpec(String id, String goal, String threadId, List<Turn> priorTurns, RunProvenance provenance, Set<String> set, boolean readOnly, String parent, Integer stepBudget) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(priorTurns, "priorTurns");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.id = id;
        this.goal = goal;
        this.threadId = threadId;
        this.priorTurns = priorTurns;
        this.provenance = provenance;
        this.capabilities = set;
        this.readOnly = readOnly;
        this.parent = parent;
        this.stepBudget = stepBudget;
        if ((StringsKt.isBlank(this.goal) || StringsKt.isBlank(this.threadId)) ? false : true) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ RunSpec(String str, String str2, String str3, List list, RunProvenance runProvenance, Set set, boolean z, String str4, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? new RunProvenance(null, null, 3, null) : runProvenance, (i & 32) != 0 ? null : set, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : num, null);
    }

    /* JADX INFO: renamed from: getId-EeC5-jE, reason: not valid java name */
    public final String m8835getIdEeC5jE() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getThreadId() {
        return this.threadId;
    }

    public final List<Turn> getPriorTurns() {
        return this.priorTurns;
    }

    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    public final Set<String> getCapabilities() {
        return this.capabilities;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: getParent-qnZ8zcw, reason: not valid java name */
    public final String m8836getParentqnZ8zcw() {
        return this.parent;
    }

    public final Integer getStepBudget() {
        return this.stepBudget;
    }
}
