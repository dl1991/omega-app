package com.openminis.app.service;

import android.content.Context;
import android.os.SystemClock;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OAuthWaitKeepAlive.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\r\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\"J\r\u0010#\u001a\u00020\u0007H\u0000¢\u0006\u0002\b$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/openminis/app/service/OAuthWaitKeepAlive;", "", "<init>", "()V", "TAG", "", "MAX_HOLD_MS", "", "lock", "flows", "Lcom/openminis/app/service/OAuthWaitFlows;", "_active", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "active", "Lkotlinx/coroutines/flow/StateFlow;", "getActive", "()Lkotlinx/coroutines/flow/StateFlow;", "appContext", "Landroid/content/Context;", "seq", "install", "", "context", "begin", HelperHandoff.KEY_REASON, "end", "id", "prune", "prune$app_githubDebug", "nextDeadline", "nextDeadline$app_githubDebug", "()Ljava/lang/Long;", "clear", "clear$app_githubDebug", MainScreenWatch.KEY_NOW, "now$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthWaitKeepAlive {
    public static final long MAX_HOLD_MS = 300000;
    private static final String TAG = "OAuthWait";
    private static volatile Context appContext;
    private static int seq;
    public static final OAuthWaitKeepAlive INSTANCE = new OAuthWaitKeepAlive();
    private static final Object lock = new Object();
    private static final OAuthWaitFlows flows = new OAuthWaitFlows(300000);
    private static final MutableStateFlow<Integer> _active = StateFlowKt.MutableStateFlow(0);
    private static final StateFlow<Integer> active = FlowKt.asStateFlow(_active);
    public static final int $stable = 8;

    private OAuthWaitKeepAlive() {
    }

    public final StateFlow<Integer> getActive() {
        return active;
    }

    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
    }

    public final String begin(String reason) {
        Pair pair;
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (lock) {
            seq++;
            String id = "w" + seq;
            Integer numValueOf = Integer.valueOf(flows.add(id, reason + "#" + id, INSTANCE.now$app_githubDebug()));
            int it = numValueOf.intValue();
            _active.setValue(Integer.valueOf(it));
            pair = TuplesKt.to(id, numValueOf);
        }
        String id2 = (String) pair.component1();
        int n = ((Number) pair.component2()).intValue();
        AppLogger.INSTANCE.info(TAG, "[OAuthWait] start reason=" + reason + " id=" + id2 + " active=" + n);
        Context ctx = appContext;
        if (ctx == null) {
            AppLogger.INSTANCE.warning(TAG, "[OAuthWait] not installed - no keep-alive for id=" + id2);
        } else {
            OAuthWaitService.INSTANCE.start(ctx);
        }
        return id2;
    }

    public final void end(String id, String reason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (lock) {
            if (flows.remove(id)) {
                int it = flows.getCount();
                _active.setValue(Integer.valueOf(it));
                AppLogger.INSTANCE.info(TAG, "[OAuthWait] stop reason=" + reason + " id=" + id + " active=" + it);
            }
        }
    }

    public final int prune$app_githubDebug() {
        Pair pair;
        synchronized (lock) {
            List<String> listPrune = flows.prune(INSTANCE.now$app_githubDebug());
            Integer numValueOf = Integer.valueOf(flows.getCount());
            int it = numValueOf.intValue();
            _active.setValue(Integer.valueOf(it));
            pair = TuplesKt.to(listPrune, numValueOf);
        }
        List<String> expired = (List) pair.component1();
        int n = ((Number) pair.component2()).intValue();
        for (String r : expired) {
            AppLogger.INSTANCE.warning(TAG, "[OAuthWait] stop reason=deadline(300s) flow=" + r + " active=" + n);
        }
        return n;
    }

    public final Long nextDeadline$app_githubDebug() {
        Long lNextDeadline;
        synchronized (lock) {
            lNextDeadline = flows.nextDeadline();
        }
        return lNextDeadline;
    }

    public final void clear$app_githubDebug(String reason) {
        int dropped;
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (lock) {
            dropped = flows.clear();
            _active.setValue(0);
        }
        if (dropped > 0) {
            AppLogger.INSTANCE.info(TAG, "[OAuthWait] stop reason=" + reason + " dropped=" + dropped + " active=0");
        }
    }

    public final long now$app_githubDebug() {
        return SystemClock.elapsedRealtime();
    }
}
