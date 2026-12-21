package com.openminis.app.ui.settings;

import com.openminis.app.provider.thinking.ThinkingRule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRuleEditor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/settings/ThinkingRuleEditorRequest;", "", "existingId", "", "seed", "Lcom/openminis/app/provider/thinking/ThinkingRule;", "isNew", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/provider/thinking/ThinkingRule;Z)V", "getExistingId", "()Ljava/lang/String;", "getSeed", "()Lcom/openminis/app/provider/thinking/ThinkingRule;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThinkingRuleEditorRequest {
    public static final int $stable = 0;
    private final String existingId;
    private final boolean isNew;
    private final ThinkingRule seed;

    public static /* synthetic */ ThinkingRuleEditorRequest copy$default(ThinkingRuleEditorRequest thinkingRuleEditorRequest, String str, ThinkingRule thinkingRule, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = thinkingRuleEditorRequest.existingId;
        }
        if ((i & 2) != 0) {
            thinkingRule = thinkingRuleEditorRequest.seed;
        }
        if ((i & 4) != 0) {
            z = thinkingRuleEditorRequest.isNew;
        }
        return thinkingRuleEditorRequest.copy(str, thinkingRule, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExistingId() {
        return this.existingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThinkingRule getSeed() {
        return this.seed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    public final ThinkingRuleEditorRequest copy(String existingId, ThinkingRule seed, boolean isNew) {
        Intrinsics.checkNotNullParameter(seed, "seed");
        return new ThinkingRuleEditorRequest(existingId, seed, isNew);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThinkingRuleEditorRequest)) {
            return false;
        }
        ThinkingRuleEditorRequest thinkingRuleEditorRequest = (ThinkingRuleEditorRequest) other;
        return Intrinsics.areEqual(this.existingId, thinkingRuleEditorRequest.existingId) && Intrinsics.areEqual(this.seed, thinkingRuleEditorRequest.seed) && this.isNew == thinkingRuleEditorRequest.isNew;
    }

    public int hashCode() {
        return ((((this.existingId == null ? 0 : this.existingId.hashCode()) * 31) + this.seed.hashCode()) * 31) + Boolean.hashCode(this.isNew);
    }

    public String toString() {
        return "ThinkingRuleEditorRequest(existingId=" + this.existingId + ", seed=" + this.seed + ", isNew=" + this.isNew + ")";
    }

    public ThinkingRuleEditorRequest(String existingId, ThinkingRule seed, boolean isNew) {
        Intrinsics.checkNotNullParameter(seed, "seed");
        this.existingId = existingId;
        this.seed = seed;
        this.isNew = isNew;
    }

    public final String getExistingId() {
        return this.existingId;
    }

    public final ThinkingRule getSeed() {
        return this.seed;
    }

    public final boolean isNew() {
        return this.isNew;
    }
}
