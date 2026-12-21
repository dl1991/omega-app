package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/omegabot/ui/OLayer;", "", "kind", "", "d", "", "width", "", "<init>", "(ILjava/lang/String;F)V", "getKind", "()I", "getD", "()Ljava/lang/String;", "getWidth", "()F", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OLayer {
    public static final int $stable = 0;
    public static final int ACCENT = 5;
    public static final int DOT = 3;
    public static final int DUO = 2;
    public static final int FILL = 1;
    public static final int INNER = 4;
    public static final int STROKE = 0;
    private final String d;
    private final int kind;
    private final float width;

    public OLayer(int kind, String d, float width) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.kind = kind;
        this.d = d;
        this.width = width;
    }

    public final String getD() {
        return this.d;
    }

    public final int getKind() {
        return this.kind;
    }

    public final float getWidth() {
        return this.width;
    }
}
