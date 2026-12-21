package com.openminis.app.mibot.vault;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.webkit.CookieManager;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.AccountType;
import com.google.common.net.HttpHeaders;
import com.mibot.core.agent.Conversation;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.BuildConfig;
import com.openminis.app.auth.OAuthCallbackServer;
import com.openminis.app.auth.OAuthForegroundGate;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultConnect.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005MNOPQB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u0011J0\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0010\u001a\u00020\u00112\u001a\b\u0002\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f0\rJ\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005J4\u0010,\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00112\u001a\u0010-\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f0\r2\b\b\u0002\u0010.\u001a\u00020/J\u001e\u00100\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u00102\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u00103\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005J\u000e\u00104\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005J\u0006\u00105\u001a\u00020*J$\u00106\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00052\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b08H\u0002J\u0010\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020\u0011H\u0002J\u001e\u0010<\u001a\u00020*2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010>J\u001e\u0010?\u001a\u00020*2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010>J\u000e\u0010@\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u000bJ2\u0010A\u001a\u00020B2\u0006\u0010:\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u0005H\u0002J\u0016\u0010F\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010GJ\u0018\u0010H\u001a\u0004\u0018\u00010\u00052\u0006\u00101\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u0005J \u0010J\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001a¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001c\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect;", "", "<init>", "()V", "TAG", "", "accountTypes", "", "browserHasLogin", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", "SESSION_HINTS", "", "systemAccounts", "Lkotlin/Pair;", "ctx", "Landroid/content/Context;", "discover", "Lcom/openminis/app/mibot/vault/VaultConnect$Candidate;", "extraAccounts", "installed", "pm", "Landroid/content/pm/PackageManager;", "pkg", "_tasks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/mibot/vault/VaultConnect$Task;", "tasks", "Lkotlinx/coroutines/flow/StateFlow;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "runner", "Lkotlinx/coroutines/Job;", "sheet", "getSheet", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "appLaunch", "", "requestSheet", "", "id", "enqueue", "items", "mode", "Lcom/openminis/app/mibot/vault/VaultConnect$Mode;", "openApp", "s", "returnedFromApp", "retry", "skip", "clearFinished", "update", "f", "Lkotlin/Function1;", "ensureRunning", KnowledgeIndex.APP, "TASK_TIMEOUT_MS", "runOne", "t", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/VaultConnect$Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runOneBounded", "cookiesFor", "save", "Lcom/openminis/app/mibot/vault/VaultEntry;", HintConstants.AUTOFILL_HINT_USERNAME, "secret", "kind", "openRouterPkce", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findKey", "pageText", "tc", "zh", "en", "Source", "Candidate", "Phase", "Mode", "Task", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultConnect {
    private static final String TAG = "MibotConnect";
    private static final long TASK_TIMEOUT_MS = 960000;
    private static volatile Pair<String, Long> appLaunch;
    private static Job runner;
    public static final VaultConnect INSTANCE = new VaultConnect();
    private static final Map<String, String> accountTypes = MapsKt.mapOf(TuplesKt.to(AccountType.GOOGLE, "google"), TuplesKt.to("com.microsoft.workaccount", "outlook"), TuplesKt.to("com.microsoft.office.outlook.USER_ACCOUNT", "outlook"), TuplesKt.to("com.github", BuildConfig.FLAVOR), TuplesKt.to("org.telegram.messenger", "telegram"), TuplesKt.to("com.twitter.android.auth.login", "x"), TuplesKt.to("com.dropbox.android.account", "dropbox"), TuplesKt.to("com.tencent.mm.account", "wechat"), TuplesKt.to("com.tencent.mobileqq.account", "qq"));
    private static final List<String> SESSION_HINTS = CollectionsKt.listOf((Object[]) new String[]{"session", "sess", HelperHandoff.KEY_TOKEN, "auth", "sid", "_u", "login", "jwt", HelperHandoff.KEY_UID, "ssid", "passport"});
    private static final MutableStateFlow<List<Task>> _tasks = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<Task>> tasks = FlowKt.asStateFlow(_tasks);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private static final MutableStateFlow<String> sheet = StateFlowKt.MutableStateFlow(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect", f = "VaultConnect.kt", i = {0, 0, 1, 1}, l = {327, 346, 347}, m = "openRouterPkce", n = {"verifier", "server", "verifier", "code"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C16421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16421(Continuation<? super C16421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultConnect.this.openRouterPkce(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConnect$runOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect", f = "VaultConnect.kt", i = {0, 0, 0}, l = {215}, m = "runOne", n = {"this", KnowledgeIndex.APP, "s"}, s = {"L$0", "L$1", "L$2"})
    static final class C16431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16431(Continuation<? super C16431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultConnect.this.runOne(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConnect$runOneBounded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect", f = "VaultConnect.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7}, l = {242, 248, 250, 257, 270, 278, 281, 282}, m = "runOneBounded", n = {"this", KnowledgeIndex.APP, "t", "s", "this", KnowledgeIndex.APP, "t", "s", "this", KnowledgeIndex.APP, "t", "s", "this", KnowledgeIndex.APP, "t", "s", "this", KnowledgeIndex.APP, "s", "via", "entry", "this", "s", "this", KnowledgeIndex.APP, "s", "kind", "entry", "this", KnowledgeIndex.APP, "s", "kind", "entry", "st"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C16441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16441(Continuation<? super C16441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultConnect.this.runOneBounded(null, null, this);
        }
    }

    private VaultConnect() {
    }

    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect$Source;", "", "<init>", "(Ljava/lang/String;I)V", "APP", "SYSTEM_ACCOUNT", "BROWSER", "CATALOG", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Source {
        APP,
        SYSTEM_ACCOUNT,
        BROWSER,
        CATALOG;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect$Candidate;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", "sources", "", "Lcom/openminis/app/mibot/vault/VaultConnect$Source;", HintConstants.AUTOFILL_HINT_USERNAME, "", "<init>", "(Lcom/openminis/app/mibot/vault/VaultService;Ljava/util/Set;Ljava/lang/String;)V", "getService", "()Lcom/openminis/app/mibot/vault/VaultService;", "getSources", "()Ljava/util/Set;", "getUsername", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Candidate {
        public static final int $stable = 8;
        private final VaultService service;
        private final Set<Source> sources;
        private final String username;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Candidate copy$default(Candidate candidate, VaultService vaultService, Set set, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                vaultService = candidate.service;
            }
            if ((i & 2) != 0) {
                set = candidate.sources;
            }
            if ((i & 4) != 0) {
                str = candidate.username;
            }
            return candidate.copy(vaultService, set, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VaultService getService() {
            return this.service;
        }

        public final Set<Source> component2() {
            return this.sources;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        public final Candidate copy(VaultService service, Set<? extends Source> sources, String username) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(sources, "sources");
            return new Candidate(service, sources, username);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.service, candidate.service) && Intrinsics.areEqual(this.sources, candidate.sources) && Intrinsics.areEqual(this.username, candidate.username);
        }

        public int hashCode() {
            return (((this.service.hashCode() * 31) + this.sources.hashCode()) * 31) + (this.username == null ? 0 : this.username.hashCode());
        }

        public String toString() {
            return "Candidate(service=" + this.service + ", sources=" + this.sources + ", username=" + this.username + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Candidate(VaultService service, Set<? extends Source> sources, String username) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(sources, "sources");
            this.service = service;
            this.sources = sources;
            this.username = username;
        }

        public /* synthetic */ Candidate(VaultService vaultService, Set set, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(vaultService, set, (i & 4) != 0 ? null : str);
        }

        public final VaultService getService() {
            return this.service;
        }

        public final Set<Source> getSources() {
            return this.sources;
        }

        public final String getUsername() {
            return this.username;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011f A[LOOP:0: B:19:0x004c->B:60:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x011d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final boolean browserHasLogin(VaultService service) {
        Object objM13175constructorimpl;
        CookieManager cookieManager;
        ?? r13;
        boolean z;
        boolean z2;
        ?? r15;
        Intrinsics.checkNotNullParameter(service, "service");
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultConnect vaultConnect = this;
            objM13175constructorimpl = Result.m13175constructorimpl(CookieManager.getInstance());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        CookieManager cookieManager2 = (CookieManager) objM13175constructorimpl;
        ?? r2 = 0;
        if (cookieManager2 == null) {
            return false;
        }
        List<String> domains = service.getDomains();
        if ((domains instanceof Collection) && domains.isEmpty()) {
            return false;
        }
        Iterator it = domains.iterator();
        while (it.hasNext()) {
            String cookie = cookieManager2.getCookie("https://" + ((String) it.next()));
            if (cookie == null) {
                cookie = "";
            }
            char[] cArr = new char[1];
            cArr[r2] = ';';
            List listSplit$default = StringsKt.split$default((CharSequence) cookie, cArr, false, 0, 6, (Object) null);
            if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                cookieManager = cookieManager2;
                r13 = r2;
            } else {
                int i = 0;
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    cookieManager2 = cookieManager2;
                    if (StringsKt.contains$default((CharSequence) it2.next(), '=', (boolean) r2, 2, obj)) {
                        i++;
                        if (i < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                cookieManager = cookieManager2;
                r13 = i;
            }
            if (r13 >= 2) {
                List<String> list = SESSION_HINTS;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = true;
                            r15 = 0;
                            break;
                        }
                        z = true;
                        if (StringsKt.contains((CharSequence) cookie, (CharSequence) it3.next(), true)) {
                            r15 = 1;
                            break;
                        }
                    }
                } else {
                    r15 = r2;
                    z = true;
                }
                z2 = r15 != 0 ? z : false;
                if (z2) {
                    return z;
                }
                cookieManager2 = cookieManager;
                r2 = 0;
                obj = null;
            } else {
                z = true;
            }
            if (z2) {
                return z;
            }
            cookieManager2 = cookieManager;
            r2 = 0;
            obj = null;
        }
        return false;
    }

    public final List<Pair<String, String>> systemAccounts(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultConnect vaultConnect = this;
            Object[] accounts = AccountManager.get(ctx).getAccounts();
            Intrinsics.checkNotNullExpressionValue(accounts, "getAccounts(...)");
            Object[] $this$map$iv = accounts;
            Collection destination$iv$iv = new ArrayList($this$map$iv.length);
            for (Object item$iv$iv : $this$map$iv) {
                Account it = (Account) item$iv$iv;
                destination$iv$iv.add(TuplesKt.to(it.type, it.name));
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return (List) objM13175constructorimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List discover$default(VaultConnect vaultConnect, Context context, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return vaultConnect.discover(context, list);
    }

    public final List<Candidate> discover(Context ctx, List<Pair<String, String>> extraAccounts) {
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(extraAccounts, "extraAccounts");
        List<VaultService> listAll = VaultServices.INSTANCE.all(ctx);
        Iterable $this$mapNotNull$iv = VaultServices.INSTANCE.groups(ctx, VaultStore.INSTANCE.entries(ctx).getValue());
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            VaultServices.Group it = (VaultServices.Group) element$iv$iv$iv;
            VaultService service = it.getService();
            String id = service != null ? service.getId() : null;
            if (id != null) {
                destination$iv$iv.add(id);
            }
        }
        Set connected = CollectionsKt.toSet((List) destination$iv$iv);
        Set<String> setIgnored = VaultServices.INSTANCE.ignored(ctx);
        PackageManager pm = ctx.getPackageManager();
        HashMap users = new HashMap();
        for (Pair pair : CollectionsKt.plus((Collection) systemAccounts(ctx), (Iterable) extraAccounts)) {
            String type = (String) pair.component1();
            String name = (String) pair.component2();
            String id2 = accountTypes.get(type);
            if (id2 != null) {
                users.putIfAbsent(id2, name);
                if (Intrinsics.areEqual(id2, "google")) {
                    users.putIfAbsent("gmail", name);
                }
            }
        }
        List out = new ArrayList();
        for (VaultService s : listAll) {
            if (!connected.contains(s.getId()) && !setIgnored.contains(s.getId())) {
                Set src = new LinkedHashSet();
                Iterable $this$any$iv = s.getPackages();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        String it3 = (String) element$iv;
                        VaultConnect vaultConnect = INSTANCE;
                        Intrinsics.checkNotNull(pm);
                        if (vaultConnect.installed(pm, it3)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    src.add(Source.APP);
                }
                if (users.containsKey(s.getId())) {
                    src.add(Source.SYSTEM_ACCOUNT);
                }
                if (browserHasLogin(s)) {
                    src.add(Source.BROWSER);
                }
                if (!src.isEmpty()) {
                    out.add(new Candidate(s, src, (String) users.get(s.getId())));
                }
            }
        }
        List $this$sortedByDescending$iv = out;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.mibot.vault.VaultConnect$discover$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                VaultConnect.Candidate c = (VaultConnect.Candidate) t2;
                VaultConnect.Candidate c2 = (VaultConnect.Candidate) t;
                return ComparisonsKt.compareValues(Integer.valueOf((c.getSources().size() * 10) + (Intrinsics.areEqual(c.getService().getCat(), FolderEntity.ORIGIN_AI) ? 5 : 0)), Integer.valueOf((c2.getSources().size() * 10) + (Intrinsics.areEqual(c2.getService().getCat(), FolderEntity.ORIGIN_AI) ? 5 : 0)));
            }
        });
    }

    private final boolean installed(PackageManager pm, String pkg) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultConnect vaultConnect = this;
            if (Build.VERSION.SDK_INT >= 33) {
                pm.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(0L));
            } else {
                pm.getPackageInfo(pkg, 0);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "CONNECTING", "NEEDS_YOU", "CONNECTED", "UNVERIFIED", "IN_APP", "FAILED", "SKIPPED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        WAITING,
        CONNECTING,
        NEEDS_YOU,
        CONNECTED,
        UNVERIFIED,
        IN_APP,
        FAILED,
        SKIPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "WEB", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        AUTO,
        WEB;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JS\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConnect$Task;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", HintConstants.AUTOFILL_HINT_USERNAME, "", "phase", "Lcom/openminis/app/mibot/vault/VaultConnect$Phase;", "detail", "entryId", "mode", "Lcom/openminis/app/mibot/vault/VaultConnect$Mode;", "autoKey", "", "<init>", "(Lcom/openminis/app/mibot/vault/VaultService;Ljava/lang/String;Lcom/openminis/app/mibot/vault/VaultConnect$Phase;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/vault/VaultConnect$Mode;Z)V", "getService", "()Lcom/openminis/app/mibot/vault/VaultService;", "getUsername", "()Ljava/lang/String;", "getPhase", "()Lcom/openminis/app/mibot/vault/VaultConnect$Phase;", "getDetail", "getEntryId", "getMode", "()Lcom/openminis/app/mibot/vault/VaultConnect$Mode;", "getAutoKey", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Task {
        public static final int $stable = 8;
        private final boolean autoKey;
        private final String detail;
        private final String entryId;
        private final Mode mode;
        private final Phase phase;
        private final VaultService service;
        private final String username;

        public static /* synthetic */ Task copy$default(Task task, VaultService vaultService, String str, Phase phase, String str2, String str3, Mode mode, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                vaultService = task.service;
            }
            if ((i & 2) != 0) {
                str = task.username;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                phase = task.phase;
            }
            Phase phase2 = phase;
            if ((i & 8) != 0) {
                str2 = task.detail;
            }
            String str5 = str2;
            if ((i & 16) != 0) {
                str3 = task.entryId;
            }
            String str6 = str3;
            if ((i & 32) != 0) {
                mode = task.mode;
            }
            Mode mode2 = mode;
            if ((i & 64) != 0) {
                z = task.autoKey;
            }
            return task.copy(vaultService, str4, phase2, str5, str6, mode2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VaultService getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Phase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAutoKey() {
            return this.autoKey;
        }

        public final Task copy(VaultService service, String username, Phase phase, String detail, String entryId, Mode mode, boolean autoKey) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(phase, "phase");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Task(service, username, phase, detail, entryId, mode, autoKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return Intrinsics.areEqual(this.service, task.service) && Intrinsics.areEqual(this.username, task.username) && this.phase == task.phase && Intrinsics.areEqual(this.detail, task.detail) && Intrinsics.areEqual(this.entryId, task.entryId) && this.mode == task.mode && this.autoKey == task.autoKey;
        }

        public int hashCode() {
            return (((((((((((this.service.hashCode() * 31) + (this.username == null ? 0 : this.username.hashCode())) * 31) + this.phase.hashCode()) * 31) + this.detail.hashCode()) * 31) + (this.entryId != null ? this.entryId.hashCode() : 0)) * 31) + this.mode.hashCode()) * 31) + Boolean.hashCode(this.autoKey);
        }

        public String toString() {
            return "Task(service=" + this.service + ", username=" + this.username + ", phase=" + this.phase + ", detail=" + this.detail + ", entryId=" + this.entryId + ", mode=" + this.mode + ", autoKey=" + this.autoKey + ")";
        }

        public Task(VaultService service, String username, Phase phase, String detail, String entryId, Mode mode, boolean autoKey) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(phase, "phase");
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.service = service;
            this.username = username;
            this.phase = phase;
            this.detail = detail;
            this.entryId = entryId;
            this.mode = mode;
            this.autoKey = autoKey;
        }

        public /* synthetic */ Task(VaultService vaultService, String str, Phase phase, String str2, String str3, Mode mode, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(vaultService, (i & 2) != 0 ? null : str, (i & 4) != 0 ? Phase.WAITING : phase, (i & 8) != 0 ? "" : str2, (i & 16) == 0 ? str3 : null, (i & 32) != 0 ? Mode.AUTO : mode, (i & 64) != 0 ? false : z);
        }

        public final VaultService getService() {
            return this.service;
        }

        public final String getUsername() {
            return this.username;
        }

        public final Phase getPhase() {
            return this.phase;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getEntryId() {
            return this.entryId;
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final boolean getAutoKey() {
            return this.autoKey;
        }
    }

    public final StateFlow<List<Task>> getTasks() {
        return tasks;
    }

    public final MutableStateFlow<String> getSheet() {
        return sheet;
    }

    public final void requestSheet(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        sheet.setValue(id);
    }

    public static /* synthetic */ void enqueue$default(VaultConnect vaultConnect, Context context, List list, Mode mode, int i, Object obj) {
        if ((i & 4) != 0) {
            mode = Mode.AUTO;
        }
        vaultConnect.enqueue(context, list, mode);
    }

    public final void enqueue(Context ctx, List<Pair<VaultService, String>> items, Mode mode) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<Task> mutableList = CollectionsKt.toMutableList((Collection) _tasks.getValue());
        for (Pair<VaultService, String> pair : items) {
            VaultService s = pair.component1();
            String u = pair.component2();
            int index$iv = 0;
            Iterator<Task> it = mutableList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    Task it2 = (Task) item$iv;
                    if (Intrinsics.areEqual(it2.getService().getId(), s.getId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int i = index$iv;
            if (i < 0) {
                mutableList.add(new Task(s, u, null, null, null, mode, false, 92, null));
            } else if (SetsKt.setOf((Object[]) new Phase[]{Phase.FAILED, Phase.SKIPPED, Phase.IN_APP, Phase.UNVERIFIED}).contains(mutableList.get(i).getPhase())) {
                mutableList.set(i, new Task(s, u, null, null, null, mode, false, 92, null));
            }
        }
        _tasks.setValue(mutableList);
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ensureRunning(applicationContext);
    }

    public final void openApp(Context ctx, final VaultService s, String pkg) {
        Intent intent;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intent launchIntentForPackage = ctx.getPackageManager().getLaunchIntentForPackage(pkg);
        if (launchIntentForPackage == null || (intent = launchIntentForPackage.addFlags(268435456)) == null) {
            return;
        }
        appLaunch = TuplesKt.to(s.getId(), Long.valueOf(System.currentTimeMillis()));
        List<Task> mutableList = CollectionsKt.toMutableList((Collection) _tasks.getValue());
        CollectionsKt.removeAll((List) mutableList, new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VaultConnect.openApp$lambda$11(s, (VaultConnect.Task) obj));
            }
        });
        Phase phase = Phase.NEEDS_YOU;
        String appName = s.getAppName();
        if (appName == null) {
            appName = s.getName();
        }
        mutableList.add(new Task(s, null, phase, tc(ctx, "已打开 " + appName + "，登录后回到 Omega", "Opened the app — come back after signing in"), null, null, false, 114, null));
        _tasks.setValue(mutableList);
        sheet.setValue(null);
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultConnect vaultConnect = this;
            ctx.startActivity(intent);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean openApp$lambda$11(VaultService $s, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getService().getId(), $s.getId()) && it.getPhase() != Phase.CONNECTED;
    }

    public final void returnedFromApp(final Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Pair<String, Long> pair = appLaunch;
        if (pair == null) {
            return;
        }
        String id = pair.component1();
        long at = pair.component2().longValue();
        if (System.currentTimeMillis() - at < 1500) {
            return;
        }
        appLaunch = null;
        update(id, new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultConnect.returnedFromApp$lambda$13(ctx, (VaultConnect.Task) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task returnedFromApp$lambda$13(Context $ctx, Task t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return Task.copy$default(t, null, null, Phase.IN_APP, INSTANCE.tc($ctx, "已在 App 登录（Omega 无法读取其凭证）", "Signed in in the app (Omega can't read its credentials)") + (t.getService().getNeedsKey() ? INSTANCE.tc($ctx, " · 当模型用需要网页获取 Key", " · a model key still needs the web console") : ""), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task retry$lambda$14(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.WAITING, "", null, null, false, 115, null);
    }

    public final void retry(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        update(id, new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultConnect.retry$lambda$14((VaultConnect.Task) obj);
            }
        });
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ensureRunning(applicationContext);
    }

    public final void skip(String id) {
        Object next;
        Task it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it2 = _tasks.getValue().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                it = (Task) next;
            }
        } while (!Intrinsics.areEqual(it.getService().getId(), id));
        Task t = (Task) next;
        if (t == null) {
            return;
        }
        if (t.getPhase() == Phase.NEEDS_YOU || t.getPhase() == Phase.CONNECTING) {
            AutoKey.INSTANCE.userCancel();
            OAuthPkce.INSTANCE.cancel();
        }
        update(id, new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultConnect.skip$lambda$16((VaultConnect.Task) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task skip$lambda$16(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.SKIPPED, "", null, null, false, 115, null);
    }

    public final void clearFinished() {
        MutableStateFlow<List<Task>> mutableStateFlow = _tasks;
        Iterable $this$filterNot$iv = _tasks.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Task it = (Task) element$iv$iv;
            if (!SetsKt.setOf((Object[]) new Phase[]{Phase.CONNECTED, Phase.SKIPPED, Phase.IN_APP}).contains(it.getPhase())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    private final void update(String id, Function1<? super Task, Task> f) {
        MutableStateFlow<List<Task>> mutableStateFlow = _tasks;
        Iterable $this$map$iv = _tasks.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Task it = (Task) item$iv$iv;
            if (Intrinsics.areEqual(it.getService().getId(), id)) {
                it = f.invoke(it);
            }
            destination$iv$iv.add(it);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConnect$ensureRunning$1, reason: invalid class name */
    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect$ensureRunning$1", f = "VaultConnect.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        /* JADX WARN: Code duplicated, block: B:26:0x004c A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object element$iv;
            Task next;
            Task it;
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
            do {
                Iterable $this$firstOrNull$iv = (Iterable) VaultConnect._tasks.getValue();
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv = it2.next();
                        it = (Task) element$iv;
                    } else {
                        element$iv = null;
                    }
                    next = (Task) element$iv;
                    if (next == null) {
                        return Unit.INSTANCE;
                    }
                    this.label = 1;
                } while (!(it.getPhase() == Phase.WAITING));
                next = (Task) element$iv;
                if (next == null) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
            } while (VaultConnect.INSTANCE.runOne(this.$app, next, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    private final void ensureRunning(Context app) {
        Job job = runner;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        runner = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(app, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object runOne(Context app, Task t, Continuation<? super Unit> continuation) {
        C16431 c16431;
        VaultConnect vaultConnect;
        final Throwable e;
        final Context app2;
        VaultService s;
        Object objWithTimeoutOrNull;
        Boolean boolBoxBoolean;
        Boolean finished;
        Iterator<T> it;
        Object next;
        Task it2;
        if (continuation instanceof C16431) {
            c16431 = (C16431) continuation;
            if ((c16431.label & Integer.MIN_VALUE) != 0) {
                c16431.label -= Integer.MIN_VALUE;
            } else {
                c16431 = new C16431(continuation);
            }
        } else {
            c16431 = new C16431(continuation);
        }
        Object $result = c16431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16431.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    VaultService s2 = t.getService();
                    try {
                        VaultConnect$runOne$finished$1 vaultConnect$runOne$finished$1 = new VaultConnect$runOne$finished$1(app, t, null);
                        c16431.L$0 = this;
                        c16431.L$1 = app;
                        c16431.L$2 = s2;
                        c16431.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(TASK_TIMEOUT_MS, vaultConnect$runOne$finished$1, c16431);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        app2 = app;
                        vaultConnect = this;
                        s = s2;
                        boolBoxBoolean = (Boolean) objWithTimeoutOrNull;
                        finished = boolBoxBoolean;
                        if (finished == null) {
                            Log.w(TAG, s.getId() + ": task timed out");
                            vaultConnect.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VaultConnect.runOne$lambda$20(app2, (VaultConnect.Task) obj);
                                }
                            });
                        }
                        it = _tasks.getValue().iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            it2 = (Task) next;
                            if (it2 != null) {
                                if ((it2.getPhase() == Phase.CONNECTING ? it2 : null) != null) {
                                    INSTANCE.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda16
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return VaultConnect.runOne$lambda$25$lambda$24(app2, (VaultConnect.Task) obj);
                                        }
                                    });
                                }
                            }
                            return Unit.INSTANCE;
                        } while (!Intrinsics.areEqual(((Task) next).getService().getId(), s.getId()));
                        it2 = (Task) next;
                        if (it2 != null) {
                            if ((it2.getPhase() == Phase.CONNECTING ? it2 : null) != null) {
                                INSTANCE.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VaultConnect.runOne$lambda$25$lambda$24(app2, (VaultConnect.Task) obj);
                                    }
                                });
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        vaultConnect = this;
                        e = th;
                        app2 = app;
                        s = s2;
                        Log.w(TAG, s.getId() + ": " + e.getMessage());
                        vaultConnect.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaultConnect.runOne$lambda$19(e, (VaultConnect.Task) obj);
                            }
                        });
                        boolBoxBoolean = Boxing.boxBoolean(true);
                    }
                    break;
                case 1:
                    s = (VaultService) c16431.L$2;
                    app2 = (Context) c16431.L$1;
                    vaultConnect = (VaultConnect) c16431.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        boolBoxBoolean = (Boolean) objWithTimeoutOrNull;
                        break;
                    } catch (Throwable th2) {
                        e = th2;
                        Log.w(TAG, s.getId() + ": " + e.getMessage());
                        vaultConnect.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaultConnect.runOne$lambda$19(e, (VaultConnect.Task) obj);
                            }
                        });
                        boolBoxBoolean = Boxing.boxBoolean(true);
                    }
                    finished = boolBoxBoolean;
                    if (finished == null) {
                        Log.w(TAG, s.getId() + ": task timed out");
                        vaultConnect.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VaultConnect.runOne$lambda$20(app2, (VaultConnect.Task) obj);
                            }
                        });
                    }
                    it = _tasks.getValue().iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            next = null;
                        }
                        it2 = (Task) next;
                        if (it2 != null) {
                            if ((it2.getPhase() == Phase.CONNECTING ? it2 : null) != null) {
                                INSTANCE.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda16
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return VaultConnect.runOne$lambda$25$lambda$24(app2, (VaultConnect.Task) obj);
                                    }
                                });
                            }
                        }
                        return Unit.INSTANCE;
                    } while (!Intrinsics.areEqual(((Task) next).getService().getId(), s.getId()));
                    it2 = (Task) next;
                    if (it2 != null) {
                        if ((it2.getPhase() == Phase.CONNECTING ? it2 : null) != null) {
                            INSTANCE.update(s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VaultConnect.runOne$lambda$25$lambda$24(app2, (VaultConnect.Task) obj);
                                }
                            });
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException c) {
            throw c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOne$lambda$19(Throwable $e, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Phase phase = Phase.FAILED;
        String message = $e.getMessage();
        if (message == null) {
            message = $e.getClass().getSimpleName();
        }
        String str = message;
        Intrinsics.checkNotNull(str);
        return Task.copy$default(it, null, null, phase, str, null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOne$lambda$20(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.FAILED, INSTANCE.tc($app, "超时（16 分钟）已停止，可点重试；队列继续下一个", "Timed out after 16 min — stopped; the queue moves on"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOne$lambda$25$lambda$24(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Phase phase = Phase.FAILED;
        String detail = it.getDetail();
        if (StringsKt.isBlank(detail)) {
            detail = INSTANCE.tc($app, "连接中断", "Connection interrupted");
        }
        return Task.copy$default(it, null, null, phase, detail, null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x02f0 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0309 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:125:0x030d A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0311 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0320 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0324 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0333 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0337 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0349 A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:138:0x034f A[Catch: all -> 0x0360, CancellationException -> 0x0367, TryCatch #0 {all -> 0x0360, blocks: (B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f), top: B:330:0x02ea }] */
    /* JADX WARN: Code duplicated, block: B:148:0x037c  */
    /* JADX WARN: Code duplicated, block: B:151:0x039c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x039d  */
    /* JADX WARN: Code duplicated, block: B:159:0x03bf A[Catch: CancellationException -> 0x0367, all -> 0x0739, TRY_ENTER, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x03c3 A[Catch: CancellationException -> 0x0367, all -> 0x0739, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03f7 A[Catch: CancellationException -> 0x0367, all -> 0x06ed, TRY_LEAVE, TryCatch #6 {all -> 0x06ed, blocks: (B:163:0x03db, B:165:0x03f7), top: B:341:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0464 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x0465  */
    /* JADX WARN: Code duplicated, block: B:173:0x0477 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x048d  */
    /* JADX WARN: Code duplicated, block: B:177:0x048e A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0496  */
    /* JADX WARN: Code duplicated, block: B:180:0x0497  */
    /* JADX WARN: Code duplicated, block: B:181:0x049a A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:184:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:185:0x04a6 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:188:0x04af  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b2 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:193:0x04be A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:200:0x04da A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x04e7 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x04f1 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x04fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0500 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x052a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x052b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0557 A[Catch: CancellationException -> 0x0367, all -> 0x055d, TRY_ENTER, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0564  */
    /* JADX WARN: Code duplicated, block: B:231:0x0584 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:232:0x0585  */
    /* JADX WARN: Code duplicated, block: B:243:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:247:0x05d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:256:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:261:0x061c A[Catch: CancellationException -> 0x0367, all -> 0x0655, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0648 A[Catch: CancellationException -> 0x0367, all -> 0x0655, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0654  */
    /* JADX WARN: Code duplicated, block: B:269:0x065f A[Catch: CancellationException -> 0x0367, all -> 0x0655, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0664  */
    /* JADX WARN: Code duplicated, block: B:274:0x066d A[Catch: CancellationException -> 0x0367, all -> 0x0655, TRY_ENTER, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x0367, blocks: (B:254:0x05ed, B:257:0x05f4, B:259:0x0616, B:261:0x061c, B:263:0x0648, B:269:0x065f, B:272:0x0665, B:274:0x066d, B:276:0x067b, B:278:0x06a6, B:252:0x05e1, B:241:0x05ac, B:244:0x05b5, B:239:0x059e, B:218:0x0546, B:216:0x053b, B:171:0x0466, B:173:0x0477, B:174:0x0485, B:175:0x048a, B:198:0x04cc, B:200:0x04da, B:201:0x04e7, B:203:0x04f1, B:205:0x0500, B:224:0x0557, B:225:0x055c, B:177:0x048e, B:181:0x049a, B:185:0x04a6, B:189:0x04b2, B:193:0x04be, B:153:0x039f, B:155:0x03a5, B:163:0x03db, B:165:0x03f7, B:167:0x044d, B:289:0x06d6, B:290:0x06e7, B:159:0x03bf, B:161:0x03c3, B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736, B:120:0x02ea, B:122:0x02f0, B:123:0x0309, B:125:0x030d, B:127:0x0311, B:129:0x0320, B:131:0x0324, B:133:0x0333, B:135:0x0337, B:136:0x0349, B:137:0x034e, B:138:0x034f, B:139:0x035f, B:116:0x02dd, B:149:0x0389), top: B:343:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:295:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:298:0x06fa A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x06fe A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x070d A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0711 A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x0720 A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0726 A[Catch: CancellationException -> 0x0367, all -> 0x0737, TryCatch #11 {all -> 0x0737, blocks: (B:296:0x06f6, B:298:0x06fa, B:300:0x06fe, B:302:0x070d, B:304:0x0711, B:306:0x0720, B:307:0x0725, B:308:0x0726, B:309:0x0736), top: B:351:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:352:0x03a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0616 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x044d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.openminis.app.mibot.vault.VaultService] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39, types: [com.openminis.app.mibot.vault.VaultService] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.openminis.app.mibot.vault.VaultConnect] */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r15v20, types: [com.openminis.app.mibot.vault.VaultConnect] */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r5v27, types: [com.openminis.app.mibot.vault.VaultConnect] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v79, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v97 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object runOneBounded(Context context, Task task, Continuation<? super Unit> continuation) {
        C16441 c16441;
        String str;
        final Throwable th;
        ?? r12;
        ?? r14;
        Task task2;
        final Context context2;
        String str2;
        KeyRecipes.Recipe recipeForService;
        VaultConnect vaultConnect;
        VaultService vaultService;
        boolean z;
        VaultConnect vaultConnect2;
        VaultService vaultService2;
        Task task3;
        boolean z2;
        VaultService vaultService3;
        String str3;
        final Context context3;
        VaultService vaultService4;
        VaultConnect vaultConnect3;
        boolean z3;
        Object objWebLogin;
        VaultConnect vaultConnect4;
        final Context context4;
        VaultConnect vaultConnect5;
        VaultService vaultService5;
        ?? r3;
        Triple triple;
        final Context context5;
        boolean z4;
        VaultConnect vaultConnect6;
        ?? r1;
        Object obj;
        ?? r4;
        final AutoKey.Result result;
        VaultService vaultService6;
        String str4;
        String str5;
        final VaultEntry vaultEntrySave;
        Object objProbe;
        Object obj2;
        String str6;
        Object obj3;
        VaultEntry vaultEntry;
        Throwable th2;
        ?? r9;
        VaultService vaultService7;
        Object objRefreshStatus;
        ?? r10;
        VaultService vaultService8;
        final VaultEntry vaultEntry2;
        ?? r5;
        final AutoKey.Result result2;
        boolean z5;
        VaultConnect vaultConnect7;
        VaultService vaultService9;
        Object obj4;
        ?? r6;
        final AutoKey.Probe probe;
        final String str7;
        Boolean ok;
        Throwable th3;
        VaultService vaultService10;
        VaultConnect vaultConnect8;
        Object objRefreshStatus2;
        VaultService vaultService11;
        VaultConnect vaultConnect9;
        VaultConnect vaultConnect10;
        VaultService vaultService12;
        ?? r7;
        boolean z6;
        VaultConnect vaultConnect11;
        Object obj5;
        Object objM13175constructorimpl;
        Context context6;
        boolean z7;
        ?? r11;
        Object obj6;
        String str8;
        Object objCheckin;
        boolean z8;
        VaultConnect vaultConnect12;
        Object obj7;
        ?? r8;
        VaultEntry vaultEntry3;
        Throwable th4;
        Object objM13175constructorimpl2;
        ?? r13;
        ?? r18;
        ?? r15;
        ?? r16;
        VaultSites.CheckinResult checkinResult;
        StringBuilder sb;
        VaultEntry vaultEntry4;
        VaultStatus status;
        String str9;
        String state;
        ?? r17;
        if (continuation instanceof C16441) {
            c16441 = (C16441) continuation;
            if ((c16441.label & Integer.MIN_VALUE) != 0) {
                c16441.label -= Integer.MIN_VALUE;
            } else {
                c16441 = new C16441(continuation);
            }
        } else {
            c16441 = new C16441(continuation);
        }
        ?? r19 = c16441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16441.label;
        Object obj8 = WebToolKt.WEB;
        Object obj9 = "cookie";
        String str10 = "user";
        String str11 = "oauth";
        try {
            try {
                try {
                    try {
                        try {
                            switch (i) {
                                case 0:
                                    ResultKt.throwOnFailure(r19);
                                    VaultConnect vaultConnect13 = this;
                                    task2 = task;
                                    context2 = context;
                                    final VaultService service = task2.getService();
                                    vaultConnect13.update(service.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$26(context2, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    try {
                                        try {
                                            str2 = "user";
                                            if (task2.getMode() == Mode.AUTO) {
                                                try {
                                                    if (Intrinsics.areEqual(service.getAuth(), "api_key") || Intrinsics.areEqual(service.getAuth(), "oauth_openrouter")) {
                                                        recipeForService = KeyRecipes.INSTANCE.forService(context2, service);
                                                    } else {
                                                        recipeForService = null;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    str = TAG;
                                                    r12 = service;
                                                    r14 = vaultConnect13;
                                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    return Unit.INSTANCE;
                                                }
                                            } else {
                                                recipeForService = null;
                                            }
                                            try {
                                                if (recipeForService != null) {
                                                    try {
                                                        JSONObject json = recipeForService.getJson();
                                                        str = TAG;
                                                        try {
                                                            if (Intrinsics.areEqual(json.optString("flow"), "oauth_pkce")) {
                                                                vaultConnect13.update(service.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda24
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj10) {
                                                                        return VaultConnect.runOneBounded$lambda$27(context2, (VaultConnect.Task) obj10);
                                                                    }
                                                                });
                                                                try {
                                                                    OAuthPkce oAuthPkce = OAuthPkce.INSTANCE;
                                                                    Function1<? super String, Unit> function1 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda25
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$29(service, (String) obj10);
                                                                        }
                                                                    };
                                                                    c16441.L$0 = vaultConnect13;
                                                                    c16441.L$1 = context2;
                                                                    c16441.L$2 = task2;
                                                                    c16441.L$3 = service;
                                                                    z = true;
                                                                    c16441.label = 1;
                                                                    Object objRun = oAuthPkce.run(context2, recipeForService, function1, c16441);
                                                                    if (objRun == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    vaultConnect2 = vaultConnect13;
                                                                    vaultService2 = service;
                                                                    task3 = task2;
                                                                    r3 = objRun;
                                                                    try {
                                                                        triple = new Triple((String) r3, "api_key", "oauth");
                                                                        str11 = "oauth";
                                                                        context5 = context2;
                                                                        z4 = z;
                                                                        vaultConnect6 = vaultConnect2;
                                                                        str3 = str2;
                                                                        obj9 = vaultConnect2;
                                                                        vaultService6 = vaultService2;
                                                                        try {
                                                                            str4 = (String) triple.component1();
                                                                            r19 = (String) triple.component2();
                                                                            str5 = (String) triple.component3();
                                                                            if (!StringsKt.isBlank(str4)) {
                                                                                vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public final Object invoke(Object obj10) {
                                                                                        return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                                                                    }
                                                                                });
                                                                                vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                                                                VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                                                                if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                                                                    str10 = str3;
                                                                                    obj3 = coroutine_suspended;
                                                                                    vaultEntry = null;
                                                                                    try {
                                                                                        Result.Companion companion = Result.INSTANCE;
                                                                                        VaultSites vaultSites = VaultSites.INSTANCE;
                                                                                        c16441.L$0 = vaultConnect6;
                                                                                        c16441.L$1 = context5;
                                                                                        c16441.L$2 = vaultService6;
                                                                                        c16441.L$3 = r19;
                                                                                        c16441.L$4 = vaultEntrySave;
                                                                                        c16441.label = 7;
                                                                                        objRefreshStatus = vaultSites.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                                                                        if (objRefreshStatus == obj3) {
                                                                                            return obj3;
                                                                                        }
                                                                                        r10 = r19;
                                                                                        vaultService8 = vaultService6;
                                                                                        vaultEntry2 = vaultEntrySave;
                                                                                        r8 = objRefreshStatus;
                                                                                        obj7 = obj3;
                                                                                        vaultConnect12 = vaultConnect6;
                                                                                        z8 = z4;
                                                                                        try {
                                                                                            objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                                                                            coroutine_suspended = vaultService8;
                                                                                            context6 = context5;
                                                                                            obj8 = vaultConnect12;
                                                                                            obj6 = obj7;
                                                                                            r11 = r10;
                                                                                            z7 = z8;
                                                                                        } catch (Throwable th6) {
                                                                                            vaultEntrySave = vaultEntry2;
                                                                                            th2 = th6;
                                                                                            obj5 = obj7;
                                                                                            r9 = r10;
                                                                                            vaultConnect11 = vaultConnect12;
                                                                                            vaultService7 = vaultService8;
                                                                                            z6 = z8;
                                                                                            try {
                                                                                                Result.Companion companion2 = Result.INSTANCE;
                                                                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                                                                                vaultEntry2 = vaultEntrySave;
                                                                                                coroutine_suspended = vaultService7;
                                                                                                context6 = context5;
                                                                                                obj8 = vaultConnect11;
                                                                                                obj6 = obj5;
                                                                                                r11 = r9;
                                                                                                z7 = z6;
                                                                                            } catch (Throwable th7) {
                                                                                                str = str;
                                                                                                th = th7;
                                                                                                r12 = vaultService7;
                                                                                                r14 = vaultConnect11;
                                                                                            }
                                                                                        }
                                                                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                                                            objM13175constructorimpl = "";
                                                                                        }
                                                                                        str8 = (String) objM13175constructorimpl;
                                                                                        try {
                                                                                            Result.Companion companion3 = Result.INSTANCE;
                                                                                            VaultSites vaultSites2 = VaultSites.INSTANCE;
                                                                                            c16441.L$0 = obj8;
                                                                                            c16441.L$1 = context6;
                                                                                            c16441.L$2 = coroutine_suspended;
                                                                                            c16441.L$3 = r11;
                                                                                            c16441.L$4 = vaultEntry2;
                                                                                            c16441.L$5 = str8;
                                                                                            c16441.label = 8;
                                                                                            objCheckin = vaultSites2.checkin(context6, vaultEntry2, str10, c16441);
                                                                                            r17 = objCheckin;
                                                                                            r11 = r11;
                                                                                            coroutine_suspended = coroutine_suspended;
                                                                                            obj8 = obj8;
                                                                                            z7 = z7;
                                                                                            if (objCheckin == obj6) {
                                                                                                return obj6;
                                                                                            }
                                                                                            objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                                                            r13 = coroutine_suspended;
                                                                                            r16 = r11;
                                                                                            r15 = obj8;
                                                                                            r18 = z7;
                                                                                        } catch (Throwable th8) {
                                                                                            vaultEntry3 = vaultEntry2;
                                                                                            th4 = th8;
                                                                                            Result.Companion companion4 = Result.INSTANCE;
                                                                                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                                                                                            vaultEntry2 = vaultEntry3;
                                                                                            r13 = coroutine_suspended;
                                                                                            r16 = r11;
                                                                                            r15 = obj8;
                                                                                            r18 = z7;
                                                                                        }
                                                                                        try {
                                                                                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                                                                objM13175constructorimpl2 = vaultEntry;
                                                                                            }
                                                                                            checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                                                            sb = new StringBuilder();
                                                                                            sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                                                            vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                                                            if (vaultEntry4 != null) {
                                                                                                try {
                                                                                                    status = vaultEntry4.getStatus();
                                                                                                    if (status != null) {
                                                                                                        String[] strArr = new String[4];
                                                                                                        strArr[0] = status.getBalance();
                                                                                                        strArr[r18] = status.getCredits();
                                                                                                        strArr[2] = status.getPoints();
                                                                                                        strArr[3] = status.getQuota();
                                                                                                        str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr));
                                                                                                        if (str9 != null) {
                                                                                                            sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th9) {
                                                                                                    th = th9;
                                                                                                    r14 = r15;
                                                                                                    str = str;
                                                                                                    r12 = r13;
                                                                                                }
                                                                                            }
                                                                                            if (checkinResult != null) {
                                                                                                state = checkinResult.getState();
                                                                                            } else {
                                                                                                state = null;
                                                                                            }
                                                                                            if (Intrinsics.areEqual(state, "ok")) {
                                                                                                sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                                                            }
                                                                                            final String string = sb.toString();
                                                                                            str = str;
                                                                                            try {
                                                                                                Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                                                                r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj10) {
                                                                                                        return VaultConnect.runOneBounded$lambda$49(string, vaultEntry2, (VaultConnect.Task) obj10);
                                                                                                    }
                                                                                                });
                                                                                            } catch (Throwable th10) {
                                                                                                th = th10;
                                                                                                r14 = r15;
                                                                                                r12 = r13;
                                                                                                Log.w(str, r12.getId() + ": " + th.getMessage());
                                                                                                r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj10) {
                                                                                                        return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                                                                                    }
                                                                                                });
                                                                                            }
                                                                                            break;
                                                                                        } catch (Throwable th11) {
                                                                                            str = str;
                                                                                            th = th11;
                                                                                            r14 = r15;
                                                                                            r12 = r13;
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    } catch (Throwable th12) {
                                                                                        th2 = th12;
                                                                                        r9 = r19;
                                                                                        vaultService7 = vaultService6;
                                                                                        obj5 = obj3;
                                                                                        vaultConnect11 = vaultConnect6;
                                                                                        z6 = z4;
                                                                                        Result.Companion companion5 = Result.INSTANCE;
                                                                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                                                                        vaultEntry2 = vaultEntrySave;
                                                                                        coroutine_suspended = vaultService7;
                                                                                        context6 = context5;
                                                                                        obj8 = vaultConnect11;
                                                                                        obj6 = obj5;
                                                                                        r11 = r9;
                                                                                        z7 = z6;
                                                                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                                                            objM13175constructorimpl = "";
                                                                                        }
                                                                                        str8 = (String) objM13175constructorimpl;
                                                                                        Result.Companion companion6 = Result.INSTANCE;
                                                                                        VaultSites vaultSites3 = VaultSites.INSTANCE;
                                                                                        c16441.L$0 = obj8;
                                                                                        c16441.L$1 = context6;
                                                                                        c16441.L$2 = coroutine_suspended;
                                                                                        c16441.L$3 = r11;
                                                                                        c16441.L$4 = vaultEntry2;
                                                                                        c16441.L$5 = str8;
                                                                                        c16441.label = 8;
                                                                                        objCheckin = vaultSites3.checkin(context6, vaultEntry2, str10, c16441);
                                                                                        r17 = objCheckin;
                                                                                        r11 = r11;
                                                                                        coroutine_suspended = coroutine_suspended;
                                                                                        obj8 = obj8;
                                                                                        z7 = z7;
                                                                                        if (objCheckin == obj6) {
                                                                                            return obj6;
                                                                                        }
                                                                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                                                        r13 = coroutine_suspended;
                                                                                        r16 = r11;
                                                                                        r15 = obj8;
                                                                                        r18 = z7;
                                                                                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                                                            objM13175constructorimpl2 = vaultEntry;
                                                                                        }
                                                                                        checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                                                        sb = new StringBuilder();
                                                                                        sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                                                        vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                                                        if (vaultEntry4 != null) {
                                                                                            status = vaultEntry4.getStatus();
                                                                                            if (status != null) {
                                                                                                String[] strArr2 = new String[4];
                                                                                                strArr2[0] = status.getBalance();
                                                                                                strArr2[r18] = status.getCredits();
                                                                                                strArr2[2] = status.getPoints();
                                                                                                strArr2[3] = status.getQuota();
                                                                                                str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr2));
                                                                                                if (str9 != null) {
                                                                                                    sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (checkinResult != null) {
                                                                                            state = checkinResult.getState();
                                                                                        } else {
                                                                                            state = null;
                                                                                        }
                                                                                        if (Intrinsics.areEqual(state, "ok")) {
                                                                                            sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                                                            break;
                                                                                        }
                                                                                        final String string2 = sb.toString();
                                                                                        str = str;
                                                                                        Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                                                        r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj10) {
                                                                                                return VaultConnect.runOneBounded$lambda$49(string2, vaultEntry2, (VaultConnect.Task) obj10);
                                                                                            }
                                                                                        });
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    AutoKey autoKey = AutoKey.INSTANCE;
                                                                                    c16441.L$0 = vaultConnect6;
                                                                                    c16441.L$1 = context5;
                                                                                    c16441.L$2 = vaultService6;
                                                                                    c16441.L$3 = str5;
                                                                                    c16441.L$4 = vaultEntrySave;
                                                                                    c16441.label = 5;
                                                                                    objProbe = autoKey.probe(vaultService6, str4, c16441);
                                                                                    obj2 = coroutine_suspended;
                                                                                    if (objProbe == obj2) {
                                                                                        return obj2;
                                                                                    }
                                                                                    str6 = str5;
                                                                                    r6 = objProbe;
                                                                                    obj4 = obj2;
                                                                                    vaultService9 = vaultService6;
                                                                                    vaultConnect7 = vaultConnect6;
                                                                                    z5 = z4;
                                                                                    probe = (AutoKey.Probe) r6;
                                                                                    if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                                                        VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj10) {
                                                                                                return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                                                            }
                                                                                        });
                                                                                    }
                                                                                    switch (str6.hashCode()) {
                                                                                        case -1600397930:
                                                                                            if (str6.equals("clipboard")) {
                                                                                                str7 = "页面";
                                                                                            } else {
                                                                                                str7 = "复制按钮";
                                                                                            }
                                                                                            break;
                                                                                        case -630421458:
                                                                                            if (str6.equals("clipboard-native")) {
                                                                                                str7 = "页面";
                                                                                            } else {
                                                                                                str7 = "剪贴板";
                                                                                            }
                                                                                            break;
                                                                                        case 105516695:
                                                                                            if (str6.equals(str11)) {
                                                                                                str7 = "页面";
                                                                                            } else {
                                                                                                str7 = "OAuth";
                                                                                            }
                                                                                            break;
                                                                                        case 106438291:
                                                                                            if (str6.equals("paste")) {
                                                                                                str7 = "页面";
                                                                                            } else {
                                                                                                str7 = "粘贴";
                                                                                            }
                                                                                            break;
                                                                                        case 1843485230:
                                                                                            if (str6.equals(Routes.NETWORK)) {
                                                                                                str7 = "页面";
                                                                                            } else {
                                                                                                str7 = "页面接口";
                                                                                            }
                                                                                            break;
                                                                                        default:
                                                                                            str7 = "页面";
                                                                                            break;
                                                                                    }
                                                                                    ok = probe.getOk();
                                                                                    if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                                                        vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj10) {
                                                                                                return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                                                            }
                                                                                        });
                                                                                    } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                                                        vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj10) {
                                                                                                return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                            }
                                                                                        });
                                                                                    } else {
                                                                                        if (ok == null) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                            public final Object invoke(Object obj10) {
                                                                                                return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                            }
                                                                                        });
                                                                                    }
                                                                                    try {
                                                                                        Result.Companion companion7 = Result.INSTANCE;
                                                                                        VaultSites vaultSites4 = VaultSites.INSTANCE;
                                                                                        c16441.L$0 = vaultConnect7;
                                                                                        c16441.L$1 = vaultService9;
                                                                                        c16441.L$2 = null;
                                                                                        c16441.L$3 = null;
                                                                                        c16441.L$4 = null;
                                                                                        c16441.label = 6;
                                                                                        objRefreshStatus2 = vaultSites4.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                                                                        if (objRefreshStatus2 == obj4) {
                                                                                            return obj4;
                                                                                        }
                                                                                        vaultService11 = vaultService9;
                                                                                        vaultConnect9 = vaultConnect7;
                                                                                        r7 = objRefreshStatus2;
                                                                                        try {
                                                                                            Result.m13175constructorimpl((String) r7);
                                                                                            vaultService12 = vaultService11;
                                                                                            vaultConnect10 = vaultConnect9;
                                                                                        } catch (Throwable th13) {
                                                                                            th3 = th13;
                                                                                            vaultService10 = vaultService11;
                                                                                            vaultConnect8 = vaultConnect9;
                                                                                            try {
                                                                                                Result.Companion companion8 = Result.INSTANCE;
                                                                                                Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                                                                                vaultService12 = vaultService10;
                                                                                                vaultConnect10 = vaultConnect8;
                                                                                            } catch (Throwable th14) {
                                                                                                th = th14;
                                                                                                r12 = vaultService10;
                                                                                                r14 = vaultConnect8;
                                                                                                str = str;
                                                                                            }
                                                                                        }
                                                                                        r12 = vaultService12;
                                                                                        r14 = vaultConnect10;
                                                                                        try {
                                                                                            return Unit.INSTANCE;
                                                                                        } catch (Throwable th15) {
                                                                                            th = th15;
                                                                                            str = str;
                                                                                        }
                                                                                    } catch (Throwable th16) {
                                                                                        th3 = th16;
                                                                                        vaultService10 = vaultService9;
                                                                                        vaultConnect8 = vaultConnect7;
                                                                                        Result.Companion companion9 = Result.INSTANCE;
                                                                                        Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                                                                        vaultService12 = vaultService10;
                                                                                        vaultConnect10 = vaultConnect8;
                                                                                        r12 = vaultService12;
                                                                                        r14 = vaultConnect10;
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                    r14 = vaultConnect6;
                                                                                    str = str;
                                                                                    r12 = vaultService6;
                                                                                }
                                                                                break;
                                                                            } else {
                                                                                str = str;
                                                                                try {
                                                                                    throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                                                                } catch (Throwable th18) {
                                                                                    th = th18;
                                                                                    r14 = vaultConnect6;
                                                                                    r12 = vaultService6;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th19) {
                                                                            str = str;
                                                                            th = th19;
                                                                            r14 = vaultConnect6;
                                                                            r12 = vaultService6;
                                                                        }
                                                                    } catch (OAuthPkce.Cancelled e) {
                                                                        vaultConnect = vaultConnect2;
                                                                        vaultService = vaultService2;
                                                                        try {
                                                                            vaultConnect.update(vaultService.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda1
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$30(context2, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                            return Unit.INSTANCE;
                                                                        } catch (Throwable th20) {
                                                                            th = th20;
                                                                            str = str;
                                                                            r12 = vaultService;
                                                                            r14 = vaultConnect;
                                                                        }
                                                                    }
                                                                } catch (OAuthPkce.Cancelled e2) {
                                                                    vaultConnect = vaultConnect13;
                                                                    vaultService = service;
                                                                    vaultConnect.update(vaultService.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda1
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$30(context2, (VaultConnect.Task) obj10);
                                                                        }
                                                                    });
                                                                    return Unit.INSTANCE;
                                                                }
                                                            }
                                                        } catch (Throwable th21) {
                                                            th = th21;
                                                            th = th;
                                                            str = str;
                                                            r12 = service;
                                                            r14 = vaultConnect13;
                                                        }
                                                    } catch (Throwable th22) {
                                                        th = th22;
                                                        str = TAG;
                                                    }
                                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    return Unit.INSTANCE;
                                                }
                                                str = TAG;
                                                if (task2.getMode() == Mode.AUTO && Intrinsics.areEqual(service.getAuth(), "oauth_openrouter")) {
                                                    vaultConnect13.update(service.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$31(context2, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    c16441.L$0 = vaultConnect13;
                                                    c16441.L$1 = context2;
                                                    c16441.L$2 = task2;
                                                    c16441.L$3 = service;
                                                    c16441.label = 2;
                                                    Object objOpenRouterPkce = vaultConnect13.openRouterPkce(context2, c16441);
                                                    if (objOpenRouterPkce == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    vaultConnect5 = vaultConnect13;
                                                    vaultService5 = service;
                                                    task3 = task2;
                                                    r1 = objOpenRouterPkce;
                                                    triple = new Triple(r1, "api_key", "oauth");
                                                    str11 = "oauth";
                                                    context5 = context2;
                                                    vaultConnect6 = vaultConnect5;
                                                    str3 = str2;
                                                    z4 = true;
                                                    obj9 = vaultConnect5;
                                                    vaultService6 = vaultService5;
                                                    str4 = (String) triple.component1();
                                                    r19 = (String) triple.component2();
                                                    str5 = (String) triple.component3();
                                                    if (!StringsKt.isBlank(str4)) {
                                                        str = str;
                                                        throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                                    }
                                                    vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                                    VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                                    if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                                        AutoKey autoKey2 = AutoKey.INSTANCE;
                                                        c16441.L$0 = vaultConnect6;
                                                        c16441.L$1 = context5;
                                                        c16441.L$2 = vaultService6;
                                                        c16441.L$3 = str5;
                                                        c16441.L$4 = vaultEntrySave;
                                                        c16441.label = 5;
                                                        objProbe = autoKey2.probe(vaultService6, str4, c16441);
                                                        obj2 = coroutine_suspended;
                                                        if (objProbe == obj2) {
                                                            return obj2;
                                                        }
                                                        str6 = str5;
                                                        r6 = objProbe;
                                                        obj4 = obj2;
                                                        vaultService9 = vaultService6;
                                                        vaultConnect7 = vaultConnect6;
                                                        z5 = z4;
                                                        probe = (AutoKey.Probe) r6;
                                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                                }
                                                            });
                                                        }
                                                        switch (str6.hashCode()) {
                                                            case -1600397930:
                                                                if (str6.equals("clipboard")) {
                                                                    str7 = "复制按钮";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case -630421458:
                                                                if (str6.equals("clipboard-native")) {
                                                                    str7 = "剪贴板";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 105516695:
                                                                if (str6.equals(str11)) {
                                                                    str7 = "OAuth";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 106438291:
                                                                if (str6.equals("paste")) {
                                                                    str7 = "粘贴";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 1843485230:
                                                                if (str6.equals(Routes.NETWORK)) {
                                                                    str7 = "页面接口";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            default:
                                                                str7 = "页面";
                                                                break;
                                                        }
                                                        ok = probe.getOk();
                                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        } else {
                                                            if (ok == null) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        }
                                                        Result.Companion companion10 = Result.INSTANCE;
                                                        VaultSites vaultSites5 = VaultSites.INSTANCE;
                                                        c16441.L$0 = vaultConnect7;
                                                        c16441.L$1 = vaultService9;
                                                        c16441.L$2 = null;
                                                        c16441.L$3 = null;
                                                        c16441.L$4 = null;
                                                        c16441.label = 6;
                                                        objRefreshStatus2 = vaultSites5.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                                        if (objRefreshStatus2 == obj4) {
                                                            return obj4;
                                                        }
                                                        vaultService11 = vaultService9;
                                                        vaultConnect9 = vaultConnect7;
                                                        r7 = objRefreshStatus2;
                                                        Result.m13175constructorimpl((String) r7);
                                                        vaultService12 = vaultService11;
                                                        vaultConnect10 = vaultConnect9;
                                                        r12 = vaultService12;
                                                        r14 = vaultConnect10;
                                                        return Unit.INSTANCE;
                                                    }
                                                    str10 = str3;
                                                    obj3 = coroutine_suspended;
                                                    vaultEntry = null;
                                                    Result.Companion companion11 = Result.INSTANCE;
                                                    VaultSites vaultSites6 = VaultSites.INSTANCE;
                                                    c16441.L$0 = vaultConnect6;
                                                    c16441.L$1 = context5;
                                                    c16441.L$2 = vaultService6;
                                                    c16441.L$3 = r19;
                                                    c16441.L$4 = vaultEntrySave;
                                                    c16441.label = 7;
                                                    objRefreshStatus = vaultSites6.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                                    if (objRefreshStatus == obj3) {
                                                        return obj3;
                                                    }
                                                    r10 = r19;
                                                    vaultService8 = vaultService6;
                                                    vaultEntry2 = vaultEntrySave;
                                                    r8 = objRefreshStatus;
                                                    obj7 = obj3;
                                                    vaultConnect12 = vaultConnect6;
                                                    z8 = z4;
                                                    objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                                    coroutine_suspended = vaultService8;
                                                    context6 = context5;
                                                    obj8 = vaultConnect12;
                                                    obj6 = obj7;
                                                    r11 = r10;
                                                    z7 = z8;
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                        objM13175constructorimpl = "";
                                                    }
                                                    str8 = (String) objM13175constructorimpl;
                                                    Result.Companion companion12 = Result.INSTANCE;
                                                    VaultSites vaultSites7 = VaultSites.INSTANCE;
                                                    c16441.L$0 = obj8;
                                                    c16441.L$1 = context6;
                                                    c16441.L$2 = coroutine_suspended;
                                                    c16441.L$3 = r11;
                                                    c16441.L$4 = vaultEntry2;
                                                    c16441.L$5 = str8;
                                                    c16441.label = 8;
                                                    objCheckin = vaultSites7.checkin(context6, vaultEntry2, str10, c16441);
                                                    r17 = objCheckin;
                                                    r11 = r11;
                                                    coroutine_suspended = coroutine_suspended;
                                                    obj8 = obj8;
                                                    z7 = z7;
                                                    if (objCheckin == obj6) {
                                                        return obj6;
                                                    }
                                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                    r13 = coroutine_suspended;
                                                    r16 = r11;
                                                    r15 = obj8;
                                                    r18 = z7;
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                        objM13175constructorimpl2 = vaultEntry;
                                                    }
                                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                    sb = new StringBuilder();
                                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                    if (vaultEntry4 != null) {
                                                        status = vaultEntry4.getStatus();
                                                        if (status != null) {
                                                            String[] strArr3 = new String[4];
                                                            strArr3[0] = status.getBalance();
                                                            strArr3[r18] = status.getCredits();
                                                            strArr3[2] = status.getPoints();
                                                            strArr3[3] = status.getQuota();
                                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr3));
                                                            if (str9 != null) {
                                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                            }
                                                        }
                                                    }
                                                    if (checkinResult != null) {
                                                        state = checkinResult.getState();
                                                    } else {
                                                        state = null;
                                                    }
                                                    if (Intrinsics.areEqual(state, "ok")) {
                                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                        break;
                                                    }
                                                    final String string3 = sb.toString();
                                                    str = str;
                                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$49(string3, vaultEntry2, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    return Unit.INSTANCE;
                                                }
                                                if (recipeForService == null) {
                                                    vaultService3 = service;
                                                    str3 = str2;
                                                    z3 = true;
                                                    AutoKey autoKey3 = AutoKey.INSTANCE;
                                                    c16441.L$0 = vaultConnect13;
                                                    c16441.L$1 = context2;
                                                    c16441.L$2 = task2;
                                                    c16441.L$3 = vaultService3;
                                                    c16441.label = 4;
                                                    objWebLogin = autoKey3.webLogin(context2, vaultService3, c16441);
                                                    if (objWebLogin == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    vaultConnect4 = vaultConnect13;
                                                    context4 = context2;
                                                    r5 = objWebLogin;
                                                    result2 = (AutoKey.Result) r5;
                                                    if (!(result2 instanceof AutoKey.Result.Cookies)) {
                                                        Triple triple2 = new Triple(((AutoKey.Result.Cookies) result2).getCookie(), "cookie", WebToolKt.WEB);
                                                        context5 = context4;
                                                        task3 = task2;
                                                        vaultService6 = vaultService3;
                                                        triple = triple2;
                                                        vaultConnect6 = vaultConnect4;
                                                        obj9 = obj9;
                                                        z4 = z3;
                                                    } else {
                                                        if (result2 instanceof AutoKey.Result.Key) {
                                                            if (result2 instanceof AutoKey.Result.Failed) {
                                                                throw new IllegalStateException(((AutoKey.Result.Failed) result2).getReason().toString());
                                                            }
                                                            if (result2 instanceof AutoKey.Result.Handoff) {
                                                                vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda6
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj10) {
                                                                        return VaultConnect.runOneBounded$lambda$36(result2, (VaultConnect.Task) obj10);
                                                                    }
                                                                });
                                                                return Unit.INSTANCE;
                                                            }
                                                            if (!(result2 instanceof AutoKey.Result.Cancelled)) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda7
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$37(context4, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                            return Unit.INSTANCE;
                                                        }
                                                        Triple triple3 = new Triple(((AutoKey.Result.Key) result2).getKey(), "api_key", ((AutoKey.Result.Key) result2).getVia());
                                                        context5 = context4;
                                                        task3 = task2;
                                                        vaultService6 = vaultService3;
                                                        vaultConnect6 = vaultConnect4;
                                                        triple = triple3;
                                                        obj9 = obj9;
                                                        z4 = z3;
                                                        th = th;
                                                        r12 = vaultService3;
                                                        r14 = vaultConnect4;
                                                    }
                                                    str4 = (String) triple.component1();
                                                    r19 = (String) triple.component2();
                                                    str5 = (String) triple.component3();
                                                    if (!StringsKt.isBlank(str4)) {
                                                        str = str;
                                                        throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                                    }
                                                    vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                                    VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                                    if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                                        AutoKey autoKey4 = AutoKey.INSTANCE;
                                                        c16441.L$0 = vaultConnect6;
                                                        c16441.L$1 = context5;
                                                        c16441.L$2 = vaultService6;
                                                        c16441.L$3 = str5;
                                                        c16441.L$4 = vaultEntrySave;
                                                        c16441.label = 5;
                                                        objProbe = autoKey4.probe(vaultService6, str4, c16441);
                                                        obj2 = coroutine_suspended;
                                                        if (objProbe == obj2) {
                                                            return obj2;
                                                        }
                                                        str6 = str5;
                                                        r6 = objProbe;
                                                        obj4 = obj2;
                                                        vaultService9 = vaultService6;
                                                        vaultConnect7 = vaultConnect6;
                                                        z5 = z4;
                                                        probe = (AutoKey.Probe) r6;
                                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                                }
                                                            });
                                                        }
                                                        switch (str6.hashCode()) {
                                                            case -1600397930:
                                                                if (str6.equals("clipboard")) {
                                                                    str7 = "复制按钮";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case -630421458:
                                                                if (str6.equals("clipboard-native")) {
                                                                    str7 = "剪贴板";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 105516695:
                                                                if (str6.equals(str11)) {
                                                                    str7 = "OAuth";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 106438291:
                                                                if (str6.equals("paste")) {
                                                                    str7 = "粘贴";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            case 1843485230:
                                                                if (str6.equals(Routes.NETWORK)) {
                                                                    str7 = "页面接口";
                                                                } else {
                                                                    str7 = "页面";
                                                                }
                                                                break;
                                                            default:
                                                                str7 = "页面";
                                                                break;
                                                        }
                                                        ok = probe.getOk();
                                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        } else {
                                                            if (ok == null) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                }
                                                            });
                                                        }
                                                        Result.Companion companion13 = Result.INSTANCE;
                                                        VaultSites vaultSites8 = VaultSites.INSTANCE;
                                                        c16441.L$0 = vaultConnect7;
                                                        c16441.L$1 = vaultService9;
                                                        c16441.L$2 = null;
                                                        c16441.L$3 = null;
                                                        c16441.L$4 = null;
                                                        c16441.label = 6;
                                                        objRefreshStatus2 = vaultSites8.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                                        if (objRefreshStatus2 == obj4) {
                                                            return obj4;
                                                        }
                                                        vaultService11 = vaultService9;
                                                        vaultConnect9 = vaultConnect7;
                                                        r7 = objRefreshStatus2;
                                                        Result.m13175constructorimpl((String) r7);
                                                        vaultService12 = vaultService11;
                                                        vaultConnect10 = vaultConnect9;
                                                        r12 = vaultService12;
                                                        r14 = vaultConnect10;
                                                        return Unit.INSTANCE;
                                                    }
                                                    str10 = str3;
                                                    obj3 = coroutine_suspended;
                                                    vaultEntry = null;
                                                    Result.Companion companion14 = Result.INSTANCE;
                                                    VaultSites vaultSites9 = VaultSites.INSTANCE;
                                                    c16441.L$0 = vaultConnect6;
                                                    c16441.L$1 = context5;
                                                    c16441.L$2 = vaultService6;
                                                    c16441.L$3 = r19;
                                                    c16441.L$4 = vaultEntrySave;
                                                    c16441.label = 7;
                                                    objRefreshStatus = vaultSites9.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                                    if (objRefreshStatus == obj3) {
                                                        return obj3;
                                                    }
                                                    r10 = r19;
                                                    vaultService8 = vaultService6;
                                                    vaultEntry2 = vaultEntrySave;
                                                    r8 = objRefreshStatus;
                                                    obj7 = obj3;
                                                    vaultConnect12 = vaultConnect6;
                                                    z8 = z4;
                                                    objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                                    coroutine_suspended = vaultService8;
                                                    context6 = context5;
                                                    obj8 = vaultConnect12;
                                                    obj6 = obj7;
                                                    r11 = r10;
                                                    z7 = z8;
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                        objM13175constructorimpl = "";
                                                    }
                                                    str8 = (String) objM13175constructorimpl;
                                                    Result.Companion companion15 = Result.INSTANCE;
                                                    VaultSites vaultSites10 = VaultSites.INSTANCE;
                                                    c16441.L$0 = obj8;
                                                    c16441.L$1 = context6;
                                                    c16441.L$2 = coroutine_suspended;
                                                    c16441.L$3 = r11;
                                                    c16441.L$4 = vaultEntry2;
                                                    c16441.L$5 = str8;
                                                    c16441.label = 8;
                                                    objCheckin = vaultSites10.checkin(context6, vaultEntry2, str10, c16441);
                                                    r17 = objCheckin;
                                                    r11 = r11;
                                                    coroutine_suspended = coroutine_suspended;
                                                    obj8 = obj8;
                                                    z7 = z7;
                                                    if (objCheckin == obj6) {
                                                        return obj6;
                                                    }
                                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                    r13 = coroutine_suspended;
                                                    r16 = r11;
                                                    r15 = obj8;
                                                    r18 = z7;
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                        objM13175constructorimpl2 = vaultEntry;
                                                    }
                                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                    sb = new StringBuilder();
                                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                    if (vaultEntry4 != null) {
                                                        status = vaultEntry4.getStatus();
                                                        if (status != null) {
                                                            String[] strArr4 = new String[4];
                                                            strArr4[0] = status.getBalance();
                                                            strArr4[r18] = status.getCredits();
                                                            strArr4[2] = status.getPoints();
                                                            strArr4[3] = status.getQuota();
                                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr4));
                                                            if (str9 != null) {
                                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                            }
                                                        }
                                                    }
                                                    if (checkinResult != null) {
                                                        state = checkinResult.getState();
                                                    } else {
                                                        state = null;
                                                    }
                                                    if (Intrinsics.areEqual(state, "ok")) {
                                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                    }
                                                    final String string4 = sb.toString();
                                                    str = str;
                                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$49(string4, vaultEntry2, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    try {
                                                        if (Intrinsics.areEqual(service.getAuth(), "api_key")) {
                                                            AutoKey autoKey5 = AutoKey.INSTANCE;
                                                            Function1<? super String, Unit> function2 = new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda3
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj10) {
                                                                    return VaultConnect.runOneBounded$lambda$33(service, (String) obj10);
                                                                }
                                                            };
                                                            c16441.L$0 = vaultConnect13;
                                                            c16441.L$1 = context2;
                                                            c16441.L$2 = task2;
                                                            c16441.L$3 = service;
                                                            c16441.label = 3;
                                                            z2 = true;
                                                            str11 = "oauth";
                                                            vaultService3 = service;
                                                            str3 = str2;
                                                            C16441 c16442 = c16441;
                                                            try {
                                                                Object objFetchKey = autoKey5.fetchKey(context2, service, recipeForService, function2, c16442);
                                                                if (objFetchKey == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                context3 = context2;
                                                                vaultService4 = vaultService3;
                                                                vaultConnect3 = vaultConnect13;
                                                                r4 = objFetchKey;
                                                                obj = c16442;
                                                                try {
                                                                    result = (AutoKey.Result) r4;
                                                                    if (result instanceof AutoKey.Result.Key) {
                                                                        Triple triple4 = new Triple(((AutoKey.Result.Key) result).getKey(), "api_key", ((AutoKey.Result.Key) result).getVia());
                                                                        context5 = context3;
                                                                        task3 = task2;
                                                                        vaultConnect6 = vaultConnect3;
                                                                        triple = triple4;
                                                                        obj9 = obj;
                                                                        vaultService6 = vaultService4;
                                                                        z4 = z2;
                                                                    } else {
                                                                        if (!(result instanceof AutoKey.Result.Failed)) {
                                                                            throw new IllegalStateException(((AutoKey.Result.Failed) result).getReason().toString());
                                                                        }
                                                                        if (result instanceof AutoKey.Result.Handoff) {
                                                                            vaultConnect3.update(vaultService4.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda4
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$34(result, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                        if (result instanceof AutoKey.Result.Cancelled) {
                                                                            vaultConnect3.update(vaultService4.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda5
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$35(context3, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                        if (result instanceof AutoKey.Result.Cookies) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        Triple triple5 = new Triple(((AutoKey.Result.Cookies) result).getCookie(), "cookie", WebToolKt.WEB);
                                                                        context5 = context3;
                                                                        task3 = task2;
                                                                        vaultConnect6 = vaultConnect3;
                                                                        triple = triple5;
                                                                        obj9 = obj;
                                                                        vaultService6 = vaultService4;
                                                                        z4 = z2;
                                                                    }
                                                                    str4 = (String) triple.component1();
                                                                    r19 = (String) triple.component2();
                                                                    str5 = (String) triple.component3();
                                                                    if (!StringsKt.isBlank(str4)) {
                                                                        str = str;
                                                                        throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                                                    }
                                                                    vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                                                        }
                                                                    });
                                                                    vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                                                    VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                                                    if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                                                        AutoKey autoKey6 = AutoKey.INSTANCE;
                                                                        c16441.L$0 = vaultConnect6;
                                                                        c16441.L$1 = context5;
                                                                        c16441.L$2 = vaultService6;
                                                                        c16441.L$3 = str5;
                                                                        c16441.L$4 = vaultEntrySave;
                                                                        c16441.label = 5;
                                                                        objProbe = autoKey6.probe(vaultService6, str4, c16441);
                                                                        obj2 = coroutine_suspended;
                                                                        if (objProbe == obj2) {
                                                                            return obj2;
                                                                        }
                                                                        str6 = str5;
                                                                        r6 = objProbe;
                                                                        obj4 = obj2;
                                                                        vaultService9 = vaultService6;
                                                                        vaultConnect7 = vaultConnect6;
                                                                        z5 = z4;
                                                                        probe = (AutoKey.Probe) r6;
                                                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                                                }
                                                                            });
                                                                        }
                                                                        switch (str6.hashCode()) {
                                                                            case -1600397930:
                                                                                if (str6.equals("clipboard")) {
                                                                                    str7 = "复制按钮";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case -630421458:
                                                                                if (str6.equals("clipboard-native")) {
                                                                                    str7 = "剪贴板";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 105516695:
                                                                                if (str6.equals(str11)) {
                                                                                    str7 = "OAuth";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 106438291:
                                                                                if (str6.equals("paste")) {
                                                                                    str7 = "粘贴";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 1843485230:
                                                                                if (str6.equals(Routes.NETWORK)) {
                                                                                    str7 = "页面接口";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            default:
                                                                                str7 = "页面";
                                                                                break;
                                                                        }
                                                                        ok = probe.getOk();
                                                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        } else {
                                                                            if (ok == null) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        }
                                                                        Result.Companion companion16 = Result.INSTANCE;
                                                                        VaultSites vaultSites11 = VaultSites.INSTANCE;
                                                                        c16441.L$0 = vaultConnect7;
                                                                        c16441.L$1 = vaultService9;
                                                                        c16441.L$2 = null;
                                                                        c16441.L$3 = null;
                                                                        c16441.L$4 = null;
                                                                        c16441.label = 6;
                                                                        objRefreshStatus2 = vaultSites11.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                                                        if (objRefreshStatus2 == obj4) {
                                                                            return obj4;
                                                                        }
                                                                        vaultService11 = vaultService9;
                                                                        vaultConnect9 = vaultConnect7;
                                                                        r7 = objRefreshStatus2;
                                                                        Result.m13175constructorimpl((String) r7);
                                                                        vaultService12 = vaultService11;
                                                                        vaultConnect10 = vaultConnect9;
                                                                        r12 = vaultService12;
                                                                        r14 = vaultConnect10;
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                    str10 = str3;
                                                                    obj3 = coroutine_suspended;
                                                                    vaultEntry = null;
                                                                    Result.Companion companion17 = Result.INSTANCE;
                                                                    VaultSites vaultSites12 = VaultSites.INSTANCE;
                                                                    c16441.L$0 = vaultConnect6;
                                                                    c16441.L$1 = context5;
                                                                    c16441.L$2 = vaultService6;
                                                                    c16441.L$3 = r19;
                                                                    c16441.L$4 = vaultEntrySave;
                                                                    c16441.label = 7;
                                                                    objRefreshStatus = vaultSites12.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                                                    if (objRefreshStatus == obj3) {
                                                                        return obj3;
                                                                    }
                                                                    r10 = r19;
                                                                    vaultService8 = vaultService6;
                                                                    vaultEntry2 = vaultEntrySave;
                                                                    r8 = objRefreshStatus;
                                                                    obj7 = obj3;
                                                                    vaultConnect12 = vaultConnect6;
                                                                    z8 = z4;
                                                                    objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                                                    coroutine_suspended = vaultService8;
                                                                    context6 = context5;
                                                                    obj8 = vaultConnect12;
                                                                    obj6 = obj7;
                                                                    r11 = r10;
                                                                    z7 = z8;
                                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                                        objM13175constructorimpl = "";
                                                                    }
                                                                    str8 = (String) objM13175constructorimpl;
                                                                    Result.Companion companion18 = Result.INSTANCE;
                                                                    VaultSites vaultSites13 = VaultSites.INSTANCE;
                                                                    c16441.L$0 = obj8;
                                                                    c16441.L$1 = context6;
                                                                    c16441.L$2 = coroutine_suspended;
                                                                    c16441.L$3 = r11;
                                                                    c16441.L$4 = vaultEntry2;
                                                                    c16441.L$5 = str8;
                                                                    c16441.label = 8;
                                                                    objCheckin = vaultSites13.checkin(context6, vaultEntry2, str10, c16441);
                                                                    r17 = objCheckin;
                                                                    r11 = r11;
                                                                    coroutine_suspended = coroutine_suspended;
                                                                    obj8 = obj8;
                                                                    z7 = z7;
                                                                    if (objCheckin == obj6) {
                                                                        return obj6;
                                                                    }
                                                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                                    r13 = coroutine_suspended;
                                                                    r16 = r11;
                                                                    r15 = obj8;
                                                                    r18 = z7;
                                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                                        objM13175constructorimpl2 = vaultEntry;
                                                                    }
                                                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                                    sb = new StringBuilder();
                                                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                                    if (vaultEntry4 != null) {
                                                                        status = vaultEntry4.getStatus();
                                                                        if (status != null) {
                                                                            String[] strArr5 = new String[4];
                                                                            strArr5[0] = status.getBalance();
                                                                            strArr5[r18] = status.getCredits();
                                                                            strArr5[2] = status.getPoints();
                                                                            strArr5[3] = status.getQuota();
                                                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr5));
                                                                            if (str9 != null) {
                                                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (checkinResult != null) {
                                                                        state = checkinResult.getState();
                                                                    } else {
                                                                        state = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(state, "ok")) {
                                                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                                    }
                                                                    final String string5 = sb.toString();
                                                                    str = str;
                                                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$49(string5, vaultEntry2, (VaultConnect.Task) obj10);
                                                                        }
                                                                    });
                                                                } catch (Throwable th23) {
                                                                    th = th23;
                                                                    r14 = vaultConnect3;
                                                                    str = str;
                                                                    r12 = vaultService4;
                                                                }
                                                            } catch (Throwable th24) {
                                                                th = th24;
                                                                r12 = vaultService3;
                                                                r14 = vaultConnect13;
                                                            }
                                                        } else {
                                                            vaultService3 = service;
                                                            str3 = str2;
                                                            z3 = true;
                                                            try {
                                                                AutoKey autoKey7 = AutoKey.INSTANCE;
                                                                c16441.L$0 = vaultConnect13;
                                                                c16441.L$1 = context2;
                                                                c16441.L$2 = task2;
                                                                c16441.L$3 = vaultService3;
                                                                c16441.label = 4;
                                                                objWebLogin = autoKey7.webLogin(context2, vaultService3, c16441);
                                                                if (objWebLogin == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                vaultConnect4 = vaultConnect13;
                                                                context4 = context2;
                                                                r5 = objWebLogin;
                                                                try {
                                                                    result2 = (AutoKey.Result) r5;
                                                                    if (!(result2 instanceof AutoKey.Result.Cookies)) {
                                                                        try {
                                                                            Triple triple6 = new Triple(((AutoKey.Result.Cookies) result2).getCookie(), "cookie", WebToolKt.WEB);
                                                                            context5 = context4;
                                                                            task3 = task2;
                                                                            vaultService6 = vaultService3;
                                                                            triple = triple6;
                                                                            vaultConnect6 = vaultConnect4;
                                                                            obj9 = obj9;
                                                                            z4 = z3;
                                                                        } catch (Throwable th25) {
                                                                            th = th25;
                                                                            r12 = vaultService3;
                                                                            r14 = vaultConnect4;
                                                                            str = str;
                                                                        }
                                                                    } else {
                                                                        if (result2 instanceof AutoKey.Result.Key) {
                                                                            Triple triple7 = new Triple(((AutoKey.Result.Key) result2).getKey(), "api_key", ((AutoKey.Result.Key) result2).getVia());
                                                                            context5 = context4;
                                                                            task3 = task2;
                                                                            vaultService6 = vaultService3;
                                                                            vaultConnect6 = vaultConnect4;
                                                                            triple = triple7;
                                                                            obj9 = obj9;
                                                                            z4 = z3;
                                                                        } else {
                                                                            try {
                                                                                if (result2 instanceof AutoKey.Result.Failed) {
                                                                                    throw new IllegalStateException(((AutoKey.Result.Failed) result2).getReason().toString());
                                                                                }
                                                                                if (result2 instanceof AutoKey.Result.Handoff) {
                                                                                    vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda6
                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                        public final Object invoke(Object obj10) {
                                                                                            return VaultConnect.runOneBounded$lambda$36(result2, (VaultConnect.Task) obj10);
                                                                                        }
                                                                                    });
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                                if (!(result2 instanceof AutoKey.Result.Cancelled)) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda7
                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public final Object invoke(Object obj10) {
                                                                                        return VaultConnect.runOneBounded$lambda$37(context4, (VaultConnect.Task) obj10);
                                                                                    }
                                                                                });
                                                                                return Unit.INSTANCE;
                                                                            } catch (Throwable th26) {
                                                                                th = th26;
                                                                            }
                                                                        }
                                                                        th = th;
                                                                        r12 = vaultService3;
                                                                        r14 = vaultConnect4;
                                                                    }
                                                                    str4 = (String) triple.component1();
                                                                    r19 = (String) triple.component2();
                                                                    str5 = (String) triple.component3();
                                                                    if (!StringsKt.isBlank(str4)) {
                                                                        str = str;
                                                                        throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                                                    }
                                                                    vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                                                        }
                                                                    });
                                                                    vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                                                    VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                                                    if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                                                        AutoKey autoKey8 = AutoKey.INSTANCE;
                                                                        c16441.L$0 = vaultConnect6;
                                                                        c16441.L$1 = context5;
                                                                        c16441.L$2 = vaultService6;
                                                                        c16441.L$3 = str5;
                                                                        c16441.L$4 = vaultEntrySave;
                                                                        c16441.label = 5;
                                                                        objProbe = autoKey8.probe(vaultService6, str4, c16441);
                                                                        obj2 = coroutine_suspended;
                                                                        if (objProbe == obj2) {
                                                                            return obj2;
                                                                        }
                                                                        str6 = str5;
                                                                        r6 = objProbe;
                                                                        obj4 = obj2;
                                                                        vaultService9 = vaultService6;
                                                                        vaultConnect7 = vaultConnect6;
                                                                        z5 = z4;
                                                                        probe = (AutoKey.Probe) r6;
                                                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                                                }
                                                                            });
                                                                        }
                                                                        switch (str6.hashCode()) {
                                                                            case -1600397930:
                                                                                if (str6.equals("clipboard")) {
                                                                                    str7 = "复制按钮";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case -630421458:
                                                                                if (str6.equals("clipboard-native")) {
                                                                                    str7 = "剪贴板";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 105516695:
                                                                                if (str6.equals(str11)) {
                                                                                    str7 = "OAuth";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 106438291:
                                                                                if (str6.equals("paste")) {
                                                                                    str7 = "粘贴";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            case 1843485230:
                                                                                if (str6.equals(Routes.NETWORK)) {
                                                                                    str7 = "页面接口";
                                                                                } else {
                                                                                    str7 = "页面";
                                                                                }
                                                                                break;
                                                                            default:
                                                                                str7 = "页面";
                                                                                break;
                                                                        }
                                                                        ok = probe.getOk();
                                                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        } else {
                                                                            if (ok == null) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj10) {
                                                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                                                }
                                                                            });
                                                                        }
                                                                        Result.Companion companion19 = Result.INSTANCE;
                                                                        VaultSites vaultSites14 = VaultSites.INSTANCE;
                                                                        c16441.L$0 = vaultConnect7;
                                                                        c16441.L$1 = vaultService9;
                                                                        c16441.L$2 = null;
                                                                        c16441.L$3 = null;
                                                                        c16441.L$4 = null;
                                                                        c16441.label = 6;
                                                                        objRefreshStatus2 = vaultSites14.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                                                        if (objRefreshStatus2 == obj4) {
                                                                            return obj4;
                                                                        }
                                                                        vaultService11 = vaultService9;
                                                                        vaultConnect9 = vaultConnect7;
                                                                        r7 = objRefreshStatus2;
                                                                        Result.m13175constructorimpl((String) r7);
                                                                        vaultService12 = vaultService11;
                                                                        vaultConnect10 = vaultConnect9;
                                                                        r12 = vaultService12;
                                                                        r14 = vaultConnect10;
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                    str10 = str3;
                                                                    obj3 = coroutine_suspended;
                                                                    vaultEntry = null;
                                                                    Result.Companion companion110 = Result.INSTANCE;
                                                                    VaultSites vaultSites15 = VaultSites.INSTANCE;
                                                                    c16441.L$0 = vaultConnect6;
                                                                    c16441.L$1 = context5;
                                                                    c16441.L$2 = vaultService6;
                                                                    c16441.L$3 = r19;
                                                                    c16441.L$4 = vaultEntrySave;
                                                                    c16441.label = 7;
                                                                    objRefreshStatus = vaultSites15.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                                                    if (objRefreshStatus == obj3) {
                                                                        return obj3;
                                                                    }
                                                                    r10 = r19;
                                                                    vaultService8 = vaultService6;
                                                                    vaultEntry2 = vaultEntrySave;
                                                                    r8 = objRefreshStatus;
                                                                    obj7 = obj3;
                                                                    vaultConnect12 = vaultConnect6;
                                                                    z8 = z4;
                                                                    objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                                                    coroutine_suspended = vaultService8;
                                                                    context6 = context5;
                                                                    obj8 = vaultConnect12;
                                                                    obj6 = obj7;
                                                                    r11 = r10;
                                                                    z7 = z8;
                                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                                                        objM13175constructorimpl = "";
                                                                    }
                                                                    str8 = (String) objM13175constructorimpl;
                                                                    Result.Companion companion111 = Result.INSTANCE;
                                                                    VaultSites vaultSites16 = VaultSites.INSTANCE;
                                                                    c16441.L$0 = obj8;
                                                                    c16441.L$1 = context6;
                                                                    c16441.L$2 = coroutine_suspended;
                                                                    c16441.L$3 = r11;
                                                                    c16441.L$4 = vaultEntry2;
                                                                    c16441.L$5 = str8;
                                                                    c16441.label = 8;
                                                                    objCheckin = vaultSites16.checkin(context6, vaultEntry2, str10, c16441);
                                                                    r17 = objCheckin;
                                                                    r11 = r11;
                                                                    coroutine_suspended = coroutine_suspended;
                                                                    obj8 = obj8;
                                                                    z7 = z7;
                                                                    if (objCheckin == obj6) {
                                                                        return obj6;
                                                                    }
                                                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                                                    r13 = coroutine_suspended;
                                                                    r16 = r11;
                                                                    r15 = obj8;
                                                                    r18 = z7;
                                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                                        objM13175constructorimpl2 = vaultEntry;
                                                                    }
                                                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                                                    sb = new StringBuilder();
                                                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                                                    if (vaultEntry4 != null) {
                                                                        status = vaultEntry4.getStatus();
                                                                        if (status != null) {
                                                                            String[] strArr6 = new String[4];
                                                                            strArr6[0] = status.getBalance();
                                                                            strArr6[r18] = status.getCredits();
                                                                            strArr6[2] = status.getPoints();
                                                                            strArr6[3] = status.getQuota();
                                                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr6));
                                                                            if (str9 != null) {
                                                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (checkinResult != null) {
                                                                        state = checkinResult.getState();
                                                                    } else {
                                                                        state = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(state, "ok")) {
                                                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                                                    }
                                                                    final String string6 = sb.toString();
                                                                    str = str;
                                                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj10) {
                                                                            return VaultConnect.runOneBounded$lambda$49(string6, vaultEntry2, (VaultConnect.Task) obj10);
                                                                        }
                                                                    });
                                                                } catch (Throwable th27) {
                                                                    th = th27;
                                                                }
                                                            } catch (Throwable th28) {
                                                                th = th28;
                                                                r12 = vaultService3;
                                                                r14 = vaultConnect13;
                                                            }
                                                        }
                                                    } catch (Throwable th29) {
                                                        service = service;
                                                        th = th29;
                                                        str = str;
                                                        r12 = service;
                                                        r14 = vaultConnect13;
                                                    }
                                                    r12 = vaultService3;
                                                    r14 = vaultConnect13;
                                                    break;
                                                }
                                                return Unit.INSTANCE;
                                            } catch (Throwable th30) {
                                                th = th30;
                                                str = str;
                                                th = th;
                                                r12 = service;
                                                r14 = vaultConnect13;
                                                Log.w(str, r12.getId() + ": " + th.getMessage());
                                                r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                                return Unit.INSTANCE;
                                            }
                                        } catch (Throwable th31) {
                                            th = th31;
                                            str = TAG;
                                        }
                                        return Unit.INSTANCE;
                                    } catch (CancellationException e3) {
                                        throw e3;
                                    }
                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                        }
                                    });
                                case 1:
                                    vaultService2 = (VaultService) c16441.L$3;
                                    task3 = (Task) c16441.L$2;
                                    context2 = (Context) c16441.L$1;
                                    vaultConnect2 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        str2 = "user";
                                        str = TAG;
                                        r3 = r19;
                                        z = true;
                                        vaultConnect2 = vaultConnect2;
                                        vaultService2 = vaultService2;
                                        triple = new Triple((String) r3, "api_key", "oauth");
                                        str11 = "oauth";
                                        context5 = context2;
                                        z4 = z;
                                        vaultConnect6 = vaultConnect2;
                                        str3 = str2;
                                        obj9 = vaultConnect2;
                                        vaultService6 = vaultService2;
                                        str4 = (String) triple.component1();
                                        r19 = (String) triple.component2();
                                        str5 = (String) triple.component3();
                                        if (!StringsKt.isBlank(str4)) {
                                            str = str;
                                            throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                        }
                                        vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                        VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                        if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                            AutoKey autoKey9 = AutoKey.INSTANCE;
                                            c16441.L$0 = vaultConnect6;
                                            c16441.L$1 = context5;
                                            c16441.L$2 = vaultService6;
                                            c16441.L$3 = str5;
                                            c16441.L$4 = vaultEntrySave;
                                            c16441.label = 5;
                                            objProbe = autoKey9.probe(vaultService6, str4, c16441);
                                            obj2 = coroutine_suspended;
                                            if (objProbe == obj2) {
                                                return obj2;
                                            }
                                            str6 = str5;
                                            r6 = objProbe;
                                            obj4 = obj2;
                                            vaultService9 = vaultService6;
                                            vaultConnect7 = vaultConnect6;
                                            z5 = z4;
                                            probe = (AutoKey.Probe) r6;
                                            if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                    }
                                                });
                                            }
                                            switch (str6.hashCode()) {
                                                case -1600397930:
                                                    if (str6.equals("clipboard")) {
                                                        str7 = "复制按钮";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case -630421458:
                                                    if (str6.equals("clipboard-native")) {
                                                        str7 = "剪贴板";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 105516695:
                                                    if (str6.equals(str11)) {
                                                        str7 = "OAuth";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 106438291:
                                                    if (str6.equals("paste")) {
                                                        str7 = "粘贴";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 1843485230:
                                                    if (str6.equals(Routes.NETWORK)) {
                                                        str7 = "页面接口";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                default:
                                                    str7 = "页面";
                                                    break;
                                            }
                                            ok = probe.getOk();
                                            if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else {
                                                if (ok == null) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            }
                                            Result.Companion companion112 = Result.INSTANCE;
                                            VaultSites vaultSites17 = VaultSites.INSTANCE;
                                            c16441.L$0 = vaultConnect7;
                                            c16441.L$1 = vaultService9;
                                            c16441.L$2 = null;
                                            c16441.L$3 = null;
                                            c16441.L$4 = null;
                                            c16441.label = 6;
                                            objRefreshStatus2 = vaultSites17.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                            if (objRefreshStatus2 == obj4) {
                                                return obj4;
                                            }
                                            vaultService11 = vaultService9;
                                            vaultConnect9 = vaultConnect7;
                                            r7 = objRefreshStatus2;
                                            Result.m13175constructorimpl((String) r7);
                                            vaultService12 = vaultService11;
                                            vaultConnect10 = vaultConnect9;
                                            r12 = vaultService12;
                                            r14 = vaultConnect10;
                                            return Unit.INSTANCE;
                                        }
                                        str10 = str3;
                                        obj3 = coroutine_suspended;
                                        vaultEntry = null;
                                        Result.Companion companion113 = Result.INSTANCE;
                                        VaultSites vaultSites18 = VaultSites.INSTANCE;
                                        c16441.L$0 = vaultConnect6;
                                        c16441.L$1 = context5;
                                        c16441.L$2 = vaultService6;
                                        c16441.L$3 = r19;
                                        c16441.L$4 = vaultEntrySave;
                                        c16441.label = 7;
                                        objRefreshStatus = vaultSites18.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                        if (objRefreshStatus == obj3) {
                                            return obj3;
                                        }
                                        r10 = r19;
                                        vaultService8 = vaultService6;
                                        vaultEntry2 = vaultEntrySave;
                                        r8 = objRefreshStatus;
                                        obj7 = obj3;
                                        vaultConnect12 = vaultConnect6;
                                        z8 = z4;
                                        objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                        coroutine_suspended = vaultService8;
                                        context6 = context5;
                                        obj8 = vaultConnect12;
                                        obj6 = obj7;
                                        r11 = r10;
                                        z7 = z8;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = "";
                                        }
                                        str8 = (String) objM13175constructorimpl;
                                        Result.Companion companion114 = Result.INSTANCE;
                                        VaultSites vaultSites19 = VaultSites.INSTANCE;
                                        c16441.L$0 = obj8;
                                        c16441.L$1 = context6;
                                        c16441.L$2 = coroutine_suspended;
                                        c16441.L$3 = r11;
                                        c16441.L$4 = vaultEntry2;
                                        c16441.L$5 = str8;
                                        c16441.label = 8;
                                        objCheckin = vaultSites19.checkin(context6, vaultEntry2, str10, c16441);
                                        r17 = objCheckin;
                                        r11 = r11;
                                        coroutine_suspended = coroutine_suspended;
                                        obj8 = obj8;
                                        z7 = z7;
                                        if (objCheckin == obj6) {
                                            return obj6;
                                        }
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                            objM13175constructorimpl2 = vaultEntry;
                                        }
                                        checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                        sb = new StringBuilder();
                                        sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                        vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                        if (vaultEntry4 != null) {
                                            status = vaultEntry4.getStatus();
                                            if (status != null) {
                                                String[] strArr7 = new String[4];
                                                strArr7[0] = status.getBalance();
                                                strArr7[r18] = status.getCredits();
                                                strArr7[2] = status.getPoints();
                                                strArr7[3] = status.getQuota();
                                                str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr7));
                                                if (str9 != null) {
                                                    sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                }
                                            }
                                        }
                                        if (checkinResult != null) {
                                            state = checkinResult.getState();
                                        } else {
                                            state = null;
                                        }
                                        if (Intrinsics.areEqual(state, "ok")) {
                                            sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                            break;
                                        }
                                        final String string7 = sb.toString();
                                        str = str;
                                        Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                        r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$49(string7, vaultEntry2, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        return Unit.INSTANCE;
                                        return Unit.INSTANCE;
                                    } catch (OAuthPkce.Cancelled e4) {
                                        str = TAG;
                                        vaultConnect = vaultConnect2;
                                        vaultService = vaultService2;
                                        vaultConnect.update(vaultService.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$30(context2, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                        }
                                    });
                                case 2:
                                    VaultService vaultService13 = (VaultService) c16441.L$3;
                                    task3 = (Task) c16441.L$2;
                                    context2 = (Context) c16441.L$1;
                                    VaultConnect vaultConnect14 = (VaultConnect) c16441.L$0;
                                    ResultKt.throwOnFailure(r19);
                                    str2 = "user";
                                    str = TAG;
                                    r1 = r19;
                                    vaultConnect5 = vaultConnect14;
                                    vaultService5 = vaultService13;
                                    triple = new Triple(r1, "api_key", "oauth");
                                    str11 = "oauth";
                                    context5 = context2;
                                    vaultConnect6 = vaultConnect5;
                                    str3 = str2;
                                    z4 = true;
                                    obj9 = vaultConnect5;
                                    vaultService6 = vaultService5;
                                    str4 = (String) triple.component1();
                                    r19 = (String) triple.component2();
                                    str5 = (String) triple.component3();
                                    if (!StringsKt.isBlank(str4)) {
                                        str = str;
                                        throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                    }
                                    vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                    VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                    if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                        AutoKey autoKey10 = AutoKey.INSTANCE;
                                        c16441.L$0 = vaultConnect6;
                                        c16441.L$1 = context5;
                                        c16441.L$2 = vaultService6;
                                        c16441.L$3 = str5;
                                        c16441.L$4 = vaultEntrySave;
                                        c16441.label = 5;
                                        objProbe = autoKey10.probe(vaultService6, str4, c16441);
                                        obj2 = coroutine_suspended;
                                        if (objProbe == obj2) {
                                            return obj2;
                                        }
                                        str6 = str5;
                                        r6 = objProbe;
                                        obj4 = obj2;
                                        vaultService9 = vaultService6;
                                        vaultConnect7 = vaultConnect6;
                                        z5 = z4;
                                        probe = (AutoKey.Probe) r6;
                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                }
                                            });
                                        }
                                        switch (str6.hashCode()) {
                                            case -1600397930:
                                                if (str6.equals("clipboard")) {
                                                    str7 = "复制按钮";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case -630421458:
                                                if (str6.equals("clipboard-native")) {
                                                    str7 = "剪贴板";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 105516695:
                                                if (str6.equals(str11)) {
                                                    str7 = "OAuth";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 106438291:
                                                if (str6.equals("paste")) {
                                                    str7 = "粘贴";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 1843485230:
                                                if (str6.equals(Routes.NETWORK)) {
                                                    str7 = "页面接口";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            default:
                                                str7 = "页面";
                                                break;
                                        }
                                        ok = probe.getOk();
                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        } else {
                                            if (ok == null) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        }
                                        Result.Companion companion115 = Result.INSTANCE;
                                        VaultSites vaultSites110 = VaultSites.INSTANCE;
                                        c16441.L$0 = vaultConnect7;
                                        c16441.L$1 = vaultService9;
                                        c16441.L$2 = null;
                                        c16441.L$3 = null;
                                        c16441.L$4 = null;
                                        c16441.label = 6;
                                        objRefreshStatus2 = vaultSites110.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                        if (objRefreshStatus2 == obj4) {
                                            return obj4;
                                        }
                                        vaultService11 = vaultService9;
                                        vaultConnect9 = vaultConnect7;
                                        r7 = objRefreshStatus2;
                                        Result.m13175constructorimpl((String) r7);
                                        vaultService12 = vaultService11;
                                        vaultConnect10 = vaultConnect9;
                                        r12 = vaultService12;
                                        r14 = vaultConnect10;
                                        return Unit.INSTANCE;
                                    }
                                    str10 = str3;
                                    obj3 = coroutine_suspended;
                                    vaultEntry = null;
                                    Result.Companion companion116 = Result.INSTANCE;
                                    VaultSites vaultSites111 = VaultSites.INSTANCE;
                                    c16441.L$0 = vaultConnect6;
                                    c16441.L$1 = context5;
                                    c16441.L$2 = vaultService6;
                                    c16441.L$3 = r19;
                                    c16441.L$4 = vaultEntrySave;
                                    c16441.label = 7;
                                    objRefreshStatus = vaultSites111.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                    if (objRefreshStatus == obj3) {
                                        return obj3;
                                    }
                                    r10 = r19;
                                    vaultService8 = vaultService6;
                                    vaultEntry2 = vaultEntrySave;
                                    r8 = objRefreshStatus;
                                    obj7 = obj3;
                                    vaultConnect12 = vaultConnect6;
                                    z8 = z4;
                                    objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                    coroutine_suspended = vaultService8;
                                    context6 = context5;
                                    obj8 = vaultConnect12;
                                    obj6 = obj7;
                                    r11 = r10;
                                    z7 = z8;
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = "";
                                    }
                                    str8 = (String) objM13175constructorimpl;
                                    Result.Companion companion117 = Result.INSTANCE;
                                    VaultSites vaultSites112 = VaultSites.INSTANCE;
                                    c16441.L$0 = obj8;
                                    c16441.L$1 = context6;
                                    c16441.L$2 = coroutine_suspended;
                                    c16441.L$3 = r11;
                                    c16441.L$4 = vaultEntry2;
                                    c16441.L$5 = str8;
                                    c16441.label = 8;
                                    objCheckin = vaultSites112.checkin(context6, vaultEntry2, str10, c16441);
                                    r17 = objCheckin;
                                    r11 = r11;
                                    coroutine_suspended = coroutine_suspended;
                                    obj8 = obj8;
                                    z7 = z7;
                                    if (objCheckin == obj6) {
                                        return obj6;
                                    }
                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                    r13 = coroutine_suspended;
                                    r16 = r11;
                                    r15 = obj8;
                                    r18 = z7;
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        objM13175constructorimpl2 = vaultEntry;
                                    }
                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                    sb = new StringBuilder();
                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                    if (vaultEntry4 != null) {
                                        status = vaultEntry4.getStatus();
                                        if (status != null) {
                                            String[] strArr8 = new String[4];
                                            strArr8[0] = status.getBalance();
                                            strArr8[r18] = status.getCredits();
                                            strArr8[2] = status.getPoints();
                                            strArr8[3] = status.getQuota();
                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr8));
                                            if (str9 != null) {
                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                            }
                                        }
                                    }
                                    if (checkinResult != null) {
                                        state = checkinResult.getState();
                                    } else {
                                        state = null;
                                    }
                                    if (Intrinsics.areEqual(state, "ok")) {
                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                        break;
                                    }
                                    final String string8 = sb.toString();
                                    str = str;
                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$49(string8, vaultEntry2, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                case 3:
                                    VaultService vaultService14 = (VaultService) c16441.L$3;
                                    Task task4 = (Task) c16441.L$2;
                                    context3 = (Context) c16441.L$1;
                                    VaultConnect vaultConnect15 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        str11 = "oauth";
                                        str3 = "user";
                                        str = TAG;
                                        vaultConnect3 = vaultConnect15;
                                        z2 = true;
                                        task2 = task4;
                                        r4 = r19;
                                        obj = obj9;
                                        vaultService4 = vaultService14;
                                        result = (AutoKey.Result) r4;
                                        if (result instanceof AutoKey.Result.Key) {
                                            Triple triple8 = new Triple(((AutoKey.Result.Key) result).getKey(), "api_key", ((AutoKey.Result.Key) result).getVia());
                                            context5 = context3;
                                            task3 = task2;
                                            vaultConnect6 = vaultConnect3;
                                            triple = triple8;
                                            obj9 = obj;
                                            vaultService6 = vaultService4;
                                            z4 = z2;
                                        } else {
                                            if (!(result instanceof AutoKey.Result.Failed)) {
                                                throw new IllegalStateException(((AutoKey.Result.Failed) result).getReason().toString());
                                            }
                                            if (result instanceof AutoKey.Result.Handoff) {
                                                vaultConnect3.update(vaultService4.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$34(result, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                                return Unit.INSTANCE;
                                            }
                                            if (result instanceof AutoKey.Result.Cancelled) {
                                                vaultConnect3.update(vaultService4.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$35(context3, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                                return Unit.INSTANCE;
                                            }
                                            if (result instanceof AutoKey.Result.Cookies) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            Triple triple9 = new Triple(((AutoKey.Result.Cookies) result).getCookie(), "cookie", WebToolKt.WEB);
                                            context5 = context3;
                                            task3 = task2;
                                            vaultConnect6 = vaultConnect3;
                                            triple = triple9;
                                            obj9 = obj;
                                            vaultService6 = vaultService4;
                                            z4 = z2;
                                        }
                                        str4 = (String) triple.component1();
                                        r19 = (String) triple.component2();
                                        str5 = (String) triple.component3();
                                        if (!StringsKt.isBlank(str4)) {
                                            str = str;
                                            throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                        }
                                        vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                        VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                        if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                            AutoKey autoKey11 = AutoKey.INSTANCE;
                                            c16441.L$0 = vaultConnect6;
                                            c16441.L$1 = context5;
                                            c16441.L$2 = vaultService6;
                                            c16441.L$3 = str5;
                                            c16441.L$4 = vaultEntrySave;
                                            c16441.label = 5;
                                            objProbe = autoKey11.probe(vaultService6, str4, c16441);
                                            obj2 = coroutine_suspended;
                                            if (objProbe == obj2) {
                                                return obj2;
                                            }
                                            str6 = str5;
                                            r6 = objProbe;
                                            obj4 = obj2;
                                            vaultService9 = vaultService6;
                                            vaultConnect7 = vaultConnect6;
                                            z5 = z4;
                                            probe = (AutoKey.Probe) r6;
                                            if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                    }
                                                });
                                            }
                                            switch (str6.hashCode()) {
                                                case -1600397930:
                                                    if (str6.equals("clipboard")) {
                                                        str7 = "复制按钮";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case -630421458:
                                                    if (str6.equals("clipboard-native")) {
                                                        str7 = "剪贴板";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 105516695:
                                                    if (str6.equals(str11)) {
                                                        str7 = "OAuth";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 106438291:
                                                    if (str6.equals("paste")) {
                                                        str7 = "粘贴";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 1843485230:
                                                    if (str6.equals(Routes.NETWORK)) {
                                                        str7 = "页面接口";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                default:
                                                    str7 = "页面";
                                                    break;
                                            }
                                            ok = probe.getOk();
                                            if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else {
                                                if (ok == null) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            }
                                            Result.Companion companion118 = Result.INSTANCE;
                                            VaultSites vaultSites113 = VaultSites.INSTANCE;
                                            c16441.L$0 = vaultConnect7;
                                            c16441.L$1 = vaultService9;
                                            c16441.L$2 = null;
                                            c16441.L$3 = null;
                                            c16441.L$4 = null;
                                            c16441.label = 6;
                                            objRefreshStatus2 = vaultSites113.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                            if (objRefreshStatus2 == obj4) {
                                                return obj4;
                                            }
                                            vaultService11 = vaultService9;
                                            vaultConnect9 = vaultConnect7;
                                            r7 = objRefreshStatus2;
                                            Result.m13175constructorimpl((String) r7);
                                            vaultService12 = vaultService11;
                                            vaultConnect10 = vaultConnect9;
                                            r12 = vaultService12;
                                            r14 = vaultConnect10;
                                            return Unit.INSTANCE;
                                        }
                                        str10 = str3;
                                        obj3 = coroutine_suspended;
                                        vaultEntry = null;
                                        Result.Companion companion119 = Result.INSTANCE;
                                        VaultSites vaultSites114 = VaultSites.INSTANCE;
                                        c16441.L$0 = vaultConnect6;
                                        c16441.L$1 = context5;
                                        c16441.L$2 = vaultService6;
                                        c16441.L$3 = r19;
                                        c16441.L$4 = vaultEntrySave;
                                        c16441.label = 7;
                                        objRefreshStatus = vaultSites114.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                        if (objRefreshStatus == obj3) {
                                            return obj3;
                                        }
                                        r10 = r19;
                                        vaultService8 = vaultService6;
                                        vaultEntry2 = vaultEntrySave;
                                        r8 = objRefreshStatus;
                                        obj7 = obj3;
                                        vaultConnect12 = vaultConnect6;
                                        z8 = z4;
                                        objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                        coroutine_suspended = vaultService8;
                                        context6 = context5;
                                        obj8 = vaultConnect12;
                                        obj6 = obj7;
                                        r11 = r10;
                                        z7 = z8;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = "";
                                        }
                                        str8 = (String) objM13175constructorimpl;
                                        Result.Companion companion1110 = Result.INSTANCE;
                                        VaultSites vaultSites115 = VaultSites.INSTANCE;
                                        c16441.L$0 = obj8;
                                        c16441.L$1 = context6;
                                        c16441.L$2 = coroutine_suspended;
                                        c16441.L$3 = r11;
                                        c16441.L$4 = vaultEntry2;
                                        c16441.L$5 = str8;
                                        c16441.label = 8;
                                        objCheckin = vaultSites115.checkin(context6, vaultEntry2, str10, c16441);
                                        r17 = objCheckin;
                                        r11 = r11;
                                        coroutine_suspended = coroutine_suspended;
                                        obj8 = obj8;
                                        z7 = z7;
                                        if (objCheckin == obj6) {
                                            return obj6;
                                        }
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                            objM13175constructorimpl2 = vaultEntry;
                                        }
                                        checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                        sb = new StringBuilder();
                                        sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                        vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                        if (vaultEntry4 != null) {
                                            status = vaultEntry4.getStatus();
                                            if (status != null) {
                                                String[] strArr9 = new String[4];
                                                strArr9[0] = status.getBalance();
                                                strArr9[r18] = status.getCredits();
                                                strArr9[2] = status.getPoints();
                                                strArr9[3] = status.getQuota();
                                                str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr9));
                                                if (str9 != null) {
                                                    sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                }
                                            }
                                        }
                                        if (checkinResult != null) {
                                            state = checkinResult.getState();
                                        } else {
                                            state = null;
                                        }
                                        if (Intrinsics.areEqual(state, "ok")) {
                                            sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                            break;
                                        }
                                        final String string9 = sb.toString();
                                        str = str;
                                        Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                        r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$49(string9, vaultEntry2, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    } catch (Throwable th32) {
                                        th = th32;
                                        str = TAG;
                                        r14 = vaultConnect15;
                                        r12 = vaultService14;
                                    }
                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                case 4:
                                    VaultService vaultService15 = (VaultService) c16441.L$3;
                                    task2 = (Task) c16441.L$2;
                                    context4 = (Context) c16441.L$1;
                                    VaultConnect vaultConnect16 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        vaultService3 = vaultService15;
                                        str3 = "user";
                                        str = TAG;
                                        r5 = r19;
                                        z3 = true;
                                        vaultConnect4 = vaultConnect16;
                                        result2 = (AutoKey.Result) r5;
                                        if (!(result2 instanceof AutoKey.Result.Cookies)) {
                                            if (result2 instanceof AutoKey.Result.Key) {
                                                if (result2 instanceof AutoKey.Result.Failed) {
                                                    throw new IllegalStateException(((AutoKey.Result.Failed) result2).getReason().toString());
                                                }
                                                if (result2 instanceof AutoKey.Result.Handoff) {
                                                    vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda6
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj10) {
                                                            return VaultConnect.runOneBounded$lambda$36(result2, (VaultConnect.Task) obj10);
                                                        }
                                                    });
                                                    return Unit.INSTANCE;
                                                }
                                                if (!(result2 instanceof AutoKey.Result.Cancelled)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                vaultConnect4.update(vaultService3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda7
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$37(context4, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                                return Unit.INSTANCE;
                                            }
                                            Triple triple10 = new Triple(((AutoKey.Result.Key) result2).getKey(), "api_key", ((AutoKey.Result.Key) result2).getVia());
                                            context5 = context4;
                                            task3 = task2;
                                            vaultService6 = vaultService3;
                                            vaultConnect6 = vaultConnect4;
                                            triple = triple10;
                                            obj9 = obj9;
                                            z4 = z3;
                                            th = th;
                                            r12 = vaultService3;
                                            r14 = vaultConnect4;
                                            Log.w(str, r12.getId() + ": " + th.getMessage());
                                            r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                                }
                                            });
                                            return Unit.INSTANCE;
                                        }
                                        Triple triple11 = new Triple(((AutoKey.Result.Cookies) result2).getCookie(), "cookie", WebToolKt.WEB);
                                        context5 = context4;
                                        task3 = task2;
                                        vaultService6 = vaultService3;
                                        triple = triple11;
                                        vaultConnect6 = vaultConnect4;
                                        obj9 = obj9;
                                        z4 = z3;
                                        str4 = (String) triple.component1();
                                        r19 = (String) triple.component2();
                                        str5 = (String) triple.component3();
                                        if (!StringsKt.isBlank(str4)) {
                                            str = str;
                                            throw new IllegalStateException(vaultConnect6.tc(context5, "没有拿到登录凭据", "No credential captured").toString());
                                        }
                                        vaultConnect6.update(vaultService6.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda11
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$38(context5, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        vaultEntrySave = vaultConnect6.save(context5, vaultService6, task3.getUsername(), str4, r19);
                                        VaultStore.INSTANCE.log(context5, vaultEntrySave, "user", "auto-connect (" + r19 + " via " + str5 + ")", "ok");
                                        if (!Intrinsics.areEqual((Object) r19, "api_key")) {
                                            AutoKey autoKey12 = AutoKey.INSTANCE;
                                            c16441.L$0 = vaultConnect6;
                                            c16441.L$1 = context5;
                                            c16441.L$2 = vaultService6;
                                            c16441.L$3 = str5;
                                            c16441.L$4 = vaultEntrySave;
                                            c16441.label = 5;
                                            objProbe = autoKey12.probe(vaultService6, str4, c16441);
                                            obj2 = coroutine_suspended;
                                            if (objProbe == obj2) {
                                                return obj2;
                                            }
                                            str6 = str5;
                                            r6 = objProbe;
                                            obj4 = obj2;
                                            vaultService9 = vaultService6;
                                            vaultConnect7 = vaultConnect6;
                                            z5 = z4;
                                            probe = (AutoKey.Probe) r6;
                                            if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                                VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                    }
                                                });
                                            }
                                            switch (str6.hashCode()) {
                                                case -1600397930:
                                                    if (str6.equals("clipboard")) {
                                                        str7 = "复制按钮";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case -630421458:
                                                    if (str6.equals("clipboard-native")) {
                                                        str7 = "剪贴板";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 105516695:
                                                    if (str6.equals(str11)) {
                                                        str7 = "OAuth";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 106438291:
                                                    if (str6.equals("paste")) {
                                                        str7 = "粘贴";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                case 1843485230:
                                                    if (str6.equals(Routes.NETWORK)) {
                                                        str7 = "页面接口";
                                                    } else {
                                                        str7 = "页面";
                                                    }
                                                    break;
                                                default:
                                                    str7 = "页面";
                                                    break;
                                            }
                                            ok = probe.getOk();
                                            if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            } else {
                                                if (ok == null) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                    }
                                                });
                                            }
                                            Result.Companion companion1111 = Result.INSTANCE;
                                            VaultSites vaultSites116 = VaultSites.INSTANCE;
                                            c16441.L$0 = vaultConnect7;
                                            c16441.L$1 = vaultService9;
                                            c16441.L$2 = null;
                                            c16441.L$3 = null;
                                            c16441.L$4 = null;
                                            c16441.label = 6;
                                            objRefreshStatus2 = vaultSites116.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                            if (objRefreshStatus2 == obj4) {
                                                return obj4;
                                            }
                                            vaultService11 = vaultService9;
                                            vaultConnect9 = vaultConnect7;
                                            r7 = objRefreshStatus2;
                                            Result.m13175constructorimpl((String) r7);
                                            vaultService12 = vaultService11;
                                            vaultConnect10 = vaultConnect9;
                                            r12 = vaultService12;
                                            r14 = vaultConnect10;
                                            return Unit.INSTANCE;
                                        }
                                        str10 = str3;
                                        obj3 = coroutine_suspended;
                                        vaultEntry = null;
                                        Result.Companion companion1112 = Result.INSTANCE;
                                        VaultSites vaultSites117 = VaultSites.INSTANCE;
                                        c16441.L$0 = vaultConnect6;
                                        c16441.L$1 = context5;
                                        c16441.L$2 = vaultService6;
                                        c16441.L$3 = r19;
                                        c16441.L$4 = vaultEntrySave;
                                        c16441.label = 7;
                                        objRefreshStatus = vaultSites117.refreshStatus(context5, vaultEntrySave, str10, c16441);
                                        if (objRefreshStatus == obj3) {
                                            return obj3;
                                        }
                                        r10 = r19;
                                        vaultService8 = vaultService6;
                                        vaultEntry2 = vaultEntrySave;
                                        r8 = objRefreshStatus;
                                        obj7 = obj3;
                                        vaultConnect12 = vaultConnect6;
                                        z8 = z4;
                                        objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                        coroutine_suspended = vaultService8;
                                        context6 = context5;
                                        obj8 = vaultConnect12;
                                        obj6 = obj7;
                                        r11 = r10;
                                        z7 = z8;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = "";
                                        }
                                        str8 = (String) objM13175constructorimpl;
                                        Result.Companion companion1113 = Result.INSTANCE;
                                        VaultSites vaultSites118 = VaultSites.INSTANCE;
                                        c16441.L$0 = obj8;
                                        c16441.L$1 = context6;
                                        c16441.L$2 = coroutine_suspended;
                                        c16441.L$3 = r11;
                                        c16441.L$4 = vaultEntry2;
                                        c16441.L$5 = str8;
                                        c16441.label = 8;
                                        objCheckin = vaultSites118.checkin(context6, vaultEntry2, str10, c16441);
                                        r17 = objCheckin;
                                        r11 = r11;
                                        coroutine_suspended = coroutine_suspended;
                                        obj8 = obj8;
                                        z7 = z7;
                                        if (objCheckin == obj6) {
                                            return obj6;
                                        }
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                            objM13175constructorimpl2 = vaultEntry;
                                        }
                                        checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                        sb = new StringBuilder();
                                        sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                        vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                        if (vaultEntry4 != null) {
                                            status = vaultEntry4.getStatus();
                                            if (status != null) {
                                                String[] strArr10 = new String[4];
                                                strArr10[0] = status.getBalance();
                                                strArr10[r18] = status.getCredits();
                                                strArr10[2] = status.getPoints();
                                                strArr10[3] = status.getQuota();
                                                str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr10));
                                                if (str9 != null) {
                                                    sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                }
                                            }
                                        }
                                        if (checkinResult != null) {
                                            state = checkinResult.getState();
                                        } else {
                                            state = null;
                                        }
                                        if (Intrinsics.areEqual(state, "ok")) {
                                            sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                            break;
                                        }
                                        final String string10 = sb.toString();
                                        str = str;
                                        Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                        r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$49(string10, vaultEntry2, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    } catch (Throwable th33) {
                                        th = th33;
                                        r12 = vaultService15;
                                        r14 = vaultConnect16;
                                        str = TAG;
                                    }
                                    Log.w(str, r12.getId() + ": " + th.getMessage());
                                    r14.update(r12.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda23
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$50(th, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                case 5:
                                    vaultEntrySave = (VaultEntry) c16441.L$4;
                                    str6 = (String) c16441.L$3;
                                    VaultService vaultService16 = (VaultService) c16441.L$2;
                                    Context context7 = (Context) c16441.L$1;
                                    VaultConnect vaultConnect17 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        str11 = "oauth";
                                        str3 = "user";
                                        str = TAG;
                                        r6 = r19;
                                        obj4 = coroutine_suspended;
                                        context5 = context7;
                                        vaultConnect7 = vaultConnect17;
                                        z5 = true;
                                        vaultService9 = vaultService16;
                                        probe = (AutoKey.Probe) r6;
                                        if (Intrinsics.areEqual(probe.getOk(), Boxing.boxBoolean(false))) {
                                            VaultStore.INSTANCE.updateStatus(context5, vaultEntrySave.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda18
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$39(probe, (VaultStatus) obj10);
                                                }
                                            });
                                        }
                                        switch (str6.hashCode()) {
                                            case -1600397930:
                                                if (str6.equals("clipboard")) {
                                                    str7 = "复制按钮";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case -630421458:
                                                if (str6.equals("clipboard-native")) {
                                                    str7 = "剪贴板";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 105516695:
                                                if (str6.equals(str11)) {
                                                    str7 = "OAuth";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 106438291:
                                                if (str6.equals("paste")) {
                                                    str7 = "粘贴";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            case 1843485230:
                                                if (str6.equals(Routes.NETWORK)) {
                                                    str7 = "页面接口";
                                                } else {
                                                    str7 = "页面";
                                                }
                                                break;
                                            default:
                                                str7 = "页面";
                                                break;
                                        }
                                        ok = probe.getOk();
                                        if (Intrinsics.areEqual(ok, Boxing.boxBoolean(z5))) {
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda19
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$40(vaultEntrySave, context5, str7, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        } else if (Intrinsics.areEqual(ok, Boxing.boxBoolean(false))) {
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda20
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$41(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        } else {
                                            if (ok == null) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            vaultConnect7.update(vaultService9.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda21
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj10) {
                                                    return VaultConnect.runOneBounded$lambda$42(vaultEntrySave, context5, probe, (VaultConnect.Task) obj10);
                                                }
                                            });
                                        }
                                        Result.Companion companion1114 = Result.INSTANCE;
                                        VaultSites vaultSites119 = VaultSites.INSTANCE;
                                        c16441.L$0 = vaultConnect7;
                                        c16441.L$1 = vaultService9;
                                        c16441.L$2 = null;
                                        c16441.L$3 = null;
                                        c16441.L$4 = null;
                                        c16441.label = 6;
                                        objRefreshStatus2 = vaultSites119.refreshStatus(context5, vaultEntrySave, str3, c16441);
                                        if (objRefreshStatus2 == obj4) {
                                            return obj4;
                                        }
                                        vaultService11 = vaultService9;
                                        vaultConnect9 = vaultConnect7;
                                        r7 = objRefreshStatus2;
                                        Result.m13175constructorimpl((String) r7);
                                        vaultService12 = vaultService11;
                                        vaultConnect10 = vaultConnect9;
                                        r12 = vaultService12;
                                        r14 = vaultConnect10;
                                        return Unit.INSTANCE;
                                    } catch (Throwable th34) {
                                        th = th34;
                                        str = TAG;
                                        r12 = vaultService16;
                                        r14 = vaultConnect17;
                                    }
                                    break;
                                case 6:
                                    VaultService vaultService17 = (VaultService) c16441.L$1;
                                    VaultConnect vaultConnect18 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        str = TAG;
                                        r7 = r19;
                                        vaultService11 = vaultService17;
                                        vaultConnect9 = vaultConnect18;
                                        Result.m13175constructorimpl((String) r7);
                                        vaultService12 = vaultService11;
                                        vaultConnect10 = vaultConnect9;
                                        break;
                                    } catch (Throwable th35) {
                                        th3 = th35;
                                        str = TAG;
                                        vaultService10 = vaultService17;
                                        vaultConnect8 = vaultConnect18;
                                        Result.Companion companion20 = Result.INSTANCE;
                                        Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                        vaultService12 = vaultService10;
                                        vaultConnect10 = vaultConnect8;
                                        r12 = vaultService12;
                                        r14 = vaultConnect10;
                                        return Unit.INSTANCE;
                                    }
                                    r12 = vaultService12;
                                    r14 = vaultConnect10;
                                    return Unit.INSTANCE;
                                case 7:
                                    VaultEntry vaultEntry5 = (VaultEntry) c16441.L$4;
                                    String str12 = (String) c16441.L$3;
                                    VaultService vaultService18 = (VaultService) c16441.L$2;
                                    context5 = (Context) c16441.L$1;
                                    VaultConnect vaultConnect19 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        vaultEntry2 = vaultEntry5;
                                        str = TAG;
                                        r8 = r19;
                                        obj7 = coroutine_suspended;
                                        vaultEntry = null;
                                        z8 = true;
                                        r10 = str12;
                                        vaultConnect12 = vaultConnect19;
                                        vaultService8 = vaultService18;
                                        objM13175constructorimpl = Result.m13175constructorimpl((String) r8);
                                        coroutine_suspended = vaultService8;
                                        context6 = context5;
                                        obj8 = vaultConnect12;
                                        obj6 = obj7;
                                        r11 = r10;
                                        z7 = z8;
                                    } catch (Throwable th36) {
                                        th2 = th36;
                                        vaultEntrySave = vaultEntry5;
                                        str = TAG;
                                        obj5 = coroutine_suspended;
                                        vaultEntry = null;
                                        z6 = true;
                                        r9 = str12;
                                        vaultConnect11 = vaultConnect19;
                                        vaultService7 = vaultService18;
                                        Result.Companion companion21 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                        vaultEntry2 = vaultEntrySave;
                                        coroutine_suspended = vaultService7;
                                        context6 = context5;
                                        obj8 = vaultConnect11;
                                        obj6 = obj5;
                                        r11 = r9;
                                        z7 = z6;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = "";
                                        }
                                        str8 = (String) objM13175constructorimpl;
                                        Result.Companion companion1115 = Result.INSTANCE;
                                        VaultSites vaultSites1110 = VaultSites.INSTANCE;
                                        c16441.L$0 = obj8;
                                        c16441.L$1 = context6;
                                        c16441.L$2 = coroutine_suspended;
                                        c16441.L$3 = r11;
                                        c16441.L$4 = vaultEntry2;
                                        c16441.L$5 = str8;
                                        c16441.label = 8;
                                        objCheckin = vaultSites1110.checkin(context6, vaultEntry2, str10, c16441);
                                        r17 = objCheckin;
                                        r11 = r11;
                                        coroutine_suspended = coroutine_suspended;
                                        obj8 = obj8;
                                        z7 = z7;
                                        if (objCheckin == obj6) {
                                            return obj6;
                                        }
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                            objM13175constructorimpl2 = vaultEntry;
                                        }
                                        checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                        sb = new StringBuilder();
                                        sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                        vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                        if (vaultEntry4 != null) {
                                            status = vaultEntry4.getStatus();
                                            if (status != null) {
                                                String[] strArr11 = new String[4];
                                                strArr11[0] = status.getBalance();
                                                strArr11[r18] = status.getCredits();
                                                strArr11[2] = status.getPoints();
                                                strArr11[3] = status.getQuota();
                                                str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr11));
                                                if (str9 != null) {
                                                    sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                                }
                                            }
                                        }
                                        if (checkinResult != null) {
                                            state = checkinResult.getState();
                                        } else {
                                            state = null;
                                        }
                                        if (Intrinsics.areEqual(state, "ok")) {
                                            sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                            break;
                                        }
                                        final String string11 = sb.toString();
                                        str = str;
                                        Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                        r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj10) {
                                                return VaultConnect.runOneBounded$lambda$49(string11, vaultEntry2, (VaultConnect.Task) obj10);
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                        objM13175constructorimpl = "";
                                    }
                                    str8 = (String) objM13175constructorimpl;
                                    Result.Companion companion1116 = Result.INSTANCE;
                                    VaultSites vaultSites1111 = VaultSites.INSTANCE;
                                    c16441.L$0 = obj8;
                                    c16441.L$1 = context6;
                                    c16441.L$2 = coroutine_suspended;
                                    c16441.L$3 = r11;
                                    c16441.L$4 = vaultEntry2;
                                    c16441.L$5 = str8;
                                    c16441.label = 8;
                                    objCheckin = vaultSites1111.checkin(context6, vaultEntry2, str10, c16441);
                                    r17 = objCheckin;
                                    r11 = r11;
                                    coroutine_suspended = coroutine_suspended;
                                    obj8 = obj8;
                                    z7 = z7;
                                    if (objCheckin == obj6) {
                                        return obj6;
                                    }
                                    objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                    r13 = coroutine_suspended;
                                    r16 = r11;
                                    r15 = obj8;
                                    r18 = z7;
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        objM13175constructorimpl2 = vaultEntry;
                                    }
                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                    sb = new StringBuilder();
                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                    if (vaultEntry4 != null) {
                                        status = vaultEntry4.getStatus();
                                        if (status != null) {
                                            String[] strArr12 = new String[4];
                                            strArr12[0] = status.getBalance();
                                            strArr12[r18] = status.getCredits();
                                            strArr12[2] = status.getPoints();
                                            strArr12[3] = status.getQuota();
                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr12));
                                            if (str9 != null) {
                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                            }
                                        }
                                    }
                                    if (checkinResult != null) {
                                        state = checkinResult.getState();
                                    } else {
                                        state = null;
                                    }
                                    if (Intrinsics.areEqual(state, "ok")) {
                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                        break;
                                    }
                                    final String string12 = sb.toString();
                                    str = str;
                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$49(string12, vaultEntry2, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                case 8:
                                    String str13 = (String) c16441.L$5;
                                    vaultEntry3 = (VaultEntry) c16441.L$4;
                                    r11 = (String) c16441.L$3;
                                    coroutine_suspended = (VaultService) c16441.L$2;
                                    context6 = (Context) c16441.L$1;
                                    obj8 = (VaultConnect) c16441.L$0;
                                    try {
                                        ResultKt.throwOnFailure(r19);
                                        str8 = str13;
                                        vaultEntry2 = vaultEntry3;
                                        str = TAG;
                                        r17 = r19;
                                        vaultEntry = null;
                                        z7 = true;
                                        r11 = r11;
                                        coroutine_suspended = coroutine_suspended;
                                        obj8 = obj8;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((VaultSites.CheckinResult) r17);
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                    } catch (Throwable th37) {
                                        th4 = th37;
                                        str8 = str13;
                                        str = TAG;
                                        vaultEntry = null;
                                        z7 = true;
                                        Result.Companion companion22 = Result.INSTANCE;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                                        vaultEntry2 = vaultEntry3;
                                        r13 = coroutine_suspended;
                                        r16 = r11;
                                        r15 = obj8;
                                        r18 = z7;
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        objM13175constructorimpl2 = vaultEntry;
                                    }
                                    checkinResult = (VaultSites.CheckinResult) objM13175constructorimpl2;
                                    sb = new StringBuilder();
                                    sb.append(INSTANCE.tc(context6, "已保存网站登录", "Web login saved"));
                                    vaultEntry4 = VaultStore.INSTANCE.get(context6, vaultEntry2.getId());
                                    if (vaultEntry4 != null) {
                                        status = vaultEntry4.getStatus();
                                        if (status != null) {
                                            String[] strArr13 = new String[4];
                                            strArr13[0] = status.getBalance();
                                            strArr13[r18] = status.getCredits();
                                            strArr13[2] = status.getPoints();
                                            strArr13[3] = status.getQuota();
                                            str9 = (String) CollectionsKt.firstOrNull(CollectionsKt.listOfNotNull((Object[]) strArr13));
                                            if (str9 != null) {
                                                sb.append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(str9);
                                            }
                                        }
                                    }
                                    if (checkinResult != null) {
                                        state = checkinResult.getState();
                                    } else {
                                        state = null;
                                    }
                                    if (Intrinsics.areEqual(state, "ok")) {
                                        sb.append(INSTANCE.tc(context6, " · 已签到", " · checked in"));
                                        break;
                                    }
                                    final String string13 = sb.toString();
                                    str = str;
                                    Log.i(str, r13.getId() + ": connected (" + r16 + ") status=" + str8);
                                    r15.update(r13.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj10) {
                                            return VaultConnect.runOneBounded$lambda$49(string13, vaultEntry2, (VaultConnect.Task) obj10);
                                        }
                                    });
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th38) {
                            th = th38;
                            r14 = obj9;
                            str = str;
                            r12 = vaultService6;
                        }
                    } catch (CancellationException e5) {
                        throw e5;
                    }
                } catch (Throwable th39) {
                    th = th39;
                    str = TAG;
                    r14 = "cookie";
                }
            } catch (Throwable th40) {
                str = str;
                th = th40;
                r12 = coroutine_suspended;
                r14 = obj8;
            }
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$26(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.CONNECTING, INSTANCE.tc($app, "连接中…", "Connecting…"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$27(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.NEEDS_YOU, INSTANCE.tc($app, "在打开的页面里点「授权」", "Tap Authorize on the page that opened"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runOneBounded$lambda$29(VaultService $s, final String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        INSTANCE.update($s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultConnect.runOneBounded$lambda$29$lambda$28(step, (VaultConnect.Task) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$29$lambda$28(String $step, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.NEEDS_YOU, $step, null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$30(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.SKIPPED, INSTANCE.tc($app, Conversation.CANCELLED_OUTCOME, "Cancelled"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$31(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.NEEDS_YOU, INSTANCE.tc($app, "在打开的页面里点「授权」", "Tap Authorize on the page that opened"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runOneBounded$lambda$33(VaultService $s, final String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        INSTANCE.update($s.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultConnect$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultConnect.runOneBounded$lambda$33$lambda$32(step, (VaultConnect.Task) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$33$lambda$32(String $step, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.CONNECTING, $step, null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$34(AutoKey.Result $r, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.NEEDS_YOU, ((AutoKey.Result.Handoff) $r).getReason(), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$35(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.SKIPPED, INSTANCE.tc($app, Conversation.CANCELLED_OUTCOME, "Cancelled"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$36(AutoKey.Result $r, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.NEEDS_YOU, ((AutoKey.Result.Handoff) $r).getReason(), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$37(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.SKIPPED, INSTANCE.tc($app, Conversation.CANCELLED_OUTCOME, "Cancelled"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$38(Context $app, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.CONNECTING, INSTANCE.tc($app, "保存并探测…", "Saving and probing…"), null, null, false, 115, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus runOneBounded$lambda$39(AutoKey.Probe $pr, VaultStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((127 & 1) != 0 ? it.balance : null, (127 & 2) != 0 ? it.points : null, (127 & 4) != 0 ? it.credits : null, (127 & 8) != 0 ? it.quota : null, (127 & 16) != 0 ? it.expiry : null, (127 & 32) != 0 ? it.updatedAt : System.currentTimeMillis(), (127 & 64) != 0 ? it.error : "HTTP 401 · " + $pr.getDetail(), (127 & 128) != 0 ? it.lastCheckinAt : 0L, (127 & 256) != 0 ? it.lastCheckinState : null, (127 & 512) != 0 ? it.lastCheckinMessage : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$40(VaultEntry $entry, Context $app, String $viaZh, AutoKey.Probe $pr, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.CONNECTED, INSTANCE.tc($app, "已自动获取 Key · 来自" + $viaZh + ScheduledTaskDetailModel.CARD_SEPARATOR + $pr.getDetail(), "Key fetched automatically · " + $pr.getDetail()), $entry.getId(), null, true, 35, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$41(VaultEntry $entry, Context $app, AutoKey.Probe $pr, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.FAILED, INSTANCE.tc($app, "读到的 Key 没通过探测：" + $pr.getDetail(), "Captured key failed the probe: " + $pr.getDetail()), $entry.getId(), null, false, 99, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$42(VaultEntry $entry, Context $app, AutoKey.Probe $pr, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.UNVERIFIED, INSTANCE.tc($app, "已保存 Key · " + $pr.getDetail(), "Key saved · " + $pr.getDetail()), $entry.getId(), null, false, 99, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$49(String $summary, VaultEntry $entry, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Task.copy$default(it, null, null, Phase.CONNECTED, $summary, $entry.getId(), null, false, 99, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task runOneBounded$lambda$50(Throwable $e, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Phase phase = Phase.FAILED;
        String message = $e.getMessage();
        if (message == null) {
            message = $e.getClass().getSimpleName();
        }
        String str = message;
        Intrinsics.checkNotNull(str);
        return Task.copy$default(it, null, null, phase, str, null, null, false, 115, null);
    }

    public final String cookiesFor(VaultService s) {
        Intrinsics.checkNotNullParameter(s, "s");
        CookieManager cm = CookieManager.getInstance();
        Iterable $this$mapNotNull$iv = s.getDomains();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String d = (String) element$iv$iv$iv;
            String it = cm.getCookie("https://" + d);
            if (it == null || StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                destination$iv$iv.add(it);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.distinct((List) destination$iv$iv), ReadableCore.clauseSeparatorKey, null, null, 0, null, null, 62, null);
    }

    private final VaultEntry save(Context app, VaultService s, String username, String secret, String kind) {
        Object element$iv;
        VaultEntry base;
        boolean z;
        Iterable $this$firstOrNull$iv = VaultStore.INSTANCE.entries(app).getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            VaultEntry it2 = (VaultEntry) element$iv;
            if (Intrinsics.areEqual(it2.getServiceId(), s.getId()) || s.matchesSite(it2.getSite())) {
                if (Intrinsics.areEqual(it2.getKind(), kind) && (username == null || Intrinsics.areEqual(it2.getUsername(), username))) {
                    z = true;
                }
            }
            z = false;
        } while (!z);
        VaultEntry existing = (VaultEntry) element$iv;
        if (existing == null) {
            String strNewId = VaultStore.INSTANCE.newId();
            String name = (String) CollectionsKt.firstOrNull((List) s.getDomains());
            if (name == null) {
                name = s.getName();
            }
            base = new VaultEntry(strNewId, name, username == null ? "" : username, VaultServices.INSTANCE.legacyCategory(s.getCat()), null, null, VaultPermission.ASK, s.getManifest(), null, null, null, null, null, 0L, 0L, 32560, null);
        } else {
            base = existing;
        }
        VaultStore vaultStore = VaultStore.INSTANCE;
        String id = s.getId();
        VaultStatus status = base.getStatus();
        return vaultStore.upsert(app, base.copy((32511 & 1) != 0 ? base.id : null, (32511 & 2) != 0 ? base.site : null, (32511 & 4) != 0 ? base.username : null, (32511 & 8) != 0 ? base.category : null, (32511 & 16) != 0 ? base.secretEnc : null, (32511 & 32) != 0 ? base.notes : null, (32511 & 64) != 0 ? base.permission : null, (32511 & 128) != 0 ? base.manifestId : null, (32511 & 256) != 0 ? base.status : status != null ? status.copy((127 & 1) != 0 ? status.balance : null, (127 & 2) != 0 ? status.points : null, (127 & 4) != 0 ? status.credits : null, (127 & 8) != 0 ? status.quota : null, (127 & 16) != 0 ? status.expiry : null, (127 & 32) != 0 ? status.updatedAt : 0L, (127 & 64) != 0 ? status.error : null, (127 & 128) != 0 ? status.lastCheckinAt : 0L, (127 & 256) != 0 ? status.lastCheckinState : null, (127 & 512) != 0 ? status.lastCheckinMessage : null) : null, (32511 & 512) != 0 ? base.serviceId : id, (32511 & 1024) != 0 ? base.kind : kind, (32511 & 2048) != 0 ? base.member : null, (32511 & 4096) != 0 ? base.identity : null, (32511 & 8192) != 0 ? base.createdAt : 0L, (32511 & 16384) != 0 ? base.updatedAt : 0L), secret);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object openRouterPkce(Context app, Continuation<? super String> continuation) throws Throwable {
        C16421 c16421;
        String verifier;
        Ref.ObjectRef server;
        Object objWithTimeout;
        OAuthCallbackServer oAuthCallbackServer;
        OAuthCallbackServer oAuthCallbackServer2;
        String code;
        OAuthForegroundGate oAuthForegroundGate;
        Object objWithContext;
        if (continuation instanceof C16421) {
            c16421 = (C16421) continuation;
            if ((c16421.label & Integer.MIN_VALUE) != 0) {
                c16421.label -= Integer.MIN_VALUE;
            } else {
                c16421 = new C16421(continuation);
            }
        } else {
            c16421 = new C16421(continuation);
        }
        Object $result = c16421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16421.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                byte[] bytes = new byte[64];
                new SecureRandom().nextBytes(bytes);
                verifier = openRouterPkce$b64(bytes);
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                Intrinsics.checkNotNull(verifier);
                byte[] bytes2 = verifier.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes2);
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                String challenge = openRouterPkce$b64(bArrDigest);
                Ref.ObjectRef server2 = new Ref.ObjectRef();
                try {
                    VaultConnect$openRouterPkce$code$1 vaultConnect$openRouterPkce$code$1 = new VaultConnect$openRouterPkce$code$1(server2, challenge, app, null);
                    c16421.L$0 = verifier;
                    c16421.L$1 = server2;
                    c16421.label = 1;
                    objWithTimeout = TimeoutKt.withTimeout(600000L, vaultConnect$openRouterPkce$code$1, c16421);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    server = server2;
                    String str = (String) objWithTimeout;
                    oAuthCallbackServer2 = (OAuthCallbackServer) server.element;
                    if (oAuthCallbackServer2 != null) {
                        oAuthCallbackServer2.stop();
                    }
                    code = str;
                    oAuthForegroundGate = OAuthForegroundGate.INSTANCE;
                    c16421.L$0 = verifier;
                    c16421.L$1 = code;
                    c16421.label = 2;
                    if (oAuthForegroundGate.awaitForeground(TAG, c16421) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(code, verifier, null);
                    c16421.L$0 = null;
                    c16421.L$1 = null;
                    c16421.label = 3;
                    objWithContext = BuildersKt.withContext(io2, anonymousClass2, c16421);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                    return objWithContext;
                } catch (Throwable th) {
                    th = th;
                    server = server2;
                    oAuthCallbackServer = (OAuthCallbackServer) server.element;
                    if (oAuthCallbackServer != null) {
                        oAuthCallbackServer.stop();
                    }
                    throw th;
                }
            case 1:
                server = (Ref.ObjectRef) c16421.L$1;
                verifier = (String) c16421.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithTimeout = $result;
                    String str2 = (String) objWithTimeout;
                    oAuthCallbackServer2 = (OAuthCallbackServer) server.element;
                    if (oAuthCallbackServer2 != null) {
                        oAuthCallbackServer2.stop();
                    }
                    code = str2;
                    oAuthForegroundGate = OAuthForegroundGate.INSTANCE;
                    c16421.L$0 = verifier;
                    c16421.L$1 = code;
                    c16421.label = 2;
                    if (oAuthForegroundGate.awaitForeground(TAG, c16421) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CoroutineDispatcher io3 = Dispatchers.getIO();
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(code, verifier, null);
                    c16421.L$0 = null;
                    c16421.L$1 = null;
                    c16421.label = 3;
                    objWithContext = BuildersKt.withContext(io3, anonymousClass3, c16421);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                    return objWithContext;
                } catch (Throwable th2) {
                    th = th2;
                    oAuthCallbackServer = (OAuthCallbackServer) server.element;
                    if (oAuthCallbackServer != null) {
                        oAuthCallbackServer.stop();
                    }
                    throw th;
                }
            case 2:
                code = (String) c16421.L$1;
                verifier = (String) c16421.L$0;
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io4 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass4 = new AnonymousClass2(code, verifier, null);
                c16421.L$0 = null;
                c16421.L$1 = null;
                c16421.label = 3;
                objWithContext = BuildersKt.withContext(io4, anonymousClass4, c16421);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                return objWithContext;
            case 3:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
                return objWithContext;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final String openRouterPkce$b64(byte[] b) {
        return Base64.encodeToString(b, 11);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$2, reason: invalid class name */
    /* JADX INFO: compiled from: VaultConnect.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConnect$openRouterPkce$2", f = "VaultConnect.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $verifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$code = str;
            this.$verifier = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$code, this.$verifier, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    URLConnection uRLConnectionOpenConnection = new URL(OpenRouterAuth.KEYS_URL).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                    conn.setRequestMethod(ShareTarget.METHOD_POST);
                    boolean z = true;
                    conn.setDoOutput(true);
                    conn.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
                    conn.setReadTimeout(20000);
                    conn.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                    conn.setRequestProperty("HTTP-Referer", "https://github.com/dl1991/OpenMinis");
                    conn.setRequestProperty("X-Title", OpenRouterAuth.KEY_LABEL);
                    try {
                        OutputStream outputStream = conn.getOutputStream();
                        try {
                            OutputStream it = outputStream;
                            String string = new JSONObject().put("code", this.$code).put("code_verifier", this.$verifier).put("code_challenge_method", "S256").toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            byte[] bytes = string.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            it.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            String str = null;
                            CloseableKt.closeFinally(outputStream, null);
                            int responseCode = conn.getResponseCode();
                            InputStream inputStream = 200 <= responseCode && responseCode < 300 ? conn.getInputStream() : conn.getErrorStream();
                            if (inputStream != null) {
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                try {
                                    BufferedReader it2 = bufferedReader;
                                    String text = TextStreamsKt.readText(it2);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    str = text;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (str == null) {
                                str = "";
                            }
                            String body = str;
                            int responseCode2 = conn.getResponseCode();
                            if (200 > responseCode2 || responseCode2 >= 300) {
                                z = false;
                            }
                            if (!z) {
                                throw new IllegalStateException(("OpenRouter HTTP " + conn.getResponseCode()).toString());
                            }
                            String string2 = new JSONObject(body).getString("key");
                            conn.disconnect();
                            return string2;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(outputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        conn.disconnect();
                        throw th5;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final String findKey(VaultService s, String pageText) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(pageText, "pageText");
        String rx = s.getKeyRegex();
        if (rx == null) {
            return null;
        }
        boolean z = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultConnect vaultConnect = this;
            MatchResult matchResultFind$default = Regex.find$default(new Regex("(?<![A-Za-z0-9_\\-])" + rx + "(?![A-Za-z0-9_\\-])"), pageText, 0, 2, null);
            objM13175constructorimpl = Result.m13175constructorimpl(matchResultFind$default != null ? matchResultFind$default.getValue() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String it = (String) objM13175constructorimpl;
        if (it == null) {
            return null;
        }
        if (it.length() >= 20 && !StringsKt.contains$default((CharSequence) it, (CharSequence) "•", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) it, (CharSequence) ProxyConfig.MATCH_ALL_SCHEMES, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) it, (CharSequence) "...", false, 2, (Object) null)) {
            z = true;
        }
        if (z) {
            return it;
        }
        return null;
    }

    private final String tc(Context ctx, String zh, String en) {
        return LangKt.tc(ctx, zh, en);
    }
}
