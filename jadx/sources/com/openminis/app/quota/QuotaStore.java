package com.openminis.app.quota;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.auth.ClaudeCliMimicryHeaders;
import com.openminis.app.auth.ClaudeOAuthManager;
import com.openminis.app.auth.KimiOAuthManager;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.auth.OpenAIOAuthManager;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.provider.OpenCodeSessionHeader;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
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
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\b\u00101\u001a\u00020/H\u0002J\b\u00102\u001a\u00020/H\u0002J\u0006\u00103\u001a\u00020/J\u000e\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020$J\u0016\u00106\u001a\u00020/2\u0006\u00105\u001a\u00020$2\u0006\u00107\u001a\u00020$J\u000e\u00108\u001a\u00020/2\u0006\u00105\u001a\u00020$J\u000e\u00109\u001a\u00020)2\u0006\u00105\u001a\u00020$J\u0016\u0010:\u001a\u00020/2\u0006\u00105\u001a\u00020$2\u0006\u00107\u001a\u00020$J0\u0010;\u001a\u00020\u001c2\u0006\u00105\u001a\u00020$2\u0006\u0010<\u001a\u00020)2\u0006\u00107\u001a\u00020$2\b\b\u0002\u0010=\u001a\u00020)H\u0086@¢\u0006\u0002\u0010>J.\u0010?\u001a\u00020\u001c2\u0006\u00105\u001a\u00020$2\u0006\u0010<\u001a\u00020)2\u0006\u00107\u001a\u00020$2\u0006\u0010=\u001a\u00020)H\u0082@¢\u0006\u0002\u0010>J>\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020$2\u0006\u0010<\u001a\u00020)2\u0006\u00107\u001a\u00020$H\u0082@¢\u0006\u0002\u0010GJ\u0012\u0010J\u001a\u0004\u0018\u00010$2\u0006\u00105\u001a\u00020$H\u0002J$\u0010K\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0L2\u0006\u0010M\u001a\u00020N2\u0006\u0010C\u001a\u00020DH\u0002J0\u0010O\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020$2\u0006\u0010E\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020T2\u0006\u0010<\u001a\u00020)H\u0002J\u0018\u0010U\u001a\u00020\u001c2\u0006\u00105\u001a\u00020$2\u0006\u00107\u001a\u00020VH\u0002J\u0010\u0010W\u001a\u00020/2\u0006\u00105\u001a\u00020$H\u0002J\u0010\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u001bH\u0002J \u0010[\u001a\u00020/2\u0006\u00105\u001a\u00020$2\u0006\u0010E\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020$H\u0002J\u0010\u0010]\u001a\u00020/2\u0006\u00105\u001a\u00020$H\u0002J \u0010^\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u00105\u001a\u00020$2\u0006\u0010`\u001a\u00020\u001bH\u0002J\b\u0010a\u001a\u00020/H\u0002J\u0016\u0010b\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020N2\u0006\u00105\u001a\u00020$J*\u0010f\u001a\u00020/2\u0006\u00105\u001a\u00020$2\u0006\u0010M\u001a\u00020N2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0LJ\u0016\u0010h\u001a\u00020/2\u0006\u00107\u001a\u00020$H\u0082@¢\u0006\u0002\u0010iJ\n\u0010j\u001a\u0004\u0018\u00010kH\u0002J\b\u0010l\u001a\u00020/H\u0002J\b\u0010m\u001a\u00020/H\u0002J\b\u0010n\u001a\u00020/H\u0002J\u000e\u0010o\u001a\u00020p2\u0006\u0010M\u001a\u00020NJ\u0012\u0010q\u001a\u0004\u0018\u00010r2\u0006\u0010Z\u001a\u00020$H\u0002J\u000e\u0010s\u001a\u00020D2\u0006\u0010q\u001a\u00020rJ\u000e\u0010t\u001a\u00020)2\u0006\u0010q\u001a\u00020rJ\u0012\u0010F\u001a\u0004\u0018\u00010$2\u0006\u0010q\u001a\u00020rH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0#j\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r`%X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010&\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020'0#j\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020'`%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020$0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010c\u001a\u0012\u0012\u0004\u0012\u00020$0dj\b\u0012\u0004\u0012\u00020$`eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/openminis/app/quota/QuotaStore;", "", "<init>", "()V", "freshnessPolicy", "Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "getFreshnessPolicy", "()Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "thresholds", "Lcom/openminis/app/quota/QuotaThresholds;", "getThresholds", "()Lcom/openminis/app/quota/QuotaThresholds;", "FOREGROUND_TICK_MS", "", "POST_FOREGROUND_SETTLE_MS", "RECENT_USE_WINDOW_MS", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/quota/QuotaState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "singleFlight", "Lcom/openminis/app/quota/QuotaSingleFlight;", "Lcom/openminis/app/quota/QuotaSubjectID;", "Lcom/openminis/app/quota/QuotaRefreshResult;", "appContext", "Landroid/content/Context;", "repository", "Lcom/openminis/app/data/repository/ProviderRepository;", "lock", "lastViewed", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "watchCounts", "", "loaded", "", "started", "persistJob", "Lkotlinx/coroutines/Job;", "foregroundJob", RootControl.KEY_START, "", "context", "becameActive", "resignedActive", "credentialsChanged", "noteViewed", "instanceId", "beginWatching", HelperHandoff.KEY_REASON, "endWatching", "isWatched", "refreshIfDue", "refresh", "forced", "attended", "(Ljava/lang/String;ZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshOffMain", "performFetch", "adapter", "Lcom/openminis/app/quota/ProviderQuotaAdapter;", "d", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "subjectId", "credential", "(Lcom/openminis/app/quota/ProviderQuotaAdapter;Lcom/openminis/app/quota/QuotaInstanceDescriptor;Lcom/openminis/app/quota/QuotaSubjectID;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loggedResponseShapes", "", "debugEndpointOverride", "extraHeaders", "", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "recordFailure", "fe", "Lcom/openminis/app/quota/QuotaFetchError;", "adapterId", "capKey", "Lcom/openminis/app/quota/QuotaCapabilityKey;", AppsAfterTask.KEY_NOTE, "Lcom/openminis/app/quota/QuotaSubject$NotConfiguredReason;", "clearNote", "newSubject", "Lcom/openminis/app/quota/QuotaSubject;", "id", HelperHandoff.METHOD_ATTACH, "maskedKey", "detach", "removeInstance", "st", "sid", "pruneDeletedInstances", "subscriptionSubject", "loggedObservationInstances", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "observeSubscriptionHeaders", "headers", "refreshDue", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeFile", "Ljava/io/File;", "ensureLoaded", "schedulePersist", "flushPersist", "policy", "Lcom/openminis/app/quota/QuotaRefreshPolicy;", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "descriptor", "isOpenCodeChannel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaStore {
    public static final int $stable;
    private static final long FOREGROUND_TICK_MS = 60000;
    private static final long POST_FOREGROUND_SETTLE_MS = 3000;
    private static final long RECENT_USE_WINDOW_MS = 1800000;
    private static Context appContext;
    private static Job foregroundJob;
    private static volatile boolean loaded;
    private static final HashSet<String> loggedObservationInstances;
    private static final Set<String> loggedResponseShapes;
    private static Job persistJob;
    private static ProviderRepository repository;
    private static volatile boolean started;
    public static final QuotaStore INSTANCE = new QuotaStore();
    private static final QuotaFreshnessPolicy freshnessPolicy = new QuotaFreshnessPolicy(0, 0, 0, 7, null);
    private static final QuotaThresholds thresholds = new QuotaThresholds(null, null, null, 7, null);
    private static final MutableStateFlow<QuotaState> _state = StateFlowKt.MutableStateFlow(new QuotaState(null, null, null, null, null, null, null, null, 255, null));
    private static final StateFlow<QuotaState> state = FlowKt.asStateFlow(_state);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final QuotaSingleFlight<QuotaSubjectID, QuotaRefreshResult> singleFlight = new QuotaSingleFlight<>(scope);
    private static final Object lock = new Object();
    private static final HashMap<String, Long> lastViewed = new HashMap<>();
    private static final HashMap<String, Integer> watchCounts = new HashMap<>();

    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QuotaVendor.values().length];
            try {
                iArr[QuotaVendor.claudeSubscription.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaVendor.codexSubscription.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProviderType.values().length];
            try {
                iArr2[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[ProviderType.anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[ProviderType.gemini.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ProviderType.antigravity.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ProviderType.openRouter.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ProviderType.openAIResponses.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[ProviderType.xAI.ordinal()] = 7;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[ProviderType.kimiCode.ordinal()] = 8;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[ProviderType.githubCopilot.ordinal()] = 9;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[ProviderType.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$performFetch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore", f = "QuotaStore.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {471}, m = "performFetch", n = {"this", "adapter", "d", "subjectId", "instanceIds", "ctx", "forced", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "J$0"})
    static final class C16751 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C16751(Continuation<? super C16751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuotaStore.this.performFetch(null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshDue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore", f = "QuotaStore.kt", i = {0}, l = {796}, m = "refreshDue", n = {HelperHandoff.KEY_REASON}, s = {"L$0"})
    static final class C16771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16771(Continuation<? super C16771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuotaStore.this.refreshDue(null, this);
        }
    }

    private QuotaStore() {
    }

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        loggedResponseShapes = setSynchronizedSet;
        loggedObservationInstances = new HashSet<>();
        $stable = 8;
    }

    public final QuotaFreshnessPolicy getFreshnessPolicy() {
        return freshnessPolicy;
    }

    public final QuotaThresholds getThresholds() {
        return thresholds;
    }

    public final StateFlow<QuotaState> getState() {
        return state;
    }

    public final void start(Context context, ProviderRepository repository2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository2, "repository");
        synchronized (lock) {
            if (started) {
                return;
            }
            started = true;
            appContext = context.getApplicationContext();
            repository = repository2;
            Unit unit = Unit.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getMain(), null, new C16822(null), 2, null);
            BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new C16833(repository2, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$start$2", f = "QuotaStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16822(Continuation<? super C16822> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16822(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.openminis.app.quota.QuotaStore.start.2.1
                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public void onStart(LifecycleOwner owner) {
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            QuotaStore.INSTANCE.becameActive();
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public void onStop(LifecycleOwner owner) {
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            QuotaStore.INSTANCE.resignedActive();
                        }
                    });
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$start$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$start$3", f = "QuotaStore.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
    static final class C16833 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProviderRepository $repository;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16833(ProviderRepository providerRepository, Continuation<? super C16833> continuation) {
            super(2, continuation);
            this.$repository = providerRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16833(this.$repository, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16833) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    QuotaStore.INSTANCE.ensureLoaded();
                    AppLogger.INSTANCE.info("Quota", "[Quota] started - subjects=" + ((QuotaState) QuotaStore._state.getValue()).getSubjects().size() + " pools=" + ((QuotaState) QuotaStore._state.getValue()).getPools().size());
                    this.label = 1;
                    if (this.$repository.awaitConfigLoaded(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            QuotaStore.INSTANCE.pruneDeletedInstances();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$becameActive$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$becameActive$1", f = "QuotaStore.kt", i = {0, 1, 2, 3}, l = {250, 251, 253, 254}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0066  */
        /* JADX WARN: Code duplicated, block: B:21:0x0077 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x008a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0088 -> B:17:0x0060). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                switch(r1) {
                    case 0: goto L34;
                    case 1: goto L2c;
                    case 2: goto L24;
                    case 3: goto L1b;
                    case 4: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L11:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                r2 = r6
                goto L8b
            L1b:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                r2 = r6
                goto L78
            L24:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5f
            L2c:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4c
            L34:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                r2 = r6
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r6.L$0 = r1
                r3 = 1
                r6.label = r3
                r3 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
                if (r2 != r0) goto L4c
                return r0
            L4c:
                com.openminis.app.quota.QuotaStore r2 = com.openminis.app.quota.QuotaStore.INSTANCE
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.L$0 = r1
                r4 = 2
                r6.label = r4
                java.lang.String r4 = "didBecomeActive"
                java.lang.Object r2 = com.openminis.app.quota.QuotaStore.access$refreshDue(r2, r4, r3)
                if (r2 != r0) goto L5f
                return r0
            L5f:
                r2 = r6
            L60:
                boolean r3 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r3 == 0) goto L8c
                r3 = r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r2.L$0 = r1
                r4 = 3
                r2.label = r4
                r4 = 60000(0xea60, double:2.9644E-319)
                java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
                if (r3 != r0) goto L78
                return r0
            L78:
                com.openminis.app.quota.QuotaStore r3 = com.openminis.app.quota.QuotaStore.INSTANCE
                r4 = r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r2.L$0 = r1
                r5 = 4
                r2.label = r5
                java.lang.String r5 = "tick"
                java.lang.Object r3 = com.openminis.app.quota.QuotaStore.access$refreshDue(r3, r5, r4)
                if (r3 != r0) goto L8b
                return r0
            L8b:
                goto L60
            L8c:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.quota.QuotaStore.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void becameActive() {
        Job job = foregroundJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        foregroundJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resignedActive() {
        Job job = foregroundJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        foregroundJob = null;
        BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new C16811(null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$resignedActive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$resignedActive$1", f = "QuotaStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16811(Continuation<? super C16811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16811(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    QuotaStore.INSTANCE.flushPersist();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void credentialsChanged() {
        QuotaState value;
        QuotaState it;
        List recent;
        if (started) {
            MutableStateFlow<QuotaState> mutableStateFlow = _state;
            do {
                value = mutableStateFlow.getValue();
                it = value;
            } while (!mutableStateFlow.compareAndSet(value, it.copy((222 & 1) != 0 ? it.subjects : null, (222 & 2) != 0 ? it.pools : null, (222 & 4) != 0 ? it.bindings : null, (222 & 8) != 0 ? it.capabilities : null, (222 & 16) != 0 ? it.summaries : null, (222 & 32) != 0 ? it.instanceSubjects : null, (222 & 64) != 0 ? it.instanceNotes : MapsKt.emptyMap(), (222 & 128) != 0 ? it.refreshingInstanceIds : null)));
            long now = System.currentTimeMillis();
            synchronized (lock) {
                Map $this$filter$iv = lastViewed;
                Map destination$iv$iv = new LinkedHashMap();
                for (Map.Entry<String, Long> entry : $this$filter$iv.entrySet()) {
                    if (now - entry.getValue().longValue() < 1800000) {
                        destination$iv$iv.put(entry.getKey(), entry.getValue());
                    }
                }
                recent = CollectionsKt.toList(destination$iv$iv.keySet());
            }
            if (recent.isEmpty()) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(recent, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$credentialsChanged$2, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$credentialsChanged$2", f = "QuotaStore.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $recent;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$recent = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$recent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Iterator<String> it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it = this.$recent.iterator();
                    break;
                case 1:
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                String id = it.next();
                this.L$0 = it;
                this.label = 1;
                if (QuotaStore.refresh$default(QuotaStore.INSTANCE, id, false, "credentialChanged", false, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void noteViewed(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        synchronized (lock) {
            lastViewed.put(instanceId, Long.valueOf(System.currentTimeMillis()));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void beginWatching(String instanceId, String reason) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (lock) {
            HashMap<String, Integer> map = watchCounts;
            Integer num = watchCounts.get(instanceId);
            map.put(instanceId, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            Unit unit = Unit.INSTANCE;
        }
        refreshIfDue(instanceId, reason);
    }

    public final void endWatching(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        synchronized (lock) {
            Integer num = watchCounts.get(instanceId);
            if (num != null) {
                int n = num.intValue();
                if (n <= 1) {
                    watchCounts.remove(instanceId);
                } else {
                    watchCounts.put(instanceId, Integer.valueOf(n - 1));
                    Unit unit = Unit.INSTANCE;
                }
                noteViewed(instanceId);
            }
        }
    }

    public final boolean isWatched(String instanceId) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        synchronized (lock) {
            zContainsKey = watchCounts.containsKey(instanceId);
        }
        return zContainsKey;
    }

    public final void refreshIfDue(String instanceId, String reason) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (started) {
            noteViewed(instanceId);
            ProviderInstance instance = instance(instanceId);
            if (instance != null && instance.isEnabled()) {
                QuotaInstanceDescriptor d = descriptor(instance);
                if (QuotaAdapterRegistry.INSTANCE.adapter(d).capability(d).getActive()) {
                    QuotaState st = _state.getValue();
                    QuotaSubjectID sid = st.getInstanceSubjects().get(instanceId);
                    if (sid != null) {
                        QuotaRefreshGate quotaRefreshGate = QuotaRefreshGate.INSTANCE;
                        QuotaSubject quotaSubject = st.getSubjects().get(sid);
                        if (!QuotaRefreshGate.decide$default(quotaRefreshGate, quotaSubject != null ? quotaSubject.getLastRefresh() : null, System.currentTimeMillis(), false, policy(sid.getVendor()), false, 16, null).isAllowed()) {
                            return;
                        }
                    }
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16781(instanceId, reason, null), 3, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshIfDue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshIfDue$1", f = "QuotaStore.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {})
    static final class C16781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $instanceId;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16781(String str, String str2, Continuation<? super C16781> continuation) {
            super(2, continuation);
            this.$instanceId = str;
            this.$reason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16781(this.$instanceId, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (QuotaStore.refresh$default(QuotaStore.INSTANCE, this.$instanceId, false, this.$reason, false, this, 8, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object refresh$default(QuotaStore quotaStore, String str, boolean z, String str2, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        return quotaStore.refresh(str, z, str2, z2, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refresh$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/quota/QuotaRefreshResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refresh$2", f = "QuotaStore.kt", i = {}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C16762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuotaRefreshResult>, Object> {
        final /* synthetic */ boolean $attended;
        final /* synthetic */ boolean $forced;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16762(String str, boolean z, String str2, boolean z2, Continuation<? super C16762> continuation) {
            super(2, continuation);
            this.$instanceId = str;
            this.$forced = z;
            this.$reason = str2;
            this.$attended = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16762(this.$instanceId, this.$forced, this.$reason, this.$attended, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuotaRefreshResult> continuation) {
            return ((C16762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRefreshOffMain = QuotaStore.INSTANCE.refreshOffMain(this.$instanceId, this.$forced, this.$reason, this.$attended, this);
                    return objRefreshOffMain == coroutine_suspended ? coroutine_suspended : objRefreshOffMain;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object refresh(String instanceId, boolean forced, String reason, boolean attended, Continuation<? super QuotaRefreshResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C16762(instanceId, forced, reason, attended, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshOffMain(String instanceId, boolean forced, String reason, boolean attended, Continuation<? super QuotaRefreshResult> continuation) {
        QuotaSubjectID subjectId;
        Function1 credentialSource;
        StateFlow<Boolean> configLoaded;
        ensureLoaded();
        ProviderRepository providerRepository = repository;
        boolean z = false;
        if (providerRepository != null && (configLoaded = providerRepository.getConfigLoaded()) != null && configLoaded.getValue().booleanValue()) {
            z = true;
        }
        if (!z) {
            return new QuotaRefreshResult.NotConfigured(QuotaSubject.NotConfiguredReason.instanceDisabled);
        }
        ProviderInstance providerInstanceInstance = instance(instanceId);
        if (providerInstanceInstance == null) {
            QuotaStore $this$refreshOffMain_u24lambda_u248 = this;
            $this$refreshOffMain_u24lambda_u248.detach(instanceId);
            return new QuotaRefreshResult.NotConfigured(QuotaSubject.NotConfiguredReason.instanceDisabled);
        }
        QuotaInstanceDescriptor d = descriptor(providerInstanceInstance);
        ProviderQuotaAdapter adapter = QuotaAdapterRegistry.INSTANCE.adapter(d);
        if (!adapter.capability(d).getActive()) {
            return QuotaRefreshResult.Unsupported.INSTANCE;
        }
        if (!providerInstanceInstance.isEnabled()) {
            return note(instanceId, QuotaSubject.NotConfiguredReason.instanceDisabled);
        }
        Context ctx = appContext;
        if (adapter.getVendor() == QuotaVendor.claudeSubscription && ctx != null) {
            QuotaSubjectID subjectId2 = subscriptionSubject(adapter.getVendor(), instanceId);
            attach(instanceId, subjectId2, "OAuth");
            Function1 credentialSource2 = new C16792(ctx, instanceId, null);
            subjectId = subjectId2;
            credentialSource = credentialSource2;
        } else if (adapter.getVendor() == QuotaVendor.codexSubscription && ctx != null) {
            QuotaSubjectID subjectId3 = subscriptionSubject(adapter.getVendor(), instanceId);
            attach(instanceId, subjectId3, "OAuth");
            Function1 credentialSource3 = new C16803(ctx, instanceId, null);
            subjectId = subjectId3;
            credentialSource = credentialSource3;
        } else if (adapter.getVendor() == QuotaVendor.kimiCode && d.isOAuth() && ctx != null) {
            QuotaSubjectID subjectId4 = subscriptionSubject(adapter.getVendor(), instanceId);
            attach(instanceId, subjectId4, "OAuth");
            Function1 credentialSource4 = new AnonymousClass4(ctx, providerInstanceInstance, instanceId, null);
            subjectId = subjectId4;
            credentialSource = credentialSource4;
        } else {
            String credential = credential(providerInstanceInstance);
            if (credential == null) {
                return note(instanceId, QuotaSubject.NotConfiguredReason.missingCredential);
            }
            QuotaSubjectID subjectId5 = new QuotaSubjectID(adapter.getVendor(), QuotaAccountKey.INSTANCE.derive(credential));
            attach(instanceId, subjectId5, QuotaAccountKey.INSTANCE.mask(credential));
            Function1 credentialSource5 = new AnonymousClass5(credential, null);
            subjectId = subjectId5;
            credentialSource = credentialSource5;
        }
        clearNote(instanceId);
        QuotaRefreshPolicy policy = policy(subjectId.getVendor());
        long now = System.currentTimeMillis();
        QuotaCapabilityKey capKey = d.getCapabilityKey();
        QuotaCapabilityRecord rec = _state.getValue().getCapabilities().get(capKey);
        if (rec != null && rec.getStatus() == QuotaCapabilityRecord.Status.failed && !QuotaCapabilityGate.INSTANCE.shouldProbe(rec, now, forced, policy)) {
            AppLogger appLogger = AppLogger.INSTANCE;
            long probedAt = rec.getProbedAt();
            String detail = rec.getDetail();
            if (detail == null) {
                detail = "-";
            }
            appLogger.info("Quota", "[Quota] skip " + subjectId + " - capability " + capKey + " failed at " + probedAt + " (" + detail + "), next probe after 24h or a user re-check");
            return QuotaRefreshResult.CapabilityFailed.INSTANCE;
        }
        if (singleFlight.isRunning(subjectId)) {
            AppLogger.INSTANCE.info("Quota", "[Quota] join in-flight fetch " + subjectId + " reason=" + reason);
        } else {
            QuotaRefreshGate quotaRefreshGate = QuotaRefreshGate.INSTANCE;
            QuotaSubject quotaSubject = _state.getValue().getSubjects().get(subjectId);
            QuotaRefreshDecision decision = quotaRefreshGate.decide(quotaSubject != null ? quotaSubject.getLastRefresh() : null, now, forced, policy, attended);
            if (!decision.isAllowed()) {
                return new QuotaRefreshResult.Blocked(decision);
            }
        }
        return singleFlight.run(subjectId, new AnonymousClass6(credentialSource, subjectId, instanceId, adapter, d, forced, reason, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshOffMain$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshOffMain$2", f = "QuotaStore.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
    static final class C16792 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $instanceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16792(Context context, String str, Continuation<? super C16792> continuation) {
            super(1, continuation);
            this.$ctx = context;
            this.$instanceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C16792(this.$ctx, this.$instanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C16792) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        QuotaStore quotaStore = QuotaStore.INSTANCE;
                        Context context = this.$ctx;
                        String str = this.$instanceId;
                        Result.Companion companion = Result.INSTANCE;
                        ClaudeOAuthManager claudeOAuthManager = new ClaudeOAuthManager(context, str);
                        this.label = 1;
                        Object objValidAccessToken = claudeOAuthManager.validAccessToken(this);
                        if (objValidAccessToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objValidAccessToken;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((String) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13181isFailureimpl($result)) {
                return null;
            }
            return $result;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshOffMain$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshOffMain$3", f = "QuotaStore.kt", i = {}, l = {382}, m = "invokeSuspend", n = {}, s = {})
    static final class C16803 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $instanceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16803(Context context, String str, Continuation<? super C16803> continuation) {
            super(1, continuation);
            this.$ctx = context;
            this.$instanceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C16803(this.$ctx, this.$instanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C16803) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        QuotaStore quotaStore = QuotaStore.INSTANCE;
                        Context context = this.$ctx;
                        String str = this.$instanceId;
                        Result.Companion companion = Result.INSTANCE;
                        OpenAIOAuthManager openAIOAuthManager = new OpenAIOAuthManager(context, str);
                        this.label = 1;
                        Object objValidAccessToken = openAIOAuthManager.validAccessToken(this);
                        if (objValidAccessToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objValidAccessToken;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((String) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13181isFailureimpl($result)) {
                return null;
            }
            return $result;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshOffMain$4, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshOffMain$4", f = "QuotaStore.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ String $instanceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Context context, ProviderInstance providerInstance, String str, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$ctx = context;
            this.$instance = providerInstance;
            this.$instanceId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$ctx, this.$instance, this.$instanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String strLoadManualBearerToken;
            String it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        OAuthManager oAuthManagerForInstance = OAuthManager.INSTANCE.forInstance(this.$ctx, this.$instance);
                        if (oAuthManagerForInstance != null && (strLoadManualBearerToken = oAuthManagerForInstance.loadManualBearerToken()) != null && (it = StringsKt.trim((CharSequence) strLoadManualBearerToken).toString()) != null) {
                            if (!(it.length() > 0)) {
                                it = null;
                            }
                            if (it != null) {
                                return it;
                            }
                        }
                        QuotaStore quotaStore = QuotaStore.INSTANCE;
                        Context context = this.$ctx;
                        String str = this.$instanceId;
                        Result.Companion companion = Result.INSTANCE;
                        KimiOAuthManager kimiOAuthManager = new KimiOAuthManager(context, str);
                        this.label = 1;
                        Object objValidAccessToken = kimiOAuthManager.validAccessToken(this);
                        if (objValidAccessToken == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objValidAccessToken;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((String) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    Object objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    $result = $result;
                    $result = objM13175constructorimpl;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return (String) (Result.m13181isFailureimpl($result) ? null : $result);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshOffMain$5, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshOffMain$5", f = "QuotaStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        final /* synthetic */ String $credential;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(String str, Continuation<? super AnonymousClass5> continuation) {
            super(1, continuation);
            this.$credential = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass5(this.$credential, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AnonymousClass5) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return this.$credential;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshOffMain$6, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/quota/QuotaRefreshResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshOffMain$6", f = "QuotaStore.kt", i = {}, l = {426, 431}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function1<Continuation<? super QuotaRefreshResult>, Object> {
        final /* synthetic */ ProviderQuotaAdapter $adapter;
        final /* synthetic */ Function1<Continuation<? super String>, Object> $credentialSource;
        final /* synthetic */ QuotaInstanceDescriptor $d;
        final /* synthetic */ boolean $forced;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ String $reason;
        final /* synthetic */ QuotaSubjectID $subjectId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass6(Function1<? super Continuation<? super String>, ? extends Object> function1, QuotaSubjectID quotaSubjectID, String str, ProviderQuotaAdapter providerQuotaAdapter, QuotaInstanceDescriptor quotaInstanceDescriptor, boolean z, String str2, Continuation<? super AnonymousClass6> continuation) {
            super(1, continuation);
            this.$credentialSource = function1;
            this.$subjectId = quotaSubjectID;
            this.$instanceId = str;
            this.$adapter = providerQuotaAdapter;
            this.$d = quotaInstanceDescriptor;
            this.$forced = z;
            this.$reason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass6(this.$credentialSource, this.$subjectId, this.$instanceId, this.$adapter, this.$d, this.$forced, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super QuotaRefreshResult> continuation) {
            return ((AnonymousClass6) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0031  */
        /* JADX WARN: Code duplicated, block: B:15:0x005e  */
        /* JADX WARN: Code duplicated, block: B:17:0x0077 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            String token;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super String>, Object> function1 = this.$credentialSource;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInvoke;
                    token = (String) $result;
                    if (token == null) {
                        AppLogger.INSTANCE.warning("Quota", "[Quota] " + this.$subjectId + ": no usable credential (OAuth signed out or refresh failed)");
                        return QuotaStore.INSTANCE.note(this.$instanceId, QuotaSubject.NotConfiguredReason.missingCredential);
                    }
                    this.label = 2;
                    $result = QuotaStore.INSTANCE.performFetch(this.$adapter, this.$d, this.$subjectId, token, this.$forced, this.$reason, this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (QuotaRefreshResult) $result;
                case 1:
                    ResultKt.throwOnFailure($result);
                    token = (String) $result;
                    if (token == null) {
                        AppLogger.INSTANCE.warning("Quota", "[Quota] " + this.$subjectId + ": no usable credential (OAuth signed out or refresh failed)");
                        return QuotaStore.INSTANCE.note(this.$instanceId, QuotaSubject.NotConfiguredReason.missingCredential);
                    }
                    this.label = 2;
                    $result = QuotaStore.INSTANCE.performFetch(this.$adapter, this.$d, this.$subjectId, token, this.$forced, this.$reason, this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (QuotaRefreshResult) $result;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return (QuotaRefreshResult) $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x034c A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0353 A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x035d A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0378 A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:117:0x03fd A[Catch: all -> 0x05f2, LOOP:1: B:115:0x03f7->B:117:0x03fd, LOOP_END, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x044e A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0455  */
    /* JADX WARN: Code duplicated, block: B:125:0x0458  */
    /* JADX WARN: Code duplicated, block: B:127:0x045c  */
    /* JADX WARN: Code duplicated, block: B:128:0x045e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0461 A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:132:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:136:0x04ba A[Catch: all -> 0x05f2, LOOP:2: B:134:0x04b4->B:136:0x04ba, LOOP_END, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x04ff A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x050c A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x05da A[LOOP:0: B:72:0x0234->B:148:0x05da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x0661  */
    /* JADX WARN: Code duplicated, block: B:171:0x0664  */
    /* JADX WARN: Code duplicated, block: B:186:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:187:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0280 A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0291  */
    /* JADX WARN: Code duplicated, block: B:82:0x0294  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ae A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0319  */
    /* JADX WARN: Code duplicated, block: B:93:0x031d A[Catch: all -> 0x05f2, TryCatch #11 {all -> 0x05f2, blocks: (B:76:0x0261, B:78:0x0280, B:79:0x0286, B:83:0x0296, B:85:0x02ae, B:86:0x02b2, B:88:0x0310, B:93:0x031d, B:95:0x0329, B:98:0x0331, B:101:0x0342, B:114:0x03bc, B:115:0x03f7, B:117:0x03fd, B:118:0x0410, B:120:0x0448, B:122:0x044e, B:130:0x0461, B:133:0x04ac, B:134:0x04b4, B:136:0x04ba, B:137:0x04f9, B:139:0x04ff, B:141:0x050c, B:142:0x0532, B:143:0x0536, B:102:0x034c, B:104:0x0353, B:109:0x0363, B:111:0x0378, B:113:0x03a7, B:108:0x035d), top: B:213:0x0261 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0326  */
    public final Object performFetch(ProviderQuotaAdapter providerQuotaAdapter, QuotaInstanceDescriptor quotaInstanceDescriptor, QuotaSubjectID quotaSubjectID, String str, boolean forced, String reason, Continuation<? super QuotaRefreshResult> continuation) throws Throwable {
        C16751 c16751;
        Set<String> set;
        MutableStateFlow<QuotaState> mutableStateFlow;
        QuotaState value;
        QuotaState it;
        QuotaStore quotaStore;
        QuotaInstanceDescriptor d;
        ProviderQuotaAdapter adapter;
        QuotaSubjectID subjectId;
        Set<String> of;
        RelayKind relayHint;
        QuotaFetchContext ctx;
        boolean z;
        boolean z2;
        boolean forced2;
        Object objFetch;
        long started2;
        boolean z3;
        MutableStateFlow<QuotaState> mutableStateFlow2;
        QuotaState value2;
        QuotaState it2;
        boolean z4;
        MutableStateFlow<QuotaState> mutableStateFlow3;
        QuotaState value3;
        QuotaState it3;
        QuotaFetchOutcome outcome;
        long now;
        QuotaRefreshPolicy policy;
        MutableStateFlow<QuotaState> mutableStateFlow4;
        int $i$f$update;
        QuotaState value4;
        C16751 c16752;
        QuotaState st;
        Map<QuotaPoolKey, QuotaPool> mutableMap;
        List<QuotaPoolBinding> mutableList;
        int $i$f$update2;
        Set<String> set2;
        QuotaStore quotaStore2;
        long started3;
        QuotaSubject quotaSubjectNewSubject;
        QuotaSubject s;
        boolean z5;
        QuotaPlan plan;
        UpstreamQuotaSnapshot snap;
        boolean forced3;
        String str2;
        String str3;
        QuotaCapabilityKey capKey;
        QuotaCapabilityRecord rec;
        RelayKind relayKind;
        boolean probedRelay;
        QuotaCapabilityRecord.Status status;
        QuotaFetchContext ctx2;
        String adapterId;
        String str4;
        Map<QuotaCapabilityKey, QuotaCapabilityRecord> mapPlus;
        String adapterId2;
        Map mapPlus2;
        Map<String, QuotaSnapshotSummary> summaries;
        QuotaSource source;
        String adapterId3;
        long capturedAt;
        Collection destination$iv$iv;
        RelayKind relayKind2;
        String str5;
        String shape;
        MutableStateFlow<QuotaState> mutableStateFlow5;
        QuotaState value5;
        QuotaState it4;
        boolean z6;
        RelayKind relayKind3;
        if (continuation instanceof C16751) {
            c16751 = (C16751) continuation;
            if ((c16751.label & Integer.MIN_VALUE) != 0) {
                c16751.label -= Integer.MIN_VALUE;
            } else {
                c16751 = new C16751(continuation);
            }
        } else {
            c16751 = new C16751(continuation);
        }
        C16751 c16753 = c16751;
        Object $result = c16753.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str6 = "Quota";
        try {
            switch (c16753.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    quotaStore = this;
                    d = quotaInstanceDescriptor;
                    adapter = providerQuotaAdapter;
                    subjectId = quotaSubjectID;
                    QuotaSubject quotaSubject = _state.getValue().getSubjects().get(subjectId);
                    if (quotaSubject == null || (of = quotaSubject.getInstanceIds()) == null) {
                        of = SetsKt.setOf(d.getInstanceId());
                    }
                    set = of;
                    MutableStateFlow<QuotaState> mutableStateFlow6 = _state;
                    while (true) {
                        QuotaState value6 = mutableStateFlow6.getValue();
                        QuotaState it5 = value6;
                        if (mutableStateFlow6.compareAndSet(value6, it5.copy((222 & 1) != 0 ? it5.subjects : null, (222 & 2) != 0 ? it5.pools : null, (222 & 4) != 0 ? it5.bindings : null, (222 & 8) != 0 ? it5.capabilities : null, (222 & 16) != 0 ? it5.summaries : null, (222 & 32) != 0 ? it5.instanceSubjects : null, (222 & 64) != 0 ? it5.instanceNotes : null, (222 & 128) != 0 ? it5.refreshingInstanceIds : SetsKt.plus((Set) it5.getRefreshingInstanceIds(), (Iterable) set)))) {
                            try {
                                long started4 = System.currentTimeMillis();
                                try {
                                    AppLogger.INSTANCE.info(str6, "[Quota] 🔄 fetch " + adapter.getAdapterId() + " subject=" + subjectId + " forced=" + (forced) + " reason=" + reason);
                                    if (adapter.getVendor() == QuotaVendor.customRelay) {
                                        try {
                                            QuotaCapabilityRecord it6 = _state.getValue().getCapabilities().get(d.getCapabilityKey());
                                            if (it6 == null) {
                                                relayHint = null;
                                            } else {
                                                if (((it6.getStatus() != QuotaCapabilityRecord.Status.supported || QuotaCapabilityGate.INSTANCE.shouldProbe(it6, started4, false, INSTANCE.policy(QuotaVendor.customRelay))) ? 0 : 1) == 0) {
                                                    it6 = null;
                                                }
                                                if (it6 != null) {
                                                    relayHint = RelayKind.INSTANCE.fromAdapterId(it6.getAdapterId());
                                                } else {
                                                    relayHint = null;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            mutableStateFlow = _state;
                                            do {
                                                value = mutableStateFlow.getValue();
                                                it = value;
                                            } while (!mutableStateFlow.compareAndSet(value, it.copy((222 & 1) != 0 ? it.subjects : null, (222 & 2) != 0 ? it.pools : null, (222 & 4) != 0 ? it.bindings : null, (222 & 8) != 0 ? it.capabilities : null, (222 & 16) != 0 ? it.summaries : null, (222 & 32) != 0 ? it.instanceSubjects : null, (222 & 64) != 0 ? it.instanceNotes : null, (222 & 128) != 0 ? it.refreshingInstanceIds : SetsKt.minus((Set) it.getRefreshingInstanceIds(), (Iterable) set))));
                                            throw th;
                                        }
                                    } else {
                                        relayHint = null;
                                    }
                                    String endpointOverride = quotaStore.debugEndpointOverride(d.getInstanceId());
                                    if (endpointOverride != null) {
                                        AppLogger.INSTANCE.warning(str6, "[Quota] ⚠️ DEBUG endpoint override for " + adapter.getAdapterId() + " instance=" + d.getInstanceId() + " → " + endpointOverride);
                                    }
                                    ctx = new QuotaFetchContext(d, subjectId, str, new QuotaOkHttpTransport(NetworkRuntime.INSTANCE.providerTag(d.getInstanceId())), started4, quotaStore.extraHeaders(adapter.getVendor(), d), relayHint, endpointOverride);
                                    try {
                                        try {
                                            c16753.L$0 = quotaStore;
                                            c16753.L$1 = adapter;
                                            c16753.L$2 = d;
                                            c16753.L$3 = subjectId;
                                            c16753.L$4 = set;
                                            c16753.L$5 = ctx;
                                            c16753.Z$0 = forced;
                                            c16753.J$0 = started4;
                                            try {
                                                c16753.label = 1;
                                                objFetch = adapter.fetch(ctx, c16753);
                                                if (objFetch == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                forced2 = forced;
                                                started2 = started4;
                                                try {
                                                    try {
                                                        outcome = (QuotaFetchOutcome) objFetch;
                                                        now = System.currentTimeMillis();
                                                        policy = quotaStore.policy(subjectId.getVendor());
                                                        mutableStateFlow4 = _state;
                                                        $i$f$update = 0;
                                                        while (true) {
                                                            value4 = mutableStateFlow4.getValue();
                                                            c16752 = c16753;
                                                            try {
                                                                st = value4;
                                                                mutableMap = MapsKt.toMutableMap(st.getPools());
                                                                mutableList = CollectionsKt.toMutableList((Collection) st.getBindings());
                                                                $i$f$update2 = $i$f$update;
                                                                set2 = set;
                                                                try {
                                                                    quotaStore2 = quotaStore;
                                                                    started3 = started2;
                                                                    QuotaMerge.INSTANCE.ingest(outcome.getSnapshot(), outcome.isComplete(), mutableMap, mutableList);
                                                                    quotaSubjectNewSubject = st.getSubjects().get(subjectId);
                                                                    if (quotaSubjectNewSubject == null) {
                                                                        quotaSubjectNewSubject = INSTANCE.newSubject(subjectId);
                                                                    }
                                                                    s = quotaSubjectNewSubject;
                                                                    QuotaRefreshGate quotaRefreshGate = QuotaRefreshGate.INSTANCE;
                                                                    QuotaRefreshRecord lastRefresh = s.getLastRefresh();
                                                                    if (forced2) {
                                                                        z5 = true;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    QuotaRefreshRecord quotaRefreshRecordRecordSuccess = quotaRefreshGate.recordSuccess(lastRefresh, now, z5, policy);
                                                                    QuotaSubject.State.Available available = QuotaSubject.State.Available.INSTANCE;
                                                                    plan = outcome.getSnapshot().getPlan();
                                                                    if (plan == null) {
                                                                        plan = s.getPlan();
                                                                    }
                                                                    QuotaSubject subject = s.copy((231 & 1) != 0 ? s.id : null, (231 & 2) != 0 ? s.kind : null, (231 & 4) != 0 ? s.parent : null, (231 & 8) != 0 ? s.instanceIds : null, (231 & 16) != 0 ? s.accountLabel : null, (231 & 32) != 0 ? s.plan : plan, (231 & 64) != 0 ? s.state : available, (231 & 128) != 0 ? s.lastRefresh : quotaRefreshRecordRecordSuccess);
                                                                    snap = outcome.getSnapshot();
                                                                    forced3 = forced2;
                                                                    str2 = str6;
                                                                    str3 = subjectId + "|" + snap.getProvenance().getSource().name();
                                                                    capKey = d.getCapabilityKey();
                                                                    rec = st.getCapabilities().get(capKey);
                                                                    relayKind = outcome.getRelayKind();
                                                                    if (relayKind == null && ctx.getRelayKindHint() == null) {
                                                                        probedRelay = true;
                                                                    } else {
                                                                        probedRelay = false;
                                                                    }
                                                                    if (rec != null) {
                                                                        status = rec.getStatus();
                                                                    } else {
                                                                        status = null;
                                                                    }
                                                                    ctx2 = ctx;
                                                                    if (status == QuotaCapabilityRecord.Status.supported || probedRelay || QuotaCapabilityGate.INSTANCE.shouldProbe(rec, now, false, policy)) {
                                                                        Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities = st.getCapabilities();
                                                                        if (relayKind != null || (adapterId2 = relayKind.getAdapterId()) == null) {
                                                                            adapterId = adapter.getAdapterId();
                                                                        } else {
                                                                            adapterId = adapterId2;
                                                                        }
                                                                        QuotaCapabilityRecord.Status status2 = QuotaCapabilityRecord.Status.supported;
                                                                        QuotaSource source2 = snap.getProvenance().getSource();
                                                                        QuotaConfidence confidence = snap.getProvenance().getConfidence();
                                                                        if (relayKind != null) {
                                                                            str4 = relayKind.getDisplayName() + ScheduledTaskDetailModel.CARD_SEPARATOR + relayKind.getPath();
                                                                        } else {
                                                                            str4 = null;
                                                                        }
                                                                        mapPlus = MapsKt.plus(capabilities, TuplesKt.to(capKey, new QuotaCapabilityRecord(capKey, adapterId, status2, source2, confidence, now, str4)));
                                                                    } else {
                                                                        mapPlus = st.getCapabilities();
                                                                        outcome = outcome;
                                                                    }
                                                                    mapPlus2 = MapsKt.plus(st.getSubjects(), TuplesKt.to(subjectId, subject));
                                                                    summaries = st.getSummaries();
                                                                    source = snap.getProvenance().getSource();
                                                                    adapterId3 = adapter.getAdapterId();
                                                                    capturedAt = snap.getCapturedAt();
                                                                    Iterable $this$map$iv = snap.getPools();
                                                                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                                    for (Object item$iv$iv : $this$map$iv) {
                                                                        destination$iv$iv.add(((QuotaPool) item$iv$iv).getId());
                                                                    }
                                                                    if (mutableStateFlow4.compareAndSet(value4, st.copy((222 & 1) != 0 ? st.subjects : mapPlus2, (222 & 2) != 0 ? st.pools : mutableMap, (222 & 4) != 0 ? st.bindings : mutableList, (222 & 8) != 0 ? st.capabilities : mapPlus, (222 & 16) != 0 ? st.summaries : MapsKt.plus(summaries, TuplesKt.to(str3, new QuotaSnapshotSummary(subjectId, source, adapterId3, capturedAt, (List) destination$iv$iv))), (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null))) {
                                                                        relayKind2 = outcome.getRelayKind();
                                                                        if (relayKind2 != null) {
                                                                            if (ctx2.getRelayKindHint() == null) {
                                                                                z6 = true;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (z6) {
                                                                                relayKind3 = relayKind2;
                                                                            } else {
                                                                                relayKind3 = null;
                                                                            }
                                                                            if (relayKind3 != null) {
                                                                                RelayKind kind = relayKind3;
                                                                                str5 = str2;
                                                                                AppLogger.INSTANCE.info(str5, "[Quota] 🔎 relay " + d.getCapabilityKey() + " detected as " + kind.getDisplayName() + " (" + kind.getPath() + ")");
                                                                                Unit unit = Unit.INSTANCE;
                                                                            } else {
                                                                                str5 = str2;
                                                                            }
                                                                        } else {
                                                                            str5 = str2;
                                                                        }
                                                                        for (QuotaFetchError e : outcome.getPartialErrors()) {
                                                                            AppLogger.INSTANCE.warning(str5, "[Quota] partial failure " + subjectId + ": " + e.getKind().name() + StringUtils.SPACE + e.getDetail());
                                                                        }
                                                                        shape = outcome.getResponseShape();
                                                                        if (shape != null) {
                                                                            if (loggedResponseShapes.add(adapter.getAdapterId())) {
                                                                                AppLogger.INSTANCE.info(str5, "[Quota] 🧩 " + adapter.getAdapterId() + " response shape: " + shape);
                                                                            }
                                                                            Unit unit2 = Unit.INSTANCE;
                                                                        }
                                                                        AppLogger appLogger = AppLogger.INSTANCE;
                                                                        int size = outcome.getSnapshot().getPools().size();
                                                                        boolean zIsComplete = outcome.isComplete();
                                                                        String str7 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble((now - started3) / 1000.0d)}, 1));
                                                                        Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                                                                        appLogger.info(str5, "[Quota] ✅ " + subjectId + " pools=" + size + " complete=" + zIsComplete + " in " + str7 + "s");
                                                                        quotaStore2.schedulePersist();
                                                                        QuotaRefreshResult.Refreshed refreshed = QuotaRefreshResult.Refreshed.INSTANCE;
                                                                        mutableStateFlow5 = _state;
                                                                        do {
                                                                            value5 = mutableStateFlow5.getValue();
                                                                            it4 = value5;
                                                                        } while (!mutableStateFlow5.compareAndSet(value5, it4.copy((222 & 1) != 0 ? it4.subjects : null, (222 & 2) != 0 ? it4.pools : null, (222 & 4) != 0 ? it4.bindings : null, (222 & 8) != 0 ? it4.capabilities : null, (222 & 16) != 0 ? it4.summaries : null, (222 & 32) != 0 ? it4.instanceSubjects : null, (222 & 64) != 0 ? it4.instanceNotes : null, (222 & 128) != 0 ? it4.refreshingInstanceIds : SetsKt.minus((Set) it4.getRefreshingInstanceIds(), (Iterable) set2))));
                                                                        return refreshed;
                                                                    }
                                                                    forced2 = forced3;
                                                                    d = d;
                                                                    ctx = ctx2;
                                                                    outcome = outcome;
                                                                    str6 = str2;
                                                                    c16753 = c16752;
                                                                    $i$f$update = $i$f$update2;
                                                                    set = set2;
                                                                    quotaStore = quotaStore2;
                                                                    started2 = started3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    set = set2;
                                                                    mutableStateFlow = _state;
                                                                    do {
                                                                        value = mutableStateFlow.getValue();
                                                                        it = value;
                                                                    } while (!mutableStateFlow.compareAndSet(value, it.copy((222 & 1) != 0 ? it.subjects : null, (222 & 2) != 0 ? it.pools : null, (222 & 4) != 0 ? it.bindings : null, (222 & 8) != 0 ? it.capabilities : null, (222 & 16) != 0 ? it.summaries : null, (222 & 32) != 0 ? it.instanceSubjects : null, (222 & 64) != 0 ? it.instanceNotes : null, (222 & 128) != 0 ? it.refreshingInstanceIds : SetsKt.minus((Set) it.getRefreshingInstanceIds(), (Iterable) set))));
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } catch (QuotaFetchError e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    QuotaFetchError quotaFetchError = e;
                                                    String adapterId4 = adapter.getAdapterId();
                                                    QuotaCapabilityKey capabilityKey = d.getCapabilityKey();
                                                    if (forced2) {
                                                        z4 = z2;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    QuotaRefreshResult quotaRefreshResultRecordFailure = quotaStore.recordFailure(quotaFetchError, adapterId4, subjectId, capabilityKey, z4);
                                                    mutableStateFlow3 = _state;
                                                    do {
                                                        value3 = mutableStateFlow3.getValue();
                                                        it3 = value3;
                                                    } while (!mutableStateFlow3.compareAndSet(value3, it3.copy((222 & 1) != 0 ? it3.subjects : null, (222 & 2) != 0 ? it3.pools : null, (222 & 4) != 0 ? it3.bindings : null, (222 & 8) != 0 ? it3.capabilities : null, (222 & 16) != 0 ? it3.summaries : null, (222 & 32) != 0 ? it3.instanceSubjects : null, (222 & 64) != 0 ? it3.instanceNotes : null, (222 & 128) != 0 ? it3.refreshingInstanceIds : SetsKt.minus((Set) it3.getRefreshingInstanceIds(), (Iterable) set))));
                                                    return quotaRefreshResultRecordFailure;
                                                } catch (CancellationException e3) {
                                                    throw e3;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z = true;
                                                    QuotaError.Kind kind2 = QuotaError.Kind.network;
                                                    String simpleName = e.getClass().getSimpleName();
                                                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                                    QuotaFetchError quotaFetchError2 = new QuotaFetchError(kind2, simpleName, null, null, 12, null);
                                                    String adapterId5 = adapter.getAdapterId();
                                                    QuotaCapabilityKey capabilityKey2 = d.getCapabilityKey();
                                                    if (forced2) {
                                                        z3 = z;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    QuotaRefreshResult quotaRefreshResultRecordFailure2 = quotaStore.recordFailure(quotaFetchError2, adapterId5, subjectId, capabilityKey2, z3);
                                                    mutableStateFlow2 = _state;
                                                    do {
                                                        value2 = mutableStateFlow2.getValue();
                                                        it2 = value2;
                                                    } while (!mutableStateFlow2.compareAndSet(value2, it2.copy((222 & 1) != 0 ? it2.subjects : null, (222 & 2) != 0 ? it2.pools : null, (222 & 4) != 0 ? it2.bindings : null, (222 & 8) != 0 ? it2.capabilities : null, (222 & 16) != 0 ? it2.summaries : null, (222 & 32) != 0 ? it2.instanceSubjects : null, (222 & 64) != 0 ? it2.instanceNotes : null, (222 & 128) != 0 ? it2.refreshingInstanceIds : SetsKt.minus((Set) it2.getRefreshingInstanceIds(), (Iterable) set))));
                                                    return quotaRefreshResultRecordFailure2;
                                                }
                                            } catch (QuotaFetchError e5) {
                                                e = e5;
                                                z2 = true;
                                                forced2 = forced;
                                                QuotaFetchError quotaFetchError3 = e;
                                                String adapterId6 = adapter.getAdapterId();
                                                QuotaCapabilityKey capabilityKey3 = d.getCapabilityKey();
                                                if (forced2) {
                                                    z4 = z2;
                                                } else {
                                                    z4 = false;
                                                }
                                                QuotaRefreshResult quotaRefreshResultRecordFailure3 = quotaStore.recordFailure(quotaFetchError3, adapterId6, subjectId, capabilityKey3, z4);
                                                mutableStateFlow3 = _state;
                                                do {
                                                    value3 = mutableStateFlow3.getValue();
                                                    it3 = value3;
                                                } while (!mutableStateFlow3.compareAndSet(value3, it3.copy((222 & 1) != 0 ? it3.subjects : null, (222 & 2) != 0 ? it3.pools : null, (222 & 4) != 0 ? it3.bindings : null, (222 & 8) != 0 ? it3.capabilities : null, (222 & 16) != 0 ? it3.summaries : null, (222 & 32) != 0 ? it3.instanceSubjects : null, (222 & 64) != 0 ? it3.instanceNotes : null, (222 & 128) != 0 ? it3.refreshingInstanceIds : SetsKt.minus((Set) it3.getRefreshingInstanceIds(), (Iterable) set))));
                                                return quotaRefreshResultRecordFailure3;
                                            } catch (Exception e6) {
                                                e = e6;
                                                z = true;
                                                forced2 = forced;
                                                QuotaError.Kind kind3 = QuotaError.Kind.network;
                                                String simpleName2 = e.getClass().getSimpleName();
                                                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                                                QuotaFetchError quotaFetchError4 = new QuotaFetchError(kind3, simpleName2, null, null, 12, null);
                                                String adapterId7 = adapter.getAdapterId();
                                                QuotaCapabilityKey capabilityKey4 = d.getCapabilityKey();
                                                if (forced2) {
                                                    z3 = z;
                                                } else {
                                                    z3 = false;
                                                }
                                                QuotaRefreshResult quotaRefreshResultRecordFailure4 = quotaStore.recordFailure(quotaFetchError4, adapterId7, subjectId, capabilityKey4, z3);
                                                mutableStateFlow2 = _state;
                                                do {
                                                    value2 = mutableStateFlow2.getValue();
                                                    it2 = value2;
                                                } while (!mutableStateFlow2.compareAndSet(value2, it2.copy((222 & 1) != 0 ? it2.subjects : null, (222 & 2) != 0 ? it2.pools : null, (222 & 4) != 0 ? it2.bindings : null, (222 & 8) != 0 ? it2.capabilities : null, (222 & 16) != 0 ? it2.summaries : null, (222 & 32) != 0 ? it2.instanceSubjects : null, (222 & 64) != 0 ? it2.instanceNotes : null, (222 & 128) != 0 ? it2.refreshingInstanceIds : SetsKt.minus((Set) it2.getRefreshingInstanceIds(), (Iterable) set))));
                                                return quotaRefreshResultRecordFailure4;
                                            }
                                        } catch (CancellationException e7) {
                                            throw e7;
                                        }
                                    } catch (QuotaFetchError e8) {
                                        e = e8;
                                        z2 = true;
                                    } catch (Exception e9) {
                                        e = e9;
                                        z = true;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } else {
                            str6 = str6;
                            $result = $result;
                        }
                        break;
                    }
                    break;
                case 1:
                    started2 = c16753.J$0;
                    forced2 = c16753.Z$0;
                    ctx = (QuotaFetchContext) c16753.L$5;
                    set = (Set) c16753.L$4;
                    subjectId = (QuotaSubjectID) c16753.L$3;
                    d = (QuotaInstanceDescriptor) c16753.L$2;
                    adapter = (ProviderQuotaAdapter) c16753.L$1;
                    quotaStore = (QuotaStore) c16753.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objFetch = $result;
                        outcome = (QuotaFetchOutcome) objFetch;
                        now = System.currentTimeMillis();
                        policy = quotaStore.policy(subjectId.getVendor());
                        mutableStateFlow4 = _state;
                        $i$f$update = 0;
                        while (true) {
                            value4 = mutableStateFlow4.getValue();
                            c16752 = c16753;
                            st = value4;
                            mutableMap = MapsKt.toMutableMap(st.getPools());
                            mutableList = CollectionsKt.toMutableList((Collection) st.getBindings());
                            $i$f$update2 = $i$f$update;
                            set2 = set;
                            quotaStore2 = quotaStore;
                            started3 = started2;
                            QuotaMerge.INSTANCE.ingest(outcome.getSnapshot(), outcome.isComplete(), mutableMap, mutableList);
                            quotaSubjectNewSubject = st.getSubjects().get(subjectId);
                            if (quotaSubjectNewSubject == null) {
                                quotaSubjectNewSubject = INSTANCE.newSubject(subjectId);
                            }
                            s = quotaSubjectNewSubject;
                            QuotaRefreshGate quotaRefreshGate2 = QuotaRefreshGate.INSTANCE;
                            QuotaRefreshRecord lastRefresh2 = s.getLastRefresh();
                            if (forced2) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            QuotaRefreshRecord quotaRefreshRecordRecordSuccess2 = quotaRefreshGate2.recordSuccess(lastRefresh2, now, z5, policy);
                            QuotaSubject.State.Available available2 = QuotaSubject.State.Available.INSTANCE;
                            plan = outcome.getSnapshot().getPlan();
                            if (plan == null) {
                                plan = s.getPlan();
                            }
                            QuotaSubject subject2 = s.copy((231 & 1) != 0 ? s.id : null, (231 & 2) != 0 ? s.kind : null, (231 & 4) != 0 ? s.parent : null, (231 & 8) != 0 ? s.instanceIds : null, (231 & 16) != 0 ? s.accountLabel : null, (231 & 32) != 0 ? s.plan : plan, (231 & 64) != 0 ? s.state : available2, (231 & 128) != 0 ? s.lastRefresh : quotaRefreshRecordRecordSuccess2);
                            snap = outcome.getSnapshot();
                            forced3 = forced2;
                            str2 = str6;
                            str3 = subjectId + "|" + snap.getProvenance().getSource().name();
                            capKey = d.getCapabilityKey();
                            rec = st.getCapabilities().get(capKey);
                            relayKind = outcome.getRelayKind();
                            if (relayKind == null) {
                                probedRelay = false;
                            } else {
                                probedRelay = false;
                            }
                            if (rec != null) {
                                status = rec.getStatus();
                            } else {
                                status = null;
                            }
                            ctx2 = ctx;
                            if (status == QuotaCapabilityRecord.Status.supported) {
                                Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities2 = st.getCapabilities();
                                if (relayKind != null) {
                                    adapterId = adapter.getAdapterId();
                                } else {
                                    adapterId = adapter.getAdapterId();
                                }
                                QuotaCapabilityRecord.Status status3 = QuotaCapabilityRecord.Status.supported;
                                QuotaSource source3 = snap.getProvenance().getSource();
                                QuotaConfidence confidence2 = snap.getProvenance().getConfidence();
                                if (relayKind != null) {
                                    str4 = relayKind.getDisplayName() + ScheduledTaskDetailModel.CARD_SEPARATOR + relayKind.getPath();
                                } else {
                                    str4 = null;
                                }
                                mapPlus = MapsKt.plus(capabilities2, TuplesKt.to(capKey, new QuotaCapabilityRecord(capKey, adapterId, status3, source3, confidence2, now, str4)));
                            } else {
                                Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities3 = st.getCapabilities();
                                if (relayKind != null) {
                                    adapterId = adapter.getAdapterId();
                                } else {
                                    adapterId = adapter.getAdapterId();
                                }
                                QuotaCapabilityRecord.Status status4 = QuotaCapabilityRecord.Status.supported;
                                QuotaSource source4 = snap.getProvenance().getSource();
                                QuotaConfidence confidence3 = snap.getProvenance().getConfidence();
                                if (relayKind != null) {
                                    str4 = relayKind.getDisplayName() + ScheduledTaskDetailModel.CARD_SEPARATOR + relayKind.getPath();
                                } else {
                                    str4 = null;
                                }
                                mapPlus = MapsKt.plus(capabilities3, TuplesKt.to(capKey, new QuotaCapabilityRecord(capKey, adapterId, status4, source4, confidence3, now, str4)));
                            }
                            mapPlus2 = MapsKt.plus(st.getSubjects(), TuplesKt.to(subjectId, subject2));
                            summaries = st.getSummaries();
                            source = snap.getProvenance().getSource();
                            adapterId3 = adapter.getAdapterId();
                            capturedAt = snap.getCapturedAt();
                            Iterable $this$map$iv2 = snap.getPools();
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            while (r12.hasNext()) {
                                destination$iv$iv.add(((QuotaPool) item$iv$iv).getId());
                            }
                            if (mutableStateFlow4.compareAndSet(value4, st.copy((222 & 1) != 0 ? st.subjects : mapPlus2, (222 & 2) != 0 ? st.pools : mutableMap, (222 & 4) != 0 ? st.bindings : mutableList, (222 & 8) != 0 ? st.capabilities : mapPlus, (222 & 16) != 0 ? st.summaries : MapsKt.plus(summaries, TuplesKt.to(str3, new QuotaSnapshotSummary(subjectId, source, adapterId3, capturedAt, (List) destination$iv$iv))), (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null))) {
                                relayKind2 = outcome.getRelayKind();
                                if (relayKind2 != null) {
                                    if (ctx2.getRelayKindHint() == null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        relayKind3 = relayKind2;
                                    } else {
                                        relayKind3 = null;
                                    }
                                    if (relayKind3 != null) {
                                        RelayKind kind4 = relayKind3;
                                        str5 = str2;
                                        AppLogger.INSTANCE.info(str5, "[Quota] 🔎 relay " + d.getCapabilityKey() + " detected as " + kind4.getDisplayName() + " (" + kind4.getPath() + ")");
                                        Unit unit3 = Unit.INSTANCE;
                                    } else {
                                        str5 = str2;
                                    }
                                } else {
                                    str5 = str2;
                                }
                                while (r0.hasNext()) {
                                    AppLogger.INSTANCE.warning(str5, "[Quota] partial failure " + subjectId + ": " + e.getKind().name() + StringUtils.SPACE + e.getDetail());
                                }
                                shape = outcome.getResponseShape();
                                if (shape != null) {
                                    if (loggedResponseShapes.add(adapter.getAdapterId())) {
                                        AppLogger.INSTANCE.info(str5, "[Quota] 🧩 " + adapter.getAdapterId() + " response shape: " + shape);
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                AppLogger appLogger2 = AppLogger.INSTANCE;
                                int size2 = outcome.getSnapshot().getPools().size();
                                boolean zIsComplete2 = outcome.isComplete();
                                String str8 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble((now - started3) / 1000.0d)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                appLogger2.info(str5, "[Quota] ✅ " + subjectId + " pools=" + size2 + " complete=" + zIsComplete2 + " in " + str8 + "s");
                                quotaStore2.schedulePersist();
                                QuotaRefreshResult.Refreshed refreshed2 = QuotaRefreshResult.Refreshed.INSTANCE;
                                mutableStateFlow5 = _state;
                                do {
                                    value5 = mutableStateFlow5.getValue();
                                    it4 = value5;
                                } while (!mutableStateFlow5.compareAndSet(value5, it4.copy((222 & 1) != 0 ? it4.subjects : null, (222 & 2) != 0 ? it4.pools : null, (222 & 4) != 0 ? it4.bindings : null, (222 & 8) != 0 ? it4.capabilities : null, (222 & 16) != 0 ? it4.summaries : null, (222 & 32) != 0 ? it4.instanceSubjects : null, (222 & 64) != 0 ? it4.instanceNotes : null, (222 & 128) != 0 ? it4.refreshingInstanceIds : SetsKt.minus((Set) it4.getRefreshingInstanceIds(), (Iterable) set2))));
                                return refreshed2;
                            }
                            forced2 = forced3;
                            d = d;
                            ctx = ctx2;
                            outcome = outcome;
                            str6 = str2;
                            c16753 = c16752;
                            $i$f$update = $i$f$update2;
                            set = set2;
                            quotaStore = quotaStore2;
                            started2 = started3;
                        }
                    } catch (QuotaFetchError e10) {
                        e = e10;
                        z2 = true;
                        QuotaFetchError quotaFetchError5 = e;
                        String adapterId8 = adapter.getAdapterId();
                        QuotaCapabilityKey capabilityKey5 = d.getCapabilityKey();
                        if (forced2) {
                            z4 = z2;
                        } else {
                            z4 = false;
                        }
                        QuotaRefreshResult quotaRefreshResultRecordFailure5 = quotaStore.recordFailure(quotaFetchError5, adapterId8, subjectId, capabilityKey5, z4);
                        mutableStateFlow3 = _state;
                        do {
                            value3 = mutableStateFlow3.getValue();
                            it3 = value3;
                        } while (!mutableStateFlow3.compareAndSet(value3, it3.copy((222 & 1) != 0 ? it3.subjects : null, (222 & 2) != 0 ? it3.pools : null, (222 & 4) != 0 ? it3.bindings : null, (222 & 8) != 0 ? it3.capabilities : null, (222 & 16) != 0 ? it3.summaries : null, (222 & 32) != 0 ? it3.instanceSubjects : null, (222 & 64) != 0 ? it3.instanceNotes : null, (222 & 128) != 0 ? it3.refreshingInstanceIds : SetsKt.minus((Set) it3.getRefreshingInstanceIds(), (Iterable) set))));
                        return quotaRefreshResultRecordFailure5;
                    } catch (CancellationException e11) {
                        throw e11;
                    } catch (Exception e12) {
                        e = e12;
                        z = true;
                        QuotaError.Kind kind5 = QuotaError.Kind.network;
                        String simpleName3 = e.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                        QuotaFetchError quotaFetchError6 = new QuotaFetchError(kind5, simpleName3, null, null, 12, null);
                        String adapterId9 = adapter.getAdapterId();
                        QuotaCapabilityKey capabilityKey6 = d.getCapabilityKey();
                        if (forced2) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        QuotaRefreshResult quotaRefreshResultRecordFailure6 = quotaStore.recordFailure(quotaFetchError6, adapterId9, subjectId, capabilityKey6, z3);
                        mutableStateFlow2 = _state;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            it2 = value2;
                        } while (!mutableStateFlow2.compareAndSet(value2, it2.copy((222 & 1) != 0 ? it2.subjects : null, (222 & 2) != 0 ? it2.pools : null, (222 & 4) != 0 ? it2.bindings : null, (222 & 8) != 0 ? it2.capabilities : null, (222 & 16) != 0 ? it2.summaries : null, (222 & 32) != 0 ? it2.instanceSubjects : null, (222 & 64) != 0 ? it2.instanceNotes : null, (222 & 128) != 0 ? it2.refreshingInstanceIds : SetsKt.minus((Set) it2.getRefreshingInstanceIds(), (Iterable) set))));
                        return quotaRefreshResultRecordFailure6;
                    } catch (Throwable th7) {
                        th = th7;
                        mutableStateFlow = _state;
                        do {
                            value = mutableStateFlow.getValue();
                            it = value;
                        } while (!mutableStateFlow.compareAndSet(value, it.copy((222 & 1) != 0 ? it.subjects : null, (222 & 2) != 0 ? it.pools : null, (222 & 4) != 0 ? it.bindings : null, (222 & 8) != 0 ? it.capabilities : null, (222 & 16) != 0 ? it.summaries : null, (222 & 32) != 0 ? it.instanceSubjects : null, (222 & 64) != 0 ? it.instanceNotes : null, (222 & 128) != 0 ? it.refreshingInstanceIds : SetsKt.minus((Set) it.getRefreshingInstanceIds(), (Iterable) set))));
                        throw th;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    private final String debugEndpointOverride(String instanceId) {
        File dir;
        Object objM13175constructorimpl;
        String raw;
        Object objM13175constructorimpl2;
        Context context = appContext;
        if (context == null || (dir = context.getCacheDir()) == null) {
            return null;
        }
        File file = new File(dir, "quota-debug-endpoints.json");
        if (!file.isFile()) {
            return null;
        }
        boolean z = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaStore quotaStore = this;
            JsonElement toJsonElement = QuotaHttp.INSTANCE.getJson().parseToJsonElement(FilesKt.readText$default(file, null, 1, null));
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JsonObject map = (JsonObject) objM13175constructorimpl;
        if (map == null) {
            return null;
        }
        Object obj = map.get((Object) instanceId);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive it = jsonPrimitive;
            if (!it.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (raw = jsonPrimitive.getContent()) != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    QuotaStore quotaStore2 = this;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(new URI(raw));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = null;
                }
                URI uri = (URI) objM13175constructorimpl2;
                if (uri == null) {
                    return null;
                }
                if (!Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTPS)) {
                    return null;
                }
                String host = uri.getHost();
                if (host != null && host.length() != 0) {
                    z = false;
                }
                if (z) {
                    return null;
                }
                return raw;
            }
        }
        return null;
    }

    private final Map<String, String> extraHeaders(QuotaVendor vendor, QuotaInstanceDescriptor d) {
        String it;
        switch (WhenMappings.$EnumSwitchMapping$0[vendor.ordinal()]) {
            case 1:
                return MapsKt.toMap(ClaudeCliMimicryHeaders.INSTANCE.getALL());
            case 2:
                Map $this$extraHeaders_u24lambda_u2425 = MapsKt.createMapBuilder();
                $this$extraHeaders_u24lambda_u2425.put(HttpHeaders.USER_AGENT, "codex_cli_rs/" + OpenAIProvider.CODEX_CLIENT_VERSION + " (Android; arm64)");
                $this$extraHeaders_u24lambda_u2425.put("Originator", "codex_cli_rs");
                Context c = appContext;
                if (c != null && (it = new OpenAIOAuthManager(c, d.getInstanceId()).getAccountId()) != null) {
                    $this$extraHeaders_u24lambda_u2425.put("ChatGPT-Account-Id", it);
                }
                return MapsKt.build($this$extraHeaders_u24lambda_u2425);
            default:
                return MapsKt.emptyMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c0  */
    private final QuotaRefreshResult recordFailure(QuotaFetchError fe, String adapterId, QuotaSubjectID subjectId, QuotaCapabilityKey capKey, boolean forced) {
        QuotaRefreshRecord lastRefresh;
        QuotaState st;
        Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities;
        Object nextAllowedAt;
        String detail;
        long now = System.currentTimeMillis();
        QuotaError err = fe.persisted(now);
        MutableStateFlow<QuotaState> mutableStateFlow = _state;
        while (true) {
            QuotaState value = mutableStateFlow.getValue();
            QuotaState st2 = value;
            QuotaSubject quotaSubjectNewSubject = st2.getSubjects().get(subjectId);
            if (quotaSubjectNewSubject == null) {
                quotaSubjectNewSubject = INSTANCE.newSubject(subjectId);
            }
            QuotaSubject s = quotaSubjectNewSubject;
            lastRefresh = QuotaRefreshGate.INSTANCE.recordFailure(s.getLastRefresh(), err, now, forced, INSTANCE.policy(subjectId.getVendor()));
            QuotaSubject subject = s.copy((231 & 1) != 0 ? s.id : null, (231 & 2) != 0 ? s.kind : null, (231 & 4) != 0 ? s.parent : null, (231 & 8) != 0 ? s.instanceIds : null, (231 & 16) != 0 ? s.accountLabel : null, (231 & 32) != 0 ? s.plan : null, (231 & 64) != 0 ? s.state : st2.poolsOf(subjectId).isEmpty() ? QuotaSubject.State.Failed.INSTANCE : QuotaSubject.State.Available.INSTANCE, (231 & 128) != 0 ? s.lastRefresh : lastRefresh);
            if (QuotaCapabilityRules.INSTANCE.failureDisablesEndpoint(fe.getKind(), subjectId.getVendor())) {
                Map<QuotaCapabilityKey, QuotaCapabilityRecord> capabilities2 = st2.getCapabilities();
                QuotaCapabilityRecord.Status status = QuotaCapabilityRecord.Status.failed;
                Integer httpStatus = fe.getHttpStatus();
                if (httpStatus != null) {
                    int it = httpStatus.intValue();
                    detail = "HTTP " + it + ScheduledTaskDetailModel.CARD_SEPARATOR + fe.getDetail();
                    if (detail == null) {
                        detail = fe.getDetail();
                    }
                } else {
                    detail = fe.getDetail();
                }
                st = st2;
                capabilities = MapsKt.plus(capabilities2, TuplesKt.to(capKey, new QuotaCapabilityRecord(capKey, adapterId, status, (QuotaSource) null, (QuotaConfidence) null, now, detail, 24, (DefaultConstructorMarker) null)));
            } else {
                st = st2;
                capabilities = st.getCapabilities();
            }
            QuotaState quotaState = st;
            if (mutableStateFlow.compareAndSet(value, quotaState.copy((222 & 1) != 0 ? quotaState.subjects : MapsKt.plus(st.getSubjects(), TuplesKt.to(subjectId, subject)), (222 & 2) != 0 ? quotaState.pools : null, (222 & 4) != 0 ? quotaState.bindings : null, (222 & 8) != 0 ? quotaState.capabilities : capabilities, (222 & 16) != 0 ? quotaState.summaries : null, (222 & 32) != 0 ? quotaState.instanceSubjects : null, (222 & 64) != 0 ? quotaState.instanceNotes : null, (222 & 128) != 0 ? quotaState.refreshingInstanceIds : null))) {
                break;
            }
            mutableStateFlow = mutableStateFlow;
            now = now;
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        String strName = fe.getKind().name();
        String detail2 = fe.getDetail();
        if (lastRefresh == null || (nextAllowedAt = lastRefresh.getNextAllowedAt()) == null) {
            nextAllowedAt = "-";
        }
        appLogger.warning("Quota", "[Quota] ❌ " + subjectId + StringUtils.SPACE + strName + StringUtils.SPACE + detail2 + " next=" + nextAllowedAt + " failures=" + (lastRefresh != null ? lastRefresh.getConsecutiveFailures() : 0));
        schedulePersist();
        return new QuotaRefreshResult.Failed(err);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QuotaRefreshResult note(String instanceId, QuotaSubject.NotConfiguredReason reason) {
        QuotaState value;
        QuotaState st;
        MutableStateFlow<QuotaState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
            if (st.getInstanceNotes().get(instanceId) != reason) {
                st = st.copy((222 & 1) != 0 ? st.subjects : null, (222 & 2) != 0 ? st.pools : null, (222 & 4) != 0 ? st.bindings : null, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : null, (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : MapsKt.plus(st.getInstanceNotes(), TuplesKt.to(instanceId, reason)), (222 & 128) != 0 ? st.refreshingInstanceIds : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, st));
        return new QuotaRefreshResult.NotConfigured(reason);
    }

    private final void clearNote(String instanceId) {
        QuotaState value;
        QuotaState st;
        MutableStateFlow<QuotaState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
            if (st.getInstanceNotes().containsKey(instanceId)) {
                st = st.copy((222 & 1) != 0 ? st.subjects : null, (222 & 2) != 0 ? st.pools : null, (222 & 4) != 0 ? st.bindings : null, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : null, (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : MapsKt.minus(st.getInstanceNotes(), instanceId), (222 & 128) != 0 ? st.refreshingInstanceIds : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, st));
    }

    private final QuotaSubject newSubject(QuotaSubjectID id) {
        return new QuotaSubject(id, (QuotaSubject.Kind) null, (QuotaSubjectID) null, (Set) null, (String) null, (QuotaPlan) null, (QuotaSubject.State) null, (QuotaRefreshRecord) null, 254, (DefaultConstructorMarker) null);
    }

    private final void attach(String instanceId, QuotaSubjectID subjectId, String maskedKey) {
        QuotaState value;
        QuotaSubject quotaSubjectCopy;
        QuotaState next;
        boolean changed;
        MutableStateFlow<QuotaState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            QuotaState st0 = value;
            QuotaState st = st0;
            QuotaSubjectID old = st.getInstanceSubjects().get(instanceId);
            if (old != null && !Intrinsics.areEqual(old, subjectId)) {
                st = INSTANCE.removeInstance(st, instanceId, old);
            }
            QuotaSubject quotaSubjectNewSubject = st.getSubjects().get(subjectId);
            if (quotaSubjectNewSubject == null) {
                quotaSubjectNewSubject = INSTANCE.newSubject(subjectId);
            }
            QuotaSubject subject = quotaSubjectNewSubject;
            if (subject.getInstanceIds().contains(instanceId) && Intrinsics.areEqual(subject.getAccountLabel(), maskedKey)) {
                quotaSubjectCopy = subject;
            } else {
                quotaSubjectCopy = subject.copy((231 & 1) != 0 ? subject.id : null, (231 & 2) != 0 ? subject.kind : null, (231 & 4) != 0 ? subject.parent : null, (231 & 8) != 0 ? subject.instanceIds : SetsKt.plus(subject.getInstanceIds(), instanceId), (231 & 16) != 0 ? subject.accountLabel : maskedKey, (231 & 32) != 0 ? subject.plan : null, (231 & 64) != 0 ? subject.state : null, (231 & 128) != 0 ? subject.lastRefresh : null);
            }
            QuotaSubject updated = quotaSubjectCopy;
            QuotaState quotaState = st;
            next = quotaState.copy((222 & 1) != 0 ? quotaState.subjects : MapsKt.plus(st.getSubjects(), TuplesKt.to(subjectId, updated)), (222 & 2) != 0 ? quotaState.pools : null, (222 & 4) != 0 ? quotaState.bindings : null, (222 & 8) != 0 ? quotaState.capabilities : null, (222 & 16) != 0 ? quotaState.summaries : null, (222 & 32) != 0 ? quotaState.instanceSubjects : MapsKt.plus(st.getInstanceSubjects(), TuplesKt.to(instanceId, subjectId)), (222 & 64) != 0 ? quotaState.instanceNotes : null, (222 & 128) != 0 ? quotaState.refreshingInstanceIds : null);
            changed = !Intrinsics.areEqual(next, st0);
        } while (!mutableStateFlow.compareAndSet(value, next));
        if (changed) {
            schedulePersist();
        }
    }

    private final void detach(String instanceId) {
        QuotaState value;
        QuotaState st;
        boolean changed = false;
        MutableStateFlow<QuotaState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            st = value;
            QuotaSubjectID old = st.getInstanceSubjects().get(instanceId);
            if (old != null) {
                st = INSTANCE.removeInstance(st.copy((222 & 1) != 0 ? st.subjects : null, (222 & 2) != 0 ? st.pools : null, (222 & 4) != 0 ? st.bindings : null, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : null, (222 & 32) != 0 ? st.instanceSubjects : MapsKt.minus(st.getInstanceSubjects(), instanceId), (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null), instanceId, old);
                changed = true;
            }
        } while (!mutableStateFlow.compareAndSet(value, st));
        if (changed) {
            schedulePersist();
        }
    }

    private final QuotaState removeInstance(QuotaState st, String instanceId, QuotaSubjectID sid) {
        QuotaSubject s = st.getSubjects().get(sid);
        if (s == null) {
            return st;
        }
        Set remaining = SetsKt.minus(s.getInstanceIds(), instanceId);
        if (!remaining.isEmpty()) {
            return st.copy((222 & 1) != 0 ? st.subjects : MapsKt.plus(st.getSubjects(), TuplesKt.to(sid, s.copy((231 & 1) != 0 ? s.id : null, (231 & 2) != 0 ? s.kind : null, (231 & 4) != 0 ? s.parent : null, (231 & 8) != 0 ? s.instanceIds : remaining, (231 & 16) != 0 ? s.accountLabel : null, (231 & 32) != 0 ? s.plan : null, (231 & 64) != 0 ? s.state : null, (231 & 128) != 0 ? s.lastRefresh : null))), (222 & 2) != 0 ? st.pools : null, (222 & 4) != 0 ? st.bindings : null, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : null, (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null);
        }
        Iterable $this$filter$iv = st.getPools().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            QuotaPool it = (QuotaPool) element$iv$iv;
            if (Intrinsics.areEqual(it.getSubjectId(), sid)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            QuotaPool it2 = (QuotaPool) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        Set gone = CollectionsKt.toSet((List) destination$iv$iv2);
        AppLogger.INSTANCE.info("Quota", "[Quota] dropped subject " + sid + " (no instance left)");
        Map mapMinus = MapsKt.minus(st.getSubjects(), sid);
        Map mapMinus2 = MapsKt.minus((Map) st.getPools(), (Iterable) gone);
        Iterable $this$filterNot$iv = st.getBindings();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            QuotaPoolBinding it3 = (QuotaPoolBinding) element$iv$iv2;
            Set remaining2 = remaining;
            if (!gone.contains(it3.getPoolKey())) {
                destination$iv$iv3.add(element$iv$iv2);
            }
            remaining = remaining2;
        }
        ArrayList arrayList = (List) destination$iv$iv3;
        Map<String, QuotaSnapshotSummary> summaries = st.getSummaries();
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, QuotaSnapshotSummary> entry : summaries.entrySet()) {
            QuotaSnapshotSummary it4 = entry.getValue();
            if (!Intrinsics.areEqual(it4.getSubjectId(), sid)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        return st.copy((222 & 1) != 0 ? st.subjects : mapMinus, (222 & 2) != 0 ? st.pools : mapMinus2, (222 & 4) != 0 ? st.bindings : arrayList, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : result$iv, (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pruneDeletedInstances() {
        ProviderRepository repo = repository;
        if (repo == null) {
            return;
        }
        Iterable $this$map$iv = repo.getConfig().getValue().getInstances();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it = (ProviderInstance) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        Set live = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$filter$iv = _state.getValue().getInstanceSubjects().keySet();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!live.contains(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv2;
        for (Object element$iv : $this$forEach$iv) {
            String p0 = (String) element$iv;
            detach(p0);
        }
    }

    public final QuotaSubjectID subscriptionSubject(QuotaVendor vendor, String instanceId) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return new QuotaSubjectID(vendor, "instance:" + instanceId);
    }

    public final void observeSubscriptionHeaders(String instanceId, QuotaVendor vendor, Map<String, String> headers) {
        boolean zAdd;
        long now;
        UpstreamQuotaSnapshot headers$default;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (!started) {
            return;
        }
        ensureLoaded();
        ProviderInstance instance = instance(instanceId);
        if (instance == null || !instance.isEnabled() || QuotaVendorDetector.INSTANCE.vendor(descriptor(instance)) != vendor) {
            return;
        }
        synchronized (lock) {
            zAdd = loggedObservationInstances.add(instanceId);
        }
        boolean firstTime = zAdd;
        if (firstTime) {
            Iterable $this$sortedBy$iv = headers.entrySet();
            String line = CollectionsKt.joinToString$default(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.quota.QuotaStore$observeSubscriptionHeaders$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Map.Entry it = (Map.Entry) t;
                    String str = (String) it.getKey();
                    Map.Entry it2 = (Map.Entry) t2;
                    return ComparisonsKt.compareValues(str, (String) it2.getKey());
                }
            }), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.quota.QuotaStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QuotaStore.observeSubscriptionHeaders$lambda$40((Map.Entry) obj);
                }
            }, 30, null);
            AppLogger.INSTANCE.info("Quota", "[Quota][SubscriptionHeaders] first observation vendor=" + vendor.name() + " instance=" + StringsKt.take(instanceId, 8) + StringUtils.SPACE + line);
        }
        QuotaSubjectID subjectId = subscriptionSubject(vendor, instanceId);
        long now2 = System.currentTimeMillis();
        switch (WhenMappings.$EnumSwitchMapping$0[vendor.ordinal()]) {
            case 1:
                now = now2;
                headers$default = ClaudeSubscriptionQuotaAdapter.parseHeaders$default(ClaudeSubscriptionQuotaAdapter.INSTANCE, headers, subjectId, null, now, 4, null);
                break;
            case 2:
                now = now2;
                headers$default = CodexSubscriptionQuotaAdapter.parseHeaders$default(CodexSubscriptionQuotaAdapter.INSTANCE, headers, subjectId, null, now2, 4, null);
                break;
            default:
                now = now2;
                headers$default = null;
                break;
        }
        if (headers$default != null) {
            UpstreamQuotaSnapshot snapshot = headers$default;
            attach(instanceId, subjectId, "OAuth");
            QuotaRefreshPolicy policy = policy(vendor);
            MutableStateFlow<QuotaState> mutableStateFlow = _state;
            int $i$f$update = 0;
            while (true) {
                QuotaState value = mutableStateFlow.getValue();
                QuotaState st = value;
                Map<QuotaPoolKey, QuotaPool> mutableMap = MapsKt.toMutableMap(st.getPools());
                List<QuotaPoolBinding> mutableList = CollectionsKt.toMutableList((Collection) st.getBindings());
                boolean firstTime2 = firstTime;
                QuotaMerge.INSTANCE.ingest(snapshot, false, mutableMap, mutableList);
                QuotaSubject quotaSubjectNewSubject = st.getSubjects().get(subjectId);
                if (quotaSubjectNewSubject == null) {
                    quotaSubjectNewSubject = INSTANCE.newSubject(subjectId);
                }
                QuotaSubject s = quotaSubjectNewSubject;
                long now3 = now;
                QuotaSubject subject = s.copy((231 & 1) != 0 ? s.id : null, (231 & 2) != 0 ? s.kind : null, (231 & 4) != 0 ? s.parent : null, (231 & 8) != 0 ? s.instanceIds : null, (231 & 16) != 0 ? s.accountLabel : null, (231 & 32) != 0 ? s.plan : null, (231 & 64) != 0 ? s.state : QuotaSubject.State.Available.INSTANCE, (231 & 128) != 0 ? s.lastRefresh : QuotaRefreshGate.INSTANCE.recordObservation(s.getLastRefresh(), now3, policy));
                QuotaRefreshPolicy policy2 = policy;
                Map mapPlus = MapsKt.plus(st.getSubjects(), TuplesKt.to(subjectId, subject));
                Map<String, QuotaSnapshotSummary> summaries = st.getSummaries();
                int $i$f$update2 = $i$f$update;
                String str = subjectId + "|" + snapshot.getProvenance().getSource().name();
                QuotaSource source = snapshot.getProvenance().getSource();
                String adapterId = snapshot.getProvenance().getAdapterId();
                Iterable $this$map$iv = snapshot.getPools();
                UpstreamQuotaSnapshot snapshot2 = snapshot;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    QuotaPool it = (QuotaPool) item$iv$iv;
                    destination$iv$iv.add(it.getId());
                    $this$map$iv = $this$map$iv;
                }
                QuotaSubjectID subjectId2 = subjectId;
                if (mutableStateFlow.compareAndSet(value, st.copy((222 & 1) != 0 ? st.subjects : mapPlus, (222 & 2) != 0 ? st.pools : mutableMap, (222 & 4) != 0 ? st.bindings : mutableList, (222 & 8) != 0 ? st.capabilities : null, (222 & 16) != 0 ? st.summaries : MapsKt.plus(summaries, TuplesKt.to(str, new QuotaSnapshotSummary(subjectId, source, adapterId, now3, (List) destination$iv$iv))), (222 & 32) != 0 ? st.instanceSubjects : null, (222 & 64) != 0 ? st.instanceNotes : null, (222 & 128) != 0 ? st.refreshingInstanceIds : null))) {
                    schedulePersist();
                    return;
                }
                subjectId = subjectId2;
                policy = policy2;
                firstTime = firstTime2;
                $i$f$update = $i$f$update2;
                snapshot = snapshot2;
                now = now3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence observeSubscriptionHeaders$lambda$40(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object refreshDue(String reason, Continuation<? super Unit> continuation) {
        C16771 c16771;
        int i;
        String reason2;
        Iterator it;
        Collection destination$iv$iv;
        if (continuation instanceof C16771) {
            c16771 = (C16771) continuation;
            if ((c16771.label & Integer.MIN_VALUE) != 0) {
                c16771.label -= Integer.MIN_VALUE;
            } else {
                c16771 = new C16771(continuation);
            }
        } else {
            c16771 = new C16771(continuation);
        }
        Object $result = c16771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16771.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ProviderRepository repo = repository;
                if (repo == null) {
                    return Unit.INSTANCE;
                }
                long now = System.currentTimeMillis();
                QuotaState st = _state.getValue();
                Iterable $this$filterTo$iv$iv = repo.getConfig().getValue().getInstances();
                Collection destination$iv$iv2 = new ArrayList();
                Iterator it2 = $this$filterTo$iv$iv.iterator();
                while (true) {
                    boolean z = false;
                    if (!it2.hasNext()) {
                        List candidates = (List) destination$iv$iv2;
                        if (candidates.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        AppLogger appLogger = AppLogger.INSTANCE;
                        int size = candidates.size();
                        List $this$count$iv = candidates;
                        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                            i = 0;
                        } else {
                            int count$iv = 0;
                            for (Object element$iv : $this$count$iv) {
                                ProviderInstance it3 = (ProviderInstance) element$iv;
                                if (INSTANCE.isWatched(it3.getId()) && (count$iv = count$iv + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                            i = count$iv;
                        }
                        appLogger.info("Quota", "[Quota] ⏱️ " + reason + ": " + size + " due (watched " + i + ")");
                        reason2 = reason;
                        it = CollectionsKt.chunked(candidates, 2).iterator();
                    } else {
                        Object element$iv$iv = it2.next();
                        ProviderInstance instance = (ProviderInstance) element$iv$iv;
                        if (instance.isEnabled() && st.getInstanceNotes().get(instance.getId()) == null) {
                            QuotaInstanceDescriptor d = INSTANCE.descriptor(instance);
                            if (QuotaAdapterRegistry.INSTANCE.adapter(d).capability(d).getActive()) {
                                QuotaSubjectID sid = st.getInstanceSubjects().get(instance.getId());
                                if (sid != null) {
                                    QuotaRefreshGate quotaRefreshGate = QuotaRefreshGate.INSTANCE;
                                    QuotaSubject quotaSubject = st.getSubjects().get(sid);
                                    destination$iv$iv = destination$iv$iv2;
                                    if (quotaRefreshGate.decide(quotaSubject != null ? quotaSubject.getLastRefresh() : null, now, false, INSTANCE.policy(sid.getVendor()), INSTANCE.isWatched(instance.getId())).isAllowed()) {
                                    }
                                } else {
                                    destination$iv$iv = destination$iv$iv2;
                                }
                                z = true;
                            } else {
                                destination$iv$iv = destination$iv$iv2;
                            }
                        } else {
                            destination$iv$iv = destination$iv$iv2;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        destination$iv$iv2 = destination$iv$iv;
                    }
                    break;
                }
                break;
            case 1:
                it = (Iterator) c16771.L$1;
                reason2 = (String) c16771.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            List batch = (List) it.next();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(batch, reason2, null);
            c16771.L$0 = reason2;
            c16771.L$1 = it;
            c16771.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass3, c16771) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaStore$refreshDue$3, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/quota/QuotaRefreshResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaStore$refreshDue$3", f = "QuotaStore.kt", i = {}, l = {800}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends QuotaRefreshResult>>, Object> {
        final /* synthetic */ List<ProviderInstance> $batch;
        final /* synthetic */ String $reason;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(List<ProviderInstance> list, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$batch = list;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$batch, this.$reason, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends QuotaRefreshResult>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    Iterable $this$map$iv = this.$batch;
                    String str = this.$reason;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    Iterator it = $this$map$iv.iterator();
                    while (true) {
                        boolean z = true;
                        if (!it.hasNext()) {
                            this.label = 1;
                            Object objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv, this);
                            if (objAwaitAll == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAwaitAll;
                        }
                        Object item$iv$iv = it.next();
                        ProviderInstance instance = (ProviderInstance) item$iv$iv;
                        boolean attended = QuotaStore.INSTANCE.isWatched(instance.getId());
                        if (!attended) {
                            z = false;
                        }
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new QuotaStore$refreshDue$3$1$1(instance, str, z, null), 3, null));
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final File storeFile() {
        Context it = appContext;
        if (it != null) {
            return new File(new File(it.getNoBackupFilesDir(), "quota"), "store.json");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureLoaded() {
        Object objM13175constructorimpl;
        if (loaded) {
            return;
        }
        synchronized (lock) {
            int i = 0;
            if (loaded) {
                return;
            }
            File fileStoreFile = INSTANCE.storeFile();
            if (fileStoreFile == null) {
                return;
            }
            File file = fileStoreFile;
            loaded = true;
            if (file.exists()) {
                QuotaStore quotaStore = INSTANCE;
                Object obj = null;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(file, null, 1, null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    obj = objM13175constructorimpl;
                }
                String str = (String) obj;
                if (str == null) {
                    return;
                }
                String text = str;
                QuotaStoreFile decoded = QuotaStoreFile.INSTANCE.decode(text);
                if (decoded == null) {
                    AppLogger.INSTANCE.warning("Quota", "[Quota] store.json unreadable (" + text.length() + " bytes) - starting empty");
                    return;
                }
                MutableStateFlow<QuotaState> mutableStateFlow = _state;
                Iterable $this$associateBy$iv = decoded.getSubjects();
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    destination$iv$iv.put(((QuotaSubject) element$iv$iv).getId(), element$iv$iv);
                }
                Iterable $this$associateBy$iv2 = decoded.getPools();
                int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
                for (Object element$iv$iv2 : $this$associateBy$iv2) {
                    destination$iv$iv2.put(((QuotaPool) element$iv$iv2).getId(), element$iv$iv2);
                }
                List<QuotaPoolBinding> bindings = decoded.getBindings();
                Iterable $this$associateBy$iv3 = decoded.getCapabilities();
                int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                Map destination$iv$iv3 = new LinkedHashMap(capacity$iv3);
                for (Object element$iv$iv3 : $this$associateBy$iv3) {
                    destination$iv$iv3.put(((QuotaCapabilityRecord) element$iv$iv3).getKey(), element$iv$iv3);
                    text = text;
                    i = i;
                }
                Iterable $this$associateBy$iv4 = decoded.getSummaries();
                int $i$f$associateBy = 0;
                int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv4, 10)), 16);
                Map destination$iv$iv4 = new LinkedHashMap(capacity$iv4);
                for (Object element$iv$iv4 : $this$associateBy$iv4) {
                    QuotaSnapshotSummary it = (QuotaSnapshotSummary) element$iv$iv4;
                    Iterable $this$associateBy$iv5 = $this$associateBy$iv4;
                    destination$iv$iv4.put(it.getSubjectId() + "|" + it.getSource().name(), element$iv$iv4);
                    $this$associateBy$iv4 = $this$associateBy$iv5;
                    $i$f$associateBy = $i$f$associateBy;
                    file = file;
                }
                mutableStateFlow.setValue(new QuotaState(destination$iv$iv, destination$iv$iv2, bindings, destination$iv$iv3, destination$iv$iv4, decoded.getInstanceSubjects(), null, null, 192, null));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void schedulePersist() {
        synchronized (lock) {
            Job job = persistJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            persistJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new QuotaStore$schedulePersist$1$1(null), 3, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushPersist() {
        File target;
        synchronized (lock) {
            Job job = persistJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            persistJob = null;
            Unit unit = Unit.INSTANCE;
        }
        if (loaded && (target = storeFile()) != null) {
            QuotaState st = _state.getValue();
            QuotaStoreFile file = new QuotaStoreFile(0, CollectionsKt.toList(st.getSubjects().values()), CollectionsKt.toList(st.getPools().values()), st.getBindings(), CollectionsKt.toList(st.getCapabilities().values()), CollectionsKt.toList(st.getSummaries().values()), st.getInstanceSubjects(), 1, (DefaultConstructorMarker) null);
            try {
                File parentFile = target.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File tmp = new File(target.getParentFile(), "store.json.tmp");
                FilesKt.writeText$default(tmp, QuotaStoreFile.INSTANCE.encode(file), null, 2, null);
                if (!tmp.renameTo(target)) {
                    target.delete();
                    tmp.renameTo(target);
                }
            } catch (Exception e) {
                AppLogger.INSTANCE.error("Quota", "[Quota] persist failed: " + e.getClass().getSimpleName());
            }
        }
    }

    public final QuotaRefreshPolicy policy(QuotaVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return QuotaRefreshPolicy.INSTANCE.forVendor(vendor);
    }

    private final ProviderInstance instance(String id) {
        StateFlow<ProviderConfig> config;
        ProviderConfig value;
        List<ProviderInstance> instances;
        ProviderRepository providerRepository = repository;
        Object obj = null;
        if (providerRepository == null || (config = providerRepository.getConfig()) == null || (value = config.getValue()) == null || (instances = value.getInstances()) == null) {
            return null;
        }
        for (Object obj2 : instances) {
            ProviderInstance it = (ProviderInstance) obj2;
            if (Intrinsics.areEqual(it.getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (ProviderInstance) obj;
    }

    public final QuotaInstanceDescriptor descriptor(ProviderInstance instance) {
        QuotaInstanceDescriptor.ProviderKind providerKind;
        String it;
        Intrinsics.checkNotNullParameter(instance, "instance");
        String id = instance.getId();
        String label = instance.getLabel();
        switch (WhenMappings.$EnumSwitchMapping$1[instance.getProviderType().ordinal()]) {
            case 1:
                providerKind = QuotaInstanceDescriptor.ProviderKind.openAI;
                break;
            case 2:
                providerKind = QuotaInstanceDescriptor.ProviderKind.anthropic;
                break;
            case 3:
                providerKind = QuotaInstanceDescriptor.ProviderKind.gemini;
                break;
            case 4:
                providerKind = QuotaInstanceDescriptor.ProviderKind.antigravity;
                break;
            case 5:
                providerKind = QuotaInstanceDescriptor.ProviderKind.openRouter;
                break;
            case 6:
                providerKind = QuotaInstanceDescriptor.ProviderKind.openAIResponses;
                break;
            case 7:
                providerKind = QuotaInstanceDescriptor.ProviderKind.xAI;
                break;
            case 8:
                providerKind = QuotaInstanceDescriptor.ProviderKind.kimiCode;
                break;
            case 9:
                providerKind = QuotaInstanceDescriptor.ProviderKind.githubCopilot;
                break;
            case 10:
                providerKind = QuotaInstanceDescriptor.ProviderKind.unsupported;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        boolean z = instance.getCredentialType() == ProviderCredential.oauth;
        boolean zIsEnabled = instance.isEnabled();
        String customBaseURL = instance.getCustomBaseURL();
        String str = null;
        if (customBaseURL != null && (it = StringsKt.trim((CharSequence) customBaseURL).toString()) != null) {
            if (it.length() > 0) {
                str = it;
            }
        }
        return new QuotaInstanceDescriptor(id, label, providerKind, z, zIsEnabled, str, isOpenCodeChannel(instance));
    }

    public final boolean isOpenCodeChannel(ProviderInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        switch (WhenMappings.$EnumSwitchMapping$1[instance.getProviderType().ordinal()]) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return OpenCodeSessionHeader.INSTANCE.matches(instance.getCustomBaseURL());
            case 2:
            case 3:
            case 4:
            case 10:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String credential(ProviderInstance instance) {
        OAuthManager oAuthManagerForInstance;
        String strLoadManualBearerToken;
        String it;
        String it2;
        ProviderRepository repo = repository;
        if (repo == null) {
            return null;
        }
        String strLoadApiKey = repo.loadApiKey(instance.getId());
        if (strLoadApiKey != null && (it2 = StringsKt.trim((CharSequence) strLoadApiKey).toString()) != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                return it2;
            }
        }
        Context ctx = appContext;
        if (ctx == null || (oAuthManagerForInstance = OAuthManager.INSTANCE.forInstance(ctx, instance)) == null || (strLoadManualBearerToken = oAuthManagerForInstance.loadManualBearerToken()) == null || (it = StringsKt.trim((CharSequence) strLoadManualBearerToken).toString()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }
}
