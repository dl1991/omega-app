package com.openminis.app.mibot.plugins;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/plugins/ConvState;", "", "zh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getZh", "()Ljava/lang/String;", "OK", "PARTIAL", "FAIL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ConvState {
    OK("已转换可用"),
    PARTIAL("部分可用"),
    FAIL("无法转换");

    private final String zh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    ConvState(String zh) {
        this.zh = zh;
    }

    public static EnumEntries<ConvState> getEntries() {
        return $ENTRIES;
    }

    public final String getZh() {
        return this.zh;
    }
}
