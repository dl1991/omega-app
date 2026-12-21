package com.openminis.app.browser;

import android.util.Log;
import com.openminis.app.mibot.module.ModuleCapability;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserTabPoolRegistry.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\b\u0010\u0010\u001a\u00020\rH\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u0007J\r\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPoolRegistry;", "", "<init>", "()V", "TAG", "", "GLOBAL_TAB_CAP", "", "pools", "", "Ljava/lang/ref/WeakReference;", "Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;", ModuleCapability.REGISTER, "", "pool", "unregister", "compactPools", "livePools", "", "totalLiveTabs", "requestSlot", "", "requester", "handleMemoryPressure", "resetForTests", "resetForTests$app_githubDebug", "RegistryPool", "TabInfo", "Victim", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserTabPoolRegistry {
    public static final int GLOBAL_TAB_CAP = 8;
    private static final String TAG = "BrowserTabPoolRegistry";
    public static final BrowserTabPoolRegistry INSTANCE = new BrowserTabPoolRegistry();
    private static final List<WeakReference<RegistryPool>> pools = new ArrayList();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BrowserTabPoolRegistry.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;", "", "registrySnapshot", "", "Lcom/openminis/app/browser/BrowserTabPoolRegistry$TabInfo;", "evictTabForRegistry", "", "id", "", "preemptTabForRegistry", "evictAllIdleForMemoryPressure", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RegistryPool {
        int evictAllIdleForMemoryPressure();

        void evictTabForRegistry(int id);

        void preemptTabForRegistry(int id);

        List<TabInfo> registrySnapshot();
    }

    private BrowserTabPoolRegistry() {
    }

    /* JADX INFO: compiled from: BrowserTabPoolRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPoolRegistry$TabInfo;", "", "id", "", "inUse", "", "lastActivityDate", "Ljava/util/Date;", "<init>", "(IZLjava/util/Date;)V", "getId", "()I", "getInUse", "()Z", "getLastActivityDate", "()Ljava/util/Date;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TabInfo {
        public static final int $stable = 8;
        private final int id;
        private final boolean inUse;
        private final Date lastActivityDate;

        public static /* synthetic */ TabInfo copy$default(TabInfo tabInfo, int i, boolean z, Date date, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tabInfo.id;
            }
            if ((i2 & 2) != 0) {
                z = tabInfo.inUse;
            }
            if ((i2 & 4) != 0) {
                date = tabInfo.lastActivityDate;
            }
            return tabInfo.copy(i, z, date);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getInUse() {
            return this.inUse;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Date getLastActivityDate() {
            return this.lastActivityDate;
        }

        public final TabInfo copy(int id, boolean inUse, Date lastActivityDate) {
            Intrinsics.checkNotNullParameter(lastActivityDate, "lastActivityDate");
            return new TabInfo(id, inUse, lastActivityDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabInfo)) {
                return false;
            }
            TabInfo tabInfo = (TabInfo) other;
            return this.id == tabInfo.id && this.inUse == tabInfo.inUse && Intrinsics.areEqual(this.lastActivityDate, tabInfo.lastActivityDate);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.inUse)) * 31) + this.lastActivityDate.hashCode();
        }

        public String toString() {
            return "TabInfo(id=" + this.id + ", inUse=" + this.inUse + ", lastActivityDate=" + this.lastActivityDate + ")";
        }

        public TabInfo(int id, boolean inUse, Date lastActivityDate) {
            Intrinsics.checkNotNullParameter(lastActivityDate, "lastActivityDate");
            this.id = id;
            this.inUse = inUse;
            this.lastActivityDate = lastActivityDate;
        }

        public final int getId() {
            return this.id;
        }

        public final boolean getInUse() {
            return this.inUse;
        }

        public final Date getLastActivityDate() {
            return this.lastActivityDate;
        }
    }

    public final void register(RegistryPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        compactPools();
        Iterable $this$none$iv = pools;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                WeakReference it = (WeakReference) element$iv;
                if (it.get() == pool) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            pools.add(new WeakReference<>(pool));
            Log.i(TAG, "Registered pool (" + pools.size() + " live)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unregister$lambda$1(RegistryPool $pool, WeakReference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get() == $pool || it.get() == null;
    }

    public final void unregister(final RegistryPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        CollectionsKt.removeAll((List) pools, new Function1() { // from class: com.openminis.app.browser.BrowserTabPoolRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrowserTabPoolRegistry.unregister$lambda$1(pool, (WeakReference) obj));
            }
        });
    }

    private final void compactPools() {
        CollectionsKt.removeAll((List) pools, new Function1() { // from class: com.openminis.app.browser.BrowserTabPoolRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrowserTabPoolRegistry.compactPools$lambda$2((WeakReference) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean compactPools$lambda$2(WeakReference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.get() == null;
    }

    private final List<RegistryPool> livePools() {
        compactPools();
        Iterable $this$mapNotNull$iv = pools;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            WeakReference it = (WeakReference) element$iv$iv$iv;
            RegistryPool registryPool = (RegistryPool) it.get();
            if (registryPool != null) {
                destination$iv$iv.add(registryPool);
            }
        }
        return (List) destination$iv$iv;
    }

    public final int totalLiveTabs() {
        int size = 0;
        for (RegistryPool it : livePools()) {
            size += it.registrySnapshot().size();
        }
        return size;
    }

    public final boolean requestSlot(RegistryPool requester) {
        Intrinsics.checkNotNullParameter(requester, "requester");
        List<RegistryPool> listLivePools = livePools();
        int size = 0;
        for (RegistryPool it : listLivePools) {
            size += it.registrySnapshot().size();
        }
        if (size < 8) {
            return true;
        }
        long now = System.currentTimeMillis();
        Victim idleVictim = null;
        Victim busyVictim = null;
        for (RegistryPool pool : listLivePools) {
            if (pool != requester) {
                for (TabInfo tab : pool.registrySnapshot()) {
                    long idleFor = now - tab.getLastActivityDate().getTime();
                    if (!tab.getInUse()) {
                        if (idleVictim == null || idleFor > idleVictim.getIdleForMs()) {
                            idleVictim = new Victim(pool, tab.getId(), idleFor);
                        }
                    } else if (busyVictim == null || idleFor > busyVictim.getIdleForMs()) {
                        busyVictim = new Victim(pool, tab.getId(), idleFor);
                    }
                }
            }
        }
        if (idleVictim != null) {
            Victim v = idleVictim;
            Log.i(TAG, "Global cap (8) reached — evicting idle tab " + v.getTabId() + " from a sibling pool (idle " + (v.getIdleForMs() / ((long) 1000)) + "s)");
            v.getPool().evictTabForRegistry(v.getTabId());
            return true;
        }
        if (busyVictim != null) {
            Victim v2 = busyVictim;
            Log.i(TAG, "Global cap (8) reached with no idle siblings — preempting in-use tab " + v2.getTabId() + " (idle " + (v2.getIdleForMs() / ((long) 1000)) + "s)");
            v2.getPool().preemptTabForRegistry(v2.getTabId());
            return true;
        }
        Log.i(TAG, "Global cap (8) reached and no sibling tabs to reclaim — denying");
        return false;
    }

    /* JADX INFO: compiled from: BrowserTabPoolRegistry.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/browser/BrowserTabPoolRegistry$Victim;", "", "pool", "Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;", "tabId", "", "idleForMs", "", "<init>", "(Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;IJ)V", "getPool", "()Lcom/openminis/app/browser/BrowserTabPoolRegistry$RegistryPool;", "getTabId", "()I", "getIdleForMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Victim {
        private final long idleForMs;
        private final RegistryPool pool;
        private final int tabId;

        public static /* synthetic */ Victim copy$default(Victim victim, RegistryPool registryPool, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                registryPool = victim.pool;
            }
            if ((i2 & 2) != 0) {
                i = victim.tabId;
            }
            if ((i2 & 4) != 0) {
                j = victim.idleForMs;
            }
            return victim.copy(registryPool, i, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RegistryPool getPool() {
            return this.pool;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTabId() {
            return this.tabId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getIdleForMs() {
            return this.idleForMs;
        }

        public final Victim copy(RegistryPool pool, int tabId, long idleForMs) {
            Intrinsics.checkNotNullParameter(pool, "pool");
            return new Victim(pool, tabId, idleForMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Victim)) {
                return false;
            }
            Victim victim = (Victim) other;
            return Intrinsics.areEqual(this.pool, victim.pool) && this.tabId == victim.tabId && this.idleForMs == victim.idleForMs;
        }

        public int hashCode() {
            return (((this.pool.hashCode() * 31) + Integer.hashCode(this.tabId)) * 31) + Long.hashCode(this.idleForMs);
        }

        public String toString() {
            return "Victim(pool=" + this.pool + ", tabId=" + this.tabId + ", idleForMs=" + this.idleForMs + ")";
        }

        public Victim(RegistryPool pool, int tabId, long idleForMs) {
            Intrinsics.checkNotNullParameter(pool, "pool");
            this.pool = pool;
            this.tabId = tabId;
            this.idleForMs = idleForMs;
        }

        public final long getIdleForMs() {
            return this.idleForMs;
        }

        public final RegistryPool getPool() {
            return this.pool;
        }

        public final int getTabId() {
            return this.tabId;
        }
    }

    public final int handleMemoryPressure() {
        List<RegistryPool> listLivePools = livePools();
        int iEvictAllIdleForMemoryPressure = 0;
        for (RegistryPool it : listLivePools) {
            iEvictAllIdleForMemoryPressure += it.evictAllIdleForMemoryPressure();
        }
        int evicted = iEvictAllIdleForMemoryPressure;
        if (evicted > 0) {
            Log.i(TAG, "Memory pressure — evicted " + evicted + " idle tab(s) across " + listLivePools.size() + " pool(s)");
        }
        return evicted;
    }

    public final void resetForTests$app_githubDebug() {
        pools.clear();
    }
}
