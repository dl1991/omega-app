package com.openminis.app.speech;

import android.media.audiofx.LoudnessEnhancer;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ReadAloudBoost.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/speech/ReadAloudBoost;", "", "sessionId", "", "<init>", "(I)V", "enhancer", "Landroid/media/audiofx/LoudnessEnhancer;", "failed", "", "lastGainMb", "apply", "", "volume", "", "release", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadAloudBoost {
    private static final String TAG = "ReadAloud";
    private LoudnessEnhancer enhancer;
    private boolean failed;
    private int lastGainMb;
    private final int sessionId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ReadAloudBoost(int sessionId) {
        this.sessionId = sessionId;
    }

    public final void apply(float volume) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        int gainMb = INSTANCE.boostMillibels(volume);
        if (gainMb != this.lastGainMb || (gainMb != 0 && this.enhancer == null)) {
            this.lastGainMb = gainMb;
            if (gainMb <= 0) {
                LoudnessEnhancer $this$apply_u24lambda_u240 = this.enhancer;
                if ($this$apply_u24lambda_u240 != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        $this$apply_u24lambda_u240.setEnabled(false);
                        objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m13174boximpl(objM13175constructorimpl3);
                    return;
                }
                return;
            }
            if (this.failed || this.sessionId == 0) {
                return;
            }
            LoudnessEnhancer fx = this.enhancer;
            if (fx == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ReadAloudBoost $this$apply_u24lambda_u241 = this;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(new LoudnessEnhancer($this$apply_u24lambda_u241.sessionId));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                if (it != null) {
                    this.failed = true;
                    AppLogger.INSTANCE.error(TAG, "LoudnessEnhancer unavailable on session " + this.sessionId + ", read-aloud stays at 100%: " + it);
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = null;
                }
                fx = (LoudnessEnhancer) objM13175constructorimpl2;
                if (fx != null) {
                    this.enhancer = fx;
                } else {
                    fx = null;
                }
                if (fx == null) {
                    return;
                }
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                LoudnessEnhancer $this$apply_u24lambda_u244 = fx;
                $this$apply_u24lambda_u244.setTargetGain(gainMb);
                $this$apply_u24lambda_u244.setEnabled(true);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it2 != null) {
                AppLogger.INSTANCE.error(TAG, "LoudnessEnhancer gain " + gainMb + " mB rejected: " + it2);
            }
        }
    }

    public final void release() {
        Object objM13175constructorimpl;
        LoudnessEnhancer $this$release_u24lambda_u246 = this.enhancer;
        if ($this$release_u24lambda_u246 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                $this$release_u24lambda_u246.release();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.enhancer = null;
        this.lastGainMb = 0;
    }

    /* JADX INFO: compiled from: ReadAloudBoost.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/ReadAloudBoost$Companion;", "", "<init>", "()V", "TAG", "", "linearGain", "", "volume", "boostMillibels", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float linearGain(float volume) {
            return RangesKt.coerceIn(volume, 0.0f, 1.0f);
        }

        public final int boostMillibels(float volume) {
            if (volume <= 1.0f || Float.isNaN(volume)) {
                return 0;
            }
            return MathKt.roundToInt(Math.log10(volume) * 2000.0d);
        }
    }
}
