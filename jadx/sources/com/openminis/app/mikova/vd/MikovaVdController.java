package com.openminis.app.mikova.vd;

import android.content.Context;
import android.graphics.Path;
import android.os.Bundle;
import android.util.Log;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.shell.IMikaShell;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MikovaVdController.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0007\u0018\u0000 22\u00020\u0001:\u000212B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J0\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001aJJ\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\u0019\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\"J \u0010#\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\tJ\u001e\u0010%\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010-\u001a\u00020'J\u001a\u0010.\u001a\u0004\u0018\u00010*2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010-\u001a\u00020'H\u0002J\u000e\u0010/\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u00100\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\n \u000e*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u00063"}, d2 = {"Lcom/openminis/app/mikova/vd/MikovaVdController;", "", "context", "Landroid/content/Context;", "displays", "Lcom/openminis/app/mikova/vd/MikovaDisplayManager;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/mikova/vd/MikovaDisplayManager;)V", "value", "Lcom/openminis/app/mikova/vd/MikovaVdController$InjectionMode;", "lastInjectionPath", "getLastInjectionPath", "()Lcom/openminis/app/mikova/vd/MikovaVdController$InjectionMode;", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "a11y", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "tap", "", "displayId", "", "x", "", "y", "mode", "(IFFLcom/openminis/app/mikova/vd/MikovaVdController$InjectionMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IFFFFJLcom/openminis/app/mikova/vd/MikovaVdController$InjectionMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "keyCode", "startApp", "packageName", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenshotPng", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runShell", DshToolRegistry.COMMAND_TOOL, "runShellBytes", "injectable", "a11yGestureSupported", "InjectionMode", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikovaVdController {

    @Deprecated
    public static final int START_ERROR = 3;

    @Deprecated
    public static final int START_OK = 0;

    @Deprecated
    public static final String TAG = "MikovaVdCtl";

    @Deprecated
    public static final long TAP_MS = 50;
    private final Context app;
    private final Context context;
    private final MikovaDisplayManager displays;
    private volatile InjectionMode lastInjectionPath;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mikova.vd.MikovaVdController$swipe$1, reason: invalid class name */
    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.vd.MikovaVdController", f = "MikovaVdController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {74}, m = "swipe", n = {"this", "mode", "displayId", "x1", "y1", "x2", "y2", "durationMs"}, s = {"L$0", "L$1", "I$0", "F$0", "F$1", "F$2", "F$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        float F$3;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikovaVdController.this.swipe(0, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.vd.MikovaVdController$tap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.vd.MikovaVdController", f = "MikovaVdController.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "tap", n = {"this", "mode", "displayId", "x", "y"}, s = {"L$0", "L$1", "I$0", "F$0", "F$1"})
    static final class C16481 extends ContinuationImpl {
        float F$0;
        float F$1;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16481(Continuation<? super C16481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikovaVdController.this.tap(0, 0.0f, 0.0f, null, this);
        }
    }

    public MikovaVdController(Context context, MikovaDisplayManager displays) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displays, "displays");
        this.context = context;
        this.displays = displays;
        this.app = this.context.getApplicationContext();
    }

    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mikova/vd/MikovaVdController$InjectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "A11Y", "SHELL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum InjectionMode {
        AUTO,
        A11Y,
        SHELL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<InjectionMode> getEntries() {
            return $ENTRIES;
        }
    }

    public final InjectionMode getLastInjectionPath() {
        return this.lastInjectionPath;
    }

    private final ScreenAccessibility a11y() {
        return ScreenAccessibility.INSTANCE.getInstance().getValue();
    }

    public static /* synthetic */ Object tap$default(MikovaVdController mikovaVdController, int i, float f, float f2, InjectionMode injectionMode, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            injectionMode = InjectionMode.AUTO;
        }
        return mikovaVdController.tap(i, f, f2, injectionMode, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object tap(int i, float f, float f2, InjectionMode injectionMode, Continuation<? super Boolean> continuation) {
        C16481 c16481;
        MikovaVdController mikovaVdController;
        float x;
        InjectionMode mode;
        int displayId;
        float y;
        boolean ok;
        float y2;
        Object objGesture;
        MikovaVdController mikovaVdController2;
        float x2;
        InjectionMode mode2;
        int displayId2;
        if (continuation instanceof C16481) {
            c16481 = (C16481) continuation;
            if ((c16481.label & Integer.MIN_VALUE) != 0) {
                c16481.label -= Integer.MIN_VALUE;
            } else {
                c16481 = new C16481(continuation);
            }
        } else {
            c16481 = new C16481(continuation);
        }
        Object $result = c16481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16481.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mikovaVdController = this;
                x = f;
                mode = injectionMode;
                displayId = i;
                y = f2;
                if (mode == InjectionMode.A11Y || mode == InjectionMode.AUTO) {
                    Path path = new Path();
                    path.moveTo(x, y);
                    path.lineTo(x, y);
                    ScreenAccessibility screenAccessibilityA11y = mikovaVdController.a11y();
                    if (screenAccessibilityA11y != null) {
                        c16481.L$0 = mikovaVdController;
                        c16481.L$1 = mode;
                        c16481.I$0 = displayId;
                        c16481.F$0 = x;
                        c16481.F$1 = y;
                        c16481.label = 1;
                        y2 = y;
                        objGesture = screenAccessibilityA11y.gesture(displayId, path, 50L, c16481);
                        if (objGesture == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mikovaVdController2 = mikovaVdController;
                        x2 = x;
                        mode2 = mode;
                        displayId2 = displayId;
                        ok = ((Boolean) objGesture).booleanValue();
                        x = x2;
                        displayId = displayId2;
                        mode = mode2;
                        mikovaVdController = mikovaVdController2;
                        y = y2;
                    } else {
                        ok = false;
                    }
                    if (ok) {
                        mikovaVdController.lastInjectionPath = InjectionMode.A11Y;
                        return Boxing.boxBoolean(true);
                    }
                    if (mode == InjectionMode.A11Y) {
                        return Boxing.boxBoolean(false);
                    }
                }
                mikovaVdController.lastInjectionPath = InjectionMode.SHELL;
                return Boxing.boxBoolean(mikovaVdController.runShell(displayId, new StringBuilder().append("input -d ").append(displayId).append(" tap ").append((int) x).append(StringUtils.SPACE).append((int) y).toString()) == 0);
            case 1:
                float y3 = c16481.F$1;
                x2 = c16481.F$0;
                displayId2 = c16481.I$0;
                mode2 = (InjectionMode) c16481.L$1;
                mikovaVdController2 = (MikovaVdController) c16481.L$0;
                ResultKt.throwOnFailure($result);
                y2 = y3;
                objGesture = $result;
                ok = ((Boolean) objGesture).booleanValue();
                x = x2;
                displayId = displayId2;
                mode = mode2;
                mikovaVdController = mikovaVdController2;
                y = y2;
                if (ok) {
                    mikovaVdController.lastInjectionPath = InjectionMode.A11Y;
                    return Boxing.boxBoolean(true);
                }
                if (mode == InjectionMode.A11Y) {
                    return Boxing.boxBoolean(false);
                }
                mikovaVdController.lastInjectionPath = InjectionMode.SHELL;
                return Boxing.boxBoolean(mikovaVdController.runShell(displayId, new StringBuilder().append("input -d ").append(displayId).append(" tap ").append((int) x).append(StringUtils.SPACE).append((int) y).toString()) == 0);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object swipe$default(MikovaVdController mikovaVdController, int i, float f, float f2, float f3, float f4, long j, InjectionMode injectionMode, Continuation continuation, int i2, Object obj) {
        long j2;
        InjectionMode injectionMode2;
        if ((i2 & 32) == 0) {
            j2 = j;
        } else {
            j2 = 300;
        }
        if ((i2 & 64) == 0) {
            injectionMode2 = injectionMode;
        } else {
            injectionMode2 = InjectionMode.AUTO;
        }
        return mikovaVdController.swipe(i, f, f2, f3, f4, j2, injectionMode2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:38:0x0127  */
    /* JADX WARN: Code duplicated, block: B:39:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object swipe(int i, float f, float f2, float f3, float f4, long j, InjectionMode injectionMode, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        MikovaVdController mikovaVdController;
        float x1;
        long durationMs;
        float x2;
        InjectionMode mode;
        int displayId;
        float y1;
        float y2;
        boolean zBooleanValue;
        Object objGesture;
        float x3;
        long durationMs2;
        float y3;
        boolean z;
        boolean ok;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mikovaVdController = this;
                x1 = f;
                durationMs = j;
                x2 = f3;
                mode = injectionMode;
                displayId = i;
                y1 = f2;
                y2 = f4;
                if (mode == InjectionMode.A11Y || mode == InjectionMode.AUTO) {
                    Path $this$swipe_u24lambda_u241 = new Path();
                    $this$swipe_u24lambda_u241.moveTo(x1, y1);
                    $this$swipe_u24lambda_u241.lineTo(x2, y2);
                    ScreenAccessibility screenAccessibilityA11y = mikovaVdController.a11y();
                    if (screenAccessibilityA11y != null) {
                        anonymousClass1.L$0 = mikovaVdController;
                        anonymousClass1.L$1 = mode;
                        anonymousClass1.I$0 = displayId;
                        anonymousClass1.F$0 = x1;
                        anonymousClass1.F$1 = y1;
                        anonymousClass1.F$2 = x2;
                        anonymousClass1.F$3 = y2;
                        anonymousClass1.J$0 = durationMs;
                        anonymousClass1.label = 1;
                        objGesture = screenAccessibilityA11y.gesture(displayId, $this$swipe_u24lambda_u241, durationMs, anonymousClass1);
                        if (objGesture == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        x3 = x2;
                        durationMs2 = durationMs;
                        y3 = y2;
                        zBooleanValue = ((Boolean) objGesture).booleanValue();
                        y2 = y3;
                        x2 = x3;
                        durationMs = durationMs2;
                    } else {
                        zBooleanValue = false;
                    }
                    ok = zBooleanValue;
                    if (ok) {
                        mikovaVdController.lastInjectionPath = InjectionMode.A11Y;
                        return Boxing.boxBoolean(true);
                    }
                    if (mode == InjectionMode.A11Y) {
                        return Boxing.boxBoolean(false);
                    }
                }
                mikovaVdController.lastInjectionPath = InjectionMode.SHELL;
                if (mikovaVdController.runShell(displayId, "input -d " + displayId + " swipe " + ((int) x1) + StringUtils.SPACE + ((int) y1) + StringUtils.SPACE + ((int) x2) + StringUtils.SPACE + ((int) y2) + StringUtils.SPACE + durationMs) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            case 1:
                durationMs2 = anonymousClass1.J$0;
                y3 = anonymousClass1.F$3;
                x3 = anonymousClass1.F$2;
                y1 = anonymousClass1.F$1;
                x1 = anonymousClass1.F$0;
                displayId = anonymousClass1.I$0;
                mode = (InjectionMode) anonymousClass1.L$1;
                mikovaVdController = (MikovaVdController) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objGesture = $result;
                zBooleanValue = ((Boolean) objGesture).booleanValue();
                y2 = y3;
                x2 = x3;
                durationMs = durationMs2;
                ok = zBooleanValue;
                if (ok) {
                    mikovaVdController.lastInjectionPath = InjectionMode.A11Y;
                    return Boxing.boxBoolean(true);
                }
                if (mode == InjectionMode.A11Y) {
                    return Boxing.boxBoolean(false);
                }
                mikovaVdController.lastInjectionPath = InjectionMode.SHELL;
                if (mikovaVdController.runShell(displayId, "input -d " + displayId + " swipe " + ((int) x1) + StringUtils.SPACE + ((int) y1) + StringUtils.SPACE + ((int) x2) + StringUtils.SPACE + ((int) y2) + StringUtils.SPACE + durationMs) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ boolean key$default(MikovaVdController mikovaVdController, int i, int i2, InjectionMode injectionMode, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            injectionMode = InjectionMode.AUTO;
        }
        return mikovaVdController.key(i, i2, injectionMode);
    }

    public final boolean key(int displayId, int keyCode, InjectionMode mode) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(mode, "mode");
        IMikaShell shell = this.displays.shell();
        if (shell != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MikovaVdController mikovaVdController = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(shell.injectKey(displayId, keyCode)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            boolean ok = ((Boolean) objM13175constructorimpl).booleanValue();
            if (ok) {
                this.lastInjectionPath = InjectionMode.SHELL;
                return true;
            }
        }
        this.lastInjectionPath = InjectionMode.SHELL;
        return runShell(displayId, new StringBuilder().append("input -d ").append(displayId).append(" keyevent ").append(keyCode).toString()) == 0;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.vd.MikovaVdController$startApp$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.vd.MikovaVdController$startApp$2", f = "MikovaVdController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16472 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ int $displayId;
        final /* synthetic */ String $packageName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16472(int i, String str, Continuation<? super C16472> continuation) {
            super(2, continuation);
            this.$displayId = i;
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16472 c16472 = MikovaVdController.this.new C16472(this.$displayId, this.$packageName, continuation);
            c16472.L$0 = obj;
            return c16472;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((C16472) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    IMikaShell shell = MikovaVdController.this.displays.shell();
                    int i = 3;
                    if (shell != null) {
                        int i2 = this.$displayId;
                        String str = this.$packageName;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt(shell.startApp(i2, str)));
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.w(MikovaVdController.TAG, "startApp failed: " + it.getMessage());
                        }
                        return Result.m13181isFailureimpl(objM13175constructorimpl) ? Boxing.boxInt(3) : objM13175constructorimpl;
                    }
                    if (MikovaVdController.this.runShell(this.$displayId, "am start --display " + this.$displayId + " $(cmd package resolve-activity --brief -c android.intent.category.LAUNCHER " + this.$packageName + " | tail -1)") == 0) {
                        i = 0;
                    }
                    return Boxing.boxInt(i);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object startApp(int displayId, String packageName, Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16472(displayId, packageName, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.vd.MikovaVdController$screenshotPng$2, reason: invalid class name */
    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.vd.MikovaVdController$screenshotPng$2", f = "MikovaVdController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MikovaVdController.this.new AnonymousClass2(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0060  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object element$iv;
            VdScreen screen;
            Function0<byte[]> png;
            byte[] it;
            byte[] bArr;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Iterable $this$firstOrNull$iv = MikovaVdController.this.displays.getScreens().getValue();
                    int i = this.$displayId;
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                        } else {
                            element$iv = null;
                        }
                        screen = (VdScreen) element$iv;
                        if (screen != null && (png = screen.getPng()) != null && (it = png.invoke()) != null) {
                            bArr = it.length == 0 ? null : it;
                            if (bArr != null) {
                                return bArr;
                            }
                        }
                        return MikovaVdController.this.runShellBytes(this.$displayId, "screencap -p -d " + this.$displayId);
                    } while (!(((VdScreen) element$iv).getDisplayId() == i));
                    screen = (VdScreen) element$iv;
                    if (screen != null) {
                        if (it.length == 0) {
                        }
                        if (bArr != null) {
                            return bArr;
                        }
                    }
                    return MikovaVdController.this.runShellBytes(this.$displayId, "screencap -p -d " + this.$displayId);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object screenshotPng(int displayId, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(displayId, null), continuation);
    }

    public final int runShell(int displayId, String command) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(command, "command");
        IMikaShell shell = this.displays.shell();
        if (shell == null) {
            return -1;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MikovaVdController mikovaVdController = this;
            Bundle bundle = shell.runSystemCommand(displayId, command);
            Intrinsics.checkNotNullExpressionValue(bundle, "runSystemCommand(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(bundle.getInt("exitCode", -1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] runShellBytes(int displayId, String command) {
        Object objM13175constructorimpl;
        String string;
        byte[] bytes;
        IMikaShell shell = this.displays.shell();
        if (shell == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MikovaVdController mikovaVdController = this;
            Bundle bundle = shell.runSystemCommand(displayId, command);
            Intrinsics.checkNotNullExpressionValue(bundle, "runSystemCommand(...)");
            int code = bundle.getInt("exitCode", -1);
            if (code == 0 && (string = bundle.getString("output")) != null) {
                bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(bytes);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final boolean injectable(int displayId) {
        return (a11y() == null && this.displays.shell() == null) ? false : true;
    }

    public final boolean a11yGestureSupported() {
        return a11y() != null;
    }

    /* JADX INFO: compiled from: MikovaVdController.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mikova/vd/MikovaVdController$Companion;", "", "<init>", "()V", "TAG", "", "TAP_MS", "", "START_OK", "", "START_ERROR", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
