package com.omegabot.ui;

import com.mibot.core.uistate.UiStates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/omegabot/ui/OPair;", "", "normal", "Lcom/omegabot/ui/OGlyph;", UiStates.SELECTED, "<init>", "(Lcom/omegabot/ui/OGlyph;Lcom/omegabot/ui/OGlyph;)V", "getNormal", "()Lcom/omegabot/ui/OGlyph;", "getSelected", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OPair {
    public static final int $stable = 0;
    private final OGlyph normal;
    private final OGlyph selected;

    public OPair(OGlyph normal, OGlyph selected) {
        Intrinsics.checkNotNullParameter(normal, "normal");
        this.normal = normal;
        this.selected = selected;
    }

    public final OGlyph getNormal() {
        return this.normal;
    }

    public final OGlyph getSelected() {
        return this.selected;
    }
}
