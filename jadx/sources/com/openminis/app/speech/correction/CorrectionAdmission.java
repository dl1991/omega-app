package com.openminis.app.speech.correction;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: CorrectionAdmission.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0007J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission;", "", "<init>", "()V", "judge", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", MainScreenWatch.KEY_FROM, "", "to", "normalizer", "Lcom/openminis/app/speech/correction/PhoneticNormalizer;", "sentenceLength", "", "isPureReorder", "", "a", "b", "isAcronymRelated", "keyA", "keyB", "isDigitTermNormalization", "isLatinOrigin", "s", "isLatinPhoneticSimilar", "Config", "Verdict", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CorrectionAdmission {
    public static final int $stable = 0;
    public static final CorrectionAdmission INSTANCE = new CorrectionAdmission();

    private CorrectionAdmission() {
    }

    /* JADX INFO: compiled from: CorrectionAdmission.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Config;", "", "<init>", "()V", "PHONETIC_SIMILARITY", "", "MAX_EDIT_LOCALITY", "MAX_ACRONYM_LENGTH_FRACTION", "LATIN_SKELETON_SIMILARITY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        public static final int $stable = 0;
        public static final Config INSTANCE = new Config();
        public static final double LATIN_SKELETON_SIMILARITY = 0.3d;
        public static final double MAX_ACRONYM_LENGTH_FRACTION = 0.9d;
        public static final double MAX_EDIT_LOCALITY = 0.6d;
        public static final double PHONETIC_SIMILARITY = 0.6d;

        private Config() {
        }
    }

    /* JADX INFO: compiled from: CorrectionAdmission.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "", "<init>", "()V", "isAdmitted", "", "()Z", HelperHandoff.KEY_REASON, "", "getReason", "()Ljava/lang/String;", "Homophone", "Acronym", "DigitNorm", "LatinPhonetic", "RejectedReword", "RejectedReorder", "RejectedTooGlobal", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$Acronym;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$DigitNorm;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$Homophone;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$LatinPhonetic;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedReorder;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedReword;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedTooGlobal;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Verdict {
        public static final int $stable = 0;

        public /* synthetic */ Verdict(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Verdict() {
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$Homophone;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "sim", "", "<init>", "(D)V", "getSim", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Homophone extends Verdict {
            public static final int $stable = 0;
            private final double sim;

            public static /* synthetic */ Homophone copy$default(Homophone homophone, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = homophone.sim;
                }
                return homophone.copy(d);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final double getSim() {
                return this.sim;
            }

            public final Homophone copy(double sim) {
                return new Homophone(sim);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Homophone) && Double.compare(this.sim, ((Homophone) other).sim) == 0;
            }

            public int hashCode() {
                return Double.hashCode(this.sim);
            }

            public String toString() {
                return "Homophone(sim=" + this.sim + ")";
            }

            public Homophone(double sim) {
                super(null);
                this.sim = sim;
            }

            public final double getSim() {
                return this.sim;
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$Acronym;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Acronym extends Verdict {
            public static final int $stable = 0;
            public static final Acronym INSTANCE = new Acronym();

            private Acronym() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$DigitNorm;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class DigitNorm extends Verdict {
            public static final int $stable = 0;
            public static final DigitNorm INSTANCE = new DigitNorm();

            private DigitNorm() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$LatinPhonetic;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class LatinPhonetic extends Verdict {
            public static final int $stable = 0;
            public static final LatinPhonetic INSTANCE = new LatinPhonetic();

            private LatinPhonetic() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedReword;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "sim", "", "<init>", "(D)V", "getSim", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class RejectedReword extends Verdict {
            public static final int $stable = 0;
            private final double sim;

            public static /* synthetic */ RejectedReword copy$default(RejectedReword rejectedReword, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = rejectedReword.sim;
                }
                return rejectedReword.copy(d);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final double getSim() {
                return this.sim;
            }

            public final RejectedReword copy(double sim) {
                return new RejectedReword(sim);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RejectedReword) && Double.compare(this.sim, ((RejectedReword) other).sim) == 0;
            }

            public int hashCode() {
                return Double.hashCode(this.sim);
            }

            public String toString() {
                return "RejectedReword(sim=" + this.sim + ")";
            }

            public RejectedReword(double sim) {
                super(null);
                this.sim = sim;
            }

            public final double getSim() {
                return this.sim;
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedReorder;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class RejectedReorder extends Verdict {
            public static final int $stable = 0;
            public static final RejectedReorder INSTANCE = new RejectedReorder();

            private RejectedReorder() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CorrectionAdmission.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict$RejectedTooGlobal;", "Lcom/openminis/app/speech/correction/CorrectionAdmission$Verdict;", "locality", "", "<init>", "(D)V", "getLocality", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class RejectedTooGlobal extends Verdict {
            public static final int $stable = 0;
            private final double locality;

            public static /* synthetic */ RejectedTooGlobal copy$default(RejectedTooGlobal rejectedTooGlobal, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = rejectedTooGlobal.locality;
                }
                return rejectedTooGlobal.copy(d);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final double getLocality() {
                return this.locality;
            }

            public final RejectedTooGlobal copy(double locality) {
                return new RejectedTooGlobal(locality);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RejectedTooGlobal) && Double.compare(this.locality, ((RejectedTooGlobal) other).locality) == 0;
            }

            public int hashCode() {
                return Double.hashCode(this.locality);
            }

            public String toString() {
                return "RejectedTooGlobal(locality=" + this.locality + ")";
            }

            public RejectedTooGlobal(double locality) {
                super(null);
                this.locality = locality;
            }

            public final double getLocality() {
                return this.locality;
            }
        }

        public final boolean isAdmitted() {
            if ((this instanceof Homophone) || (this instanceof Acronym) || (this instanceof DigitNorm) || (this instanceof LatinPhonetic)) {
                return true;
            }
            if (!(this instanceof RejectedReword) && !(this instanceof RejectedReorder) && !(this instanceof RejectedTooGlobal)) {
                throw new NoWhenBranchMatchedException();
            }
            return false;
        }

        public final String getReason() {
            if (!(this instanceof Homophone)) {
                if (this instanceof Acronym) {
                    return "acronym";
                }
                if (this instanceof DigitNorm) {
                    return "digit_norm";
                }
                if (this instanceof LatinPhonetic) {
                    return "latin_phonetic";
                }
                if (!(this instanceof RejectedReword)) {
                    if (this instanceof RejectedReorder) {
                        return "reorder";
                    }
                    if (!(this instanceof RejectedTooGlobal)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str = String.format("too_global(loc=%.2f)", Arrays.copyOf(new Object[]{Double.valueOf(((RejectedTooGlobal) this).getLocality())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }
                String str2 = String.format("reword(sim=%.2f)", Arrays.copyOf(new Object[]{Double.valueOf(((RejectedReword) this).getSim())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
            String str3 = String.format("homophone(sim=%.2f)", Arrays.copyOf(new Object[]{Double.valueOf(((Homophone) this).getSim())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
    }

    public final Verdict judge(String from, String to, PhoneticNormalizer normalizer, int sentenceLength) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(normalizer, "normalizer");
        String a = StringsKt.trim((CharSequence) from).toString();
        String b = StringsKt.trim((CharSequence) to).toString();
        int spanLen = Math.max(a.length(), b.length());
        double locality = sentenceLength > 0 ? ((double) spanLen) / ((double) sentenceLength) : 1.0d;
        if (locality > 0.6d) {
            return new Verdict.RejectedTooGlobal(locality);
        }
        if (isPureReorder(a, b)) {
            return Verdict.RejectedReorder.INSTANCE;
        }
        String keyA = normalizer.normalize(a);
        String keyB = normalizer.normalize(b);
        double sim = PinyinNormalizer.INSTANCE.similarity(keyA, keyB);
        if (sim >= 0.6d) {
            if (keyA.length() > 0) {
                return new Verdict.Homophone(sim);
            }
        }
        if (isDigitTermNormalization(a, b)) {
            return Verdict.DigitNorm.INSTANCE;
        }
        if (isAcronymRelated(keyA, keyB)) {
            return Verdict.Acronym.INSTANCE;
        }
        if (isLatinOrigin(a) && isLatinOrigin(b) && isLatinPhoneticSimilar(keyA, keyB)) {
            return Verdict.LatinPhonetic.INSTANCE;
        }
        return new Verdict.RejectedReword(sim);
    }

    private static final Map<Character, Integer> isPureReorder$bag(String s) {
        HashMap m = new HashMap();
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (!CharsKt.isWhitespace(c)) {
                HashMap map = m;
                Character chValueOf = Character.valueOf(c);
                Integer num = (Integer) m.get(Character.valueOf(c));
                map.put(chValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
        return m;
    }

    public final boolean isPureReorder(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Map<Character, Integer> mapIsPureReorder$bag = isPureReorder$bag(a);
        Map<Character, Integer> mapIsPureReorder$bag2 = isPureReorder$bag(b);
        if (mapIsPureReorder$bag.isEmpty() || !Intrinsics.areEqual(mapIsPureReorder$bag, mapIsPureReorder$bag2)) {
            return false;
        }
        return !Intrinsics.areEqual(a, b);
    }

    public final boolean isAcronymRelated(String keyA, String keyB) {
        Intrinsics.checkNotNullParameter(keyA, "keyA");
        Intrinsics.checkNotNullParameter(keyB, "keyB");
        String str = keyA.length() <= keyB.length() ? keyA : keyB;
        String str2 = keyA.length() <= keyB.length() ? keyB : keyA;
        if ((str.length() == 0) || str.length() >= str2.length() || ((double) str.length()) / ((double) str2.length()) >= 0.9d) {
            return false;
        }
        int idx = 0;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char ch = str.charAt(i);
            int found = StringsKt.indexOf$default((CharSequence) str2, ch, idx, false, 4, (Object) null);
            if (found < 0) {
                return false;
            }
            idx = found + 1;
        }
        return true;
    }

    public final boolean isDigitTermNormalization(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Set<Character> set = StringsKt.toSet("零一二三四五六七八九十百千万两");
        boolean aCn = isDigitTermNormalization$hasChineseNumeral(set, a);
        boolean bCn = isDigitTermNormalization$hasChineseNumeral(set, b);
        boolean aDigit = isDigitTermNormalization$hasArabicDigit(a);
        boolean bDigit = isDigitTermNormalization$hasArabicDigit(b);
        return (aCn && bDigit && !bCn) || (bCn && aDigit && !aCn);
    }

    private static final boolean isDigitTermNormalization$hasChineseNumeral(Set<Character> set, String s) {
        String $this$any$iv = s;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            if (set.contains(Character.valueOf(element$iv))) {
                return true;
            }
        }
        return false;
    }

    private static final boolean isDigitTermNormalization$hasArabicDigit(String s) {
        String $this$any$iv = s;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            char it = ('0' > element$iv || element$iv >= ':') ? (char) 0 : (char) 1;
            if (it != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean isLatinOrigin(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        boolean sawLetter = false;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                if (ch > 127) {
                    return false;
                }
                sawLetter = true;
            } else if (CharsKt.isWhitespace(ch)) {
                continue;
            } else {
                if (!('0' <= ch && ch < ':') && ch != '-' && ch != '_' && ch != '.') {
                    return false;
                }
            }
        }
        return sawLetter;
    }

    public final boolean isLatinPhoneticSimilar(String keyA, String keyB) throws IOException {
        boolean anchored;
        Intrinsics.checkNotNullParameter(keyA, "keyA");
        Intrinsics.checkNotNullParameter(keyB, "keyB");
        Set vowels = SetsKt.setOf((Object[]) new Character[]{'a', 'e', 'i', 'o', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC)});
        int scA = isLatinPhoneticSimilar$syllableCount(vowels, keyA);
        int scB = isLatinPhoneticSimilar$syllableCount(vowels, keyB);
        if (scA == 0 || scB == 0) {
            return false;
        }
        if (scA != scB) {
            return false;
        }
        String $this$filterTo$iv$iv = keyA;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!vowels.contains(Character.valueOf(element$iv$iv))) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String skelA = ((StringBuilder) destination$iv$iv).toString();
        String $this$filterTo$iv$iv2 = keyB;
        Appendable destination$iv$iv2 = new StringBuilder();
        int length2 = $this$filterTo$iv$iv2.length();
        for (int index$iv$iv2 = 0; index$iv$iv2 < length2; index$iv$iv2++) {
            char element$iv$iv2 = $this$filterTo$iv$iv2.charAt(index$iv$iv2);
            if (!vowels.contains(Character.valueOf(element$iv$iv2))) {
                destination$iv$iv2.append(element$iv$iv2);
            }
        }
        String skelB = ((StringBuilder) destination$iv$iv2).toString();
        if (skelA.length() == 0) {
            return false;
        }
        if (skelB.length() == 0) {
            return false;
        }
        Iterable $this$any$iv = RangesKt.until(0, Math.min(skelA.length(), skelB.length()));
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    int element$iv = ((IntIterator) it).nextInt();
                    int it2 = skelA.charAt(element$iv) == skelB.charAt(element$iv) ? 1 : 0;
                    if (it2 != 0) {
                        anchored = true;
                        break;
                    }
                } else {
                    anchored = false;
                    break;
                }
            }
        } else {
            anchored = false;
        }
        return anchored && PinyinNormalizer.INSTANCE.similarity(skelA, skelB) >= 0.3d;
    }

    private static final int isLatinPhoneticSimilar$syllableCount(Set<Character> set, String s) {
        int count = 0;
        boolean inVowel = false;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (set.contains(Character.valueOf(c))) {
                if (!inVowel) {
                    count++;
                    inVowel = true;
                }
            } else {
                inVowel = false;
            }
        }
        return count;
    }
}
