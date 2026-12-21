package com.openminis.app.mibot.plugins;

import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/plugins/MarketCache;", "", "<init>", "()V", "byName", "Ljava/util/HashMap;", "", "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "Lkotlin/collections/HashMap;", "getByName", "()Ljava/util/HashMap;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarketCache {
    public static final MarketCache INSTANCE = new MarketCache();
    private static final HashMap<String, MarketPlugin> byName = new HashMap<>();
    public static final int $stable = 8;

    private MarketCache() {
    }

    public final HashMap<String, MarketPlugin> getByName() {
        return byName;
    }
}
