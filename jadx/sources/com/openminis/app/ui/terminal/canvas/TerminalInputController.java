package com.openminis.app.ui.terminal.canvas;

import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: TerminalInputView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/terminal/canvas/TerminalInputController;", "", "<init>", "()V", "editText", "Lcom/openminis/app/ui/terminal/canvas/TerminalInputEditText;", "getEditText$app_githubDebug", "()Lcom/openminis/app/ui/terminal/canvas/TerminalInputEditText;", "setEditText$app_githubDebug", "(Lcom/openminis/app/ui/terminal/canvas/TerminalInputEditText;)V", "requestFocus", "", "clearFocus", "isFocused", "", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalInputController {
    public static final int $stable = 8;
    private TerminalInputEditText editText;

    /* JADX INFO: renamed from: getEditText$app_githubDebug, reason: from getter */
    public final TerminalInputEditText getEditText() {
        return this.editText;
    }

    public final void setEditText$app_githubDebug(TerminalInputEditText terminalInputEditText) {
        this.editText = terminalInputEditText;
    }

    public final void requestFocus() {
        TerminalInputEditText et = this.editText;
        if (et != null) {
            et.requestFocus();
            Object systemService = et.getContext().getSystemService("input_method");
            InputMethodManager imm = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (imm != null) {
                imm.showSoftInput(et, 1);
            }
        }
    }

    public final void clearFocus() {
        TerminalInputEditText et = this.editText;
        if (et != null) {
            Object systemService = et.getContext().getSystemService("input_method");
            InputMethodManager imm = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (imm != null) {
                imm.hideSoftInputFromWindow(et.getWindowToken(), 0);
            }
            et.clearFocus();
        }
    }

    public final boolean isFocused() {
        TerminalInputEditText terminalInputEditText = this.editText;
        return terminalInputEditText != null && terminalInputEditText.isFocused();
    }
}
