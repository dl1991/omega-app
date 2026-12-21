package com.omegabot.ui;

import com.mibot.core.uistate.PageDialog;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/omegabot/ui/Suggestion;", "", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", ChatSearchUnits.TITLE, "", "sub", PageDialog.PROMPT, "<init>", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGlyph", "()Lcom/omegabot/ui/OmegaGlyphDef;", "getTitle", "()Ljava/lang/String;", "getSub", "getPrompt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class Suggestion {
    private final OmegaGlyphDef glyph;
    private final String prompt;
    private final String sub;
    private final String title;

    public static /* synthetic */ Suggestion copy$default(Suggestion suggestion, OmegaGlyphDef omegaGlyphDef, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            omegaGlyphDef = suggestion.glyph;
        }
        if ((i & 2) != 0) {
            str = suggestion.title;
        }
        if ((i & 4) != 0) {
            str2 = suggestion.sub;
        }
        if ((i & 8) != 0) {
            str3 = suggestion.prompt;
        }
        return suggestion.copy(omegaGlyphDef, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    public final Suggestion copy(OmegaGlyphDef glyph, String title, String sub, String prompt) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return new Suggestion(glyph, title, sub, prompt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) other;
        return Intrinsics.areEqual(this.glyph, suggestion.glyph) && Intrinsics.areEqual(this.title, suggestion.title) && Intrinsics.areEqual(this.sub, suggestion.sub) && Intrinsics.areEqual(this.prompt, suggestion.prompt);
    }

    public int hashCode() {
        return (((((this.glyph.hashCode() * 31) + this.title.hashCode()) * 31) + this.sub.hashCode()) * 31) + this.prompt.hashCode();
    }

    public String toString() {
        return "Suggestion(glyph=" + this.glyph + ", title=" + this.title + ", sub=" + this.sub + ", prompt=" + this.prompt + ")";
    }

    public Suggestion(OmegaGlyphDef glyph, String title, String sub, String prompt) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.glyph = glyph;
        this.title = title;
        this.sub = sub;
        this.prompt = prompt;
    }

    public final OmegaGlyphDef getGlyph() {
        return this.glyph;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getTitle() {
        return this.title;
    }
}
