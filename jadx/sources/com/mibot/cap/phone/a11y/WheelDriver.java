package com.mibot.cap.phone.a11y;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.autofill.HintConstants;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.WheelMath;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WheelOutcome;
import com.openminis.app.sandbox.HandlerStub;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WheelDriver.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 M2\u00020\u0001:\u0003KLMBû\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012F\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012X\u0010\u000e\u001aT\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00100\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012$\u0010\u0014\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J0\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(2\u0006\u0010#\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J@\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u00103J\u001e\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u00106\u001a\u00020+2\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020+2\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u00107J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u000f2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u0010;\u001a\u0004\u0018\u00010$2\u0006\u0010<\u001a\u00020\"H\u0002J\u001a\u0010=\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\"2\u0006\u0010>\u001a\u00020?H\u0002J\"\u0010@\u001a\u00020(2\u0006\u0010!\u001a\u00020\"2\u0006\u0010>\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u0010B\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\"H\u0002J\u0010\u0010C\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\"H\u0002J\u0012\u0010D\u001a\u0004\u0018\u00010\"2\u0006\u0010A\u001a\u00020\"H\u0002J\u0018\u0010E\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0003H\u0002J8\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010I\u001a\u00020$2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RP\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cRb\u0010\u000e\u001aT\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00100\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR.\u0010\u0014\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/mibot/cap/phone/a11y/WheelDriver;", "", "width", "", "height", "quiet", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "quietMs", "capMs", "Lkotlin/coroutines/Continuation;", "", "drag", "", "Lkotlin/Pair;", "points", "", "slow", OptionalModuleUtils.OCR, "Lkotlin/Function1;", "Lcom/mibot/core/uistate/VisibleTextLine;", "imeShown", "Lkotlin/Function0;", "back", "<init>", "(IILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "attempts", "set", "Lcom/mibot/core/uistate/WheelOutcome;", RootControl.KEY_START, "Landroid/view/accessibility/AccessibilityNodeInfo;", "value", "", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dragTo", "col", "Lcom/mibot/cap/phone/a11y/WheelDriver$Column;", MainScreenWatch.KEY_FROM, "first", "Lcom/mibot/cap/phone/a11y/WheelDriver$Reading;", "(Lcom/mibot/cap/phone/a11y/WheelDriver$Column;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/cap/phone/a11y/WheelDriver$Reading;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dragSteps", "r", "steps", "itemHeight", "boost", "", "(Lcom/mibot/cap/phone/a11y/WheelDriver$Column;Lcom/mibot/cap/phone/a11y/WheelDriver$Reading;IIDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeInto", "field", "settled", "(Lcom/mibot/cap/phone/a11y/WheelDriver$Column;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "treeItems", "Lcom/mibot/core/cap/phone/WheelMath$Item;", "itemLabel", "n", "scrollableWheel", "startBox", "Landroid/graphics/Rect;", "columnOf", "wheel", "scrollable", "canStep", "editableOf", "px", "size", "outcome", "reached", "method", "error", "Reading", "Column", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelDriver {

    @Deprecated
    public static final int ASSUMED_ROWS = 5;

    @Deprecated
    public static final long DRAG_CAP_MS = 1500;

    @Deprecated
    public static final long DRAG_QUIET_MS = 300;

    @Deprecated
    public static final int MAX_DOWN = 4;

    @Deprecated
    public static final int MAX_ITEM_CHARS = 24;

    @Deprecated
    public static final int MAX_RECHECKS = 2;

    @Deprecated
    public static final int MAX_SETTLE_READS = 5;

    @Deprecated
    public static final int MAX_STEPS = 80;

    @Deprecated
    public static final int MAX_UP = 5;

    @Deprecated
    public static final int MIN_DRAG_PX = 48;

    @Deprecated
    public static final int MIN_DRAG_ROWS = 3;

    @Deprecated
    public static final long SETTLE_MS = 350;

    @Deprecated
    public static final long STEP_CAP_MS = 700;

    @Deprecated
    public static final long STEP_QUIET_MS = 150;
    private int attempts;
    private final Function0<Boolean> back;
    private final Function3<List<Pair<Integer, Integer>>, Boolean, Continuation<? super Boolean>, Object> drag;
    private final int height;
    private final Function0<Boolean> imeShown;
    private final Function1<Continuation<? super List<VisibleTextLine>>, Object> ocr;
    private final Function3<Long, Long, Continuation<? super Unit>, Object> quiet;
    private final int width;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$dragSteps$1, reason: invalid class name */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {TarConstants.CHKSUM_OFFSET, 151}, m = "dragSteps", n = {"this", "boost", "slow", "h", "x", "top", "bottom", "dragged", "y0", "y1", "this", "boost", "slow", "h", "x", "top", "bottom", "dragged"}, s = {"L$0", "D$0", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "D$0", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.dragSteps(null, null, 0, 0, 0.0d, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$dragTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {117, 123, ConfigOffloadHandler.EXIT_USER_REJECTED}, m = "dragTo", n = {"this", "col", "value", MainScreenWatch.KEY_FROM, "plan", "dragged", "rechecks", "this", "col", "value", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_NOW, "plan", "rechecks", "this", "col", "value", MainScreenWatch.KEY_FROM, "plan", "dragged", "rechecks"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
    static final class C09281 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C09281(Continuation<? super C09281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.dragTo(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0}, l = {212}, m = "read", n = {"this", "col"}, s = {"L$0", "L$1"})
    static final class C09291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09291(Continuation<? super C09291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.read(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$set$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {58, 68, HandlerStub.EXIT_UNAVAILABLE, 83, 93, 95, 105}, m = "set", n = {"this", RootControl.KEY_START, "value", "wheel", "col", MainScreenWatch.KEY_NOW, "this", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "this", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "this", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "rechecks", "this", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "done", "rechecks", "this", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "done", "rechecks"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class C09301 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C09301(Continuation<? super C09301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.set(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$settled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {179, 181, 182}, m = "settled", n = {"this", "col", "last", "this", "col", "last", "this", "col", "last"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C09311 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C09311(Continuation<? super C09311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.settled(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.WheelDriver$typeInto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 1}, l = {164, 167}, m = "typeInto", n = {"this", "imeBefore", "set", "set"}, s = {"L$0", "Z$0", "Z$1", "Z$0"})
    static final class C09321 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C09321(Continuation<? super C09321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.typeInto(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WheelDriver(int width, int height, Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> quiet, Function3<? super List<Pair<Integer, Integer>>, ? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> drag, Function1<? super Continuation<? super List<VisibleTextLine>>, ? extends Object> ocr, Function0<Boolean> imeShown, Function0<Boolean> back) {
        Intrinsics.checkNotNullParameter(quiet, "quiet");
        Intrinsics.checkNotNullParameter(drag, "drag");
        Intrinsics.checkNotNullParameter(ocr, "ocr");
        Intrinsics.checkNotNullParameter(imeShown, "imeShown");
        Intrinsics.checkNotNullParameter(back, "back");
        this.width = width;
        this.height = height;
        this.quiet = quiet;
        this.drag = drag;
        this.ocr = ocr;
        this.imeShown = imeShown;
        this.back = back;
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/mibot/cap/phone/a11y/WheelDriver$Reading;", "", "current", "", "items", "", "Lcom/mibot/core/cap/phone/WheelMath$Item;", UiStates.SELECTED, "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getCurrent", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSelected", "()I", "texts", "getTexts", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Reading {
        private final String current;
        private final List<WheelMath.Item> items;
        private final int selected;

        public Reading(String current, List<WheelMath.Item> items, int selected) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.current = current;
            this.items = items;
            this.selected = selected;
        }

        public final String getCurrent() {
            return this.current;
        }

        public final List<WheelMath.Item> getItems() {
            return this.items;
        }

        public final int getSelected() {
            return this.selected;
        }

        public final List<String> getTexts() {
            Iterable $this$map$iv = this.items;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                WheelMath.Item it = (WheelMath.Item) item$iv$iv;
                destination$iv$iv.add(it.getText());
            }
            return (List) destination$iv$iv;
        }
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/a11y/WheelDriver$Column;", "", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "box", "Landroid/graphics/Rect;", "left", "", "right", "mid", "rowHeight", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;Landroid/graphics/Rect;IIII)V", "getRoot", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getBox", "()Landroid/graphics/Rect;", "getLeft", "()I", "getRight", "getMid", "getRowHeight", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Column {
        private final Rect box;
        private final int left;
        private final int mid;
        private final int right;
        private final AccessibilityNodeInfo root;
        private final int rowHeight;

        public Column(AccessibilityNodeInfo root, Rect box, int left, int right, int mid, int rowHeight) {
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(box, "box");
            this.root = root;
            this.box = box;
            this.left = left;
            this.right = right;
            this.mid = mid;
            this.rowHeight = rowHeight;
        }

        public final Rect getBox() {
            return this.box;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getMid() {
            return this.mid;
        }

        public final int getRight() {
            return this.right;
        }

        public final AccessibilityNodeInfo getRoot() {
            return this.root;
        }

        public final int getRowHeight() {
            return this.rowHeight;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x038d  */
    /* JADX WARN: Code duplicated, block: B:101:0x039c  */
    /* JADX WARN: Code duplicated, block: B:105:0x03eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:109:0x0421 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0422  */
    /* JADX WARN: Code duplicated, block: B:113:0x0434  */
    /* JADX WARN: Code duplicated, block: B:125:0x047c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:0x034a  */
    /* JADX WARN: Code duplicated, block: B:90:0x035f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0363  */
    /* JADX WARN: Code duplicated, block: B:94:0x036c  */
    /* JADX WARN: Code duplicated, block: B:95:0x036f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0385  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0422 -> B:111:0x042e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x033b -> B:73:0x02b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object set(android.view.accessibility.AccessibilityNodeInfo r29, java.lang.String r30, kotlin.coroutines.Continuation<? super com.mibot.core.uistate.WheelOutcome> r31) {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.WheelDriver.set(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0100 A[LOOP:0: B:17:0x00fa->B:19:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0197  */
    /* JADX WARN: Code duplicated, block: B:37:0x019b  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0202 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0203  */
    /* JADX WARN: Code duplicated, block: B:47:0x0214  */
    /* JADX WARN: Code duplicated, block: B:49:0x0232 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0233  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0188 -> B:16:0x00d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0233 -> B:51:0x023a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dragTo(com.mibot.cap.phone.a11y.WheelDriver.Column r24, java.lang.String r25, java.lang.String r26, com.mibot.cap.phone.a11y.WheelDriver.Reading r27, kotlin.coroutines.Continuation<? super com.mibot.core.uistate.WheelOutcome> r28) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.WheelDriver.dragTo(com.mibot.cap.phone.a11y.WheelDriver$Column, java.lang.String, java.lang.String, com.mibot.cap.phone.a11y.WheelDriver$Reading, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0203  */
    /* JADX WARN: Code duplicated, block: B:54:0x0205  */
    /* JADX WARN: Code duplicated, block: B:57:0x020a  */
    /* JADX WARN: Code duplicated, block: B:58:0x020d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0236  */
    /* JADX WARN: Code duplicated, block: B:62:0x0239  */
    /* JADX WARN: Code duplicated, block: B:65:0x027a  */
    /* JADX WARN: Code duplicated, block: B:66:0x027c  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0304 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0305  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0305 -> B:79:0x0315). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dragSteps(com.mibot.cap.phone.a11y.WheelDriver.Column r27, com.mibot.cap.phone.a11y.WheelDriver.Reading r28, int r29, int r30, double r31, boolean r33, kotlin.coroutines.Continuation<? super java.lang.Integer> r34) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.WheelDriver.dragSteps(com.mibot.cap.phone.a11y.WheelDriver$Column, com.mibot.cap.phone.a11y.WheelDriver$Reading, int, int, double, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object typeInto(AccessibilityNodeInfo field, String value, Continuation<? super Boolean> continuation) {
        C09321 c09321;
        WheelDriver wheelDriver;
        boolean set;
        boolean imeBefore;
        Function3<Long, Long, Continuation<? super Unit>, Object> function3;
        Long lBoxLong;
        Long lBoxLong2;
        boolean set2;
        if (continuation instanceof C09321) {
            c09321 = (C09321) continuation;
            if ((c09321.label & Integer.MIN_VALUE) != 0) {
                c09321.label -= Integer.MIN_VALUE;
            } else {
                c09321 = new C09321(continuation);
            }
        } else {
            c09321 = new C09321(continuation);
        }
        Object $result = c09321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09321.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                wheelDriver = this;
                boolean imeBefore2 = wheelDriver.imeShown.invoke().booleanValue();
                field.performAction(1);
                Bundle $this$typeInto_u24lambda_u246 = new Bundle();
                $this$typeInto_u24lambda_u246.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, value);
                set = field.performAction(2097152, $this$typeInto_u24lambda_u246);
                wheelDriver.attempts++;
                field.performAction(2);
                Function3<Long, Long, Continuation<? super Unit>, Object> function4 = wheelDriver.quiet;
                Long lBoxLong3 = Boxing.boxLong(150L);
                Long lBoxLong4 = Boxing.boxLong(700L);
                c09321.L$0 = wheelDriver;
                c09321.Z$0 = imeBefore2;
                c09321.Z$1 = set;
                c09321.label = 1;
                if (function4.invoke(lBoxLong3, lBoxLong4, c09321) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                imeBefore = imeBefore2;
                if (!imeBefore && wheelDriver.imeShown.invoke().booleanValue()) {
                    wheelDriver.back.invoke();
                    function3 = wheelDriver.quiet;
                    lBoxLong = Boxing.boxLong(150L);
                    lBoxLong2 = Boxing.boxLong(700L);
                    c09321.L$0 = null;
                    c09321.Z$0 = set;
                    c09321.label = 2;
                    if (function3.invoke(lBoxLong, lBoxLong2, c09321) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set2 = set;
                    set = set2;
                }
                return Boxing.boxBoolean(set);
            case 1:
                set = c09321.Z$1;
                imeBefore = c09321.Z$0;
                wheelDriver = (WheelDriver) c09321.L$0;
                ResultKt.throwOnFailure($result);
                if (!imeBefore) {
                    wheelDriver.back.invoke();
                    function3 = wheelDriver.quiet;
                    lBoxLong = Boxing.boxLong(150L);
                    lBoxLong2 = Boxing.boxLong(700L);
                    c09321.L$0 = null;
                    c09321.Z$0 = set;
                    c09321.label = 2;
                    if (function3.invoke(lBoxLong, lBoxLong2, c09321) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set2 = set;
                    set = set2;
                }
                return Boxing.boxBoolean(set);
            case 2:
                set2 = c09321.Z$0;
                ResultKt.throwOnFailure($result);
                set = set2;
                return Boxing.boxBoolean(set);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, com.mibot.cap.phone.a11y.WheelDriver$Reading, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00cf -> B:29:0x00d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object settled(com.mibot.cap.phone.a11y.WheelDriver.Column r14, kotlin.coroutines.Continuation<? super com.mibot.cap.phone.a11y.WheelDriver.Reading> r15) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.WheelDriver.settled(com.mibot.cap.phone.a11y.WheelDriver$Column, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x0325  */
    public final Object read(Column col, Continuation<? super Reading> continuation) {
        C09291 c09291;
        WheelDriver wheelDriver;
        Object objInvoke;
        Column col2;
        WheelMath.Item item;
        if (continuation instanceof C09291) {
            c09291 = (C09291) continuation;
            if ((c09291.label & Integer.MIN_VALUE) != 0) {
                c09291.label -= Integer.MIN_VALUE;
            } else {
                c09291 = new C09291(continuation);
            }
        } else {
            c09291 = new C09291(continuation);
        }
        Object $result = c09291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                wheelDriver = this;
                col.getRoot().refresh();
                col.getRoot().getBoundsInScreen(col.getBox());
                List<WheelMath.Item> listTreeItems = wheelDriver.treeItems(col);
                if (!listTreeItems.isEmpty()) {
                    WheelMath wheelMath = WheelMath.INSTANCE;
                    List<WheelMath.Item> $this$map$iv = listTreeItems;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        WheelMath.Item it = (WheelMath.Item) item$iv$iv;
                        destination$iv$iv.add(Boxing.boxInt(it.getCenterY()));
                    }
                    Integer h = wheelMath.itemHeight((List) destination$iv$iv);
                    int anchor = WheelMath.INSTANCE.selectedIndex(listTreeItems, col.getMid(), h);
                    if (anchor >= 0) {
                        listTreeItems = WheelMath.INSTANCE.column(listTreeItems, anchor);
                    }
                    List<WheelMath.Item> list = listTreeItems;
                    WheelMath wheelMath2 = WheelMath.INSTANCE;
                    int mid = col.getMid();
                    WheelMath wheelMath3 = WheelMath.INSTANCE;
                    List<WheelMath.Item> $this$map$iv2 = list;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        WheelMath.Item it2 = (WheelMath.Item) item$iv$iv2;
                        destination$iv$iv2.add(Boxing.boxInt(it2.getCenterY()));
                    }
                    Integer numItemHeight = wheelMath3.itemHeight((List) destination$iv$iv2);
                    if (numItemHeight == null) {
                        numItemHeight = h;
                    }
                    int i = wheelMath2.selectedIndex(list, mid, numItemHeight);
                    if (i >= 0) {
                        return new Reading(list.get(i).getText(), list, i);
                    }
                    int index$iv = 0;
                    Iterator<WheelMath.Item> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object item$iv = it3.next();
                            WheelMath.Item it4 = (WheelMath.Item) item$iv;
                            if (!(it4.getCenterY() > col.getMid())) {
                                index$iv++;
                            }
                        } else {
                            index$iv = -1;
                        }
                    }
                    int below = index$iv;
                    String strBetween = below > 0 ? WheelMath.INSTANCE.between(list.get(below - 1).getText(), list.get(below).getText()) : null;
                    if (strBetween != null) {
                        String mid2 = strBetween;
                        List $this$read_u24lambda_u2414 = CollectionsKt.toMutableList((Collection) list);
                        $this$read_u24lambda_u2414.add(below, new WheelMath.Item(mid2, (list.get(below - 1).getCenterX() + list.get(below).getCenterX()) / 2, col.getMid(), true, 0, 16, null));
                        return new Reading(mid2, $this$read_u24lambda_u2414, below);
                    }
                    WheelMath wheelMath4 = WheelMath.INSTANCE;
                    List<WheelMath.Item> $this$map$iv3 = list;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    for (Object item$iv$iv3 : $this$map$iv3) {
                        WheelMath.Item it5 = (WheelMath.Item) item$iv$iv3;
                        destination$iv$iv3.add(Boxing.boxInt(it5.getCenterY()));
                    }
                    ArrayList arrayList = (List) destination$iv$iv3;
                    int $i$f$map = col.getMid();
                    WheelMath wheelMath5 = WheelMath.INSTANCE;
                    List<WheelMath.Item> $this$map$iv4 = list;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    for (Object item$iv$iv4 : $this$map$iv4) {
                        WheelMath.Item it6 = (WheelMath.Item) item$iv$iv4;
                        destination$iv$iv4.add(Boxing.boxInt(it6.getCenterY()));
                    }
                    Integer numItemHeight2 = wheelMath5.itemHeight((List) destination$iv$iv4);
                    if (numItemHeight2 != null) {
                        h = numItemHeight2;
                    }
                    int j = wheelMath4.selected(arrayList, $i$f$map, h);
                    WheelMath.Item item2 = (WheelMath.Item) CollectionsKt.getOrNull(list, j);
                    return new Reading(item2 != null ? item2.getText() : null, list, j);
                }
                Function1<Continuation<? super List<VisibleTextLine>>, Object> function1 = wheelDriver.ocr;
                c09291.L$0 = wheelDriver;
                c09291.L$1 = col;
                c09291.label = 1;
                objInvoke = function1.invoke(c09291);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                col2 = col;
                break;
                break;
            case 1:
                col2 = (Column) c09291.L$1;
                wheelDriver = (WheelDriver) c09291.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable iterableEmptyList = (List) objInvoke;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$forEach$iv$iv$iv = iterableEmptyList;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
            VisibleTextLine l = (VisibleTextLine) element$iv$iv;
            int cx = wheelDriver.px((l.getBounds().get(0).intValue() + l.getBounds().get(2).intValue()) / 2, wheelDriver.width);
            C09291 c09292 = c09291;
            int cy = wheelDriver.px((l.getBounds().get(1).intValue() + l.getBounds().get(3).intValue()) / 2, wheelDriver.height);
            if (!col2.getBox().contains(cx, cy)) {
                item = null;
            } else if (!(cx <= col2.getRight() && col2.getLeft() <= cx) || StringsKt.isBlank(l.getText()) || StringsKt.trim((CharSequence) l.getText()).toString().length() > 24) {
                item = null;
            } else {
                item = new WheelMath.Item(StringsKt.trim((CharSequence) l.getText()).toString(), cx, cy, false, 0, 24, null);
            }
            if (item != null) {
                destination$iv$iv5.add(item);
            }
            c09291 = c09292;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv5;
        List lines = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.WheelDriver$read$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WheelMath.Item it7 = (WheelMath.Item) t;
                WheelMath.Item it8 = (WheelMath.Item) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it7.getCenterY()), Integer.valueOf(it8.getCenterY()));
            }
        });
        WheelMath wheelMath6 = WheelMath.INSTANCE;
        List $this$map$iv5 = lines;
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
        for (Object item$iv$iv5 : $this$map$iv5) {
            WheelMath.Item it7 = (WheelMath.Item) item$iv$iv5;
            destination$iv$iv6.add(Boxing.boxInt(it7.getCenterY()));
        }
        ArrayList arrayList2 = (List) destination$iv$iv6;
        int $i$f$map2 = col2.getMid();
        WheelMath wheelMath7 = WheelMath.INSTANCE;
        List $this$map$iv6 = lines;
        Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
        for (Object item$iv$iv6 : $this$map$iv6) {
            WheelMath.Item it8 = (WheelMath.Item) item$iv$iv6;
            destination$iv$iv7.add(Boxing.boxInt(it8.getCenterY()));
        }
        int i2 = wheelMath6.selected(arrayList2, $i$f$map2, wheelMath7.itemHeight((List) destination$iv$iv7));
        WheelMath.Item item3 = (WheelMath.Item) CollectionsKt.getOrNull(lines, i2);
        return new Reading(item3 != null ? item3.getText() : null, lines, i2);
    }

    private final List<WheelMath.Item> treeItems(Column col) {
        List out = new ArrayList();
        Rect r = new Rect();
        if (col.getRoot().getChildCount() == 0) {
            treeItems$add(this, r, col, out, col.getRoot());
        } else {
            treeItems$walk(this, r, col, out, col.getRoot(), 0);
        }
        List $this$sortedBy$iv = out;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.WheelDriver$treeItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WheelMath.Item it = (WheelMath.Item) t;
                WheelMath.Item it2 = (WheelMath.Item) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it.getCenterY()), Integer.valueOf(it2.getCenterY()));
            }
        });
    }

    private static final boolean treeItems$add(WheelDriver this$0, Rect r, Column $col, List<WheelMath.Item> list, AccessibilityNodeInfo n) {
        WheelMath.Item it;
        String label = this$0.itemLabel(n);
        boolean z = false;
        if (label == null) {
            return false;
        }
        n.getBoundsInScreen(r);
        if (!r.isEmpty() && $col.getBox().contains(r.centerX(), r.centerY())) {
            int left = $col.getLeft();
            int right = $col.getRight();
            int iCenterX = r.centerX();
            if (left <= iCenterX && iCenterX <= right) {
                List<WheelMath.Item> $this$none$iv = list;
                if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                    Iterator it2 = $this$none$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z = true;
                            break;
                        }
                        Object element$iv = it2.next();
                        it = (WheelMath.Item) element$iv;
                    } while (!(Intrinsics.areEqual(it.getText(), label) && Math.abs(it.getCenterY() - r.centerY()) < 4));
                } else {
                    z = true;
                }
                if (z) {
                    list.add(new WheelMath.Item(label, r.centerX(), r.centerY(), n.isSelected(), r.height()));
                }
                return true;
            }
        }
        return false;
    }

    private static final void treeItems$walk(WheelDriver this$0, Rect r, Column $col, List<WheelMath.Item> list, AccessibilityNodeInfo n, int depth) {
        int childCount = n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo c = n.getChild(i);
            if (c != null && c.isVisibleToUser() && !treeItems$add(this$0, r, $col, list, c) && depth < 4) {
                treeItems$walk(this$0, r, $col, list, c, depth + 1);
            }
        }
    }

    private final String itemLabel(AccessibilityNodeInfo n) {
        String string;
        String strOwnLabel = ScreenReader.INSTANCE.ownLabel(n);
        if (strOwnLabel == null) {
            return null;
        }
        String it = strOwnLabel;
        CharSequence stateDescription = n.getStateDescription();
        String state = (stateDescription == null || (string = stateDescription.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        String str = state;
        if (!(str == null || str.length() == 0) && !Intrinsics.areEqual(it, state) && StringsKt.contains$default((CharSequence) it, (CharSequence) state, false, 2, (Object) null)) {
            CharSequence $this$trim$iv = StringsKt.replace$default(it, state, "", false, 4, (Object) null);
            CharSequence $this$trim$iv$iv = $this$trim$iv;
            int startIndex$iv$iv = 0;
            int endIndex$iv$iv = $this$trim$iv$iv.length() - 1;
            boolean startFound$iv$iv = false;
            while (startIndex$iv$iv <= endIndex$iv$iv) {
                int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
                char it2 = $this$trim$iv$iv.charAt(index$iv$iv);
                char it3 = (CharsKt.isWhitespace(it2) || !Character.isLetterOrDigit(it2)) ? (char) 1 : (char) 0;
                if (startFound$iv$iv) {
                    if (it3 == 0) {
                        break;
                    }
                    endIndex$iv$iv--;
                } else if (it3 == 0) {
                    startFound$iv$iv = true;
                } else {
                    startIndex$iv$iv++;
                }
            }
            String $this$trim$iv2 = $this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString();
            String $this$trim$iv3 = $this$trim$iv2;
            if ($this$trim$iv3.length() == 0) {
                $this$trim$iv3 = it;
            }
            it = $this$trim$iv3;
        }
        return it.length() <= 24 ? it : null;
    }

    private final AccessibilityNodeInfo scrollableWheel(AccessibilityNodeInfo start, Rect startBox) {
        if (scrollable(start)) {
            return start;
        }
        Rect r = new Rect();
        AccessibilityNodeInfo p = start.getParent();
        int depth = 0;
        while (p != null) {
            int depth2 = depth + 1;
            if (depth >= 5) {
                break;
            }
            if (scrollable(p)) {
                p.getBoundsInScreen(r);
                int i = startBox.left;
                int i2 = startBox.right;
                int iCenterX = r.centerX();
                boolean z = false;
                if (i <= iCenterX && iCenterX <= i2) {
                    z = true;
                }
                if (z) {
                    return p;
                }
                return null;
            }
            p = p.getParent();
            depth = depth2;
        }
        ArrayDeque queue = new ArrayDeque();
        queue.add(start);
        int visited = 0;
        while (!queue.isEmpty()) {
            int visited2 = visited + 1;
            if (visited >= 60) {
                break;
            }
            AccessibilityNodeInfo c = (AccessibilityNodeInfo) queue.removeFirst();
            if (scrollable(c)) {
                return c;
            }
            int childCount = c.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                AccessibilityNodeInfo p0 = c.getChild(i3);
                if (p0 != null) {
                    queue.add(p0);
                }
            }
            visited = visited2;
        }
        return null;
    }

    private final Column columnOf(AccessibilityNodeInfo start, Rect startBox, AccessibilityNodeInfo wheel) {
        int ownHeight = RangesKt.coerceAtLeast(startBox.height(), 1);
        if (wheel != null && !Intrinsics.areEqual(wheel, start)) {
            Rect it = new Rect();
            wheel.getBoundsInScreen(it);
            if (it.width() <= startBox.width() * 2) {
                Rect p0 = new Rect();
                wheel.getBoundsInScreen(p0);
                return new Column(wheel, p0, p0.left, p0.right, startBox.centerY(), ownHeight);
            }
        }
        if (start.getChildCount() > 0) {
            Column own = new Column(start, new Rect(startBox), startBox.left, startBox.right, startBox.centerY(), startBox.height() / 5);
            if (treeItems(own).size() >= 2) {
                return own;
            }
        }
        Column best = null;
        AccessibilityNodeInfo p = start.getParent();
        int depth = 0;
        while (p != null) {
            int depth2 = depth + 1;
            if (depth >= 5) {
                break;
            }
            Rect p1 = new Rect();
            p.getBoundsInScreen(p1);
            Column c = new Column(p, p1, startBox.left, startBox.right, startBox.centerY(), ownHeight);
            int n = treeItems(c).size();
            if (n >= 3) {
                return c;
            }
            if (n >= 2 && best == null) {
                best = c;
            }
            p = p.getParent();
            depth = depth2;
        }
        return best == null ? new Column(start, new Rect(startBox), startBox.left, startBox.right, startBox.centerY(), ownHeight) : best;
    }

    private final boolean scrollable(AccessibilityNodeInfo n) {
        return n.isScrollable() || canStep(n);
    }

    private final boolean canStep(AccessibilityNodeInfo n) {
        Iterable actionList = n.getActionList();
        Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
        Iterable $this$any$iv = actionList;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            AccessibilityNodeInfo.AccessibilityAction it = (AccessibilityNodeInfo.AccessibilityAction) element$iv;
            if (it.getId() == 4096 || it.getId() == 8192) {
                return true;
            }
        }
        return false;
    }

    private final AccessibilityNodeInfo editableOf(AccessibilityNodeInfo wheel) {
        if (wheel.isEditable()) {
            return wheel;
        }
        int childCount = wheel.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo c = wheel.getChild(i);
            if (c != null && c.isEditable() && c.isVisibleToUser()) {
                return c;
            }
        }
        return null;
    }

    private final int px(int n, int size) {
        return MathKt.roundToInt(((double) ((size - 1) * n)) / 999.0d);
    }

    static /* synthetic */ WheelOutcome outcome$default(WheelDriver wheelDriver, boolean z, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return wheelDriver.outcome(z, str, str2, str3, str4);
    }

    private final WheelOutcome outcome(boolean reached, String value, String from, String method, String error) {
        String str;
        String str2;
        String strClean = WheelMath.INSTANCE.clean(value);
        String strClean2 = WheelMath.INSTANCE.clean(from);
        int i = this.attempts;
        if (!reached) {
            if (error == null) {
                str2 = "not_reached";
            } else {
                str = error;
            }
            return new WheelOutcome(reached, strClean, strClean2, i, method, str, null, 64, null);
        }
        str2 = null;
        str = str2;
        return new WheelOutcome(reached, strClean, strClean2, i, method, str, null, 64, null);
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/phone/a11y/WheelDriver$Companion;", "", "<init>", "()V", "MAX_STEPS", "", "MAX_UP", "MAX_DOWN", "MAX_ITEM_CHARS", "ASSUMED_ROWS", "MIN_DRAG_ROWS", "MIN_DRAG_PX", "SETTLE_MS", "", "MAX_SETTLE_READS", "MAX_RECHECKS", "STEP_QUIET_MS", "STEP_CAP_MS", "DRAG_QUIET_MS", "DRAG_CAP_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
