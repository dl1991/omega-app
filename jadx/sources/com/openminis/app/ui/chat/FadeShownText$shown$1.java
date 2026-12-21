package com.openminis.app.ui.chat;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003`\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\bH\u0014¨\u0006\t"}, d2 = {"com/openminis/app/ui/chat/FadeShownText$shown$1", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FadeShownText$shown$1 extends LinkedHashMap<String, ArrayDeque<String>> {
    FadeShownText$shown$1() {
        super(16, 0.75f, true);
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
        if (value instanceof ArrayDeque) {
            return containsValue((ArrayDeque<String>) value);
        }
        return false;
    }

    public /* bridge */ boolean containsValue(ArrayDeque<String> arrayDeque) {
        return super.containsValue((Object) arrayDeque);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, ArrayDeque<String>>> entrySet() {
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
    public final /* bridge */ ArrayDeque<String> get(Object key) {
        if (key instanceof String) {
            return get((String) key);
        }
        return null;
    }

    public /* bridge */ ArrayDeque<String> get(String p0) {
        return (ArrayDeque) super.get((Object) p0);
    }

    public /* bridge */ Set<Map.Entry<String, ArrayDeque<String>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
        return !(key instanceof String) ? defaultValue : getOrDefault((String) key, (ArrayDeque<String>) defaultValue);
    }

    public final /* bridge */ ArrayDeque getOrDefault(Object key, ArrayDeque defaultValue) {
        return !(key instanceof String) ? defaultValue : getOrDefault((String) key, (ArrayDeque<String>) defaultValue);
    }

    public /* bridge */ ArrayDeque<String> getOrDefault(String p0, ArrayDeque<String> arrayDeque) {
        return (ArrayDeque) super.getOrDefault((Object) p0, arrayDeque);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<ArrayDeque<String>> getValues() {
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
    public final /* bridge */ ArrayDeque<String> remove(Object key) {
        if (key instanceof String) {
            return remove((String) key);
        }
        return null;
    }

    public /* bridge */ ArrayDeque<String> remove(String p0) {
        return (ArrayDeque) super.remove((Object) p0);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object key, Object value) {
        if ((key instanceof String) && (value instanceof ArrayDeque)) {
            return remove((String) key, (ArrayDeque<String>) value);
        }
        return false;
    }

    public /* bridge */ boolean remove(String p0, ArrayDeque<String> arrayDeque) {
        return super.remove((Object) p0, (Object) arrayDeque);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<ArrayDeque<String>> values() {
        return getValues();
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, ArrayDeque<String>> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        return size() > 64;
    }
}
