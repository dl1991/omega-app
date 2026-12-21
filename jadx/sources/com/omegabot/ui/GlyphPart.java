package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIcons.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/omegabot/ui/GlyphPart;", "", "kind", "Lcom/omegabot/ui/PartKind;", "d", "", "strokeWidth", "", "<init>", "(Lcom/omegabot/ui/PartKind;Ljava/lang/String;Ljava/lang/Float;)V", "getKind", "()Lcom/omegabot/ui/PartKind;", "getD", "()Ljava/lang/String;", "getStrokeWidth", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(Lcom/omegabot/ui/PartKind;Ljava/lang/String;Ljava/lang/Float;)Lcom/omegabot/ui/GlyphPart;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GlyphPart {
    public static final int $stable = 0;
    private final String d;
    private final PartKind kind;
    private final Float strokeWidth;

    public static /* synthetic */ GlyphPart copy$default(GlyphPart glyphPart, PartKind partKind, String str, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            partKind = glyphPart.kind;
        }
        if ((i & 2) != 0) {
            str = glyphPart.d;
        }
        if ((i & 4) != 0) {
            f = glyphPart.strokeWidth;
        }
        return glyphPart.copy(partKind, str, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PartKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final GlyphPart copy(PartKind kind, String d, Float strokeWidth) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(d, "d");
        return new GlyphPart(kind, d, strokeWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlyphPart)) {
            return false;
        }
        GlyphPart glyphPart = (GlyphPart) other;
        return this.kind == glyphPart.kind && Intrinsics.areEqual(this.d, glyphPart.d) && Intrinsics.areEqual((Object) this.strokeWidth, (Object) glyphPart.strokeWidth);
    }

    public int hashCode() {
        return (((this.kind.hashCode() * 31) + this.d.hashCode()) * 31) + (this.strokeWidth == null ? 0 : this.strokeWidth.hashCode());
    }

    public String toString() {
        return "GlyphPart(kind=" + this.kind + ", d=" + this.d + ", strokeWidth=" + this.strokeWidth + ")";
    }

    public GlyphPart(PartKind kind, String d, Float strokeWidth) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(d, "d");
        this.kind = kind;
        this.d = d;
        this.strokeWidth = strokeWidth;
    }

    public /* synthetic */ GlyphPart(PartKind partKind, String str, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(partKind, str, (i & 4) != 0 ? null : f);
    }

    public final String getD() {
        return this.d;
    }

    public final PartKind getKind() {
        return this.kind;
    }

    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }
}
