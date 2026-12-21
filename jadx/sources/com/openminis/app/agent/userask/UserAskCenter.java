package com.openminis.app.agent.userask;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: UserAskCenter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\n032\u0006\u00104\u001a\u00020\u0005J\u0010\u00105\u001a\u0002062\b\u00104\u001a\u0004\u0018\u00010\u0005J\u000e\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020\u0005J\u000e\u00109\u001a\u0002062\u0006\u00108\u001a\u00020\u0005J\u0018\u0010:\u001a\u00020 2\u0006\u00100\u001a\u00020\n2\b\b\u0002\u0010;\u001a\u000206J\u000e\u0010<\u001a\u00020 2\u0006\u00100\u001a\u00020\nJ\u000e\u0010=\u001a\u00020 2\u0006\u00104\u001a\u00020\u0005J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\n032\u0006\u00104\u001a\u00020\u0005J\u0016\u0010?\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010@J(\u0010A\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u000206J\u000e\u0010G\u001a\u00020 2\u0006\u00108\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020CJ\u0016\u0010I\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020CJ*\u0010J\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020C2\u0006\u0010K\u001a\u00020L2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0005J\u0016\u0010N\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020CJ(\u0010O\u001a\u00020P2\u0006\u00108\u001a\u00020\u00052\u0006\u0010B\u001a\u00020C2\u0006\u0010Q\u001a\u00020\u00052\b\u0010R\u001a\u0004\u0018\u00010\u0005J\u0016\u0010S\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010T\u001a\u00020UJ\u0016\u0010V\u001a\u00020 2\u0006\u00104\u001a\u00020\u00052\u0006\u0010T\u001a\u00020UJ\u0017\u0010W\u001a\u00020 2\b\b\u0002\u0010X\u001a\u00020\u0019H\u0000¢\u0006\u0002\bYJ\b\u0010Z\u001a\u00020 H\u0002J\u0014\u0010[\u001a\u00020 2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050]J\u000e\u0010^\u001a\u0002062\u0006\u00108\u001a\u00020\u0005J\u000e\u0010_\u001a\u00020 2\u0006\u00108\u001a\u00020\u0005J$\u0010`\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001fH\u0002J.\u0010b\u001a\u00020 2\u0006\u00108\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0014\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001fH\u0002J\r\u0010e\u001a\u00020 H\u0000¢\u0006\u0002\bfR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR6\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00110\u0010j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R(\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001e\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00050,j\b\u0012\u0004\u0012\u00020\u0005`-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u00050,j\b\u0012\u0004\u0012\u00020\u0005`-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u00050,j\b\u0012\u0004\u0012\u00020\u0005`-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskCenter;", "", "<init>", "()V", "TAG", "", "lock", "_asks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/agent/userask/PendingAsk;", "asks", "Lkotlinx/coroutines/flow/StateFlow;", "getAsks", "()Lkotlinx/coroutines/flow/StateFlow;", "waiters", "Ljava/util/HashMap;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/collections/HashMap;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tickJob", "Lkotlinx/coroutines/Job;", "clock", "Lkotlin/Function0;", "", "getClock$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setClock$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "onChanged", "Lkotlin/Function1;", "", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "setOnChanged", "(Lkotlin/jvm/functions/Function1;)V", "onResolvedWithoutWaiter", "getOnResolvedWithoutWaiter", "setOnResolvedWithoutWaiter", "onDeferredResolved", "getOnDeferredResolved", "setOnDeferredResolved", "inProcess", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "deferredUnstored", "deferredHeld", "ask", "forToolUseId", "pendingAsks", "", "sessionId", "hasPendingAsk", "", "claim", "requestId", "isInProcess", "begin", "ownedByToolCall", "beginDeferred", "releaseUnstoredDeferred", "pendingDeferred", "wait", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAnswer", "index", "", "answer", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "userAction", "noteInteraction", "goTo", "submitQuestion", PageDialog.CONFIRM, "choice", "Lcom/openminis/app/agent/userask/UserAskConfirmChoice;", AppsAfterTask.KEY_NOTE, "markNotified", "answerFromNotification", "Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Outcome;", "actionId", "text", "dismiss", HelperHandoff.KEY_REASON, "Lcom/openminis/app/agent/userask/UserAskDismissReason;", "dismissPending", "tick", "nowMs", "tick$app_githubDebug", "startTicking", "markDelivered", "toolUseIds", "", "markDeferredConsumed", "forget", "mutate", ChatSearchUnits.BODY, "resolve", "label", "transition", "resetForTest", "resetForTest$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskCenter {
    private static final String TAG = "UserAsk";
    private static volatile Function1<? super PendingAsk, Unit> onChanged;
    private static volatile Function1<? super PendingAsk, Unit> onDeferredResolved;
    private static volatile Function1<? super PendingAsk, Unit> onResolvedWithoutWaiter;
    private static Job tickJob;
    public static final UserAskCenter INSTANCE = new UserAskCenter();
    private static final Object lock = new Object();
    private static final MutableStateFlow<Map<String, PendingAsk>> _asks = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, PendingAsk>> asks = FlowKt.asStateFlow(_asks);
    private static final HashMap<String, CancellableContinuation<String>> waiters = new HashMap<>();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static volatile Function0<Long> clock = new Function0() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    };
    private static final HashSet<String> inProcess = new HashSet<>();
    private static final HashSet<String> deferredUnstored = new HashSet<>();
    private static final HashSet<String> deferredHeld = new HashSet<>();
    public static final int $stable = 8;

    private UserAskCenter() {
    }

    public final StateFlow<Map<String, PendingAsk>> getAsks() {
        return asks;
    }

    public final Function0<Long> getClock$app_githubDebug() {
        return clock;
    }

    public final void setClock$app_githubDebug(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        clock = function0;
    }

    public final Function1<PendingAsk, Unit> getOnChanged() {
        return onChanged;
    }

    public final void setOnChanged(Function1<? super PendingAsk, Unit> function1) {
        onChanged = function1;
    }

    public final Function1<PendingAsk, Unit> getOnResolvedWithoutWaiter() {
        return onResolvedWithoutWaiter;
    }

    public final void setOnResolvedWithoutWaiter(Function1<? super PendingAsk, Unit> function1) {
        onResolvedWithoutWaiter = function1;
    }

    public final Function1<PendingAsk, Unit> getOnDeferredResolved() {
        return onDeferredResolved;
    }

    public final void setOnDeferredResolved(Function1<? super PendingAsk, Unit> function1) {
        onDeferredResolved = function1;
    }

    public final PendingAsk ask(String forToolUseId) {
        Object obj = null;
        if (forToolUseId == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = _asks.getValue().values();
        for (Object element$iv : $this$firstOrNull$iv) {
            PendingAsk it = (PendingAsk) element$iv;
            if (Intrinsics.areEqual(it.getToolCallId(), forToolUseId)) {
                obj = element$iv;
                break;
            }
        }
        return (PendingAsk) obj;
    }

    public final List<PendingAsk> pendingAsks(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$filter$iv = _asks.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PendingAsk it = (PendingAsk) element$iv$iv;
            if (Intrinsics.areEqual(it.getSessionId(), sessionId) && it.getState() == UserAskState.PENDING) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final boolean hasPendingAsk(String sessionId) {
        return (sessionId == null || pendingAsks(sessionId).isEmpty()) ? false : true;
    }

    public final void claim(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        synchronized (lock) {
            inProcess.add(requestId);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean isInProcess(String requestId) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        synchronized (lock) {
            zContains = inProcess.contains(requestId);
        }
        return zContains;
    }

    public static /* synthetic */ void begin$default(UserAskCenter userAskCenter, PendingAsk pendingAsk, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        userAskCenter.begin(pendingAsk, z);
    }

    public final void begin(PendingAsk ask, boolean ownedByToolCall) {
        Object element$iv;
        int it;
        Intrinsics.checkNotNullParameter(ask, "ask");
        PendingAsk pendingAskPreselectRecommended = ask;
        Object a = pendingAskPreselectRecommended.getQuestions();
        Iterable $this$firstOrNull$iv = CollectionsKt.getIndices((Collection) a);
        Iterator<Integer> it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = ((Number) element$iv).intValue();
            }
        } while (pendingAskPreselectRecommended.getSubmitted().contains(Integer.valueOf(it)));
        Integer first = (Integer) element$iv;
        if (first != null) {
            pendingAskPreselectRecommended = PendingAsk.INSTANCE.preselectRecommended(PendingAsk.copy$default(pendingAskPreselectRecommended, null, null, null, null, null, null, first.intValue(), null, null, null, 0L, null, 0, null, false, null, null, false, 262079, null), first.intValue());
        }
        synchronized (lock) {
            if (ownedByToolCall) {
                if (!pendingAskPreselectRecommended.getDeferred()) {
                    inProcess.add(pendingAskPreselectRecommended.getRequestId());
                }
            }
            _asks.setValue(MapsKt.plus(_asks.getValue(), TuplesKt.to(pendingAskPreselectRecommended.getRequestId(), pendingAskPreselectRecommended)));
            Unit unit = Unit.INSTANCE;
        }
        Function1<? super PendingAsk, Unit> function1 = onChanged;
        if (function1 != null) {
            function1.invoke(pendingAskPreselectRecommended);
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        String strTake = StringsKt.take(pendingAskPreselectRecommended.getRequestId(), 8);
        String strTake2 = StringsKt.take(pendingAskPreselectRecommended.getToolCallId(), 16);
        String strTake3 = StringsKt.take(pendingAskPreselectRecommended.getSessionId(), 8);
        int size = pendingAskPreselectRecommended.getQuestions().size();
        Iterable $this$map$iv = pendingAskPreselectRecommended.getQuestions();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UserAskQuestion it3 = (UserAskQuestion) item$iv$iv;
            destination$iv$iv.add(it3.getType().getWire());
        }
        appLogger.info(TAG, "[UserAsk] BEGIN req=" + strTake + " tool=" + strTake2 + " sid=" + strTake3 + " questions=" + size + " types=" + ((List) destination$iv$iv) + " timeout=" + pendingAskPreselectRecommended.getTimeoutMinutes() + "m owned=" + ownedByToolCall + " state=" + pendingAskPreselectRecommended.getState().getWire());
        if (pendingAskPreselectRecommended.getState() == UserAskState.PENDING) {
            startTicking();
        }
    }

    public final void beginDeferred(PendingAsk ask) throws Throwable {
        Intrinsics.checkNotNullParameter(ask, "ask");
        Iterable $this$filter$iv = _asks.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            PendingAsk it2 = (PendingAsk) element$iv$iv;
            if (Intrinsics.areEqual(it2.getSessionId(), ask.getSessionId()) && it2.getDeferred() && it2.getState() == UserAskState.PENDING) {
                z = true;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<PendingAsk> older = (List) destination$iv$iv;
        for (PendingAsk o : older) {
            dismiss(o.getRequestId(), UserAskDismissReason.REPLACED_BY_NEW_ASK);
        }
        synchronized (lock) {
            deferredUnstored.add(ask.getRequestId());
            Unit unit = Unit.INSTANCE;
        }
        begin(PendingAsk.copy$default(ask, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, null, null, true, 131071, null), false);
    }

    public final void releaseUnstoredDeferred(String sessionId) {
        List<String> held;
        Function1<? super PendingAsk, Unit> function1;
        String it;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        synchronized (lock) {
            Iterable $this$filter$iv = deferredUnstored;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String id = (String) element$iv$iv;
                PendingAsk pendingAsk = _asks.getValue().get(id);
                if ((pendingAsk == null || (it = pendingAsk.getSessionId()) == null) ? true : Intrinsics.areEqual(it, sessionId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable mine = (List) destination$iv$iv;
            CollectionsKt.removeAll((Collection) deferredUnstored, (Iterable) CollectionsKt.toSet(mine));
            Iterable $this$filter$iv2 = mine;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                if (deferredHeld.remove((String) element$iv$iv2)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            held = (List) destination$iv$iv2;
        }
        for (String id2 : held) {
            PendingAsk it2 = _asks.getValue().get(id2);
            if (it2 != null && (function1 = onDeferredResolved) != null) {
                function1.invoke(it2);
            }
        }
    }

    public final List<PendingAsk> pendingDeferred(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$filter$iv = pendingAsks(sessionId);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PendingAsk it = (PendingAsk) element$iv$iv;
            if (it.getDeferred()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final Object wait(final String requestId, Continuation<? super String> continuation) {
        String resultJson;
        PendingAsk it = _asks.getValue().get(requestId);
        if (it != null && it.getState().isTerminal() && it.getResultJson() != null) {
            return it.getResultJson();
        }
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl = cancellable$iv;
        synchronized (lock) {
            PendingAsk a = (PendingAsk) ((Map) _asks.getValue()).get(requestId);
            if (a == null || !a.getState().isTerminal() || a.getResultJson() == null) {
                waiters.put(requestId, cancellableContinuationImpl);
                resultJson = null;
            } else {
                resultJson = a.getResultJson();
            }
        }
        String done = resultJson;
        if (done != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m13175constructorimpl(done));
        }
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.agent.userask.UserAskCenter$wait$3$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws Throwable {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it2) throws Throwable {
                Object obj = UserAskCenter.lock;
                String str = requestId;
                synchronized (obj) {
                }
                UserAskCenter.INSTANCE.dismiss(requestId, UserAskDismissReason.STOPPED);
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static /* synthetic */ void updateAnswer$default(UserAskCenter userAskCenter, String str, int i, UserAskAnswer userAskAnswer, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        userAskCenter.updateAnswer(str, i, userAskAnswer, z);
    }

    public final void updateAnswer(String requestId, final int index, final UserAskAnswer answer, final boolean userAction) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(answer, "answer");
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.updateAnswer$lambda$20(answer, index, userAction, (PendingAsk) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk updateAnswer$lambda$20(UserAskAnswer $answer, int $index, boolean $userAction, PendingAsk a) {
        Intrinsics.checkNotNullParameter(a, "a");
        PendingAsk next = a.setAnswer($answer, $index);
        return $userAction ? next.noteInteraction(clock.invoke().longValue()) : next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk noteInteraction$lambda$21(PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.noteInteraction(clock.invoke().longValue());
    }

    public final void noteInteraction(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.noteInteraction$lambda$21((PendingAsk) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk goTo$lambda$22(int $index, PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PendingAsk pendingAskGoTo = it.goTo($index, clock.invoke().longValue());
        return pendingAskGoTo == null ? it : pendingAskGoTo;
    }

    public final void goTo(String requestId, final int index) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.goTo$lambda$22(index, (PendingAsk) obj);
            }
        });
    }

    public final void submitQuestion(String requestId, final int index) throws Throwable {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        final Ref.BooleanRef complete = new Ref.BooleanRef();
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.submitQuestion$lambda$23(index, complete, (PendingAsk) obj);
            }
        });
        if (complete.element) {
            resolve(requestId, "ANSWERED", new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserAskCenter.submitQuestion$lambda$24((PendingAsk) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk submitQuestion$lambda$23(int $index, Ref.BooleanRef $complete, PendingAsk a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Pair<PendingAsk, UserAskSubmitOutcome> pairSubmit = a.submit($index, clock.invoke().longValue());
        PendingAsk next = pairSubmit.component1();
        UserAskSubmitOutcome outcome = pairSubmit.component2();
        if (outcome instanceof UserAskSubmitOutcome.Advanced) {
            return PendingAsk.INSTANCE.preselectRecommended(next, ((UserAskSubmitOutcome.Advanced) outcome).getTo());
        }
        if (Intrinsics.areEqual(outcome, UserAskSubmitOutcome.Complete.INSTANCE)) {
            $complete.element = true;
            return next;
        }
        if (Intrinsics.areEqual(outcome, UserAskSubmitOutcome.Rejected.INSTANCE)) {
            return a;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk submitQuestion$lambda$24(PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.resolveAnswered(UserAskAnswerSource.APP);
    }

    public static /* synthetic */ void confirm$default(UserAskCenter userAskCenter, String str, int i, UserAskConfirmChoice userAskConfirmChoice, String str2, int i2, Object obj) throws Throwable {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        userAskCenter.confirm(str, i, userAskConfirmChoice, str2);
    }

    public final void confirm(String requestId, int index, UserAskConfirmChoice choice, String note) throws Throwable {
        List<UserAskAnswer> answers;
        UserAskAnswer current;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(choice, "choice");
        PendingAsk pendingAsk = _asks.getValue().get(requestId);
        if (pendingAsk == null || (answers = pendingAsk.getAnswers()) == null || (current = (UserAskAnswer) CollectionsKt.getOrNull(answers, index)) == null) {
            return;
        }
        UserAskAnswer a = UserAskAnswer.copy$default(current, null, null, null, false, choice, 15, null);
        updateAnswer$default(this, requestId, index, (choice != UserAskConfirmChoice.DENY || note == null) ? a : UserAskAnswer.copy$default(a, null, null, note, false, null, 27, null), false, 8, null);
        submitQuestion(requestId, index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk markNotified$lambda$25(int $index, PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PendingAsk.copy$default(it, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, null, Integer.valueOf($index), false, 196607, null);
    }

    public final void markNotified(String requestId, final int index) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.markNotified$lambda$25(index, (PendingAsk) obj);
            }
        });
    }

    public final UserAskNotificationPlan.Outcome answerFromNotification(String requestId, int index, String actionId, String text) throws Throwable {
        PendingAsk next;
        Function1<? super PendingAsk, Unit> function1;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        UserAskNotificationPlan.Outcome outcome = UserAskNotificationPlan.Outcome.NOT_FOUND;
        synchronized (lock) {
            PendingAsk cur = _asks.getValue().get(requestId);
            if (cur == null) {
                next = null;
            } else {
                Pair<PendingAsk, UserAskNotificationPlan.Outcome> pairApply = UserAskNotificationPlan.INSTANCE.apply(cur, index, actionId, text, clock.invoke().longValue());
                next = pairApply.component1();
                UserAskNotificationPlan.Outcome o = pairApply.component2();
                outcome = o;
                if (Intrinsics.areEqual(next, cur)) {
                    next = null;
                } else {
                    _asks.setValue(MapsKt.plus(_asks.getValue(), TuplesKt.to(requestId, next)));
                }
            }
        }
        PendingAsk changed = next;
        if (changed != null && (function1 = onChanged) != null) {
            function1.invoke(changed);
        }
        AppLogger.INSTANCE.info(TAG, "[UserAsk] NOTIFICATION action=" + StringsKt.substringBefore$default(actionId, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null) + " q=" + (index + 1) + " req=" + StringsKt.take(requestId, 8) + " outcome=" + outcome + " textLen=" + (text != null ? text.length() : 0));
        if (outcome == UserAskNotificationPlan.Outcome.COMPLETE) {
            resolve(requestId, "ANSWERED", new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserAskCenter.answerFromNotification$lambda$28((PendingAsk) obj);
                }
            });
        }
        return outcome;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk answerFromNotification$lambda$28(PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.resolveAnswered(UserAskAnswerSource.NOTIFICATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk dismiss$lambda$29(UserAskDismissReason $reason, PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.resolveDismissed($reason);
    }

    public final void dismiss(String requestId, final UserAskDismissReason reason) throws Throwable {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        resolve(requestId, "DISMISSED reason=" + reason.getWire(), new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.dismiss$lambda$29(reason, (PendingAsk) obj);
            }
        });
    }

    public final void dismissPending(String sessionId, UserAskDismissReason reason) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        for (PendingAsk a : pendingAsks(sessionId)) {
            if (reason != UserAskDismissReason.STOPPED || !a.getDeferred()) {
                dismiss(a.getRequestId(), reason);
            }
        }
    }

    public static /* synthetic */ void tick$app_githubDebug$default(UserAskCenter userAskCenter, long j, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            j = clock.invoke().longValue();
        }
        userAskCenter.tick$app_githubDebug(j);
    }

    public final void tick$app_githubDebug(long nowMs) throws Throwable {
        for (PendingAsk a : _asks.getValue().values()) {
            if (a.isExpired(nowMs)) {
                resolve(a.getRequestId(), "TIMED OUT - nothing applied", new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UserAskCenter.tick$lambda$30((PendingAsk) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk tick$lambda$30(PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.resolveTimedOut();
    }

    private final void startTicking() {
        synchronized (lock) {
            Job job = tickJob;
            boolean z = false;
            if (job != null && job.isActive()) {
                z = true;
            }
            if (z) {
                return;
            }
            tickJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new UserAskCenter$startTicking$1$1(null), 3, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void markDelivered(Collection<String> toolUseIds) {
        boolean release;
        PendingAsk it;
        Function1<? super PendingAsk, Unit> function1;
        Intrinsics.checkNotNullParameter(toolUseIds, "toolUseIds");
        for (String id : toolUseIds) {
            PendingAsk a = ask(id);
            if (a != null) {
                if (a.getDeferred() && !a.getConsumed()) {
                    synchronized (lock) {
                        deferredUnstored.remove(a.getRequestId());
                        release = deferredHeld.remove(a.getRequestId());
                    }
                    if (release && (it = _asks.getValue().get(a.getRequestId())) != null && (function1 = onDeferredResolved) != null) {
                        function1.invoke(it);
                    }
                } else {
                    mutate(a.getRequestId(), new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UserAskCenter.markDelivered$lambda$34((PendingAsk) obj);
                        }
                    });
                    synchronized (lock) {
                        inProcess.remove(a.getRequestId());
                        Unit unit = Unit.INSTANCE;
                    }
                    AppLogger.INSTANCE.info(TAG, "[UserAsk] DELIVERED req=" + StringsKt.take(a.getRequestId(), 8) + " tool=" + StringsKt.take(id, 16));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk markDelivered$lambda$34(PendingAsk it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PendingAsk.copy$default(it, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, true, null, null, false, 245759, null);
    }

    public final boolean markDeferredConsumed(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        final Ref.BooleanRef won = new Ref.BooleanRef();
        mutate(requestId, new Function1() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserAskCenter.markDeferredConsumed$lambda$36(won, (PendingAsk) obj);
            }
        });
        return won.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingAsk markDeferredConsumed$lambda$36(Ref.BooleanRef $won, PendingAsk a) {
        Intrinsics.checkNotNullParameter(a, "a");
        if (a.getConsumed()) {
            return a;
        }
        $won.element = true;
        return PendingAsk.copy$default(a, null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, true, null, null, false, 245759, null);
    }

    public final void forget(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        synchronized (lock) {
            _asks.setValue(MapsKt.minus(_asks.getValue(), requestId));
            inProcess.remove(requestId);
            deferredUnstored.remove(requestId);
            deferredHeld.remove(requestId);
            waiters.remove(requestId);
        }
    }

    private final void mutate(String requestId, Function1<? super PendingAsk, PendingAsk> body) {
        synchronized (lock) {
            PendingAsk cur = _asks.getValue().get(requestId);
            if (cur == null) {
                return;
            }
            PendingAsk next = body.invoke(cur);
            if (Intrinsics.areEqual(next, cur)) {
                return;
            }
            _asks.setValue(MapsKt.plus(_asks.getValue(), TuplesKt.to(requestId, next)));
            Function1<? super PendingAsk, Unit> function1 = onChanged;
            if (function1 != null) {
                function1.invoke(next);
            }
        }
    }

    private final void resolve(String requestId, String label, Function1<? super PendingAsk, PendingAsk> transition) throws Throwable {
        String wire;
        Function1<? super PendingAsk, Unit> function1;
        synchronized (lock) {
            try {
                PendingAsk cur = _asks.getValue().get(requestId);
                if (cur == null) {
                    return;
                }
                try {
                    PendingAsk next = transition.invoke(cur);
                    if (next == null) {
                        return;
                    }
                    _asks.setValue(MapsKt.plus(_asks.getValue(), TuplesKt.to(requestId, next)));
                    Object waiter = waiters.remove(requestId);
                    Unit unit = Unit.INSTANCE;
                    if (next == null) {
                        return;
                    }
                    AppLogger appLogger = AppLogger.INSTANCE;
                    String strTake = StringsKt.take(requestId, 8);
                    UserAskAnswerSource source = next.getSource();
                    if (source == null || (wire = source.getWire()) == null) {
                        wire = "-";
                    }
                    Iterable $this$map$iv = next.getResultStatuses();
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        UserAskResultStatus it = (UserAskResultStatus) item$iv$iv;
                        destination$iv$iv.add(it.getWire());
                    }
                    ArrayList arrayList = (List) destination$iv$iv;
                    String resultJson = next.getResultJson();
                    boolean z = false;
                    appLogger.info(TAG, "[UserAsk] " + label + " req=" + strTake + " source=" + wire + " statuses=" + arrayList + " resultLen=" + (resultJson != null ? resultJson.length() : 0));
                    Function1<? super PendingAsk, Unit> function2 = onChanged;
                    if (function2 != null) {
                        function2.invoke(next);
                    }
                    CancellableContinuation<String> cancellableContinuation = (CancellableContinuation) waiter;
                    if (cancellableContinuation != null) {
                        if (cancellableContinuation.isActive()) {
                            CancellableContinuation<String> cancellableContinuation2 = cancellableContinuation;
                            String resultJson2 = next.getResultJson();
                            if (resultJson2 == null) {
                                resultJson2 = UserAskResolver.INSTANCE.encode(UserAskResolver.INSTANCE.dismissed(next.getQuestions()));
                            }
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m13175constructorimpl(resultJson2));
                            return;
                        }
                        return;
                    }
                    if (next.getDeferred()) {
                        synchronized (lock) {
                            if (deferredUnstored.contains(requestId)) {
                                deferredHeld.add(requestId);
                                z = true;
                            }
                        }
                        boolean held = z;
                        if (held) {
                            AppLogger.INSTANCE.info(TAG, "[UserAsk] DEFERRED req=" + StringsKt.take(requestId, 8) + " resolved before its batch was stored - held");
                            return;
                        }
                        Function1<? super PendingAsk, Unit> function3 = onDeferredResolved;
                        if (function3 != null) {
                            function3.invoke(next);
                            return;
                        }
                        return;
                    }
                    if (!isInProcess(requestId) && (function1 = onResolvedWithoutWaiter) != null) {
                        function1.invoke(next);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void resetForTest$app_githubDebug() {
        synchronized (lock) {
            _asks.setValue(MapsKt.emptyMap());
            waiters.clear();
            inProcess.clear();
            deferredUnstored.clear();
            deferredHeld.clear();
            Job job = tickJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            tickJob = null;
            Unit unit = Unit.INSTANCE;
        }
        onChanged = null;
        onResolvedWithoutWaiter = null;
        onDeferredResolved = null;
        clock = new Function0() { // from class: com.openminis.app.agent.userask.UserAskCenter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        };
    }
}
