package com.mibot.cap.phone.a11y;

import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayHold;", "", RootControl.KEY_START, "", "rawX", "", "rawY", "move", "end", "cancel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OverlayHold {
    void cancel();

    void end(float rawX, float rawY);

    void move(float rawX, float rawY);

    void start(float rawX, float rawY);
}
