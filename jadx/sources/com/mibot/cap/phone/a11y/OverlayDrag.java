package com.mibot.cap.phone.a11y;

import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayDrag;", "", RootControl.KEY_START, "", "move", "dx", "", "dy", "end", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OverlayDrag {
    void end(float dx, float dy);

    void move(float dx, float dy);

    void start();
}
