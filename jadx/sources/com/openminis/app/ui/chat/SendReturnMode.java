package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SendReturnModeMenu.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nJ\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bJ\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005JZ\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/SendReturnMode;", "", "<init>", "()V", "PREF_NEWLINE", "", "PREF_SEND", "DISMISS_TAP_GUARD_MS", "", "sendsFromPref", "", "value", "prefFromSends", "sends", "tapShouldSend", "canActivate", "menuVisible", "msSinceMenuDismiss", "pivotFraction", "", "anchorCenter", "popupStart", "popupSize", "placement", "Lkotlin/Pair;", "anchorLeft", "anchorTop", "anchorRight", "anchorBottom", "windowWidth", "windowHeight", "popupWidth", "popupHeight", "gapPx", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SendReturnMode {
    public static final int $stable = 0;
    public static final long DISMISS_TAP_GUARD_MS = 350;
    public static final SendReturnMode INSTANCE = new SendReturnMode();
    public static final int PREF_NEWLINE = 0;
    public static final int PREF_SEND = 1;

    private SendReturnMode() {
    }

    public final boolean sendsFromPref(int value) {
        return value == 1;
    }

    public final int prefFromSends(boolean sends) {
        return sends ? 1 : 0;
    }

    public final boolean tapShouldSend(boolean canActivate, boolean menuVisible, long msSinceMenuDismiss) {
        if (canActivate && !menuVisible) {
            return msSinceMenuDismiss < 0 || msSinceMenuDismiss >= 350;
        }
        return false;
    }

    public final float pivotFraction(int anchorCenter, int popupStart, int popupSize) {
        if (popupSize <= 0) {
            return 0.5f;
        }
        return (anchorCenter - popupStart) / popupSize;
    }

    public final Pair<Integer, Integer> placement(int anchorLeft, int anchorTop, int anchorRight, int anchorBottom, int windowWidth, int windowHeight, int popupWidth, int popupHeight, int gapPx) {
        int x = RangesKt.coerceIn(anchorRight - popupWidth, 0, RangesKt.coerceAtLeast(windowWidth - popupWidth, 0));
        int above = (anchorTop - gapPx) - popupHeight;
        int y = above >= 0 ? above : anchorBottom + gapPx;
        return TuplesKt.to(Integer.valueOf(x), Integer.valueOf(RangesKt.coerceIn(y, 0, RangesKt.coerceAtLeast(windowHeight - popupHeight, 0))));
    }
}
