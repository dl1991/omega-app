package com.openminis.app.provider;

import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DsmlLeak.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006J*\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/DsmlLeak;", "", "<init>", "()V", "MARKERS", "", "", "getMARKERS", "()Ljava/util/List;", "MAX_RETRIES", "", "marker", "reasoning", "isLeak", "", "turnHasText", "hasToolCalls", "finishReason", HelperHandoff.KEY_NEXT, "Lcom/openminis/app/provider/DsmlLeak$Step;", "retriesSoFar", "Step", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DsmlLeak {
    public static final int MAX_RETRIES = 2;
    public static final DsmlLeak INSTANCE = new DsmlLeak();
    private static final List<String> MARKERS = CollectionsKt.listOf((Object[]) new String[]{"｜DSML｜", "|DSML|", "<｜tool▁calls▁begin｜>", "<｜tool▁call▁begin｜>", "<｜tool▁sep｜>", "<｜tool▁call▁end｜>", "<｜tool▁calls▁end｜>", "tool_calls_begin", "tool_call_begin"});
    public static final int $stable = 8;

    private DsmlLeak() {
    }

    public final List<String> getMARKERS() {
        return MARKERS;
    }

    public final String marker(String reasoning) {
        String str = reasoning;
        Object obj = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        Iterable $this$firstOrNull$iv = MARKERS;
        for (Object element$iv : $this$firstOrNull$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) reasoning, (CharSequence) it, false, 2, (Object) null)) {
                obj = element$iv;
                break;
            }
        }
        return (String) obj;
    }

    public final boolean isLeak(boolean turnHasText, boolean hasToolCalls, String finishReason, String reasoning) {
        if (turnHasText || hasToolCalls) {
            return false;
        }
        return (Intrinsics.areEqual(finishReason, "stop") || Intrinsics.areEqual(finishReason, "end_turn")) && marker(reasoning) != null;
    }

    /* JADX INFO: compiled from: DsmlLeak.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/provider/DsmlLeak$Step;", "", "<init>", "()V", "Retry", "GiveUp", "Lcom/openminis/app/provider/DsmlLeak$Step$GiveUp;", "Lcom/openminis/app/provider/DsmlLeak$Step$Retry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Step {
        public static final int $stable = 0;

        public /* synthetic */ Step(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Step() {
        }

        /* JADX INFO: compiled from: DsmlLeak.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/DsmlLeak$Step$Retry;", "Lcom/openminis/app/provider/DsmlLeak$Step;", "attempt", "", "<init>", "(I)V", "getAttempt", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Retry extends Step {
            public static final int $stable = 0;
            private final int attempt;

            public static /* synthetic */ Retry copy$default(Retry retry, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = retry.attempt;
                }
                return retry.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getAttempt() {
                return this.attempt;
            }

            public final Retry copy(int attempt) {
                return new Retry(attempt);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Retry) && this.attempt == ((Retry) other).attempt;
            }

            public int hashCode() {
                return Integer.hashCode(this.attempt);
            }

            public String toString() {
                return "Retry(attempt=" + this.attempt + ")";
            }

            public Retry(int attempt) {
                super(null);
                this.attempt = attempt;
            }

            public final int getAttempt() {
                return this.attempt;
            }
        }

        /* JADX INFO: compiled from: DsmlLeak.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/provider/DsmlLeak$Step$GiveUp;", "Lcom/openminis/app/provider/DsmlLeak$Step;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GiveUp extends Step {
            public static final int $stable = 0;
            public static final GiveUp INSTANCE = new GiveUp();

            private GiveUp() {
                super(null);
            }
        }
    }

    public final Step next(int retriesSoFar) {
        return retriesSoFar < 2 ? new Step.Retry(retriesSoFar + 1) : Step.GiveUp.INSTANCE;
    }
}
