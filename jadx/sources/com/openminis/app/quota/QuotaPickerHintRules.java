package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaHints.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J8\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J,\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/quota/QuotaPickerHintRules;", "", "<init>", "()V", "modelRow", "Lcom/openminis/app/quota/QuotaPickerHintRules$ModelSpecificHint;", "v", "Lcom/openminis/app/quota/ModelQuotaView;", "memberPill", "Lcom/openminis/app/quota/QuotaPickerHintRules$MemberPill;", "pools", "", "Lcom/openminis/app/quota/QuotaPoolKey;", "Lcom/openminis/app/quota/QuotaPool;", "locale", "Ljava/util/Locale;", "strings", "Lcom/openminis/app/quota/QuotaStrings;", "headerText", "", "pool", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/PoolStatus;", "detail", "s", "ModelSpecificHint", "MemberPill", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaPickerHintRules {
    public static final int $stable = 0;
    public static final QuotaPickerHintRules INSTANCE = new QuotaPickerHintRules();

    private QuotaPickerHintRules() {
    }

    /* JADX INFO: compiled from: QuotaHints.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/quota/QuotaPickerHintRules$ModelSpecificHint;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "detail", "", "isManual", "", "<init>", "(Lcom/openminis/app/quota/QuotaStatus;Ljava/lang/String;Z)V", "getStatus", "()Lcom/openminis/app/quota/QuotaStatus;", "getDetail", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ModelSpecificHint {
        public static final int $stable = 0;
        private final String detail;
        private final boolean isManual;
        private final QuotaStatus status;

        public static /* synthetic */ ModelSpecificHint copy$default(ModelSpecificHint modelSpecificHint, QuotaStatus quotaStatus, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                quotaStatus = modelSpecificHint.status;
            }
            if ((i & 2) != 0) {
                str = modelSpecificHint.detail;
            }
            if ((i & 4) != 0) {
                z = modelSpecificHint.isManual;
            }
            return modelSpecificHint.copy(quotaStatus, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuotaStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsManual() {
            return this.isManual;
        }

        public final ModelSpecificHint copy(QuotaStatus status, String detail, boolean isManual) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new ModelSpecificHint(status, detail, isManual);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelSpecificHint)) {
                return false;
            }
            ModelSpecificHint modelSpecificHint = (ModelSpecificHint) other;
            return this.status == modelSpecificHint.status && Intrinsics.areEqual(this.detail, modelSpecificHint.detail) && this.isManual == modelSpecificHint.isManual;
        }

        public int hashCode() {
            return (((this.status.hashCode() * 31) + (this.detail == null ? 0 : this.detail.hashCode())) * 31) + Boolean.hashCode(this.isManual);
        }

        public String toString() {
            return "ModelSpecificHint(status=" + this.status + ", detail=" + this.detail + ", isManual=" + this.isManual + ")";
        }

        public ModelSpecificHint(QuotaStatus status, String detail, boolean isManual) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.detail = detail;
            this.isManual = isManual;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final QuotaStatus getStatus() {
            return this.status;
        }

        public final boolean isManual() {
            return this.isManual;
        }
    }

    public final ModelSpecificHint modelRow(ModelQuotaView v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ModelQuotaView.BoundPool d = v.getDeciding();
        if (d == null || !v.getEffective().isWarning() || d.isShared()) {
            return null;
        }
        return new ModelSpecificHint(d.getStatus().getStatus(), detail(d.getStatus()), d.isManual());
    }

    /* JADX INFO: compiled from: QuotaHints.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\rHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/openminis/app/quota/QuotaPickerHintRules$MemberPill;", "", "text", "", "tone", "Lcom/openminis/app/quota/QuotaTone;", "poolKey", "Lcom/openminis/app/quota/QuotaPoolKey;", "isModelSpecific", "", "isManual", "isPercent", "level", "Lcom/openminis/app/quota/QuotaLevel;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/quota/QuotaTone;Lcom/openminis/app/quota/QuotaPoolKey;ZZZLcom/openminis/app/quota/QuotaLevel;)V", "getText", "()Ljava/lang/String;", "getTone", "()Lcom/openminis/app/quota/QuotaTone;", "getPoolKey", "()Lcom/openminis/app/quota/QuotaPoolKey;", "()Z", "getLevel", "()Lcom/openminis/app/quota/QuotaLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MemberPill {
        public static final int $stable = 0;
        private final boolean isManual;
        private final boolean isModelSpecific;
        private final boolean isPercent;
        private final QuotaLevel level;
        private final QuotaPoolKey poolKey;
        private final String text;
        private final QuotaTone tone;

        public static /* synthetic */ MemberPill copy$default(MemberPill memberPill, String str, QuotaTone quotaTone, QuotaPoolKey quotaPoolKey, boolean z, boolean z2, boolean z3, QuotaLevel quotaLevel, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberPill.text;
            }
            if ((i & 2) != 0) {
                quotaTone = memberPill.tone;
            }
            QuotaTone quotaTone2 = quotaTone;
            if ((i & 4) != 0) {
                quotaPoolKey = memberPill.poolKey;
            }
            QuotaPoolKey quotaPoolKey2 = quotaPoolKey;
            if ((i & 8) != 0) {
                z = memberPill.isModelSpecific;
            }
            boolean z4 = z;
            if ((i & 16) != 0) {
                z2 = memberPill.isManual;
            }
            boolean z5 = z2;
            if ((i & 32) != 0) {
                z3 = memberPill.isPercent;
            }
            boolean z6 = z3;
            if ((i & 64) != 0) {
                quotaLevel = memberPill.level;
            }
            return memberPill.copy(str, quotaTone2, quotaPoolKey2, z4, z5, z6, quotaLevel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final QuotaTone getTone() {
            return this.tone;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final QuotaPoolKey getPoolKey() {
            return this.poolKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsModelSpecific() {
            return this.isModelSpecific;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsManual() {
            return this.isManual;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsPercent() {
            return this.isPercent;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final QuotaLevel getLevel() {
            return this.level;
        }

        public final MemberPill copy(String text, QuotaTone tone, QuotaPoolKey poolKey, boolean isModelSpecific, boolean isManual, boolean isPercent, QuotaLevel level) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(tone, "tone");
            Intrinsics.checkNotNullParameter(poolKey, "poolKey");
            Intrinsics.checkNotNullParameter(level, "level");
            return new MemberPill(text, tone, poolKey, isModelSpecific, isManual, isPercent, level);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberPill)) {
                return false;
            }
            MemberPill memberPill = (MemberPill) other;
            return Intrinsics.areEqual(this.text, memberPill.text) && this.tone == memberPill.tone && Intrinsics.areEqual(this.poolKey, memberPill.poolKey) && this.isModelSpecific == memberPill.isModelSpecific && this.isManual == memberPill.isManual && this.isPercent == memberPill.isPercent && this.level == memberPill.level;
        }

        public int hashCode() {
            return (((((((((((this.text.hashCode() * 31) + this.tone.hashCode()) * 31) + this.poolKey.hashCode()) * 31) + Boolean.hashCode(this.isModelSpecific)) * 31) + Boolean.hashCode(this.isManual)) * 31) + Boolean.hashCode(this.isPercent)) * 31) + this.level.hashCode();
        }

        public String toString() {
            return "MemberPill(text=" + this.text + ", tone=" + this.tone + ", poolKey=" + this.poolKey + ", isModelSpecific=" + this.isModelSpecific + ", isManual=" + this.isManual + ", isPercent=" + this.isPercent + ", level=" + this.level + ")";
        }

        public MemberPill(String text, QuotaTone tone, QuotaPoolKey poolKey, boolean isModelSpecific, boolean isManual, boolean isPercent, QuotaLevel level) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(tone, "tone");
            Intrinsics.checkNotNullParameter(poolKey, "poolKey");
            Intrinsics.checkNotNullParameter(level, "level");
            this.text = text;
            this.tone = tone;
            this.poolKey = poolKey;
            this.isModelSpecific = isModelSpecific;
            this.isManual = isManual;
            this.isPercent = isPercent;
            this.level = level;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ MemberPill(String str, QuotaTone quotaTone, QuotaPoolKey quotaPoolKey, boolean z, boolean z2, boolean z3, QuotaLevel quotaLevel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            QuotaLevel quotaLevel2;
            if ((i & 64) == 0) {
                quotaLevel2 = quotaLevel;
            } else {
                quotaLevel2 = QuotaLevel.normal;
            }
            this(str, quotaTone, quotaPoolKey, z, z2, z3, quotaLevel2);
        }

        public final String getText() {
            return this.text;
        }

        public final QuotaTone getTone() {
            return this.tone;
        }

        public final QuotaPoolKey getPoolKey() {
            return this.poolKey;
        }

        public final boolean isModelSpecific() {
            return this.isModelSpecific;
        }

        public final boolean isManual() {
            return this.isManual;
        }

        public final boolean isPercent() {
            return this.isPercent;
        }

        public final QuotaLevel getLevel() {
            return this.level;
        }
    }

    public static /* synthetic */ MemberPill memberPill$default(QuotaPickerHintRules quotaPickerHintRules, ModelQuotaView modelQuotaView, Map map, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 8) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaPickerHintRules.memberPill(modelQuotaView, map, locale, quotaStrings);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    private static final boolean memberPill$usable(Map<QuotaPoolKey, QuotaPool> map, ModelQuotaView.BoundPool b) {
        boolean z;
        if (b.getStatus().getStatus() == QuotaStatus.unknown || b.getStatus().getFreshness() == QuotaFreshness.expired) {
            return false;
        }
        QuotaPool it = map.get(b.getPoolKey());
        if (it == null) {
            z = false;
        } else {
            if (it.getKind() != QuotaPool.Kind.rateLimit) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final MemberPill memberPill(ModelQuotaView v, final Map<QuotaPoolKey, QuotaPool> pools, Locale locale, QuotaStrings strings) {
        Pair pair;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        QuotaHeadline quotaHeadline = QuotaHeadline.INSTANCE;
        Iterable $this$filter$iv = v.getBound();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelQuotaView.BoundPool p0 = (ModelQuotaView.BoundPool) element$iv$iv;
            if (memberPill$usable(pools, p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable known = quotaHeadline.withoutSpentCurrencyBalances((List) destination$iv$iv, new Function1() { // from class: com.openminis.app.quota.QuotaPickerHintRules$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaPickerHintRules.memberPill$lambda$1(pools, (ModelQuotaView.BoundPool) obj);
            }
        }, new Function1() { // from class: com.openminis.app.quota.QuotaPickerHintRules$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaPickerHintRules.memberPill$lambda$2((ModelQuotaView.BoundPool) obj);
            }
        });
        Iterable $this$filter$iv2 = known;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            ModelQuotaView.BoundPool it = (ModelQuotaView.BoundPool) element$iv$iv2;
            if (!it.isShared()) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        ModelQuotaView.BoundPool chosen = (ModelQuotaView.BoundPool) CollectionsKt.maxWithOrNull((List) destination$iv$iv2, QuotaModelResolver.INSTANCE.getBoundComparator$app_githubDebug());
        if (chosen == null) {
            Iterable $this$filter$iv3 = known;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                ModelQuotaView.BoundPool it2 = (ModelQuotaView.BoundPool) element$iv$iv3;
                if (it2.isShared()) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            chosen = (ModelQuotaView.BoundPool) CollectionsKt.maxWithOrNull((List) destination$iv$iv3, QuotaModelResolver.INSTANCE.getBoundComparator$app_githubDebug());
            if (chosen == null) {
                return null;
            }
        }
        QuotaPool pool = pools.get(chosen.getPoolKey());
        if (pool == null) {
            return null;
        }
        PoolStatus status = chosen.getStatus();
        QuotaUtilization u = status.getUtilization();
        QuotaAmounts amounts = pool.getAmounts();
        BigDecimal remaining = amounts != null ? amounts.getRemaining() : null;
        QuotaAmounts amounts2 = pool.getAmounts();
        BigDecimal total = amounts2 != null ? amounts2.getTotal() : null;
        QuotaAmounts amounts3 = pool.getAmounts();
        BigDecimal used = amounts3 != null ? amounts3.getUsed() : null;
        if (u != null) {
            pair = TuplesKt.to(QuotaFormat.INSTANCE.percentUsedText(u.getPercent(), strings), true);
        } else if (remaining != null) {
            pair = TuplesKt.to(QuotaFormat.INSTANCE.amount(remaining, pool.getUnit(), locale, strings), false);
        } else {
            if (total == null || used == null) {
                return null;
            }
            QuotaFormat quotaFormat = QuotaFormat.INSTANCE;
            BigDecimal bigDecimalSubtract = total.subtract(used);
            Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
            pair = TuplesKt.to(quotaFormat.amount(bigDecimalSubtract, pool.getUnit(), locale, strings), false);
        }
        String text = (String) pair.component1();
        boolean isPercent = ((Boolean) pair.component2()).booleanValue();
        return new MemberPill(text, QuotaToneRules.INSTANCE.pillTone(status), chosen.getPoolKey(), !chosen.isShared(), chosen.isManual(), isPercent, QuotaLevelRules.INSTANCE.level(v, pools));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaPool memberPill$lambda$1(Map $pools, ModelQuotaView.BoundPool it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (QuotaPool) $pools.get(it.getPoolKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaStatus memberPill$lambda$2(ModelQuotaView.BoundPool it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getStatus().getStatus();
    }

    public static /* synthetic */ String headerText$default(QuotaPickerHintRules quotaPickerHintRules, QuotaPool quotaPool, PoolStatus poolStatus, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 8) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaPickerHintRules.headerText(quotaPool, poolStatus, locale, quotaStrings);
    }

    public final String headerText(QuotaPool pool, PoolStatus status, Locale locale, QuotaStrings strings) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        if (status.getStatus() == QuotaStatus.unknown || status.getFreshness() == QuotaFreshness.expired) {
            return null;
        }
        return QuotaFormat.INSTANCE.shortText(pool, status, locale, strings);
    }

    private final String detail(PoolStatus s) {
        QuotaUtilization u = s.getUtilization();
        if (u == null) {
            return null;
        }
        String it = s.getDecidingWindowId();
        String it2 = it != null ? it + StringUtils.SPACE : null;
        if (it2 == null) {
            it2 = "";
        }
        return it2 + QuotaFormat.INSTANCE.percent(u.getPercent());
    }
}
