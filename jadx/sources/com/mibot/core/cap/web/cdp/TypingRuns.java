package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/cap/web/cdp/TypingRuns;", "", "<init>", "()V", "keyable", "", "c", "", "split", "", "Lcom/mibot/core/cap/web/cdp/TypingRuns$Run;", "text", "", "Run", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypingRuns {
    public static final TypingRuns INSTANCE = new TypingRuns();

    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/cdp/TypingRuns$Run;", "", "text", "", "keyed", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getKeyed", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Run {
        private final boolean keyed;
        private final String text;

        public static /* synthetic */ Run copy$default(Run run, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = run.text;
            }
            if ((i & 2) != 0) {
                z = run.keyed;
            }
            return run.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getKeyed() {
            return this.keyed;
        }

        public final Run copy(String text, boolean keyed) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Run(text, keyed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Run)) {
                return false;
            }
            Run run = (Run) other;
            return Intrinsics.areEqual(this.text, run.text) && this.keyed == run.keyed;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.keyed);
        }

        public String toString() {
            return "Run(text=" + this.text + ", keyed=" + this.keyed + ")";
        }

        public Run(String text, boolean keyed) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.keyed = keyed;
        }

        public final boolean getKeyed() {
            return this.keyed;
        }

        public final String getText() {
            return this.text;
        }
    }

    private TypingRuns() {
    }

    public final boolean keyable(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' <= c && c < '[') {
            return true;
        }
        return ('0' <= c && c < ':') || c == ' ';
    }

    public final List<Run> split(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList out = new ArrayList();
        StringBuilder cur = new StringBuilder();
        Boolean keyed = null;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            boolean k = keyable(c);
            if (keyed != null && !Intrinsics.areEqual(Boolean.valueOf(k), keyed)) {
                String string = cur.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                out.add(new Run(string, keyed.booleanValue()));
                StringsKt.clear(cur);
            }
            keyed = Boolean.valueOf(k);
            cur.append(c);
        }
        if (keyed != null) {
            String string2 = cur.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            out.add(new Run(string2, keyed.booleanValue()));
        }
        return out;
    }
}
