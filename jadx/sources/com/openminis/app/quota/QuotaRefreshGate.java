package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000bJ*\u0010\u000f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\"\u0010\u0010\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rJ2\u0010\u0011\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/quota/QuotaRefreshGate;", "", "<init>", "()V", "decide", "Lcom/openminis/app/quota/QuotaRefreshDecision;", "record", "Lcom/openminis/app/quota/QuotaRefreshRecord;", MainScreenWatch.KEY_NOW, "", "forced", "", "policy", "Lcom/openminis/app/quota/QuotaRefreshPolicy;", "attended", "recordSuccess", "recordObservation", "recordFailure", "error", "Lcom/openminis/app/quota/QuotaError;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaRefreshGate {
    public static final int $stable = 0;
    public static final QuotaRefreshGate INSTANCE = new QuotaRefreshGate();

    private QuotaRefreshGate() {
    }

    public static /* synthetic */ QuotaRefreshDecision decide$default(QuotaRefreshGate quotaRefreshGate, QuotaRefreshRecord quotaRefreshRecord, long j, boolean z, QuotaRefreshPolicy quotaRefreshPolicy, boolean z2, int i, Object obj) {
        QuotaRefreshPolicy quotaRefreshPolicy2;
        boolean z3;
        if ((i & 8) == 0) {
            quotaRefreshPolicy2 = quotaRefreshPolicy;
        } else {
            quotaRefreshPolicy2 = new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
        }
        if ((i & 16) == 0) {
            z3 = z2;
        } else {
            z3 = true;
        }
        return quotaRefreshGate.decide(quotaRefreshRecord, j, z, quotaRefreshPolicy2, z3);
    }

    public final QuotaRefreshDecision decide(QuotaRefreshRecord record, long now, boolean forced, QuotaRefreshPolicy policy, boolean attended) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        if (record == null) {
            return QuotaRefreshDecision.Allowed.INSTANCE;
        }
        Long serverCooldownUntil = record.getServerCooldownUntil();
        if (serverCooldownUntil != null) {
            long it = serverCooldownUntil.longValue();
            if (it > now) {
                return new QuotaRefreshDecision.ServerCooldown(it);
            }
        }
        if (forced) {
            Long lastForcedAt = record.getLastForcedAt();
            if (lastForcedAt == null) {
                return QuotaRefreshDecision.Allowed.INSTANCE;
            }
            long lastForced = lastForcedAt.longValue();
            long until = policy.getForcedMinIntervalMs() + lastForced;
            return until > now ? new QuotaRefreshDecision.ForcedDebounce(until) : QuotaRefreshDecision.Allowed.INSTANCE;
        }
        QuotaError error = record.getError();
        QuotaError.Kind kind = error != null ? error.getKind() : null;
        if (kind == QuotaError.Kind.unauthorized || kind == QuotaError.Kind.forbidden) {
            return QuotaRefreshDecision.CredentialRejected.INSTANCE;
        }
        Long nextAllowedAt = record.getNextAllowedAt();
        if (nextAllowedAt != null) {
            long next = nextAllowedAt.longValue();
            if (next > now) {
                return record.getError() != null ? new QuotaRefreshDecision.Backoff(next) : new QuotaRefreshDecision.TooSoon(next);
            }
        }
        if (!attended) {
            Long succeededAt = record.getSucceededAt();
            long last = Math.max(succeededAt != null ? succeededAt.longValue() : Long.MIN_VALUE, record.getAttemptedAt());
            long until2 = policy.getUnattendedIntervalMs() + last;
            if (until2 > now) {
                return new QuotaRefreshDecision.TooSoon(until2);
            }
        }
        return QuotaRefreshDecision.Allowed.INSTANCE;
    }

    public static /* synthetic */ QuotaRefreshRecord recordSuccess$default(QuotaRefreshGate quotaRefreshGate, QuotaRefreshRecord quotaRefreshRecord, long j, boolean z, QuotaRefreshPolicy quotaRefreshPolicy, int i, Object obj) {
        QuotaRefreshPolicy quotaRefreshPolicy2;
        if ((i & 8) == 0) {
            quotaRefreshPolicy2 = quotaRefreshPolicy;
        } else {
            quotaRefreshPolicy2 = new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
        }
        return quotaRefreshGate.recordSuccess(quotaRefreshRecord, j, z, quotaRefreshPolicy2);
    }

    public final QuotaRefreshRecord recordSuccess(QuotaRefreshRecord record, long now, boolean forced, QuotaRefreshPolicy policy) {
        Long lastForcedAt;
        Intrinsics.checkNotNullParameter(policy, "policy");
        QuotaRefreshRecord quotaRefreshRecord = record == null ? new QuotaRefreshRecord(now, (Long) null, (QuotaError) null, (Long) null, (Long) null, 0, (Long) null, 126, (DefaultConstructorMarker) null) : record;
        long normalIntervalMs = now + policy.getNormalIntervalMs();
        if (forced) {
            lastForcedAt = Long.valueOf(now);
        } else {
            lastForcedAt = record != null ? record.getLastForcedAt() : null;
        }
        return quotaRefreshRecord.copy(now, Long.valueOf(now), null, Long.valueOf(normalIntervalMs), null, 0, lastForcedAt);
    }

    public static /* synthetic */ QuotaRefreshRecord recordObservation$default(QuotaRefreshGate quotaRefreshGate, QuotaRefreshRecord quotaRefreshRecord, long j, QuotaRefreshPolicy quotaRefreshPolicy, int i, Object obj) {
        QuotaRefreshPolicy quotaRefreshPolicy2;
        if ((i & 4) == 0) {
            quotaRefreshPolicy2 = quotaRefreshPolicy;
        } else {
            quotaRefreshPolicy2 = new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
        }
        return quotaRefreshGate.recordObservation(quotaRefreshRecord, j, quotaRefreshPolicy2);
    }

    public final QuotaRefreshRecord recordObservation(QuotaRefreshRecord record, long now, QuotaRefreshPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        QuotaRefreshRecord r = record == null ? new QuotaRefreshRecord(Long.MIN_VALUE, (Long) null, (QuotaError) null, (Long) null, (Long) null, 0, (Long) null, 126, (DefaultConstructorMarker) null) : record;
        Long nextAllowedAt = r.getNextAllowedAt();
        return r.copy((2 & 1) != 0 ? r.attemptedAt : 0L, (2 & 2) != 0 ? r.succeededAt : Long.valueOf(now), (2 & 4) != 0 ? r.error : null, (2 & 8) != 0 ? r.nextAllowedAt : Long.valueOf(Math.max(nextAllowedAt != null ? nextAllowedAt.longValue() : Long.MIN_VALUE, now + policy.getNormalIntervalMs())), (2 & 16) != 0 ? r.serverCooldownUntil : null, (2 & 32) != 0 ? r.consecutiveFailures : 0, (2 & 64) != 0 ? r.lastForcedAt : null);
    }

    public static /* synthetic */ QuotaRefreshRecord recordFailure$default(QuotaRefreshGate quotaRefreshGate, QuotaRefreshRecord quotaRefreshRecord, QuotaError quotaError, long j, boolean z, QuotaRefreshPolicy quotaRefreshPolicy, int i, Object obj) {
        QuotaRefreshPolicy quotaRefreshPolicy2;
        if ((i & 16) == 0) {
            quotaRefreshPolicy2 = quotaRefreshPolicy;
        } else {
            quotaRefreshPolicy2 = new QuotaRefreshPolicy(0L, 0L, 0L, null, 0L, 31, null);
        }
        return quotaRefreshGate.recordFailure(quotaRefreshRecord, quotaError, j, z, quotaRefreshPolicy2);
    }

    public final QuotaRefreshRecord recordFailure(QuotaRefreshRecord record, QuotaError error, long now, boolean forced, QuotaRefreshPolicy policy) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(policy, "policy");
        QuotaRefreshRecord base = record == null ? new QuotaRefreshRecord(now, (Long) null, (QuotaError) null, (Long) null, (Long) null, 0, (Long) null, 126, (DefaultConstructorMarker) null) : record;
        int failures = base.getConsecutiveFailures() + 1;
        long step = policy.getBackoffMs().get(Math.min(failures - 1, policy.getBackoffMs().size() - 1)).longValue();
        long next = now + step;
        Long serverCooldownUntil = base.getServerCooldownUntil();
        Long retryAfter = error.getRetryAfter();
        if (retryAfter != null) {
            long it = retryAfter.longValue();
            serverCooldownUntil = Long.valueOf(it);
            next = Math.max(next, it);
        }
        Long l = serverCooldownUntil;
        Object cooldown = error.getKind();
        return base.copy((2 & 1) != 0 ? base.attemptedAt : now, (2 & 2) != 0 ? base.succeededAt : null, (2 & 4) != 0 ? base.error : error, (2 & 8) != 0 ? base.nextAllowedAt : Long.valueOf((cooldown == QuotaError.Kind.notFound || error.getKind() == QuotaError.Kind.unsupportedResponse) ? Math.max(next, now + policy.getNormalIntervalMs()) : next), (2 & 16) != 0 ? base.serverCooldownUntil : l, (2 & 32) != 0 ? base.consecutiveFailures : failures, (2 & 64) != 0 ? base.lastForcedAt : forced ? Long.valueOf(now) : base.getLastForcedAt());
    }
}
