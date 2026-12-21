package com.mibot.core.child;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.RunId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/child/ChildResult;", "", "id", "Lcom/mibot/core/run/RunId;", "phase", "Lcom/mibot/core/child/ChildPhase;", "text", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/child/ChildPhase;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-EeC5-jE", "()Ljava/lang/String;", "Ljava/lang/String;", "getPhase", "()Lcom/mibot/core/child/ChildPhase;", "getText", "component1", "component1-EeC5-jE", "component2", "component3", "copy", "copy-akuKA94", "(Ljava/lang/String;Lcom/mibot/core/child/ChildPhase;Ljava/lang/String;)Lcom/mibot/core/child/ChildResult;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChildResult {
    private final String id;
    private final ChildPhase phase;
    private final String text;

    public /* synthetic */ ChildResult(String str, ChildPhase childPhase, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, childPhase, str2);
    }

    /* JADX INFO: renamed from: copy-akuKA94$default, reason: not valid java name */
    public static /* synthetic */ ChildResult m8717copyakuKA94$default(ChildResult childResult, String str, ChildPhase childPhase, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = childResult.id;
        }
        if ((i & 2) != 0) {
            childPhase = childResult.phase;
        }
        if ((i & 4) != 0) {
            str2 = childResult.text;
        }
        return childResult.m8719copyakuKA94(str, childPhase, str2);
    }

    /* JADX INFO: renamed from: component1-EeC5-jE, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChildPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: copy-akuKA94, reason: not valid java name */
    public final ChildResult m8719copyakuKA94(String id, ChildPhase phase, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ChildResult(id, phase, text, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildResult)) {
            return false;
        }
        ChildResult childResult = (ChildResult) other;
        return RunId.m8827equalsimpl0(this.id, childResult.id) && this.phase == childResult.phase && Intrinsics.areEqual(this.text, childResult.text);
    }

    public int hashCode() {
        return (((RunId.m8828hashCodeimpl(this.id) * 31) + this.phase.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "ChildResult(id=" + RunId.m8829toStringimpl(this.id) + ", phase=" + this.phase + ", text=" + this.text + ")";
    }

    private ChildResult(String id, ChildPhase phase, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.phase = phase;
        this.text = text;
    }

    /* JADX INFO: renamed from: getId-EeC5-jE, reason: not valid java name */
    public final String m8720getIdEeC5jE() {
        return this.id;
    }

    public final ChildPhase getPhase() {
        return this.phase;
    }

    public final String getText() {
        return this.text;
    }
}
