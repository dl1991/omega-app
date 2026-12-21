package com.openminis.app.mikova.wechat;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeChatBridgeService.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mikova/wechat/WeChatPrefs;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "v", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "", "", "whitelist", "getWhitelist", "()Ljava/util/Set;", "setWhitelist", "(Ljava/util/Set;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeChatPrefs {
    public static final int $stable = 8;
    private final SharedPreferences sp;

    public WeChatPrefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sp = context.getApplicationContext().getSharedPreferences("mikova_wechat", 0);
    }

    public final boolean getEnabled() {
        return this.sp.getBoolean("enabled", false);
    }

    public final void setEnabled(boolean v) {
        this.sp.edit().putBoolean("enabled", v).apply();
    }

    public final Set<String> getWhitelist() {
        Set<String> stringSet = this.sp.getStringSet("whitelist", SetsKt.emptySet());
        return stringSet == null ? SetsKt.emptySet() : stringSet;
    }

    public final void setWhitelist(Set<String> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.sp.edit().putStringSet("whitelist", v).apply();
    }
}
