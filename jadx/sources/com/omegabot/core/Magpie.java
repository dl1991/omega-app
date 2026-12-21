package com.omegabot.core;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Magpie.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J \u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/omegabot/core/Magpie;", "", "<init>", "()V", "DEFAULT_URL", "", "LABEL", "isMagpie", "", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "root", ImagesContract.URL, "hello", "Lcom/omegabot/core/Magpie$Hello;", "key", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "models", "", "existing", "ctx", "Landroid/content/Context;", "save", "Lkotlin/Result;", "save-BWLJW6A", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savedUrl", "Hello", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Magpie {
    public static final int $stable = 0;
    public static final String DEFAULT_URL = "http://127.0.0.1:3425/v1";
    public static final Magpie INSTANCE = new Magpie();
    public static final String LABEL = "magpie";

    private Magpie() {
    }

    /* JADX INFO: compiled from: Magpie.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/omegabot/core/Magpie$Hello;", "", "ok", "", "version", "", "raw", "error", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOk", "()Z", "getVersion", "()Ljava/lang/String;", "getRaw", "getError", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hello {
        public static final int $stable = 0;
        private final String error;
        private final boolean ok;
        private final String raw;
        private final String version;

        public static /* synthetic */ Hello copy$default(Hello hello, boolean z, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = hello.ok;
            }
            if ((i & 2) != 0) {
                str = hello.version;
            }
            if ((i & 4) != 0) {
                str2 = hello.raw;
            }
            if ((i & 8) != 0) {
                str3 = hello.error;
            }
            return hello.copy(z, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRaw() {
            return this.raw;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Hello copy(boolean ok, String version, String raw, String error) {
            return new Hello(ok, version, raw, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hello)) {
                return false;
            }
            Hello hello = (Hello) other;
            return this.ok == hello.ok && Intrinsics.areEqual(this.version, hello.version) && Intrinsics.areEqual(this.raw, hello.raw) && Intrinsics.areEqual(this.error, hello.error);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.ok) * 31) + (this.version == null ? 0 : this.version.hashCode())) * 31) + (this.raw == null ? 0 : this.raw.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
        }

        public String toString() {
            return "Hello(ok=" + this.ok + ", version=" + this.version + ", raw=" + this.raw + ", error=" + this.error + ")";
        }

        public Hello(boolean ok, String version, String raw, String error) {
            this.ok = ok;
            this.version = version;
            this.raw = raw;
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getRaw() {
            return this.raw;
        }

        public final String getVersion() {
            return this.version;
        }
    }

    public final boolean isMagpie(ProviderInstance inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        return StringsKt.equals(inst.getLabel(), LABEL, true) || StringsKt.startsWith(inst.getLabel(), LABEL, true);
    }

    public final String root(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.trimEnd(StringsKt.removeSuffix(StringsKt.trimEnd(StringsKt.trim((CharSequence) url).toString(), IOUtils.DIR_SEPARATOR_UNIX), (CharSequence) "/v1"), IOUtils.DIR_SEPARATOR_UNIX);
    }

    /* JADX INFO: renamed from: com.omegabot.core.Magpie$hello$2, reason: invalid class name */
    /* JADX INFO: compiled from: Magpie.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/omegabot/core/Magpie$Hello;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.Magpie$hello$2", f = "Magpie.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Hello>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$key = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.$key, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Hello> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[Catch: all -> 0x0128, TRY_LEAVE, TryCatch #1 {all -> 0x0128, blocks: (B:17:0x0082, B:19:0x008c, B:28:0x00af, B:31:0x00b6, B:34:0x00c2, B:36:0x00ca, B:41:0x00d7, B:47:0x00ec, B:48:0x00f8, B:27:0x00a5, B:24:0x0097), top: B:69:0x0082, outer: #3, inners: #0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            Hello hello;
            String strOptString;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String str = this.$url;
                    String str2 = this.$key;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Request.Builder $this$invokeSuspend_u24lambda_u244_u24lambda_u240 = new Request.Builder().url(Magpie.INSTANCE.root(str) + "/api/hello");
                        String str3 = str2;
                        if (!(str3 == null || StringsKt.isBlank(str3))) {
                            $this$invokeSuspend_u24lambda_u244_u24lambda_u240.header(HttpHeaders.AUTHORIZATION, "Bearer " + str2);
                        }
                        Request req = $this$invokeSuspend_u24lambda_u244_u24lambda_u240.build();
                        Response responseExecute = OmegaLlm.INSTANCE.getHttp().newCall(req).execute();
                        try {
                            Response r = responseExecute;
                            ResponseBody responseBodyBody = r.body();
                            String body = responseBodyBody != null ? responseBodyBody.string() : null;
                            if (body == null) {
                                body = "";
                            }
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(new JSONObject(body));
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = null;
                            }
                            JSONObject j = (JSONObject) objM13175constructorimpl2;
                            if (!r.isSuccessful()) {
                                hello = new Hello(false, null, StringsKt.take(body, 300), "HTTP " + r.code() + "：不是 magpie 网关");
                            } else if ((j == null || (strOptString = j.optString(HintConstants.AUTOFILL_HINT_NAME)) == null || !StringsKt.equals(strOptString, Magpie.LABEL, true)) ? false : true) {
                                String strOptString2 = j.optString("version");
                                if (strOptString2.length() == 0) {
                                    strOptString2 = null;
                                }
                                hello = new Hello(true, strOptString2, StringsKt.take(body, 300), null);
                            } else {
                                hello = new Hello(false, null, StringsKt.take(body, 300), "HTTP " + r.code() + "：不是 magpie 网关");
                            }
                            CloseableKt.closeFinally(responseExecute, null);
                            objM13175constructorimpl = Result.m13175constructorimpl(hello);
                            break;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(responseExecute, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it == null) {
                        return objM13175constructorimpl;
                    }
                    String message = it.getMessage();
                    if (message == null) {
                        message = it.getClass().getSimpleName();
                    }
                    return new Hello(false, null, null, message);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object hello(String url, String key, Continuation<? super Hello> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(url, key, null), continuation);
    }

    /* JADX INFO: renamed from: com.omegabot.core.Magpie$models$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Magpie.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.Magpie$models$2", f = "Magpie.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13522(String str, String str2, Continuation<? super C13522> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$key = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13522 c13522 = new C13522(this.$url, this.$key, continuation);
            c13522.L$0 = obj;
            return c13522;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((C13522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            List listEmptyList;
            String s;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String str = this.$url;
                    String str2 = this.$key;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Request.Builder $this$invokeSuspend_u24lambda_u244_u24lambda_u240 = new Request.Builder().url(Magpie.INSTANCE.root(str) + "/v1/models");
                        String str3 = str2;
                        if (!(str3 == null || StringsKt.isBlank(str3))) {
                            $this$invokeSuspend_u24lambda_u244_u24lambda_u240.header(HttpHeaders.AUTHORIZATION, "Bearer " + str2);
                        }
                        Request req = $this$invokeSuspend_u24lambda_u244_u24lambda_u240.build();
                        Response responseExecute = OmegaLlm.INSTANCE.getHttp().newCall(req).execute();
                        try {
                            Response r = responseExecute;
                            ResponseBody responseBodyBody = r.body();
                            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                            if (strString == null) {
                                strString = "";
                            }
                            JSONObject j = new JSONObject(strString);
                            JSONArray arr = j.optJSONArray("data");
                            if (arr == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                Iterable $this$forEach$iv$iv$iv = RangesKt.until(0, arr.length());
                                Collection destination$iv$iv = new ArrayList();
                                Iterator<Integer> it = $this$forEach$iv$iv$iv.iterator();
                                while (it.hasNext()) {
                                    int it2 = ((IntIterator) it).nextInt();
                                    JSONObject jSONObjectOptJSONObject = arr.optJSONObject(it2);
                                    if (jSONObjectOptJSONObject == null || (s = jSONObjectOptJSONObject.optString("id")) == null) {
                                        s = null;
                                    } else {
                                        if (!(s.length() > 0)) {
                                            s = null;
                                        }
                                    }
                                    if (s != null) {
                                        destination$iv$iv.add(s);
                                    }
                                }
                                listEmptyList = (List) destination$iv$iv;
                            }
                            CloseableKt.closeFinally(responseExecute, null);
                            objM13175constructorimpl = Result.m13175constructorimpl(listEmptyList);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(responseExecute, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    return Result.m13181isFailureimpl(objM13175constructorimpl) ? CollectionsKt.emptyList() : objM13175constructorimpl;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object models(String url, String key, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C13522(url, key, null), continuation);
    }

    public final ProviderInstance existing(Context ctx) {
        ProviderRepository providerRepositoryOrNull;
        StateFlow<ProviderConfig> config;
        ProviderConfig value;
        Iterable instances;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context applicationContext = ctx.getApplicationContext();
        Object obj = null;
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        if (minisApp == null || (providerRepositoryOrNull = minisApp.getProviderRepositoryOrNull()) == null || (config = providerRepositoryOrNull.getConfig()) == null || (value = config.getValue()) == null || (instances = value.getInstances()) == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = instances;
        for (Object element$iv : $this$firstOrNull$iv) {
            ProviderInstance it = (ProviderInstance) element$iv;
            if (INSTANCE.isMagpie(it)) {
                obj = element$iv;
                break;
            }
        }
        return (ProviderInstance) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: save-BWLJW6A, reason: not valid java name */
    public final Object m9028saveBWLJW6A(Context ctx, String url, String key, Continuation<? super Result<ProviderInstance>> continuation) {
        Magpie$save$1 magpie$save$1;
        Object objWithContext;
        if (continuation instanceof Magpie$save$1) {
            magpie$save$1 = (Magpie$save$1) continuation;
            if ((magpie$save$1.label & Integer.MIN_VALUE) != 0) {
                magpie$save$1.label -= Integer.MIN_VALUE;
            } else {
                magpie$save$1 = new Magpie$save$1(this, continuation);
            }
        } else {
            magpie$save$1 = new Magpie$save$1(this, continuation);
        }
        Object $result = magpie$save$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (magpie$save$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                Magpie$save$2 magpie$save$2 = new Magpie$save$2(ctx, url, key, null);
                magpie$save$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, magpie$save$2, magpie$save$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).getValue();
    }

    public final String savedUrl(Context ctx) {
        String it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String str = null;
        String string = OmegaControl.INSTANCE.p(ctx).getString("magpie_url", null);
        if (string != null) {
            return string;
        }
        ProviderInstance providerInstanceExisting = existing(ctx);
        if (providerInstanceExisting != null && (it = providerInstanceExisting.getCustomBaseURL()) != null) {
            str = it + "/v1";
        }
        return str == null ? DEFAULT_URL : str;
    }
}
