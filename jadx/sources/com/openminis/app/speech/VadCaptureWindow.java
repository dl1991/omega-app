package com.openminis.app.speech;

import kotlin.Metadata;

/* JADX INFO: compiled from: VadCaptureWindow.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/speech/VadCaptureWindow;", "", "<init>", "()V", "tailFrames", "", "sampleRate", "frameSamples", "tailSeconds", "", "prerollCapacityBytes", "prerollSeconds", "expectedFlushSeconds", "prerollHeldSeconds", "confirmedSeconds", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VadCaptureWindow {
    public static final int $stable = 0;
    public static final VadCaptureWindow INSTANCE = new VadCaptureWindow();

    private VadCaptureWindow() {
    }

    public final int tailFrames(int sampleRate, int frameSamples, float tailSeconds) {
        return (int) ((sampleRate * tailSeconds) / frameSamples);
    }

    public final int prerollCapacityBytes(int sampleRate, float prerollSeconds) {
        return ((int) (sampleRate * prerollSeconds)) * 2;
    }

    public final float expectedFlushSeconds(float prerollHeldSeconds, float confirmedSeconds) {
        return prerollHeldSeconds + confirmedSeconds;
    }
}
