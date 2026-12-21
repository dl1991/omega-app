package com.omegabot.ui;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/omegabot/ui/McpPreset;", "", HintConstants.AUTOFILL_HINT_NAME, "", "desc", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "json", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDesc", "getGlyph", "()Lcom/omegabot/ui/OmegaGlyphDef;", "getJson", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class McpPreset {
    private final String desc;
    private final OmegaGlyphDef glyph;
    private final String json;
    private final String name;

    public static /* synthetic */ McpPreset copy$default(McpPreset mcpPreset, String str, String str2, OmegaGlyphDef omegaGlyphDef, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpPreset.name;
        }
        if ((i & 2) != 0) {
            str2 = mcpPreset.desc;
        }
        if ((i & 4) != 0) {
            omegaGlyphDef = mcpPreset.glyph;
        }
        if ((i & 8) != 0) {
            str3 = mcpPreset.json;
        }
        return mcpPreset.copy(str, str2, omegaGlyphDef, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJson() {
        return this.json;
    }

    public final McpPreset copy(String name, String desc, OmegaGlyphDef glyph, String json) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(json, "json");
        return new McpPreset(name, desc, glyph, json);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpPreset)) {
            return false;
        }
        McpPreset mcpPreset = (McpPreset) other;
        return Intrinsics.areEqual(this.name, mcpPreset.name) && Intrinsics.areEqual(this.desc, mcpPreset.desc) && Intrinsics.areEqual(this.glyph, mcpPreset.glyph) && Intrinsics.areEqual(this.json, mcpPreset.json);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.desc.hashCode()) * 31) + this.glyph.hashCode()) * 31) + this.json.hashCode();
    }

    public String toString() {
        return "McpPreset(name=" + this.name + ", desc=" + this.desc + ", glyph=" + this.glyph + ", json=" + this.json + ")";
    }

    public McpPreset(String name, String desc, OmegaGlyphDef glyph, String json) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(json, "json");
        this.name = name;
        this.desc = desc;
        this.glyph = glyph;
        this.json = json;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    public final String getJson() {
        return this.json;
    }

    public final String getName() {
        return this.name;
    }
}
