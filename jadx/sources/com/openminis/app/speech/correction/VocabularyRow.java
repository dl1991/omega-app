package com.openminis.app.speech.correction;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCorrectionDb.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/openminis/app/speech/correction/VocabularyRow;", "", "id", "", "term", "phoneticKey", "locale", "posTag", "frequency", "", "distinctDays", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getTerm", "getPhoneticKey", "getLocale", "getPosTag", "getFrequency", "()I", "getDistinctDays", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VocabularyRow {
    public static final int $stable = 0;
    private final int distinctDays;
    private final int frequency;
    private final String id;
    private final String locale;
    private final String phoneticKey;
    private final String posTag;
    private final String term;

    public static /* synthetic */ VocabularyRow copy$default(VocabularyRow vocabularyRow, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vocabularyRow.id;
        }
        if ((i3 & 2) != 0) {
            str2 = vocabularyRow.term;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            str3 = vocabularyRow.phoneticKey;
        }
        String str7 = str3;
        if ((i3 & 8) != 0) {
            str4 = vocabularyRow.locale;
        }
        String str8 = str4;
        if ((i3 & 16) != 0) {
            str5 = vocabularyRow.posTag;
        }
        String str9 = str5;
        if ((i3 & 32) != 0) {
            i = vocabularyRow.frequency;
        }
        int i4 = i;
        if ((i3 & 64) != 0) {
            i2 = vocabularyRow.distinctDays;
        }
        return vocabularyRow.copy(str, str6, str7, str8, str9, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTerm() {
        return this.term;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPosTag() {
        return this.posTag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDistinctDays() {
        return this.distinctDays;
    }

    public final VocabularyRow copy(String id, String term, String phoneticKey, String locale, String posTag, int frequency, int distinctDays) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new VocabularyRow(id, term, phoneticKey, locale, posTag, frequency, distinctDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VocabularyRow)) {
            return false;
        }
        VocabularyRow vocabularyRow = (VocabularyRow) other;
        return Intrinsics.areEqual(this.id, vocabularyRow.id) && Intrinsics.areEqual(this.term, vocabularyRow.term) && Intrinsics.areEqual(this.phoneticKey, vocabularyRow.phoneticKey) && Intrinsics.areEqual(this.locale, vocabularyRow.locale) && Intrinsics.areEqual(this.posTag, vocabularyRow.posTag) && this.frequency == vocabularyRow.frequency && this.distinctDays == vocabularyRow.distinctDays;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.term.hashCode()) * 31) + this.phoneticKey.hashCode()) * 31) + this.locale.hashCode()) * 31) + (this.posTag == null ? 0 : this.posTag.hashCode())) * 31) + Integer.hashCode(this.frequency)) * 31) + Integer.hashCode(this.distinctDays);
    }

    public String toString() {
        return "VocabularyRow(id=" + this.id + ", term=" + this.term + ", phoneticKey=" + this.phoneticKey + ", locale=" + this.locale + ", posTag=" + this.posTag + ", frequency=" + this.frequency + ", distinctDays=" + this.distinctDays + ")";
    }

    public VocabularyRow(String id, String term, String phoneticKey, String locale, String posTag, int frequency, int distinctDays) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(phoneticKey, "phoneticKey");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.id = id;
        this.term = term;
        this.phoneticKey = phoneticKey;
        this.locale = locale;
        this.posTag = posTag;
        this.frequency = frequency;
        this.distinctDays = distinctDays;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTerm() {
        return this.term;
    }

    public final String getPhoneticKey() {
        return this.phoneticKey;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPosTag() {
        return this.posTag;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getDistinctDays() {
        return this.distinctDays;
    }
}
