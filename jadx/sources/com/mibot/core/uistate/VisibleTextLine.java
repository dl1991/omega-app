package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/uistate/VisibleTextLine;", "", "text", "", "bounds", "", "", "confidence", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;)V", "getText", "()Ljava/lang/String;", "getBounds", "()Ljava/util/List;", "getConfidence", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;)Lcom/mibot/core/uistate/VisibleTextLine;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisibleTextLine {
    private final List<Integer> bounds;
    private final Float confidence;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VisibleTextLine copy$default(VisibleTextLine visibleTextLine, String str, List list, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = visibleTextLine.text;
        }
        if ((i & 2) != 0) {
            list = visibleTextLine.bounds;
        }
        if ((i & 4) != 0) {
            f = visibleTextLine.confidence;
        }
        return visibleTextLine.copy(str, list, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<Integer> component2() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getConfidence() {
        return this.confidence;
    }

    public final VisibleTextLine copy(String text, List<Integer> bounds, Float confidence) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new VisibleTextLine(text, bounds, confidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisibleTextLine)) {
            return false;
        }
        VisibleTextLine visibleTextLine = (VisibleTextLine) other;
        return Intrinsics.areEqual(this.text, visibleTextLine.text) && Intrinsics.areEqual(this.bounds, visibleTextLine.bounds) && Intrinsics.areEqual((Object) this.confidence, (Object) visibleTextLine.confidence);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + this.bounds.hashCode()) * 31) + (this.confidence == null ? 0 : this.confidence.hashCode());
    }

    public String toString() {
        return "VisibleTextLine(text=" + this.text + ", bounds=" + this.bounds + ", confidence=" + this.confidence + ")";
    }

    public VisibleTextLine(String text, List<Integer> bounds, Float confidence) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.text = text;
        this.bounds = bounds;
        this.confidence = confidence;
    }

    public /* synthetic */ VisibleTextLine(String str, List list, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : f);
    }

    public final List<Integer> getBounds() {
        return this.bounds;
    }

    public final Float getConfidence() {
        return this.confidence;
    }

    public final String getText() {
        return this.text;
    }
}
