package com.omegabot.ui;

import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaFonts.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/omegabot/ui/FontFileSpec;", "", "file", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "source", "Lcom/omegabot/ui/FontSource;", "variable", "", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;Lcom/omegabot/ui/FontSource;Z)V", "getFile", "()Ljava/lang/String;", "getWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "getSource", "()Lcom/omegabot/ui/FontSource;", "getVariable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class FontFileSpec {
    private final String file;
    private final FontSource source;
    private final boolean variable;
    private final FontWeight weight;

    public static /* synthetic */ FontFileSpec copy$default(FontFileSpec fontFileSpec, String str, FontWeight fontWeight, FontSource fontSource, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontFileSpec.file;
        }
        if ((i & 2) != 0) {
            fontWeight = fontFileSpec.weight;
        }
        if ((i & 4) != 0) {
            fontSource = fontFileSpec.source;
        }
        if ((i & 8) != 0) {
            z = fontFileSpec.variable;
        }
        return fontFileSpec.copy(str, fontWeight, fontSource, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FontWeight getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FontSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getVariable() {
        return this.variable;
    }

    public final FontFileSpec copy(String file, FontWeight weight, FontSource source, boolean variable) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(source, "source");
        return new FontFileSpec(file, weight, source, variable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontFileSpec)) {
            return false;
        }
        FontFileSpec fontFileSpec = (FontFileSpec) other;
        return Intrinsics.areEqual(this.file, fontFileSpec.file) && Intrinsics.areEqual(this.weight, fontFileSpec.weight) && Intrinsics.areEqual(this.source, fontFileSpec.source) && this.variable == fontFileSpec.variable;
    }

    public int hashCode() {
        return (((((this.file.hashCode() * 31) + this.weight.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.variable);
    }

    public String toString() {
        return "FontFileSpec(file=" + this.file + ", weight=" + this.weight + ", source=" + this.source + ", variable=" + this.variable + ")";
    }

    public FontFileSpec(String file, FontWeight weight, FontSource source, boolean variable) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(source, "source");
        this.file = file;
        this.weight = weight;
        this.source = source;
        this.variable = variable;
    }

    public /* synthetic */ FontFileSpec(String str, FontWeight fontWeight, FontSource fontSource, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fontWeight, fontSource, (i & 8) != 0 ? false : z);
    }

    public final String getFile() {
        return this.file;
    }

    public final FontSource getSource() {
        return this.source;
    }

    public final boolean getVariable() {
        return this.variable;
    }

    public final FontWeight getWeight() {
        return this.weight;
    }
}
