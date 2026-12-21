package com.openminis.app.mibot.vault;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ScriptHandler;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import androidx.window.core.layout.WindowSizeClass;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.UntilOutcome;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.gateway.GatewayNet;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKey.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\f\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0019J\u0006\u0010+\u001a\u00020(J\u0006\u0010,\u001a\u00020(J\u0006\u0010-\u001a\u00020(J\u0006\u0010.\u001a\u00020(J\u000e\u0010/\u001a\u00020(2\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020\u001eJ\u000e\u00104\u001a\u00020(2\u0006\u00100\u001a\u000201J\u0012\u00105\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u000201H\u0002J \u00106\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u0019H\u0002J\u0006\u00109\u001a\u00020(J\u000e\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u0012J\u000e\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020\u001eJ\u0010\u0010>\u001a\u00020(2\b\u0010?\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010@\u001a\u00020(2\b\u0010A\u001a\u0004\u0018\u00010\fJ\u000e\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020\fJ\u0010\u0010D\u001a\u00020(2\b\u0010C\u001a\u0004\u0018\u00010\fJ\u0006\u0010E\u001a\u00020(J\u0006\u0010F\u001a\u00020(J\u000e\u0010G\u001a\u00020(2\u0006\u00100\u001a\u000201J\u0010\u0010H\u001a\u00020(2\b\u0010I\u001a\u0004\u0018\u00010\u001eJ*\u0010J\u001a\u00020(2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u001e2\b\b\u0002\u0010O\u001a\u00020\u0019H\u0002J,\u0010P\u001a\u00020(2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020&2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020&0UH\u0002J\u001e\u0010V\u001a\u0010\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020X\u0018\u00010 2\u0006\u0010Y\u001a\u000201H\u0002J\u001a\u0010Z\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010[\u001a\u00020&H\u0082@¢\u0006\u0002\u0010\\J \u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010_\u001a\u00020\f2\u0006\u0010`\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010aJ\u0018\u0010b\u001a\u00020(2\u0006\u0010_\u001a\u00020\f2\u0006\u0010c\u001a\u00020\u001eH\u0002J\b\u0010d\u001a\u00020&H\u0002J\u0018\u0010e\u001a\u00020f2\u0006\u0010_\u001a\u00020\f2\u0006\u0010g\u001a\u00020\u001eH\u0002J\u001c\u0010h\u001a\u00020(2\b\u0010_\u001a\u0004\u0018\u00010\f2\b\u0010i\u001a\u0004\u0018\u00010fH\u0002J$\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010 2\u0006\u00100\u001a\u0002012\u0006\u0010k\u001a\u00020lJ:\u0010m\u001a\u00020n2\u0006\u0010Y\u001a\u0002012\u0006\u0010k\u001a\u00020l2\u0006\u0010o\u001a\u00020p2\u0012\u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020(0rH\u0086@¢\u0006\u0002\u0010sJ\u0012\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010v\u001a\u00020wH\u0002J\u001e\u0010x\u001a\u00020n2\u0006\u0010Y\u001a\u0002012\u0006\u0010k\u001a\u00020lH\u0086@¢\u0006\u0002\u0010yJ\u001e\u0010z\u001a\u00020{2\u0006\u0010k\u001a\u00020l2\u0006\u0010|\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010}J\u0010\u0010~\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\u001eH\u0002J\"\u0010\u007f\u001a\u00020\u001e2\u0006\u00100\u001a\u0002012\u0007\u0010\u0080\u0001\u001a\u00020\u001e2\u0007\u0010\u0081\u0001\u001a\u00020\u001eH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0088\u0001"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey;", "", "<init>", "()V", "_host", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/mibot/vault/AutoKey$Host;", "host", "Lkotlinx/coroutines/flow/StateFlow;", "getHost", "()Lkotlinx/coroutines/flow/StateFlow;", WebToolKt.WEB, "Landroid/webkit/WebView;", "getWeb$app_githubDebug", "()Landroid/webkit/WebView;", "setWeb$app_githubDebug", "(Landroid/webkit/WebView;)V", "_webGen", "", "webGen", "getWebGen", "_popup", UntilOutcome.POPUP, "getPopup", RemoteStatus.CANCELLED, "", "saveLoginRequested", "handoffRequested", "pushed", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "", "direct", "Lkotlin/Pair;", "matcher", "Lcom/openminis/app/mibot/vault/KeyMatcher;", "clipAtStart", "laterRequested", "RUN_CEILING_MS", "", "userCancel", "", "userCollapse", "on", "userTakeOver", "userResume", "userLater", "userOpenPaste", "userCopiedKey", "ctx", "Landroid/content/Context;", "userPaste", "text", "onAppResume", "readClip", "submit", "via", "explicit", "userSaveLogin", "onProgress", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "onUrl", "u", "onPageError", "desc", "onRendererGone", "v", "onPopup", "child", "onPopupClosed", "closePopup", "onGoogleLogin", "userHandoff", "onPushed", "data", "show", "view", "Lcom/openminis/app/mibot/vault/AutoKey$View;", ChatSearchUnits.TITLE, "hint", "highlight", "publishStep", "step", "Lcom/openminis/app/mibot/vault/AkStep;", "since", "budgets", "", "clipListener", "Landroid/content/ClipboardManager;", "Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;", KnowledgeIndex.APP, "awaitWeb", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eval", "Lorg/json/JSONObject;", "w", "js", "(Landroid/webkit/WebView;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", ImagesContract.URL, MainScreenWatch.KEY_NOW, HelperHandoff.METHOD_ATTACH, "Lcom/openminis/app/mibot/vault/AutoKey$Attached;", "keyRegex", "detach", "a", "savedLogin", "s", "Lcom/openminis/app/mibot/vault/VaultService;", "fetchKey", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", "r", "Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;", "onStep", "Lkotlin/Function1;", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/VaultService;Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drainDirect", "Lcom/openminis/app/mibot/vault/Candidates$C;", "cands", "Lcom/openminis/app/mibot/vault/Candidates;", "webLogin", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/VaultService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probe", "Lcom/openminis/app/mibot/vault/AutoKey$Probe;", "key", "(Lcom/openminis/app/mibot/vault/VaultService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hostOf", "tc", "zh", "en", "View", "Mode", HttpHeaders.HOST, "Result", "Attached", "Probe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoKey {
    public static final long RUN_CEILING_MS = 900000;
    private static volatile boolean cancelled;
    private static volatile String clipAtStart;
    private static volatile boolean handoffRequested;
    private static volatile boolean laterRequested;
    private static volatile KeyMatcher matcher;
    private static volatile boolean saveLoginRequested;
    private static volatile WebView web;
    public static final AutoKey INSTANCE = new AutoKey();
    private static final MutableStateFlow<Host> _host = StateFlowKt.MutableStateFlow(new Host(false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0, null, false, false, false, null, 8388607, null));
    private static final StateFlow<Host> host = FlowKt.asStateFlow(_host);
    private static final MutableStateFlow<Integer> _webGen = StateFlowKt.MutableStateFlow(0);
    private static final StateFlow<Integer> webGen = FlowKt.asStateFlow(_webGen);
    private static final MutableStateFlow<WebView> _popup = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<WebView> popup = FlowKt.asStateFlow(_popup);
    private static final ConcurrentLinkedQueue<String> pushed = new ConcurrentLinkedQueue<>();
    private static final ConcurrentLinkedQueue<Pair<String, String>> direct = new ConcurrentLinkedQueue<>();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[NullEvals.Verdict.values().length];
            try {
                iArr[NullEvals.Verdict.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[NullEvals.Verdict.SHOW_STUCK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CreateFlow.Act.values().length];
            try {
                iArr2[CreateFlow.Act.CLICK_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[CreateFlow.Act.FILL_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[CreateFlow.Act.CONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[CreateFlow.Act.REVEAL.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[CreateFlow.Act.NEED_USER.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[CreateFlow.Act.WAIT.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[CreateFlow.Act.DONE.ordinal()] = 7;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GatewayNet.Kind.values().length];
            try {
                iArr3[GatewayNet.Kind.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[GatewayNet.Kind.AUTH.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr3[GatewayNet.Kind.QUOTA.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$eval$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey", f = "AutoKey.kt", i = {}, l = {304}, m = "eval", n = {}, s = {})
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
            return AutoKey.this.eval(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$fetchKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey", f = "AutoKey.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20}, l = {374, 377, 395, 400, 410, 458, 460, 460, 461, 468, 468, 477, 478, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, 485, 485, 496, 502, 503, TarConstants.SPARSELEN_GNU_SPARSE, 505}, m = "fetchKey", n = {"this", KnowledgeIndex.APP, "onStep", "clip", "later", "cands", "t0", "this", KnowledgeIndex.APP, "s", "r", "onStep", "clip", "later", "t0", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "w", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "rebuilt", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "box", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "w", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown", "this", KnowledgeIndex.APP, "s", "r", "onStep", "attachedTo", "attached", "clip", "later", "cred", "budgets", "clock", "flow", "nulls", "cands", "lastWeb", "assistAt", "mailbox", "prechecks", "st", "state", "t0", "fills", "navs", "lastNav", "stuckShown", "mailSent", "smsSince", "mailTries", "preShown"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "I$2", "J$1", "J$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "J$0", "I$0", "I$1", "J$1", "I$2", "J$2", "J$3", "I$3", "I$4"})
    static final class C16341 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C16341(Continuation<? super C16341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoKey.this.fetchKey(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey", f = "AutoKey.kt", i = {}, l = {595}, m = "probe", n = {}, s = {})
    static final class C16351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16351(Continuation<? super C16351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoKey.this.probe(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$webLogin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey", f = "AutoKey.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {553, 562, 570, 574}, m = "webLogin", n = {"this", KnowledgeIndex.APP, "s", "r", "t0", "this", KnowledgeIndex.APP, "s", "r", "lastWeb", "nulls", "t0", BuildConfig.UPDATE_CHANNEL, "this", KnowledgeIndex.APP, "s", "r", "lastWeb", "nulls", "t0", BuildConfig.UPDATE_CHANNEL, "this", KnowledgeIndex.APP, "s", "r", "lastWeb", "nulls", "w", "t0", BuildConfig.UPDATE_CHANNEL}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0"})
    static final class C16361 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C16361(Continuation<? super C16361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoKey.this.webLogin(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$View;", "", "<init>", "(Ljava/lang/String;I)V", "WORKING", "VERIFY", "ASSIST", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum View {
        WORKING,
        VERIFY,
        ASSIST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<View> getEntries() {
            return $ENTRIES;
        }
    }

    private AutoKey() {
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "KEY", "LOGIN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        KEY,
        LOGIN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\bB\b\u0087\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b \u0010!J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0007HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\t\u0010E\u001a\u00020\u000bHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\t\u0010H\u001a\u00020\u0010HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0010HÆ\u0003J\t\u0010P\u001a\u00020\u000bHÆ\u0003J\t\u0010Q\u001a\u00020\u001aHÆ\u0003J\t\u0010R\u001a\u00020\u000bHÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jõ\u0001\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010X\u001a\u00020\u00032\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020\u0010HÖ\u0001J\t\u0010[\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010+R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u0010\u0017\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010+R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u001b\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010#R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010#R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+¨\u0006\\"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Host;", "", "active", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", "mode", "Lcom/openminis/app/mibot/vault/AutoKey$Mode;", "view", "Lcom/openminis/app/mibot/vault/AutoKey$View;", ChatSearchUnits.TITLE, "", "hint", "highlight", ImagesContract.URL, NotificationCompat.CATEGORY_PROGRESS, "", "error", "loadUrl", "canSaveLogin", "handoff", "handoffUrl", "handedOff", "stepIndex", "stepLabel", "stepEndsAt", "", "detail", "collapsed", "tookOver", "pasteOpen", "pasteMsg", "<init>", "(ZLcom/openminis/app/mibot/vault/VaultService;Lcom/openminis/app/mibot/vault/AutoKey$Mode;Lcom/openminis/app/mibot/vault/AutoKey$View;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZILjava/lang/String;JLjava/lang/String;ZZZLjava/lang/String;)V", "getActive", "()Z", "getService", "()Lcom/openminis/app/mibot/vault/VaultService;", "getMode", "()Lcom/openminis/app/mibot/vault/AutoKey$Mode;", "getView", "()Lcom/openminis/app/mibot/vault/AutoKey$View;", "getTitle", "()Ljava/lang/String;", "getHint", "getHighlight", "getUrl", "getProgress", "()I", "getError", "getLoadUrl", "getCanSaveLogin", "getHandoff", "getHandoffUrl", "getHandedOff", "getStepIndex", "getStepLabel", "getStepEndsAt", "()J", "getDetail", "getCollapsed", "getTookOver", "getPasteOpen", "getPasteMsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Host {
        public static final int $stable = 8;
        private final boolean active;
        private final boolean canSaveLogin;
        private final boolean collapsed;
        private final String detail;
        private final String error;
        private final boolean handedOff;
        private final boolean handoff;
        private final String handoffUrl;
        private final boolean highlight;
        private final String hint;
        private final String loadUrl;
        private final Mode mode;
        private final String pasteMsg;
        private final boolean pasteOpen;
        private final int progress;
        private final VaultService service;
        private final long stepEndsAt;
        private final int stepIndex;
        private final String stepLabel;
        private final String title;
        private final boolean tookOver;
        private final String url;
        private final View view;

        public Host() {
            this(false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, null, 8388607, null);
        }

        public static /* synthetic */ Host copy$default(Host host, boolean z, VaultService vaultService, Mode mode, View view, String str, String str2, boolean z2, String str3, int i, String str4, String str5, boolean z3, boolean z4, String str6, boolean z5, int i2, String str7, long j, String str8, boolean z6, boolean z7, boolean z8, String str9, int i3, Object obj) {
            return host.copy((i3 & 1) != 0 ? host.active : z, (i3 & 2) != 0 ? host.service : vaultService, (i3 & 4) != 0 ? host.mode : mode, (i3 & 8) != 0 ? host.view : view, (i3 & 16) != 0 ? host.title : str, (i3 & 32) != 0 ? host.hint : str2, (i3 & 64) != 0 ? host.highlight : z2, (i3 & 128) != 0 ? host.url : str3, (i3 & 256) != 0 ? host.progress : i, (i3 & 512) != 0 ? host.error : str4, (i3 & 1024) != 0 ? host.loadUrl : str5, (i3 & 2048) != 0 ? host.canSaveLogin : z3, (i3 & 4096) != 0 ? host.handoff : z4, (i3 & 8192) != 0 ? host.handoffUrl : str6, (i3 & 16384) != 0 ? host.handedOff : z5, (i3 & 32768) != 0 ? host.stepIndex : i2, (i3 & 65536) != 0 ? host.stepLabel : str7, (i3 & 131072) != 0 ? host.stepEndsAt : j, (i3 & 262144) != 0 ? host.detail : str8, (524288 & i3) != 0 ? host.collapsed : z6, (i3 & 1048576) != 0 ? host.tookOver : z7, (i3 & 2097152) != 0 ? host.pasteOpen : z8, (i3 & 4194304) != 0 ? host.pasteMsg : str9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getLoadUrl() {
            return this.loadUrl;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getCanSaveLogin() {
            return this.canSaveLogin;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final boolean getHandoff() {
            return this.handoff;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getHandoffUrl() {
            return this.handoffUrl;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getHandedOff() {
            return this.handedOff;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final int getStepIndex() {
            return this.stepIndex;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getStepLabel() {
            return this.stepLabel;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final long getStepEndsAt() {
            return this.stepEndsAt;
        }

        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VaultService getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component20, reason: from getter */
        public final boolean getCollapsed() {
            return this.collapsed;
        }

        /* JADX INFO: renamed from: component21, reason: from getter */
        public final boolean getTookOver() {
            return this.tookOver;
        }

        /* JADX INFO: renamed from: component22, reason: from getter */
        public final boolean getPasteOpen() {
            return this.pasteOpen;
        }

        /* JADX INFO: renamed from: component23, reason: from getter */
        public final String getPasteMsg() {
            return this.pasteMsg;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final View getView() {
            return this.view;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getHighlight() {
            return this.highlight;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        public final Host copy(boolean active, VaultService service, Mode mode, View view, String title, String hint, boolean highlight, String url, int progress, String error, String loadUrl, boolean canSaveLogin, boolean handoff, String handoffUrl, boolean handedOff, int stepIndex, String stepLabel, long stepEndsAt, String detail, boolean collapsed, boolean tookOver, boolean pasteOpen, String pasteMsg) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(hint, "hint");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
            Intrinsics.checkNotNullParameter(handoffUrl, "handoffUrl");
            Intrinsics.checkNotNullParameter(stepLabel, "stepLabel");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Host(active, service, mode, view, title, hint, highlight, url, progress, error, loadUrl, canSaveLogin, handoff, handoffUrl, handedOff, stepIndex, stepLabel, stepEndsAt, detail, collapsed, tookOver, pasteOpen, pasteMsg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Host)) {
                return false;
            }
            Host host = (Host) other;
            return this.active == host.active && Intrinsics.areEqual(this.service, host.service) && this.mode == host.mode && this.view == host.view && Intrinsics.areEqual(this.title, host.title) && Intrinsics.areEqual(this.hint, host.hint) && this.highlight == host.highlight && Intrinsics.areEqual(this.url, host.url) && this.progress == host.progress && Intrinsics.areEqual(this.error, host.error) && Intrinsics.areEqual(this.loadUrl, host.loadUrl) && this.canSaveLogin == host.canSaveLogin && this.handoff == host.handoff && Intrinsics.areEqual(this.handoffUrl, host.handoffUrl) && this.handedOff == host.handedOff && this.stepIndex == host.stepIndex && Intrinsics.areEqual(this.stepLabel, host.stepLabel) && this.stepEndsAt == host.stepEndsAt && Intrinsics.areEqual(this.detail, host.detail) && this.collapsed == host.collapsed && this.tookOver == host.tookOver && this.pasteOpen == host.pasteOpen && Intrinsics.areEqual(this.pasteMsg, host.pasteMsg);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.active) * 31) + (this.service == null ? 0 : this.service.hashCode())) * 31) + this.mode.hashCode()) * 31) + this.view.hashCode()) * 31) + this.title.hashCode()) * 31) + this.hint.hashCode()) * 31) + Boolean.hashCode(this.highlight)) * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + this.loadUrl.hashCode()) * 31) + Boolean.hashCode(this.canSaveLogin)) * 31) + Boolean.hashCode(this.handoff)) * 31) + this.handoffUrl.hashCode()) * 31) + Boolean.hashCode(this.handedOff)) * 31) + Integer.hashCode(this.stepIndex)) * 31) + this.stepLabel.hashCode()) * 31) + Long.hashCode(this.stepEndsAt)) * 31) + this.detail.hashCode()) * 31) + Boolean.hashCode(this.collapsed)) * 31) + Boolean.hashCode(this.tookOver)) * 31) + Boolean.hashCode(this.pasteOpen)) * 31) + (this.pasteMsg != null ? this.pasteMsg.hashCode() : 0);
        }

        public String toString() {
            return "Host(active=" + this.active + ", service=" + this.service + ", mode=" + this.mode + ", view=" + this.view + ", title=" + this.title + ", hint=" + this.hint + ", highlight=" + this.highlight + ", url=" + this.url + ", progress=" + this.progress + ", error=" + this.error + ", loadUrl=" + this.loadUrl + ", canSaveLogin=" + this.canSaveLogin + ", handoff=" + this.handoff + ", handoffUrl=" + this.handoffUrl + ", handedOff=" + this.handedOff + ", stepIndex=" + this.stepIndex + ", stepLabel=" + this.stepLabel + ", stepEndsAt=" + this.stepEndsAt + ", detail=" + this.detail + ", collapsed=" + this.collapsed + ", tookOver=" + this.tookOver + ", pasteOpen=" + this.pasteOpen + ", pasteMsg=" + this.pasteMsg + ")";
        }

        public Host(boolean active, VaultService service, Mode mode, View view, String title, String hint, boolean highlight, String url, int progress, String error, String loadUrl, boolean canSaveLogin, boolean handoff, String handoffUrl, boolean handedOff, int stepIndex, String stepLabel, long stepEndsAt, String detail, boolean collapsed, boolean tookOver, boolean pasteOpen, String pasteMsg) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(hint, "hint");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
            Intrinsics.checkNotNullParameter(handoffUrl, "handoffUrl");
            Intrinsics.checkNotNullParameter(stepLabel, "stepLabel");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.active = active;
            this.service = service;
            this.mode = mode;
            this.view = view;
            this.title = title;
            this.hint = hint;
            this.highlight = highlight;
            this.url = url;
            this.progress = progress;
            this.error = error;
            this.loadUrl = loadUrl;
            this.canSaveLogin = canSaveLogin;
            this.handoff = handoff;
            this.handoffUrl = handoffUrl;
            this.handedOff = handedOff;
            this.stepIndex = stepIndex;
            this.stepLabel = stepLabel;
            this.stepEndsAt = stepEndsAt;
            this.detail = detail;
            this.collapsed = collapsed;
            this.tookOver = tookOver;
            this.pasteOpen = pasteOpen;
            this.pasteMsg = pasteMsg;
        }

        public /* synthetic */ Host(boolean z, VaultService vaultService, Mode mode, View view, String str, String str2, boolean z2, String str3, int i, String str4, String str5, boolean z3, boolean z4, String str6, boolean z5, int i2, String str7, long j, String str8, boolean z6, boolean z7, boolean z8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? null : vaultService, (i3 & 4) != 0 ? Mode.KEY : mode, (i3 & 8) != 0 ? View.WORKING : view, (i3 & 16) != 0 ? "" : str, (i3 & 32) != 0 ? "" : str2, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? "" : str3, (i3 & 256) != 0 ? 0 : i, (i3 & 512) != 0 ? null : str4, (i3 & 1024) != 0 ? "" : str5, (i3 & 2048) != 0 ? false : z3, (i3 & 4096) != 0 ? false : z4, (i3 & 8192) != 0 ? "" : str6, (i3 & 16384) != 0 ? false : z5, (i3 & 32768) != 0 ? 0 : i2, (i3 & 65536) != 0 ? "" : str7, (i3 & 131072) != 0 ? 0L : j, (i3 & 262144) != 0 ? "" : str8, (i3 & 524288) != 0 ? false : z6, (i3 & 1048576) != 0 ? false : z7, (i3 & 2097152) != 0 ? false : z8, (i3 & 4194304) != 0 ? null : str9);
        }

        public final boolean getActive() {
            return this.active;
        }

        public final VaultService getService() {
            return this.service;
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final View getView() {
            return this.view;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getHint() {
            return this.hint;
        }

        public final boolean getHighlight() {
            return this.highlight;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final String getError() {
            return this.error;
        }

        public final String getLoadUrl() {
            return this.loadUrl;
        }

        public final boolean getCanSaveLogin() {
            return this.canSaveLogin;
        }

        public final boolean getHandoff() {
            return this.handoff;
        }

        public final String getHandoffUrl() {
            return this.handoffUrl;
        }

        public final boolean getHandedOff() {
            return this.handedOff;
        }

        public final int getStepIndex() {
            return this.stepIndex;
        }

        public final String getStepLabel() {
            return this.stepLabel;
        }

        public final long getStepEndsAt() {
            return this.stepEndsAt;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final boolean getCollapsed() {
            return this.collapsed;
        }

        public final boolean getTookOver() {
            return this.tookOver;
        }

        public final boolean getPasteOpen() {
            return this.pasteOpen;
        }

        public final String getPasteMsg() {
            return this.pasteMsg;
        }
    }

    public final StateFlow<Host> getHost() {
        return host;
    }

    public final WebView getWeb$app_githubDebug() {
        return web;
    }

    public final void setWeb$app_githubDebug(WebView webView) {
        web = webView;
    }

    public final StateFlow<Integer> getWebGen() {
        return webGen;
    }

    public final StateFlow<WebView> getPopup() {
        return popup;
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result;", "", "<init>", "()V", "Key", "Cookies", "Failed", "Handoff", "Cancelled", "Lcom/openminis/app/mibot/vault/AutoKey$Result$Cancelled;", "Lcom/openminis/app/mibot/vault/AutoKey$Result$Cookies;", "Lcom/openminis/app/mibot/vault/AutoKey$Result$Failed;", "Lcom/openminis/app/mibot/vault/AutoKey$Result$Handoff;", "Lcom/openminis/app/mibot/vault/AutoKey$Result$Key;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Result {
        public static final int $stable = 0;

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: AutoKey.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result$Key;", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", "key", "", "via", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getVia", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Key extends Result {
            public static final int $stable = 0;
            private final String key;
            private final String via;

            public static /* synthetic */ Key copy$default(Key key, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = key.key;
                }
                if ((i & 2) != 0) {
                    str2 = key.via;
                }
                return key.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVia() {
                return this.via;
            }

            public final Key copy(String key, String via) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(via, "via");
                return new Key(key, via);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Key)) {
                    return false;
                }
                Key key = (Key) other;
                return Intrinsics.areEqual(this.key, key.key) && Intrinsics.areEqual(this.via, key.via);
            }

            public int hashCode() {
                return (this.key.hashCode() * 31) + this.via.hashCode();
            }

            public String toString() {
                return "Key(key=" + this.key + ", via=" + this.via + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Key(String key, String via) {
                super(null);
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(via, "via");
                this.key = key;
                this.via = via;
            }

            public final String getKey() {
                return this.key;
            }

            public final String getVia() {
                return this.via;
            }
        }

        private Result() {
        }

        /* JADX INFO: compiled from: AutoKey.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result$Cookies;", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", "cookie", "", "<init>", "(Ljava/lang/String;)V", "getCookie", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Cookies extends Result {
            public static final int $stable = 0;
            private final String cookie;

            public static /* synthetic */ Cookies copy$default(Cookies cookies, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cookies.cookie;
                }
                return cookies.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCookie() {
                return this.cookie;
            }

            public final Cookies copy(String cookie) {
                Intrinsics.checkNotNullParameter(cookie, "cookie");
                return new Cookies(cookie);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Cookies) && Intrinsics.areEqual(this.cookie, ((Cookies) other).cookie);
            }

            public int hashCode() {
                return this.cookie.hashCode();
            }

            public String toString() {
                return "Cookies(cookie=" + this.cookie + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Cookies(String cookie) {
                super(null);
                Intrinsics.checkNotNullParameter(cookie, "cookie");
                this.cookie = cookie;
            }

            public final String getCookie() {
                return this.cookie;
            }
        }

        /* JADX INFO: compiled from: AutoKey.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result$Failed;", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Result {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.reason;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Failed copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failed(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: AutoKey.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result$Handoff;", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Handoff extends Result {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Handoff copy$default(Handoff handoff, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = handoff.reason;
                }
                return handoff.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Handoff copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Handoff(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Handoff) && Intrinsics.areEqual(this.reason, ((Handoff) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Handoff(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Handoff(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: AutoKey.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Result$Cancelled;", "Lcom/openminis/app/mibot/vault/AutoKey$Result;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Cancelled extends Result {
            public static final int $stable = 0;
            public static final Cancelled INSTANCE = new Cancelled();

            private Cancelled() {
                super(null);
            }
        }
    }

    public final void userCancel() {
        cancelled = true;
    }

    public final void userCollapse(boolean on) {
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, on, false, false, null, 7864319, null));
    }

    public final void userTakeOver() {
        Host h = _host.getValue();
        if (h.getActive()) {
            MutableStateFlow<Host> mutableStateFlow = _host;
            View view = View.ASSIST;
            boolean z = h.getMode() == Mode.KEY;
            VaultService service = h.getService();
            String name = service != null ? service.getName() : null;
            if (name == null) {
                name = "";
            }
            mutableStateFlow.setValue(Host.copy$default(h, false, null, null, view, "你来操作 · " + name, h.getMode() == Mode.KEY ? "Omega 已停止自动点击。请在页面上新建并复制 Key（或粘贴到下面），出现后会自动读取并保存。点「继续自动」交还给 Omega。" : "Omega 已停止自动操作，请在页面上完成登录。", false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, true, z, null, 4718471, null));
        }
    }

    public final void userResume() {
        Host h = _host.getValue();
        if (h.getActive() && h.getTookOver()) {
            MutableStateFlow<Host> mutableStateFlow = _host;
            View view = View.WORKING;
            VaultService service = h.getService();
            String name = service != null ? service.getName() : null;
            if (name == null) {
                name = "";
            }
            mutableStateFlow.setValue(Host.copy$default(h, false, null, null, view, "连接 " + name, "", false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, null, 1048455, null));
        }
    }

    public final void userLater() {
        laterRequested = true;
    }

    public final void userOpenPaste() {
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, true, null, 6291455, null));
    }

    public final void userCopiedKey(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String txt = readClip(ctx);
        String str = txt;
        if (str == null || StringsKt.isBlank(str)) {
            _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, true, "读不到剪贴板（或是空的），请把 Key 粘贴到下面", 2097151, null));
            return;
        }
        if (!submit(txt, "clipboard", true)) {
            MutableStateFlow<Host> mutableStateFlow = _host;
            Host value = _host.getValue();
            VaultService service = _host.getValue().getService();
            String name = service != null ? service.getName() : null;
            if (name == null) {
                name = "";
            }
            mutableStateFlow.setValue(Host.copy$default(value, false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, true, "剪贴板里不是 " + name + " 的 Key，请重新复制，或粘贴到下面", 2097151, null));
        }
    }

    public final void userPaste(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!submit(text, "paste", true)) {
            MutableStateFlow<Host> mutableStateFlow = _host;
            Host value = _host.getValue();
            VaultService service = _host.getValue().getService();
            String name = service != null ? service.getName() : null;
            if (name == null) {
                name = "";
            }
            mutableStateFlow.setValue(Host.copy$default(value, false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, true, "这不像是 " + name + " 的 Key", 2097151, null));
        }
    }

    public final void onAppResume(Context ctx) {
        String it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Host h = _host.getValue();
        if (h.getActive() && h.getMode() == Mode.KEY && (it = readClip(ctx)) != null) {
            INSTANCE.submit(it, "clipboard-native", false);
        }
    }

    private final String readClip(Context ctx) {
        Object objM13175constructorimpl;
        ClipData clip;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            AutoKey autoKey = this;
            ClipboardManager cm = (ClipboardManager) ctx.getSystemService(ClipboardManager.class);
            if (cm == null || (clip = cm.getPrimaryClip()) == null || clip.getItemCount() < 1) {
                return null;
            }
            CharSequence charSequenceCoerceToText = clip.getItemAt(0).coerceToText(ctx);
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(charSequenceCoerceToText != null ? charSequenceCoerceToText.toString() : null);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    private final boolean submit(String text, String via, boolean explicit) {
        String str;
        boolean loose;
        String str2;
        KeyMatcher m = matcher;
        if (m == null) {
            return false;
        }
        String t = StringsKt.trim((CharSequence) text).toString();
        if ((t.length() == 0) || t.length() > 20000) {
            return false;
        }
        if (!explicit && Intrinsics.areEqual(t, clipAtStart)) {
            return false;
        }
        boolean ok = !m.findAll(t).isEmpty();
        if (!ok) {
            str = via;
            if (Intrinsics.areEqual(str, "paste") && KeyMatcher.INSTANCE.looksLikeToken(t)) {
                loose = true;
            }
            if (ok && !loose) {
                return false;
            }
            ConcurrentLinkedQueue<Pair<String, String>> concurrentLinkedQueue = direct;
            if (loose) {
                str2 = "paste-loose";
            } else {
                str2 = str;
            }
            concurrentLinkedQueue.add(TuplesKt.to(t, str2));
            if (explicit) {
                _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, "已读取 Key，正在保存…", 4194303, null));
            }
            return true;
        }
        str = via;
        loose = false;
        if (ok) {
        }
        ConcurrentLinkedQueue<Pair<String, String>> concurrentLinkedQueue2 = direct;
        if (loose) {
            str2 = "paste-loose";
        } else {
            str2 = str;
        }
        concurrentLinkedQueue2.add(TuplesKt.to(t, str2));
        if (explicit) {
            _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, "已读取 Key，正在保存…", 4194303, null));
        }
        return true;
    }

    public final void userSaveLogin() {
        saveLoginRequested = true;
    }

    public final void onProgress(int p) {
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, p, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, null, 8388351, null));
    }

    public final void onUrl(String u) {
        Intrinsics.checkNotNullParameter(u, "u");
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, u, 0, null, null, false, false, null, false, 0, null, 0L, null, false, false, false, null, 8388479, null));
    }

    public final void onPageError(String desc) {
        View view;
        String title;
        int i;
        Object obj;
        boolean z;
        VaultService vaultService;
        Mode mode;
        String str;
        boolean z2;
        String str2;
        int i2;
        String str3;
        boolean z3;
        boolean z4;
        String str4;
        boolean z5;
        int i3;
        String str5;
        long j;
        String str6;
        boolean z6;
        boolean z7;
        boolean z8;
        String str7;
        String str8;
        Host h = _host.getValue();
        MutableStateFlow<Host> mutableStateFlow = _host;
        if (desc == null) {
            i = 8388095;
            obj = null;
            z = false;
            vaultService = null;
            mode = null;
            view = null;
            title = null;
            str = null;
            z2 = false;
            str2 = null;
            i2 = 0;
            str8 = null;
            str3 = null;
            z3 = false;
            z4 = false;
            str4 = null;
            z5 = false;
            i3 = 0;
            str5 = null;
            j = 0;
            str6 = null;
            z6 = false;
            z7 = false;
            z8 = false;
            str7 = null;
        } else {
            view = h.getView() == View.WORKING ? View.ASSIST : h.getView();
            title = h.getView() == View.WORKING ? "页面没有打开" : h.getTitle();
            i = 8388071;
            obj = null;
            z = false;
            vaultService = null;
            mode = null;
            str = null;
            z2 = false;
            str2 = null;
            i2 = 0;
            str3 = null;
            z3 = false;
            z4 = false;
            str4 = null;
            z5 = false;
            i3 = 0;
            str5 = null;
            j = 0;
            str6 = null;
            z6 = false;
            z7 = false;
            z8 = false;
            str7 = null;
            str8 = desc;
        }
        mutableStateFlow.setValue(Host.copy$default(h, z, vaultService, mode, view, title, str, z2, str2, i2, str8, str3, z3, z4, str4, z5, i3, str5, j, str6, z6, z7, z8, str7, i, obj));
    }

    public final void onRendererGone(WebView v) {
        if (v != null && _popup.getValue() == v) {
            _popup.setValue(null);
        } else if (v == null || web == null || web == v) {
            web = null;
            _webGen.setValue(Integer.valueOf(_webGen.getValue().intValue() + 1));
        }
    }

    public final void onPopup(WebView child) {
        Intrinsics.checkNotNullParameter(child, "child");
        _popup.setValue(child);
        Host h = _host.getValue();
        if (!h.getActive() || h.getView() != View.WORKING) {
            return;
        }
        View view = View.VERIFY;
        VaultService service = h.getService();
        String name = service != null ? service.getName() : null;
        if (name == null) {
            name = "";
        }
        show$default(this, view, "登录窗口 · " + name, "网站打开了一个登录 / 授权窗口，请在里面完成；完成后窗口会自己关闭并继续", false, 8, null);
    }

    public final void onPopupClosed(WebView child) {
        if (child == null || _popup.getValue() == child) {
            _popup.setValue(null);
        }
    }

    public final void closePopup() {
        _popup.setValue(null);
    }

    public final void onGoogleLogin() {
        Host h = _host.getValue();
        if (!h.getActive() || h.getHandoff()) {
            return;
        }
        VaultService service = h.getService();
        String name = service != null ? service.getName() : null;
        if (name == null) {
            name = "";
        }
        String svc = name;
        MutableStateFlow<Host> mutableStateFlow = _host;
        View view = View.ASSIST;
        String svc2 = "Google 登录需要在浏览器完成 · " + svc;
        String str = h.getMode() == Mode.KEY ? "Google 不允许在 App 内置浏览器里登录（这是 Google 的安全规定，Omega 不会伪装绕过）。可以换用页面上的邮箱 / 其他登录方式；或点「用浏览器完成」在浏览器里登录并新建、复制 Key。浏览器的登录状态不会回到 Omega；回到 Omega 时会读取剪贴板，也可以点「我已复制 Key」或粘贴。" : "Google 不允许在 App 内置浏览器里登录。可以换用页面上的其他登录方式，或点「用浏览器完成」在浏览器里登录（登录状态不会回到 Omega）。";
        String handoffUrl = h.getHandoffUrl();
        if (StringsKt.isBlank(handoffUrl)) {
            handoffUrl = h.getLoadUrl();
        }
        String svc3 = str;
        mutableStateFlow.setValue(Host.copy$default(h, false, null, null, view, svc2, svc3, true, null, 0, null, null, false, true, handoffUrl, false, 0, null, 0L, null, false, false, false, null, 8376199, null));
    }

    public final void userHandoff(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Host h = _host.getValue();
        String handoffUrl = h.getHandoffUrl();
        if (StringsKt.isBlank(handoffUrl)) {
            String url = h.getUrl();
            if (StringsKt.isBlank(url)) {
                url = h.getLoadUrl();
            }
            handoffUrl = url;
        }
        ConnectUiKt.openInBrowser(ctx, handoffUrl);
        handoffRequested = true;
        if (h.getMode() == Mode.KEY) {
            MutableStateFlow<Host> mutableStateFlow = _host;
            View view = View.ASSIST;
            VaultService service = h.getService();
            String name = service != null ? service.getName() : null;
            if (name == null) {
                name = "";
            }
            mutableStateFlow.setValue(Host.copy$default(h, false, null, null, view, "在浏览器里完成 · " + name, "在浏览器里登录、新建并复制 Key，然后回到 Omega：会自动读取剪贴板；也可以点「我已复制 Key」或把 Key 粘贴到下面。", false, null, 0, null, null, false, false, null, true, 0, null, 0L, null, false, false, true, null, 6274951, null));
        }
    }

    public final void onPushed(String data) {
        String str = data;
        if ((str == null || StringsKt.isBlank(str)) || pushed.size() >= 200) {
            return;
        }
        pushed.add(data);
    }

    static /* synthetic */ void show$default(AutoKey autoKey, View view, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        autoKey.show(view, str, str2, z);
    }

    private final void show(View view, String title, String hint, boolean highlight) {
        Host h = _host.getValue();
        if (h.getTookOver() && view == View.WORKING) {
            return;
        }
        _host.setValue(Host.copy$default(h, false, null, null, view, title, hint, highlight, null, 0, null, null, false, view == View.WORKING ? false : h.getHandoff(), null, false, 0, null, 0L, null, false, false, h.getPasteOpen() || (view == View.ASSIST && h.getMode() == Mode.KEY), null, 6287239, null));
    }

    private final void publishStep(AkStep step, long since, Map<AkStep, Long> budgets) {
        Host h = _host.getValue();
        Long l = budgets.get(step);
        long ends = since + (l != null ? l.longValue() : step.getBudgetMs());
        if (h.getStepIndex() != step.getChecklist() || !Intrinsics.areEqual(h.getStepLabel(), step.getZh()) || h.getStepEndsAt() != ends) {
            _host.setValue(Host.copy$default(h, false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, step.getChecklist(), step.getZh(), ends, null, false, false, false, null, 8159231, null));
        }
    }

    private final Pair<ClipboardManager, ClipboardManager.OnPrimaryClipChangedListener> clipListener(final Context app) {
        Object objM13175constructorimpl;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            final AutoKey $this$clipListener_u24lambda_u247 = this;
            ClipboardManager cm = (ClipboardManager) app.getSystemService(ClipboardManager.class);
            if (cm == null) {
                return null;
            }
            ClipboardManager.OnPrimaryClipChangedListener l = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: com.openminis.app.mibot.vault.AutoKey$$ExternalSyntheticLambda2
                @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
                public final void onPrimaryClipChanged() {
                    AutoKey.clipListener$lambda$7$lambda$6(this.f$0, app);
                }
            };
            cm.addPrimaryClipChangedListener(l);
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(TuplesKt.to(cm, l));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Pair) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clipListener$lambda$7$lambda$6(AutoKey $this_runCatching, Context $app) {
        String it = $this_runCatching.readClip($app);
        if (it != null) {
            $this_runCatching.submit(it, "clipboard-native", false);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$awaitWeb$2, reason: invalid class name */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/webkit/WebView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey$awaitWeb$2", f = "AutoKey.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebView>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebView> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (AutoKey.INSTANCE.getWeb$app_githubDebug() == null) {
                this.label = 1;
                if (DelayKt.delay(150L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return AutoKey.INSTANCE.getWeb$app_githubDebug();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitWeb(long ms, Continuation<? super WebView> continuation) {
        WebView webView = web;
        return webView == null ? TimeoutKt.withTimeoutOrNull(ms, new AnonymousClass2(null), continuation) : webView;
    }

    static /* synthetic */ Object awaitWeb$default(AutoKey autoKey, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 15000;
        }
        return autoKey.awaitWeb(j, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.AutoKey$eval$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.AutoKey$eval$2", f = "AutoKey.kt", i = {0}, l = {660}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    static final class C16332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $js;
        final /* synthetic */ WebView $w;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16332(WebView webView, String str, Continuation<? super C16332> continuation) {
            super(2, continuation);
            this.$w = webView;
            this.$js = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16332 c16332 = new C16332(this.$w, this.$js, continuation);
            c16332.L$0 = obj;
            return c16332;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C16332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$withTimeoutOrNull = (CoroutineScope) this.L$0;
                    WebView webView = this.$w;
                    String str = this.$js;
                    this.L$0 = $this$withTimeoutOrNull;
                    this.L$1 = webView;
                    this.L$2 = str;
                    this.label = 1;
                    C16332 uCont$iv = this;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    final CancellableContinuationImpl c = cancellable$iv;
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                        webView.evaluateJavascript(str, new ValueCallback() { // from class: com.openminis.app.mibot.vault.AutoKey$eval$2$1$1$1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(String raw) {
                                if (c.isActive()) {
                                    CancellableContinuation<String> cancellableContinuation = c;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(raw));
                                }
                            }
                        });
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null && c.isActive()) {
                        kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                        c.resumeWith(kotlin.Result.m13175constructorimpl(null));
                    }
                    Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    return result == coroutine_suspended ? coroutine_suspended : result;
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
    public final Object eval(WebView w, String js, Continuation<? super JSONObject> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        Object objM13175constructorimpl;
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
                C16332 c16332 = new C16332(w, js, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(AndroidScreen.SPILL_WINDOW_MS, c16332, anonymousClass1);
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
        String raw = (String) objWithTimeoutOrNull;
        if (raw == null) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new JSONObject(new JSONArray("[" + raw + "]").getString(0)));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JSONObject) (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final void load(WebView w, String url) {
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, url, false, false, null, false, 0, null, 0L, null, false, false, false, null, 8387071, null));
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            AutoKey autoKey = this;
            WebSettings settings = w.getSettings();
            Context context = w.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            try {
                settings.setUserAgentString(ConnectUiKt.uaFor(context, url));
                kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        w.loadUrl(url);
    }

    private final long now() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Attached;", "", "script", "Landroidx/webkit/ScriptHandler;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "<init>", "(Landroidx/webkit/ScriptHandler;Z)V", "getScript", "()Landroidx/webkit/ScriptHandler;", "getListener", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Attached {
        private final boolean listener;
        private final ScriptHandler script;

        public Attached(ScriptHandler script, boolean listener) {
            this.script = script;
            this.listener = listener;
        }

        public final boolean getListener() {
            return this.listener;
        }

        public final ScriptHandler getScript() {
            return this.script;
        }
    }

    private final Attached attach(WebView w, String keyRegex) {
        ScriptHandler scriptHandlerAddDocumentStartJavaScript = null;
        boolean li = false;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            final AutoKey $this$attach_u24lambda_u2412 = this;
            if (WebViewFeature.isFeatureSupported("WEB_MESSAGE_LISTENER")) {
                WebViewCompat.addWebMessageListener(w, "mibotKey", SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES), new WebViewCompat.WebMessageListener() { // from class: com.openminis.app.mibot.vault.AutoKey$$ExternalSyntheticLambda0
                    @Override // androidx.webkit.WebViewCompat.WebMessageListener
                    public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
                        AutoKey.attach$lambda$12$lambda$11(this.f$0, webView, webMessageCompat, uri, z, javaScriptReplyProxy);
                    }
                });
                li = true;
            }
            scriptHandlerAddDocumentStartJavaScript = WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT) ? WebViewCompat.addDocumentStartJavaScript(w, AutoKeyJs.INSTANCE.capture(keyRegex), SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES)) : null;
            kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return new Attached(scriptHandlerAddDocumentStartJavaScript, li);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$12$lambda$11(AutoKey $this_runCatching, WebView webView, WebMessageCompat msg, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter(webView, "<unused var>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        Intrinsics.checkNotNullParameter(javaScriptReplyProxy, "<unused var>");
        $this_runCatching.onPushed(msg.getData());
    }

    private final void detach(WebView w, Attached a) {
        Unit unit;
        if (a == null) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            AutoKey autoKey = this;
            ScriptHandler script = a.getScript();
            if (script != null) {
                script.remove();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (a.getListener() && w != null) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                AutoKey autoKey2 = this;
                WebViewCompat.removeWebMessageListener(w, "mibotKey");
                kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.INSTANCE;
                kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    public final Pair<String, String> savedLogin(Context ctx, VaultService s) {
        Regex rx;
        Object element$iv;
        String pass;
        boolean z;
        boolean z2;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        String it = s.getKeyRegex();
        if (it != null) {
            AutoKey autoKey = INSTANCE;
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(new Regex(it));
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            rx = (Regex) objM13175constructorimpl;
        } else {
            rx = null;
        }
        Iterable $this$firstOrNull$iv = VaultStore.INSTANCE.entries(ctx).getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (it2.hasNext()) {
                element$iv = it2.next();
                VaultEntry e = (VaultEntry) element$iv;
                z = false;
                if ((Intrinsics.areEqual(e.getServiceId(), s.getId()) || s.matchesSite(e.getSite())) && !StringsKt.isBlank(e.getUsername()) && e.getHasSecret()) {
                    if (Intrinsics.areEqual(e.getKind(), HintConstants.AUTOFILL_HINT_PASSWORD)) {
                        z = true;
                    } else if (e.getKind() == null) {
                        String sec = VaultStore.INSTANCE.revealSecret$app_githubDebug(ctx, e);
                        if (sec == null) {
                            z2 = false;
                        } else {
                            if (sec.length() < 64 && (rx == null || !rx.matches(sec))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            z = true;
                        }
                    }
                }
            } else {
                element$iv = null;
                break;
            }
        } while (!z);
        VaultEntry e2 = (VaultEntry) element$iv;
        if (e2 == null || (pass = VaultStore.INSTANCE.revealSecret$app_githubDebug(ctx, e2)) == null) {
            return null;
        }
        return TuplesKt.to(e2.getUsername(), pass);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 9 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:876:0x3d42
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.Object fetchKey(android.content.Context r244, com.openminis.app.mibot.vault.VaultService r245, com.openminis.app.mibot.vault.KeyRecipes.Recipe r246, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r247, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.vault.AutoKey.Result> r248) {
        /*
            Method dump skipped, instruction units count: 19670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.vault.AutoKey.fetchKey(android.content.Context, com.openminis.app.mibot.vault.VaultService, com.openminis.app.mibot.vault.KeyRecipes$Recipe, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void fetchKey$say(Function1<? super String, Unit> function1, String m) {
        if (Intrinsics.areEqual(_host.getValue().getDetail(), m)) {
            return;
        }
        function1.invoke(m);
        _host.setValue(Host.copy$default(_host.getValue(), false, null, null, null, null, null, false, null, 0, null, null, false, false, null, false, 0, null, 0L, m, false, false, false, null, 8126463, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result.Handoff fetchKey$lambda$19(Context $app, KeyRecipes.Recipe $r) {
        return new Result.Handoff(INSTANCE.tc($app, "去浏览器在 " + INSTANCE.hostOf($r.getStart()) + " 新建并复制 Key，回到 Omega 粘贴或在台账里添加", "Create and copy a key at " + INSTANCE.hostOf($r.getStart()) + ", then paste it in Omega"));
    }

    private final Candidates.C drainDirect(Candidates cands) {
        Object maxElem$iv;
        while (true) {
            Pair<String, String> pairPoll = direct.poll();
            if (pairPoll == null) {
                break;
            }
            String t = pairPoll.component1();
            String via = pairPoll.component2();
            if (Intrinsics.areEqual(via, "paste-loose")) {
                Boolean.valueOf(cands.offerLoose(t, "paste", now()));
            } else {
                cands.offer(t, via, now());
            }
        }
        Iterable $this$filter$iv = cands.all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Candidates.C it = (Candidates.C) element$iv$iv;
            if (Candidates.INSTANCE.getDIRECT().contains(it.getVia())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Candidates.C it2 = (Candidates.C) maxElem$iv;
                long maxValue$iv = it2.getFirstSeen();
                do {
                    Object e$iv = iterator$iv.next();
                    Candidates.C it3 = (Candidates.C) e$iv;
                    long v$iv = it3.getFirstSeen();
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            maxElem$iv = null;
        }
        return (Candidates.C) maxElem$iv;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0400 A[Catch: all -> 0x047c, TryCatch #15 {all -> 0x047c, blocks: (B:94:0x03f0, B:99:0x03fc, B:100:0x0400, B:103:0x0422), top: B:204:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0422 A[Catch: all -> 0x047c, TRY_LEAVE, TryCatch #15 {all -> 0x047c, blocks: (B:94:0x03f0, B:99:0x03fc, B:100:0x0400, B:103:0x0422), top: B:204:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0459 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x045a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0483  */
    /* JADX WARN: Code duplicated, block: B:115:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:127:0x050b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0514  */
    /* JADX WARN: Code duplicated, block: B:134:0x051d A[Catch: all -> 0x0504, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0504, blocks: (B:118:0x04ac, B:120:0x04b0, B:122:0x04c1, B:121:0x04b9, B:129:0x050f, B:134:0x051d), top: B:181:0x050f }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0528 A[Catch: all -> 0x0632, TRY_ENTER, TryCatch #8 {all -> 0x0632, blocks: (B:116:0x04a2, B:132:0x0515, B:136:0x0528, B:138:0x0536, B:140:0x053e), top: B:190:0x04a2 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0536 A[Catch: all -> 0x0632, TryCatch #8 {all -> 0x0632, blocks: (B:116:0x04a2, B:132:0x0515, B:136:0x0528, B:138:0x0536, B:140:0x053e), top: B:190:0x04a2 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x059e  */
    /* JADX WARN: Code duplicated, block: B:147:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:150:0x05b5 A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:146:0x05a7, B:148:0x05ad, B:150:0x05b5, B:155:0x05c2, B:159:0x05ca, B:142:0x0550), top: B:184:0x05a7 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:155:0x05c2 A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:146:0x05a7, B:148:0x05ad, B:150:0x05b5, B:155:0x05c2, B:159:0x05ca, B:142:0x0550), top: B:184:0x05a7 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:159:0x05ca A[Catch: all -> 0x062b, TRY_LEAVE, TryCatch #3 {all -> 0x062b, blocks: (B:146:0x05a7, B:148:0x05ad, B:150:0x05b5, B:155:0x05c2, B:159:0x05ca, B:142:0x0550), top: B:184:0x05a7 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x061c  */
    /* JADX WARN: Code duplicated, block: B:181:0x050f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x05a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0312 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0222 A[Catch: all -> 0x0649, TRY_ENTER, TryCatch #2 {all -> 0x0649, blocks: (B:41:0x01dd, B:43:0x01e1, B:46:0x0222, B:48:0x0226, B:51:0x0272, B:53:0x027f, B:56:0x02cb), top: B:183:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0272 A[Catch: all -> 0x0649, TRY_ENTER, TryCatch #2 {all -> 0x0649, blocks: (B:41:0x01dd, B:43:0x01e1, B:46:0x0222, B:48:0x0226, B:51:0x0272, B:53:0x027f, B:56:0x02cb), top: B:183:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:53:0x027f A[Catch: all -> 0x0649, TRY_LEAVE, TryCatch #2 {all -> 0x0649, blocks: (B:41:0x01dd, B:43:0x01e1, B:46:0x0222, B:48:0x0226, B:51:0x0272, B:53:0x027f, B:56:0x02cb), top: B:183:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:56:0x02cb A[Catch: all -> 0x0649, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0649, blocks: (B:41:0x01dd, B:43:0x01e1, B:46:0x0222, B:48:0x0226, B:51:0x0272, B:53:0x027f, B:56:0x02cb), top: B:183:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:58:0x02e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x02f9 A[Catch: all -> 0x0641, TRY_LEAVE, TryCatch #0 {all -> 0x0641, blocks: (B:60:0x02f5, B:62:0x02f9, B:69:0x0359), top: B:179:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0359 A[Catch: all -> 0x0641, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0641, blocks: (B:60:0x02f5, B:62:0x02f9, B:69:0x0359), top: B:179:0x02f5 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0382  */
    /* JADX WARN: Code duplicated, block: B:79:0x038b A[Catch: all -> 0x063b, TRY_LEAVE, TryCatch #13 {all -> 0x063b, blocks: (B:73:0x0377, B:77:0x0387, B:79:0x038b), top: B:200:0x0377 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x03cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:96:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:97:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x03fc A[Catch: all -> 0x047c, TryCatch #15 {all -> 0x047c, blocks: (B:94:0x03f0, B:99:0x03fc, B:100:0x0400, B:103:0x0422), top: B:204:0x03f0 }] */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00b0: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('this' com.openminis.app.mibot.vault.AutoKey)]), block:B:22:0x00af */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x045a -> B:198:0x0465). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0483 -> B:114:0x049f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object webLogin(android.content.Context r55, com.openminis.app.mibot.vault.VaultService r56, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.vault.AutoKey.Result> r57) {
        /*
            Method dump skipped, instruction units count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.vault.AutoKey.webLogin(android.content.Context, com.openminis.app.mibot.vault.VaultService, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/vault/AutoKey$Probe;", "", "ok", "", "detail", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getOk", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDetail", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/openminis/app/mibot/vault/AutoKey$Probe;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Probe {
        public static final int $stable = 0;
        private final String detail;
        private final Boolean ok;

        public static /* synthetic */ Probe copy$default(Probe probe, Boolean bool, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = probe.ok;
            }
            if ((i & 2) != 0) {
                str = probe.detail;
            }
            return probe.copy(bool, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Probe copy(Boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Probe(ok, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Probe)) {
                return false;
            }
            Probe probe = (Probe) other;
            return Intrinsics.areEqual(this.ok, probe.ok) && Intrinsics.areEqual(this.detail, probe.detail);
        }

        public int hashCode() {
            return ((this.ok == null ? 0 : this.ok.hashCode()) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Probe(ok=" + this.ok + ", detail=" + this.detail + ")";
        }

        public Probe(Boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.ok = ok;
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final Boolean getOk() {
            return this.ok;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object probe(VaultService s, String key, Continuation<? super Probe> continuation) {
        C16351 c16351;
        Object objRequest;
        if (continuation instanceof C16351) {
            c16351 = (C16351) continuation;
            if ((c16351.label & Integer.MIN_VALUE) != 0) {
                c16351.label -= Integer.MIN_VALUE;
            } else {
                c16351 = new C16351(continuation);
            }
        } else {
            c16351 = new C16351(continuation);
        }
        Object $result = c16351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16351.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (Intrinsics.areEqual(s.getId(), AutoKeyDemo.ID) && AutoKeyDemo.INSTANCE.getEnabled()) {
                    return new Probe(Boxing.boxBoolean(true), "演示探测通过（本机）");
                }
                String url = s.getProbeUrl();
                if (url == null) {
                    return new Probe(null, "该服务没有探测接口");
                }
                Map headers = MapsKt.mutableMapOf(TuplesKt.to(s.getProbeHeader(), s.getProbePrefix() + key));
                if (Intrinsics.areEqual(s.getId(), "claude")) {
                    headers.put("anthropic-version", "2023-06-01");
                }
                GatewayNet gatewayNet = GatewayNet.INSTANCE;
                c16351.label = 1;
                objRequest = gatewayNet.request(null, url, (40 & 4) != 0 ? ShareTarget.METHOD_GET : null, (40 & 8) != 0 ? MapsKt.emptyMap() : headers, (40 & 16) != 0 ? null : null, (40 & 32) != 0 ? false : false, c16351);
                if (objRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objRequest = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GatewayNet.Outcome o = (GatewayNet.Outcome) objRequest;
        switch (WhenMappings.$EnumSwitchMapping$2[o.getKind().ordinal()]) {
            case 1:
                return new Probe(Boxing.boxBoolean(r12), "探测通过 · " + o.getLatencyMs() + "ms");
            case 2:
                return new Probe(Boxing.boxBoolean(false), "Key 被拒绝（" + StringsKt.take(o.getDetail(), 60) + "）");
            case 3:
                return new Probe(Boxing.boxBoolean(true), "Key 有效 · 余额不足");
            default:
                return new Probe(null, "未能验证：" + StringsKt.take(o.getDetail(), 80));
        }
    }

    private final String hostOf(String u) {
        Object objM13175constructorimpl;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            AutoKey autoKey = this;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Uri.parse(u).getHost());
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str = (String) objM13175constructorimpl;
        return str == null ? u : str;
    }

    private final String tc(Context ctx, String zh, String en) {
        return LangKt.tc(ctx, zh, en);
    }
}
