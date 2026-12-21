package com.openminis.app.speech;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceAsrRetry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/speech/VoiceAsrWatchdog;", "", "<init>", "()V", "MIN_SECONDS", "", "MAX_SECONDS", "seconds", "audioSeconds", "pcmSeconds", "pcmBytes", "", "sampleRate", "wavSeconds", "wav", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceAsrWatchdog {
    public static final int $stable = 0;
    public static final VoiceAsrWatchdog INSTANCE = new VoiceAsrWatchdog();
    public static final double MAX_SECONDS = 120.0d;
    public static final double MIN_SECONDS = 8.0d;

    private VoiceAsrWatchdog() {
    }

    public final double seconds(double audioSeconds) {
        double d = 0.0d;
        if (!Double.isNaN(audioSeconds) && audioSeconds >= 0.0d) {
            d = audioSeconds;
        }
        double audio = d;
        return RangesKt.coerceIn(audio + 8.0d, 8.0d, 120.0d);
    }

    public static /* synthetic */ double pcmSeconds$default(VoiceAsrWatchdog voiceAsrWatchdog, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 16000;
        }
        return voiceAsrWatchdog.pcmSeconds(i, i2);
    }

    public final double pcmSeconds(int pcmBytes, int sampleRate) {
        if (sampleRate <= 0 || pcmBytes <= 0) {
            return 0.0d;
        }
        return (((double) pcmBytes) / 2.0d) / ((double) sampleRate);
    }

    public final double wavSeconds(byte[] wav) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        if (wav.length <= 44) {
            return 0.0d;
        }
        long rate = (((long) wav[28]) & 255) | ((((long) wav[29]) & 255) << 8) | ((((long) wav[30]) & 255) << 16) | ((255 & ((long) wav[31])) << 24);
        if (rate <= 0) {
            return 0.0d;
        }
        return ((double) (wav.length - 44)) / rate;
    }
}
