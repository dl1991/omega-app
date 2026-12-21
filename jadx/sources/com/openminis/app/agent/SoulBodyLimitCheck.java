package com.openminis.app.agent;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/agent/SoulBodyLimitCheck;", "", "<init>", "()V", "isOverLimit", "", "()Z", "Ok", "OverLimitChinese", "OverLimitEnglish", "Lcom/openminis/app/agent/SoulBodyLimitCheck$Ok;", "Lcom/openminis/app/agent/SoulBodyLimitCheck$OverLimitChinese;", "Lcom/openminis/app/agent/SoulBodyLimitCheck$OverLimitEnglish;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SoulBodyLimitCheck {
    public static final int $stable = 0;

    public /* synthetic */ SoulBodyLimitCheck(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SoulStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/SoulBodyLimitCheck$Ok;", "Lcom/openminis/app/agent/SoulBodyLimitCheck;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ok extends SoulBodyLimitCheck {
        public static final int $stable = 0;
        public static final Ok INSTANCE = new Ok();

        private Ok() {
            super(null);
        }
    }

    private SoulBodyLimitCheck() {
    }

    /* JADX INFO: compiled from: SoulStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/SoulBodyLimitCheck$OverLimitChinese;", "Lcom/openminis/app/agent/SoulBodyLimitCheck;", "chars", "", "cap", "<init>", "(II)V", "getChars", "()I", "getCap", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OverLimitChinese extends SoulBodyLimitCheck {
        public static final int $stable = 0;
        private final int cap;
        private final int chars;

        public static /* synthetic */ OverLimitChinese copy$default(OverLimitChinese overLimitChinese, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = overLimitChinese.chars;
            }
            if ((i3 & 2) != 0) {
                i2 = overLimitChinese.cap;
            }
            return overLimitChinese.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getChars() {
            return this.chars;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        public final OverLimitChinese copy(int chars, int cap) {
            return new OverLimitChinese(chars, cap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverLimitChinese)) {
                return false;
            }
            OverLimitChinese overLimitChinese = (OverLimitChinese) other;
            return this.chars == overLimitChinese.chars && this.cap == overLimitChinese.cap;
        }

        public int hashCode() {
            return (Integer.hashCode(this.chars) * 31) + Integer.hashCode(this.cap);
        }

        public String toString() {
            return "OverLimitChinese(chars=" + this.chars + ", cap=" + this.cap + ")";
        }

        public OverLimitChinese(int chars, int cap) {
            super(null);
            this.chars = chars;
            this.cap = cap;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getChars() {
            return this.chars;
        }
    }

    /* JADX INFO: compiled from: SoulStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/SoulBodyLimitCheck$OverLimitEnglish;", "Lcom/openminis/app/agent/SoulBodyLimitCheck;", "words", "", "cap", "<init>", "(II)V", "getWords", "()I", "getCap", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OverLimitEnglish extends SoulBodyLimitCheck {
        public static final int $stable = 0;
        private final int cap;
        private final int words;

        public static /* synthetic */ OverLimitEnglish copy$default(OverLimitEnglish overLimitEnglish, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = overLimitEnglish.words;
            }
            if ((i3 & 2) != 0) {
                i2 = overLimitEnglish.cap;
            }
            return overLimitEnglish.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWords() {
            return this.words;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        public final OverLimitEnglish copy(int words, int cap) {
            return new OverLimitEnglish(words, cap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverLimitEnglish)) {
                return false;
            }
            OverLimitEnglish overLimitEnglish = (OverLimitEnglish) other;
            return this.words == overLimitEnglish.words && this.cap == overLimitEnglish.cap;
        }

        public int hashCode() {
            return (Integer.hashCode(this.words) * 31) + Integer.hashCode(this.cap);
        }

        public String toString() {
            return "OverLimitEnglish(words=" + this.words + ", cap=" + this.cap + ")";
        }

        public OverLimitEnglish(int words, int cap) {
            super(null);
            this.words = words;
            this.cap = cap;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getWords() {
            return this.words;
        }
    }

    public final boolean isOverLimit() {
        return !(this instanceof Ok);
    }
}
