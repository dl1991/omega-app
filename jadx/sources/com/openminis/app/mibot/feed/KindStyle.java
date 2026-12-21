package com.openminis.app.mibot.feed;

import androidx.compose.ui.graphics.Color;
import com.openminis.app.mibot.design.LineGlyph;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedPage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006!"}, d2 = {"Lcom/openminis/app/mibot/feed/KindStyle;", "", "glyph", "Lcom/openminis/app/mibot/design/LineGlyph;", "color", "Landroidx/compose/ui/graphics/Color;", "zh", "", "en", "<init>", "(Lcom/openminis/app/mibot/design/LineGlyph;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getGlyph", "()Lcom/openminis/app/mibot/design/LineGlyph;", "getColor-0d7_KjU", "()J", "J", "getZh", "()Ljava/lang/String;", "getEn", "component1", "component2", "component2-0d7_KjU", "component3", "component4", "copy", "copy-RPmYEkk", "(Lcom/openminis/app/mibot/design/LineGlyph;JLjava/lang/String;Ljava/lang/String;)Lcom/openminis/app/mibot/feed/KindStyle;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class KindStyle {
    private final long color;
    private final String en;
    private final LineGlyph glyph;
    private final String zh;

    public /* synthetic */ KindStyle(LineGlyph lineGlyph, long j, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(lineGlyph, j, str, str2);
    }

    /* JADX INFO: renamed from: copy-RPmYEkk$default, reason: not valid java name */
    public static /* synthetic */ KindStyle m9868copyRPmYEkk$default(KindStyle kindStyle, LineGlyph lineGlyph, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            lineGlyph = kindStyle.glyph;
        }
        if ((i & 2) != 0) {
            j = kindStyle.color;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str = kindStyle.zh;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = kindStyle.en;
        }
        return kindStyle.m9870copyRPmYEkk(lineGlyph, j2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LineGlyph getGlyph() {
        return this.glyph;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZh() {
        return this.zh;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEn() {
        return this.en;
    }

    /* JADX INFO: renamed from: copy-RPmYEkk, reason: not valid java name */
    public final KindStyle m9870copyRPmYEkk(LineGlyph glyph, long color, String zh, String en) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(zh, "zh");
        Intrinsics.checkNotNullParameter(en, "en");
        return new KindStyle(glyph, color, zh, en, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KindStyle)) {
            return false;
        }
        KindStyle kindStyle = (KindStyle) other;
        return Intrinsics.areEqual(this.glyph, kindStyle.glyph) && Color.m5204equalsimpl0(this.color, kindStyle.color) && Intrinsics.areEqual(this.zh, kindStyle.zh) && Intrinsics.areEqual(this.en, kindStyle.en);
    }

    public int hashCode() {
        return (((((this.glyph.hashCode() * 31) + Color.m5210hashCodeimpl(this.color)) * 31) + this.zh.hashCode()) * 31) + this.en.hashCode();
    }

    public String toString() {
        return "KindStyle(glyph=" + this.glyph + ", color=" + Color.m5211toStringimpl(this.color) + ", zh=" + this.zh + ", en=" + this.en + ")";
    }

    private KindStyle(LineGlyph glyph, long color, String zh, String en) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(zh, "zh");
        Intrinsics.checkNotNullParameter(en, "en");
        this.glyph = glyph;
        this.color = color;
        this.zh = zh;
        this.en = en;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m9871getColor0d7_KjU() {
        return this.color;
    }

    public final String getEn() {
        return this.en;
    }

    public final LineGlyph getGlyph() {
        return this.glyph;
    }

    public final String getZh() {
        return this.zh;
    }
}
