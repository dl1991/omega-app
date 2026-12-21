package com.mibot.cap.web;

import androidx.core.location.LocationRequestCompat;
import androidx.core.view.MotionEventCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.MlKitException;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.cap.web.CapturedResponse;
import com.mibot.core.cap.web.DownloadInfo;
import com.mibot.core.cap.web.EvalJs;
import com.mibot.core.cap.web.KeepOpenResult;
import com.mibot.core.cap.web.NavResult;
import com.mibot.core.cap.web.PageRead;
import com.mibot.core.cap.web.PageText;
import com.mibot.core.cap.web.ScriptBridge;
import com.mibot.core.cap.web.ScriptRun;
import com.mibot.core.cap.web.SiteModeResult;
import com.mibot.core.cap.web.TabInfo;
import com.mibot.core.cap.web.WaitKind;
import com.mibot.core.cap.web.WaitOutcome;
import com.mibot.core.cap.web.WebPoint;
import com.mibot.core.cap.web.WebPort;
import com.mibot.core.cap.web.WebTabCrashed;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.KeyCombo;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.uistate.SystemCommandResult;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WheelOutcome;
import com.mibot.core.visual.FrameGrid;
import com.openminis.app.sandbox.HandlerStub;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: LazyWebPort.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u009a\u00012\u00020\u0001:\u0002\u009a\u0001B%\u0012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\"J\u001e\u0010)\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0002\u0010'J*\u0010*\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010+\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010,J\"\u0010-\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\"J*\u0010.\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010/\u001a\u00020\rH\u0096@¢\u0006\u0002\u00100J6\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020%2\u0006\u00106\u001a\u000207H\u0096@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020%H\u0096@¢\u0006\u0002\u0010<J\u001e\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u000207H\u0096@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020\r2\u0006\u0010A\u001a\u000207H\u0096@¢\u0006\u0002\u0010BJ \u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150F0EH\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010G\u001a\u0004\u0018\u00010HH\u0096@¢\u0006\u0002\u0010\u0011J\u000e\u0010I\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010J\u001a\u0004\u0018\u00010KH\u0096@¢\u0006\u0002\u0010\u0011J&\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020%2\u0006\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010QJ\u0016\u0010R\u001a\u00020M2\u0006\u0010S\u001a\u00020TH\u0096@¢\u0006\u0002\u0010UJ(\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u00152\u0006\u0010A\u001a\u0002072\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0096@¢\u0006\u0002\u0010[J\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0EH\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010_\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010`J\u0016\u0010a\u001a\u00020\r2\u0006\u0010_\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010`J\u0014\u0010b\u001a\b\u0012\u0004\u0012\u00020c0EH\u0096@¢\u0006\u0002\u0010\u0011J,\u0010d\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00150EH\u0096@¢\u0006\u0002\u0010fJ\u000e\u0010g\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010j\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010kJ\u0010\u0010l\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\u0011J \u0010m\u001a\u0004\u0018\u00010n2\u0006\u0010o\u001a\u00020\r2\u0006\u0010p\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010qJ\u0016\u0010r\u001a\u00020\r2\u0006\u0010s\u001a\u00020tH\u0096@¢\u0006\u0002\u0010uJ&\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020\u00152\u0006\u0010A\u001a\u0002072\u0006\u0010y\u001a\u00020zH\u0096@¢\u0006\u0002\u0010{J\u0016\u0010|\u001a\u00020\u001f2\u0006\u0010}\u001a\u00020~H\u0096@¢\u0006\u0002\u0010\u007fJ+\u0010\u0080\u0001\u001a\u00020\u001f2\u0007\u0010\u0081\u0001\u001a\u00020~2\u0007\u0010\u0082\u0001\u001a\u00020~2\u0007\u0010\u0083\u0001\u001a\u00020%H\u0096@¢\u0006\u0003\u0010\u0084\u0001J(\u0010\u0085\u0001\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0007\u0010\u0086\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010,J\u001a\u0010\u0087\u0001\u001a\u00020\u001f2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0096@¢\u0006\u0003\u0010\u008a\u0001J\"\u0010\u008b\u0001\u001a\u00020\u001f2\u0007\u0010\u008c\u0001\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010qJ5\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010E2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0091\u0001\u001a\u00020\rH\u0096@¢\u0006\u0002\u00100J\u001b\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008e\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010`J.\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010A\u001a\u000207H\u0096@¢\u0006\u0003\u0010\u0099\u0001R&\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u009b\u0001"}, d2 = {"Lcom/mibot/cap/web/LazyWebPort;", "Lcom/mibot/core/cap/web/WebPort;", "create", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "port", "created", "", "getCreated", "()Z", "built", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigate", "Lcom/mibot/core/cap/web/NavResult;", ImagesContract.URL, "", "newTab", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "tapRef", "Lcom/mibot/core/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "packageName", "cold", "waitStable", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "listApps", "", "Lkotlin/Pair;", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", "readPage", "Lcom/mibot/core/cap/web/PageText;", "maxChars", "offset", "scrollLazy", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "req", "Lcom/mibot/core/cap/web/PageRead;", "(Lcom/mibot/core/cap/web/PageRead;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "Lcom/mibot/core/cap/web/EvalJs;", "script", "args", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tabs", "Lcom/mibot/core/cap/web/TabInfo;", "switchTab", "tabId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeTab", "downloads", "Lcom/mibot/core/cap/web/DownloadInfo;", "upload", "paths", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "historyBack", "setSiteMode", "Lcom/mibot/core/cap/web/SiteModeResult;", "mobile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteMode", "keepOpen", "Lcom/mibot/core/cap/web/KeepOpenResult;", "keep", HelperHandoff.KEY_REASON, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScript", "Lcom/mibot/core/cap/web/ScriptRun;", "code", "bridge", "Lcom/mibot/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/mibot/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hover", MainScreenWatch.KEY_AT, "Lcom/mibot/core/cap/web/WebPoint;", "(Lcom/mibot/core/cap/web/WebPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", MainScreenWatch.KEY_FROM, "to", "steps", "(Lcom/mibot/core/cap/web/WebPoint;Lcom/mibot/core/cap/web/WebPoint;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectOption", "option", "pressCombo", "combo", "Lcom/mibot/core/uistate/KeyCombo;", "(Lcom/mibot/core/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerDialog", "accept", "captures", "Lcom/mibot/core/cap/web/CapturedResponse;", "urlContains", "method", "sinceLastAction", "capture", "id", "waitFor", "Lcom/mibot/core/cap/web/WaitOutcome;", "kind", "Lcom/mibot/core/cap/web/WaitKind;", "value", "(Lcom/mibot/core/cap/web/WaitKind;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyWebPort implements WebPort {

    @Deprecated
    public static final String NO_TAB_CODE = "no_tab_open";

    @Deprecated
    public static final String UNAVAILABLE = "browser";
    private final Function1<Continuation<? super WebPort>, Object> create;
    private final Mutex lock;
    private volatile WebPort port;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_TAB = new ActionResult.Failed("no_tab_open", null, 2, null);
    private static final ScreenSnapshot EMPTY = new ScreenSnapshot("w-none-empty", null, CollectionsKt.emptyList(), 0, 0, false, false, false, null, null, null, null, null, 8032, null);

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$answerDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {102}, m = "answerDialog", n = {}, s = {})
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
            return LazyWebPort.this.answerDialog(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$awaitChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {74, 74}, m = "awaitChange", n = {}, s = {})
    static final class C09551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09551(Continuation<? super C09551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$back$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {70}, m = "back", n = {}, s = {})
    static final class C09561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09561(Continuation<? super C09561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.back(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$built$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0, 0, 1, 1}, l = {122, 39}, m = "built", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C09571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09571(Continuation<? super C09571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.built(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$captures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "captures", n = {}, s = {})
    static final class C09581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09581(Continuation<? super C09581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.captures(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {67}, m = "clearText", n = {}, s = {})
    static final class C09591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09591(Continuation<? super C09591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.clearText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$closeTab$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {88}, m = "closeTab", n = {}, s = {})
    static final class C09601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09601(Continuation<? super C09601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.closeTab(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {64}, m = "doubleTapRef", n = {}, s = {})
    static final class C09611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09611(Continuation<? super C09611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.doubleTapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$doubleTapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {65}, m = "doubleTapXY", n = {}, s = {})
    static final class C09621 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09621(Continuation<? super C09621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.doubleTapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$downloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {89}, m = "downloads", n = {}, s = {})
    static final class C09631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09631(Continuation<? super C09631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.downloads(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$drag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {99}, m = "drag", n = {}, s = {})
    static final class C09641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09641(Continuation<? super C09641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.drag(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$evaluate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "evaluate", n = {}, s = {})
    static final class C09651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09651(Continuation<? super C09651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.evaluate(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$historyBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {91}, m = "historyBack", n = {}, s = {})
    static final class C09661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09661(Continuation<? super C09661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.historyBack(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$hover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {98}, m = "hover", n = {}, s = {})
    static final class C09671 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09671(Continuation<? super C09671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.hover(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$idleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {95}, m = "idleScroll", n = {}, s = {})
    static final class C09681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09681(Continuation<? super C09681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.idleScroll(0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$isProtected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {77}, m = "isProtected", n = {}, s = {})
    static final class C09691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09691(Continuation<? super C09691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.isProtected(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$listApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {75}, m = "listApps", n = {}, s = {})
    static final class C09701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09701(Continuation<? super C09701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.listApps(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$navigate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_16, MotionEventCompat.AXIS_GENERIC_16}, m = "navigate", n = {ImagesContract.URL, "newTab"}, s = {"L$0", "Z$0"})
    static final class C09711 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09711(Continuation<? super C09711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.navigate(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$openApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {72}, m = "openApp", n = {}, s = {})
    static final class C09721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09721(Continuation<? super C09721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.openApp(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {60}, m = "peek", n = {}, s = {})
    static final class C09731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09731(Continuation<? super C09731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {51}, m = "prepare", n = {}, s = {})
    static final class C09741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09741(Continuation<? super C09741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$pressCombo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "pressCombo", n = {}, s = {})
    static final class C09751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09751(Continuation<? super C09751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.pressCombo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$pressKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {71}, m = "pressKey", n = {}, s = {})
    static final class C09761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09761(Continuation<? super C09761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.pressKey(0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0}, l = {83, 83, 83}, m = "read", n = {"req"}, s = {"L$0"})
    static final class C09771 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09771(Continuation<? super C09771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.read(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {80}, m = "readPage", n = {}, s = {})
    static final class C09781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09781(Continuation<? super C09781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.readPage(0, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$runScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {97}, m = "runScript", n = {}, s = {})
    static final class C09791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09791(Continuation<? super C09791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.runScript(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {68}, m = "scroll", n = {}, s = {})
    static final class C09801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09801(Continuation<? super C09801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.scroll(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$selectOption$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {100}, m = "selectOption", n = {}, s = {})
    static final class C09811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09811(Continuation<? super C09811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.selectOption(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {59}, m = "snapshot", n = {}, s = {})
    static final class C09821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09821(Continuation<? super C09821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {HandlerStub.EXIT_UNAVAILABLE}, m = "swipe", n = {}, s = {})
    static final class C09831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09831(Continuation<? super C09831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$tabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {86}, m = "tabs", n = {}, s = {})
    static final class C09841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09841(Continuation<? super C09841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tabs(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {62}, m = "tapRef", n = {}, s = {})
    static final class C09851 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09851(Continuation<? super C09851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$tapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {63}, m = "tapXY", n = {}, s = {})
    static final class C09861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09861(Continuation<? super C09861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {66}, m = "typeText", n = {}, s = {})
    static final class C09871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09871(Continuation<? super C09871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.typeText(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$upload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "upload", n = {}, s = {})
    static final class C09881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09881(Continuation<? super C09881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.upload(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0}, l = {107}, m = "waitFor", n = {"kind"}, s = {"L$0"})
    static final class C09891 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09891(Continuation<? super C09891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.waitFor((WaitKind) null, (String) null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.LazyWebPort$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {73}, m = "waitStable", n = {}, s = {})
    static final class C09901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09901(Continuation<? super C09901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.waitStable(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyWebPort(Function1<? super Continuation<? super WebPort>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return WebPort.DefaultImpls.appCopies(this, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitAppFree(String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
        return WebPort.DefaultImpls.awaitAppFree(this, packageName, userId, timeoutMs, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return WebPort.DefaultImpls.bulkCalendarInsert(this, list, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return WebPort.DefaultImpls.checkAppAccess(this, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearAt(int x, int y, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.clearAt(this, x, y, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.gesture(this, list, durationMs, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return WebPort.DefaultImpls.getAfterTask(this);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return WebPort.DefaultImpls.getAppAccess(this);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object nextEvent(String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) {
        return WebPort.DefaultImpls.nextEvent(this, kind, packageName, timeoutMs, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openAppCopy(String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.openAppCopy(this, packageName, userId, cold, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openLink(String action, String uri, String packageName, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.openLink(this, action, uri, packageName, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return WebPort.DefaultImpls.otherProfiles(this, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return WebPort.DefaultImpls.readVisibleText(this, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object setWheel(String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
        return WebPort.DefaultImpls.setWheel(this, ref, snapshotId, value, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object shareText(String packageName, String text, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.shareText(this, packageName, text, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemAction(SystemAction action, Continuation<? super SystemActionResult> continuation) {
        return WebPort.DefaultImpls.systemAction(this, action, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemCommand(String command, Continuation<? super SystemCommandResult> continuation) {
        return WebPort.DefaultImpls.systemCommand(this, command, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeAt(int x, int y, String text, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.typeAt(this, x, y, text, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitFor(String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
        return WebPort.DefaultImpls.waitFor(this, condition, value, timeoutMs, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object watchEvents(String kind, String packageName, long durationMs, int maxEvents, Continuation<? super List<ScreenEvent>> continuation) {
        return WebPort.DefaultImpls.watchEvents(this, kind, packageName, durationMs, maxEvents, continuation);
    }

    public final boolean getCreated() {
        return this.port != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object built(Continuation<? super WebPort> continuation) throws Throwable {
        C09571 c09571;
        LazyWebPort lazyWebPort;
        LazyWebPort lazyWebPort2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        WebPort webPort;
        Object objInvoke;
        LazyWebPort lazyWebPort3;
        int $i$f$withLock;
        if (continuation instanceof C09571) {
            c09571 = (C09571) continuation;
            if ((c09571.label & Integer.MIN_VALUE) != 0) {
                c09571.label -= Integer.MIN_VALUE;
            } else {
                c09571 = new C09571(continuation);
            }
        } else {
            c09571 = new C09571(continuation);
        }
        Object $result = c09571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c09571.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv2 = this.lock;
                    c09571.L$0 = this;
                    c09571.L$1 = $this$withLock_u24default$iv2;
                    c09571.label = 1;
                    if ($this$withLock_u24default$iv2.lock(null, c09571) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyWebPort = this;
                    lazyWebPort2 = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    owner$iv = null;
                    try {
                        webPort = lazyWebPort.port;
                        if (webPort == null) {
                            try {
                                Function1<Continuation<? super WebPort>, Object> function1 = lazyWebPort.create;
                                c09571.L$0 = lazyWebPort;
                                c09571.L$1 = $this$withLock_u24default$iv;
                                c09571.label = 2;
                                objInvoke = function1.invoke(c09571);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                $i$f$withLock = 0;
                                WebPort it = (WebPort) objInvoke;
                                lazyWebPort.port = it;
                                webPort = (WebPort) objInvoke;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                WebTabCrashed $this$built_u24lambda_u242_u24lambda_u241 = new WebTabCrashed("browser");
                                $this$built_u24lambda_u242_u24lambda_u241.initCause(e);
                                throw $this$built_u24lambda_u242_u24lambda_u241;
                            }
                        }
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return webPort;
                    } catch (Throwable th) {
                        th = th;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw th;
                    }
                case 1:
                    lazyWebPort2 = null;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c09571.L$1;
                    lazyWebPort = (LazyWebPort) c09571.L$0;
                    ResultKt.throwOnFailure($result);
                    webPort = lazyWebPort.port;
                    if (webPort == null) {
                        Function1<Continuation<? super WebPort>, Object> function2 = lazyWebPort.create;
                        c09571.L$0 = lazyWebPort;
                        c09571.L$1 = $this$withLock_u24default$iv;
                        c09571.label = 2;
                        objInvoke = function2.invoke(c09571);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lazyWebPort3 = lazyWebPort2;
                        $i$f$withLock = 0;
                        WebPort it2 = (WebPort) objInvoke;
                        lazyWebPort.port = it2;
                        webPort = (WebPort) objInvoke;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return webPort;
                case 2:
                    lazyWebPort3 = null;
                    $i$f$withLock = 0;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c09571.L$1;
                    lazyWebPort = (LazyWebPort) c09571.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objInvoke = $result;
                        WebPort it3 = (WebPort) objInvoke;
                        lazyWebPort.port = it3;
                        webPort = (WebPort) objInvoke;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return webPort;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        WebTabCrashed $this$built_u24lambda_u242_u24lambda_u242 = new WebTabCrashed("browser");
                        $this$built_u24lambda_u242_u24lambda_u242.initCause(e);
                        throw $this$built_u24lambda_u242_u24lambda_u242;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object navigate(String url, boolean newTab, Continuation<? super NavResult> continuation) throws Throwable {
        C09711 c09711;
        Object objBuilt;
        String str;
        boolean newTab2;
        if (continuation instanceof C09711) {
            c09711 = (C09711) continuation;
            if ((c09711.label & Integer.MIN_VALUE) != 0) {
                c09711.label -= Integer.MIN_VALUE;
            } else {
                c09711 = new C09711(continuation);
            }
        } else {
            c09711 = new C09711(continuation);
        }
        Object $result = c09711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09711.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c09711.L$0 = url;
                c09711.Z$0 = newTab;
                c09711.label = 1;
                objBuilt = built(c09711);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = url;
                newTab2 = newTab;
                break;
            case 1:
                newTab2 = c09711.Z$0;
                str = (String) c09711.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        WebPort webPort = (WebPort) objBuilt;
        boolean z = newTab2;
        c09711.L$0 = null;
        c09711.label = 2;
        Object objNavigate = webPort.navigate(str, z, c09711);
        return objNavigate == coroutine_suspended ? coroutine_suspended : objNavigate;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(Continuation<? super Boolean> continuation) {
        C09741 c09741;
        if (continuation instanceof C09741) {
            c09741 = (C09741) continuation;
            if ((c09741.label & Integer.MIN_VALUE) != 0) {
                c09741.label -= Integer.MIN_VALUE;
            } else {
                c09741 = new C09741(continuation);
            }
        } else {
            c09741 = new C09741(continuation);
        }
        Object $result = c09741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        try {
            switch (c09741.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c09741.label = 1;
                    if (built(c09741) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (WebTabCrashed e) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C09821 c09821;
        Object objSnapshot;
        ScreenSnapshot screenSnapshot;
        if (continuation instanceof C09821) {
            c09821 = (C09821) continuation;
            if ((c09821.label & Integer.MIN_VALUE) != 0) {
                c09821.label -= Integer.MIN_VALUE;
            } else {
                c09821 = new C09821(continuation);
            }
        } else {
            c09821 = new C09821(continuation);
        }
        Object $result = c09821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09821.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09821.label = 1;
                    objSnapshot = webPort.snapshot(c09821);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objSnapshot;
                    if (screenSnapshot != null) {
                        return screenSnapshot;
                    }
                }
                return EMPTY;
            case 1:
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                screenSnapshot = (ScreenSnapshot) objSnapshot;
                if (screenSnapshot != null) {
                    return screenSnapshot;
                }
                return EMPTY;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C09731 c09731;
        Object objPeek;
        ScreenSnapshot screenSnapshot;
        if (continuation instanceof C09731) {
            c09731 = (C09731) continuation;
            if ((c09731.label & Integer.MIN_VALUE) != 0) {
                c09731.label -= Integer.MIN_VALUE;
            } else {
                c09731 = new C09731(continuation);
            }
        } else {
            c09731 = new C09731(continuation);
        }
        Object $result = c09731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09731.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09731.label = 1;
                    objPeek = webPort.peek(c09731);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objPeek;
                    if (screenSnapshot != null) {
                        return screenSnapshot;
                    }
                }
                return EMPTY;
            case 1:
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                screenSnapshot = (ScreenSnapshot) objPeek;
                if (screenSnapshot != null) {
                    return screenSnapshot;
                }
                return EMPTY;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.screenshotPng(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C09851 c09851;
        Object objTapRef;
        ActionResult actionResult;
        if (continuation instanceof C09851) {
            c09851 = (C09851) continuation;
            if ((c09851.label & Integer.MIN_VALUE) != 0) {
                c09851.label -= Integer.MIN_VALUE;
            } else {
                c09851 = new C09851(continuation);
            }
        } else {
            c09851 = new C09851(continuation);
        }
        Object $result = c09851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09851.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09851.label = 1;
                    objTapRef = webPort.tapRef(ref, snapshotId, c09851);
                    if (objTapRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTapRef;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objTapRef = $result;
                actionResult = (ActionResult) objTapRef;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        C09861 c09861;
        Object objTapXY;
        ActionResult actionResult;
        if (continuation instanceof C09861) {
            c09861 = (C09861) continuation;
            if ((c09861.label & Integer.MIN_VALUE) != 0) {
                c09861.label -= Integer.MIN_VALUE;
            } else {
                c09861 = new C09861(continuation);
            }
        } else {
            c09861 = new C09861(continuation);
        }
        Object $result = c09861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09861.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09861.label = 1;
                    objTapXY = webPort.tapXY(x, y, c09861);
                    if (objTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTapXY;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objTapXY = $result;
                actionResult = (ActionResult) objTapXY;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C09611 c09611;
        Object objDoubleTapRef;
        ActionResult actionResult;
        if (continuation instanceof C09611) {
            c09611 = (C09611) continuation;
            if ((c09611.label & Integer.MIN_VALUE) != 0) {
                c09611.label -= Integer.MIN_VALUE;
            } else {
                c09611 = new C09611(continuation);
            }
        } else {
            c09611 = new C09611(continuation);
        }
        Object $result = c09611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09611.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09611.label = 1;
                    objDoubleTapRef = webPort.doubleTapRef(ref, snapshotId, c09611);
                    if (objDoubleTapRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objDoubleTapRef;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objDoubleTapRef = $result;
                actionResult = (ActionResult) objDoubleTapRef;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        C09621 c09621;
        Object objDoubleTapXY;
        ActionResult actionResult;
        if (continuation instanceof C09621) {
            c09621 = (C09621) continuation;
            if ((c09621.label & Integer.MIN_VALUE) != 0) {
                c09621.label -= Integer.MIN_VALUE;
            } else {
                c09621 = new C09621(continuation);
            }
        } else {
            c09621 = new C09621(continuation);
        }
        Object $result = c09621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09621.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09621.label = 1;
                    objDoubleTapXY = webPort.doubleTapXY(x, y, c09621);
                    if (objDoubleTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objDoubleTapXY;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objDoubleTapXY = $result;
                actionResult = (ActionResult) objDoubleTapXY;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeText(String ref, String snapshotId, String text, Continuation<? super ActionResult> continuation) {
        C09871 c09871;
        Object objTypeText;
        ActionResult actionResult;
        if (continuation instanceof C09871) {
            c09871 = (C09871) continuation;
            if ((c09871.label & Integer.MIN_VALUE) != 0) {
                c09871.label -= Integer.MIN_VALUE;
            } else {
                c09871 = new C09871(continuation);
            }
        } else {
            c09871 = new C09871(continuation);
        }
        Object $result = c09871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09871.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09871.label = 1;
                    objTypeText = webPort.typeText(ref, snapshotId, text, c09871);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTypeText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objTypeText = $result;
                actionResult = (ActionResult) objTypeText;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearText(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C09591 c09591;
        Object objClearText;
        ActionResult actionResult;
        if (continuation instanceof C09591) {
            c09591 = (C09591) continuation;
            if ((c09591.label & Integer.MIN_VALUE) != 0) {
                c09591.label -= Integer.MIN_VALUE;
            } else {
                c09591 = new C09591(continuation);
            }
        } else {
            c09591 = new C09591(continuation);
        }
        Object $result = c09591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09591.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09591.label = 1;
                    objClearText = webPort.clearText(ref, snapshotId, c09591);
                    if (objClearText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objClearText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objClearText = $result;
                actionResult = (ActionResult) objClearText;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean down, Continuation<? super ActionResult> continuation) {
        C09801 c09801;
        Object objScroll;
        ActionResult actionResult;
        if (continuation instanceof C09801) {
            c09801 = (C09801) continuation;
            if ((c09801.label & Integer.MIN_VALUE) != 0) {
                c09801.label -= Integer.MIN_VALUE;
            } else {
                c09801 = new C09801(continuation);
            }
        } else {
            c09801 = new C09801(continuation);
        }
        Object $result = c09801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09801.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    boolean down2 = down;
                    c09801.label = 1;
                    objScroll = webPort.scroll(str, str2, down2, c09801);
                    if (objScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objScroll;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objScroll = $result;
                actionResult = (ActionResult) objScroll;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object swipe(int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ActionResult> continuation) {
        C09831 c09831;
        Object objSwipe;
        ActionResult actionResult;
        if (continuation instanceof C09831) {
            c09831 = (C09831) continuation;
            if ((c09831.label & Integer.MIN_VALUE) != 0) {
                c09831.label -= Integer.MIN_VALUE;
            } else {
                c09831 = new C09831(continuation);
            }
        } else {
            c09831 = new C09831(continuation);
        }
        Object $result = c09831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09831.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09831.label = 1;
                    objSwipe = webPort.swipe(x1, y1, x2, y2, durationMs, c09831);
                    if (objSwipe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objSwipe;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objSwipe = $result;
                actionResult = (ActionResult) objSwipe;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        C09561 c09561;
        Object objBack;
        ActionResult actionResult;
        if (continuation instanceof C09561) {
            c09561 = (C09561) continuation;
            if ((c09561.label & Integer.MIN_VALUE) != 0) {
                c09561.label -= Integer.MIN_VALUE;
            } else {
                c09561 = new C09561(continuation);
            }
        } else {
            c09561 = new C09561(continuation);
        }
        Object $result = c09561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09561.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09561.label = 1;
                    objBack = webPort.back(c09561);
                    if (objBack == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objBack;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objBack = $result;
                actionResult = (ActionResult) objBack;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object pressKey(int keyCode, Continuation<? super ActionResult> continuation) {
        C09761 c09761;
        Object objPressKey;
        ActionResult actionResult;
        if (continuation instanceof C09761) {
            c09761 = (C09761) continuation;
            if ((c09761.label & Integer.MIN_VALUE) != 0) {
                c09761.label -= Integer.MIN_VALUE;
            } else {
                c09761 = new C09761(continuation);
            }
        } else {
            c09761 = new C09761(continuation);
        }
        Object $result = c09761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09761.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09761.label = 1;
                    objPressKey = webPort.pressKey(keyCode, c09761);
                    if (objPressKey == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objPressKey;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objPressKey = $result;
                actionResult = (ActionResult) objPressKey;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object openApp(String str, boolean cold, Continuation<? super ActionResult> continuation) {
        C09721 c09721;
        Object objOpenApp;
        ActionResult actionResult;
        if (continuation instanceof C09721) {
            c09721 = (C09721) continuation;
            if ((c09721.label & Integer.MIN_VALUE) != 0) {
                c09721.label -= Integer.MIN_VALUE;
            } else {
                c09721 = new C09721(continuation);
            }
        } else {
            c09721 = new C09721(continuation);
        }
        Object $result = c09721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09721.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    boolean cold2 = cold;
                    c09721.label = 1;
                    objOpenApp = webPort.openApp(str, cold2, c09721);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenApp;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objOpenApp = $result;
                actionResult = (ActionResult) objOpenApp;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitStable(long timeoutMs, Continuation<? super Boolean> continuation) {
        C09901 c09901;
        boolean zBooleanValue;
        Object objWaitStable;
        if (continuation instanceof C09901) {
            c09901 = (C09901) continuation;
            if ((c09901.label & Integer.MIN_VALUE) != 0) {
                c09901.label -= Integer.MIN_VALUE;
            } else {
                c09901 = new C09901(continuation);
            }
        } else {
            c09901 = new C09901(continuation);
        }
        Object $result = c09901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09901.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                zBooleanValue = true;
                if (webPort != null) {
                    c09901.label = 1;
                    objWaitStable = webPort.waitStable(timeoutMs, c09901);
                    if (objWaitStable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objWaitStable = $result;
                zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitChange(long timeoutMs, Continuation<? super Boolean> continuation) {
        C09551 c09551;
        Object objAwaitChange;
        if (continuation instanceof C09551) {
            c09551 = (C09551) continuation;
            if ((c09551.label & Integer.MIN_VALUE) != 0) {
                c09551.label -= Integer.MIN_VALUE;
            } else {
                c09551 = new C09551(continuation);
            }
        } else {
            c09551 = new C09551(continuation);
        }
        Object $result = c09551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09551.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort == null) {
                    c09551.label = 2;
                    Object objAwaitChange2 = WebPort.DefaultImpls.awaitChange(this, timeoutMs, c09551);
                    return objAwaitChange2 == coroutine_suspended ? coroutine_suspended : objAwaitChange2;
                }
                c09551.label = 1;
                objAwaitChange = webPort.awaitChange(timeoutMs, c09551);
                if (objAwaitChange == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwaitChange = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((Boolean) objAwaitChange).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        C09701 c09701;
        List list;
        Object objListApps;
        if (continuation instanceof C09701) {
            c09701 = (C09701) continuation;
            if ((c09701.label & Integer.MIN_VALUE) != 0) {
                c09701.label -= Integer.MIN_VALUE;
            } else {
                c09701 = new C09701(continuation);
            }
        } else {
            c09701 = new C09701(continuation);
        }
        Object $result = c09701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09701.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09701.label = 1;
                    objListApps = webPort.listApps(c09701);
                    if (objListApps == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objListApps;
                } else {
                    list = null;
                }
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            case 1:
                ResultKt.throwOnFailure($result);
                objListApps = $result;
                list = (List) objListApps;
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.checkScreen(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        C09691 c09691;
        boolean zBooleanValue;
        Object objIsProtected;
        if (continuation instanceof C09691) {
            c09691 = (C09691) continuation;
            if ((c09691.label & Integer.MIN_VALUE) != 0) {
                c09691.label -= Integer.MIN_VALUE;
            } else {
                c09691 = new C09691(continuation);
            }
        } else {
            c09691 = new C09691(continuation);
        }
        Object $result = c09691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09691.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09691.label = 1;
                    objIsProtected = webPort.isProtected(c09691);
                    if (objIsProtected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIsProtected).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objIsProtected = $result;
                zBooleanValue = ((Boolean) objIsProtected).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.frameGrid(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object readPage(int i, int i2, boolean scrollLazy, Continuation<? super PageText> continuation) {
        C09781 c09781;
        Object page;
        PageText pageText;
        if (continuation instanceof C09781) {
            c09781 = (C09781) continuation;
            if ((c09781.label & Integer.MIN_VALUE) != 0) {
                c09781.label -= Integer.MIN_VALUE;
            } else {
                c09781 = new C09781(continuation);
            }
        } else {
            c09781 = new C09781(continuation);
        }
        Object $result = c09781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09781.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    boolean scrollLazy2 = scrollLazy;
                    c09781.label = 1;
                    page = webPort.readPage(i, i2, scrollLazy2, c09781);
                    if (page == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pageText = (PageText) page;
                    if (pageText != null) {
                        return pageText;
                    }
                }
                return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
            case 1:
                ResultKt.throwOnFailure($result);
                page = $result;
                pageText = (PageText) page;
                if (pageText != null) {
                    return pageText;
                }
                return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object read(PageRead pageRead, Continuation<? super PageText> continuation) throws Throwable {
        C09771 c09771;
        PageRead req;
        Object obj;
        Object objBuilt;
        Object obj2;
        PageText pageText;
        if (continuation instanceof C09771) {
            c09771 = (C09771) continuation;
            if ((c09771.label & Integer.MIN_VALUE) != 0) {
                c09771.label -= Integer.MIN_VALUE;
            } else {
                c09771 = new C09771(continuation);
            }
        } else {
            c09771 = new C09771(continuation);
        }
        Object $result = c09771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09771.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                req = pageRead;
                if (req.getUrl() == null) {
                    WebPort webPort = this.port;
                    if (webPort != null) {
                        c09771.label = 3;
                        obj = webPort.read(req, c09771);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pageText = (PageText) obj;
                        if (pageText != null) {
                            return pageText;
                        }
                    }
                    return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                }
                c09771.L$0 = req;
                c09771.label = 1;
                objBuilt = built(c09771);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c09771.L$0 = null;
                c09771.label = 2;
                obj2 = ((WebPort) objBuilt).read(req, c09771);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj2;
            case 1:
                PageRead req2 = (PageRead) c09771.L$0;
                ResultKt.throwOnFailure($result);
                req = req2;
                objBuilt = $result;
                c09771.L$0 = null;
                c09771.label = 2;
                obj2 = ((WebPort) objBuilt).read(req, c09771);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj2;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                ResultKt.throwOnFailure($result);
                obj = $result;
                pageText = (PageText) obj;
                if (pageText != null) {
                    return pageText;
                }
                return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object evaluate(String script, long timeoutMs, JsonObject args, Continuation<? super EvalJs> continuation) {
        C09651 c09651;
        Object objEvaluate;
        EvalJs evalJs;
        if (continuation instanceof C09651) {
            c09651 = (C09651) continuation;
            if ((c09651.label & Integer.MIN_VALUE) != 0) {
                c09651.label -= Integer.MIN_VALUE;
            } else {
                c09651 = new C09651(continuation);
            }
        } else {
            c09651 = new C09651(continuation);
        }
        Object $result = c09651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09651.label = 1;
                    objEvaluate = webPort.evaluate(script, timeoutMs, args, c09651);
                    if (objEvaluate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    evalJs = (EvalJs) objEvaluate;
                    if (evalJs != null) {
                        return evalJs;
                    }
                }
                return new EvalJs.Failed("no_tab_open", "No web page is open.");
            case 1:
                ResultKt.throwOnFailure($result);
                objEvaluate = $result;
                evalJs = (EvalJs) objEvaluate;
                if (evalJs != null) {
                    return evalJs;
                }
                return new EvalJs.Failed("no_tab_open", "No web page is open.");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object tabs(Continuation<? super List<TabInfo>> continuation) {
        C09841 c09841;
        List list;
        Object objTabs;
        if (continuation instanceof C09841) {
            c09841 = (C09841) continuation;
            if ((c09841.label & Integer.MIN_VALUE) != 0) {
                c09841.label -= Integer.MIN_VALUE;
            } else {
                c09841 = new C09841(continuation);
            }
        } else {
            c09841 = new C09841(continuation);
        }
        Object $result = c09841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09841.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09841.label = 1;
                    objTabs = webPort.tabs(c09841);
                    if (objTabs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objTabs;
                } else {
                    list = null;
                }
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            case 1:
                ResultKt.throwOnFailure($result);
                objTabs = $result;
                list = (List) objTabs;
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.cap.web.WebPort
    public Object switchTab(String tabId, Continuation<? super TabInfo> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.switchTab(tabId, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object closeTab(String tabId, Continuation<? super Boolean> continuation) {
        C09601 c09601;
        boolean zBooleanValue;
        Object objCloseTab;
        if (continuation instanceof C09601) {
            c09601 = (C09601) continuation;
            if ((c09601.label & Integer.MIN_VALUE) != 0) {
                c09601.label -= Integer.MIN_VALUE;
            } else {
                c09601 = new C09601(continuation);
            }
        } else {
            c09601 = new C09601(continuation);
        }
        Object $result = c09601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09601.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09601.label = 1;
                    objCloseTab = webPort.closeTab(tabId, c09601);
                    if (objCloseTab == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objCloseTab).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objCloseTab = $result;
                zBooleanValue = ((Boolean) objCloseTab).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object downloads(Continuation<? super List<DownloadInfo>> continuation) {
        C09631 c09631;
        Object objDownloads;
        List list;
        if (continuation instanceof C09631) {
            c09631 = (C09631) continuation;
            if ((c09631.label & Integer.MIN_VALUE) != 0) {
                c09631.label -= Integer.MIN_VALUE;
            } else {
                c09631 = new C09631(continuation);
            }
        } else {
            c09631 = new C09631(continuation);
        }
        Object $result = c09631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09631.label = 1;
                    objDownloads = webPort.downloads(c09631);
                    if (objDownloads == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objDownloads;
                    if (list != null) {
                        return list;
                    }
                }
                throw new UnsupportedOperationException(WebScreen.DOWNLOADS_UNAVAILABLE);
            case 1:
                ResultKt.throwOnFailure($result);
                objDownloads = $result;
                list = (List) objDownloads;
                if (list != null) {
                    return list;
                }
                throw new UnsupportedOperationException(WebScreen.DOWNLOADS_UNAVAILABLE);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object upload(String ref, String snapshotId, List<String> list, Continuation<? super ActionResult> continuation) {
        C09881 c09881;
        Object objUpload;
        ActionResult actionResult;
        if (continuation instanceof C09881) {
            c09881 = (C09881) continuation;
            if ((c09881.label & Integer.MIN_VALUE) != 0) {
                c09881.label -= Integer.MIN_VALUE;
            } else {
                c09881 = new C09881(continuation);
            }
        } else {
            c09881 = new C09881(continuation);
        }
        Object $result = c09881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09881.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09881.label = 1;
                    objUpload = webPort.upload(ref, snapshotId, list, c09881);
                    if (objUpload == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objUpload;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objUpload = $result;
                actionResult = (ActionResult) objUpload;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object historyBack(Continuation<? super ActionResult> continuation) {
        C09661 c09661;
        Object objHistoryBack;
        ActionResult actionResult;
        if (continuation instanceof C09661) {
            c09661 = (C09661) continuation;
            if ((c09661.label & Integer.MIN_VALUE) != 0) {
                c09661.label -= Integer.MIN_VALUE;
            } else {
                c09661 = new C09661(continuation);
            }
        } else {
            c09661 = new C09661(continuation);
        }
        Object $result = c09661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09661.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09661.label = 1;
                    objHistoryBack = webPort.historyBack(c09661);
                    if (objHistoryBack == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objHistoryBack;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objHistoryBack = $result;
                actionResult = (ActionResult) objHistoryBack;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.cap.web.WebPort
    public Object setSiteMode(boolean mobile, Continuation<? super SiteModeResult> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.setSiteMode(mobile, continuation);
        }
        return null;
    }

    @Override // com.mibot.core.cap.web.WebPort
    public Object siteMode(Continuation<? super String> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.siteMode(continuation);
        }
        return null;
    }

    @Override // com.mibot.core.cap.web.WebPort
    public Object keepOpen(boolean keep, String reason, Continuation<? super KeepOpenResult> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.keepOpen(keep, reason, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object idleScroll(double fraction, Continuation<? super Boolean> continuation) {
        C09681 c09681;
        boolean zBooleanValue;
        Object objIdleScroll;
        if (continuation instanceof C09681) {
            c09681 = (C09681) continuation;
            if ((c09681.label & Integer.MIN_VALUE) != 0) {
                c09681.label -= Integer.MIN_VALUE;
            } else {
                c09681 = new C09681(continuation);
            }
        } else {
            c09681 = new C09681(continuation);
        }
        Object $result = c09681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09681.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09681.label = 1;
                    objIdleScroll = webPort.idleScroll(fraction, c09681);
                    if (objIdleScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIdleScroll).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objIdleScroll = $result;
                zBooleanValue = ((Boolean) objIdleScroll).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object runScript(String code, long timeoutMs, ScriptBridge bridge, Continuation<? super ScriptRun> continuation) {
        C09791 c09791;
        Object objRunScript;
        ScriptRun scriptRun;
        if (continuation instanceof C09791) {
            c09791 = (C09791) continuation;
            if ((c09791.label & Integer.MIN_VALUE) != 0) {
                c09791.label -= Integer.MIN_VALUE;
            } else {
                c09791 = new C09791(continuation);
            }
        } else {
            c09791 = new C09791(continuation);
        }
        Object $result = c09791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09791.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09791.label = 1;
                    objRunScript = webPort.runScript(code, timeoutMs, bridge, c09791);
                    if (objRunScript == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scriptRun = (ScriptRun) objRunScript;
                    if (scriptRun != null) {
                        return scriptRun;
                    }
                }
                return new ScriptRun.Failed("no_tab_open", "No web page is open.", null, 4, null);
            case 1:
                ResultKt.throwOnFailure($result);
                objRunScript = $result;
                scriptRun = (ScriptRun) objRunScript;
                if (scriptRun != null) {
                    return scriptRun;
                }
                return new ScriptRun.Failed("no_tab_open", "No web page is open.", null, 4, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object hover(WebPoint at, Continuation<? super ActionResult> continuation) {
        C09671 c09671;
        Object objHover;
        ActionResult actionResult;
        if (continuation instanceof C09671) {
            c09671 = (C09671) continuation;
            if ((c09671.label & Integer.MIN_VALUE) != 0) {
                c09671.label -= Integer.MIN_VALUE;
            } else {
                c09671 = new C09671(continuation);
            }
        } else {
            c09671 = new C09671(continuation);
        }
        Object $result = c09671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09671.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09671.label = 1;
                    objHover = webPort.hover(at, c09671);
                    if (objHover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objHover;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objHover = $result;
                actionResult = (ActionResult) objHover;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object drag(WebPoint from, WebPoint to, int steps, Continuation<? super ActionResult> continuation) {
        C09641 c09641;
        Object objDrag;
        ActionResult actionResult;
        if (continuation instanceof C09641) {
            c09641 = (C09641) continuation;
            if ((c09641.label & Integer.MIN_VALUE) != 0) {
                c09641.label -= Integer.MIN_VALUE;
            } else {
                c09641 = new C09641(continuation);
            }
        } else {
            c09641 = new C09641(continuation);
        }
        Object $result = c09641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09641.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09641.label = 1;
                    objDrag = webPort.drag(from, to, steps, c09641);
                    if (objDrag == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objDrag;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objDrag = $result;
                actionResult = (ActionResult) objDrag;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object selectOption(String ref, String snapshotId, String option, Continuation<? super ActionResult> continuation) {
        C09811 c09811;
        Object objSelectOption;
        ActionResult actionResult;
        if (continuation instanceof C09811) {
            c09811 = (C09811) continuation;
            if ((c09811.label & Integer.MIN_VALUE) != 0) {
                c09811.label -= Integer.MIN_VALUE;
            } else {
                c09811 = new C09811(continuation);
            }
        } else {
            c09811 = new C09811(continuation);
        }
        Object $result = c09811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09811.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09811.label = 1;
                    objSelectOption = webPort.selectOption(ref, snapshotId, option, c09811);
                    if (objSelectOption == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objSelectOption;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objSelectOption = $result;
                actionResult = (ActionResult) objSelectOption;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object pressCombo(KeyCombo combo, Continuation<? super ActionResult> continuation) {
        C09751 c09751;
        Object objPressCombo;
        ActionResult actionResult;
        if (continuation instanceof C09751) {
            c09751 = (C09751) continuation;
            if ((c09751.label & Integer.MIN_VALUE) != 0) {
                c09751.label -= Integer.MIN_VALUE;
            } else {
                c09751 = new C09751(continuation);
            }
        } else {
            c09751 = new C09751(continuation);
        }
        Object $result = c09751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09751.label = 1;
                    objPressCombo = webPort.pressCombo(combo, c09751);
                    if (objPressCombo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objPressCombo;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objPressCombo = $result;
                actionResult = (ActionResult) objPressCombo;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object answerDialog(boolean accept, String text, Continuation<? super ActionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objAnswerDialog;
        ActionResult actionResult;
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
                WebPort webPort = this.port;
                if (webPort != null) {
                    boolean accept2 = accept;
                    anonymousClass1.label = 1;
                    objAnswerDialog = webPort.answerDialog(accept2, text, anonymousClass1);
                    if (objAnswerDialog == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objAnswerDialog;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_TAB;
            case 1:
                ResultKt.throwOnFailure($result);
                objAnswerDialog = $result;
                actionResult = (ActionResult) objAnswerDialog;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_TAB;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object captures(String str, String str2, boolean sinceLastAction, Continuation<? super List<CapturedResponse>> continuation) {
        C09581 c09581;
        List list;
        Object objCaptures;
        if (continuation instanceof C09581) {
            c09581 = (C09581) continuation;
            if ((c09581.label & Integer.MIN_VALUE) != 0) {
                c09581.label -= Integer.MIN_VALUE;
            } else {
                c09581 = new C09581(continuation);
            }
        } else {
            c09581 = new C09581(continuation);
        }
        Object $result = c09581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09581.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    boolean sinceLastAction2 = sinceLastAction;
                    c09581.label = 1;
                    objCaptures = webPort.captures(str, str2, sinceLastAction2, c09581);
                    if (objCaptures == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objCaptures;
                } else {
                    list = null;
                }
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            case 1:
                ResultKt.throwOnFailure($result);
                objCaptures = $result;
                list = (List) objCaptures;
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.cap.web.WebPort
    public Object capture(String id, Continuation<? super CapturedResponse> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.capture(id, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[PHI: r11
      0x0051: PHI (r11v1 'kind' com.mibot.core.cap.web.WaitKind) = (r11v0 'kind' com.mibot.core.cap.web.WaitKind), (r11v3 'kind' com.mibot.core.cap.web.WaitKind) binds: [B:14:0x003e, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.web.WebPort
    public Object waitFor(WaitKind kind, String value, long timeoutMs, Continuation<? super WaitOutcome> continuation) {
        C09891 c09891;
        Object objWaitFor;
        WaitOutcome waitOutcome;
        if (continuation instanceof C09891) {
            c09891 = (C09891) continuation;
            if ((c09891.label & Integer.MIN_VALUE) != 0) {
                c09891.label -= Integer.MIN_VALUE;
            } else {
                c09891 = new C09891(continuation);
            }
        } else {
            c09891 = new C09891(continuation);
        }
        Object $result = c09891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                WebPort webPort = this.port;
                if (webPort != null) {
                    c09891.L$0 = kind;
                    c09891.label = 1;
                    objWaitFor = webPort.waitFor(kind, value, timeoutMs, c09891);
                    if (objWaitFor == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    waitOutcome = (WaitOutcome) objWaitFor;
                    if (waitOutcome == null) {
                        waitOutcome = new WaitOutcome(kind == WaitKind.TEXT_ABSENT, 0L, null);
                    }
                } else {
                    waitOutcome = new WaitOutcome(kind == WaitKind.TEXT_ABSENT, 0L, null);
                }
                return waitOutcome;
            case 1:
                kind = (WaitKind) c09891.L$0;
                ResultKt.throwOnFailure($result);
                objWaitFor = $result;
                waitOutcome = (WaitOutcome) objWaitFor;
                if (waitOutcome == null) {
                    waitOutcome = new WaitOutcome(kind == WaitKind.TEXT_ABSENT, 0L, null);
                }
                return waitOutcome;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/web/LazyWebPort$Companion;", "", "<init>", "()V", "UNAVAILABLE", "", "NO_TAB_CODE", "NO_TAB", "Lcom/mibot/core/uistate/ActionResult$Failed;", "getNO_TAB", "()Lcom/mibot/core/uistate/ActionResult$Failed;", "EMPTY", "Lcom/mibot/core/uistate/ScreenSnapshot;", "getEMPTY", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ActionResult.Failed getNO_TAB() {
            return LazyWebPort.NO_TAB;
        }

        public final ScreenSnapshot getEMPTY() {
            return LazyWebPort.EMPTY;
        }
    }
}
