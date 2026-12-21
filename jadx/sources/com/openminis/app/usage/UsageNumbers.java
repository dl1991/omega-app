package com.openminis.app.usage;

import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: StoredUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0011\"\u00020\r¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/usage/UsageNumbers;", "", "<init>", "()V", "MAX_COUNT", "", "count", "v", "(Ljava/lang/Object;)Ljava/lang/Long;", "provider", "o", "Lorg/json/JSONObject;", "key", "", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;", "stored", "keys", "", "(Lorg/json/JSONObject;[Ljava/lang/String;)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageNumbers {
    public static final int $stable = 0;
    public static final UsageNumbers INSTANCE = new UsageNumbers();
    public static final long MAX_COUNT = 9007199254740991L;

    private UsageNumbers() {
    }

    public final Long count(Object v) {
        long jLongValue = 0;
        if ((v instanceof Integer) || (v instanceof Long) || (v instanceof Short) || (v instanceof Byte)) {
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type kotlin.Number");
            long it = ((Number) v).longValue();
            if (it >= 0 && it <= MAX_COUNT) {
                jLongValue = it;
            }
            return Long.valueOf(jLongValue);
        }
        if (v instanceof BigInteger) {
            if (((BigInteger) v).signum() >= 0 && ((BigInteger) v).compareTo(BigInteger.valueOf(MAX_COUNT)) <= 0) {
                jLongValue = ((BigInteger) v).longValue();
            }
            return Long.valueOf(jLongValue);
        }
        if (v instanceof BigDecimal) {
            if (((BigDecimal) v).signum() >= 0 && ((BigDecimal) v).compareTo(BigDecimal.valueOf(MAX_COUNT)) <= 0) {
                jLongValue = ((BigDecimal) v).longValue();
            }
            return Long.valueOf(jLongValue);
        }
        if ((v instanceof Double) || (v instanceof Float)) {
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type kotlin.Number");
            double d = ((Number) v).doubleValue();
            if (!Double.isNaN(d) && d >= 0.0d && d <= 9.007199254740991E15d) {
                jLongValue = (long) d;
            }
            return Long.valueOf(jLongValue);
        }
        return null;
    }

    public final Long provider(JSONObject o, String key) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(key, "key");
        if (o.has(key)) {
            return count(o.opt(key));
        }
        return null;
    }

    public final long stored(JSONObject o, String... keys) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (String k : keys) {
            if (o.has(k)) {
                Long lCount = count(o.opt(k));
                if (lCount != null) {
                    return lCount.longValue();
                }
                return 0L;
            }
        }
        return 0L;
    }
}
