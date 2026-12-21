package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaTokens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010\u0010R\u0011\u0010!\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0011\u0010#\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lcom/omegabot/ui/OmegaTokens;", "", "<init>", "()V", "<set-?>", "Lcom/omegabot/ui/OmegaSkin;", "current", "getCurrent$app_githubDebug", "()Lcom/omegabot/ui/OmegaSkin;", "setCurrent$app_githubDebug", "(Lcom/omegabot/ui/OmegaSkin;)V", "current$delegate", "Landroidx/compose/runtime/MutableState;", "accent", "Landroidx/compose/ui/graphics/Color;", "getAccent-0d7_KjU", "()J", "accent2", "getAccent2-0d7_KjU", "onAccent", "getOnAccent-0d7_KjU", "ok", "getOk-0d7_KjU", "warn", "getWarn-0d7_KjU", "bad", "getBad-0d7_KjU", "ink", "getInk-0d7_KjU", "ink2", "getInk2-0d7_KjU", "surface", "getSurface-0d7_KjU", "surface2", "getSurface2-0d7_KjU", "edge", "getEdge-0d7_KjU", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaTokens {
    public static final int $stable = 0;
    public static final OmegaTokens INSTANCE = new OmegaTokens();

    /* JADX INFO: renamed from: current$delegate, reason: from kotlin metadata */
    private static final MutableState current = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OmegaSkins.INSTANCE.getOpenBot(), null, 2, null);

    private OmegaTokens() {
    }

    public final OmegaSkin getCurrent$app_githubDebug() {
        State $this$getValue$iv = current;
        return (OmegaSkin) $this$getValue$iv.getValue();
    }

    public final void setCurrent$app_githubDebug(OmegaSkin omegaSkin) {
        Intrinsics.checkNotNullParameter(omegaSkin, "<set-?>");
        MutableState $this$setValue$iv = current;
        $this$setValue$iv.setValue(omegaSkin);
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m9409getAccent0d7_KjU() {
        return getCurrent$app_githubDebug().m9377getAccent0d7_KjU();
    }

    /* JADX INFO: renamed from: getAccent2-0d7_KjU, reason: not valid java name */
    public final long m9410getAccent20d7_KjU() {
        return getCurrent$app_githubDebug().m9378getAccent20d7_KjU();
    }

    /* JADX INFO: renamed from: getOnAccent-0d7_KjU, reason: not valid java name */
    public final long m9416getOnAccent0d7_KjU() {
        return getCurrent$app_githubDebug().m9388getOnAccent0d7_KjU();
    }

    /* JADX INFO: renamed from: getOk-0d7_KjU, reason: not valid java name */
    public final long m9415getOk0d7_KjU() {
        return getCurrent$app_githubDebug().m9387getOk0d7_KjU();
    }

    /* JADX INFO: renamed from: getWarn-0d7_KjU, reason: not valid java name */
    public final long m9419getWarn0d7_KjU() {
        return getCurrent$app_githubDebug().m9391getWarn0d7_KjU();
    }

    /* JADX INFO: renamed from: getBad-0d7_KjU, reason: not valid java name */
    public final long m9411getBad0d7_KjU() {
        return getCurrent$app_githubDebug().m9379getBad0d7_KjU();
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m9413getInk0d7_KjU() {
        return getCurrent$app_githubDebug().m9384getInk0d7_KjU();
    }

    /* JADX INFO: renamed from: getInk2-0d7_KjU, reason: not valid java name */
    public final long m9414getInk20d7_KjU() {
        return getCurrent$app_githubDebug().m9385getInk20d7_KjU();
    }

    /* JADX INFO: renamed from: getSurface-0d7_KjU, reason: not valid java name */
    public final long m9417getSurface0d7_KjU() {
        return getCurrent$app_githubDebug().m9389getSurface0d7_KjU();
    }

    /* JADX INFO: renamed from: getSurface2-0d7_KjU, reason: not valid java name */
    public final long m9418getSurface20d7_KjU() {
        return getCurrent$app_githubDebug().m9390getSurface20d7_KjU();
    }

    /* JADX INFO: renamed from: getEdge-0d7_KjU, reason: not valid java name */
    public final long m9412getEdge0d7_KjU() {
        return getCurrent$app_githubDebug().m9381getEdge0d7_KjU();
    }
}
