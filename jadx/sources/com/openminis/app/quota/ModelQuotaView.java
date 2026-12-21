package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u0006/"}, d2 = {"Lcom/openminis/app/quota/ModelQuotaView;", "", "instanceId", "", "modelKey", "subjectId", "Lcom/openminis/app/quota/QuotaSubjectID;", "bound", "", "Lcom/openminis/app/quota/ModelQuotaView$BoundPool;", "effective", "Lcom/openminis/app/quota/QuotaStatus;", "deciding", "isIncomplete", "", "hasModelSpecificPool", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/util/List;Lcom/openminis/app/quota/QuotaStatus;Lcom/openminis/app/quota/ModelQuotaView$BoundPool;ZZ)V", "getInstanceId", "()Ljava/lang/String;", "getModelKey", "getSubjectId", "()Lcom/openminis/app/quota/QuotaSubjectID;", "getBound", "()Ljava/util/List;", "getEffective", "()Lcom/openminis/app/quota/QuotaStatus;", "getDeciding", "()Lcom/openminis/app/quota/ModelQuotaView$BoundPool;", "()Z", "getHasModelSpecificPool", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "BoundPool", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelQuotaView {
    private final List<BoundPool> bound;
    private final BoundPool deciding;
    private final QuotaStatus effective;
    private final boolean hasModelSpecificPool;
    private final String instanceId;
    private final boolean isIncomplete;
    private final String modelKey;
    private final QuotaSubjectID subjectId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelKey() {
        return this.modelKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final List<BoundPool> component4() {
        return this.bound;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final QuotaStatus getEffective() {
        return this.effective;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BoundPool getDeciding() {
        return this.deciding;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsIncomplete() {
        return this.isIncomplete;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasModelSpecificPool() {
        return this.hasModelSpecificPool;
    }

    public final ModelQuotaView copy(String instanceId, String modelKey, QuotaSubjectID subjectId, List<BoundPool> bound, QuotaStatus effective, BoundPool deciding, boolean isIncomplete, boolean hasModelSpecificPool) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelKey, "modelKey");
        Intrinsics.checkNotNullParameter(bound, "bound");
        Intrinsics.checkNotNullParameter(effective, "effective");
        return new ModelQuotaView(instanceId, modelKey, subjectId, bound, effective, deciding, isIncomplete, hasModelSpecificPool);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelQuotaView)) {
            return false;
        }
        ModelQuotaView modelQuotaView = (ModelQuotaView) other;
        return Intrinsics.areEqual(this.instanceId, modelQuotaView.instanceId) && Intrinsics.areEqual(this.modelKey, modelQuotaView.modelKey) && Intrinsics.areEqual(this.subjectId, modelQuotaView.subjectId) && Intrinsics.areEqual(this.bound, modelQuotaView.bound) && this.effective == modelQuotaView.effective && Intrinsics.areEqual(this.deciding, modelQuotaView.deciding) && this.isIncomplete == modelQuotaView.isIncomplete && this.hasModelSpecificPool == modelQuotaView.hasModelSpecificPool;
    }

    public int hashCode() {
        return (((((((((((((this.instanceId.hashCode() * 31) + this.modelKey.hashCode()) * 31) + (this.subjectId == null ? 0 : this.subjectId.hashCode())) * 31) + this.bound.hashCode()) * 31) + this.effective.hashCode()) * 31) + (this.deciding != null ? this.deciding.hashCode() : 0)) * 31) + Boolean.hashCode(this.isIncomplete)) * 31) + Boolean.hashCode(this.hasModelSpecificPool);
    }

    public String toString() {
        return "ModelQuotaView(instanceId=" + this.instanceId + ", modelKey=" + this.modelKey + ", subjectId=" + this.subjectId + ", bound=" + this.bound + ", effective=" + this.effective + ", deciding=" + this.deciding + ", isIncomplete=" + this.isIncomplete + ", hasModelSpecificPool=" + this.hasModelSpecificPool + ")";
    }

    public ModelQuotaView(String instanceId, String modelKey, QuotaSubjectID subjectId, List<BoundPool> bound, QuotaStatus effective, BoundPool deciding, boolean isIncomplete, boolean hasModelSpecificPool) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelKey, "modelKey");
        Intrinsics.checkNotNullParameter(bound, "bound");
        Intrinsics.checkNotNullParameter(effective, "effective");
        this.instanceId = instanceId;
        this.modelKey = modelKey;
        this.subjectId = subjectId;
        this.bound = bound;
        this.effective = effective;
        this.deciding = deciding;
        this.isIncomplete = isIncomplete;
        this.hasModelSpecificPool = hasModelSpecificPool;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getModelKey() {
        return this.modelKey;
    }

    public final QuotaSubjectID getSubjectId() {
        return this.subjectId;
    }

    public final List<BoundPool> getBound() {
        return this.bound;
    }

    public final QuotaStatus getEffective() {
        return this.effective;
    }

    public final BoundPool getDeciding() {
        return this.deciding;
    }

    public final boolean isIncomplete() {
        return this.isIncomplete;
    }

    public final boolean getHasModelSpecificPool() {
        return this.hasModelSpecificPool;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/quota/ModelQuotaView$BoundPool;", "", "poolKey", "Lcom/openminis/app/quota/QuotaPoolKey;", "binding", "Lcom/openminis/app/quota/QuotaPoolBinding;", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/PoolStatus;", "<init>", "(Lcom/openminis/app/quota/QuotaPoolKey;Lcom/openminis/app/quota/QuotaPoolBinding;Lcom/openminis/app/quota/PoolStatus;)V", "getPoolKey", "()Lcom/openminis/app/quota/QuotaPoolKey;", "getBinding", "()Lcom/openminis/app/quota/QuotaPoolBinding;", "getStatus", "()Lcom/openminis/app/quota/PoolStatus;", "isShared", "", "()Z", "isManual", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BoundPool {
        public static final int $stable = 8;
        private final QuotaPoolBinding binding;
        private final QuotaPoolKey poolKey;
        private final PoolStatus status;

        public static /* synthetic */ BoundPool copy$default(BoundPool boundPool, QuotaPoolKey quotaPoolKey, QuotaPoolBinding quotaPoolBinding, PoolStatus poolStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaPoolKey = boundPool.poolKey;
            }
            if ((i & 2) != 0) {
                quotaPoolBinding = boundPool.binding;
            }
            if ((i & 4) != 0) {
                poolStatus = boundPool.status;
            }
            return boundPool.copy(quotaPoolKey, quotaPoolBinding, poolStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaPoolKey getPoolKey() {
            return this.poolKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final QuotaPoolBinding getBinding() {
            return this.binding;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PoolStatus getStatus() {
            return this.status;
        }

        public final BoundPool copy(QuotaPoolKey poolKey, QuotaPoolBinding binding, PoolStatus status) {
            Intrinsics.checkNotNullParameter(poolKey, "poolKey");
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(status, "status");
            return new BoundPool(poolKey, binding, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoundPool)) {
                return false;
            }
            BoundPool boundPool = (BoundPool) other;
            return Intrinsics.areEqual(this.poolKey, boundPool.poolKey) && Intrinsics.areEqual(this.binding, boundPool.binding) && Intrinsics.areEqual(this.status, boundPool.status);
        }

        public int hashCode() {
            return (((this.poolKey.hashCode() * 31) + this.binding.hashCode()) * 31) + this.status.hashCode();
        }

        public String toString() {
            return "BoundPool(poolKey=" + this.poolKey + ", binding=" + this.binding + ", status=" + this.status + ")";
        }

        public BoundPool(QuotaPoolKey poolKey, QuotaPoolBinding binding, PoolStatus status) {
            Intrinsics.checkNotNullParameter(poolKey, "poolKey");
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(status, "status");
            this.poolKey = poolKey;
            this.binding = binding;
            this.status = status;
        }

        public final QuotaPoolKey getPoolKey() {
            return this.poolKey;
        }

        public final QuotaPoolBinding getBinding() {
            return this.binding;
        }

        public final PoolStatus getStatus() {
            return this.status;
        }

        public final boolean isShared() {
            return Intrinsics.areEqual(this.binding.getTarget(), QuotaPoolBinding.Target.Subject.INSTANCE);
        }

        public final boolean isManual() {
            return this.binding.getEvidence() == QuotaPoolBinding.Evidence.userManualMapping;
        }
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/quota/ModelQuotaView$Companion;", "", "<init>", "()V", "empty", "Lcom/openminis/app/quota/ModelQuotaView;", "instanceId", "", "modelKey", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModelQuotaView empty(String instanceId, String modelKey) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(modelKey, "modelKey");
            return new ModelQuotaView(instanceId, modelKey, null, CollectionsKt.emptyList(), QuotaStatus.unknown, null, false, false);
        }
    }
}
