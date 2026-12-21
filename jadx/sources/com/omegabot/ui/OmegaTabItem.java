package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaComponents.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/omegabot/ui/OmegaTabItem;", "", "label", "", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "<init>", "(Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;)V", "getLabel", "()Ljava/lang/String;", "getGlyph", "()Lcom/omegabot/ui/OmegaGlyphDef;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaTabItem {
    public static final int $stable = 0;
    private final OmegaGlyphDef glyph;
    private final String label;

    public static /* synthetic */ OmegaTabItem copy$default(OmegaTabItem omegaTabItem, String str, OmegaGlyphDef omegaGlyphDef, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omegaTabItem.label;
        }
        if ((i & 2) != 0) {
            omegaGlyphDef = omegaTabItem.glyph;
        }
        return omegaTabItem.copy(str, omegaGlyphDef);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    public final OmegaTabItem copy(String label, OmegaGlyphDef glyph) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        return new OmegaTabItem(label, glyph);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaTabItem)) {
            return false;
        }
        OmegaTabItem omegaTabItem = (OmegaTabItem) other;
        return Intrinsics.areEqual(this.label, omegaTabItem.label) && Intrinsics.areEqual(this.glyph, omegaTabItem.glyph);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.glyph.hashCode();
    }

    public String toString() {
        return "OmegaTabItem(label=" + this.label + ", glyph=" + this.glyph + ")";
    }

    public OmegaTabItem(String label, OmegaGlyphDef glyph) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        this.label = label;
        this.glyph = glyph;
    }

    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    public final String getLabel() {
        return this.label;
    }
}
