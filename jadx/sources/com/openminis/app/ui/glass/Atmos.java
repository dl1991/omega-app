package com.openminis.app.ui.glass;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Atmosphere.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u0015J\u0010\u0010)\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u0015J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u0015J\t\u0010-\u001a\u00020\bHÆ\u0003J\u0010\u0010.\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010\u0015J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\u0092\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020?HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006@"}, d2 = {"Lcom/openminis/app/ui/glass/Atmos;", "", "top", "Landroidx/compose/ui/graphics/Color;", "mid", "bottom", "haze", "hazeAmount", "", "glow", "glowX", "glowY", "glowAmount", "stars", "rain", "snow", "dark", "", "<init>", "(JJJJFJFFFFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTop-0d7_KjU", "()J", "J", "getMid-0d7_KjU", "getBottom-0d7_KjU", "getHaze-0d7_KjU", "getHazeAmount", "()F", "getGlow-0d7_KjU", "getGlowX", "getGlowY", "getGlowAmount", "getStars", "getRain", "getSnow", "getDark", "()Z", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component6", "component6-0d7_KjU", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "copy-HJUTxJo", "(JJJJFJFFFFFFZ)Lcom/openminis/app/ui/glass/Atmos;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Atmos {
    public static final int $stable = 0;
    private final long bottom;
    private final boolean dark;
    private final long glow;
    private final float glowAmount;
    private final float glowX;
    private final float glowY;
    private final long haze;
    private final float hazeAmount;
    private final long mid;
    private final float rain;
    private final float snow;
    private final float stars;
    private final long top;

    public /* synthetic */ Atmos(long j, long j2, long j3, long j4, float f, long j5, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, f, j5, f2, f3, f4, f5, f6, f7, z);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getStars() {
        return this.stars;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getRain() {
        return this.rain;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getSnow() {
        return this.snow;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getHaze() {
        return this.haze;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getHazeAmount() {
        return this.hazeAmount;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getGlow() {
        return this.glow;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getGlowX() {
        return this.glowX;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getGlowY() {
        return this.glowY;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getGlowAmount() {
        return this.glowAmount;
    }

    /* JADX INFO: renamed from: copy-HJUTxJo, reason: not valid java name */
    public final Atmos m11183copyHJUTxJo(long top, long mid, long bottom, long haze, float hazeAmount, long glow, float glowX, float glowY, float glowAmount, float stars, float rain, float snow, boolean dark) {
        return new Atmos(top, mid, bottom, haze, hazeAmount, glow, glowX, glowY, glowAmount, stars, rain, snow, dark, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Atmos)) {
            return false;
        }
        Atmos atmos = (Atmos) other;
        return Color.m5204equalsimpl0(this.top, atmos.top) && Color.m5204equalsimpl0(this.mid, atmos.mid) && Color.m5204equalsimpl0(this.bottom, atmos.bottom) && Color.m5204equalsimpl0(this.haze, atmos.haze) && Float.compare(this.hazeAmount, atmos.hazeAmount) == 0 && Color.m5204equalsimpl0(this.glow, atmos.glow) && Float.compare(this.glowX, atmos.glowX) == 0 && Float.compare(this.glowY, atmos.glowY) == 0 && Float.compare(this.glowAmount, atmos.glowAmount) == 0 && Float.compare(this.stars, atmos.stars) == 0 && Float.compare(this.rain, atmos.rain) == 0 && Float.compare(this.snow, atmos.snow) == 0 && this.dark == atmos.dark;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Color.m5210hashCodeimpl(this.top) * 31) + Color.m5210hashCodeimpl(this.mid)) * 31) + Color.m5210hashCodeimpl(this.bottom)) * 31) + Color.m5210hashCodeimpl(this.haze)) * 31) + Float.hashCode(this.hazeAmount)) * 31) + Color.m5210hashCodeimpl(this.glow)) * 31) + Float.hashCode(this.glowX)) * 31) + Float.hashCode(this.glowY)) * 31) + Float.hashCode(this.glowAmount)) * 31) + Float.hashCode(this.stars)) * 31) + Float.hashCode(this.rain)) * 31) + Float.hashCode(this.snow)) * 31) + Boolean.hashCode(this.dark);
    }

    public String toString() {
        return "Atmos(top=" + Color.m5211toStringimpl(this.top) + ", mid=" + Color.m5211toStringimpl(this.mid) + ", bottom=" + Color.m5211toStringimpl(this.bottom) + ", haze=" + Color.m5211toStringimpl(this.haze) + ", hazeAmount=" + this.hazeAmount + ", glow=" + Color.m5211toStringimpl(this.glow) + ", glowX=" + this.glowX + ", glowY=" + this.glowY + ", glowAmount=" + this.glowAmount + ", stars=" + this.stars + ", rain=" + this.rain + ", snow=" + this.snow + ", dark=" + this.dark + ")";
    }

    private Atmos(long top, long mid, long bottom, long haze, float hazeAmount, long glow, float glowX, float glowY, float glowAmount, float stars, float rain, float snow, boolean dark) {
        this.top = top;
        this.mid = mid;
        this.bottom = bottom;
        this.haze = haze;
        this.hazeAmount = hazeAmount;
        this.glow = glow;
        this.glowX = glowX;
        this.glowY = glowY;
        this.glowAmount = glowAmount;
        this.stars = stars;
        this.rain = rain;
        this.snow = snow;
        this.dark = dark;
    }

    /* JADX INFO: renamed from: getTop-0d7_KjU, reason: not valid java name */
    public final long m11188getTop0d7_KjU() {
        return this.top;
    }

    /* JADX INFO: renamed from: getMid-0d7_KjU, reason: not valid java name */
    public final long m11187getMid0d7_KjU() {
        return this.mid;
    }

    /* JADX INFO: renamed from: getBottom-0d7_KjU, reason: not valid java name */
    public final long m11184getBottom0d7_KjU() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getHaze-0d7_KjU, reason: not valid java name */
    public final long m11186getHaze0d7_KjU() {
        return this.haze;
    }

    public final float getHazeAmount() {
        return this.hazeAmount;
    }

    /* JADX INFO: renamed from: getGlow-0d7_KjU, reason: not valid java name */
    public final long m11185getGlow0d7_KjU() {
        return this.glow;
    }

    public final float getGlowX() {
        return this.glowX;
    }

    public final float getGlowY() {
        return this.glowY;
    }

    public final float getGlowAmount() {
        return this.glowAmount;
    }

    public final float getStars() {
        return this.stars;
    }

    public final float getRain() {
        return this.rain;
    }

    public final float getSnow() {
        return this.snow;
    }

    public final boolean getDark() {
        return this.dark;
    }
}
