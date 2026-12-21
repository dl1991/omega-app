package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaHints.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\"\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/quota/QuotaComposerHintRules;", "", "<init>", "()V", "segment", "Lcom/openminis/app/quota/QuotaComposerHintRules$Segment;", "v", "Lcom/openminis/app/quota/ModelQuotaView;", "pools", "", "Lcom/openminis/app/quota/QuotaPoolKey;", "Lcom/openminis/app/quota/QuotaPool;", MainScreenWatch.KEY_NOW, "", "freshness", "Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "locale", "Ljava/util/Locale;", "strings", "Lcom/openminis/app/quota/QuotaStrings;", "windowsFigure", "", "pool", "Segment", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaComposerHintRules {
    public static final int $stable = 0;
    public static final QuotaComposerHintRules INSTANCE = new QuotaComposerHintRules();

    /* JADX INFO: compiled from: QuotaHints.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/quota/QuotaComposerHintRules$Segment;", "", "text", "", "highlight", "level", "Lcom/openminis/app/quota/QuotaLevel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/quota/QuotaLevel;)V", "getText", "()Ljava/lang/String;", "getHighlight", "getLevel", "()Lcom/openminis/app/quota/QuotaLevel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Segment {
        public static final int $stable = 0;
        private final String highlight;
        private final QuotaLevel level;
        private final String text;

        public static /* synthetic */ Segment copy$default(Segment segment, String str, String str2, QuotaLevel quotaLevel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = segment.text;
            }
            if ((i & 2) != 0) {
                str2 = segment.highlight;
            }
            if ((i & 4) != 0) {
                quotaLevel = segment.level;
            }
            return segment.copy(str, str2, quotaLevel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHighlight() {
            return this.highlight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final QuotaLevel getLevel() {
            return this.level;
        }

        public final Segment copy(String text, String highlight, QuotaLevel level) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(highlight, "highlight");
            Intrinsics.checkNotNullParameter(level, "level");
            return new Segment(text, highlight, level);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) other;
            return Intrinsics.areEqual(this.text, segment.text) && Intrinsics.areEqual(this.highlight, segment.highlight) && this.level == segment.level;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.highlight.hashCode()) * 31) + this.level.hashCode();
        }

        public String toString() {
            return "Segment(text=" + this.text + ", highlight=" + this.highlight + ", level=" + this.level + ")";
        }

        public Segment(String text, String highlight, QuotaLevel level) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(highlight, "highlight");
            Intrinsics.checkNotNullParameter(level, "level");
            this.text = text;
            this.highlight = highlight;
            this.level = level;
        }

        public final String getText() {
            return this.text;
        }

        public final String getHighlight() {
            return this.highlight;
        }

        public final QuotaLevel getLevel() {
            return this.level;
        }
    }

    private QuotaComposerHintRules() {
    }

    public static /* synthetic */ Segment segment$default(QuotaComposerHintRules quotaComposerHintRules, ModelQuotaView modelQuotaView, Map map, long j, QuotaFreshnessPolicy quotaFreshnessPolicy, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        QuotaFreshnessPolicy quotaFreshnessPolicy2;
        long jCurrentTimeMillis = (i & 4) != 0 ? System.currentTimeMillis() : j;
        if ((i & 8) != 0) {
            quotaFreshnessPolicy2 = new QuotaFreshnessPolicy(0L, 0L, 0L, 7, null);
        } else {
            quotaFreshnessPolicy2 = quotaFreshnessPolicy;
        }
        return quotaComposerHintRules.segment(modelQuotaView, map, jCurrentTimeMillis, quotaFreshnessPolicy2, (i & 16) != 0 ? Locale.getDefault() : locale, (i & 32) != 0 ? QuotaStrings.English.INSTANCE : quotaStrings);
    }

    public final Segment segment(ModelQuotaView v, Map<QuotaPoolKey, QuotaPool> pools, long now, QuotaFreshnessPolicy freshness, Locale locale, QuotaStrings strings) {
        String text;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        QuotaPickerHintRules.MemberPill pill = QuotaPickerHintRules.INSTANCE.memberPill(v, pools, locale, strings);
        if (pill == null) {
            return null;
        }
        QuotaPool pool = pools.get(pill.getPoolKey());
        if (pill.isPercent() && pool != null) {
            String windows = windowsFigure(pool, now, freshness);
            if (windows != null) {
                return new Segment(strings.quota() + StringUtils.SPACE + strings.used(windows), windows, pill.getLevel());
            }
        }
        if (pill.isPercent()) {
            text = strings.quota() + StringUtils.SPACE + pill.getText();
        } else {
            text = (pool != null ? pool.getKind() : null) == QuotaPool.Kind.prepaidBalance ? strings.balance(pill.getText()) : strings.left(pill.getText());
        }
        return new Segment(text, pill.getText(), pill.getLevel());
    }

    public static /* synthetic */ String windowsFigure$default(QuotaComposerHintRules quotaComposerHintRules, QuotaPool quotaPool, long j, QuotaFreshnessPolicy quotaFreshnessPolicy, int i, Object obj) {
        if ((i & 4) != 0) {
            quotaFreshnessPolicy = new QuotaFreshnessPolicy(0L, 0L, 0L, 7, null);
        }
        return quotaComposerHintRules.windowsFigure(quotaPool, j, quotaFreshnessPolicy);
    }

    public final String windowsFigure(QuotaPool pool, long now, QuotaFreshnessPolicy freshness) {
        QuotaUtilization u;
        QuotaFreshnessPolicy freshness2 = freshness;
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(freshness2, "freshness");
        Iterable $this$mapNotNull$iv = pool.getWindows();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            QuotaWindow w = (QuotaWindow) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Pair pair = (freshness2.freshness(w, now) == QuotaFreshness.expired || (u = QuotaRulesKt.utilization(w, pool.getKind(), pool.getUnlimited())) == null) ? null : TuplesKt.to(w, u.getPercent());
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            freshness2 = freshness;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        List rated = (List) destination$iv$iv;
        if (rated.size() < 2) {
            return null;
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.quota.QuotaComposerHintRules$windowsFigure$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t;
                Long durationSeconds = ((QuotaWindow) it.getFirst()).getDurationSeconds();
                Long l = durationSeconds != null ? durationSeconds : (Comparable) Long.MAX_VALUE;
                Pair it2 = (Pair) t2;
                Long durationSeconds2 = ((QuotaWindow) it2.getFirst()).getDurationSeconds();
                return ComparisonsKt.compareValues(l, durationSeconds2 != null ? durationSeconds2 : (Comparable) Long.MAX_VALUE);
            }
        };
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(rated, new Comparator() { // from class: com.openminis.app.quota.QuotaComposerHintRules$windowsFigure$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it = (Pair) t;
                String id = ((QuotaWindow) it.getFirst()).getId();
                Pair it2 = (Pair) t2;
                return ComparisonsKt.compareValues(id, ((QuotaWindow) it2.getFirst()).getId());
            }
        }), " / ", null, null, 0, null, new Function1() { // from class: com.openminis.app.quota.QuotaComposerHintRules$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaComposerHintRules.windowsFigure$lambda$4((Pair) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence windowsFigure$lambda$4(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((QuotaWindow) it.getFirst()).getId() + StringUtils.SPACE + QuotaFormat.INSTANCE.percent((BigDecimal) it.getSecond());
    }
}
