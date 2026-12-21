package com.mibot.cap.phone.shell;

import kotlin.Metadata;

/* JADX INFO: compiled from: DisplayOrientation.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/phone/shell/DisplayOrientation;", "", "<init>", "()V", "rotation", "", "bufferWidth", "bufferHeight", "current", "appWidth", "appHeight", "requestedOrientation", "(IIIIII)Ljava/lang/Integer;", "requestedLandscape", "", "orientation", "(I)Ljava/lang/Boolean;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayOrientation {
    public static final int $stable = 0;
    public static final DisplayOrientation INSTANCE = new DisplayOrientation();

    private DisplayOrientation() {
    }

    public static /* synthetic */ Integer rotation$default(DisplayOrientation displayOrientation, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        int i8;
        if ((i7 & 32) == 0) {
            i8 = i6;
        } else {
            i8 = -1;
        }
        return displayOrientation.rotation(i, i2, i3, i4, i5, i8);
    }

    public final Integer rotation(int bufferWidth, int bufferHeight, int current, int appWidth, int appHeight, int requestedOrientation) {
        boolean appLandscape;
        boolean currentLandscape;
        if (bufferWidth == bufferHeight) {
            return null;
        }
        if (appWidth > 0 && appHeight > 0 && appWidth != appHeight) {
            appLandscape = appWidth > appHeight;
        } else {
            Boolean boolRequestedLandscape = requestedLandscape(requestedOrientation);
            if (boolRequestedLandscape == null) {
                return null;
            }
            appLandscape = boolRequestedLandscape.booleanValue();
        }
        boolean naturalLandscape = bufferWidth > bufferHeight;
        if (current % 2 == 0) {
            currentLandscape = naturalLandscape;
        } else {
            currentLandscape = !naturalLandscape;
        }
        if (currentLandscape == appLandscape) {
            return null;
        }
        return naturalLandscape == appLandscape ? 0 : 1;
    }

    private final Boolean requestedLandscape(int orientation) {
        switch (orientation) {
            case 0:
            case 6:
            case 8:
            case 11:
                return true;
            case 1:
            case 7:
            case 9:
            case 12:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            default:
                return null;
        }
    }
}
