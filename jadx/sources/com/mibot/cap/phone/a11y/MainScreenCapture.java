package com.mibot.cap.phone.a11y;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.mibot.core.uistate.OpenedElsewhere;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WebInfo;
import com.mibot.core.userscreen.CapturedScreen;
import com.mibot.core.userscreen.UserScreen;
import com.mibot.core.userscreen.UserScreenText;
import com.mibot.vision.BitmapImageOps;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: MainScreenCapture.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0012JL\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002J\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0006\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenCapture;", "", "<init>", "()V", "TAG", "", "JPEG_QUALITY", "", "OCR_WAIT_MS", "", "sourcePackages", "", "service", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "shoot", "Lkotlin/Pair;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "Lcom/mibot/cap/phone/a11y/ScreenRead;", "(Lcom/mibot/cap/phone/a11y/ScreenAccessibility;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "build", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "shot", "read", "topInset", "bottomInset", "appLabel", "Lkotlin/Function1;", "(Lcom/mibot/cap/phone/a11y/ScreenAccessibility;Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;Lcom/mibot/cap/phone/a11y/ScreenRead;IILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readTree", "snapshotOf", "Lcom/mibot/core/uistate/ScreenSnapshot;", "r", "width", "height", "recognize", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "bmp", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class MainScreenCapture {
    public static final int $stable = 0;
    public static final MainScreenCapture INSTANCE = new MainScreenCapture();
    private static final int JPEG_QUALITY = 88;
    private static final long OCR_WAIT_MS = 4000;
    private static final String TAG = "MikaScreenCapture";

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.MainScreenCapture$recognize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.MainScreenCapture", f = "MainScreenCapture.kt", i = {}, l = {106}, m = "recognize", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenCapture.this.recognize(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.MainScreenCapture$shoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.MainScreenCapture", f = "MainScreenCapture.kt", i = {0, 0}, l = {WheelDriver.MIN_DRAG_PX}, m = "shoot", n = {"this", "service"}, s = {"L$0", "L$1"})
    static final class C01161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01161(Continuation<? super C01161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenCapture.this.shoot(null, (Continuation) this);
        }
    }

    private MainScreenCapture() {
    }

    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "", "Captured", "Self", "Unavailable", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Captured;", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Self;", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Unavailable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public interface Result {

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Captured;", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "shot", "Lcom/mibot/core/userscreen/CapturedScreen;", "<init>", "(Lcom/mibot/core/userscreen/CapturedScreen;)V", "getShot", "()Lcom/mibot/core/userscreen/CapturedScreen;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final class Captured implements Result {
            public static final int $stable = 8;
            private final CapturedScreen shot;

            public Captured(CapturedScreen shot) {
                Intrinsics.checkNotNullParameter(shot, "shot");
                this.shot = shot;
            }

            public final CapturedScreen getShot() {
                return this.shot;
            }
        }

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Self;", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Self implements Result {
            public static final int $stable = 0;
            public static final Self INSTANCE = new Self();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Self)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -2127022618;
            }

            public String toString() {
                return "Self";
            }

            private Self() {
            }
        }

        /* JADX INFO: compiled from: MainScreenCapture.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result$Unavailable;", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Unavailable implements Result {
            public static final int $stable = 0;
            public static final Unavailable INSTANCE = new Unavailable();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unavailable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -966152074;
            }

            public String toString() {
                return "Unavailable";
            }

            private Unavailable() {
            }
        }
    }

    public final Set<String> sourcePackages(ScreenAccessibility service) {
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(service, "service");
        boolean z = false;
        Iterable $this$filter$iv = service.windowsOn(0);
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv$iv;
            if (it2.getType() == 1) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List windows = (List) destination$iv$iv;
        if (windows.isEmpty()) {
            return null;
        }
        List $this$map$iv = windows;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AccessibilityWindowInfo it3 = (AccessibilityWindowInfo) item$iv$iv;
            AccessibilityNodeInfo root = it3.getRoot();
            destination$iv$iv2.add((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString());
        }
        Iterable packages = (List) destination$iv$iv2;
        Iterable $this$any$iv = packages;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it4 = (String) element$iv;
                String str = it4;
                if (str == null || StringsKt.isBlank(str)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        return CollectionsKt.toSet(CollectionsKt.filterNotNull(packages));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object shoot(ScreenAccessibility service, Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>> continuation) {
        C01161 c01161;
        Object objTakeMainScreenshot;
        MainScreenCapture mainScreenCapture;
        Object obj;
        if (continuation instanceof C01161) {
            c01161 = (C01161) continuation;
            if ((c01161.label & Integer.MIN_VALUE) != 0) {
                c01161.label -= Integer.MIN_VALUE;
            } else {
                c01161 = new C01161(continuation);
            }
        } else {
            c01161 = new C01161(continuation);
        }
        Object $result = c01161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01161.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01161.L$0 = this;
                c01161.L$1 = service;
                c01161.label = 1;
                objTakeMainScreenshot = service.takeMainScreenshot(c01161);
                if (objTakeMainScreenshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mainScreenCapture = this;
                break;
                break;
            case 1:
                service = (ScreenAccessibility) c01161.L$1;
                mainScreenCapture = (MainScreenCapture) c01161.L$0;
                ResultKt.throwOnFailure($result);
                objTakeMainScreenshot = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenAccessibility.MainShot shot = (ScreenAccessibility.MainShot) objTakeMainScreenshot;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            MainScreenCapture $this$shoot_u24lambda_u243 = mainScreenCapture;
            obj = kotlin.Result.constructor-impl($this$shoot_u24lambda_u243.readTree(service));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        ScreenRead read = (ScreenRead) obj;
        return TuplesKt.to(shot, read);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.MainScreenCapture$build$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/phone/a11y/MainScreenCapture$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.MainScreenCapture$build$2", f = "MainScreenCapture.kt", i = {0, 0, 0, 0, 0, 0}, l = {WheelDriver.MAX_STEPS}, m = "invokeSuspend", n = {"pkg", "label", "bmp", "jpeg", "snap", "now"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ Function1<String, String> $appLabel;
        final /* synthetic */ int $bottomInset;
        final /* synthetic */ ScreenRead $read;
        final /* synthetic */ ScreenAccessibility $service;
        final /* synthetic */ ScreenAccessibility.MainShot $shot;
        final /* synthetic */ int $topInset;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ScreenRead screenRead, ScreenAccessibility screenAccessibility, ScreenAccessibility.MainShot mainShot, Function1<? super String, String> function1, int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$read = screenRead;
            this.$service = screenAccessibility;
            this.$shot = mainShot;
            this.$appLabel = function1;
            this.$topInset = i;
            this.$bottomInset = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$read, this.$service, this.$shot, this.$appLabel, this.$topInset, this.$bottomInset, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:109:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:0x0117  */
        /* JADX WARN: Code duplicated, block: B:48:0x011a A[Catch: all -> 0x0241, TRY_ENTER, TryCatch #0 {all -> 0x0241, blocks: (B:39:0x00f1, B:48:0x011a, B:50:0x0125), top: B:99:0x00f1 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0125 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:39:0x00f1, B:48:0x011a, B:50:0x0125), top: B:99:0x00f1 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0161 A[Catch: all -> 0x023e, TryCatch #6 {all -> 0x023e, blocks: (B:54:0x014b, B:60:0x015d, B:62:0x0161, B:66:0x0175, B:68:0x017d), top: B:111:0x0118 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0171  */
        /* JADX WARN: Code duplicated, block: B:81:0x01e7 A[Catch: all -> 0x023a, TryCatch #5 {all -> 0x023a, blocks: (B:79:0x01c5, B:82:0x01f3, B:86:0x0210, B:81:0x01e7), top: B:109:0x01c5 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x020e  */
        /* JADX WARN: Code duplicated, block: B:85:0x020f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v3, types: [android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v18, types: [android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r8v20 */
        /* JADX WARN: Type inference failed for: r8v21 */
        /* JADX WARN: Type inference failed for: r8v23, types: [android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r8v24 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List list;
            ?? r8;
            boolean z;
            ScreenRead screenRead;
            ScreenSnapshot screenSnapshotSnapshotOf;
            ScreenSnapshot screenSnapshot;
            long j;
            byte[] bArr;
            ?? r16;
            String str;
            String str2;
            String str3;
            ScreenSnapshot screenSnapshot2;
            byte[] bArr2;
            String str4;
            Object obj2;
            Object obj3;
            BitmapImageOps bitmapImageOps;
            Bitmap bitmap;
            List list2;
            Pair pairLines;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z2 = true;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ScreenRead screenRead2 = this.$read;
                    list = null;
                    String topPackage = screenRead2 != null ? screenRead2.getTopPackage() : null;
                    if (Intrinsics.areEqual(topPackage, this.$service.getPackageName())) {
                        ScreenAccessibility.MainShot mainShot = this.$shot;
                        ScreenAccessibility.MainShot.Ok ok = mainShot instanceof ScreenAccessibility.MainShot.Ok ? (ScreenAccessibility.MainShot.Ok) mainShot : null;
                        if (ok != null && (bitmap = ok.getBitmap()) != null) {
                            bitmap.recycle();
                        }
                        return Result.Self.INSTANCE;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str5 = topPackage != null ? (String) this.$appLabel.invoke(topPackage) : null;
                    ScreenAccessibility.MainShot mainShot2 = this.$shot;
                    if (mainShot2 instanceof ScreenAccessibility.MainShot.Failed) {
                        Log.w(MainScreenCapture.TAG, "screenshot failed: " + ((ScreenAccessibility.MainShot.Failed) this.$shot).getCode());
                        return Result.Unavailable.INSTANCE;
                    }
                    if (Intrinsics.areEqual(mainShot2, ScreenAccessibility.MainShot.Secure.INSTANCE)) {
                        return new Result.Captured(new CapturedScreen((byte[]) null, new UserScreen("", jCurrentTimeMillis, topPackage, str5, true, (List) null, false, 96, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                    }
                    if (!(mainShot2 instanceof ScreenAccessibility.MainShot.Ok)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Bitmap bitmap2 = ((ScreenAccessibility.MainShot.Ok) this.$shot).getBitmap();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap2.compress(Bitmap.CompressFormat.JPEG, MainScreenCapture.JPEG_QUALITY, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        ScreenRead screenRead3 = this.$read;
                        if (screenRead3 == null) {
                            z = false;
                            if (!z) {
                                bitmapImageOps = BitmapImageOps.INSTANCE;
                                Intrinsics.checkNotNull(byteArray);
                                if (bitmapImageOps.isMostlyBlack(byteArray)) {
                                    Result.Captured captured = new Result.Captured(new CapturedScreen((byte[]) null, new UserScreen("", jCurrentTimeMillis, topPackage, str5, true, (List) null, false, 96, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                                    bitmap2.recycle();
                                    return captured;
                                }
                            }
                            screenRead = this.$read;
                            if (screenRead != null) {
                                screenSnapshotSnapshotOf = MainScreenCapture.INSTANCE.snapshotOf(screenRead, bitmap2.getWidth(), bitmap2.getHeight());
                            } else {
                                screenSnapshotSnapshotOf = null;
                            }
                            screenSnapshot = screenSnapshotSnapshotOf;
                            if (screenSnapshot == null) {
                            }
                            j = jCurrentTimeMillis;
                            bArr = byteArray;
                            r16 = bitmap2;
                            str = str5;
                            str2 = topPackage;
                            list2 = list;
                            if (screenSnapshot != null) {
                                pairLines = UserScreenText.INSTANCE.lines(screenSnapshot, list2, ScreenPortKt.normalize(this.$topInset, r16.getHeight()), ScreenPortKt.normalize(r16.getHeight() - this.$bottomInset, r16.getHeight()));
                                if (pairLines == null) {
                                    pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                                }
                            } else {
                                pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                            }
                            List list3 = (List) pairLines.component1();
                            if (!((Boolean) pairLines.component2()).booleanValue()) {
                                z2 = false;
                            }
                            Result.Captured captured2 = new Result.Captured(new CapturedScreen(bArr, new UserScreen("", j, str2, str, false, list3, z2, 16, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                            r16.recycle();
                            return captured2;
                        }
                        try {
                            if (screenRead3.getAnyAppWindow()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            try {
                                if (!z) {
                                    bitmapImageOps = BitmapImageOps.INSTANCE;
                                    Intrinsics.checkNotNull(byteArray);
                                    if (bitmapImageOps.isMostlyBlack(byteArray)) {
                                        try {
                                            Result.Captured captured3 = new Result.Captured(new CapturedScreen((byte[]) null, new UserScreen("", jCurrentTimeMillis, topPackage, str5, true, (List) null, false, 96, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                                            bitmap2.recycle();
                                            return captured3;
                                        } catch (Throwable th) {
                                            th = th;
                                            r8 = bitmap2;
                                        }
                                    }
                                }
                                screenRead = this.$read;
                                if (screenRead != null) {
                                    screenSnapshotSnapshotOf = MainScreenCapture.INSTANCE.snapshotOf(screenRead, bitmap2.getWidth(), bitmap2.getHeight());
                                } else {
                                    screenSnapshotSnapshotOf = null;
                                }
                                screenSnapshot = screenSnapshotSnapshotOf;
                                if (screenSnapshot == null && UserScreenText.INSTANCE.needsOcr(screenSnapshot)) {
                                    this.L$0 = topPackage;
                                    str3 = str5;
                                    this.L$1 = str3;
                                    this.L$2 = bitmap2;
                                    this.L$3 = byteArray;
                                    this.L$4 = screenSnapshot;
                                    j = jCurrentTimeMillis;
                                    this.J$0 = j;
                                    this.label = 1;
                                    Object objRecognize = MainScreenCapture.INSTANCE.recognize(bitmap2, (Continuation) this);
                                    if (objRecognize == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    screenSnapshot2 = screenSnapshot;
                                    bArr2 = byteArray;
                                    r8 = bitmap2;
                                    str4 = topPackage;
                                    obj2 = obj;
                                    obj3 = objRecognize;
                                    try {
                                        list = (List) obj3;
                                        bArr = bArr2;
                                        r16 = r8;
                                        screenSnapshot = screenSnapshot2;
                                        String str6 = str4;
                                        str = str3;
                                        str2 = str6;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } else {
                                    j = jCurrentTimeMillis;
                                    bArr = byteArray;
                                    r16 = bitmap2;
                                    str = str5;
                                    str2 = topPackage;
                                }
                                list2 = list;
                                if (screenSnapshot != null) {
                                    try {
                                        pairLines = UserScreenText.INSTANCE.lines(screenSnapshot, list2, ScreenPortKt.normalize(this.$topInset, r16.getHeight()), ScreenPortKt.normalize(r16.getHeight() - this.$bottomInset, r16.getHeight()));
                                        if (pairLines == null) {
                                            pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r8 = r16;
                                    }
                                } else {
                                    pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                                }
                                List list4 = (List) pairLines.component1();
                                if (!((Boolean) pairLines.component2()).booleanValue()) {
                                    z2 = false;
                                }
                                Result.Captured captured4 = new Result.Captured(new CapturedScreen(bArr, new UserScreen("", j, str2, str, false, list4, z2, 16, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                                r16.recycle();
                                return captured4;
                            } catch (Throwable th4) {
                                th = th4;
                                r8 = MainScreenCapture.JPEG_QUALITY;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r8 = bitmap2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r8 = bitmap2;
                    }
                    r8.recycle();
                    throw th;
                case 1:
                    obj3 = obj;
                    long j2 = this.J$0;
                    screenSnapshot2 = (ScreenSnapshot) this.L$4;
                    bArr2 = (byte[]) this.L$3;
                    r8 = (Bitmap) this.L$2;
                    str3 = (String) this.L$1;
                    str4 = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        j = j2;
                        obj2 = obj3;
                        r8 = r8;
                        list = (List) obj3;
                        bArr = bArr2;
                        r16 = r8;
                        screenSnapshot = screenSnapshot2;
                        String str7 = str4;
                        str = str3;
                        str2 = str7;
                        list2 = list;
                        if (screenSnapshot != null) {
                            pairLines = UserScreenText.INSTANCE.lines(screenSnapshot, list2, ScreenPortKt.normalize(this.$topInset, r16.getHeight()), ScreenPortKt.normalize(r16.getHeight() - this.$bottomInset, r16.getHeight()));
                            if (pairLines == null) {
                                pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                            }
                        } else {
                            pairLines = TuplesKt.to(CollectionsKt.emptyList(), Boxing.boxBoolean(false));
                        }
                        List list5 = (List) pairLines.component1();
                        if (!((Boolean) pairLines.component2()).booleanValue()) {
                            z2 = false;
                        }
                        Result.Captured captured5 = new Result.Captured(new CapturedScreen(bArr, new UserScreen("", j, str2, str, false, list5, z2, 16, (DefaultConstructorMarker) null), (Set) null, 4, (DefaultConstructorMarker) null));
                        r16.recycle();
                        return captured5;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object build(ScreenAccessibility service, ScreenAccessibility.MainShot shot, ScreenRead read, int topInset, int bottomInset, Function1<? super String, String> function1, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(read, service, shot, function1, topInset, bottomInset, null), continuation);
    }

    private final ScreenRead readTree(ScreenAccessibility service) {
        Object obj;
        Iterable $this$filter$iv = service.windowsOn(0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv$iv;
            if (it.getType() == 1) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List windows = (List) destination$iv$iv;
        DisplayMetrics m = service.getResources().getDisplayMetrics();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            MainScreenCapture mainScreenCapture = this;
            obj = kotlin.Result.constructor-impl(service.overlays().area());
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        OverlayArea size = (OverlayArea) obj;
        return ScreenReader.INSTANCE.read(windows, size != null ? size.getWidth() : m.widthPixels, size != null ? size.getHeight() : m.heightPixels);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScreenSnapshot snapshotOf(ScreenRead r, int width, int height) {
        String topPackage = r.getTopPackage();
        Iterable $this$map$iv = r.getEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NodeEntry it = (NodeEntry) item$iv$iv;
            destination$iv$iv.add(it.getElement());
        }
        return new ScreenSnapshot("user-screen", topPackage, (List) destination$iv$iv, width, height, false, false, r.getAnyAppWindow(), (WebInfo) null, (String) null, r.getWindows(), (OpenedElsewhere) null, (String) null, 7008, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.MainScreenCapture$recognize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "Lkotlinx/coroutines/CoroutineScope;"}, k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.MainScreenCapture$recognize$2", f = "MainScreenCapture.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C01152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VisibleTextLine>>, Object> {
        final /* synthetic */ Bitmap $bmp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01152(Bitmap bitmap, Continuation<? super C01152> continuation) {
            super(2, continuation);
            this.$bmp = bitmap;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01152(this.$bmp, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<VisibleTextLine>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PhoneOcr phoneOcr = PhoneOcr.INSTANCE;
                    Bitmap bitmapCopy = this.$bmp.copy(Bitmap.Config.ARGB_8888, false);
                    Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                    this.label = 1;
                    Object obj = phoneOcr.read(bitmapCopy, (Continuation) this);
                    return obj == coroutine_suspended ? coroutine_suspended : obj;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object recognize(Bitmap bmp, Continuation<? super List<VisibleTextLine>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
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
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    C01152 c01152 = new C01152(bmp, null);
                    anonymousClass1.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(OCR_WAIT_MS, c01152, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (List) objWithTimeoutOrNull;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w(TAG, "text recognition failed", e2);
            return null;
        }
    }
}
