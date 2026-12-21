package com.mibot.cap.phone.shell;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellClipboard.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020!J\u0006\u0010-\u001a\u00020+J\u0012\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010/\u001a\u00020\u001cH\u0002J\u0012\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u0010.\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\u0013R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\u0013R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010 \u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u00061"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellClipboard;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/content/ClipboardManager;", "getManager", "()Landroid/content/ClipboardManager;", "manager$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_SERVICE, "getService", "()Ljava/lang/Object;", "service$delegate", "getClip", "Ljava/lang/reflect/Method;", "getGetClip", "()Ljava/lang/reflect/Method;", "getClip$delegate", "getDescription", "getGetDescription", "getDescription$delegate", "hasClip", "getHasClip", "hasClip$delegate", "callerLabel", "", "getCallerLabel", "()Ljava/lang/String;", "callerLabel$delegate", "primaryClip", "Landroid/content/ClipData;", "getPrimaryClip", "()Landroid/content/ClipData;", "primaryClipDescription", "Landroid/content/ClipDescription;", "getPrimaryClipDescription", "()Landroid/content/ClipDescription;", "hasPrimaryClip", "", "setPrimaryClip", "", "clip", "clearPrimaryClip", "method", HintConstants.AUTOFILL_HINT_NAME, NotificationCompat.CATEGORY_CALL, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellClipboard {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: callerLabel$delegate, reason: from kotlin metadata */
    private final Lazy callerLabel;
    private final Context context;

    /* JADX INFO: renamed from: getClip$delegate, reason: from kotlin metadata */
    private final Lazy getClip;

    /* JADX INFO: renamed from: getDescription$delegate, reason: from kotlin metadata */
    private final Lazy getDescription;

    /* JADX INFO: renamed from: hasClip$delegate, reason: from kotlin metadata */
    private final Lazy hasClip;

    /* JADX INFO: renamed from: manager$delegate, reason: from kotlin metadata */
    private final Lazy manager;

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    private final Lazy service;

    public ShellClipboard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.manager = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.manager_delegate$lambda$1(this.f$0);
            }
        });
        this.service = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.service_delegate$lambda$3(this.f$0);
            }
        });
        this.getClip = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.getClip_delegate$lambda$4(this.f$0);
            }
        });
        this.getDescription = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.getDescription_delegate$lambda$5(this.f$0);
            }
        });
        this.hasClip = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.hasClip_delegate$lambda$6(this.f$0);
            }
        });
        this.callerLabel = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.ShellClipboard$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellClipboard.callerLabel_delegate$lambda$8(this.f$0);
            }
        });
    }

    private final ClipboardManager getManager() {
        Object value = this.manager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ClipboardManager) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClipboardManager manager_delegate$lambda$1(ShellClipboard this$0) throws NoSuchMethodException {
        Constructor $this$manager_delegate_u24lambda_u241_u24lambda_u240 = ClipboardManager.class.getDeclaredConstructor(Context.class, Handler.class);
        $this$manager_delegate_u24lambda_u241_u24lambda_u240.setAccessible(true);
        Context context = this$0.context;
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            mainLooper = Looper.myLooper();
            Intrinsics.checkNotNull(mainLooper);
        }
        return (ClipboardManager) $this$manager_delegate_u24lambda_u241_u24lambda_u240.newInstance(context, new Handler(mainLooper));
    }

    private final Object getService() {
        return this.service.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object service_delegate$lambda$3(ShellClipboard this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "clipboard");
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
            IBinder binder = (IBinder) objInvoke;
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("android.content.IClipboard$Stub").getMethod("asInterface", IBinder.class).invoke(null, binder));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getClip_delegate$lambda$4(ShellClipboard this$0) {
        return this$0.method("getPrimaryClip");
    }

    private final Method getGetClip() {
        return (Method) this.getClip.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getDescription_delegate$lambda$5(ShellClipboard this$0) {
        return this$0.method("getPrimaryClipDescription");
    }

    private final Method getGetDescription() {
        return (Method) this.getDescription.getValue();
    }

    private final Method getHasClip() {
        return (Method) this.hasClip.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method hasClip_delegate$lambda$6(ShellClipboard this$0) {
        return this$0.method("hasPrimaryClip");
    }

    private final String getCallerLabel() {
        return (String) this.callerLabel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String callerLabel_delegate$lambda$8(ShellClipboard this$0) {
        Object objM13175constructorimpl;
        Object obj = ShellContext.SHELL_PACKAGE;
        try {
            Result.Companion companion = Result.INSTANCE;
            PackageManager pm = this$0.context.getPackageManager();
            objM13175constructorimpl = Result.m13175constructorimpl(pm.getApplicationLabel(pm.getApplicationInfo(ShellContext.SHELL_PACKAGE, 0)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj = objM13175constructorimpl;
        }
        return (String) obj;
    }

    public final ClipData getPrimaryClip() {
        Method it = getGetClip();
        return it == null ? getManager().getPrimaryClip() : (ClipData) call(it);
    }

    public final ClipDescription getPrimaryClipDescription() {
        Method it = getGetDescription();
        return it == null ? getManager().getPrimaryClipDescription() : (ClipDescription) call(it);
    }

    public final boolean hasPrimaryClip() {
        Method it = getHasClip();
        if (it == null) {
            return getManager().hasPrimaryClip();
        }
        Object objCall = call(it);
        Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objCall).booleanValue();
    }

    public final void setPrimaryClip(ClipData clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        getManager().setPrimaryClip(clip);
    }

    public final void clearPrimaryClip() {
        getManager().clearPrimaryClip();
    }

    private final Method method(String name) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (getService() == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellClipboard shellClipboard = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("android.content.IClipboard"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Class type = (Class) objM13175constructorimpl;
        if (type == null) {
            return null;
        }
        Class i = Integer.TYPE;
        Intrinsics.checkNotNull(i);
        Class cls = Boolean.TYPE;
        Intrinsics.checkNotNull(cls);
        List<Class[]> candidates = CollectionsKt.listOf((Object[]) new Class[][]{new Class[]{String.class, String.class, i, i}, new Class[]{String.class, String.class, i}, new Class[]{String.class, String.class, String.class, String.class, i, i, cls}});
        for (Class[] it : candidates) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShellClipboard shellClipboard2 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(type.getMethod(name, (Class[]) Arrays.copyOf(it, it.length)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            Method method = (Method) objM13175constructorimpl2;
            if (method != null) {
                return method;
            }
        }
        return null;
    }

    private final Object call(Method method) {
        Object[] args;
        int userId = Process.myUid() / 100000;
        switch (method.getParameterTypes().length) {
            case 4:
                args = new Object[]{ShellContext.SHELL_PACKAGE, null, Integer.valueOf(userId), 0};
                break;
            case 7:
                args = new Object[]{ShellContext.SHELL_PACKAGE, getCallerLabel(), "", null, Integer.valueOf(userId), 0, false};
                break;
            default:
                args = new Object[]{ShellContext.SHELL_PACKAGE, null, Integer.valueOf(userId)};
                break;
        }
        return method.invoke(getService(), Arrays.copyOf(args, args.length));
    }
}
