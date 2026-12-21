package com.openminis.app.mibot.providers;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.oauth.XaiAuth;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.gateway.GatewayHealth;
import com.openminis.app.mibot.gateway.GatewayNet;
import com.openminis.app.mibot.vault.VaultBroker;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelTools.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0007J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0007H\u0002J.\u0010\"\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010%R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/mibot/providers/ModelTester;", "", "<init>", "()V", "_results", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/openminis/app/mibot/providers/ModelTester$Result;", "results", "Lkotlinx/coroutines/flow/StateFlow;", "getResults", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "key", "instanceId", "modelId", "file", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "ensureLoaded", "", "persist", "baseFor", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "classify", "code", "", ChatSearchUnits.BODY, "networkReason", "detail", "test", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/data/model/ProviderInstance;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelTester {
    private static volatile boolean loaded;
    public static final ModelTester INSTANCE = new ModelTester();
    private static final MutableStateFlow<Map<String, Result>> _results = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, Result>> results = FlowKt.asStateFlow(_results);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ModelTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.anthropic.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ModelTools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mibot/providers/ModelTester$Result;", "", "ok", "", "latencyMs", "", HelperHandoff.KEY_REASON, "", MainScreenWatch.KEY_AT, "<init>", "(ZJLjava/lang/String;J)V", "getOk", "()Z", "getLatencyMs", "()J", "getReason", "()Ljava/lang/String;", "getAt", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 0;
        private final long at;
        private final long latencyMs;
        private final boolean ok;
        private final String reason;

        public static /* synthetic */ Result copy$default(Result result, boolean z, long j, String str, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = result.ok;
            }
            if ((i & 2) != 0) {
                j = result.latencyMs;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                str = result.reason;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                j2 = result.at;
            }
            return result.copy(z, j3, str2, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLatencyMs() {
            return this.latencyMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final Result copy(boolean ok, long latencyMs, String reason, long at) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Result(ok, latencyMs, reason, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.ok == result.ok && this.latencyMs == result.latencyMs && Intrinsics.areEqual(this.reason, result.reason) && this.at == result.at;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.ok) * 31) + Long.hashCode(this.latencyMs)) * 31) + this.reason.hashCode()) * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "Result(ok=" + this.ok + ", latencyMs=" + this.latencyMs + ", reason=" + this.reason + ", at=" + this.at + ")";
        }

        public Result(boolean ok, long latencyMs, String reason, long at) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.ok = ok;
            this.latencyMs = latencyMs;
            this.reason = reason;
            this.at = at;
        }

        public /* synthetic */ Result(boolean z, long j, String str, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, j, str, (i & 8) != 0 ? System.currentTimeMillis() : j2);
        }

        public final long getAt() {
            return this.at;
        }

        public final long getLatencyMs() {
            return this.latencyMs;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    private ModelTester() {
    }

    public final StateFlow<Map<String, Result>> getResults() {
        return results;
    }

    public final String key(String instanceId, String modelId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return instanceId + "|" + modelId;
    }

    private final File file(Context ctx) {
        return new File(ctx.getApplicationContext().getFilesDir(), "mibot-model-tests.json");
    }

    public final void ensureLoaded(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            ModelTester $this$ensureLoaded_u24lambda_u241 = this;
            JSONObject o = new JSONObject(FilesKt.readText$default($this$ensureLoaded_u24lambda_u241.file(ctx), null, 1, null));
            MutableStateFlow<Map<String, Result>> mutableStateFlow = _results;
            Iterator<String> itKeys = o.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence $this$associateWith$iv = SequencesKt.asSequence(itKeys);
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$associateWith$iv) {
                String k = (String) element$iv$iv;
                JSONObject r = o.getJSONObject(k);
                boolean zOptBoolean = r.optBoolean("ok");
                long jOptLong = r.optLong("ms");
                String strOptString = r.optString(HelperHandoff.KEY_REASON);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                result$iv.put(element$iv$iv, new Result(zOptBoolean, jOptLong, strOptString, r.optLong(MainScreenWatch.KEY_AT)));
                o = o;
                $this$ensureLoaded_u24lambda_u241 = $this$ensureLoaded_u24lambda_u241;
            }
            mutableStateFlow.setValue(result$iv);
            kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist(Context ctx) throws JSONException {
        JSONObject o = new JSONObject();
        for (Map.Entry<String, Result> entry : _results.getValue().entrySet()) {
            String k = entry.getKey();
            Result r = entry.getValue();
            o.put(k, new JSONObject().put("ok", r.getOk()).put("ms", r.getLatencyMs()).put(HelperHandoff.KEY_REASON, r.getReason()).put(MainScreenWatch.KEY_AT, r.getAt()));
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            ModelTester $this$persist_u24lambda_u243 = this;
            File file = $this$persist_u24lambda_u243.file(ctx);
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
            kotlin.Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String baseFor(ProviderInstance inst) {
        String effectiveBaseURL = inst.getEffectiveBaseURL();
        if (effectiveBaseURL == null) {
            switch (WhenMappings.$EnumSwitchMapping$0[inst.getProviderType().ordinal()]) {
                case 1:
                    return "https://api.openai.com/v1";
                case 2:
                    return OpenRouterAuth.API_BASE;
                case 3:
                    return "https://api.anthropic.com";
                case 4:
                    return XaiAuth.API_BASE;
                default:
                    return null;
            }
        }
        return effectiveBaseURL;
    }

    public final String classify(Context ctx, int code, String body) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(body, "body");
        String b = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(b, "toLowerCase(...)");
        if (code == 401 || (code == 403 && (StringsKt.contains$default((CharSequence) b, (CharSequence) "key", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "auth", false, 2, (Object) null)))) {
            return LangKt.tc(ctx, "401 key 无效", "401 invalid key");
        }
        if (code == 402 || StringsKt.contains$default((CharSequence) b, (CharSequence) "insufficient", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) body, (CharSequence) "余额", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "balance", false, 2, (Object) null) || (StringsKt.contains$default((CharSequence) b, (CharSequence) "quota", false, 2, (Object) null) && code != 429)) {
            return LangKt.tc(ctx, code + " 余额不足", code + " no credit");
        }
        if (code == 429) {
            return LangKt.tc(ctx, "429 限流", "429 rate-limited");
        }
        if (code == 404 || StringsKt.contains$default((CharSequence) b, (CharSequence) "model_not_found", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "does not exist", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "not found", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) body, (CharSequence) "模型不存在", false, 2, (Object) null)) {
            return LangKt.tc(ctx, code + " 模型不存在", code + " model not found");
        }
        if (code == 403) {
            return LangKt.tc(ctx, "403 无权限", "403 forbidden");
        }
        if (code >= 500) {
            return LangKt.tc(ctx, code + " 服务端错误", code + " server error");
        }
        return "HTTP " + code + StringUtils.SPACE + StringsKt.replace$default(StringsKt.take(body, 80), '\n', ' ', false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String networkReason(Context ctx, String detail) {
        String d = StringsKt.removePrefix(detail, (CharSequence) "error: ");
        String l = d.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(l, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) l, (CharSequence) "timeout", false, 2, (Object) null)) {
            return LangKt.tc(ctx, "网络超时", "Timed out");
        }
        if (StringsKt.startsWith$default(l, "dns", false, 2, (Object) null)) {
            return LangKt.tc(ctx, "DNS 解析失败", "DNS failed");
        }
        if (StringsKt.startsWith$default(l, "tls", false, 2, (Object) null)) {
            return LangKt.tc(ctx, "TLS 握手失败", "TLS failed");
        }
        return LangKt.tc(ctx, "网络异常：", "Network: ") + StringsKt.take(d, 60);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.providers.ModelTester$test$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelTools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/providers/ModelTester$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.providers.ModelTester$test$2", f = "ModelTools.kt", i = {0}, l = {163}, m = "invokeSuspend", n = {"apiKey"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ProviderInstance $inst;
        final /* synthetic */ String $modelId;
        final /* synthetic */ ProviderRepository $repo;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, ProviderRepository providerRepository, ProviderInstance providerInstance, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$repo = providerRepository;
            this.$inst = providerInstance;
            this.$modelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ctx, this.$repo, this.$inst, this.$modelId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0082  */
        /* JADX WARN: Code duplicated, block: B:25:0x008b  */
        /* JADX WARN: Code duplicated, block: B:26:0x008d  */
        /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0389, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0389, blocks: (B:15:0x006a, B:23:0x0083, B:27:0x008e, B:30:0x0099), top: B:103:0x006a }] */
        /* JADX WARN: Code duplicated, block: B:34:0x010f  */
        /* JADX WARN: Code duplicated, block: B:36:0x0125 A[Catch: all -> 0x017a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x017a, blocks: (B:45:0x01d3, B:48:0x01ea, B:49:0x01f7, B:54:0x0205, B:55:0x021d, B:36:0x0125, B:44:0x0189), top: B:102:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0181 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x0183  */
        /* JADX WARN: Code duplicated, block: B:47:0x01e8 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:48:0x01ea A[Catch: all -> 0x017a, TryCatch #3 {all -> 0x017a, blocks: (B:45:0x01d3, B:48:0x01ea, B:49:0x01f7, B:54:0x0205, B:55:0x021d, B:36:0x0125, B:44:0x0189), top: B:102:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01f7 A[Catch: all -> 0x017a, TryCatch #3 {all -> 0x017a, blocks: (B:45:0x01d3, B:48:0x01ea, B:49:0x01f7, B:54:0x0205, B:55:0x021d, B:36:0x0125, B:44:0x0189), top: B:102:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0200  */
        /* JADX WARN: Code duplicated, block: B:52:0x0202  */
        /* JADX WARN: Code duplicated, block: B:54:0x0205 A[Catch: all -> 0x017a, TryCatch #3 {all -> 0x017a, blocks: (B:45:0x01d3, B:48:0x01ea, B:49:0x01f7, B:54:0x0205, B:55:0x021d, B:36:0x0125, B:44:0x0189), top: B:102:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0251 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x0252  */
        /* JADX WARN: Code duplicated, block: B:64:0x028d A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:66:0x02ac A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:67:0x02b1 A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:71:0x02da A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0300 A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0313 A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:75:0x033e A[Catch: all -> 0x036e, TryCatch #6 {all -> 0x036e, blocks: (B:62:0x025a, B:64:0x028d, B:66:0x02ac, B:68:0x02ce, B:67:0x02b1, B:71:0x02da, B:76:0x0367, B:72:0x0300, B:74:0x0313, B:75:0x033e), top: B:110:0x025a }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0374  */
        /* JADX WARN: Code duplicated, block: B:93:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:95:0x03aa  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws JSONException {
            Object $result2;
            boolean gemini;
            boolean anthropic;
            String base;
            Object obj;
            Context context;
            Pair pair;
            Map $this$invokeSuspend_u24lambda_u242_u24lambda_u240;
            Context context2;
            Object obj2;
            Object $result3;
            ProviderInstance providerInstance;
            final String apiKey;
            String str;
            boolean z;
            Result r;
            Object objM13175constructorimpl;
            Throwable it;
            String message;
            GatewayNet.Outcome o;
            Function1 scrub;
            Integer code;
            Result result;
            String detail;
            AnonymousClass2 anonymousClass2 = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ModelTester.INSTANCE.ensureLoaded(anonymousClass2.$ctx);
                    String apiKey2 = anonymousClass2.$repo.usableApiKey(anonymousClass2.$inst);
                    if (apiKey2 == null) {
                        r = new Result(false, 0L, LangKt.tc(anonymousClass2.$ctx, "没有 Key", "No key"), 0L, 8, null);
                    } else {
                        ProviderInstance providerInstance2 = anonymousClass2.$inst;
                        String str2 = anonymousClass2.$modelId;
                        Context context3 = anonymousClass2.$ctx;
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                            if (providerInstance2.getProviderType() == ProviderType.gemini) {
                                try {
                                    if (providerInstance2.getEffectiveBaseURL() == null) {
                                        gemini = true;
                                    } else {
                                        gemini = false;
                                    }
                                    if (providerInstance2.getProviderType() == ProviderType.anthropic) {
                                        anthropic = true;
                                    } else {
                                        anthropic = false;
                                    }
                                    base = ModelTester.INSTANCE.baseFor(providerInstance2);
                                    try {
                                        try {
                                            if (gemini) {
                                                $result = $result;
                                                obj = coroutine_suspended;
                                                context = context3;
                                                pair = TuplesKt.to("https://generativelanguage.googleapis.com/v1beta/models/" + StringsKt.removePrefix(str2, (CharSequence) "models/") + ":generateContent?key=" + apiKey2, new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "hi"))))).put("generationConfig", new JSONObject().put("maxOutputTokens", 1)));
                                            } else {
                                                obj = coroutine_suspended;
                                                context = context3;
                                                if (anthropic) {
                                                    $result = $result;
                                                    Intrinsics.checkNotNull(base);
                                                    pair = TuplesKt.to(StringsKt.removeSuffix(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX), (CharSequence) "/v1") + "/v1/messages", new JSONObject().put("model", str2).put("max_tokens", 1).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "hi"))));
                                                } else {
                                                    if (base != null) {
                                                        throw new IllegalStateException(LangKt.tc(context, "这个服务商不支持快速测试", "Quick test not supported"));
                                                    }
                                                    try {
                                                        pair = TuplesKt.to(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX) + "/chat/completions", new JSONObject().put("model", str2).put("max_tokens", 1).put("stream", false).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "hi"))));
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        anonymousClass2 = this;
                                                        $result2 = $result;
                                                        kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                                                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                        it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                        if (it != null) {
                                                            message = it.getMessage();
                                                            if (message == null) {
                                                                message = it.getClass().getSimpleName();
                                                            }
                                                            Intrinsics.checkNotNull(message);
                                                            objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                                                        }
                                                        r = (Result) objM13175constructorimpl;
                                                        ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                                                        ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                                                        return r;
                                                    }
                                                }
                                            }
                                            String url = (String) pair.component1();
                                            JSONObject body = (JSONObject) pair.component2();
                                            $this$invokeSuspend_u24lambda_u242_u24lambda_u240 = MapsKt.createMapBuilder();
                                            if (!gemini) {
                                                if (anthropic) {
                                                    $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put("x-api-key", apiKey2);
                                                    $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put("anthropic-version", "2023-06-01");
                                                } else {
                                                    if (apiKey2.length() > 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (z) {
                                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey2);
                                                    }
                                                }
                                            }
                                            Map headers = MapsKt.build($this$invokeSuspend_u24lambda_u242_u24lambda_u240);
                                            GatewayNet gatewayNet = GatewayNet.INSTANCE;
                                            String id = providerInstance2.getId();
                                            String string = body.toString();
                                            anonymousClass2 = this;
                                            anonymousClass2.L$0 = apiKey2;
                                            anonymousClass2.L$1 = providerInstance2;
                                            anonymousClass2.L$2 = str2;
                                            Context context4 = context;
                                            anonymousClass2.L$3 = context4;
                                            anonymousClass2.label = 1;
                                            context2 = context4;
                                            $result2 = gatewayNet.request(id, url, (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : headers, (40 & 16) != 0 ? null : string, (40 & 32) != 0 ? false : false, this);
                                            obj2 = obj;
                                            if ($result2 == obj2) {
                                                return obj2;
                                            }
                                            $result3 = $result;
                                            providerInstance = providerInstance2;
                                            apiKey = apiKey2;
                                            str = str2;
                                            try {
                                                o = (GatewayNet.Outcome) $result2;
                                                scrub = new Function1() { // from class: com.openminis.app.mibot.providers.ModelTester$test$2$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj3) {
                                                        return ModelTester.AnonymousClass2.invokeSuspend$lambda$2$lambda$1(apiKey, (String) obj3);
                                                    }
                                                };
                                                code = o.getCode();
                                                if (SetsKt.setOf((Object[]) new GatewayNet.Kind[]{GatewayNet.Kind.OK, GatewayNet.Kind.NETWORK, GatewayNet.Kind.AUTH, GatewayNet.Kind.QUOTA}).contains(o.getKind())) {
                                                    GatewayHealth.INSTANCE.init(context2);
                                                    GatewayHealth gatewayHealth = GatewayHealth.INSTANCE;
                                                    String id2 = providerInstance.getId();
                                                    GatewayNet.Outcome outcomeCopy$default = GatewayNet.Outcome.copy$default(o, null, null, 0L, null, "", 15, null);
                                                    if (code == null) {
                                                        detail = o.getDetail();
                                                    } else {
                                                        detail = "HTTP " + code + ScheduledTaskDetailModel.CARD_SEPARATOR + str;
                                                    }
                                                    gatewayHealth.recordProbe(id2, outcomeCopy$default, (String) scrub.invoke(detail));
                                                }
                                                if (code == null) {
                                                    result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.networkReason(context2, o.getDetail())), 0L, 8, null);
                                                } else if (new IntRange(200, 299).contains(code.intValue())) {
                                                    result = new Result(true, o.getLatencyMs(), o.getLatencyMs() + " ms", 0L, 8, null);
                                                } else {
                                                    result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.classify(context2, code.intValue(), o.getBody())), 0L, 8, null);
                                                }
                                                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(result);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                $result2 = $result3;
                                                kotlin.Result.Companion companion3 = kotlin.Result.INSTANCE;
                                                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                            it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                            if (it != null) {
                                                message = it.getMessage();
                                                if (message == null) {
                                                    message = it.getClass().getSimpleName();
                                                }
                                                Intrinsics.checkNotNull(message);
                                                objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                                            }
                                            r = (Result) objM13175constructorimpl;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            $result2 = $result;
                                            kotlin.Result.Companion companion4 = kotlin.Result.INSTANCE;
                                            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                            if (it != null) {
                                                message = it.getMessage();
                                                if (message == null) {
                                                    message = it.getClass().getSimpleName();
                                                }
                                                Intrinsics.checkNotNull(message);
                                                objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                                            }
                                            r = (Result) objM13175constructorimpl;
                                            ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                                            ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                                            return r;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    $result2 = $result;
                                    kotlin.Result.Companion companion5 = kotlin.Result.INSTANCE;
                                    objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (it != null) {
                                        message = it.getMessage();
                                        if (message == null) {
                                            message = it.getClass().getSimpleName();
                                        }
                                        Intrinsics.checkNotNull(message);
                                        objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                                    }
                                    r = (Result) objM13175constructorimpl;
                                    ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                                    ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                                    return r;
                                }
                            } else {
                                gemini = false;
                                if (providerInstance2.getProviderType() == ProviderType.anthropic) {
                                    anthropic = true;
                                } else {
                                    anthropic = false;
                                }
                                base = ModelTester.INSTANCE.baseFor(providerInstance2);
                                if (gemini) {
                                    $result = $result;
                                    obj = coroutine_suspended;
                                    context = context3;
                                    pair = TuplesKt.to("https://generativelanguage.googleapis.com/v1beta/models/" + StringsKt.removePrefix(str2, (CharSequence) "models/") + ":generateContent?key=" + apiKey2, new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "hi"))))).put("generationConfig", new JSONObject().put("maxOutputTokens", 1)));
                                } else {
                                    obj = coroutine_suspended;
                                    context = context3;
                                    if (anthropic) {
                                        $result = $result;
                                        Intrinsics.checkNotNull(base);
                                        pair = TuplesKt.to(StringsKt.removeSuffix(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX), (CharSequence) "/v1") + "/v1/messages", new JSONObject().put("model", str2).put("max_tokens", 1).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "hi"))));
                                    } else {
                                        if (base != null) {
                                            throw new IllegalStateException(LangKt.tc(context, "这个服务商不支持快速测试", "Quick test not supported"));
                                        }
                                        pair = TuplesKt.to(StringsKt.trimEnd(base, IOUtils.DIR_SEPARATOR_UNIX) + "/chat/completions", new JSONObject().put("model", str2).put("max_tokens", 1).put("stream", false).put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", "hi"))));
                                    }
                                }
                                String url2 = (String) pair.component1();
                                JSONObject body2 = (JSONObject) pair.component2();
                                $this$invokeSuspend_u24lambda_u242_u24lambda_u240 = MapsKt.createMapBuilder();
                                if (!gemini) {
                                    if (anthropic) {
                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put("x-api-key", apiKey2);
                                        $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put("anthropic-version", "2023-06-01");
                                    } else {
                                        if (apiKey2.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            $this$invokeSuspend_u24lambda_u242_u24lambda_u240.put(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey2);
                                        }
                                    }
                                }
                                Map headers2 = MapsKt.build($this$invokeSuspend_u24lambda_u242_u24lambda_u240);
                                GatewayNet gatewayNet2 = GatewayNet.INSTANCE;
                                String id3 = providerInstance2.getId();
                                String string2 = body2.toString();
                                anonymousClass2 = this;
                                anonymousClass2.L$0 = apiKey2;
                                anonymousClass2.L$1 = providerInstance2;
                                anonymousClass2.L$2 = str2;
                                Context context5 = context;
                                anonymousClass2.L$3 = context5;
                                anonymousClass2.label = 1;
                                context2 = context5;
                                $result2 = gatewayNet2.request(id3, url2, (40 & 4) != 0 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST, (40 & 8) != 0 ? MapsKt.emptyMap() : headers2, (40 & 16) != 0 ? null : string2, (40 & 32) != 0 ? false : false, this);
                                obj2 = obj;
                                if ($result2 == obj2) {
                                    return obj2;
                                }
                                $result3 = $result;
                                providerInstance = providerInstance2;
                                apiKey = apiKey2;
                                str = str2;
                                o = (GatewayNet.Outcome) $result2;
                                scrub = new Function1() { // from class: com.openminis.app.mibot.providers.ModelTester$test$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return ModelTester.AnonymousClass2.invokeSuspend$lambda$2$lambda$1(apiKey, (String) obj3);
                                    }
                                };
                                code = o.getCode();
                                if (SetsKt.setOf((Object[]) new GatewayNet.Kind[]{GatewayNet.Kind.OK, GatewayNet.Kind.NETWORK, GatewayNet.Kind.AUTH, GatewayNet.Kind.QUOTA}).contains(o.getKind())) {
                                    GatewayHealth.INSTANCE.init(context2);
                                    GatewayHealth gatewayHealth2 = GatewayHealth.INSTANCE;
                                    String id4 = providerInstance.getId();
                                    GatewayNet.Outcome outcomeCopy$default2 = GatewayNet.Outcome.copy$default(o, null, null, 0L, null, "", 15, null);
                                    if (code == null) {
                                        detail = o.getDetail();
                                    } else {
                                        detail = "HTTP " + code + ScheduledTaskDetailModel.CARD_SEPARATOR + str;
                                    }
                                    gatewayHealth2.recordProbe(id4, outcomeCopy$default2, (String) scrub.invoke(detail));
                                }
                                if (code == null) {
                                    result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.networkReason(context2, o.getDetail())), 0L, 8, null);
                                } else if (new IntRange(200, 299).contains(code.intValue())) {
                                    result = new Result(true, o.getLatencyMs(), o.getLatencyMs() + " ms", 0L, 8, null);
                                } else {
                                    result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.classify(context2, code.intValue(), o.getBody())), 0L, 8, null);
                                }
                                objM13175constructorimpl = kotlin.Result.m13175constructorimpl(result);
                                it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    message = it.getMessage();
                                    if (message == null) {
                                        message = it.getClass().getSimpleName();
                                    }
                                    Intrinsics.checkNotNull(message);
                                    objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                                }
                                r = (Result) objM13175constructorimpl;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            $result2 = $result;
                        }
                    }
                    ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                    ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                    return r;
                case 1:
                    $result2 = $result;
                    Context context6 = (Context) anonymousClass2.L$3;
                    str = (String) anonymousClass2.L$2;
                    providerInstance = (ProviderInstance) anonymousClass2.L$1;
                    apiKey = (String) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result2);
                        context2 = context6;
                        $result3 = $result2;
                        o = (GatewayNet.Outcome) $result2;
                        scrub = new Function1() { // from class: com.openminis.app.mibot.providers.ModelTester$test$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return ModelTester.AnonymousClass2.invokeSuspend$lambda$2$lambda$1(apiKey, (String) obj3);
                            }
                        };
                        code = o.getCode();
                        if (SetsKt.setOf((Object[]) new GatewayNet.Kind[]{GatewayNet.Kind.OK, GatewayNet.Kind.NETWORK, GatewayNet.Kind.AUTH, GatewayNet.Kind.QUOTA}).contains(o.getKind())) {
                            GatewayHealth.INSTANCE.init(context2);
                            GatewayHealth gatewayHealth3 = GatewayHealth.INSTANCE;
                            String id5 = providerInstance.getId();
                            GatewayNet.Outcome outcomeCopy$default3 = GatewayNet.Outcome.copy$default(o, null, null, 0L, null, "", 15, null);
                            if (code == null) {
                                detail = o.getDetail();
                            } else {
                                detail = "HTTP " + code + ScheduledTaskDetailModel.CARD_SEPARATOR + str;
                            }
                            gatewayHealth3.recordProbe(id5, outcomeCopy$default3, (String) scrub.invoke(detail));
                        }
                        if (code == null) {
                            result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.networkReason(context2, o.getDetail())), 0L, 8, null);
                        } else if (new IntRange(200, 299).contains(code.intValue())) {
                            result = new Result(true, o.getLatencyMs(), o.getLatencyMs() + " ms", 0L, 8, null);
                        } else {
                            result = new Result(false, o.getLatencyMs(), (String) scrub.invoke(ModelTester.INSTANCE.classify(context2, code.intValue(), o.getBody())), 0L, 8, null);
                        }
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(result);
                    } catch (Throwable th7) {
                        th = th7;
                        kotlin.Result.Companion companion6 = kotlin.Result.INSTANCE;
                        objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
                        it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            message = it.getMessage();
                            if (message == null) {
                                message = it.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                        }
                        r = (Result) objM13175constructorimpl;
                        ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                        ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                        return r;
                    }
                    it = kotlin.Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        message = it.getMessage();
                        if (message == null) {
                            message = it.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        objM13175constructorimpl = new Result(false, 0L, StringsKt.take(message, 80), 0L, 8, null);
                    }
                    r = (Result) objM13175constructorimpl;
                    ModelTester._results.setValue(MapsKt.plus((Map) ModelTester._results.getValue(), TuplesKt.to(ModelTester.INSTANCE.key(anonymousClass2.$inst.getId(), anonymousClass2.$modelId), r)));
                    ModelTester.INSTANCE.persist(anonymousClass2.$ctx);
                    return r;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$2$lambda$1(String $apiKey, String t) {
            return VaultBroker.INSTANCE.scrub(t, CollectionsKt.listOf($apiKey));
        }
    }

    public final Object test(Context ctx, ProviderRepository repo, ProviderInstance inst, String modelId, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, repo, inst, modelId, null), continuation);
    }
}
