package com.openminis.app.ui.glass;

import androidx.work.WorkRequest;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: RecentItems.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/glass/GlassDemo;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "items", "", "Lcom/openminis/app/ui/glass/RecentItem;", MainScreenWatch.KEY_NOW, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassDemo {
    private static volatile boolean enabled;
    public static final GlassDemo INSTANCE = new GlassDemo();
    public static final int $stable = 8;

    private GlassDemo() {
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean z) {
        enabled = z;
    }

    public static /* synthetic */ List items$default(GlassDemo glassDemo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return glassDemo.items(j);
    }

    public final List<RecentItem> items(long now) {
        return CollectionsKt.listOf((Object[]) new RecentItem[]{new RecentItem.Chat("demo-1", "周末杭州两日行程", now - 300000, false, 8, null), new RecentItem.Group("demo-g1", "产品评审小组", now - 1320000, CollectionsKt.listOf((Object[]) new String[]{"Planner", "Critic", "Writer"})), new RecentItem.Chat("demo-2", "Kotlin 协程取消的坑", now - 7200000, false, 8, null), new RecentItem.Group("demo-g2", "小说写作工作室", now - WorkRequest.MAX_BACKOFF_MILLIS, CollectionsKt.listOf((Object[]) new String[]{"Muse", "Editor"})), new RecentItem.Chat("demo-3", "读书笔记：《置身事内》", now - 93600000, false, 8, null), new RecentItem.Chat("demo-4", "家里 NAS 备份方案", now - 180000000, false, 8, null)});
    }
}
