package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: EffectTuning.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/uistate/EffectTuning;", "", "<init>", "()V", "MAJOR_MIN", "", "MAJOR_SHARE", "", "NEAR", "SAME_FIELD", "FEW_ELEMENTS", "POINT_REGION", "SETTLE_MS", "", "RECHECK_MS", "PROBE_MS", "BUDGET_MS", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EffectTuning {
    public static final long BUDGET_MS = 2500;
    public static final int FEW_ELEMENTS = 3;
    public static final EffectTuning INSTANCE = new EffectTuning();
    public static final int MAJOR_MIN = 3;
    public static final double MAJOR_SHARE = 0.1d;
    public static final int NEAR = 50;
    public static final int POINT_REGION = 60;
    public static final long PROBE_MS = 1000;
    public static final long RECHECK_MS = 700;
    public static final int SAME_FIELD = 120;
    public static final long SETTLE_MS = 1500;

    private EffectTuning() {
    }
}
