package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0015R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsageHintLifecycle;", "", "<init>", "()V", "value", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "hint", "getHint", "()Lcom/openminis/app/ui/chat/ContextUsageHint;", "", "hasProtectedFirstFocus", "getHasProtectedFirstFocus", "()Z", "lastAcceptedGeneration", "", "isShowing", "present", "candidate", "onFocusGained", "onImeShown", "onTextChanged", "", "text", "", "retire", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextUsageHintLifecycle {
    public static final int $stable = 8;
    private boolean hasProtectedFirstFocus;
    private ContextUsageHint hint;
    private int lastAcceptedGeneration = -1;

    public final ContextUsageHint getHint() {
        return this.hint;
    }

    public final boolean getHasProtectedFirstFocus() {
        return this.hasProtectedFirstFocus;
    }

    public final boolean isShowing() {
        return this.hint != null;
    }

    public final boolean present(ContextUsageHint candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (candidate.getGeneration() <= this.lastAcceptedGeneration) {
            return false;
        }
        this.lastAcceptedGeneration = candidate.getGeneration();
        this.hint = candidate;
        this.hasProtectedFirstFocus = false;
        return true;
    }

    public final boolean onFocusGained() {
        if (this.hint == null) {
            return true;
        }
        if (!this.hasProtectedFirstFocus) {
            this.hasProtectedFirstFocus = true;
            return false;
        }
        retire();
        return true;
    }

    public final boolean onImeShown() {
        return onFocusGained();
    }

    public final void onTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 0) {
            retire();
        }
    }

    public final void retire() {
        this.hint = null;
        this.hasProtectedFirstFocus = false;
    }
}
