package com.openminis.app.diagnostics;

import android.util.Log;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamJitterProbe.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH\u0007J0\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000RB\u0010\u0016\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u00180\u0017j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/diagnostics/StreamJitterProbe;", "", "<init>", "()V", "TAG", "", "publish", "", "kind", "len", "", "scroll", "source", "idx", "flatten", "ms", "", "frozenReused", "", "frozen", "live", "streamEmpty", "expCache", "Ljava/util/HashMap;", "Lkotlin/Pair;", "Lkotlin/collections/HashMap;", "experiment", "key", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamJitterProbe {
    private static final String TAG = "JitterProbe";
    public static final StreamJitterProbe INSTANCE = new StreamJitterProbe();
    private static final HashMap<String, Pair<Long, String>> expCache = new HashMap<>();
    public static final int $stable = 8;

    private StreamJitterProbe() {
    }

    @JvmStatic
    public static final void publish(String kind, int len) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Log.d(TAG, kind + " len=" + len + " mono=" + System.nanoTime());
    }

    @JvmStatic
    public static final void scroll(String source, int idx) {
        Intrinsics.checkNotNullParameter(source, "source");
        Log.d(TAG, "scroll src=" + source + " idx=" + idx + " mono=" + System.nanoTime());
    }

    @JvmStatic
    public static final void flatten(long ms, boolean frozenReused, int frozen, int live, boolean streamEmpty) {
        Log.d(TAG, "flatten ms=" + ms + " frozenReused=" + frozenReused + " frozen=" + frozen + " live=" + live + " streamEmpty=" + streamEmpty + " mono=" + System.nanoTime());
    }

    @JvmStatic
    public static final String experiment(String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        long now = System.nanoTime();
        synchronized (expCache) {
            Pair<Long, String> pair = expCache.get(key);
            if (pair != null) {
                long t = pair.component1().longValue();
                String strComponent2 = pair.component2();
                if (now - t < 1000000000) {
                    return strComponent2;
                }
            }
            StreamJitterProbe streamJitterProbe = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "debug.minis." + key, "");
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
                objM13175constructorimpl = Result.m13175constructorimpl((String) objInvoke);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = "";
            }
            String v = (String) objM13175constructorimpl;
            expCache.put(key, TuplesKt.to(Long.valueOf(now), v));
            return v;
        }
    }
}
