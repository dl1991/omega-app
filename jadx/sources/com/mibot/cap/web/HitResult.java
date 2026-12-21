package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageScript.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mibot/cap/web/HitResult;", "", "Hit", "Obscured", "Offscreen", "Gone", "Lcom/mibot/cap/web/HitResult$Gone;", "Lcom/mibot/cap/web/HitResult$Hit;", "Lcom/mibot/cap/web/HitResult$Obscured;", "Lcom/mibot/cap/web/HitResult$Offscreen;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HitResult {

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/web/HitResult$Hit;", "Lcom/mibot/cap/web/HitResult;", "x", "", "y", "<init>", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hit implements HitResult {
        public static final int $stable = 0;
        private final int x;
        private final int y;

        public static /* synthetic */ Hit copy$default(Hit hit, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = hit.x;
            }
            if ((i3 & 2) != 0) {
                i2 = hit.y;
            }
            return hit.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public final Hit copy(int x, int y) {
            return new Hit(x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return this.x == hit.x && this.y == hit.y;
        }

        public int hashCode() {
            return (Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y);
        }

        public String toString() {
            return "Hit(x=" + this.x + ", y=" + this.y + ")";
        }

        public Hit(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/web/HitResult$Obscured;", "Lcom/mibot/cap/web/HitResult;", "byName", "", "<init>", "(Ljava/lang/String;)V", "getByName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Obscured implements HitResult {
        public static final int $stable = 0;
        private final String byName;

        public static /* synthetic */ Obscured copy$default(Obscured obscured, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = obscured.byName;
            }
            return obscured.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getByName() {
            return this.byName;
        }

        public final Obscured copy(String byName) {
            Intrinsics.checkNotNullParameter(byName, "byName");
            return new Obscured(byName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Obscured) && Intrinsics.areEqual(this.byName, ((Obscured) other).byName);
        }

        public int hashCode() {
            return this.byName.hashCode();
        }

        public String toString() {
            return "Obscured(byName=" + this.byName + ")";
        }

        public Obscured(String byName) {
            Intrinsics.checkNotNullParameter(byName, "byName");
            this.byName = byName;
        }

        public final String getByName() {
            return this.byName;
        }
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/HitResult$Offscreen;", "Lcom/mibot/cap/web/HitResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Offscreen implements HitResult {
        public static final int $stable = 0;
        public static final Offscreen INSTANCE = new Offscreen();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offscreen)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1308947927;
        }

        public String toString() {
            return "Offscreen";
        }

        private Offscreen() {
        }
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/HitResult$Gone;", "Lcom/mibot/cap/web/HitResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gone implements HitResult {
        public static final int $stable = 0;
        public static final Gone INSTANCE = new Gone();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gone)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -387558429;
        }

        public String toString() {
            return "Gone";
        }

        private Gone() {
        }
    }
}
