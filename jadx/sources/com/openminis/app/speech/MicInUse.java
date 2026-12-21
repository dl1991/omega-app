package com.openminis.app.speech;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MicInUse.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/speech/MicInUse;", "", "<init>", "()V", "classify", "Lcom/openminis/app/speech/RecognitionError;", "callActive", "", "silenced", "captureFailure", "context", "Landroid/content/Context;", "audioSessionId", "", "(Landroid/content/Context;Ljava/lang/Integer;)Lcom/openminis/app/speech/RecognitionError;", "isCallMode", "mode", "isCallMode$app_githubDebug", "isCallActive", "isSilenced", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MicInUse {
    public static final int $stable = 0;
    public static final MicInUse INSTANCE = new MicInUse();

    private MicInUse() {
    }

    public final RecognitionError classify(boolean callActive, boolean silenced) {
        return (callActive || silenced) ? RecognitionError.MIC_IN_USE : RecognitionError.AUDIO_ERROR;
    }

    public static /* synthetic */ RecognitionError captureFailure$default(MicInUse micInUse, Context context, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return micInUse.captureFailure(context, num);
    }

    public final RecognitionError captureFailure(Context context, Integer audioSessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsCallActive = isCallActive(context);
        boolean z = false;
        if (audioSessionId != null) {
            int it = audioSessionId.intValue();
            if (INSTANCE.isSilenced(context, it)) {
                z = true;
            }
        }
        return classify(zIsCallActive, z);
    }

    public final boolean isCallMode$app_githubDebug(int mode) {
        switch (mode) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public final boolean isCallActive(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            MicInUse $this$isCallActive_u24lambda_u241 = this;
            Object systemService = context.getSystemService("audio");
            AudioManager am = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (am == null) {
                return false;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf($this$isCallActive_u24lambda_u241.isCallMode$app_githubDebug(am.getMode())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean isSilenced(Context context, int audioSessionId) {
        Object objM13175constructorimpl;
        boolean z;
        AudioRecordingConfiguration it;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MicInUse micInUse = this;
            Object systemService = context.getSystemService("audio");
            AudioManager am = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (am == null) {
                return false;
            }
            Iterable activeRecordingConfigurations = am.getActiveRecordingConfigurations();
            Intrinsics.checkNotNullExpressionValue(activeRecordingConfigurations, "getActiveRecordingConfigurations(...)");
            Iterable $this$any$iv = activeRecordingConfigurations;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (AudioRecordingConfiguration) element$iv;
                    z = true;
                } while (!(it.getClientAudioSessionId() == audioSessionId && it.isClientSilenced()));
            } else {
                z = false;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }
}
