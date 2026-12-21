package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderConfigMetaEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/db/ProviderConfigMetaEntity;", "", "key", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderConfigMetaEntity {
    public static final int $stable = 0;
    private final String key;
    private final String value;

    public static /* synthetic */ ProviderConfigMetaEntity copy$default(ProviderConfigMetaEntity providerConfigMetaEntity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = providerConfigMetaEntity.key;
        }
        if ((i & 2) != 0) {
            str2 = providerConfigMetaEntity.value;
        }
        return providerConfigMetaEntity.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final ProviderConfigMetaEntity copy(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ProviderConfigMetaEntity(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderConfigMetaEntity)) {
            return false;
        }
        ProviderConfigMetaEntity providerConfigMetaEntity = (ProviderConfigMetaEntity) other;
        return Intrinsics.areEqual(this.key, providerConfigMetaEntity.key) && Intrinsics.areEqual(this.value, providerConfigMetaEntity.value);
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + (this.value == null ? 0 : this.value.hashCode());
    }

    public String toString() {
        return "ProviderConfigMetaEntity(key=" + this.key + ", value=" + this.value + ")";
    }

    public ProviderConfigMetaEntity(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.value = value;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }
}
