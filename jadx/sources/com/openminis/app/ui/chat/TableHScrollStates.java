package com.openminis.app.ui.chat;

import androidx.compose.foundation.ScrollState;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/TableHScrollStates;", "", "<init>", "()V", "MAX_ENTRIES", "", "states", "com/openminis/app/ui/chat/TableHScrollStates$states$1", "Lcom/openminis/app/ui/chat/TableHScrollStates$states$1;", "stateFor", "Landroidx/compose/foundation/ScrollState;", "key", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TableHScrollStates {
    public static final int $stable = 0;
    private static final int MAX_ENTRIES = 64;
    public static final TableHScrollStates INSTANCE = new TableHScrollStates();
    private static final TableHScrollStates$states$1 states = new LinkedHashMap<String, ScrollState>() { // from class: com.openminis.app.ui.chat.TableHScrollStates$states$1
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

        public /* bridge */ boolean containsValue(ScrollState p0) {
            return super.containsValue((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object value) {
            if (value instanceof ScrollState) {
                return containsValue((ScrollState) value);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, ScrollState>> entrySet() {
            return getEntries();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ ScrollState get(Object key) {
            if (key instanceof String) {
                return get((String) key);
            }
            return null;
        }

        public /* bridge */ ScrollState get(String p0) {
            return (ScrollState) super.get((Object) p0);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object key) {
            if (key instanceof String) {
                return get((String) key);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, ScrollState>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public final /* bridge */ ScrollState getOrDefault(Object key, ScrollState defaultValue) {
            return !(key instanceof String) ? defaultValue : getOrDefault((String) key, defaultValue);
        }

        public /* bridge */ ScrollState getOrDefault(String p0, ScrollState p1) {
            return (ScrollState) super.getOrDefault((Object) p0, p1);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
            return !(key instanceof String) ? defaultValue : getOrDefault((String) key, (ScrollState) defaultValue);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<ScrollState> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ ScrollState remove(Object key) {
            if (key instanceof String) {
                return remove((String) key);
            }
            return null;
        }

        public /* bridge */ ScrollState remove(String p0) {
            return (ScrollState) super.remove((Object) p0);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object key) {
            if (key instanceof String) {
                return remove((String) key);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object key, Object value) {
            if ((key instanceof String) && (value instanceof ScrollState)) {
                return remove((String) key, (ScrollState) value);
            }
            return false;
        }

        public /* bridge */ boolean remove(String p0, ScrollState p1) {
            return super.remove((Object) p0, (Object) p1);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<ScrollState> values() {
            return getValues();
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, ScrollState> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            return size() > 64;
        }
    };

    private TableHScrollStates() {
    }

    public final ScrollState stateFor(String key) {
        ScrollState scrollState;
        ScrollState scrollState2;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (states) {
            Map $this$getOrPut$iv = states;
            ScrollState scrollState3 = $this$getOrPut$iv.get(key);
            if (scrollState3 == null) {
                scrollState = new ScrollState(0);
                $this$getOrPut$iv.put(key, scrollState);
            } else {
                scrollState = scrollState3;
            }
            scrollState2 = scrollState;
        }
        return scrollState2;
    }
}
