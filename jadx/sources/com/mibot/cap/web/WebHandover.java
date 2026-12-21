package com.mibot.cap.web;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.takeover.HandoverActivity;
import com.mibot.task.TaskService;
import com.openminis.app.config.readable.ReadableCore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WebHandover.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u000234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001b2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0012\b\u0002\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010%J,\u0010&\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u001b2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020#0!J*\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010+\u001a\u00020\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0015\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u000eH\u0000¢\u0006\u0002\b0J,\u00101\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00065"}, d2 = {"Lcom/mibot/cap/web/WebHandover;", "", "<init>", "()V", "main", "Landroid/os/Handler;", "CONFIRM_WAIT_MS", "", "loginOpen", "", "getLoginOpen", "()Z", "_session", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/cap/web/WebHandover$Session;", "session", "Lkotlinx/coroutines/flow/StateFlow;", "getSession", "()Lkotlinx/coroutines/flow/StateFlow;", "show", "context", "Landroid/content/Context;", "tab", "Lcom/mibot/cap/web/WebTab;", "home", "Lcom/mibot/cap/web/WebHost;", "reason", "", "message", "waitKey", "", "taskId", "onAction", "Lkotlin/Function1;", "Lcom/mibot/cap/web/WebHandover$Action;", "", "currentKey", "Lkotlin/Function0;", "showLogin", "host", "onDone", "end", "Lcom/mibot/takeover/HandoverActivity;", "loggedIn", "registry", "Lcom/mibot/cap/web/SiteRegistry;", "restore", "s", "restore$app_githubDebug", "taskActions", "runKey", "Action", "Session", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebHandover {
    private static final long CONFIRM_WAIT_MS = 1500;
    public static final WebHandover INSTANCE = new WebHandover();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final MutableStateFlow<Session> _session = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<Session> session = FlowKt.asStateFlow(_session);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.HandBack.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Action.Done.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Action.FinishedMyself.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Action.Cancel.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Action.PutAside.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mibot/cap/web/WebHandover$Action;", "", "<init>", "(Ljava/lang/String;I)V", "HandBack", "FinishedMyself", "Cancel", "PutAside", "Done", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Action {
        HandBack,
        FinishedMyself,
        Cancel,
        PutAside,
        Done;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    private WebHandover() {
    }

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BK\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R(\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010$R(\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010$R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/mibot/cap/web/WebHandover$Session;", "", "tab", "Lcom/mibot/cap/web/WebTab;", "home", "Lcom/mibot/cap/web/WebHost;", "reason", "", "message", "waitKey", "", "onAction", "Lkotlin/Function1;", "Lcom/mibot/cap/web/WebHandover$Action;", "", "<init>", "(Lcom/mibot/cap/web/WebTab;Lcom/mibot/cap/web/WebHost;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getTab", "()Lcom/mibot/cap/web/WebTab;", "getHome", "()Lcom/mibot/cap/web/WebHost;", "getReason", "()Ljava/lang/String;", "getMessage", "getWaitKey", "()I", "getOnAction", "()Lkotlin/jvm/functions/Function1;", "value", "inputs", "getInputs", "setInputs$app_githubDebug", "(I)V", "url", "getUrl", "setUrl$app_githubDebug", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle$app_githubDebug", "loginMode", "", "getLoginMode", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Session {
        public static final int $stable = 8;
        private final WebHost home;
        private volatile int inputs;
        private final String message;
        private final Function1<Action, Unit> onAction;
        private final String reason;
        private final WebTab tab;
        private volatile String title;
        private volatile String url;
        private final int waitKey;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(WebTab tab, WebHost home, String reason, String message, int waitKey, Function1<? super Action, Unit> function1) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(function1, "onAction");
            this.tab = tab;
            this.home = home;
            this.reason = reason;
            this.message = message;
            this.waitKey = waitKey;
            this.onAction = function1;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final WebHost getHome() {
            return this.home;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getWaitKey() {
            return this.waitKey;
        }

        public final Function1<Action, Unit> getOnAction() {
            return this.onAction;
        }

        public final int getInputs() {
            return this.inputs;
        }

        public final void setInputs$app_githubDebug(int i) {
            this.inputs = i;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setUrl$app_githubDebug(String str) {
            this.url = str;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle$app_githubDebug(String str) {
            this.title = str;
        }

        public final boolean getLoginMode() {
            return this.reason == null;
        }
    }

    public final boolean getLoginOpen() {
        Session session2 = (Session) _session.getValue();
        return session2 != null && session2.getLoginMode();
    }

    public final StateFlow<Session> getSession() {
        return session;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean show$default(WebHandover webHandover, Context context, WebTab webTab, WebHost webHost, String str, String str2, int i, String str3, Function1 function1, Function0 function0, int i2, Object obj) {
        Function1 function1TaskActions;
        Function0 function2;
        if ((i2 & 128) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            function1TaskActions = webHandover.taskActions(applicationContext, i, null);
        } else {
            function1TaskActions = function1;
        }
        if ((i2 & 256) == 0) {
            function2 = function0;
        } else {
            function2 = null;
        }
        return webHandover.show(context, webTab, webHost, str, str2, i, str3, function1TaskActions, function2);
    }

    public final boolean show(Context context, WebTab tab, WebHost home, String reason, String message, final int waitKey, String taskId, final Function1<? super Action, Unit> onAction, final Function0<Integer> currentKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(home, "home");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (_session.getValue() != null || tab.getCrashed() || tab.getDestroyed() || home.getClosed()) {
            return false;
        }
        if (!Intrinsics.areEqual(tab.getOwnerTaskId(), taskId)) {
            return false;
        }
        Function1 guarded = new Function1() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return WebHandover.show$lambda$0(currentKey, waitKey, onAction, (WebHandover.Action) obj);
            }
        };
        _session.setValue(new Session(tab, home, reason, message, waitKey, guarded));
        context.startActivity(WebTakeoverPage.Companion.intent(context));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(Function0 $currentKey, int $waitKey, Function1 $onAction, Action a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Integer now = $currentKey != null ? (Integer) $currentKey.invoke() : null;
        if (a == Action.Cancel || $currentKey == null || (now != null && now.intValue() == $waitKey)) {
            $onAction.invoke(a);
        } else {
            Log.i("MikaWebHandover", "ignored " + a + " for a past wait (" + $waitKey + ", now " + now + ")");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean showLogin$default(WebHandover webHandover, final Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda5
                public final Object invoke(Object obj2) {
                    return WebHandover.showLogin$lambda$1(context, (String) obj2);
                }
            };
        }
        return webHandover.showLogin(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$1(Context $context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebSites.INSTANCE.registry($context).markLoggedIn(it);
        return Unit.INSTANCE;
    }

    public final boolean showLogin(Context context, String host, final Function1<? super String, Unit> onDone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (_session.getValue() != null) {
            return false;
        }
        String url = "https://" + StringsKt.trimEnd(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim(host).toString(), "https://"), "http://"), new char[]{'/'}) + "/";
        if (WebUrlPolicy.INSTANCE.checkNavigable(url) != null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final WebTab tab = new WebTab(applicationContext, "login", "settings", null, null, 24, null);
        tab.getView().loadUrl(url);
        _session.setValue(new Session(tab, null, null, null, -1, new Function1() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return WebHandover.showLogin$lambda$4(tab, onDone, (WebHandover.Action) obj);
            }
        }));
        context.startActivity(WebTakeoverPage.Companion.intent(context));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$4(WebTab $tab, final Function1 $onDone, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action != Action.Done) {
            end$default(INSTANCE, false, null, null, 7, null);
            return Unit.INSTANCE;
        }
        String p0 = $tab.getView().getUrl();
        if (p0 == null) {
            Session session2 = (Session) _session.getValue();
            p0 = session2 != null ? session2.getUrl() : null;
        }
        final String p1 = p0 != null ? WebUrlPolicy.INSTANCE.host(p0) : null;
        final AtomicBoolean decided = new AtomicBoolean(false);
        LoginProbe.INSTANCE.probe($tab, new Function2() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2) {
                return WebHandover.showLogin$lambda$4$lambda$2(decided, $onDone, (String) obj, (LoginState) obj2);
            }
        });
        main.postDelayed(new Runnable() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                WebHandover.showLogin$lambda$4$lambda$3(p1, decided, $onDone);
            }
        }, 1500L);
        return Unit.INSTANCE;
    }

    private static final void showLogin$lambda$4$finish(AtomicBoolean decided, Function1<? super String, Unit> function1, String host, LoginState state) {
        if (decided.compareAndSet(false, true)) {
            if (host != null && state != LoginState.SignedOut) {
                function1.invoke(host);
            }
            end$default(INSTANCE, false, null, null, 7, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$4$lambda$2(AtomicBoolean $decided, Function1 $onDone, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        showLogin$lambda$4$finish($decided, $onDone, host, state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLogin$lambda$4$lambda$3(String $fallback, AtomicBoolean $decided, Function1 $onDone) {
        showLogin$lambda$4$finish($decided, $onDone, $fallback, LoginState.Unknown);
    }

    public static /* synthetic */ HandoverActivity end$default(WebHandover webHandover, boolean z, SiteRegistry siteRegistry, WebTab webTab, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            siteRegistry = null;
        }
        if ((i & 4) != 0) {
            webTab = null;
        }
        return webHandover.end(z, siteRegistry, webTab);
    }

    public final HandoverActivity end(final boolean loggedIn, final SiteRegistry registry, WebTab tab) {
        final Session s = (Session) _session.getValue();
        String str = null;
        if (s == null) {
            return null;
        }
        if ((tab != null && s.getTab() != tab) || !_session.compareAndSet(s, (Object) null)) {
            return null;
        }
        main.post(new Runnable() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                WebHandover.end$lambda$6(s, loggedIn, registry);
            }
        });
        int inputs = s.getInputs();
        String it = s.getTitle();
        if (it != null && !StringsKt.isBlank(it)) {
            str = it;
        }
        return new HandoverActivity(inputs, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void end$lambda$6(Session $s, boolean $loggedIn, final SiteRegistry $registry) {
        INSTANCE.restore$app_githubDebug($s);
        if (!$loggedIn || $registry == null) {
            return;
        }
        LoginProbe.INSTANCE.probe($s.getTab(), new Function2() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return WebHandover.end$lambda$6$lambda$5($registry, (String) obj, (LoginState) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit end$lambda$6$lambda$5(SiteRegistry $registry, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoginState.SignedIn) {
            $registry.markLoggedIn(host);
        } else {
            Log.i("MikaWebHandover", "takeover on " + host + " handed back; sign-in not confirmed (" + state + "), not recorded");
        }
        return Unit.INSTANCE;
    }

    public final void restore$app_githubDebug(Session s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getTab().getDestroyed()) {
            return;
        }
        WebHost home = s.getHome();
        if (home == null) {
            s.getTab().destroy();
            return;
        }
        if (s.getTab().getCrashed() || home.getClosed()) {
            ViewParent parent = s.getTab().getView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(s.getTab().getView());
                return;
            }
            return;
        }
        WebHost.attach$default(home, s.getTab(), false, 2, null);
    }

    public final Function1<Action, Unit> taskActions(final Context context, final int waitKey, final String runKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Function1() { // from class: com.mibot.cap.web.WebHandover$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return WebHandover.taskActions$lambda$8(context, waitKey, runKey, (WebHandover.Action) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit taskActions$lambda$8(Context $context, int $waitKey, String $runKey, Action action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1:
            case 2:
                TaskService.INSTANCE.handBack($context, Integer.valueOf($waitKey), $runKey);
                break;
            case 3:
                TaskService.INSTANCE.finishedMyself($context, Integer.valueOf($waitKey), $runKey);
                break;
            case WebScreen.KEEP_SNAPSHOTS /* 4 */:
                TaskService.INSTANCE.cancel($context, $runKey);
                break;
            case ReadableCore.MAX_LISTED_NAMES /* 5 */:
                TaskService.INSTANCE.putAside($context, Integer.valueOf($waitKey), $runKey);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
