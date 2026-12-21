package com.openminis.app.mibot.plugins;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: DshToolPolicy.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003`\u0004J$\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0018\u00010\bH\u0014¨\u0006\t"}, d2 = {"com/openminis/app/mibot/plugins/DshToolPolicy$RunMemory$runs$1", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshToolPolicy$RunMemory$runs$1 extends LinkedHashMap<String, Set<String>> {
    final /* synthetic */ DshToolPolicy.RunMemory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DshToolPolicy$RunMemory$runs$1(DshToolPolicy.RunMemory $receiver) {
        super(16, 0.75f, true);
        this.this$0 = $receiver;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object key) {
        if (key instanceof String) {
            return containsKey((String) key);
        }
        return false;
    }

    public /* bridge */ boolean containsKey(String p0) {
        return super.containsKey((Object) p0);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object value) {
        if (TypeIntrinsics.isMutableSet(value)) {
            return containsValue((Set<String>) value);
        }
        return false;
    }

    public /* bridge */ boolean containsValue(Set<String> set) {
        return super.containsValue((Object) set);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Set<String>>> entrySet() {
        return getEntries();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object key) {
        if (key instanceof String) {
            return get((String) key);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> get(Object key) {
        if (key instanceof String) {
            return get((String) key);
        }
        return null;
    }

    public /* bridge */ Set<String> get(String p0) {
        return (Set) super.get((Object) p0);
    }

    public /* bridge */ Set<Map.Entry<String, Set<String>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
        return !(key instanceof String) ? defaultValue : getOrDefault((String) key, (Set<String>) defaultValue);
    }

    public final /* bridge */ Set getOrDefault(Object key, Set defaultValue) {
        return !(key instanceof String) ? defaultValue : getOrDefault((String) key, (Set<String>) defaultValue);
    }

    public /* bridge */ Set<String> getOrDefault(String p0, Set<String> set) {
        return (Set) super.getOrDefault((Object) p0, set);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Set<String>> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object key) {
        if (key instanceof String) {
            return remove((String) key);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> remove(Object key) {
        if (key instanceof String) {
            return remove((String) key);
        }
        return null;
    }

    public /* bridge */ Set<String> remove(String p0) {
        return (Set) super.remove((Object) p0);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object key, Object value) {
        if ((key instanceof String) && TypeIntrinsics.isMutableSet(value)) {
            return remove((String) key, (Set<String>) value);
        }
        return false;
    }

    public /* bridge */ boolean remove(String p0, Set<String> set) {
        return super.remove((Object) p0, (Object) set);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Set<String>> values() {
        return getValues();
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, Set<String>> eldest) {
        return size() > this.this$0.maxRuns;
    }
}
