package com.openminis.app.ui.chat;

import android.content.Context;
import com.openminis.app.speech.ReadAloudPlayer;
import com.openminis.app.speech.VoiceOutputState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LazyReadAloudPlayer.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\fR\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/LazyReadAloudPlayer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "player", "Lcom/openminis/app/speech/ReadAloudPlayer;", "speak", "", "text", "", "stop", "shutdown", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyReadAloudPlayer {
    public static final int $stable = 8;
    private final Context appContext;
    private volatile ReadAloudPlayer player;

    public LazyReadAloudPlayer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
    }

    public final void speak(String text) {
        ReadAloudPlayer it;
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        VoiceOutputState.INSTANCE.activateForExplicitReadAloud();
        ReadAloudPlayer p = this.player;
        if (p == null) {
            synchronized (this) {
                it = this.player;
                if (it == null) {
                    Context appContext = this.appContext;
                    Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                    it = new ReadAloudPlayer(appContext);
                    this.player = it;
                }
            }
            p = it;
        }
        p.speak(text);
    }

    public final void stop() {
        ReadAloudPlayer readAloudPlayer = this.player;
        if (readAloudPlayer != null) {
            readAloudPlayer.stop();
        }
    }

    public final void shutdown() {
        synchronized (this) {
            ReadAloudPlayer readAloudPlayer = this.player;
            if (readAloudPlayer != null) {
                readAloudPlayer.shutdown();
            }
            this.player = null;
            Unit unit = Unit.INSTANCE;
        }
    }
}
