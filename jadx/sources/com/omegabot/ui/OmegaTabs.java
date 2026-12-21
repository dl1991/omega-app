package com.omegabot.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/omegabot/ui/OmegaTabs;", "", "<init>", "()V", "CHAT", "", "TASKS", "DEVICES", "ME", "items", "", "Lcom/omegabot/ui/OmegaTabItem;", "getItems", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaTabs {
    public static final int CHAT = 0;
    public static final int DEVICES = 2;
    public static final int ME = 3;
    public static final int TASKS = 1;
    public static final OmegaTabs INSTANCE = new OmegaTabs();
    private static final List<OmegaTabItem> items = CollectionsKt.listOf((Object[]) new OmegaTabItem[]{new OmegaTabItem("对话", OmegaIcons.INSTANCE.getChat()), new OmegaTabItem("任务", OmegaIcons.INSTANCE.getTasks()), new OmegaTabItem("设备", OmegaIcons.INSTANCE.getDevices()), new OmegaTabItem("我的", OmegaIcons.INSTANCE.getMe())});
    public static final int $stable = 8;

    private OmegaTabs() {
    }

    public final List<OmegaTabItem> getItems() {
        return items;
    }
}
