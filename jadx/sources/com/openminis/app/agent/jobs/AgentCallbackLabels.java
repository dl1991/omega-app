package com.openminis.app.agent.jobs;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.R;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentCallback.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentCallbackLabels;", "", "<init>", "()V", "result", "", "getResult", "()Ljava/lang/String;", "setResult", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "setProgress", "scheduled", "getScheduled", "setScheduled", NotificationCompat.CATEGORY_STATUS, "", "getStatus", "()Ljava/util/Map;", "setStatus", "(Ljava/util/Map;)V", "install", "", "context", "Landroid/content/Context;", "localizedStatus", "s", "previewLine", "cb", "Lcom/openminis/app/agent/jobs/AgentCallback;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentCallbackLabels {
    public static final AgentCallbackLabels INSTANCE = new AgentCallbackLabels();
    private static volatile String result = "Agent result";
    private static volatile String progress = "Agent progress";
    private static volatile String scheduled = "Scheduled task";
    private static volatile Map<String, String> status = MapsKt.emptyMap();
    public static final int $stable = 8;

    private AgentCallbackLabels() {
    }

    public final String getResult() {
        return result;
    }

    public final void setResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        result = str;
    }

    public final String getProgress() {
        return progress;
    }

    public final void setProgress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        progress = str;
    }

    public final String getScheduled() {
        return scheduled;
    }

    public final void setScheduled(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        scheduled = str;
    }

    public final Map<String, String> getStatus() {
        return status;
    }

    public final void setStatus(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        status = map;
    }

    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources r = context.getApplicationContext().getResources();
        result = r.getString(R.string.agent_callback_result);
        progress = r.getString(R.string.agent_callback_progress);
        scheduled = r.getString(R.string.scheduled_card_label);
        status = MapsKt.mapOf(TuplesKt.to("running", r.getString(R.string.helper_status_running)), TuplesKt.to("done", r.getString(R.string.helper_status_completed)), TuplesKt.to(RemoteStatus.CANCELLED, r.getString(R.string.helper_status_cancelled)), TuplesKt.to("timeout", r.getString(R.string.helper_status_timeout)), TuplesKt.to("failed", r.getString(R.string.helper_status_failed)), TuplesKt.to("rejected", r.getString(R.string.helper_status_rejected)));
    }

    public final String localizedStatus(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String str = status.get(s);
        return str == null ? s : str;
    }

    public final String previewLine(AgentCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        return (cb.getKind() == AgentCallback.Kind.FINISHED ? result : progress) + ScheduledTaskDetailModel.CARD_SEPARATOR + cb.getTitle() + ScheduledTaskDetailModel.CARD_SEPARATOR + localizedStatus(cb.getStatus());
    }
}
