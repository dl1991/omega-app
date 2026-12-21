package com.openminis.app.sandbox;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState;", "", "<init>", "()V", "Idle", "Preparing", "Extracting", "Downloading", "Finalizing", "Installed", "Failed", "Lcom/openminis/app/sandbox/RootfsInstallState$Downloading;", "Lcom/openminis/app/sandbox/RootfsInstallState$Extracting;", "Lcom/openminis/app/sandbox/RootfsInstallState$Failed;", "Lcom/openminis/app/sandbox/RootfsInstallState$Finalizing;", "Lcom/openminis/app/sandbox/RootfsInstallState$Idle;", "Lcom/openminis/app/sandbox/RootfsInstallState$Installed;", "Lcom/openminis/app/sandbox/RootfsInstallState$Preparing;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RootfsInstallState {
    public static final int $stable = 0;

    public /* synthetic */ RootfsInstallState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Idle;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Idle extends RootfsInstallState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    private RootfsInstallState() {
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Preparing;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Preparing extends RootfsInstallState {
        public static final int $stable = 0;
        public static final Preparing INSTANCE = new Preparing();

        private Preparing() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Extracting;", "Lcom/openminis/app/sandbox/RootfsInstallState;", NotificationCompat.CATEGORY_PROGRESS, "", "<init>", "(F)V", "getProgress", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Extracting extends RootfsInstallState {
        public static final int $stable = 0;
        private final float progress;

        public static /* synthetic */ Extracting copy$default(Extracting extracting, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = extracting.progress;
            }
            return extracting.copy(f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getProgress() {
            return this.progress;
        }

        public final Extracting copy(float progress) {
            return new Extracting(progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Extracting) && Float.compare(this.progress, ((Extracting) other).progress) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.progress);
        }

        public String toString() {
            return "Extracting(progress=" + this.progress + ")";
        }

        public Extracting(float progress) {
            super(null);
            this.progress = progress;
        }

        public final float getProgress() {
            return this.progress;
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Downloading;", "Lcom/openminis/app/sandbox/RootfsInstallState;", NotificationCompat.CATEGORY_PROGRESS, "", "source", "", "<init>", "(FLjava/lang/String;)V", "getProgress", "()F", "getSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Downloading extends RootfsInstallState {
        public static final int $stable = 0;
        private final float progress;
        private final String source;

        public static /* synthetic */ Downloading copy$default(Downloading downloading, float f, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                f = downloading.progress;
            }
            if ((i & 2) != 0) {
                str = downloading.source;
            }
            return downloading.copy(f, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final Downloading copy(float progress, String source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new Downloading(progress, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Downloading)) {
                return false;
            }
            Downloading downloading = (Downloading) other;
            return Float.compare(this.progress, downloading.progress) == 0 && Intrinsics.areEqual(this.source, downloading.source);
        }

        public int hashCode() {
            return (Float.hashCode(this.progress) * 31) + this.source.hashCode();
        }

        public String toString() {
            return "Downloading(progress=" + this.progress + ", source=" + this.source + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Downloading(float progress, String source) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.progress = progress;
            this.source = source;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final String getSource() {
            return this.source;
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Finalizing;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Finalizing extends RootfsInstallState {
        public static final int $stable = 0;
        public static final Finalizing INSTANCE = new Finalizing();

        private Finalizing() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Installed;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Installed extends RootfsInstallState {
        public static final int $stable = 0;
        public static final Installed INSTANCE = new Installed();

        private Installed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RootfsManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/sandbox/RootfsInstallState$Failed;", "Lcom/openminis/app/sandbox/RootfsInstallState;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends RootfsInstallState {
        public static final int $stable = 0;
        private final String error;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.error;
            }
            return failed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Failed copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(String error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }
    }
}
