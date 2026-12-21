package com.openminis.app.mibot.plugins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginStatus;", "", "zh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getZh", "()Ljava/lang/String;", "PREPARING", DebugCoroutineInfoImplKt.RUNNING, "STOPPED", "IDLE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PluginStatus {
    PREPARING("准备中"),
    RUNNING("运行中"),
    STOPPED("已停止"),
    IDLE("已安装 · 未运行");

    private final String zh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    PluginStatus(String zh) {
        this.zh = zh;
    }

    public static EnumEntries<PluginStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getZh() {
        return this.zh;
    }
}
