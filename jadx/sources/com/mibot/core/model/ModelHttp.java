package com.mibot.core.model;

import java.util.Collection;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: ModelHttp.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes16.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0015\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0019J(\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/model/ModelHttp;", "", "<init>", "()V", "send", "Lcom/mibot/core/model/ModelHttp$Reply;", "http", "Lokhttp3/OkHttpClient;", "request", "Lokhttp3/Request;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAiError", "Lcom/mibot/core/model/ModelError;", "status", "", "retryAfter", "", "body", "model", "contextTooLong", "", "reasoningEffortRejected", "Lcom/mibot/core/model/ModelError$ReasoningEffortRejected;", "saysContextTooLong", "text", "saysContextTooLong$core", "CONTEXT_TOO_LONG", "Lkotlin/text/Regex;", "json", "Lkotlinx/serialization/json/Json;", "geminiError", "Reply", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelHttp {
    public static final ModelHttp INSTANCE = new ModelHttp();
    private static final Regex CONTEXT_TOO_LONG = new Regex("(?:exceed|longer than|larger than|greater than|max)[^.\\n]{0,40}?(?:context[ _](?:length|size|limit|window)|model[ _]length)|context_length|maximum context|context length of only", RegexOption.IGNORE_CASE);
    private static final Json json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.mibot.core.model.ModelHttp$$ExternalSyntheticLambda0
        public final Object invoke(Object obj) {
            return ModelHttp.json$lambda$3((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: com.mibot.core.model.ModelHttp$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ModelHttp", f = "ModelHttp.kt", i = {}, l = {22}, m = "send", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelHttp.this.send(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: compiled from: ModelHttp.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/model/ModelHttp$Reply;", "", "status", "", "retryAfter", "", "body", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getStatus", "()I", "getRetryAfter", "()Ljava/lang/String;", "getBody", "ok", "", "getOk", "()Z", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Reply {
        private final String body;
        private final String retryAfter;
        private final int status;

        public Reply(int status, String retryAfter, String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.status = status;
            this.retryAfter = retryAfter;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getRetryAfter() {
            return this.retryAfter;
        }

        public final int getStatus() {
            return this.status;
        }

        public final boolean getOk() {
            int i = this.status;
            return 200 <= i && i < 300;
        }
    }

    private ModelHttp() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object send(OkHttpClient http, Request request, Continuation<? super Reply> continuation) throws ModelError.Proxy {
        AnonymousClass1 anonymousClass1;
        Object objExecute;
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
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                anonymousClass1.label = 1;
                objExecute = httpSupport.execute(http, request, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse it = (RawResponse) objExecute;
        return new Reply(it.getStatus(), it.getRetryAfter(), it.getBody());
    }

    public final ModelError openAiError(int status, String retryAfter, String body, String model) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(model, "model");
        ModelError modelErrorOf = ModelAccessErrors.INSTANCE.of(status, body, model);
        if (modelErrorOf != null) {
            return modelErrorOf;
        }
        ModelError.ReasoningEffortRejected reasoningEffortRejected = reasoningEffortRejected(status, body);
        if (reasoningEffortRejected != null) {
            return reasoningEffortRejected;
        }
        if (status == 401) {
            return new ModelError.Auth();
        }
        if (status != 402) {
            boolean z = false;
            if (!StringsKt.contains$default(body, "insufficient_quota", false, 2, (Object) null)) {
                if (status == 429) {
                    return new ModelError.RateLimited(HttpSupport.INSTANCE.retryAfterMs(retryAfter));
                }
                if (contextTooLong(status, body)) {
                    return new ModelError.ContextTooLong();
                }
                if (status == 404) {
                    return new ModelError.ModelNotFound(model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
                }
                if (500 <= status && status < 600) {
                    z = true;
                }
                if (z) {
                    return new ModelError.Server(status);
                }
                if (status == 403) {
                    return new ModelError.Auth();
                }
                return new ModelError.BadResponse("HTTP " + status + " " + StringsKt.take(body, 200), null, 2, null);
            }
        }
        return new ModelError.QuotaExceeded();
    }

    public final boolean contextTooLong(int status, String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return status == 400 && saysContextTooLong$core(body);
    }

    public final ModelError.ReasoningEffortRejected reasoningEffortRejected(int status, String body) {
        Object obj;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(body, "body");
        if (status != 400) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            ModelHttp modelHttp = this;
            JsonObject toJsonElement = json.parseToJsonElement(body);
            obj = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject root = (JsonObject) obj;
        JsonElement jsonElement = root != null ? (JsonElement) root.get("error") : null;
        JsonObject error = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        JsonElement jsonElement2 = error != null ? (JsonElement) error.get("param") : null;
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            JsonElement jsonElement3 = root != null ? (JsonElement) root.get("param") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        }
        String param = contentOrNull;
        String lower = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        boolean z = false;
        boolean namesParameter = CollectionsKt.contains(SetsKt.setOf(new String[]{"reasoning.effort", "reasoning_effort"}), param) || (param == null && (StringsKt.contains$default(lower, "reasoning.effort", false, 2, (Object) null) || StringsKt.contains$default(lower, "reasoning_effort", false, 2, (Object) null)));
        Iterable $this$any$iv = CollectionsKt.listOf(new String[]{"invalid", "unsupported", "not supported", "unknown"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                JsonObject root2 = root;
                if (StringsKt.contains$default(lower, it, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
                root = root2;
            }
        }
        boolean rejected = z;
        if (namesParameter && rejected) {
            return new ModelError.ReasoningEffortRejected(ModelAccessErrors.INSTANCE.detail$core(body));
        }
        return null;
    }

    public final boolean saysContextTooLong$core(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return CONTEXT_TOO_LONG.containsMatchIn(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$3(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final ModelError geminiError(int status, String retryAfter, String body, String model) {
        JsonObject err;
        String msg;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            Object obj = JsonElementKt.getJsonObject(json.parseToJsonElement(body)).get("error");
            err = obj instanceof JsonObject ? (JsonObject) obj : null;
        } catch (Exception e) {
            err = null;
        }
        JsonElement jsonElement = err != null ? (JsonElement) err.get("status") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String st = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (st == null) {
            st = "";
        }
        JsonElement jsonElement2 = err != null ? (JsonElement) err.get("message") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive2 == null || (msg = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
            msg = body;
        }
        String lower = msg.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        ModelError it = ModelAccessErrors.INSTANCE.of(status, body, model);
        if (it != null) {
            return it;
        }
        if (status == 401 || status == 403) {
            return new ModelError.Auth();
        }
        if (status == 429 || Intrinsics.areEqual(st, "RESOURCE_EXHAUSTED")) {
            return new ModelError.RateLimited(HttpSupport.INSTANCE.retryAfterMs(retryAfter));
        }
        if (status == 404) {
            return new ModelError.ModelNotFound(model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
        }
        if (status != 413) {
            boolean z = false;
            if (status != 400 || !StringsKt.contains$default(lower, "token", false, 2, (Object) null) || (!StringsKt.contains$default(lower, "exceed", false, 2, (Object) null) && !StringsKt.contains$default(lower, "too long", false, 2, (Object) null) && !StringsKt.contains$default(lower, "maximum", false, 2, (Object) null))) {
                if (500 <= status && status < 600) {
                    z = true;
                }
                return z ? new ModelError.Server(status) : new ModelError.BadResponse("HTTP " + status + " " + StringsKt.take(body, 200), null, 2, null);
            }
        }
        return new ModelError.ContextTooLong();
    }
}
