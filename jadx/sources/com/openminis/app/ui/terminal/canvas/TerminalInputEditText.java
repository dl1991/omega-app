package com.openminis.app.ui.terminal.canvas;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.app.NotificationCompat;
import com.google.common.base.Ascii;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TerminalInputView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\nH\u0002R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/terminal/canvas/TerminalInputEditText;", "Landroid/widget/EditText;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onInputBytes", "Lkotlin/Function1;", "", "", "getAppCursorMode", "Lkotlin/Function0;", "", "bind", "onInput", "appCursorMode", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "consumedKeyDowns", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "onKeyDown", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onKeyUp", "handleKeyEvent", "send", "bytes", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalInputEditText extends EditText {
    public static final int $stable = 8;
    private final HashSet<Integer> consumedKeyDowns;
    private Function0<Boolean> getAppCursorMode;
    private Function1<? super byte[], Unit> onInputBytes;

    public /* synthetic */ TerminalInputEditText(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TerminalInputEditText(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TerminalInputEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        this.getAppCursorMode = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputEditText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TerminalInputEditText.getAppCursorMode$lambda$0());
            }
        };
        this.consumedKeyDowns = new HashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAppCursorMode$lambda$0() {
        return false;
    }

    public final void bind(Function1<? super byte[], Unit> onInput, Function0<Boolean> appCursorMode) {
        Intrinsics.checkNotNullParameter(onInput, "onInput");
        Intrinsics.checkNotNullParameter(appCursorMode, "appCursorMode");
        this.onInputBytes = onInput;
        this.getAppCursorMode = appCursorMode;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkNotNullParameter(outAttrs, "outAttrs");
        outAttrs.inputType = 524433;
        outAttrs.imeOptions = 301989889;
        return new BaseInputConnection() { // from class: com.openminis.app.ui.terminal.canvas.TerminalInputEditText.onCreateInputConnection.1
            {
                super(TerminalInputEditText.this, false);
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean commitText(CharSequence text, int newCursorPosition) {
                if (text != null) {
                    if (!(text.length() == 0)) {
                        TerminalInputEditText terminalInputEditText = TerminalInputEditText.this;
                        byte[] bytes = text.toString().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        terminalInputEditText.send(bytes);
                        return true;
                    }
                }
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean setComposingText(CharSequence text, int newCursorPosition) {
                if (text != null) {
                    if (!(text.length() == 0)) {
                        TerminalInputEditText terminalInputEditText = TerminalInputEditText.this;
                        byte[] bytes = text.toString().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        terminalInputEditText.send(bytes);
                        return true;
                    }
                }
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean sendKeyEvent(KeyEvent event) {
                if (event == null) {
                    return false;
                }
                if (event.getAction() != 0) {
                    return true;
                }
                return TerminalInputEditText.this.handleKeyEvent(event);
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int beforeLength, int afterLength) {
                TerminalInputEditText terminalInputEditText = TerminalInputEditText.this;
                for (int i = 0; i < beforeLength; i++) {
                    terminalInputEditText.send(new byte[]{127});
                }
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean finishComposingText() {
                return true;
            }
        };
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (handleKeyEvent(event)) {
            this.consumedKeyDowns.add(Integer.valueOf(keyCode));
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.consumedKeyDowns.remove(Integer.valueOf(keyCode))) {
            return true;
        }
        return super.onKeyUp(keyCode, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean handleKeyEvent(KeyEvent event) {
        byte[] bytes;
        int base;
        boolean appCursor = this.getAppCursorMode.invoke().booleanValue();
        boolean ctrl = event.isCtrlPressed();
        boolean alt = event.isAltPressed();
        boolean shift = event.isShiftPressed();
        int keyCode = event.getKeyCode();
        if (keyCode == 66) {
            bytes = new byte[]{Ascii.CR};
        } else if (keyCode == 67) {
            bytes = new byte[]{127};
        } else if (keyCode == 112) {
            bytes = "\u001b[3~".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else if (keyCode == 61) {
            bytes = new byte[]{9};
        } else if (keyCode == 111) {
            bytes = new byte[]{Ascii.ESC};
        } else if (keyCode == 19) {
            bytes = TerminalKeyMapper.INSTANCE.arrow('A', appCursor, shift, alt, ctrl);
        } else if (keyCode == 20) {
            bytes = TerminalKeyMapper.INSTANCE.arrow('B', appCursor, shift, alt, ctrl);
        } else if (keyCode == 22) {
            bytes = TerminalKeyMapper.INSTANCE.arrow('C', appCursor, shift, alt, ctrl);
        } else if (keyCode == 21) {
            bytes = TerminalKeyMapper.INSTANCE.arrow('D', appCursor, shift, alt, ctrl);
        } else if (keyCode == 122) {
            bytes = "\u001b[H".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else if (keyCode == 123) {
            bytes = "\u001b[F".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else if (keyCode == 92) {
            bytes = "\u001b[5~".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else if (keyCode == 93) {
            bytes = "\u001b[6~".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            if (131 <= keyCode && keyCode < 143) {
                bytes = TerminalKeyMapper.INSTANCE.functionKey((event.getKeyCode() - TarConstants.PREFIXLEN_XSTAR) + 1);
            } else {
                bytes = null;
                Byte bControlCode = (!ctrl || event.isMetaPressed() || (base = event.getUnicodeChar(event.getMetaState() & (-28723))) <= 0) ? null : TerminalKeyMapper.INSTANCE.controlCode((char) base);
                Byte controlCode = bControlCode;
                if (controlCode != null) {
                    bytes = alt ? new byte[]{Ascii.ESC, controlCode.byteValue()} : new byte[]{controlCode.byteValue()};
                } else {
                    int unicode = event.getUnicodeChar();
                    if (unicode != 0) {
                        char ch = (char) unicode;
                        if (alt) {
                            byte[] bArr = {Ascii.ESC};
                            byte[] bytes2 = String.valueOf(ch).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            bytes = ArraysKt.plus(bArr, bytes2);
                        } else {
                            byte[] bytes3 = String.valueOf(ch).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                            bytes = bytes3;
                        }
                    }
                }
            }
        }
        if (bytes == null) {
            return false;
        }
        send(bytes);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(byte[] bytes) {
        Function1<? super byte[], Unit> function1 = this.onInputBytes;
        if (function1 != null) {
            function1.invoke(bytes);
        }
    }
}
