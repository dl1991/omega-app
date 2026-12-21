package com.omegabot.ui;

import androidx.compose.ui.graphics.Color;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaMe.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\b&J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003Jp\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/omegabot/ui/MeRow;", "", ChatSearchUnits.TITLE, "", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "tint", "Landroidx/compose/ui/graphics/Color;", "sub", "trailing", "trailingColor", "route", "action", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;JLjava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getGlyph", "()Lcom/omegabot/ui/OmegaGlyphDef;", "getTint-0d7_KjU", "()J", "J", "getSub", "getTrailing", "getTrailingColor-QN2ZGVo", "()Landroidx/compose/ui/graphics/Color;", "getRoute", "getAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "component5", "component6", "component6-QN2ZGVo", "component7", "component8", "copy", "copy-lX_mPaY", "(Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;JLjava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/omegabot/ui/MeRow;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MeRow {
    private final Function0<Unit> action;
    private final OmegaGlyphDef glyph;
    private final String route;
    private final String sub;
    private final long tint;
    private final String title;
    private final String trailing;
    private final Color trailingColor;

    public /* synthetic */ MeRow(String str, OmegaGlyphDef omegaGlyphDef, long j, String str2, String str3, Color color, String str4, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, omegaGlyphDef, j, str2, str3, color, str4, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getTint() {
        return this.tint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTrailing() {
        return this.trailing;
    }

    /* JADX INFO: renamed from: component6-QN2ZGVo, reason: not valid java name and from getter */
    public final Color getTrailingColor() {
        return this.trailingColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public final Function0<Unit> component8() {
        return this.action;
    }

    /* JADX INFO: renamed from: copy-lX_mPaY, reason: not valid java name */
    public final MeRow m9095copylX_mPaY(String title, OmegaGlyphDef glyph, long tint, String sub, String trailing, Color trailingColor, String route, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        return new MeRow(title, glyph, tint, sub, trailing, trailingColor, route, action, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeRow)) {
            return false;
        }
        MeRow meRow = (MeRow) other;
        return Intrinsics.areEqual(this.title, meRow.title) && Intrinsics.areEqual(this.glyph, meRow.glyph) && Color.m5204equalsimpl0(this.tint, meRow.tint) && Intrinsics.areEqual(this.sub, meRow.sub) && Intrinsics.areEqual(this.trailing, meRow.trailing) && Intrinsics.areEqual(this.trailingColor, meRow.trailingColor) && Intrinsics.areEqual(this.route, meRow.route) && Intrinsics.areEqual(this.action, meRow.action);
    }

    public int hashCode() {
        return (((((((((((((this.title.hashCode() * 31) + this.glyph.hashCode()) * 31) + Color.m5210hashCodeimpl(this.tint)) * 31) + (this.sub == null ? 0 : this.sub.hashCode())) * 31) + (this.trailing == null ? 0 : this.trailing.hashCode())) * 31) + (this.trailingColor == null ? 0 : Color.m5210hashCodeimpl(this.trailingColor.m5213unboximpl()))) * 31) + (this.route == null ? 0 : this.route.hashCode())) * 31) + (this.action != null ? this.action.hashCode() : 0);
    }

    public String toString() {
        return "MeRow(title=" + this.title + ", glyph=" + this.glyph + ", tint=" + Color.m5211toStringimpl(this.tint) + ", sub=" + this.sub + ", trailing=" + this.trailing + ", trailingColor=" + this.trailingColor + ", route=" + this.route + ", action=" + this.action + ")";
    }

    private MeRow(String title, OmegaGlyphDef glyph, long tint, String sub, String trailing, Color trailingColor, String route, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        this.title = title;
        this.glyph = glyph;
        this.tint = tint;
        this.sub = sub;
        this.trailing = trailing;
        this.trailingColor = trailingColor;
        this.route = route;
        this.action = function0;
    }

    public /* synthetic */ MeRow(String str, OmegaGlyphDef omegaGlyphDef, long j, String str2, String str3, Color color, String str4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, omegaGlyphDef, j, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : color, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : function0, null);
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }

    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    public final String getRoute() {
        return this.route;
    }

    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: getTint-0d7_KjU, reason: not valid java name */
    public final long m9096getTint0d7_KjU() {
        return this.tint;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrailing() {
        return this.trailing;
    }

    /* JADX INFO: renamed from: getTrailingColor-QN2ZGVo, reason: not valid java name */
    public final Color m9097getTrailingColorQN2ZGVo() {
        return this.trailingColor;
    }
}
