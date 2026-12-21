package com.openminis.app.ui.chat;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadingAnchor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/ImeDictation;", "", "<init>", "()V", "recordingActive", "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImeDictation {
    public static final int $stable = 0;
    public static final ImeDictation INSTANCE = new ImeDictation();

    private ImeDictation() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public final boolean recordingActive(Context context) {
        Object objM13175constructorimpl;
        boolean z;
        List<AudioRecordingConfiguration> activeRecordingConfigurations;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            ImeDictation imeDictation = this;
            Object systemService = context.getSystemService("audio");
            AudioManager am = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (am == null || (activeRecordingConfigurations = am.getActiveRecordingConfigurations()) == null) {
                z = false;
            } else {
                z = true;
                if (!(!activeRecordingConfigurations.isEmpty())) {
                    z = false;
                }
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
