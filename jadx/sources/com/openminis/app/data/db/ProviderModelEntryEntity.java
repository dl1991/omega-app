package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderModelEntryEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0017Jb\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\bHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/openminis/app/data/db/ProviderModelEntryEntity;", "", "id", "", "providerInstanceId", "baseModelJson", "overridesJson", "isCustom", "", "isHidden", "sortOrder", "userModifiedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getProviderInstanceId", "getBaseModelJson", "getOverridesJson", "()I", "getSortOrder", "getUserModifiedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/Long;)Lcom/openminis/app/data/db/ProviderModelEntryEntity;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderModelEntryEntity {
    public static final int $stable = 0;
    private final String baseModelJson;
    private final String id;
    private final int isCustom;
    private final int isHidden;
    private final String overridesJson;
    private final String providerInstanceId;
    private final int sortOrder;
    private final Long userModifiedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseModelJson() {
        return this.baseModelJson;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOverridesJson() {
        return this.overridesJson;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIsHidden() {
        return this.isHidden;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getUserModifiedAt() {
        return this.userModifiedAt;
    }

    public final ProviderModelEntryEntity copy(String id, String providerInstanceId, String baseModelJson, String overridesJson, int isCustom, int isHidden, int sortOrder, Long userModifiedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(baseModelJson, "baseModelJson");
        return new ProviderModelEntryEntity(id, providerInstanceId, baseModelJson, overridesJson, isCustom, isHidden, sortOrder, userModifiedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderModelEntryEntity)) {
            return false;
        }
        ProviderModelEntryEntity providerModelEntryEntity = (ProviderModelEntryEntity) other;
        return Intrinsics.areEqual(this.id, providerModelEntryEntity.id) && Intrinsics.areEqual(this.providerInstanceId, providerModelEntryEntity.providerInstanceId) && Intrinsics.areEqual(this.baseModelJson, providerModelEntryEntity.baseModelJson) && Intrinsics.areEqual(this.overridesJson, providerModelEntryEntity.overridesJson) && this.isCustom == providerModelEntryEntity.isCustom && this.isHidden == providerModelEntryEntity.isHidden && this.sortOrder == providerModelEntryEntity.sortOrder && Intrinsics.areEqual(this.userModifiedAt, providerModelEntryEntity.userModifiedAt);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.providerInstanceId.hashCode()) * 31) + this.baseModelJson.hashCode()) * 31) + (this.overridesJson == null ? 0 : this.overridesJson.hashCode())) * 31) + Integer.hashCode(this.isCustom)) * 31) + Integer.hashCode(this.isHidden)) * 31) + Integer.hashCode(this.sortOrder)) * 31) + (this.userModifiedAt != null ? this.userModifiedAt.hashCode() : 0);
    }

    public String toString() {
        return "ProviderModelEntryEntity(id=" + this.id + ", providerInstanceId=" + this.providerInstanceId + ", baseModelJson=" + this.baseModelJson + ", overridesJson=" + this.overridesJson + ", isCustom=" + this.isCustom + ", isHidden=" + this.isHidden + ", sortOrder=" + this.sortOrder + ", userModifiedAt=" + this.userModifiedAt + ")";
    }

    public ProviderModelEntryEntity(String id, String providerInstanceId, String baseModelJson, String overridesJson, int isCustom, int isHidden, int sortOrder, Long userModifiedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(providerInstanceId, "providerInstanceId");
        Intrinsics.checkNotNullParameter(baseModelJson, "baseModelJson");
        this.id = id;
        this.providerInstanceId = providerInstanceId;
        this.baseModelJson = baseModelJson;
        this.overridesJson = overridesJson;
        this.isCustom = isCustom;
        this.isHidden = isHidden;
        this.sortOrder = sortOrder;
        this.userModifiedAt = userModifiedAt;
    }

    public /* synthetic */ ProviderModelEntryEntity(String str, String str2, String str3, String str4, int i, int i2, int i3, Long l, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i4 & 8) != 0 ? null : str4, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? null : l);
    }

    public final String getId() {
        return this.id;
    }

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    public final String getBaseModelJson() {
        return this.baseModelJson;
    }

    public final String getOverridesJson() {
        return this.overridesJson;
    }

    public final int isCustom() {
        return this.isCustom;
    }

    public final int isHidden() {
        return this.isHidden;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final Long getUserModifiedAt() {
        return this.userModifiedAt;
    }
}
