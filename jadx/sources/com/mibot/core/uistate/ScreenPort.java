package com.mibot.core.uistate;

import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.visual.FrameGrid;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ*\u0010\u001e\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001f\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H¦@¢\u0006\u0002\u0010\u0016J&\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ*\u0010%\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010&\u001a\u00020'H¦@¢\u0006\u0002\u0010(J8\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/H¦@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020'2\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104J6\u00105\u001a\u00020\u00122\u001e\u00106\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019070\u000f0\u000f2\u0006\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010<J \u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\b\b\u0002\u0010?\u001a\u00020'H¦@¢\u0006\u0002\u0010@J(\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020'H\u0096@¢\u0006\u0002\u0010CJ(\u0010D\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010\u00192\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010GJ,\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u00142\b\u0010J\u001a\u0004\u0018\u00010\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010 J\u001e\u0010K\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010L\u001a\u00020M2\u0006\u0010I\u001a\u00020NH\u0096@¢\u0006\u0002\u0010OJ\u001c\u0010P\u001a\u00020M2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\u000fH\u0096@¢\u0006\u0002\u0010SJ&\u0010T\u001a\u00020U2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010 J\u0016\u0010W\u001a\u00020'2\u0006\u0010F\u001a\u00020/H¦@¢\u0006\u0002\u0010XJ\u0016\u0010Y\u001a\u00020'2\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010XJ(\u0010Z\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00142\b\u0010V\u001a\u0004\u0018\u00010\u00142\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010\\J*\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010_\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u00142\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010\\J6\u0010`\u001a\b\u0012\u0004\u0012\u00020^0\u000f2\u0006\u0010_\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020/2\u0006\u0010a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010bJ\u0018\u0010c\u001a\u0004\u0018\u00010d2\u0006\u0010e\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010fJ \u0010g\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014070\u000fH¦@¢\u0006\u0002\u0010\bJ \u0010h\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0iH\u0096@¢\u0006\u0002\u0010\bJ\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020k0\u000fH\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010p\u001a\u0004\u0018\u00010qH\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010r\u001a\u00020'H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010s\u001a\u0004\u0018\u00010tH\u0096@¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010l\u001a\u0004\u0018\u00010m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006u"}, d2 = {"Lcom/mibot/core/uistate/ScreenPort;", "", "appAccess", "Lcom/mibot/core/access/AppAccessPolicy;", "getAppAccess", "()Lcom/mibot/core/access/AppAccessPolicy;", "checkAppAccess", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "readVisibleText", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "tapRef", "Lcom/mibot/core/uistate/ActionResult;", "ref", "", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "packageName", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/mibot/core/uistate/AppWait;", "timeoutMs", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "shareText", "systemAction", "Lcom/mibot/core/uistate/SystemActionResult;", "Lcom/mibot/core/uistate/SystemAction;", "(Lcom/mibot/core/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/mibot/core/uistate/WheelOutcome;", "value", "waitStable", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/mibot/core/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/mibot/core/uistate/SystemCommandResult;", DshToolRegistry.COMMAND_TOOL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "otherProfiles", "", "appCopies", "Lcom/mibot/core/uistate/AppCopy;", "afterTask", "Lcom/mibot/core/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/mibot/core/uistate/AfterTaskMarks;", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScreenPort {

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenPort$awaitChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {}, l = {295}, m = "awaitChange", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.awaitChange(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenPort$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {0}, l = {230, 230}, m = "clearAt", n = {"$this"}, s = {"L$0"})
    static final class C13141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13141(Continuation<? super C13141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.clearAt(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenPort$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {0, 0}, l = {226, 226}, m = "typeAt", n = {"$this", "text"}, s = {"L$0", "L$1"})
    static final class C13151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13151(Continuation<? super C13151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.typeAt(null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.ScreenPort$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {}, l = {302}, m = "watchEvents", n = {}, s = {})
    static final class C13161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13161(Continuation<? super C13161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.watchEvents(null, null, null, 0L, 0, this);
        }
    }

    Object appCopies(Continuation<? super List<AppCopy>> continuation);

    Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation);

    Object awaitChange(long j, Continuation<? super Boolean> continuation);

    Object back(Continuation<? super ActionResult> continuation);

    Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation);

    Object checkAppAccess(Continuation<? super Unit> continuation);

    Object checkScreen(Continuation<? super ScreenCheck> continuation);

    Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation);

    Object clearText(String str, String str2, Continuation<? super ActionResult> continuation);

    Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation);

    Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation);

    Object frameGrid(Continuation<? super FrameGrid> continuation);

    Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation);

    AfterTaskMarks getAfterTask();

    AppAccessPolicy getAppAccess();

    Object idleScroll(double d, Continuation<? super Boolean> continuation);

    Object isProtected(Continuation<? super Boolean> continuation);

    Object listApps(Continuation<? super List<Pair<String, String>>> continuation);

    Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation);

    Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation);

    Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation);

    Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation);

    Object peek(Continuation<? super ScreenSnapshot> continuation);

    Object pressKey(int i, Continuation<? super ActionResult> continuation);

    Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation);

    Object screenshotPng(Continuation<? super byte[]> continuation);

    Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation);

    Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation);

    Object shareText(String str, String str2, Continuation<? super ActionResult> continuation);

    Object snapshot(Continuation<? super ScreenSnapshot> continuation);

    Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation);

    Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation);

    Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation);

    Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation);

    Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation);

    Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation);

    Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation);

    Object waitStable(long j, Continuation<? super Boolean> continuation);

    Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation);

    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static AppAccessPolicy getAppAccess(ScreenPort $this) {
            return AppAccessPolicy.INSTANCE.getALLOW();
        }

        public static Object checkAppAccess(ScreenPort $this, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        public static Object peek(ScreenPort $this, Continuation<? super ScreenSnapshot> continuation) {
            return $this.snapshot(continuation);
        }

        public static Object readVisibleText(ScreenPort $this, Continuation<? super List<VisibleTextLine>> continuation) {
            return null;
        }

        public static Object doubleTapRef(ScreenPort $this, String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(ScreenPortKt.DOUBLE_TAP_UNSUPPORTED, null, 2, null);
        }

        public static Object doubleTapXY(ScreenPort $this, int x, int y, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(ScreenPortKt.DOUBLE_TAP_UNSUPPORTED, null, 2, null);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0069 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object typeAt(ScreenPort $this, int x, int y, String text, Continuation<? super ActionResult> continuation) {
            C13151 c13151;
            Object objTapXY;
            ScreenPort $this2;
            String text2;
            ActionResult it;
            Object objTypeText;
            if (continuation instanceof C13151) {
                c13151 = (C13151) continuation;
                if ((c13151.label & Integer.MIN_VALUE) != 0) {
                    c13151.label -= Integer.MIN_VALUE;
                } else {
                    c13151 = new C13151(continuation);
                }
            } else {
                c13151 = new C13151(continuation);
            }
            Object $result = c13151.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (c13151.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c13151.L$0 = $this;
                    c13151.L$1 = text;
                    c13151.label = 1;
                    objTapXY = $this.tapXY(x, y, c13151);
                    if (objTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this2 = $this;
                    text2 = text;
                    it = (ActionResult) objTapXY;
                    if (it instanceof ActionResult.Ok) {
                        return it;
                    }
                    c13151.L$0 = null;
                    c13151.L$1 = null;
                    c13151.label = 2;
                    objTypeText = $this2.typeText(null, null, text2, c13151);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (ActionResult) objTypeText;
                case 1:
                    text2 = (String) c13151.L$1;
                    ScreenPort $this3 = (ScreenPort) c13151.L$0;
                    ResultKt.throwOnFailure($result);
                    $this2 = $this3;
                    objTapXY = $result;
                    it = (ActionResult) objTapXY;
                    if (it instanceof ActionResult.Ok) {
                        return it;
                    }
                    c13151.L$0 = null;
                    c13151.L$1 = null;
                    c13151.label = 2;
                    objTypeText = $this2.typeText(null, null, text2, c13151);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (ActionResult) objTypeText;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objTypeText = $result;
                    return (ActionResult) objTypeText;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0052  */
        /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object clearAt(ScreenPort $this, int x, int y, Continuation<? super ActionResult> continuation) {
            C13141 c13141;
            Object objTapXY;
            ActionResult it;
            Object objClearText;
            if (continuation instanceof C13141) {
                c13141 = (C13141) continuation;
                if ((c13141.label & Integer.MIN_VALUE) != 0) {
                    c13141.label -= Integer.MIN_VALUE;
                } else {
                    c13141 = new C13141(continuation);
                }
            } else {
                c13141 = new C13141(continuation);
            }
            Object $result = c13141.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (c13141.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c13141.L$0 = $this;
                    c13141.label = 1;
                    objTapXY = $this.tapXY(x, y, c13141);
                    if (objTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (ActionResult) objTapXY;
                    if (it instanceof ActionResult.Ok) {
                        return it;
                    }
                    c13141.L$0 = null;
                    c13141.label = 2;
                    objClearText = $this.clearText(null, null, c13141);
                    if (objClearText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (ActionResult) objClearText;
                case 1:
                    $this = (ScreenPort) c13141.L$0;
                    ResultKt.throwOnFailure($result);
                    objTapXY = $result;
                    it = (ActionResult) objTapXY;
                    if (it instanceof ActionResult.Ok) {
                        return it;
                    }
                    c13141.L$0 = null;
                    c13141.label = 2;
                    objClearText = $this.clearText(null, null, c13141);
                    if (objClearText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (ActionResult) objClearText;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objClearText = $result;
                    return (ActionResult) objClearText;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public static /* synthetic */ Object swipe$default(ScreenPort screenPort, int i, int i2, int i3, int i4, long j, Continuation continuation, int i5, Object obj) {
            if (obj == null) {
                return screenPort.swipe(i, i2, i3, i4, (i5 & 16) != 0 ? 400L : j, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: swipe");
        }

        public static Object idleScroll(ScreenPort $this, double fraction, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object gesture(ScreenPort $this, List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static /* synthetic */ Object openApp$default(ScreenPort screenPort, String str, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openApp");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return screenPort.openApp(str, z, continuation);
        }

        public static Object openAppCopy(ScreenPort $this, String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static /* synthetic */ Object openAppCopy$default(ScreenPort screenPort, String str, int i, boolean z, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openAppCopy");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            return screenPort.openAppCopy(str, i, z, continuation);
        }

        public static Object awaitAppFree(ScreenPort $this, String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
            return AppWait.Unsupported;
        }

        public static Object openLink(ScreenPort $this, String action, String uri, String packageName, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object shareText(ScreenPort $this, String packageName, String text, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object systemAction(ScreenPort $this, SystemAction action, Continuation<? super SystemActionResult> continuation) {
            return new SystemActionResult(new ActionResult.Failed("unsupported", null, 2, null), null, null, null, false, false, null, 126, null);
        }

        public static Object bulkCalendarInsert(ScreenPort $this, List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
            return new SystemActionResult(new ActionResult.Failed(SystemActionResult.NOT_SUPPORTED, null, 2, null), null, null, null, false, false, null, 126, null);
        }

        public static Object setWheel(ScreenPort $this, String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
            return new WheelOutcome(false, null, null, 0, VoiceRole.NONE, "unsupported", null, 64, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object awaitChange(ScreenPort screenPort, long timeoutMs, Continuation<? super Boolean> continuation) {
            AnonymousClass1 anonymousClass1;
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
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(timeoutMs, 0L);
                    anonymousClass1.label = 1;
                    if (DelayKt.delay(jCoerceAtLeast, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Boxing.boxBoolean(false);
        }

        public static Object waitFor(ScreenPort $this, String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object nextEvent(ScreenPort $this, String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) {
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object watchEvents(ScreenPort $this, String kind, String packageName, long durationMs, int i, Continuation<? super List<ScreenEvent>> continuation) {
            C13161 c13161;
            Object objNextEvent;
            if (continuation instanceof C13161) {
                c13161 = (C13161) continuation;
                if ((c13161.label & Integer.MIN_VALUE) != 0) {
                    c13161.label -= Integer.MIN_VALUE;
                } else {
                    c13161 = new C13161(continuation);
                }
            } else {
                c13161 = new C13161(continuation);
            }
            Object $result = c13161.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (c13161.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c13161.label = 1;
                    objNextEvent = $this.nextEvent(kind, packageName, durationMs, c13161);
                    if (objNextEvent == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objNextEvent = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return CollectionsKt.listOfNotNull(objNextEvent);
        }

        public static Object systemCommand(ScreenPort $this, String command, Continuation<? super SystemCommandResult> continuation) {
            return null;
        }

        public static Object otherProfiles(ScreenPort $this, Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return MapsKt.emptyMap();
        }

        public static Object appCopies(ScreenPort $this, Continuation<? super List<AppCopy>> continuation) {
            return CollectionsKt.emptyList();
        }

        public static AfterTaskMarks getAfterTask(ScreenPort $this) {
            return null;
        }

        public static Object checkScreen(ScreenPort $this, Continuation<? super ScreenCheck> continuation) {
            return null;
        }

        public static Object isProtected(ScreenPort $this, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object frameGrid(ScreenPort $this, Continuation<? super FrameGrid> continuation) {
            return null;
        }
    }
}
