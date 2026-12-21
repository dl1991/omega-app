package com.openminis.app.mikova.voice;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceEngineFactory;", "", "<init>", "()V", "value", "", "fallbackNotice", "getFallbackNotice", "()Ljava/lang/String;", "build", "Lcom/openminis/app/mikova/voice/VoiceEngine;", "prefer", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "context", "Landroid/content/Context;", "isFallingBack", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceEngineFactory {
    private static volatile String fallbackNotice;
    public static final VoiceEngineFactory INSTANCE = new VoiceEngineFactory();
    public static final int $stable = 8;

    private VoiceEngineFactory() {
    }

    public final String getFallbackNotice() {
        return fallbackNotice;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    public final VoiceEngine build(VoiceEngineId prefer, Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(prefer, "prefer");
        Intrinsics.checkNotNullParameter(context, "context");
        Context app = context.getApplicationContext();
        boolean sherpa = prefer == VoiceEngineId.SHERPA;
        if (sherpa) {
            SherpaVoiceEngine.Companion companion = SherpaVoiceEngine.INSTANCE;
            Intrinsics.checkNotNull(app);
            z = companion.isUsable(app);
        }
        String str = null;
        if (z) {
            fallbackNotice = null;
            Intrinsics.checkNotNull(app);
            return new SherpaVoiceEngine(app);
        }
        Intrinsics.checkNotNull(app);
        PlatformVoiceEngine platform = new PlatformVoiceEngine(app);
        if (prefer == VoiceEngineId.SHERPA) {
            str = "离线引擎不可用,已用系统识别兜底";
        }
        fallbackNotice = str;
        return platform;
    }

    public final boolean isFallingBack(VoiceEngineId prefer, Context context) {
        Intrinsics.checkNotNullParameter(prefer, "prefer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefer == VoiceEngineId.SHERPA) {
            SherpaVoiceEngine.Companion companion = SherpaVoiceEngine.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (!companion.isUsable(applicationContext)) {
                return true;
            }
        }
        return false;
    }
}
