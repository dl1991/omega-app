package com.mibot.core.teach;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/teach/TeachWatch;", "", "<init>", "()V", "allowsCollecting", "", "controlVisible", "afterControlLost", "Lcom/mibot/core/teach/TeachPhase;", "phase", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachWatch {
    public static final TeachWatch INSTANCE = new TeachWatch();

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TeachPhase.values().length];
            try {
                iArr[TeachPhase.Recording.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TeachPhase.Paused.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TeachWatch() {
    }

    public final boolean allowsCollecting(boolean controlVisible) {
        return controlVisible;
    }

    public final TeachPhase afterControlLost(TeachPhase phase) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
            case 2:
                return TeachPhase.Interrupted;
            default:
                return phase;
        }
    }
}
