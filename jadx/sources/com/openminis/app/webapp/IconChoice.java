package com.openminis.app.webapp;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/webapp/IconChoice;", "", "<init>", "()V", "Preset", "Webpage", "Gallery", "Lcom/openminis/app/webapp/IconChoice$Gallery;", "Lcom/openminis/app/webapp/IconChoice$Preset;", "Lcom/openminis/app/webapp/IconChoice$Webpage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class IconChoice {
    public /* synthetic */ IconChoice(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/webapp/IconChoice$Preset;", "Lcom/openminis/app/webapp/IconChoice;", "preset", "Lcom/openminis/app/webapp/IconPreset;", "<init>", "(Lcom/openminis/app/webapp/IconPreset;)V", "getPreset", "()Lcom/openminis/app/webapp/IconPreset;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Preset extends IconChoice {
        public static final int $stable = 0;
        private final IconPreset preset;

        public static /* synthetic */ Preset copy$default(Preset preset, IconPreset iconPreset, int i, Object obj) {
            if ((i & 1) != 0) {
                iconPreset = preset.preset;
            }
            return preset.copy(iconPreset);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IconPreset getPreset() {
            return this.preset;
        }

        public final Preset copy(IconPreset preset) {
            Intrinsics.checkNotNullParameter(preset, "preset");
            return new Preset(preset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Preset) && this.preset == ((Preset) other).preset;
        }

        public int hashCode() {
            return this.preset.hashCode();
        }

        public String toString() {
            return "Preset(preset=" + this.preset + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preset(IconPreset preset) {
            super(null);
            Intrinsics.checkNotNullParameter(preset, "preset");
            this.preset = preset;
        }

        public final IconPreset getPreset() {
            return this.preset;
        }
    }

    private IconChoice() {
    }

    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/webapp/IconChoice$Webpage;", "Lcom/openminis/app/webapp/IconChoice;", "path", "", "<init>", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Webpage extends IconChoice {
        public static final int $stable = 0;
        private final String path;

        public static /* synthetic */ Webpage copy$default(Webpage webpage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = webpage.path;
            }
            return webpage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final Webpage copy(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Webpage(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Webpage) && Intrinsics.areEqual(this.path, ((Webpage) other).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "Webpage(path=" + this.path + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Webpage(String path) {
            super(null);
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/webapp/IconChoice$Gallery;", "Lcom/openminis/app/webapp/IconChoice;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gallery extends IconChoice {
        public static final int $stable = 8;
        private final Uri uri;

        public static /* synthetic */ Gallery copy$default(Gallery gallery, Uri uri, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = gallery.uri;
            }
            return gallery.copy(uri);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public final Gallery copy(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Gallery(uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Gallery) && Intrinsics.areEqual(this.uri, ((Gallery) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        public String toString() {
            return "Gallery(uri=" + this.uri + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gallery(Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }
}
