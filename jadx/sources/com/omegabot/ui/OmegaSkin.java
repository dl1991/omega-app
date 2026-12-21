package com.omegabot.ui;

import androidx.autofill.HintConstants;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TileMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSkins.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u0010\u00109\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b:\u0010\u001fJ\u0010\u0010;\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b<\u0010\u001fJ\u0010\u0010=\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b>\u0010\u001fJ\u0010\u0010?\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b@\u0010\u001fJ\u0010\u0010A\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bB\u0010\u001fJ\u0010\u0010C\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bD\u0010\u001fJ\u0010\u0010E\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bF\u0010\u001fJ\u0010\u0010G\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bH\u0010\u001fJ\u0010\u0010I\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bJ\u0010\u001fJ\u0010\u0010K\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bL\u0010\u001fJ\u0010\u0010M\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bN\u0010\u001fJ\u0010\u0010O\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bP\u0010\u001fJ\u0010\u0010Q\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bR\u0010\u001fJº\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\tHÆ\u0001¢\u0006\u0004\bT\u0010UJ\u0013\u0010V\u001a\u00020\u00072\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\u000b\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0013\u0010\f\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b#\u0010\u001fR\u0013\u0010\r\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR\u0013\u0010\u000e\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b%\u0010\u001fR\u0013\u0010\u000f\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001fR\u0013\u0010\u0010\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001fR\u0013\u0010\u0011\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b(\u0010\u001fR\u0013\u0010\u0012\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b)\u0010\u001fR\u0013\u0010\u0013\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b*\u0010\u001fR\u0013\u0010\u0014\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0015\u001a\u00020\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b,\u0010\u001fR\u0011\u0010-\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001fR\u0011\u0010/\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b0\u0010\u001fR\u0011\u00101\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006["}, d2 = {"Lcom/omegabot/ui/OmegaSkin;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "tagline", "dark", "", "bg", "Landroidx/compose/ui/graphics/Color;", "surface", "surface2", "edge", "ink", "ink2", "ink3", "accent", "accent2", "onAccent", "ok", "warn", "bad", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getTagline", "getDark", "()Z", "getBg-0d7_KjU", "()J", "J", "getSurface-0d7_KjU", "getSurface2-0d7_KjU", "getEdge-0d7_KjU", "getInk-0d7_KjU", "getInk2-0d7_KjU", "getInk3-0d7_KjU", "getAccent-0d7_KjU", "getAccent2-0d7_KjU", "getOnAccent-0d7_KjU", "getOk-0d7_KjU", "getWarn-0d7_KjU", "getBad-0d7_KjU", "glass", "getGlass-0d7_KjU", "glassEdge", "getGlassEdge-0d7_KjU", "accentBrush", "Landroidx/compose/ui/graphics/Brush;", "getAccentBrush", "()Landroidx/compose/ui/graphics/Brush;", "component1", "component2", "component3", "component4", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "component11", "component11-0d7_KjU", "component12", "component12-0d7_KjU", "component13", "component13-0d7_KjU", "component14", "component14-0d7_KjU", "component15", "component15-0d7_KjU", "component16", "component16-0d7_KjU", "component17", "component17-0d7_KjU", "copy", "copy-mzUxJcs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJJJJJJJJJJ)Lcom/omegabot/ui/OmegaSkin;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaSkin {
    public static final int $stable = 0;
    private final long accent;
    private final long accent2;
    private final long bad;
    private final long bg;
    private final boolean dark;
    private final long edge;
    private final String id;
    private final long ink;
    private final long ink2;
    private final long ink3;
    private final String name;
    private final long ok;
    private final long onAccent;
    private final long surface;
    private final long surface2;
    private final String tagline;
    private final long warn;

    public /* synthetic */ OmegaSkin(String str, String str2, String str3, boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk2() {
        return this.ink2;
    }

    /* JADX INFO: renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk3() {
        return this.ink3;
    }

    /* JADX INFO: renamed from: component12-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: component13-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent2() {
        return this.accent2;
    }

    /* JADX INFO: renamed from: component14-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnAccent() {
        return this.onAccent;
    }

    /* JADX INFO: renamed from: component15-0d7_KjU, reason: not valid java name and from getter */
    public final long getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component16-0d7_KjU, reason: not valid java name and from getter */
    public final long getWarn() {
        return this.warn;
    }

    /* JADX INFO: renamed from: component17-0d7_KjU, reason: not valid java name and from getter */
    public final long getBad() {
        return this.bad;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTagline() {
        return this.tagline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getBg() {
        return this.bg;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getSurface2() {
        return this.surface2;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getEdge() {
        return this.edge;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk() {
        return this.ink;
    }

    /* JADX INFO: renamed from: copy-mzUxJcs, reason: not valid java name */
    public final OmegaSkin m9376copymzUxJcs(String id, String name, String tagline, boolean dark, long bg, long surface, long surface2, long edge, long ink, long ink2, long ink3, long accent, long accent2, long onAccent, long ok, long warn, long bad) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagline, "tagline");
        return new OmegaSkin(id, name, tagline, dark, bg, surface, surface2, edge, ink, ink2, ink3, accent, accent2, onAccent, ok, warn, bad, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaSkin)) {
            return false;
        }
        OmegaSkin omegaSkin = (OmegaSkin) other;
        return Intrinsics.areEqual(this.id, omegaSkin.id) && Intrinsics.areEqual(this.name, omegaSkin.name) && Intrinsics.areEqual(this.tagline, omegaSkin.tagline) && this.dark == omegaSkin.dark && Color.m5204equalsimpl0(this.bg, omegaSkin.bg) && Color.m5204equalsimpl0(this.surface, omegaSkin.surface) && Color.m5204equalsimpl0(this.surface2, omegaSkin.surface2) && Color.m5204equalsimpl0(this.edge, omegaSkin.edge) && Color.m5204equalsimpl0(this.ink, omegaSkin.ink) && Color.m5204equalsimpl0(this.ink2, omegaSkin.ink2) && Color.m5204equalsimpl0(this.ink3, omegaSkin.ink3) && Color.m5204equalsimpl0(this.accent, omegaSkin.accent) && Color.m5204equalsimpl0(this.accent2, omegaSkin.accent2) && Color.m5204equalsimpl0(this.onAccent, omegaSkin.onAccent) && Color.m5204equalsimpl0(this.ok, omegaSkin.ok) && Color.m5204equalsimpl0(this.warn, omegaSkin.warn) && Color.m5204equalsimpl0(this.bad, omegaSkin.bad);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.tagline.hashCode()) * 31) + Boolean.hashCode(this.dark)) * 31) + Color.m5210hashCodeimpl(this.bg)) * 31) + Color.m5210hashCodeimpl(this.surface)) * 31) + Color.m5210hashCodeimpl(this.surface2)) * 31) + Color.m5210hashCodeimpl(this.edge)) * 31) + Color.m5210hashCodeimpl(this.ink)) * 31) + Color.m5210hashCodeimpl(this.ink2)) * 31) + Color.m5210hashCodeimpl(this.ink3)) * 31) + Color.m5210hashCodeimpl(this.accent)) * 31) + Color.m5210hashCodeimpl(this.accent2)) * 31) + Color.m5210hashCodeimpl(this.onAccent)) * 31) + Color.m5210hashCodeimpl(this.ok)) * 31) + Color.m5210hashCodeimpl(this.warn)) * 31) + Color.m5210hashCodeimpl(this.bad);
    }

    public String toString() {
        return "OmegaSkin(id=" + this.id + ", name=" + this.name + ", tagline=" + this.tagline + ", dark=" + this.dark + ", bg=" + Color.m5211toStringimpl(this.bg) + ", surface=" + Color.m5211toStringimpl(this.surface) + ", surface2=" + Color.m5211toStringimpl(this.surface2) + ", edge=" + Color.m5211toStringimpl(this.edge) + ", ink=" + Color.m5211toStringimpl(this.ink) + ", ink2=" + Color.m5211toStringimpl(this.ink2) + ", ink3=" + Color.m5211toStringimpl(this.ink3) + ", accent=" + Color.m5211toStringimpl(this.accent) + ", accent2=" + Color.m5211toStringimpl(this.accent2) + ", onAccent=" + Color.m5211toStringimpl(this.onAccent) + ", ok=" + Color.m5211toStringimpl(this.ok) + ", warn=" + Color.m5211toStringimpl(this.warn) + ", bad=" + Color.m5211toStringimpl(this.bad) + ")";
    }

    private OmegaSkin(String id, String name, String tagline, boolean dark, long bg, long surface, long surface2, long edge, long ink, long ink2, long ink3, long accent, long accent2, long onAccent, long ok, long warn, long bad) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagline, "tagline");
        this.id = id;
        this.name = name;
        this.tagline = tagline;
        this.dark = dark;
        this.bg = bg;
        this.surface = surface;
        this.surface2 = surface2;
        this.edge = edge;
        this.ink = ink;
        this.ink2 = ink2;
        this.ink3 = ink3;
        this.accent = accent;
        this.accent2 = accent2;
        this.onAccent = onAccent;
        this.ok = ok;
        this.warn = warn;
        this.bad = bad;
    }

    public /* synthetic */ OmegaSkin(String str, String str2, String str3, boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, (i & 16384) != 0 ? ColorKt.Color(4281389400L) : j11, (32768 & i) != 0 ? ColorKt.Color(4294946848L) : j12, (i & 65536) != 0 ? ColorKt.Color(4294919482L) : j13, null);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final boolean getDark() {
        return this.dark;
    }

    /* JADX INFO: renamed from: getBg-0d7_KjU, reason: not valid java name */
    public final long m9380getBg0d7_KjU() {
        return this.bg;
    }

    /* JADX INFO: renamed from: getSurface-0d7_KjU, reason: not valid java name */
    public final long m9389getSurface0d7_KjU() {
        return this.surface;
    }

    /* JADX INFO: renamed from: getSurface2-0d7_KjU, reason: not valid java name */
    public final long m9390getSurface20d7_KjU() {
        return this.surface2;
    }

    /* JADX INFO: renamed from: getEdge-0d7_KjU, reason: not valid java name */
    public final long m9381getEdge0d7_KjU() {
        return this.edge;
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m9384getInk0d7_KjU() {
        return this.ink;
    }

    /* JADX INFO: renamed from: getInk2-0d7_KjU, reason: not valid java name */
    public final long m9385getInk20d7_KjU() {
        return this.ink2;
    }

    /* JADX INFO: renamed from: getInk3-0d7_KjU, reason: not valid java name */
    public final long m9386getInk30d7_KjU() {
        return this.ink3;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m9377getAccent0d7_KjU() {
        return this.accent;
    }

    /* JADX INFO: renamed from: getAccent2-0d7_KjU, reason: not valid java name */
    public final long m9378getAccent20d7_KjU() {
        return this.accent2;
    }

    /* JADX INFO: renamed from: getOnAccent-0d7_KjU, reason: not valid java name */
    public final long m9388getOnAccent0d7_KjU() {
        return this.onAccent;
    }

    /* JADX INFO: renamed from: getOk-0d7_KjU, reason: not valid java name */
    public final long m9387getOk0d7_KjU() {
        return this.ok;
    }

    /* JADX INFO: renamed from: getWarn-0d7_KjU, reason: not valid java name */
    public final long m9391getWarn0d7_KjU() {
        return this.warn;
    }

    /* JADX INFO: renamed from: getBad-0d7_KjU, reason: not valid java name */
    public final long m9379getBad0d7_KjU() {
        return this.bad;
    }

    /* JADX INFO: renamed from: getGlass-0d7_KjU, reason: not valid java name */
    public final long m9382getGlass0d7_KjU() {
        long jM5229getBlack0d7_KjU;
        int i;
        Object obj;
        float f;
        if (this.dark) {
            jM5229getBlack0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            i = 14;
            obj = null;
            f = 0.07f;
        } else {
            jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            i = 14;
            obj = null;
            f = 0.045f;
        }
        return Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
    }

    /* JADX INFO: renamed from: getGlassEdge-0d7_KjU, reason: not valid java name */
    public final long m9383getGlassEdge0d7_KjU() {
        long jM5229getBlack0d7_KjU;
        int i;
        Object obj;
        float f;
        if (this.dark) {
            jM5229getBlack0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            i = 14;
            obj = null;
            f = 0.12f;
        } else {
            jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            i = 14;
            obj = null;
            f = 0.08f;
        }
        return Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
    }

    public final Brush getAccentBrush() {
        return Brush.INSTANCE.m5164linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(this.accent), Color.m5193boximpl(this.accent2)}), (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0);
    }
}
