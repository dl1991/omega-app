package com.mibot.cap.phone.shell;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import com.mibot.core.device.CredentialKind;
import com.mibot.core.device.DeviceCredential;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DeviceUnlockInput.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001d\u001a\u00020\u0007J\u0006\u0010\u001e\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"J.\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010%\u001a\u00020\n2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0018\u0010\u0014\u001a\n \u0012*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/mibot/cap/phone/shell/DeviceUnlockInput;", "", "context", "Landroid/content/Context;", "inject", "Lkotlin/Function1;", "Landroid/view/InputEvent;", "", "injectTo", "Lkotlin/Function2;", "", DshToolRegistry.COMMAND_TOOL, "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "keyguard", "Landroid/app/KeyguardManager;", "kotlin.jvm.PlatformType", "Landroid/app/KeyguardManager;", "power", "Landroid/os/PowerManager;", "Landroid/os/PowerManager;", "systemUiUid", "getSystemUiUid", "()Ljava/lang/Integer;", "systemUiUid$delegate", "Lkotlin/Lazy;", "wake", "dismiss", "reveal", "enter", "kind", "bytes", "", "key", "code", "meta", "send", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceUnlockInput {

    @Deprecated
    public static final String SYSTEM_UI = "com.android.systemui";
    private final Function1<List<String>, Boolean> command;
    private final Context context;
    private final Function1<InputEvent, Boolean> inject;
    private final Function2<InputEvent, Integer, Boolean> injectTo;
    private final KeyguardManager keyguard;
    private final PowerManager power;

    /* JADX INFO: renamed from: systemUiUid$delegate, reason: from kotlin metadata */
    private final Lazy systemUiUid;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final int[] MODIFIERS = {59, 60, 57, 58};

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceUnlockInput(Context context, Function1<? super InputEvent, Boolean> inject, Function2<? super InputEvent, ? super Integer, Boolean> injectTo, Function1<? super List<String>, Boolean> command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inject, "inject");
        Intrinsics.checkNotNullParameter(injectTo, "injectTo");
        Intrinsics.checkNotNullParameter(command, "command");
        this.context = context;
        this.inject = inject;
        this.injectTo = injectTo;
        this.command = command;
        this.keyguard = (KeyguardManager) this.context.getSystemService(KeyguardManager.class);
        this.power = (PowerManager) this.context.getSystemService(PowerManager.class);
        this.systemUiUid = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.DeviceUnlockInput$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceUnlockInput.systemUiUid_delegate$lambda$1(this.f$0);
            }
        });
    }

    private final Integer getSystemUiUid() {
        return (Integer) this.systemUiUid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer systemUiUid_delegate$lambda$1(DeviceUnlockInput this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.context.getPackageManager().getPackageUid(SYSTEM_UI, 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (Integer) objM13175constructorimpl;
    }

    public final boolean wake() {
        return key$default(this, 224, 0, this.inject, 2, null) || this.command.invoke(CollectionsKt.listOf((Object[]) new String[]{"input", "keyevent", "224"})).booleanValue();
    }

    public final boolean dismiss() {
        return this.command.invoke(CollectionsKt.listOf((Object[]) new String[]{"wm", "dismiss-keyguard"})).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    public final boolean reveal() throws Throwable {
        Object objM13175constructorimpl;
        Throwable th;
        Integer systemUiUid = getSystemUiUid();
        if (systemUiUid == null) {
            return false;
        }
        int target = systemUiUid.intValue();
        if (!this.power.isInteractive() || !this.keyguard.isKeyguardLocked() || !this.keyguard.isDeviceLocked()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceUnlockInput $this$reveal_u24lambda_u242 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(((WindowManager) $this$reveal_u24lambda_u242.context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Rect rect = (Rect) objM13175constructorimpl;
        if (rect == null) {
            return false;
        }
        Rect bounds = rect;
        float x = bounds.exactCenterX();
        float startY = bounds.bottom - (bounds.height() * 0.15f);
        float endY = bounds.top + (bounds.height() * 0.45f);
        long downAt = SystemClock.uptimeMillis();
        if (!reveal$send(downAt, x, this, target, 0, downAt, startY)) {
            return false;
        }
        int i = 0;
        while (i < 6) {
            int step = i;
            try {
                if (this.power.isInteractive() && this.keyguard.isKeyguardLocked()) {
                    if (this.keyguard.isDeviceLocked()) {
                        SystemClock.sleep(24L);
                        float progress = (step + 1) / 6.0f;
                        Rect bounds2 = bounds;
                        try {
                            if (reveal$send(downAt, x, this, target, 2, SystemClock.uptimeMillis(), startY + ((endY - startY) * progress))) {
                                i++;
                                bounds = bounds2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (0 == 0) {
                                reveal$send(downAt, x, this, target, 3, SystemClock.uptimeMillis(), endY);
                            }
                            throw th;
                        }
                    }
                }
                reveal$send(downAt, x, this, target, 3, SystemClock.uptimeMillis(), endY);
                return false;
            } catch (Throwable th4) {
                th = th4;
                if (0 == 0) {
                    reveal$send(downAt, x, this, target, 3, SystemClock.uptimeMillis(), endY);
                }
                throw th;
            }
        }
        if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
            boolean completed = reveal$send(downAt, x, this, target, 1, SystemClock.uptimeMillis(), endY);
            if (!completed) {
                reveal$send(downAt, x, this, target, 3, SystemClock.uptimeMillis(), endY);
            }
            return completed;
        }
        reveal$send(downAt, x, this, target, 3, SystemClock.uptimeMillis(), endY);
        return false;
    }

    private static final boolean reveal$send(long downAt, float x, DeviceUnlockInput this$0, int target, int action, long at, float y) throws Throwable {
        MotionEvent event = MotionEvent.obtain(downAt, at, action, x, y, 0);
        try {
            event.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            try {
                Function2<InputEvent, Integer, Boolean> function2 = this$0.injectTo;
                Intrinsics.checkNotNull(event);
                boolean zBooleanValue = function2.invoke(event, Integer.valueOf(target)).booleanValue();
                event.recycle();
                return zBooleanValue;
            } catch (Throwable th) {
                th = th;
                event.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean enter(int kind, byte[] bytes) throws Throwable {
        boolean z;
        boolean z2;
        KeyEvent[] events;
        KeyEvent[] events2;
        KeyEvent[] events3;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        char[] chars = new char[0];
        Ref.BooleanRef sent = new Ref.BooleanRef();
        Integer target = getSystemUiUid();
        long deadline = SystemClock.uptimeMillis() + ((long) 8000);
        if (target != null) {
            try {
                if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                    try {
                        CredentialKind type = (CredentialKind) CollectionsKt.getOrNull(CredentialKind.getEntries(), kind);
                        if (type == null) {
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                            if (!sent.element) {
                                return false;
                            }
                            for (int code : MODIFIERS) {
                                long now = SystemClock.uptimeMillis();
                                this.injectTo.invoke(new KeyEvent(now, now, 1, code, 0, 0, -1, 0, 0, 257), target);
                            }
                            return false;
                        }
                        byte[] $this$any$iv = bytes;
                        int length = $this$any$iv.length;
                        int i = 0;
                        while (true) {
                            z = true;
                            if (i >= length) {
                                z2 = false;
                                break;
                            }
                            byte element$iv = $this$any$iv[i];
                            byte[] $this$any$iv2 = $this$any$iv;
                            if (!(32 <= element$iv && element$iv < 127)) {
                                z2 = true;
                                break;
                            }
                            i++;
                            $this$any$iv = $this$any$iv2;
                        }
                        if (z2) {
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                            if (sent.element) {
                                int[] iArr = MODIFIERS;
                                int length2 = iArr.length;
                                int i2 = 0;
                                while (i2 < length2) {
                                    int code2 = iArr[i2];
                                    long now2 = SystemClock.uptimeMillis();
                                    this.injectTo.invoke(new KeyEvent(now2, now2, 1, code2, 0, 0, -1, 0, 0, 257), target);
                                    i2++;
                                    iArr = iArr;
                                }
                            }
                            return false;
                        }
                        int length3 = bytes.length;
                        char[] cArr = new char[length3];
                        for (int i3 = 0; i3 < length3; i3++) {
                            cArr[i3] = (char) bytes[i3];
                        }
                        chars = cArr;
                        if (!DeviceCredential.INSTANCE.valid(type, chars)) {
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                            if (sent.element) {
                                int[] iArr2 = MODIFIERS;
                                int length4 = iArr2.length;
                                int i4 = 0;
                                while (i4 < length4) {
                                    int code3 = iArr2[i4];
                                    long now3 = SystemClock.uptimeMillis();
                                    this.injectTo.invoke(new KeyEvent(now3, now3, 1, code3, 0, 0, -1, 0, 0, 257), target);
                                    i4++;
                                    iArr2 = iArr2;
                                }
                            }
                            return false;
                        }
                        KeyCharacterMap map = KeyCharacterMap.load(-1);
                        if (type == CredentialKind.Password) {
                            events = map.getEvents(chars);
                            if (events == null) {
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                if (sent.element) {
                                    int[] iArr3 = MODIFIERS;
                                    int i5 = 0;
                                    for (int length5 = iArr3.length; i5 < length5; length5 = length5) {
                                        int code4 = iArr3[i5];
                                        long now4 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(now4, now4, 1, code4, 0, 0, -1, 0, 0, 257), target);
                                        i5++;
                                        iArr3 = iArr3;
                                    }
                                }
                                return false;
                            }
                        } else {
                            events = null;
                        }
                        KeyEvent[] events4 = events;
                        if (type == CredentialKind.Pin) {
                            int i6 = 0;
                            while (i6 < 16) {
                                int i7 = i6;
                                KeyEvent[] events5 = events4;
                                if (!key$default(this, 67, 0, new DeviceUnlockInput$enter$3$1(sent, this, target), 2, null)) {
                                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                    ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                    if (sent.element) {
                                        int[] iArr4 = MODIFIERS;
                                        int i8 = 0;
                                        for (int length6 = iArr4.length; i8 < length6; length6 = length6) {
                                            int code5 = iArr4[i8];
                                            long now5 = SystemClock.uptimeMillis();
                                            this.injectTo.invoke(new KeyEvent(now5, now5, 1, code5, 0, 0, -1, 0, 0, 257), target);
                                            i8++;
                                            iArr4 = iArr4;
                                        }
                                    }
                                    return false;
                                }
                                i6 = i7 + 1;
                                events4 = events5;
                            }
                            events2 = events4;
                        } else {
                            events2 = events4;
                            if (!key(29, 12288, new AnonymousClass4(sent, this, target)) || !key$default(this, 67, 0, new AnonymousClass5(sent, this, target), 2, null)) {
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                if (sent.element) {
                                    int[] iArr5 = MODIFIERS;
                                    int i9 = 0;
                                    for (int length7 = iArr5.length; i9 < length7; length7 = length7) {
                                        int code6 = iArr5[i9];
                                        long now6 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(now6, now6, 1, code6, 0, 0, -1, 0, 0, 257), target);
                                        i9++;
                                        iArr5 = iArr5;
                                    }
                                }
                                return false;
                            }
                        }
                        if (type == CredentialKind.Pin) {
                            int length8 = chars.length;
                            int i10 = 0;
                            while (i10 < length8) {
                                char c = chars[i10];
                                if (SystemClock.uptimeMillis() <= deadline && this.keyguard.isKeyguardLocked() && this.power.isInteractive()) {
                                    int i11 = i10;
                                    int i12 = length8;
                                    if (!key$default(this, (c - '0') + 7, 0, new AnonymousClass6(sent, this, target), 2, null)) {
                                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                        ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                        if (sent.element) {
                                            int[] iArr6 = MODIFIERS;
                                            int i13 = 0;
                                            for (int length9 = iArr6.length; i13 < length9; length9 = length9) {
                                                int code7 = iArr6[i13];
                                                long now7 = SystemClock.uptimeMillis();
                                                this.injectTo.invoke(new KeyEvent(now7, now7, 1, code7, 0, 0, -1, 0, 0, 257), target);
                                                i13++;
                                                iArr6 = iArr6;
                                            }
                                        }
                                        return false;
                                    }
                                    i10 = i11 + 1;
                                    length8 = i12;
                                }
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                if (sent.element) {
                                    int[] iArr7 = MODIFIERS;
                                    int i14 = 0;
                                    for (int length10 = iArr7.length; i14 < length10; length10 = length10) {
                                        int code8 = iArr7[i14];
                                        long now8 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(now8, now8, 1, code8, 0, 0, -1, 0, 0, 257), target);
                                        i14++;
                                        iArr7 = iArr7;
                                    }
                                }
                                return false;
                            }
                            events3 = events2;
                        } else {
                            Intrinsics.checkNotNull(events2);
                            KeyEvent[] events6 = events2;
                            int length11 = events6.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 < length11) {
                                    KeyEvent event = events6[i15];
                                    event.setSource(257);
                                    if (SystemClock.uptimeMillis() <= deadline && this.keyguard.isKeyguardLocked() && this.power.isInteractive()) {
                                        Intrinsics.checkNotNull(event);
                                        if (enter$toKeyguard(sent, this, target, event)) {
                                            i15++;
                                        }
                                    }
                                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                    ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                                    if (sent.element) {
                                        int[] iArr8 = MODIFIERS;
                                        int i16 = 0;
                                        for (int length12 = iArr8.length; i16 < length12; length12 = length12) {
                                            int code9 = iArr8[i16];
                                            long now9 = SystemClock.uptimeMillis();
                                            this.injectTo.invoke(new KeyEvent(now9, now9, 1, code9, 0, 0, -1, 0, 0, 257), target);
                                            i16++;
                                            iArr8 = iArr8;
                                        }
                                    }
                                    return false;
                                }
                                events3 = events6;
                            }
                        }
                        SystemClock.sleep(200L);
                        if (this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked() && !key$default(this, 66, 0, new AnonymousClass7(sent, this, target), 2, null)) {
                            z = false;
                        }
                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
                        if (sent.element) {
                            int[] iArr9 = MODIFIERS;
                            int i17 = 0;
                            for (int length13 = iArr9.length; i17 < length13; length13 = length13) {
                                int code10 = iArr9[i17];
                                long now10 = SystemClock.uptimeMillis();
                                this.injectTo.invoke(new KeyEvent(now10, now10, 1, code10, 0, 0, -1, 0, 0, 257), target);
                                i17++;
                                iArr9 = iArr9;
                            }
                        }
                        return z;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
            if (sent.element && target != null) {
                int[] iArr10 = MODIFIERS;
                int length14 = iArr10.length;
                int i18 = 0;
                while (i18 < length14) {
                    int code11 = iArr10[i18];
                    long now11 = SystemClock.uptimeMillis();
                    this.injectTo.invoke(new KeyEvent(now11, now11, 1, code11, 0, 0, -1, 0, 0, 257), target);
                    i18++;
                    iArr10 = iArr10;
                }
            }
            throw th;
        }
        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(chars, (char) 0, 0, 0, 6, (Object) null);
        if (!sent.element || target == null) {
            return false;
        }
        for (int code12 : MODIFIERS) {
            long now12 = SystemClock.uptimeMillis();
            this.injectTo.invoke(new KeyEvent(now12, now12, 1, code12, 0, 0, -1, 0, 0, 257), target);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enter$toKeyguard(Ref.BooleanRef sent, DeviceUnlockInput this$0, Integer target, InputEvent event) {
        sent.element = true;
        Function2<InputEvent, Integer, Boolean> function2 = this$0.injectTo;
        Intrinsics.checkNotNull(target);
        return function2.invoke(event, target).booleanValue();
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.DeviceUnlockInput$enter$4, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/mibot/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.DeviceUnlockInput$enter$5, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/mibot/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.DeviceUnlockInput$enter$6, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/mibot/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.DeviceUnlockInput$enter$7, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/mibot/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    static /* synthetic */ boolean key$default(DeviceUnlockInput deviceUnlockInput, int i, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return deviceUnlockInput.key(i, i2, function1);
    }

    private final boolean key(int code, int meta, Function1<? super InputEvent, Boolean> send) {
        long now = SystemClock.uptimeMillis();
        KeyEvent down = new KeyEvent(now, now, 0, code, 0, meta, -1, 0, 0, 257);
        if (send.invoke(down).booleanValue()) {
            KeyEvent keyEventChangeAction = KeyEvent.changeAction(down, 1);
            Intrinsics.checkNotNullExpressionValue(keyEventChangeAction, "changeAction(...)");
            if (send.invoke(keyEventChangeAction).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/cap/phone/shell/DeviceUnlockInput$Companion;", "", "<init>", "()V", "SYSTEM_UI", "", "MODIFIERS", "", "getMODIFIERS", "()[I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int[] getMODIFIERS() {
            return DeviceUnlockInput.MODIFIERS;
        }
    }
}
