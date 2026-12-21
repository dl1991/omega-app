package com.openminis.app.mibot.vault;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: VaultModel.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultCategories;", "", "<init>", "()V", "defaults", "", "", "getDefaults", "()Ljava/util/List;", "defaultsEn", "getDefaultsEn", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultCategories {
    public static final VaultCategories INSTANCE = new VaultCategories();
    private static final List<String> defaults = CollectionsKt.listOf((Object[]) new String[]{"AI 服务", "邮箱", "云服务器", "社交", "其他"});
    private static final List<String> defaultsEn = CollectionsKt.listOf((Object[]) new String[]{"AI services", "Email", "Cloud servers", "Social", "Other"});
    public static final int $stable = 8;

    private VaultCategories() {
    }

    public final List<String> getDefaults() {
        return defaults;
    }

    public final List<String> getDefaultsEn() {
        return defaultsEn;
    }
}
