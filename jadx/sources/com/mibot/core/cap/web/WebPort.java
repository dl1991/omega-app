package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.KeyCombo;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.uistate.SystemCommandResult;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WheelOutcome;
import com.mibot.core.visual.FrameGrid;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J*\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH¦@¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\"J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001dH¦@¢\u0006\u0002\u0010\u001fJ,\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH¦@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020'H¦@¢\u0006\u0002\u0010\u001fJ\u0018\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u00100J \u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u00105J\u0010\u00106\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u001fJ&\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010:\u001a\u00020;H\u0096@¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020?H\u0096@¢\u0006\u0002\u0010@J&\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020?2\u0006\u0010D\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010EJ&\u0010F\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010HJ \u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u00105J\u0016\u0010L\u001a\u00020'2\u0006\u0010M\u001a\u00020NH\u0096@¢\u0006\u0002\u0010OJ0\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\u001d2\b\u0010R\u001a\u0004\u0018\u00010\u00052\b\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010UJ\u0018\u0010V\u001a\u0004\u0018\u00010Q2\u0006\u0010W\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\"J(\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010]¨\u0006^"}, d2 = {"Lcom/mibot/core/cap/web/WebPort;", "Lcom/mibot/core/uistate/ScreenPort;", "navigate", "Lcom/mibot/core/cap/web/NavResult;", ImagesContract.URL, "", "newTab", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPage", "Lcom/mibot/core/cap/web/PageText;", "maxChars", "", "offset", "scrollLazy", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "req", "Lcom/mibot/core/cap/web/PageRead;", "(Lcom/mibot/core/cap/web/PageRead;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "Lcom/mibot/core/cap/web/EvalJs;", "script", "timeoutMs", "", "args", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tabs", "", "Lcom/mibot/core/cap/web/TabInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "switchTab", "tabId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeTab", "downloads", "Lcom/mibot/core/cap/web/DownloadInfo;", "upload", "Lcom/mibot/core/uistate/ActionResult;", "ref", "snapshotId", "paths", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "historyBack", "setSiteMode", "Lcom/mibot/core/cap/web/SiteModeResult;", "mobile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keepOpen", "Lcom/mibot/core/cap/web/KeepOpenResult;", "keep", HelperHandoff.KEY_REASON, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteMode", "runScript", "Lcom/mibot/core/cap/web/ScriptRun;", "code", "bridge", "Lcom/mibot/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/mibot/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hover", MainScreenWatch.KEY_AT, "Lcom/mibot/core/cap/web/WebPoint;", "(Lcom/mibot/core/cap/web/WebPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", MainScreenWatch.KEY_FROM, "to", "steps", "(Lcom/mibot/core/cap/web/WebPoint;Lcom/mibot/core/cap/web/WebPoint;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectOption", "option", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerDialog", "accept", "text", "pressCombo", "combo", "Lcom/mibot/core/uistate/KeyCombo;", "(Lcom/mibot/core/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captures", "Lcom/mibot/core/cap/web/CapturedResponse;", "urlContains", "method", "sinceLastAction", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capture", "id", "waitFor", "Lcom/mibot/core/cap/web/WaitOutcome;", "kind", "Lcom/mibot/core/cap/web/WaitKind;", "value", "(Lcom/mibot/core/cap/web/WaitKind;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebPort extends ScreenPort {
    Object answerDialog(boolean z, String str, Continuation<? super ActionResult> continuation);

    Object capture(String str, Continuation<? super CapturedResponse> continuation);

    Object captures(String str, String str2, boolean z, Continuation<? super List<CapturedResponse>> continuation);

    Object closeTab(String str, Continuation<? super Boolean> continuation);

    Object downloads(Continuation<? super List<DownloadInfo>> continuation);

    Object drag(WebPoint webPoint, WebPoint webPoint2, int i, Continuation<? super ActionResult> continuation);

    Object evaluate(String str, long j, JsonObject jsonObject, Continuation<? super EvalJs> continuation);

    Object historyBack(Continuation<? super ActionResult> continuation);

    Object hover(WebPoint webPoint, Continuation<? super ActionResult> continuation);

    Object keepOpen(boolean z, String str, Continuation<? super KeepOpenResult> continuation);

    Object navigate(String str, boolean z, Continuation<? super NavResult> continuation);

    Object pressCombo(KeyCombo keyCombo, Continuation<? super ActionResult> continuation);

    Object read(PageRead pageRead, Continuation<? super PageText> continuation);

    Object readPage(int i, int i2, boolean z, Continuation<? super PageText> continuation);

    Object runScript(String str, long j, ScriptBridge scriptBridge, Continuation<? super ScriptRun> continuation);

    Object selectOption(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object setSiteMode(boolean z, Continuation<? super SiteModeResult> continuation);

    Object siteMode(Continuation<? super String> continuation);

    Object switchTab(String str, Continuation<? super TabInfo> continuation);

    Object tabs(Continuation<? super List<TabInfo>> continuation);

    Object upload(String str, String str2, List<String> list, Continuation<? super ActionResult> continuation);

    Object waitFor(WaitKind waitKind, String str, long j, Continuation<? super WaitOutcome> continuation);

    /* JADX INFO: compiled from: WebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object appCopies(WebPort $this, Continuation<? super List<AppCopy>> continuation) {
            return ScreenPort.DefaultImpls.appCopies($this, continuation);
        }

        public static Object awaitAppFree(WebPort $this, String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
            return ScreenPort.DefaultImpls.awaitAppFree($this, packageName, userId, timeoutMs, continuation);
        }

        public static Object awaitChange(WebPort $this, long timeoutMs, Continuation<? super Boolean> continuation) {
            return ScreenPort.DefaultImpls.awaitChange($this, timeoutMs, continuation);
        }

        public static Object bulkCalendarInsert(WebPort $this, List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
            return ScreenPort.DefaultImpls.bulkCalendarInsert($this, list, continuation);
        }

        public static Object checkAppAccess(WebPort $this, Continuation<? super Unit> continuation) {
            Object objCheckAppAccess = ScreenPort.DefaultImpls.checkAppAccess($this, continuation);
            return objCheckAppAccess == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckAppAccess : Unit.INSTANCE;
        }

        public static Object checkScreen(WebPort $this, Continuation<? super ScreenCheck> continuation) {
            return ScreenPort.DefaultImpls.checkScreen($this, continuation);
        }

        public static Object clearAt(WebPort $this, int x, int y, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.clearAt($this, x, y, continuation);
        }

        public static Object doubleTapRef(WebPort $this, String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.doubleTapRef($this, ref, snapshotId, continuation);
        }

        public static Object doubleTapXY(WebPort $this, int x, int y, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.doubleTapXY($this, x, y, continuation);
        }

        public static Object frameGrid(WebPort $this, Continuation<? super FrameGrid> continuation) {
            return ScreenPort.DefaultImpls.frameGrid($this, continuation);
        }

        public static Object gesture(WebPort $this, List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.gesture($this, list, durationMs, continuation);
        }

        public static AfterTaskMarks getAfterTask(WebPort $this) {
            return ScreenPort.DefaultImpls.getAfterTask($this);
        }

        public static AppAccessPolicy getAppAccess(WebPort $this) {
            return ScreenPort.DefaultImpls.getAppAccess($this);
        }

        public static Object idleScroll(WebPort $this, double fraction, Continuation<? super Boolean> continuation) {
            return ScreenPort.DefaultImpls.idleScroll($this, fraction, continuation);
        }

        public static Object isProtected(WebPort $this, Continuation<? super Boolean> continuation) {
            return ScreenPort.DefaultImpls.isProtected($this, continuation);
        }

        public static Object nextEvent(WebPort $this, String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) {
            return ScreenPort.DefaultImpls.nextEvent($this, kind, packageName, timeoutMs, continuation);
        }

        public static Object openAppCopy(WebPort $this, String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.openAppCopy($this, packageName, userId, cold, continuation);
        }

        public static Object openLink(WebPort $this, String action, String uri, String packageName, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.openLink($this, action, uri, packageName, continuation);
        }

        public static Object otherProfiles(WebPort $this, Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return ScreenPort.DefaultImpls.otherProfiles($this, continuation);
        }

        public static Object peek(WebPort $this, Continuation<? super ScreenSnapshot> continuation) {
            return ScreenPort.DefaultImpls.peek($this, continuation);
        }

        public static Object readVisibleText(WebPort $this, Continuation<? super List<VisibleTextLine>> continuation) {
            return ScreenPort.DefaultImpls.readVisibleText($this, continuation);
        }

        public static Object setWheel(WebPort $this, String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
            return ScreenPort.DefaultImpls.setWheel($this, ref, snapshotId, value, continuation);
        }

        public static Object shareText(WebPort $this, String packageName, String text, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.shareText($this, packageName, text, continuation);
        }

        public static Object systemAction(WebPort $this, SystemAction action, Continuation<? super SystemActionResult> continuation) {
            return ScreenPort.DefaultImpls.systemAction($this, action, continuation);
        }

        public static Object systemCommand(WebPort $this, String command, Continuation<? super SystemCommandResult> continuation) {
            return ScreenPort.DefaultImpls.systemCommand($this, command, continuation);
        }

        public static Object typeAt(WebPort $this, int x, int y, String text, Continuation<? super ActionResult> continuation) {
            return ScreenPort.DefaultImpls.typeAt($this, x, y, text, continuation);
        }

        public static Object waitFor(WebPort $this, String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
            return ScreenPort.DefaultImpls.waitFor($this, condition, value, timeoutMs, continuation);
        }

        public static Object watchEvents(WebPort $this, String kind, String packageName, long durationMs, int maxEvents, Continuation<? super List<ScreenEvent>> continuation) {
            return ScreenPort.DefaultImpls.watchEvents($this, kind, packageName, durationMs, maxEvents, continuation);
        }

        public static /* synthetic */ Object readPage$default(WebPort webPort, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readPage");
            }
            if ((i3 & 4) != 0) {
                z = true;
            }
            return webPort.readPage(i, i2, z, continuation);
        }

        public static Object read(WebPort $this, PageRead req, Continuation<? super PageText> continuation) {
            if (req.getUrl() == null) {
                return $this.readPage(req.getMaxChars(), req.getOffset(), req.getLazy(), continuation);
            }
            throw new UnsupportedOperationException("background reads are not available");
        }

        public static /* synthetic */ Object evaluate$default(WebPort webPort, String str, long j, JsonObject jsonObject, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluate");
            }
            if ((i & 4) != 0) {
                jsonObject = null;
            }
            return webPort.evaluate(str, j, jsonObject, continuation);
        }

        public static Object setSiteMode(WebPort $this, boolean mobile, Continuation<? super SiteModeResult> continuation) {
            throw new UnsupportedOperationException("site mode is not available");
        }

        public static Object keepOpen(WebPort $this, boolean keep, String reason, Continuation<? super KeepOpenResult> continuation) {
            throw new UnsupportedOperationException("keeping a page open is not available");
        }

        public static Object siteMode(WebPort $this, Continuation<? super String> continuation) {
            return null;
        }

        public static Object runScript(WebPort $this, String code, long timeoutMs, ScriptBridge bridge, Continuation<? super ScriptRun> continuation) {
            return new ScriptRun.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "Page scripts need the page's DevTools connection, which is not available here.", null, 4, null);
        }

        public static Object hover(WebPort $this, WebPoint at, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }

        public static Object drag(WebPort $this, WebPoint from, WebPoint to, int steps, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }

        public static Object selectOption(WebPort $this, String ref, String snapshotId, String option, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }

        public static Object answerDialog(WebPort $this, boolean accept, String text, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(WebPortKt.NO_DIALOG, null, 2, null);
        }

        public static Object pressCombo(WebPort $this, KeyCombo combo, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }

        public static Object captures(WebPort $this, String urlContains, String method, boolean sinceLastAction, Continuation<? super List<CapturedResponse>> continuation) throws DevtoolsUnavailable {
            throw new DevtoolsUnavailable();
        }

        public static Object capture(WebPort $this, String id, Continuation<? super CapturedResponse> continuation) throws DevtoolsUnavailable {
            throw new DevtoolsUnavailable();
        }

        public static Object waitFor(WebPort $this, WaitKind kind, String value, long timeoutMs, Continuation<? super WaitOutcome> continuation) throws DevtoolsUnavailable {
            throw new DevtoolsUnavailable();
        }
    }
}
