package com.openminis.app.mibot.plugins;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginMarketNav;", "", "<init>", "()V", "pendingTab", "", "getPendingTab", "()Ljava/lang/String;", "setPendingTab", "(Ljava/lang/String;)V", "pendingSection", "getPendingSection", "setPendingSection", "tabAliases", "", "tabFor", "alias", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginMarketNav {
    private static volatile String pendingSection;
    private static volatile String pendingTab;
    public static final PluginMarketNav INSTANCE = new PluginMarketNav();
    private static final Map<String, String> tabAliases = MapsKt.mapOf(TuplesKt.to("workflow", "工作流"), TuplesKt.to("dev", "开发编程"), TuplesKt.to("knowledge", "知识管理"), TuplesKt.to("agent", "AI Agent"), TuplesKt.to("efficiency", "效率"), TuplesKt.to("fun", "娱乐"), TuplesKt.to("life", "生活"), TuplesKt.to("other", "其他"));
    public static final int $stable = 8;

    private PluginMarketNav() {
    }

    public final String getPendingTab() {
        return pendingTab;
    }

    public final void setPendingTab(String str) {
        pendingTab = str;
    }

    public final String getPendingSection() {
        return pendingSection;
    }

    public final void setPendingSection(String str) {
        pendingSection = str;
    }

    public final String tabFor(String alias) {
        if (alias != null) {
            String str = tabAliases.get(alias);
            if (str != null) {
                return str;
            }
            if (PluginCategories.INSTANCE.getTabs().contains(alias)) {
                return alias;
            }
            return null;
        }
        return null;
    }
}
