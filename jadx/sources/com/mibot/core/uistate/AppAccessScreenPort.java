package com.mibot.core.uistate;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.access.AppAccessDenied;
import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.visual.FrameGrid;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AppAccessScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0094\u00012\u00020\u0001:\u0004\u0093\u0001\u0094\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012$\u0010\u0005\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\rH\u0002J8\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u001f\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010#J,\u0010$\u001a\u00020%2\u001c\u0010&\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0082@¢\u0006\u0002\u0010'J2\u0010(\u001a\u0002H)\"\u0004\b\u0000\u0010)2\u001c\u0010*\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H)0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0082@¢\u0006\u0002\u0010'J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\tH\u0002J\u000e\u0010-\u001a\u00020%H\u0096@¢\u0006\u0002\u0010\u001bJ\u000e\u0010.\u001a\u00020%H\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010/\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u00101\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u00103\u001a\u0004\u0018\u000104H\u0096@¢\u0006\u0002\u0010\u001bJ\u000e\u00105\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u00106\u001a\u0004\u0018\u000107H\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J\u001e\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ\u001e\u0010B\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J\u001e\u0010C\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ*\u0010D\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010FJ\"\u0010G\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010<J&\u0010H\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010IJ\u001e\u0010J\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ*\u0010K\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u0010L\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010MJ6\u0010N\u001a\u0002092\u0006\u0010O\u001a\u00020?2\u0006\u0010P\u001a\u00020?2\u0006\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020?2\u0006\u0010S\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010TJ\u0016\u0010U\u001a\u00020\r2\u0006\u0010V\u001a\u00020WH\u0096@¢\u0006\u0002\u0010XJ6\u0010Y\u001a\u0002092\u001e\u0010Z\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?0[0\b0\b2\u0006\u0010S\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\\J\u000e\u0010]\u001a\u000209H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010^\u001a\u0002092\u0006\u0010_\u001a\u00020?H\u0096@¢\u0006\u0002\u0010`J&\u0010a\u001a\u00020b2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010c\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010FJ\u0016\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010fJ\u0016\u0010g\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010fJ(\u0010h\u001a\u00020\r2\u0006\u0010i\u001a\u00020\t2\b\u0010c\u001a\u0004\u0018\u00010\t2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010jJ*\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010m\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010jJ6\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\b2\u0006\u0010m\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010o\u001a\u00020?H\u0096@¢\u0006\u0002\u0010pJ\u001e\u0010q\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010r\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010sJ&\u0010t\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010u\u001a\u00020?2\u0006\u0010r\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010vJ\u001e\u0010w\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J,\u0010x\u001a\u0002092\b\u0010y\u001a\u0004\u0018\u00010\t2\b\u0010z\u001a\u0004\u0018\u00010\t2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010FJ(\u0010{\u001a\u00020|2\u0006\u0010,\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010?2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010}J\u0018\u0010~\u001a\u00020\u007f2\u0007\u0010y\u001a\u00030\u0080\u0001H\u0096@¢\u0006\u0003\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0007\u0010\u0084\u0001\u001a\u00020\tH\u0096@¢\u0006\u0003\u0010\u0085\u0001J \u0010\u0086\u0001\u001a\u00020\u007f2\u000e\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\bH\u0096@¢\u0006\u0003\u0010\u0089\u0001J!\u0010\u008a\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0[0\bH\u0096@¢\u0006\u0002\u0010\u001bJ\"\u0010\u008b\u0001\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u008c\u0001H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\bH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R.\u0010\u0005\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/mibot/core/uistate/AppAccessScreenPort;", "Lcom/mibot/core/uistate/ScreenPort;", "inner", "appAccess", "Lcom/mibot/core/access/AppAccessPolicy;", "packages", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "", "protectedUi", "Lkotlin/Function0;", "", "ownPackage", "windowToken", "", "clock", "<init>", "(Lcom/mibot/core/uistate/ScreenPort;Lcom/mibot/core/access/AppAccessPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getAppAccess", "()Lcom/mibot/core/access/AppAccessPolicy;", "Lkotlin/jvm/functions/Function1;", "verified", "Lcom/mibot/core/uistate/AppAccessScreenPort$Verified;", "checkAppAccess", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stillVerified", "state", "Lcom/mibot/core/access/AppAccessState;", "guarded", "verify", "found", HelperHandoff.KEY_TOKEN, "(Lcom/mibot/core/access/AppAccessState;Ljava/util/List;ZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observed", "Lcom/mibot/core/uistate/ScreenSnapshot;", "read", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UiStates.CHECKED, ExifInterface.GPS_DIRECTION_TRUE, ChatSearchUnits.BODY, "target", "packageName", "snapshot", "peek", "screenshotPng", "", "readVisibleText", "Lcom/mibot/core/uistate/VisibleTextLine;", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", "isProtected", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "tapRef", "Lcom/mibot/core/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/mibot/core/uistate/WheelOutcome;", "value", "waitStable", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/mibot/core/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "openLink", "action", "uri", "awaitAppFree", "Lcom/mibot/core/uistate/AppWait;", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemAction", "Lcom/mibot/core/uistate/SystemActionResult;", "Lcom/mibot/core/uistate/SystemAction;", "(Lcom/mibot/core/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/mibot/core/uistate/SystemCommandResult;", DshToolRegistry.COMMAND_TOOL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "otherProfiles", "", "appCopies", "Lcom/mibot/core/uistate/AppCopy;", "afterTask", "Lcom/mibot/core/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/mibot/core/uistate/AfterTaskMarks;", "Verified", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccessScreenPort implements ScreenPort {
    public static final long CHECK_TTL_MS = 1000;
    public static final long RETRY_MS = 100;
    private final AppAccessPolicy appAccess;
    private final Function0<Long> clock;
    private final ScreenPort inner;
    private final String ownPackage;
    private final Function1<Continuation<? super List<String>>, Object> packages;
    private final Function0<Boolean> protectedUi;
    private volatile Verified verified;
    private final Function0<Long> windowToken;

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$checkAppAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 0}, l = {39, 39}, m = "checkAppAccess", n = {HelperHandoff.KEY_TOKEN, "guarded"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return AppAccessScreenPort.this.checkAppAccess(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$checked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 0, 1, 2}, l = {82, 83, 84}, m = UiStates.CHECKED, n = {"this", ChatSearchUnits.BODY, "this", "value"}, s = {"L$0", "L$1", "L$0", "L$0"})
    static final class C12791<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12791(Continuation<? super C12791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.checked(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$observed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {1, 1, 1, 2, 2, 2, 3}, l = {73, 76, 77, 77}, m = "observed", n = {"this", HelperHandoff.KEY_TOKEN, "guarded", HelperHandoff.KEY_TOKEN, "snap", "guarded", "snap"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0"})
    static final class C12891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12891(Continuation<? super C12891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.observed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$verify$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {55, 57}, m = "verify", n = {"this", "s", "guarded", "this", "s", "t", "guarded"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C13021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C13021(Continuation<? super C13021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.verify(null, null, false, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppAccessScreenPort(ScreenPort inner, AppAccessPolicy appAccess, Function1<? super Continuation<? super List<String>>, ? extends Object> packages, Function0<Boolean> protectedUi, String ownPackage, Function0<Long> function0, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(appAccess, "appAccess");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(protectedUi, "protectedUi");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.inner = inner;
        this.appAccess = appAccess;
        this.packages = packages;
        this.protectedUi = protectedUi;
        this.ownPackage = ownPackage;
        this.windowToken = function0;
        this.clock = clock;
    }

    public /* synthetic */ AppAccessScreenPort(ScreenPort screenPort, AppAccessPolicy appAccessPolicy, Function1 function1, Function0 function0, String str, Function0 function2, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenPort, appAccessPolicy, function1, (i & 8) != 0 ? new Function0() { // from class: com.mibot.core.uistate.AppAccessScreenPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppAccessScreenPort._init_$lambda$0());
            }
        } : function0, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : function2, (i & 64) != 0 ? new Function0() { // from class: com.mibot.core.uistate.AppAccessScreenPort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(AppAccessScreenPort._init_$lambda$1());
            }
        } : function3);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return this.appAccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$1() {
        return System.nanoTime() / ((long) DurationKt.NANOS_IN_MILLIS);
    }

    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/uistate/AppAccessScreenPort$Verified;", "", HelperHandoff.KEY_TOKEN, "", "revision", "guarded", "", MainScreenWatch.KEY_AT, "<init>", "(JJZJ)V", "getToken", "()J", "getRevision", "getGuarded", "()Z", "getAt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Verified {
        private final long at;
        private final boolean guarded;
        private final long revision;
        private final long token;

        public Verified(long token, long revision, boolean guarded, long at) {
            this.token = token;
            this.revision = revision;
            this.guarded = guarded;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final boolean getGuarded() {
            return this.guarded;
        }

        public final long getRevision() {
            return this.revision;
        }

        public final long getToken() {
            return this.token;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AppAccessScreenPort appAccessScreenPort;
        AppAccessState state;
        boolean guarded;
        Long token;
        Object obj;
        List<String> list;
        boolean guarded2;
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
                appAccessScreenPort = this;
                state = appAccessScreenPort.getAppAccess().current();
                if (!state.getAvailable()) {
                    throw new AppAccessDenied("app_access_unavailable", null);
                }
                guarded = appAccessScreenPort.protectedUi.invoke().booleanValue();
                if ((!state.getBlocked().isEmpty() || guarded) && !appAccessScreenPort.stillVerified(state, guarded)) {
                    Function0<Long> function0 = appAccessScreenPort.windowToken;
                    Long token2 = function0 != null ? function0.invoke() : null;
                    Function1<Continuation<? super List<String>>, Object> function1 = appAccessScreenPort.packages;
                    anonymousClass1.L$0 = token2;
                    anonymousClass1.L$1 = appAccessScreenPort;
                    anonymousClass1.L$2 = state;
                    anonymousClass1.Z$0 = guarded;
                    anonymousClass1.label = 1;
                    Object objInvoke = function1.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    token = token2;
                    obj = objInvoke;
                    list = (List) obj;
                    if (guarded) {
                        guarded2 = true;
                    } else {
                        guarded2 = false;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    if (appAccessScreenPort.verify(state, list, guarded2, token, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 1:
                boolean guarded3 = anonymousClass1.Z$0;
                state = (AppAccessState) anonymousClass1.L$2;
                AppAccessScreenPort appAccessScreenPort2 = (AppAccessScreenPort) anonymousClass1.L$1;
                Long token3 = (Long) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                token = token3;
                obj = $result;
                guarded = guarded3;
                appAccessScreenPort = appAccessScreenPort2;
                list = (List) obj;
                if (guarded) {
                    guarded2 = true;
                } else {
                    guarded2 = false;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                if (appAccessScreenPort.verify(state, list, guarded2, token, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean stillVerified(AppAccessState state, boolean guarded) {
        Function0<Long> function0;
        Verified v = this.verified;
        if (v == null || (function0 = this.windowToken) == null) {
            return false;
        }
        long token = function0.invoke().longValue();
        return v.getToken() == token && v.getRevision() == state.getRevision() && v.getGuarded() == guarded && this.clock.invoke().longValue() - v.getAt() <= 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[LOOP:0: B:51:0x0113->B:81:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, com.mibot.core.access.AppAccessState] */
    public final Object verify(AppAccessState appAccessState, List<String> list, boolean z, Long l, Continuation<? super Unit> continuation) {
        C13021 c13021;
        AppAccessScreenPort appAccessScreenPort;
        List<String> list2;
        Long t;
        boolean guarded;
        Ref.ObjectRef s;
        boolean z2;
        AppAccessScreenPort appAccessScreenPort2;
        Ref.ObjectRef s2;
        Function0<Long> function0;
        Long t2;
        Object objInvoke;
        boolean guarded2;
        boolean z3;
        AppAccessDenied it;
        if (continuation instanceof C13021) {
            c13021 = (C13021) continuation;
            if ((c13021.label & Integer.MIN_VALUE) != 0) {
                c13021.label -= Integer.MIN_VALUE;
            } else {
                c13021 = new C13021(continuation);
            }
        } else {
            c13021 = new C13021(continuation);
        }
        Object $result = c13021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Verified verified = null;
        switch (c13021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                appAccessScreenPort = this;
                list2 = list;
                t = l;
                guarded = z;
                appAccessScreenPort.verified = null;
                s = new Ref.ObjectRef();
                s.element = appAccessState;
                if (!((AppAccessState) s.element).getBlocked().isEmpty()) {
                    List<String> $this$any$iv = list2;
                    if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it2 = $this$any$iv.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object element$iv = it2.next();
                                String str = (String) element$iv;
                                if (str == null || StringsKt.isBlank(str)) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    if (z2) {
                        c13021.L$0 = appAccessScreenPort;
                        c13021.L$1 = s;
                        c13021.Z$0 = guarded;
                        c13021.label = 1;
                        if (DelayKt.delay(100L, c13021) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        appAccessScreenPort2 = appAccessScreenPort;
                        s2 = s;
                        function0 = appAccessScreenPort2.windowToken;
                        if (function0 != null) {
                            t2 = function0.invoke();
                        } else {
                            t2 = null;
                        }
                        Function1<Continuation<? super List<String>>, Object> function1 = appAccessScreenPort2.packages;
                        c13021.L$0 = appAccessScreenPort2;
                        c13021.L$1 = s2;
                        c13021.L$2 = t2;
                        c13021.Z$0 = guarded;
                        c13021.label = 2;
                        objInvoke = function1.invoke(c13021);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        guarded2 = guarded;
                        s2.element = appAccessScreenPort2.getAppAccess().current();
                        guarded = guarded2;
                        s = s2;
                        list2 = (List) objInvoke;
                        AppAccessScreenPort appAccessScreenPort3 = appAccessScreenPort2;
                        t = t2;
                        appAccessScreenPort = appAccessScreenPort3;
                    }
                }
                if (!((AppAccessState) s.element).getAvailable()) {
                    throw new AppAccessDenied("app_access_unavailable", null);
                }
                for (String pkg : list2) {
                    if (!guarded && appAccessScreenPort.ownPackage != null && Intrinsics.areEqual(pkg, appAccessScreenPort.ownPackage)) {
                        throw new AppAccessDenied("app_access_protected", pkg);
                    }
                    it = ((AppAccessState) s.element).denial(pkg);
                    if (it != null) {
                        throw it;
                    }
                }
                if (t != null) {
                    long jLongValue = t.longValue();
                    long revision = ((AppAccessState) s.element).getRevision();
                    if (guarded) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    verified = new Verified(jLongValue, revision, z3, appAccessScreenPort.clock.invoke().longValue());
                }
                appAccessScreenPort.verified = verified;
                return Unit.INSTANCE;
            case 1:
                boolean guarded3 = c13021.Z$0;
                s2 = (Ref.ObjectRef) c13021.L$1;
                appAccessScreenPort2 = (AppAccessScreenPort) c13021.L$0;
                ResultKt.throwOnFailure($result);
                guarded = guarded3;
                function0 = appAccessScreenPort2.windowToken;
                if (function0 != null) {
                    t2 = function0.invoke();
                } else {
                    t2 = null;
                }
                Function1<Continuation<? super List<String>>, Object> function2 = appAccessScreenPort2.packages;
                c13021.L$0 = appAccessScreenPort2;
                c13021.L$1 = s2;
                c13021.L$2 = t2;
                c13021.Z$0 = guarded;
                c13021.label = 2;
                objInvoke = function2.invoke(c13021);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                guarded2 = guarded;
                s2.element = appAccessScreenPort2.getAppAccess().current();
                guarded = guarded2;
                s = s2;
                list2 = (List) objInvoke;
                AppAccessScreenPort appAccessScreenPort4 = appAccessScreenPort2;
                t = t2;
                appAccessScreenPort = appAccessScreenPort4;
                if (!((AppAccessState) s.element).getAvailable()) {
                    throw new AppAccessDenied("app_access_unavailable", null);
                }
                while (r4.hasNext()) {
                    if (!guarded) {
                    }
                    it = ((AppAccessState) s.element).denial(pkg);
                    if (it != null) {
                        throw it;
                    }
                    break;
                }
                if (t != null) {
                    long jLongValue2 = t.longValue();
                    long revision2 = ((AppAccessState) s.element).getRevision();
                    if (guarded) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    verified = new Verified(jLongValue2, revision2, z3, appAccessScreenPort.clock.invoke().longValue());
                }
                appAccessScreenPort.verified = verified;
                return Unit.INSTANCE;
            case 2:
                guarded2 = c13021.Z$0;
                t2 = (Long) c13021.L$2;
                s2 = (Ref.ObjectRef) c13021.L$1;
                appAccessScreenPort2 = (AppAccessScreenPort) c13021.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                s2.element = appAccessScreenPort2.getAppAccess().current();
                guarded = guarded2;
                s = s2;
                list2 = (List) objInvoke;
                AppAccessScreenPort appAccessScreenPort5 = appAccessScreenPort2;
                t = t2;
                appAccessScreenPort = appAccessScreenPort5;
                if (!((AppAccessState) s.element).getAvailable()) {
                    throw new AppAccessDenied("app_access_unavailable", null);
                }
                while (r4.hasNext()) {
                    if (!guarded) {
                    }
                    it = ((AppAccessState) s.element).denial(pkg);
                    if (it != null) {
                        throw it;
                    }
                    break;
                }
                if (t != null) {
                    long jLongValue3 = t.longValue();
                    long revision3 = ((AppAccessState) s.element).getRevision();
                    if (guarded) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    verified = new Verified(jLongValue3, revision3, z3, appAccessScreenPort.clock.invoke().longValue());
                }
                appAccessScreenPort.verified = verified;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object observed(Function1<? super Continuation<? super ScreenSnapshot>, ? extends Object> function1, Continuation<? super ScreenSnapshot> continuation) {
        C12891 c12891;
        boolean guarded;
        Object objInvoke;
        Long token;
        AppAccessScreenPort appAccessScreenPort;
        ScreenSnapshot snap;
        AppAccessState appAccessStateCurrent;
        List<String> listAccessPackages;
        Long token2;
        AppAccessState appAccessState;
        AppAccessScreenPort appAccessScreenPort2;
        Object objInvoke2;
        ScreenSnapshot snap2;
        boolean guarded2;
        boolean guarded3;
        if (continuation instanceof C12891) {
            c12891 = (C12891) continuation;
            if ((c12891.label & Integer.MIN_VALUE) != 0) {
                c12891.label -= Integer.MIN_VALUE;
            } else {
                c12891 = new C12891(continuation);
            }
        } else {
            c12891 = new C12891(continuation);
        }
        Object $result = c12891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppAccessState state = getAppAccess().current();
                if (!state.getAvailable()) {
                    throw new AppAccessDenied("app_access_unavailable", null);
                }
                guarded = this.protectedUi.invoke().booleanValue();
                if (state.getBlocked().isEmpty() && !guarded) {
                    c12891.label = 1;
                    Object objInvoke3 = function1.invoke(c12891);
                    return objInvoke3 == coroutine_suspended ? coroutine_suspended : objInvoke3;
                }
                Function0<Long> function0 = this.windowToken;
                Long token3 = function0 != null ? function0.invoke() : null;
                c12891.L$0 = this;
                c12891.L$1 = token3;
                c12891.Z$0 = guarded;
                c12891.label = 2;
                objInvoke = function1.invoke(c12891);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                token = token3;
                appAccessScreenPort = this;
                snap = (ScreenSnapshot) objInvoke;
                appAccessStateCurrent = appAccessScreenPort.getAppAccess().current();
                listAccessPackages = AppAccessScreenPortKt.accessPackages(snap);
                if (listAccessPackages == null) {
                    Function1<Continuation<? super List<String>>, Object> function2 = appAccessScreenPort.packages;
                    c12891.L$0 = token;
                    c12891.L$1 = snap;
                    c12891.L$2 = appAccessScreenPort;
                    c12891.L$3 = appAccessStateCurrent;
                    c12891.Z$0 = guarded;
                    c12891.label = 3;
                    objInvoke2 = function2.invoke(c12891);
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    boolean z = guarded;
                    snap2 = snap;
                    guarded2 = z;
                    listAccessPackages = (List) objInvoke2;
                    token2 = token;
                    ScreenSnapshot screenSnapshot = snap2;
                    guarded = guarded2;
                    snap = screenSnapshot;
                    AppAccessScreenPort appAccessScreenPort3 = appAccessScreenPort;
                    appAccessState = appAccessStateCurrent;
                    appAccessScreenPort2 = appAccessScreenPort3;
                } else {
                    token2 = token;
                    AppAccessScreenPort appAccessScreenPort4 = appAccessScreenPort;
                    appAccessState = appAccessStateCurrent;
                    appAccessScreenPort2 = appAccessScreenPort4;
                }
                if (guarded) {
                    guarded3 = true;
                } else {
                    guarded3 = false;
                }
                c12891.L$0 = snap;
                c12891.L$1 = null;
                c12891.L$2 = null;
                c12891.L$3 = null;
                c12891.label = 4;
                if (appAccessScreenPort2.verify(appAccessState, listAccessPackages, guarded3, token2, c12891) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return snap;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                boolean guarded4 = c12891.Z$0;
                Long token4 = (Long) c12891.L$1;
                appAccessScreenPort = (AppAccessScreenPort) c12891.L$0;
                ResultKt.throwOnFailure($result);
                guarded = guarded4;
                token = token4;
                objInvoke = $result;
                snap = (ScreenSnapshot) objInvoke;
                appAccessStateCurrent = appAccessScreenPort.getAppAccess().current();
                listAccessPackages = AppAccessScreenPortKt.accessPackages(snap);
                if (listAccessPackages == null) {
                    Function1<Continuation<? super List<String>>, Object> function3 = appAccessScreenPort.packages;
                    c12891.L$0 = token;
                    c12891.L$1 = snap;
                    c12891.L$2 = appAccessScreenPort;
                    c12891.L$3 = appAccessStateCurrent;
                    c12891.Z$0 = guarded;
                    c12891.label = 3;
                    objInvoke2 = function3.invoke(c12891);
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    boolean z2 = guarded;
                    snap2 = snap;
                    guarded2 = z2;
                    listAccessPackages = (List) objInvoke2;
                    token2 = token;
                    ScreenSnapshot screenSnapshot2 = snap2;
                    guarded = guarded2;
                    snap = screenSnapshot2;
                    AppAccessScreenPort appAccessScreenPort5 = appAccessScreenPort;
                    appAccessState = appAccessStateCurrent;
                    appAccessScreenPort2 = appAccessScreenPort5;
                } else {
                    token2 = token;
                    AppAccessScreenPort appAccessScreenPort6 = appAccessScreenPort;
                    appAccessState = appAccessStateCurrent;
                    appAccessScreenPort2 = appAccessScreenPort6;
                }
                if (guarded) {
                    guarded3 = true;
                } else {
                    guarded3 = false;
                }
                c12891.L$0 = snap;
                c12891.L$1 = null;
                c12891.L$2 = null;
                c12891.L$3 = null;
                c12891.label = 4;
                if (appAccessScreenPort2.verify(appAccessState, listAccessPackages, guarded3, token2, c12891) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return snap;
            case 3:
                guarded2 = c12891.Z$0;
                appAccessStateCurrent = (AppAccessState) c12891.L$3;
                appAccessScreenPort = (AppAccessScreenPort) c12891.L$2;
                snap2 = (ScreenSnapshot) c12891.L$1;
                token = (Long) c12891.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke2 = $result;
                listAccessPackages = (List) objInvoke2;
                token2 = token;
                ScreenSnapshot screenSnapshot3 = snap2;
                guarded = guarded2;
                snap = screenSnapshot3;
                AppAccessScreenPort appAccessScreenPort7 = appAccessScreenPort;
                appAccessState = appAccessStateCurrent;
                appAccessScreenPort2 = appAccessScreenPort7;
                if (guarded) {
                    guarded3 = true;
                } else {
                    guarded3 = false;
                }
                c12891.L$0 = snap;
                c12891.L$1 = null;
                c12891.L$2 = null;
                c12891.L$3 = null;
                c12891.label = 4;
                if (appAccessScreenPort2.verify(appAccessState, listAccessPackages, guarded3, token2, c12891) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return snap;
            case 4:
                ScreenSnapshot snap3 = (ScreenSnapshot) c12891.L$0;
                ResultKt.throwOnFailure($result);
                return snap3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object checked(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C12791 c12791;
        AppAccessScreenPort appAccessScreenPort;
        Object value;
        if (continuation instanceof C12791) {
            c12791 = (C12791) continuation;
            if ((c12791.label & Integer.MIN_VALUE) != 0) {
                c12791.label -= Integer.MIN_VALUE;
            } else {
                c12791 = new C12791(continuation);
            }
        } else {
            c12791 = new C12791(continuation);
        }
        Object $result = c12791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12791.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                appAccessScreenPort = this;
                c12791.L$0 = appAccessScreenPort;
                c12791.L$1 = function1;
                c12791.label = 1;
                if (appAccessScreenPort.checkAppAccess(c12791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c12791.L$0 = appAccessScreenPort;
                c12791.L$1 = null;
                c12791.label = 2;
                value = function1.invoke(c12791);
                if (value == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c12791.L$0 = value;
                c12791.label = 3;
                if (appAccessScreenPort.checkAppAccess(c12791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return value;
            case 1:
                function1 = (Function1) c12791.L$1;
                appAccessScreenPort = (AppAccessScreenPort) c12791.L$0;
                ResultKt.throwOnFailure($result);
                c12791.L$0 = appAccessScreenPort;
                c12791.L$1 = null;
                c12791.label = 2;
                value = function1.invoke(c12791);
                if (value == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c12791.L$0 = value;
                c12791.label = 3;
                if (appAccessScreenPort.checkAppAccess(c12791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return value;
            case 2:
                AppAccessScreenPort appAccessScreenPort2 = (AppAccessScreenPort) c12791.L$0;
                ResultKt.throwOnFailure($result);
                appAccessScreenPort = appAccessScreenPort2;
                value = $result;
                c12791.L$0 = value;
                c12791.label = 3;
                if (appAccessScreenPort.checkAppAccess(c12791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return value;
            case 3:
                Object value2 = c12791.L$0;
                ResultKt.throwOnFailure($result);
                return value2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void target(String packageName) {
        AppAccessDenied it = getAppAccess().current().denial(packageName);
        if (it != null) {
            throw it;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$snapshot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenSnapshot;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$snapshot$2", f = "AppAccessScreenPort.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class C12962 extends SuspendLambda implements Function1<Continuation<? super ScreenSnapshot>, Object> {
        int label;

        C12962(Continuation<? super C12962> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12962(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((C12962) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objSnapshot = AppAccessScreenPort.this.inner.snapshot(this);
                    return objSnapshot == coroutine_suspended ? coroutine_suspended : objSnapshot;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$peek$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenSnapshot;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$peek$2", f = "AppAccessScreenPort.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    static final class C12902 extends SuspendLambda implements Function1<Continuation<? super ScreenSnapshot>, Object> {
        int label;

        C12902(Continuation<? super C12902> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12902(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((C12902) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objPeek = AppAccessScreenPort.this.inner.peek(this);
                    return objPeek == coroutine_suspended ? coroutine_suspended : objPeek;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        return observed(new C12962(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$screenshotPng$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$screenshotPng$2", f = "AppAccessScreenPort.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class C12932 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        int label;

        C12932(Continuation<? super C12932> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12932(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super byte[]> continuation) {
            return ((C12932) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objScreenshotPng = AppAccessScreenPort.this.inner.screenshotPng(this);
                    return objScreenshotPng == coroutine_suspended ? coroutine_suspended : objScreenshotPng;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return observed(new C12902(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$readVisibleText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/VisibleTextLine;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$readVisibleText$2", f = "AppAccessScreenPort.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class C12922 extends SuspendLambda implements Function1<Continuation<? super List<? extends VisibleTextLine>>, Object> {
        int label;

        C12922(Continuation<? super C12922> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12922(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends VisibleTextLine>> continuation) {
            return invoke2((Continuation<? super List<VisibleTextLine>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<VisibleTextLine>> continuation) {
            return ((C12922) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object visibleText = AppAccessScreenPort.this.inner.readVisibleText(this);
                    return visibleText == coroutine_suspended ? coroutine_suspended : visibleText;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        return checked(new C12932(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$frameGrid$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/visual/FrameGrid;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$frameGrid$2", f = "AppAccessScreenPort.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class C12842 extends SuspendLambda implements Function1<Continuation<? super FrameGrid>, Object> {
        int label;

        C12842(Continuation<? super C12842> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12842(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super FrameGrid> continuation) {
            return ((C12842) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objFrameGrid = AppAccessScreenPort.this.inner.frameGrid(this);
                    return objFrameGrid == coroutine_suspended ? coroutine_suspended : objFrameGrid;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return checked(new C12922(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$isProtected$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$isProtected$2", f = "AppAccessScreenPort.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class C12872 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C12872(Continuation<? super C12872> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12872(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C12872) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objIsProtected = AppAccessScreenPort.this.inner.isProtected(this);
                    return objIsProtected == coroutine_suspended ? coroutine_suspended : objIsProtected;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        return checked(new C12842(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$checkScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenCheck;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$checkScreen$2", f = "AppAccessScreenPort.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    static final class C12782 extends SuspendLambda implements Function1<Continuation<? super ScreenCheck>, Object> {
        int label;

        C12782(Continuation<? super C12782> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12782(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenCheck> continuation) {
            return ((C12782) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objCheckScreen = AppAccessScreenPort.this.inner.checkScreen(this);
                    return objCheckScreen == coroutine_suspended ? coroutine_suspended : objCheckScreen;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return checked(new C12872(null), continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        return checked(new C12782(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$tapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$tapRef$2", f = "AppAccessScreenPort.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class C12982 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12982(String str, String str2, Continuation<? super C12982> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12982(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12982) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTapRef = AppAccessScreenPort.this.inner.tapRef(this.$ref, this.$snapshotId, this);
                    return objTapRef == coroutine_suspended ? coroutine_suspended : objTapRef;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$tapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$tapXY$2", f = "AppAccessScreenPort.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C12992 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12992(int i, int i2, Continuation<? super C12992> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12992(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12992) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTapXY = AppAccessScreenPort.this.inner.tapXY(this.$x, this.$y, this);
                    return objTapXY == coroutine_suspended ? coroutine_suspended : objTapXY;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return checked(new C12982(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$doubleTapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$doubleTapRef$2", f = "AppAccessScreenPort.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
    static final class C12822 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12822(String str, String str2, Continuation<? super C12822> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12822(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12822) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objDoubleTapRef = AppAccessScreenPort.this.inner.doubleTapRef(this.$ref, this.$snapshotId, this);
                    return objDoubleTapRef == coroutine_suspended ? coroutine_suspended : objDoubleTapRef;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        return checked(new C12992(x, y, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$doubleTapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$doubleTapXY$2", f = "AppAccessScreenPort.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class C12832 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12832(int i, int i2, Continuation<? super C12832> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12832(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12832) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objDoubleTapXY = AppAccessScreenPort.this.inner.doubleTapXY(this.$x, this.$y, this);
                    return objDoubleTapXY == coroutine_suspended ? coroutine_suspended : objDoubleTapXY;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return checked(new C12822(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$typeText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$typeText$2", f = "AppAccessScreenPort.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C13012 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13012(String str, String str2, String str3, Continuation<? super C13012> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$text = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C13012(this.$ref, this.$snapshotId, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C13012) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTypeText = AppAccessScreenPort.this.inner.typeText(this.$ref, this.$snapshotId, this.$text, this);
                    return objTypeText == coroutine_suspended ? coroutine_suspended : objTypeText;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        return checked(new C12832(x, y, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$clearText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$clearText$2", f = "AppAccessScreenPort.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class C12812 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12812(String str, String str2, Continuation<? super C12812> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12812(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12812) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objClearText = AppAccessScreenPort.this.inner.clearText(this.$ref, this.$snapshotId, this);
                    return objClearText == coroutine_suspended ? coroutine_suspended : objClearText;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeText(String ref, String snapshotId, String text, Continuation<? super ActionResult> continuation) {
        return checked(new C13012(ref, snapshotId, text, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$typeAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$typeAt$2", f = "AppAccessScreenPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
    static final class C13002 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13002(int i, int i2, String str, Continuation<? super C13002> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C13002(this.$x, this.$y, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C13002) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTypeAt = AppAccessScreenPort.this.inner.typeAt(this.$x, this.$y, this.$text, this);
                    return objTypeAt == coroutine_suspended ? coroutine_suspended : objTypeAt;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearText(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return checked(new C12812(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$clearAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$clearAt$2", f = "AppAccessScreenPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
    static final class C12802 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12802(int i, int i2, Continuation<? super C12802> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12802(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12802) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objClearAt = AppAccessScreenPort.this.inner.clearAt(this.$x, this.$y, this);
                    return objClearAt == coroutine_suspended ? coroutine_suspended : objClearAt;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeAt(int x, int y, String text, Continuation<? super ActionResult> continuation) {
        return checked(new C13002(x, y, text, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$scroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$scroll$2", f = "AppAccessScreenPort.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    static final class C12942 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ boolean $down;
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12942(String str, String str2, boolean z, Continuation<? super C12942> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$down = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12942(this.$ref, this.$snapshotId, this.$down, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12942) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objScroll = AppAccessScreenPort.this.inner.scroll(this.$ref, this.$snapshotId, this.$down, this);
                    return objScroll == coroutine_suspended ? coroutine_suspended : objScroll;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearAt(int x, int y, Continuation<? super ActionResult> continuation) {
        return checked(new C12802(x, y, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$swipe$2", f = "AppAccessScreenPort.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class C12972 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12972(int i, int i2, int i3, int i4, long j, Continuation<? super C12972> continuation) {
            super(1, continuation);
            this.$x1 = i;
            this.$y1 = i2;
            this.$x2 = i3;
            this.$y2 = i4;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12972(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12972) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objSwipe = AppAccessScreenPort.this.inner.swipe(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, this);
                    return objSwipe == coroutine_suspended ? coroutine_suspended : objSwipe;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object scroll(String ref, String snapshotId, boolean down, Continuation<? super ActionResult> continuation) {
        return checked(new C12942(ref, snapshotId, down, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$idleScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$idleScroll$2", f = "AppAccessScreenPort.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class C12862 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12862(double d, Continuation<? super C12862> continuation) {
            super(1, continuation);
            this.$fraction = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12862(this.$fraction, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C12862) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objIdleScroll = AppAccessScreenPort.this.inner.idleScroll(this.$fraction, this);
                    return objIdleScroll == coroutine_suspended ? coroutine_suspended : objIdleScroll;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object swipe(int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ActionResult> continuation) {
        return checked(new C12972(x1, y1, x2, y2, durationMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$gesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$gesture$2", f = "AppAccessScreenPort.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C12852 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C12852(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super C12852> continuation) {
            super(1, continuation);
            this.$paths = list;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12852(this.$paths, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12852) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objGesture = AppAccessScreenPort.this.inner.gesture(this.$paths, this.$durationMs, this);
                    return objGesture == coroutine_suspended ? coroutine_suspended : objGesture;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object idleScroll(double fraction, Continuation<? super Boolean> continuation) {
        return checked(new C12862(fraction, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$back$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$back$2", f = "AppAccessScreenPort.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class C12772 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        int label;

        C12772(Continuation<? super C12772> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12772(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12772) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objBack = AppAccessScreenPort.this.inner.back(this);
                    return objBack == coroutine_suspended ? coroutine_suspended : objBack;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
        return checked(new C12852(list, durationMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$pressKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$pressKey$2", f = "AppAccessScreenPort.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class C12912 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $keyCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12912(int i, Continuation<? super C12912> continuation) {
            super(1, continuation);
            this.$keyCode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12912(this.$keyCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C12912) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objPressKey = AppAccessScreenPort.this.inner.pressKey(this.$keyCode, this);
                    return objPressKey == coroutine_suspended ? coroutine_suspended : objPressKey;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        return checked(new C12772(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$setWheel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/WheelOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$setWheel$2", f = "AppAccessScreenPort.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class C12952 extends SuspendLambda implements Function1<Continuation<? super WheelOutcome>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12952(String str, String str2, String str3, Continuation<? super C12952> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$value = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12952(this.$ref, this.$snapshotId, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super WheelOutcome> continuation) {
            return ((C12952) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object wheel = AppAccessScreenPort.this.inner.setWheel(this.$ref, this.$snapshotId, this.$value, this);
                    return wheel == coroutine_suspended ? coroutine_suspended : wheel;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object pressKey(int keyCode, Continuation<? super ActionResult> continuation) {
        return checked(new C12912(keyCode, null), continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object setWheel(String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
        return checked(new C12952(ref, snapshotId, value, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$waitStable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$waitStable$2", f = "AppAccessScreenPort.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class C13042 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13042(long j, Continuation<? super C13042> continuation) {
            super(1, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C13042(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C13042) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWaitStable = AppAccessScreenPort.this.inner.waitStable(this.$timeoutMs, this);
                    return objWaitStable == coroutine_suspended ? coroutine_suspended : objWaitStable;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$awaitChange$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$awaitChange$2", f = "AppAccessScreenPort.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new AnonymousClass2(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwaitChange = AppAccessScreenPort.this.inner.awaitChange(this.$timeoutMs, this);
                    return objAwaitChange == coroutine_suspended ? coroutine_suspended : objAwaitChange;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitStable(long timeoutMs, Continuation<? super Boolean> continuation) {
        return checked(new C13042(timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$waitFor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$waitFor$2", f = "AppAccessScreenPort.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class C13032 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $condition;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13032(String str, String str2, long j, Continuation<? super C13032> continuation) {
            super(1, continuation);
            this.$condition = str;
            this.$value = str2;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C13032(this.$condition, this.$value, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C13032) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWaitFor = AppAccessScreenPort.this.inner.waitFor(this.$condition, this.$value, this.$timeoutMs, this);
                    return objWaitFor == coroutine_suspended ? coroutine_suspended : objWaitFor;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitChange(long timeoutMs, Continuation<? super Boolean> continuation) {
        return checked(new AnonymousClass2(timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$nextEvent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$nextEvent$2", f = "AppAccessScreenPort.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C12882 extends SuspendLambda implements Function1<Continuation<? super ScreenEvent>, Object> {
        final /* synthetic */ String $kind;
        final /* synthetic */ String $packageName;
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12882(String str, String str2, long j, Continuation<? super C12882> continuation) {
            super(1, continuation);
            this.$kind = str;
            this.$packageName = str2;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C12882(this.$kind, this.$packageName, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenEvent> continuation) {
            return ((C12882) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objNextEvent = AppAccessScreenPort.this.inner.nextEvent(this.$kind, this.$packageName, this.$timeoutMs, this);
                    return objNextEvent == coroutine_suspended ? coroutine_suspended : objNextEvent;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitFor(String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
        return checked(new C13032(condition, value, timeoutMs, null), continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object nextEvent(String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) {
        return checked(new C12882(kind, packageName, timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.AppAccessScreenPort$watchEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.AppAccessScreenPort$watchEvents$2", f = "AppAccessScreenPort.kt", i = {}, l = {ConfigOffloadHandler.EXIT_TIMEOUT}, m = "invokeSuspend", n = {}, s = {})
    static final class C13052 extends SuspendLambda implements Function1<Continuation<? super List<? extends ScreenEvent>>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ String $kind;
        final /* synthetic */ int $maxEvents;
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13052(String str, String str2, long j, int i, Continuation<? super C13052> continuation) {
            super(1, continuation);
            this.$kind = str;
            this.$packageName = str2;
            this.$durationMs = j;
            this.$maxEvents = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C13052(this.$kind, this.$packageName, this.$durationMs, this.$maxEvents, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends ScreenEvent>> continuation) {
            return invoke2((Continuation<? super List<ScreenEvent>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<ScreenEvent>> continuation) {
            return ((C13052) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWatchEvents = AppAccessScreenPort.this.inner.watchEvents(this.$kind, this.$packageName, this.$durationMs, this.$maxEvents, this);
                    return objWatchEvents == coroutine_suspended ? coroutine_suspended : objWatchEvents;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object watchEvents(String kind, String packageName, long durationMs, int maxEvents, Continuation<? super List<ScreenEvent>> continuation) {
        return checked(new C13052(kind, packageName, durationMs, maxEvents, null), continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openApp(String packageName, boolean cold, Continuation<? super ActionResult> continuation) {
        target(packageName);
        return this.inner.openApp(packageName, cold, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openAppCopy(String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) {
        target(packageName);
        return this.inner.openAppCopy(packageName, userId, cold, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object shareText(String packageName, String text, Continuation<? super ActionResult> continuation) {
        target(packageName);
        return this.inner.shareText(packageName, text, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openLink(String action, String uri, String packageName, Continuation<? super ActionResult> continuation) {
        if (packageName != null) {
            target(packageName);
        }
        return this.inner.openLink(action, uri, packageName, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitAppFree(String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
        target(packageName);
        return this.inner.awaitAppFree(packageName, userId, timeoutMs, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemAction(SystemAction action, Continuation<? super SystemActionResult> continuation) {
        return this.inner.systemAction(action, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemCommand(String command, Continuation<? super SystemCommandResult> continuation) {
        return this.inner.systemCommand(command, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return this.inner.bulkCalendarInsert(list, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        return this.inner.listApps(continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return this.inner.otherProfiles(continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return this.inner.appCopies(continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return this.inner.getAfterTask();
    }
}
