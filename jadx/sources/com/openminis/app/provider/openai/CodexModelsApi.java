package com.openminis.app.provider.openai;

import android.content.Context;
import com.omegabot.core.OmegaControl;
import com.openminis.app.data.FastModePrefs;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.ProviderModelsCache;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CodexModelsApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001GB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J'\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0000¢\u0006\u0002\b!J(\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J'\u0010#\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0000¢\u0006\u0002\b$J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010&\u001a\u00020\u0005H\u0000¢\u0006\u0002\b'J\u0012\u0010(\u001a\u0004\u0018\u00010\u001e2\u0006\u0010)\u001a\u00020*H\u0002J\u001d\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020*H\u0000¢\u0006\u0002\b,J\u0017\u0010-\u001a\u0004\u0018\u00010\u00172\u0006\u0010)\u001a\u00020*H\u0002¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020*H\u0002J!\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000¢\u0006\u0002\b2J/\u00103\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000¢\u0006\u0002\b5J#\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0002\u0010:J\u0018\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0012\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d*\u00020FH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR'\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b?\u0010@¨\u0006H"}, d2 = {"Lcom/openminis/app/provider/openai/CodexModelsApi;", "", "<init>", "()V", "TAG", "", "MODELS_URL", "client", "Lokhttp3/OkHttpClient;", "cache", "Lcom/openminis/app/provider/ProviderModelsCache;", "HIDDEN_VISIBILITIES", "", "getHIDDEN_VISIBILITIES$app_githubDebug", "()Ljava/util/Set;", "fetchModels", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "accessToken", "accountId", "clientVersion", "context", "Landroid/content/Context;", "forceRefresh", "", "netTag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordUltrafast", "", "models", "", "Lcom/openminis/app/data/model/LLMModel;", "discoveryRequest", "Lokhttp3/Request$Builder;", "discoveryRequest$app_githubDebug", "invalidate", "cacheKey", "cacheKey$app_githubDebug", "parseModels", "body", "parseModels$app_githubDebug", "parseEntry", "obj", "Lorg/json/JSONObject;", "parseServiceTiers", "parseServiceTiers$app_githubDebug", "parseReasoning", "(Lorg/json/JSONObject;)Ljava/lang/Boolean;", "parseEffortTiers", "enrichPreservingFresh", "fresh", "enrichPreservingFresh$app_githubDebug", "restoreAuthoritative", "enriched", "restoreAuthoritative$app_githubDebug", "maxCapacity", "", "fromRoute", "fromCatalog", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;", "preferredName", "id", "builtInNames", "", "getBuiltInNames", "()Ljava/util/Map;", "builtInNames$delegate", "Lkotlin/Lazy;", "cosmeticKey", "s", "toStringList", "Lorg/json/JSONArray;", "Result", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class CodexModelsApi {
    private static final String MODELS_URL = "https://chatgpt.com/backend-api/codex/models";
    private static final String TAG = "CodexModelsApi";
    public static final CodexModelsApi INSTANCE = new CodexModelsApi();
    private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS).build();
    private static final ProviderModelsCache cache = new ProviderModelsCache("codex-oauth", 0, 2, (DefaultConstructorMarker) null);
    private static final Set<String> HIDDEN_VISIBILITIES = SetsKt.setOf(new String[]{"hide", "hidden", "internal", "none"});

    /* JADX INFO: renamed from: builtInNames$delegate, reason: from kotlin metadata */
    private static final Lazy builtInNames = LazyKt.lazy(new Function0() { // from class: com.openminis.app.provider.openai.CodexModelsApi$$ExternalSyntheticLambda0
        public final Object invoke() {
            return CodexModelsApi.builtInNames_delegate$lambda$17();
        }
    });
    public static final int $stable = 8;

    private CodexModelsApi() {
    }

    public final Set<String> getHIDDEN_VISIBILITIES$app_githubDebug() {
        return HIDDEN_VISIBILITIES;
    }

    /* JADX INFO: compiled from: CodexModelsApi.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "", "Success", "AuthFailed", "Failed", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result$AuthFailed;", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result$Failed;", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result$Success;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public interface Result {

        /* JADX INFO: compiled from: CodexModelsApi.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/provider/openai/CodexModelsApi$Result$Success;", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "models", "", "Lcom/openminis/app/data/model/LLMModel;", "<init>", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        public static final /* data */ class Success implements Result {
            public static final int $stable = 8;
            private final List<LLMModel> models;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = success.models;
                }
                return success.copy(list);
            }

            public final List<LLMModel> component1() {
                return this.models;
            }

            public final Success copy(List<LLMModel> models) {
                Intrinsics.checkNotNullParameter(models, "models");
                return new Success(models);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.models, ((Success) other).models);
            }

            public int hashCode() {
                return this.models.hashCode();
            }

            public String toString() {
                return "Success(models=" + this.models + ")";
            }

            public Success(List<LLMModel> list) {
                Intrinsics.checkNotNullParameter(list, "models");
                this.models = list;
            }

            public final List<LLMModel> getModels() {
                return this.models;
            }
        }

        /* JADX INFO: compiled from: CodexModelsApi.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/openai/CodexModelsApi$Result$AuthFailed;", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "status", "", "<init>", "(I)V", "getStatus", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        public static final /* data */ class AuthFailed implements Result {
            public static final int $stable = 0;
            private final int status;

            public static /* synthetic */ AuthFailed copy$default(AuthFailed authFailed, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = authFailed.status;
                }
                return authFailed.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            public final AuthFailed copy(int status) {
                return new AuthFailed(status);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuthFailed) && this.status == ((AuthFailed) other).status;
            }

            public int hashCode() {
                return Integer.hashCode(this.status);
            }

            public String toString() {
                return "AuthFailed(status=" + this.status + ")";
            }

            public AuthFailed(int status) {
                this.status = status;
            }

            public final int getStatus() {
                return this.status;
            }
        }

        /* JADX INFO: compiled from: CodexModelsApi.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/provider/openai/CodexModelsApi$Result$Failed;", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
        public static final /* data */ class Failed implements Result {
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

            public Failed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.CodexModelsApi$fetchModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: CodexModelsApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/openai/CodexModelsApi$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.CodexModelsApi$fetchModels$2", f = "CodexModelsApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ String $accountId;
        final /* synthetic */ String $clientVersion;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $netTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, boolean z, Context context, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$accountId = str;
            this.$accessToken = str2;
            this.$clientVersion = str3;
            this.$forceRefresh = z;
            this.$context = context;
            this.$netTag = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$accountId, this.$accessToken, this.$clientVersion, this.$forceRefresh, this.$context, this.$netTag, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            String strString;
            List it;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String key = CodexModelsApi.INSTANCE.cacheKey$app_githubDebug(this.$accountId, this.$accessToken, this.$clientVersion);
                    AppLogger appLogger = AppLogger.INSTANCE;
                    String str = this.$clientVersion;
                    String str2 = this.$accountId;
                    boolean z = false;
                    appLogger.info(CodexModelsApi.TAG, "discovery start: clientVersion=" + str + " hasAccountId=" + (!(str2 == null || StringsKt.isBlank(str2))) + " force=" + this.$forceRefresh);
                    if (!this.$forceRefresh && this.$context != null && (it = CodexModelsApi.cache.load(this.$context, key)) != null) {
                        Context context = this.$context;
                        AppLogger.INSTANCE.info(CodexModelsApi.TAG, "discovery cache hit (" + it.size() + " models): " + CollectionsKt.joinToString$default(it, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.openai.CodexModelsApi$fetchModels$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj2) {
                                return CodexModelsApi.AnonymousClass2.invokeSuspend$lambda$1$lambda$0((LLMModel) obj2);
                            }
                        }, 31, (Object) null));
                        CodexModelsApi.INSTANCE.recordUltrafast(context, it);
                        return new Result.Success(it);
                    }
                    Request.Builder builder = CodexModelsApi.INSTANCE.discoveryRequest$app_githubDebug(this.$accessToken, this.$accountId, this.$clientVersion);
                    try {
                        Response response = (Closeable) NetworkHttp.INSTANCE.client(this.$netTag, CodexModelsApi.client).newCall(builder.build()).execute();
                        try {
                            Response resp = response;
                            Integer numBoxInt = Boxing.boxInt(resp.code());
                            ResponseBody responseBodyBody = resp.body();
                            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                                strString = "";
                            }
                            Pair pair = TuplesKt.to(numBoxInt, strString);
                            CloseableKt.closeFinally(response, (Throwable) null);
                            int status = ((Number) pair.component1()).intValue();
                            String body = (String) pair.component2();
                            switch (status) {
                                case 401:
                                case 403:
                                    if (this.$context != null) {
                                        CodexModelsApi.cache.invalidate(this.$context, key);
                                    }
                                    AppLogger.INSTANCE.warning(CodexModelsApi.TAG, "discovery rejected credential: HTTP " + status);
                                    return new Result.AuthFailed(status);
                                case 402:
                                default:
                                    if (200 <= status && status < 300) {
                                        z = true;
                                    }
                                    if (!z) {
                                        AppLogger.INSTANCE.warning(CodexModelsApi.TAG, "discovery HTTP " + status + ": " + StringsKt.take(body, 200));
                                        return new Result.Failed("http " + status);
                                    }
                                    try {
                                        List<LLMModel> models$app_githubDebug = CodexModelsApi.INSTANCE.parseModels$app_githubDebug(body);
                                        if (models$app_githubDebug.isEmpty()) {
                                            AppLogger.INSTANCE.warning(CodexModelsApi.TAG, "discovery returned no visible models");
                                            return new Result.Failed("empty");
                                        }
                                        List<LLMModel> listEnrichPreservingFresh$app_githubDebug = CodexModelsApi.INSTANCE.enrichPreservingFresh$app_githubDebug(models$app_githubDebug);
                                        AppLogger.INSTANCE.info(CodexModelsApi.TAG, "discovery OK (" + listEnrichPreservingFresh$app_githubDebug.size() + " models): " + CollectionsKt.joinToString$default(listEnrichPreservingFresh$app_githubDebug, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.openai.CodexModelsApi$fetchModels$2$$ExternalSyntheticLambda1
                                            public final Object invoke(Object obj2) {
                                                return CodexModelsApi.AnonymousClass2.invokeSuspend$lambda$3((LLMModel) obj2);
                                            }
                                        }, 31, (Object) null));
                                        if (this.$context != null) {
                                            CodexModelsApi.cache.save(this.$context, key, listEnrichPreservingFresh$app_githubDebug);
                                        }
                                        CodexModelsApi.INSTANCE.recordUltrafast(this.$context, listEnrichPreservingFresh$app_githubDebug);
                                        return new Result.Success(listEnrichPreservingFresh$app_githubDebug);
                                    } catch (Exception e) {
                                        AppLogger.INSTANCE.warning(CodexModelsApi.TAG, "discovery parse error: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                        return new Result.Failed("parse: " + e.getClass().getSimpleName());
                                    }
                            }
                        } catch (Throwable e2) {
                            try {
                                throw e2;
                            } catch (Throwable th) {
                                CloseableKt.closeFinally(response, e2);
                                throw th;
                            }
                        }
                    } catch (Exception e3) {
                        AppLogger.INSTANCE.warning(CodexModelsApi.TAG, "discovery transport error: " + e3.getClass().getSimpleName() + ": " + e3.getMessage());
                        return new Result.Failed("network: " + e3.getClass().getSimpleName());
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$1$lambda$0(LLMModel m) {
            return m.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$3(LLMModel it) {
            return it.getId();
        }
    }

    public final Object fetchModels(String accessToken, String accountId, String clientVersion, Context context, boolean forceRefresh, String netTag, Continuation<? super Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(accountId, accessToken, clientVersion, forceRefresh, context, netTag, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordUltrafast(Context context, List<LLMModel> models) {
        List<LLMModel> $this$filter$iv = models;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            LLMModel m = (LLMModel) element$iv$iv;
            List serviceTiers = m.getServiceTiers();
            boolean z = false;
            if (serviceTiers != null && serviceTiers.contains("ultrafast")) {
                z = true;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            LLMModel it = (LLMModel) item$iv$iv;
            String lowerCase = it.getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv2.add(lowerCase);
        }
        List ids = (List) destination$iv$iv2;
        FastModePrefs.INSTANCE.recordCatalogUltrafast(context, ids);
        AppLogger.INSTANCE.info(TAG, "Codex discovery: catalogue declares ultrafast for " + ids.size() + " model(s)" + (ids.isEmpty() ? "" : ": " + CollectionsKt.joinToString$default(ids, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
    }

    public final Request.Builder discoveryRequest$app_githubDebug(String accessToken, String accountId, String clientVersion) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Request.Builder builder = new Request.Builder().url("https://chatgpt.com/backend-api/codex/models?client_version=" + clientVersion).get().header("Accept", "application/json").header("Authorization", "Bearer " + accessToken).header("Originator", "codex_cli_rs").header("User-Agent", "codex_cli_rs/" + clientVersion + " (Android; arm64)");
        if (accountId != null) {
            String it = !StringsKt.isBlank(accountId) ? accountId : null;
            if (it != null) {
                builder.header("Chatgpt-Account-Id", it);
            }
        }
        return builder;
    }

    public final void invalidate(Context context, String accountId, String accessToken, String clientVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        cache.invalidate(context, cacheKey$app_githubDebug(accountId, accessToken, clientVersion));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final String cacheKey$app_githubDebug(String accountId, String accessToken, String clientVersion) {
        String identity;
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        if (accountId == null) {
            identity = "tok:" + accessToken;
        } else {
            identity = !StringsKt.isBlank(accountId) ? accountId : null;
            if (identity == null) {
                identity = "tok:" + accessToken;
            }
        }
        return identity + "|" + clientVersion;
    }

    public final List<LLMModel> parseModels$app_githubDebug(String body) {
        LLMModel model;
        Intrinsics.checkNotNullParameter(body, "body");
        JSONObject root = new JSONObject(body);
        JSONArray array = root.optJSONArray("models");
        if (array == null && (array = root.optJSONArray("data")) == null) {
            return CollectionsKt.emptyList();
        }
        List ranked = new ArrayList();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            JSONObject obj = array.optJSONObject(i);
            if (obj != null && (model = parseEntry(obj)) != null) {
                ranked.add(TuplesKt.to(Integer.valueOf(obj.optInt("priority", Integer.MAX_VALUE)), model));
            }
        }
        Iterable $this$map$iv = CollectionsKt.sortedWith(ranked, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.openminis.app.provider.openai.CodexModelsApi$$ExternalSyntheticLambda1
            public final Object invoke(Object obj2) {
                return CodexModelsApi.parseModels$lambda$5((Pair) obj2);
            }
        }, new Function1() { // from class: com.openminis.app.provider.openai.CodexModelsApi$$ExternalSyntheticLambda2
            public final Object invoke(Object obj2) {
                return CodexModelsApi.parseModels$lambda$6((Pair) obj2);
            }
        }}));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add((LLMModel) it.getSecond());
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable parseModels$lambda$5(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable parseModels$lambda$6(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((LLMModel) it.getSecond()).getId();
    }

    private final LLMModel parseEntry(JSONObject obj) {
        String strOptString = obj.optString("slug");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = obj.optString("id");
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String id = StringsKt.trim(strOptString).toString();
        List<String> stringList = null;
        if (id.length() == 0) {
            return null;
        }
        String strOptString2 = obj.optString("visibility");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String visibility = StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(visibility, "toLowerCase(...)");
        if (HIDDEN_VISIBILITIES.contains(visibility)) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(obj.optInt("context_window", 0));
        int it = numValueOf.intValue();
        int it2 = it > 0 ? 1 : 0;
        Integer contextWindow = it2 != 0 ? numValueOf : null;
        Integer numValueOf2 = Integer.valueOf(obj.optInt("max_output_tokens", 0));
        int it3 = numValueOf2.intValue();
        int it4 = it3 > 0 ? 1 : 0;
        Integer maxOutput = it4 != 0 ? numValueOf2 : null;
        String strOptString3 = obj.optString("display_name");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String string = StringsKt.trim(strOptString3).toString();
        if (string.length() == 0) {
            string = id;
        }
        String str = string;
        Boolean reasoning = parseReasoning(obj);
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("input_modalities");
        if (jSONArrayOptJSONArray != null) {
            stringList = toStringList(jSONArrayOptJSONArray);
        }
        return new LLMModel(id, str, "OpenAI", contextWindow, maxOutput, (Boolean) null, reasoning, (String) null, parseEffortTiers(obj), (Boolean) null, LLMModelKt.normalizeModalities(stringList), (List) null, (String) null, parseServiceTiers$app_githubDebug(obj), 4768, (DefaultConstructorMarker) null);
    }

    public final List<String> parseServiceTiers$app_githubDebug(JSONObject obj) {
        Iterable stringList;
        String strOptString;
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (!obj.has("service_tiers") && !obj.has("additional_speed_tiers")) {
            return null;
        }
        LinkedHashSet out = new LinkedHashSet();
        JSONArray arr = obj.optJSONArray("service_tiers");
        if (arr != null) {
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                Object raw = arr.opt(i);
                if (raw instanceof JSONObject) {
                    strOptString = ((JSONObject) raw).optString("id");
                } else {
                    strOptString = raw instanceof String ? (String) raw : "";
                }
                Intrinsics.checkNotNull(strOptString);
                String id = StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
                if (id.length() > 0) {
                    out.add(id);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("additional_speed_tiers");
        if (jSONArrayOptJSONArray != null && (stringList = toStringList(jSONArrayOptJSONArray)) != null) {
            Iterable $this$forEach$iv = stringList;
            for (Object element$iv : $this$forEach$iv) {
                String t = (String) element$iv;
                String id2 = StringsKt.trim(t).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(id2, "toLowerCase(...)");
                if (id2.length() > 0) {
                    out.add(id2);
                }
            }
        }
        return CollectionsKt.toList(out);
    }

    private final Boolean parseReasoning(JSONObject obj) {
        Object lowerCase;
        String strOptString = obj.optString("default_reasoning_level");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase2 = StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if ((lowerCase2.length() > 0) && !Intrinsics.areEqual(lowerCase2, "none")) {
            return true;
        }
        JSONArray levels = obj.optJSONArray("supported_reasoning_levels");
        boolean sawLevels = false;
        if (levels != null) {
            int length = levels.length();
            for (int i = 0; i < length; i++) {
                Object raw = levels.opt(i);
                if (raw instanceof JSONObject) {
                    String strOptString2 = ((JSONObject) raw).optString("effort");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    lowerCase = StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else if (raw instanceof String) {
                    lowerCase = StringsKt.trim((String) raw).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = "";
                }
                Object raw2 = lowerCase;
                if (!(((CharSequence) raw2).length() == 0)) {
                    sawLevels = true;
                    if (!Intrinsics.areEqual(raw2, "none")) {
                        return true;
                    }
                }
            }
        }
        return (Intrinsics.areEqual(lowerCase2, "none") || sawLevels) ? false : null;
    }

    private final List<String> parseEffortTiers(JSONObject obj) {
        String lowerCase;
        JSONArray levels = obj.optJSONArray("supported_reasoning_levels");
        if (levels == null) {
            return null;
        }
        LinkedHashSet out = new LinkedHashSet();
        int length = levels.length();
        for (int i = 0; i < length; i++) {
            Object raw = levels.opt(i);
            if (raw instanceof JSONObject) {
                String strOptString = ((JSONObject) raw).optString("effort");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                lowerCase = StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else if (raw instanceof String) {
                lowerCase = StringsKt.trim((String) raw).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = "";
            }
            String effort = lowerCase;
            if ((effort.length() > 0) && !Intrinsics.areEqual(effort, "none")) {
                out.add(effort);
            }
        }
        List<String> list = CollectionsKt.toList(out);
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    public final List<LLMModel> enrichPreservingFresh$app_githubDebug(List<LLMModel> fresh) {
        Intrinsics.checkNotNullParameter(fresh, "fresh");
        return restoreAuthoritative$app_githubDebug(fresh, ModelsDevApi.INSTANCE.enrichModels(fresh));
    }

    public final List<LLMModel> restoreAuthoritative$app_githubDebug(List<LLMModel> fresh, List<LLMModel> enriched) {
        Intrinsics.checkNotNullParameter(fresh, "fresh");
        Intrinsics.checkNotNullParameter(enriched, "enriched");
        List<LLMModel> $this$zip$iv = fresh;
        Iterator first$iv = $this$zip$iv.iterator();
        Iterator second$iv = enriched.iterator();
        ArrayList list$iv = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault($this$zip$iv, 10), CollectionsKt.collectionSizeOrDefault(enriched, 10)));
        while (first$iv.hasNext() && second$iv.hasNext()) {
            Object next = first$iv.next();
            LLMModel filled = (LLMModel) second$iv.next();
            LLMModel authoritative = (LLMModel) next;
            Integer numMaxCapacity = INSTANCE.maxCapacity(authoritative.getContextWindow(), filled.getContextWindow());
            Integer numMaxCapacity2 = INSTANCE.maxCapacity(authoritative.getMaxOutputTokens(), filled.getMaxOutputTokens());
            Boolean supportsReasoning = authoritative.getSupportsReasoning();
            if (supportsReasoning == null) {
                supportsReasoning = filled.getSupportsReasoning();
            }
            Boolean bool = supportsReasoning;
            List inputModalities = authoritative.getInputModalities();
            if (inputModalities == null) {
                inputModalities = filled.getInputModalities();
            }
            List list = inputModalities;
            List reasoningEffortValues = authoritative.getReasoningEffortValues();
            List reasoningEffortValues2 = reasoningEffortValues == null ? filled.getReasoningEffortValues() : reasoningEffortValues;
            List serviceTiers = authoritative.getServiceTiers();
            if (serviceTiers == null) {
                serviceTiers = filled.getServiceTiers();
            }
            list$iv.add(LLMModel.copy$default(filled, (String) null, INSTANCE.preferredName(authoritative.getId(), authoritative.getDisplayName()), (String) null, numMaxCapacity, numMaxCapacity2, (Boolean) null, bool, (String) null, reasoningEffortValues2, (Boolean) null, list, (List) null, (String) null, serviceTiers, 6821, (Object) null));
        }
        return list$iv;
    }

    private final Integer maxCapacity(Integer fromRoute, Integer fromCatalog) {
        if (fromRoute == null) {
            return fromCatalog;
        }
        return fromCatalog == null ? fromRoute : Integer.valueOf(Math.max(fromRoute.intValue(), fromCatalog.intValue()));
    }

    private final String preferredName(String id, String fromRoute) {
        String builtIn = getBuiltInNames().get(id);
        if (builtIn != null && Intrinsics.areEqual(cosmeticKey(fromRoute), cosmeticKey(builtIn))) {
            return builtIn;
        }
        return fromRoute;
    }

    private final Map<String, String> getBuiltInNames() {
        return (Map) builtInNames.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map builtInNames_delegate$lambda$17() {
        Iterable $this$associate$iv = OpenAIModelsApi.INSTANCE.fetchModelsOAuth();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            LLMModel it = (LLMModel) element$iv$iv;
            Pair pair = TuplesKt.to(it.getId(), it.getDisplayName());
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        return destination$iv$iv;
    }

    private final String cosmeticKey(String s) throws IOException {
        CharSequence $this$filter$iv = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue($this$filter$iv, "toLowerCase(...)");
        CharSequence $this$filterTo$iv$iv = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isLetterOrDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        return ((StringBuilder) destination$iv$iv).toString();
    }

    private final List<String> toStringList(JSONArray $this$toStringList) {
        ArrayList out = new ArrayList($this$toStringList.length());
        int length = $this$toStringList.length();
        for (int i = 0; i < length; i++) {
            String strOptString = $this$toStringList.optString(i, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String s = StringsKt.trim(strOptString).toString();
            if (s.length() > 0) {
                out.add(s);
            }
        }
        return out;
    }
}
