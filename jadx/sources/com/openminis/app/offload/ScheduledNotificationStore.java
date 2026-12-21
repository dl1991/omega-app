package com.openminis.app.offload;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledNotificationStore.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u000bR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/offload/ScheduledNotificationStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "add", "", "entry", "Lorg/json/JSONObject;", "remove", "", "id", "", "clear", "get", "loadAll", "Lorg/json/JSONArray;", "sweepExpired", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledNotificationStore {
    private static final String KEY = "scheduled";
    private static final String PREFS = "minis_scheduled_notifications";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public ScheduledNotificationStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS, 0);
    }

    public final void add(JSONObject entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        JSONArray list = loadAll();
        list.put(entry);
        this.prefs.edit().putString(KEY, list.toString()).apply();
    }

    public final boolean remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONArray list = loadAll();
        int length = list.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(list.getJSONObject(i).optString("id"), id)) {
                list.remove(i);
                this.prefs.edit().putString(KEY, list.toString()).apply();
                return true;
            }
        }
        return false;
    }

    public final void clear() {
        this.prefs.edit().remove(KEY).apply();
    }

    public final JSONObject get(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONArray list = loadAll();
        int length = list.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = list.getJSONObject(i);
            if (Intrinsics.areEqual(o.optString("id"), id)) {
                return o;
            }
        }
        return null;
    }

    public final JSONArray loadAll() {
        String raw = this.prefs.getString(KEY, null);
        if (raw == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(raw);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public final void sweepExpired() throws JSONException {
        JSONArray list = loadAll();
        long now = System.currentTimeMillis();
        JSONArray kept = new JSONArray();
        boolean dropped = false;
        int length = list.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = list.getJSONObject(i);
            if (o.optLong("trigger_at_ms", Long.MAX_VALUE) > now) {
                kept.put(o);
            } else {
                dropped = true;
            }
        }
        if (dropped) {
            this.prefs.edit().putString(KEY, kept.toString()).apply();
        }
    }
}
