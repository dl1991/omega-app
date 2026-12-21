package com.openminis.app.mibot.mail;

import com.openminis.app.mibot.vault.VaultSites;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailProviders.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J(\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0002J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/mibot/mail/MailHttp;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "sub", "", "s", "vars", "", "jsonEscape", "", "subJson", "o", "call", "Lcom/openminis/app/mibot/mail/MailHttp$Resp;", "spec", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pick", "root", "path", "pickArray", "Lorg/json/JSONArray;", "Resp", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailHttp {
    public static final MailHttp INSTANCE = new MailHttp();

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private static final Lazy client = LazyKt.lazy(new Function0() { // from class: com.openminis.app.mibot.mail.MailHttp$$ExternalSyntheticLambda0
        public final Object invoke() {
            return MailHttp.client_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MailProviders.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/openminis/app/mibot/mail/MailHttp$Resp;", "", "code", "", "body", "", "ms", "", "error", "<init>", "(ILjava/lang/String;JLjava/lang/String;)V", "getCode", "()I", "getBody", "()Ljava/lang/String;", "getMs", "()J", "getError", "ok", "", "getOk", "()Z", "json", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Resp {
        public static final int $stable = 0;
        private final String body;
        private final int code;
        private final String error;
        private final long ms;

        public static /* synthetic */ Resp copy$default(Resp resp, int i, String str, long j, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = resp.code;
            }
            if ((i2 & 2) != 0) {
                str = resp.body;
            }
            String str3 = str;
            if ((i2 & 4) != 0) {
                j = resp.ms;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                str2 = resp.error;
            }
            return resp.copy(i, str3, j2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMs() {
            return this.ms;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Resp copy(int code, String body, long ms, String error) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Resp(code, body, ms, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resp)) {
                return false;
            }
            Resp resp = (Resp) other;
            return this.code == resp.code && Intrinsics.areEqual(this.body, resp.body) && this.ms == resp.ms && Intrinsics.areEqual(this.error, resp.error);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.code) * 31) + this.body.hashCode()) * 31) + Long.hashCode(this.ms)) * 31) + (this.error == null ? 0 : this.error.hashCode());
        }

        public String toString() {
            return "Resp(code=" + this.code + ", body=" + this.body + ", ms=" + this.ms + ", error=" + this.error + ")";
        }

        public Resp(int code, String body, long ms, String error) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.code = code;
            this.body = body;
            this.ms = ms;
            this.error = error;
        }

        public /* synthetic */ Resp(int i, String str, long j, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, j, (i2 & 8) != 0 ? null : str2);
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getError() {
            return this.error;
        }

        public final long getMs() {
            return this.ms;
        }

        public final boolean getOk() {
            int i = this.code;
            return 200 <= i && i < 300;
        }

        public final Object json() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                Resp $this$json_u24lambda_u240 = this;
                String s = StringsKt.trim($this$json_u24lambda_u240.body).toString();
                obj = Result.constructor-impl(StringsKt.startsWith$default(s, "[", false, 2, (Object) null) ? new JSONArray(s) : new JSONObject(s));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        }
    }

    private MailHttp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return (OkHttpClient) client.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(12L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).callTimeout(40L, TimeUnit.SECONDS).build();
    }

    public static /* synthetic */ String sub$default(MailHttp mailHttp, String str, Map map, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return mailHttp.sub(str, map, z);
    }

    public final String sub(String s, final Map<String, String> vars, final boolean jsonEscape) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(vars, "vars");
        return new Regex("\\{\\{([A-Za-z0-9_]+)\\}\\}").replace(s, new Function1() { // from class: com.openminis.app.mibot.mail.MailHttp$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MailHttp.sub$lambda$2(vars, jsonEscape, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sub$lambda$2(Map $vars, boolean $jsonEscape, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String v = (String) $vars.get(m.getGroupValues().get(1));
        if (v == null) {
            v = "";
        }
        if (!$jsonEscape) {
            return v;
        }
        String it = JSONObject.quote(v);
        Intrinsics.checkNotNull(it);
        String strSubstring = it.substring(1, it.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object subJson(Object o, Map<String, String> vars) throws JSONException {
        if (o instanceof JSONObject) {
            JSONObject r = new JSONObject();
            Iterator<String> itKeys = ((JSONObject) o).keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                Object element$iv = itKeys.next();
                String k = (String) element$iv;
                r.put(k, INSTANCE.subJson(((JSONObject) o).get(k), vars));
            }
            return r;
        }
        if (!(o instanceof JSONArray)) {
            return o instanceof String ? sub$default(this, (String) o, vars, false, 4, null) : o;
        }
        JSONArray r2 = new JSONArray();
        int length = ((JSONArray) o).length();
        for (int i = 0; i < length; i++) {
            r2.put(INSTANCE.subJson(((JSONArray) o).get(i), vars));
        }
        return r2;
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.mail.MailHttp$call$2, reason: invalid class name */
    /* JADX INFO: compiled from: MailProviders.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/mail/MailHttp$Resp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.mail.MailHttp$call$2", f = "MailProviders.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Resp>, Object> {
        final /* synthetic */ JSONObject $spec;
        final /* synthetic */ Map<String, String> $vars;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JSONObject jSONObject, Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$spec = jSONObject;
            this.$vars = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$spec, this.$vars, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Resp> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x013e  */
        public final Object invokeSuspend(Object obj) {
            Resp resp;
            String bodyJson;
            String str = "&";
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    long t0 = System.nanoTime();
                    try {
                        Ref.ObjectRef url = new Ref.ObjectRef();
                        MailHttp mailHttp = MailHttp.INSTANCE;
                        String string = this.$spec.getString("url");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        url.element = MailHttp.sub$default(mailHttp, string, this.$vars, false, 4, null);
                        final JSONObject q = this.$spec.optJSONObject("query");
                        if (q != null) {
                            final Map<String, String> map = this.$vars;
                            Iterator<String> itKeys = q.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            String qs = SequencesKt.joinToString$default(SequencesKt.asSequence(itKeys), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.mibot.mail.MailHttp$call$2$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj2) {
                                    return MailHttp.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(q, map, (String) obj2);
                                }
                            }, 30, (Object) null);
                            Object obj2 = url.element;
                            if (!StringsKt.contains$default((CharSequence) url.element, '?', false, 2, (Object) null)) {
                                str = "?";
                            }
                            url.element = obj2 + str + qs;
                        }
                        Request.Builder rb = new Request.Builder().url((String) url.element).header("Accept", "application/json, text/plain, */*").header("User-Agent", "OmegaBot-Mail/1.0");
                        JSONObject h = this.$spec.optJSONObject("headers");
                        if (h != null) {
                            Map<String, String> map2 = this.$vars;
                            Iterator<String> itKeys2 = h.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                            while (itKeys2.hasNext()) {
                                Object element$iv = itKeys2.next();
                                String k = (String) element$iv;
                                Intrinsics.checkNotNull(k);
                                MailHttp mailHttp2 = MailHttp.INSTANCE;
                                String strOptString = h.optString(k);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                rb.header(k, MailHttp.sub$default(mailHttp2, strOptString, map2, false, 4, null));
                            }
                        }
                        String strOptString2 = this.$spec.optString("method", "GET");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String method = strOptString2.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(method, "toUpperCase(...)");
                        Object it = this.$spec.opt("json");
                        if (it != null) {
                            Object objSubJson = MailHttp.INSTANCE.subJson(it, this.$vars);
                            if (objSubJson != null) {
                                bodyJson = objSubJson.toString();
                            } else {
                                bodyJson = null;
                            }
                        } else {
                            bodyJson = null;
                        }
                        RequestBody body = bodyJson != null ? RequestBody.Companion.create(bodyJson, MediaType.Companion.get("application/json")) : null;
                        if (Intrinsics.areEqual(method, "GET")) {
                            rb.get();
                        } else if (!Intrinsics.areEqual(method, "DELETE")) {
                            if (body == null) {
                                body = RequestBody.Companion.create("{}", MediaType.Companion.get("application/json"));
                            }
                            rb.method(method, body);
                        } else if (body != null) {
                            rb.delete(body);
                        } else {
                            Request.Builder.delete$default(rb, (RequestBody) null, 1, (Object) null);
                        }
                        Response response = (Closeable) MailHttp.INSTANCE.getClient().newCall(rb.build()).execute();
                        try {
                            Response r = response;
                            int iCode = r.code();
                            ResponseBody responseBodyBody = r.body();
                            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                            if (strString == null) {
                                strString = "";
                            }
                            resp = new Resp(iCode, StringsKt.take(strString, 400000), (System.nanoTime() - t0) / ((long) 1000000), null, 8, null);
                            CloseableKt.closeFinally(response, (Throwable) null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(response, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        long jNanoTime = (System.nanoTime() - t0) / ((long) 1000000);
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        resp = new Resp(-1, "", jNanoTime, message);
                    }
                    return resp;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$1$lambda$0(JSONObject $q, Map $vars, String k) throws UnsupportedEncodingException {
            MailHttp mailHttp = MailHttp.INSTANCE;
            String strOptString = $q.optString(k);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return k + "=" + URLEncoder.encode(MailHttp.sub$default(mailHttp, strOptString, $vars, false, 4, null), "UTF-8");
        }
    }

    public final Object call(JSONObject spec, Map<String, String> map, Continuation<? super Resp> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(spec, map, null), continuation);
    }

    public final String pick(Object root, String path) {
        String it;
        String str = path;
        boolean z = false;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (Intrinsics.areEqual(path, "$")) {
            if (root != null) {
                return root.toString();
            }
            return null;
        }
        Object objPath = VaultSites.INSTANCE.path(root, path);
        if (objPath == null || (it = objPath.toString()) == null) {
            return null;
        }
        if ((it.length() > 0) && !Intrinsics.areEqual(it, "null")) {
            z = true;
        }
        if (z) {
            return it;
        }
        return null;
    }

    public final JSONArray pickArray(Object root, String path) {
        String str = path;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (Intrinsics.areEqual(path, "$")) {
            if (root instanceof JSONArray) {
                return (JSONArray) root;
            }
            return null;
        }
        Object objPath = VaultSites.INSTANCE.path(root, path);
        if (objPath instanceof JSONArray) {
            return (JSONArray) objPath;
        }
        return null;
    }
}
