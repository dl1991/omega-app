package com.openminis.app.mibot.plugins;

import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginPerms;", "", "<init>", "()V", "all", "", "Lkotlin/Pair;", "", "getAll", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginPerms {
    public static final PluginPerms INSTANCE = new PluginPerms();
    private static final List<Pair<String, String>> all = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Routes.NETWORK, "网络"), TuplesKt.to("files", "文件"), TuplesKt.to("notify", "通知"), TuplesKt.to("overlay", "悬浮窗"), TuplesKt.to("control", "无障碍/虚拟屏操控"), TuplesKt.to("accounts", "账号读取")});
    public static final int $stable = 8;

    private PluginPerms() {
    }

    public final List<Pair<String, String>> getAll() {
        return all;
    }
}
