package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopConfirmPolicy.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J'\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/StopConfirmPolicy;", "", "<init>", "()V", "SETTINGS_KEY", "", "DEFAULT_ENABLED", "", "onTap", "Lcom/openminis/app/ui/chat/StopConfirmPolicy$TapAction;", "hasBackground", "confirmEnabled", "confirmStillApplies", "turnAtOpen", "", "turnNow", "isBusy", "(Ljava/lang/Long;Ljava/lang/Long;Z)Z", "TapAction", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopConfirmPolicy {
    public static final int $stable = 0;
    public static final boolean DEFAULT_ENABLED = false;
    public static final StopConfirmPolicy INSTANCE = new StopConfirmPolicy();
    public static final String SETTINGS_KEY = "chat.confirmBeforeStopping";

    private StopConfirmPolicy() {
    }

    /* JADX INFO: compiled from: StopConfirmPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/StopConfirmPolicy$TapAction;", "", "<init>", "(Ljava/lang/String;I)V", "CHOOSE_SCOPE", "CONFIRM_STOP", "STOP_NOW", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TapAction {
        CHOOSE_SCOPE,
        CONFIRM_STOP,
        STOP_NOW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<TapAction> getEntries() {
            return $ENTRIES;
        }
    }

    public final TapAction onTap(boolean hasBackground, boolean confirmEnabled) {
        if (hasBackground) {
            return TapAction.CHOOSE_SCOPE;
        }
        return confirmEnabled ? TapAction.CONFIRM_STOP : TapAction.STOP_NOW;
    }

    public final boolean confirmStillApplies(Long turnAtOpen, Long turnNow, boolean isBusy) {
        return isBusy && Intrinsics.areEqual(turnAtOpen, turnNow);
    }
}
