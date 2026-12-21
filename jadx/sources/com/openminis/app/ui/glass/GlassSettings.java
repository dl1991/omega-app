package com.openminis.app.ui.glass;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlassPrefs.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003J[\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\rHÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/openminis/app/ui/glass/GlassSettings;", "", "enabled", "", "mode", "Lcom/openminis/app/ui/glass/BackdropMode;", "photoPath", "", "dim", "", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "solidColor", "", "fogOverPhoto", "motion", "Lcom/openminis/app/ui/glass/BackdropMotion;", "<init>", "(ZLcom/openminis/app/ui/glass/BackdropMode;Ljava/lang/String;FLcom/openminis/app/ui/glass/GlassStyle;IZLcom/openminis/app/ui/glass/BackdropMotion;)V", "getEnabled", "()Z", "getMode", "()Lcom/openminis/app/ui/glass/BackdropMode;", "getPhotoPath", "()Ljava/lang/String;", "getDim", "()F", "getStyle", "()Lcom/openminis/app/ui/glass/GlassStyle;", "getSolidColor", "()I", "getFogOverPhoto", "getMotion", "()Lcom/openminis/app/ui/glass/BackdropMotion;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GlassSettings {
    public static final int $stable = 0;
    private final float dim;
    private final boolean enabled;
    private final boolean fogOverPhoto;
    private final BackdropMode mode;
    private final BackdropMotion motion;
    private final String photoPath;
    private final int solidColor;
    private final GlassStyle style;

    public GlassSettings() {
        this(false, null, null, 0.0f, null, 0, false, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BackdropMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhotoPath() {
        return this.photoPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getDim() {
        return this.dim;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GlassStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSolidColor() {
        return this.solidColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFogOverPhoto() {
        return this.fogOverPhoto;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BackdropMotion getMotion() {
        return this.motion;
    }

    public final GlassSettings copy(boolean enabled, BackdropMode mode, String photoPath, float dim, GlassStyle style, int solidColor, boolean fogOverPhoto, BackdropMotion motion) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(motion, "motion");
        return new GlassSettings(enabled, mode, photoPath, dim, style, solidColor, fogOverPhoto, motion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlassSettings)) {
            return false;
        }
        GlassSettings glassSettings = (GlassSettings) other;
        return this.enabled == glassSettings.enabled && this.mode == glassSettings.mode && Intrinsics.areEqual(this.photoPath, glassSettings.photoPath) && Float.compare(this.dim, glassSettings.dim) == 0 && this.style == glassSettings.style && this.solidColor == glassSettings.solidColor && this.fogOverPhoto == glassSettings.fogOverPhoto && this.motion == glassSettings.motion;
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.enabled) * 31) + this.mode.hashCode()) * 31) + (this.photoPath == null ? 0 : this.photoPath.hashCode())) * 31) + Float.hashCode(this.dim)) * 31) + this.style.hashCode()) * 31) + Integer.hashCode(this.solidColor)) * 31) + Boolean.hashCode(this.fogOverPhoto)) * 31) + this.motion.hashCode();
    }

    public String toString() {
        return "GlassSettings(enabled=" + this.enabled + ", mode=" + this.mode + ", photoPath=" + this.photoPath + ", dim=" + this.dim + ", style=" + this.style + ", solidColor=" + this.solidColor + ", fogOverPhoto=" + this.fogOverPhoto + ", motion=" + this.motion + ")";
    }

    public GlassSettings(boolean enabled, BackdropMode mode, String photoPath, float dim, GlassStyle style, int solidColor, boolean fogOverPhoto, BackdropMotion motion) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(motion, "motion");
        this.enabled = enabled;
        this.mode = mode;
        this.photoPath = photoPath;
        this.dim = dim;
        this.style = style;
        this.solidColor = solidColor;
        this.fogOverPhoto = fogOverPhoto;
        this.motion = motion;
    }

    public /* synthetic */ GlassSettings(boolean z, BackdropMode backdropMode, String str, float f, GlassStyle glassStyle, int i, boolean z2, BackdropMotion backdropMotion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? BackdropMode.AMBIENT : backdropMode, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? 0.55f : f, (i2 & 16) != 0 ? GlassStyle.DUSK : glassStyle, (i2 & 32) != 0 ? 0 : i, (i2 & 64) == 0 ? z2 : false, (i2 & 128) != 0 ? BackdropMotion.FULL : backdropMotion);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final BackdropMode getMode() {
        return this.mode;
    }

    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final float getDim() {
        return this.dim;
    }

    public final GlassStyle getStyle() {
        return this.style;
    }

    public final int getSolidColor() {
        return this.solidColor;
    }

    public final boolean getFogOverPhoto() {
        return this.fogOverPhoto;
    }

    public final BackdropMotion getMotion() {
        return this.motion;
    }
}
