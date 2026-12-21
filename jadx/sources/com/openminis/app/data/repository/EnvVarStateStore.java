package com.openminis.app.data.repository;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.BlobChunks;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EnvVarStateStore.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002#$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u000bJ(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000bJ\u0014\u0010\u001e\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarStateStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "getFile", "()Ljava/io/File;", "states", "", "", "Lcom/openminis/app/data/repository/EnvVarStateStore$State;", "value", "", BlobChunks.UNREADABLE, "getUnreadable", "()Z", "isEnabled", "id", "state", "setEnabled", "", "key", "enabled", MainScreenWatch.KEY_NOW, "", "renamed", "newKey", "remove", "prune", "liveIds", "", "load", "save", "State", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvVarStateStore {
    public static final String FILE_NAME = "env-vars-state.json";
    private final File dir;
    private Map<String, State> states;
    private boolean unreadable;
    public static final int $stable = 8;

    public EnvVarStateStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.states = new LinkedHashMap();
        load();
    }

    /* JADX INFO: compiled from: EnvVarStateStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarStateStore$State;", "", "key", "", "enabled", "", "enabledUpdatedAt", "", "<init>", "(Ljava/lang/String;ZJ)V", "getKey", "()Ljava/lang/String;", "getEnabled", "()Z", "getEnabledUpdatedAt", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final boolean enabled;
        private final long enabledUpdatedAt;
        private final String key;

        public static /* synthetic */ State copy$default(State state, String str, boolean z, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = state.key;
            }
            if ((i & 2) != 0) {
                z = state.enabled;
            }
            if ((i & 4) != 0) {
                j = state.enabledUpdatedAt;
            }
            return state.copy(str, z, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getEnabledUpdatedAt() {
            return this.enabledUpdatedAt;
        }

        public final State copy(String key, boolean enabled, long enabledUpdatedAt) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new State(key, enabled, enabledUpdatedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.key, state.key) && this.enabled == state.enabled && this.enabledUpdatedAt == state.enabledUpdatedAt;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + Long.hashCode(this.enabledUpdatedAt);
        }

        public String toString() {
            return "State(key=" + this.key + ", enabled=" + this.enabled + ", enabledUpdatedAt=" + this.enabledUpdatedAt + ")";
        }

        public State(String key, boolean enabled, long enabledUpdatedAt) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.enabled = enabled;
            this.enabledUpdatedAt = enabledUpdatedAt;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getEnabledUpdatedAt() {
            return this.enabledUpdatedAt;
        }

        public final String getKey() {
            return this.key;
        }
    }

    private final File getFile() {
        return new File(this.dir, FILE_NAME);
    }

    public final boolean getUnreadable() {
        return this.unreadable;
    }

    public final boolean isEnabled(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        State state = this.states.get(id);
        if (state != null) {
            return state.getEnabled();
        }
        return true;
    }

    public final State state(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.states.get(id);
    }

    public static /* synthetic */ void setEnabled$default(EnvVarStateStore envVarStateStore, String str, String str2, boolean z, long j, int i, Object obj) throws JSONException {
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        envVarStateStore.setEnabled(str, str2, z, j);
    }

    public final void setEnabled(String id, String key, boolean enabled, long now) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        State previous = this.states.get(id);
        long stamp = (previous == null || now > previous.getEnabledUpdatedAt()) ? now : previous.getEnabledUpdatedAt() + 1;
        this.states.put(id, new State(key, enabled, stamp));
        save();
    }

    public final void renamed(String id, String newKey) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        State s = this.states.get(id);
        if (s == null || Intrinsics.areEqual(s.getKey(), newKey)) {
            return;
        }
        this.states.put(id, State.copy$default(s, newKey, false, 0L, 6, null));
        save();
    }

    public final void remove(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.states.remove(id) != null) {
            save();
        }
    }

    public final void prune(Set<String> liveIds) throws JSONException {
        Intrinsics.checkNotNullParameter(liveIds, "liveIds");
        if (this.unreadable) {
            return;
        }
        int before = this.states.size();
        this.states.keySet().retainAll(liveIds);
        if (this.states.size() != before) {
            save();
        }
    }

    private final void load() {
        File f = getFile();
        if (f.exists()) {
            try {
                JSONObject root = new JSONObject(FilesKt.readText$default(f, null, 1, null));
                JSONObject obj = root.optJSONObject("states");
                if (obj == null) {
                    obj = new JSONObject();
                }
                LinkedHashMap loaded = new LinkedHashMap();
                Iterator<String> itKeys = obj.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String id = itKeys.next();
                    JSONObject s = obj.optJSONObject(id);
                    if (s != null) {
                        String strOptString = s.optString("key", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        loaded.put(id, new State(strOptString, s.optBoolean("enabled", true), s.optLong("enabledUpdatedAt", 0L)));
                    }
                }
                this.states = loaded;
            } catch (Exception e) {
                this.unreadable = true;
            }
        }
    }

    private final void save() throws JSONException {
        if (this.unreadable) {
            return;
        }
        JSONObject obj = new JSONObject();
        for (Map.Entry<String, State> entry : this.states.entrySet()) {
            String id = entry.getKey();
            State s = entry.getValue();
            JSONObject $this$save_u24lambda_u240 = new JSONObject();
            $this$save_u24lambda_u240.put("key", s.getKey());
            $this$save_u24lambda_u240.put("enabled", s.getEnabled());
            $this$save_u24lambda_u240.put("enabledUpdatedAt", s.getEnabledUpdatedAt());
            Unit unit = Unit.INSTANCE;
            obj.put(id, $this$save_u24lambda_u240);
        }
        JSONObject root = new JSONObject();
        root.put("version", 1);
        root.put("states", obj);
        File tmp = new File(this.dir, "env-vars-state.json.tmp");
        String string = root.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(tmp, string, null, 2, null);
        if (!tmp.renameTo(getFile())) {
            File file = getFile();
            String string2 = root.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            FilesKt.writeText$default(file, string2, null, 2, null);
            tmp.delete();
        }
    }
}
