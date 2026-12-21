package com.openminis.app.ui.chat;

import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolDurationWire.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/ToolDurationWire;", "", "<init>", "()V", "KEY", "", "snapshotField", "durationMs", "", "(Ljava/lang/Long;)Ljava/lang/String;", "restoreMs", "value", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolDurationWire {
    public static final int $stable = 0;
    public static final ToolDurationWire INSTANCE = new ToolDurationWire();
    public static final String KEY = "duration";

    private ToolDurationWire() {
    }

    public final String snapshotField(Long durationMs) {
        if (durationMs == null || durationMs.longValue() <= 0) {
            return "";
        }
        return ",\"duration\":" + (durationMs.longValue() / 1000.0d);
    }

    public final long restoreMs(JSONObject value) {
        JSONObject snapshot;
        if (value == null || (snapshot = value.optJSONObject("snapshot")) == null || !snapshot.has(KEY) || snapshot.isNull(KEY)) {
            return 0L;
        }
        double seconds = snapshot.optDouble(KEY, Double.NaN);
        if (Double.isNaN(seconds) || Double.isInfinite(seconds) || seconds <= 0.0d) {
            return 0L;
        }
        return Math.round(((double) 1000) * seconds);
    }
}
