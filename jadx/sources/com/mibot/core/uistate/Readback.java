package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/uistate/Readback;", "", "text", "", "secret", "", "matches", "<init>", "(Ljava/lang/String;ZZ)V", "getText", "()Ljava/lang/String;", "getSecret", "()Z", "getMatches", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Readback {
    private final boolean matches;
    private final boolean secret;
    private final String text;

    public static /* synthetic */ Readback copy$default(Readback readback, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = readback.text;
        }
        if ((i & 2) != 0) {
            z = readback.secret;
        }
        if ((i & 4) != 0) {
            z2 = readback.matches;
        }
        return readback.copy(str, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMatches() {
        return this.matches;
    }

    public final Readback copy(String text, boolean secret, boolean matches) {
        return new Readback(text, secret, matches);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Readback)) {
            return false;
        }
        Readback readback = (Readback) other;
        return Intrinsics.areEqual(this.text, readback.text) && this.secret == readback.secret && this.matches == readback.matches;
    }

    public int hashCode() {
        return ((((this.text == null ? 0 : this.text.hashCode()) * 31) + Boolean.hashCode(this.secret)) * 31) + Boolean.hashCode(this.matches);
    }

    public String toString() {
        return "Readback(text=" + this.text + ", secret=" + this.secret + ", matches=" + this.matches + ")";
    }

    public Readback(String text, boolean secret, boolean matches) {
        this.text = text;
        this.secret = secret;
        this.matches = matches;
    }

    public final boolean getMatches() {
        return this.matches;
    }

    public final boolean getSecret() {
        return this.secret;
    }

    public final String getText() {
        return this.text;
    }
}
