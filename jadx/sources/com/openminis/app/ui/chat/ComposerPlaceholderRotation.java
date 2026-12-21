package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposerPlaceholderRotation.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/ComposerPlaceholderRotation;", "", "<init>", "()V", "DEFAULT_INDEX", "", "HINT_COUNT", "POOL_SIZE", "nextIndex", "current", "hasFocusedBefore", "", "sessionHasMessages", "screenReaderOn", "randomIndex", "Lkotlin/Function1;", "poolSize", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposerPlaceholderRotation {
    public static final int $stable = 0;
    public static final int DEFAULT_INDEX = 0;
    public static final int HINT_COUNT = 5;
    public static final ComposerPlaceholderRotation INSTANCE = new ComposerPlaceholderRotation();
    public static final int POOL_SIZE = 6;

    private ComposerPlaceholderRotation() {
    }

    public static /* synthetic */ int nextIndex$default(ComposerPlaceholderRotation composerPlaceholderRotation, int i, boolean z, boolean z2, boolean z3, Function1 function1, int i2, int i3, Object obj) {
        int i4;
        if ((i3 & 32) == 0) {
            i4 = i2;
        } else {
            i4 = 6;
        }
        return composerPlaceholderRotation.nextIndex(i, z, z2, z3, function1, i4);
    }

    public final int nextIndex(int current, boolean hasFocusedBefore, boolean sessionHasMessages, boolean screenReaderOn, Function1<? super Integer, Integer> randomIndex, int poolSize) {
        Intrinsics.checkNotNullParameter(randomIndex, "randomIndex");
        if (screenReaderOn) {
            return current;
        }
        if (!hasFocusedBefore && !sessionHasMessages) {
            return current;
        }
        boolean z = false;
        if (current >= 0 && current < poolSize) {
            z = true;
        }
        if (!z) {
            return randomIndex.invoke(Integer.valueOf(poolSize)).intValue();
        }
        int draw = randomIndex.invoke(Integer.valueOf(poolSize - 1)).intValue();
        return draw >= current ? draw + 1 : draw;
    }
}
