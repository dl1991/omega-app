package com.openminis.app.debug;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.view.PointerIconCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LLMRequestLog.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0015J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bJ\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u001a2\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u000fJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0017\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/debug/LLMRequestLog;", "", "<init>", "()V", "MAX_ENTRIES", "", "MAX_BODY_CHARS", "entries", "", "Lcom/openminis/app/debug/LLMRequestLog$Entry;", "lastFullBody", "", "lastFullTimestamp", "", "add", "", "entry", "SECRET_HEADERS", "", "SECRET_QUERY_PARAMS", "redactHeaders", "", "headers", "redactUrl", ImagesContract.URL, "getAll", "", "getLast", "n", "clear", "lastFullJSON", "Lorg/json/JSONObject;", "toJSON", "last", "(Ljava/lang/Integer;)Lorg/json/JSONObject;", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LLMRequestLog {
    private static final int MAX_BODY_CHARS = 65536;
    private static final int MAX_ENTRIES = 20;
    private static String lastFullBody;
    private static long lastFullTimestamp;
    public static final LLMRequestLog INSTANCE = new LLMRequestLog();
    private static final List<Entry> entries = new ArrayList();
    private static final Set<String> SECRET_HEADERS = SetsKt.setOf((Object[]) new String[]{"authorization", "proxy-authorization", "x-api-key", "api-key", "x-goog-api-key", "cookie", "set-cookie"});
    private static final Set<String> SECRET_QUERY_PARAMS = SetsKt.setOf((Object[]) new String[]{"key", "api_key", "apikey", "access_token", HelperHandoff.KEY_TOKEN});
    public static final int $stable = 8;

    private LLMRequestLog() {
    }

    /* JADX INFO: compiled from: LLMRequestLog.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J{\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\rHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/openminis/app/debug/LLMRequestLog$Entry;", "", "provider", "", "timestamp", "", "requestURL", "requestMethod", "requestHeaders", "", "requestBody", "durationMs", "responseStatusCode", "", "responseBody", "usage", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;JILjava/lang/String;Lorg/json/JSONObject;)V", "getProvider", "()Ljava/lang/String;", "getTimestamp", "()J", "getRequestURL", "getRequestMethod", "getRequestHeaders", "()Ljava/util/Map;", "getRequestBody", "getDurationMs", "getResponseStatusCode", "()I", "getResponseBody", "getUsage", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {
        public static final int $stable = 8;
        private final long durationMs;
        private final String provider;
        private final String requestBody;
        private final Map<String, String> requestHeaders;
        private final String requestMethod;
        private final String requestURL;
        private final String responseBody;
        private final int responseStatusCode;
        private final long timestamp;
        private final JSONObject usage;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, String str, long j, String str2, String str3, Map map, String str4, long j2, int i, String str5, JSONObject jSONObject, int i2, Object obj) {
            return entry.copy((i2 & 1) != 0 ? entry.provider : str, (i2 & 2) != 0 ? entry.timestamp : j, (i2 & 4) != 0 ? entry.requestURL : str2, (i2 & 8) != 0 ? entry.requestMethod : str3, (i2 & 16) != 0 ? entry.requestHeaders : map, (i2 & 32) != 0 ? entry.requestBody : str4, (i2 & 64) != 0 ? entry.durationMs : j2, (i2 & 128) != 0 ? entry.responseStatusCode : i, (i2 & 256) != 0 ? entry.responseBody : str5, (i2 & 512) != 0 ? entry.usage : jSONObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final JSONObject getUsage() {
            return this.usage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRequestURL() {
            return this.requestURL;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRequestMethod() {
            return this.requestMethod;
        }

        public final Map<String, String> component5() {
            return this.requestHeaders;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRequestBody() {
            return this.requestBody;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getResponseStatusCode() {
            return this.responseStatusCode;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getResponseBody() {
            return this.responseBody;
        }

        public final Entry copy(String provider, long timestamp, String requestURL, String requestMethod, Map<String, String> requestHeaders, String requestBody, long durationMs, int responseStatusCode, String responseBody, JSONObject usage) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(requestURL, "requestURL");
            Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            Intrinsics.checkNotNullParameter(responseBody, "responseBody");
            return new Entry(provider, timestamp, requestURL, requestMethod, requestHeaders, requestBody, durationMs, responseStatusCode, responseBody, usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.provider, entry.provider) && this.timestamp == entry.timestamp && Intrinsics.areEqual(this.requestURL, entry.requestURL) && Intrinsics.areEqual(this.requestMethod, entry.requestMethod) && Intrinsics.areEqual(this.requestHeaders, entry.requestHeaders) && Intrinsics.areEqual(this.requestBody, entry.requestBody) && this.durationMs == entry.durationMs && this.responseStatusCode == entry.responseStatusCode && Intrinsics.areEqual(this.responseBody, entry.responseBody) && Intrinsics.areEqual(this.usage, entry.usage);
        }

        public int hashCode() {
            return (((((((((((((((((this.provider.hashCode() * 31) + Long.hashCode(this.timestamp)) * 31) + this.requestURL.hashCode()) * 31) + this.requestMethod.hashCode()) * 31) + this.requestHeaders.hashCode()) * 31) + this.requestBody.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + Integer.hashCode(this.responseStatusCode)) * 31) + this.responseBody.hashCode()) * 31) + (this.usage == null ? 0 : this.usage.hashCode());
        }

        public String toString() {
            return "Entry(provider=" + this.provider + ", timestamp=" + this.timestamp + ", requestURL=" + this.requestURL + ", requestMethod=" + this.requestMethod + ", requestHeaders=" + this.requestHeaders + ", requestBody=" + this.requestBody + ", durationMs=" + this.durationMs + ", responseStatusCode=" + this.responseStatusCode + ", responseBody=" + this.responseBody + ", usage=" + this.usage + ")";
        }

        public Entry(String provider, long timestamp, String requestURL, String requestMethod, Map<String, String> requestHeaders, String requestBody, long durationMs, int responseStatusCode, String responseBody, JSONObject usage) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(requestURL, "requestURL");
            Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            Intrinsics.checkNotNullParameter(responseBody, "responseBody");
            this.provider = provider;
            this.timestamp = timestamp;
            this.requestURL = requestURL;
            this.requestMethod = requestMethod;
            this.requestHeaders = requestHeaders;
            this.requestBody = requestBody;
            this.durationMs = durationMs;
            this.responseStatusCode = responseStatusCode;
            this.responseBody = responseBody;
            this.usage = usage;
        }

        public /* synthetic */ Entry(String str, long j, String str2, String str3, Map map, String str4, long j2, int i, String str5, JSONObject jSONObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? System.currentTimeMillis() : j, str2, (i2 & 8) != 0 ? ShareTarget.METHOD_POST : str3, map, str4, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? null : jSONObject);
        }

        public final String getProvider() {
            return this.provider;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getRequestURL() {
            return this.requestURL;
        }

        public final String getRequestMethod() {
            return this.requestMethod;
        }

        public final Map<String, String> getRequestHeaders() {
            return this.requestHeaders;
        }

        public final String getRequestBody() {
            return this.requestBody;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final int getResponseStatusCode() {
            return this.responseStatusCode;
        }

        public final String getResponseBody() {
            return this.responseBody;
        }

        public final JSONObject getUsage() {
            return this.usage;
        }
    }

    public final synchronized void add(Entry entry) {
        Entry safeEntry;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Entry redacted = Entry.copy$default(entry, null, 0L, redactUrl(entry.getRequestURL()), null, redactHeaders(entry.getRequestHeaders()), null, 0L, 0, null, null, PointerIconCompat.TYPE_HELP, null);
        lastFullBody = redacted.getRequestBody();
        lastFullTimestamp = redacted.getTimestamp();
        if (redacted.getRequestBody().length() > 65536) {
            safeEntry = Entry.copy$default(redacted, null, 0L, null, null, null, StringsKt.take(redacted.getRequestBody(), 65536) + "\n…[truncated " + (redacted.getRequestBody().length() - 65536) + " chars]", 0L, 0, null, null, 991, null);
        } else {
            safeEntry = redacted;
        }
        entries.add(safeEntry);
        if (entries.size() > 20) {
            entries.remove(0);
        }
    }

    public final Map<String, String> redactHeaders(Map<String, String> headers) {
        int $i$f$mapValues;
        Map<String, String> map;
        int $i$f$mapValuesTo;
        String str;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map<String, String> map2 = headers;
        int $i$f$mapValues2 = 0;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
        Map<String, String> map3 = map2;
        int $i$f$mapValuesTo2 = 0;
        Iterable $this$associateByTo$iv$iv$iv = map3.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String name = (String) entry.getKey();
            String value = (String) entry.getValue();
            String lower = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            String trimmed = StringsKt.trim((CharSequence) value).toString();
            Map<String, String> map4 = map2;
            if (SECRET_HEADERS.contains(lower)) {
                if (Intrinsics.areEqual(lower, "authorization") || Intrinsics.areEqual(lower, "proxy-authorization")) {
                    $i$f$mapValues = $i$f$mapValues2;
                    map = map3;
                    $i$f$mapValuesTo = $i$f$mapValuesTo2;
                    if (StringsKt.contains$default((CharSequence) trimmed, ' ', false, 2, (Object) null)) {
                        str = StringsKt.substringBefore$default(trimmed, ' ', (String) null, 2, (Object) null) + " ***";
                    }
                } else {
                    $i$f$mapValues = $i$f$mapValues2;
                    map = map3;
                    $i$f$mapValuesTo = $i$f$mapValuesTo2;
                }
                str = "***";
            } else {
                $i$f$mapValues = $i$f$mapValues2;
                map = map3;
                $i$f$mapValuesTo = $i$f$mapValuesTo2;
                str = value;
            }
            destination$iv$iv.put(key, str);
            map2 = map4;
            $i$f$mapValues2 = $i$f$mapValues;
            map3 = map;
            $i$f$mapValuesTo2 = $i$f$mapValuesTo;
        }
        return destination$iv$iv;
    }

    public final String redactUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        int q = StringsKt.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null);
        if (q < 0) {
            return url;
        }
        int it = StringsKt.indexOf$default((CharSequence) url, '#', q, false, 4, (Object) null);
        if (it < 0) {
            it = url.length();
        }
        String strSubstring = url.substring(q + 1, it);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String query = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) strSubstring, new char[]{Typography.amp}, false, 0, 6, (Object) null), "&", null, null, 0, null, new Function1() { // from class: com.openminis.app.debug.LLMRequestLog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LLMRequestLog.redactUrl$lambda$2((String) obj);
            }
        }, 30, null);
        String strSubstring2 = url.substring(0, q + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = url.substring(it);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return strSubstring2 + query + strSubstring3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence redactUrl$lambda$2(String pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        String name = StringsKt.substringBefore$default(pair, '=', (String) null, 2, (Object) null);
        if (StringsKt.contains$default((CharSequence) pair, '=', false, 2, (Object) null)) {
            Set<String> set = SECRET_QUERY_PARAMS;
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set.contains(lowerCase)) {
                return name + "=***";
            }
        }
        return pair;
    }

    public final synchronized List<Entry> getAll() {
        return CollectionsKt.toList(entries);
    }

    public final synchronized List<Entry> getLast(int n) {
        return CollectionsKt.takeLast(entries, n);
    }

    public final synchronized void clear() {
        entries.clear();
        lastFullBody = null;
    }

    public final synchronized JSONObject lastFullJSON() {
        String body = lastFullBody;
        if (body == null) {
            return null;
        }
        JSONObject $this$lastFullJSON_u24lambda_u243 = new JSONObject();
        $this$lastFullJSON_u24lambda_u243.put("timestamp", lastFullTimestamp);
        $this$lastFullJSON_u24lambda_u243.put("length", body.length());
        $this$lastFullJSON_u24lambda_u243.put("requestBody", body);
        return $this$lastFullJSON_u24lambda_u243;
    }

    public static /* synthetic */ JSONObject toJSON$default(LLMRequestLog lLMRequestLog, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return lLMRequestLog.toJSON(num);
    }

    public final JSONObject toJSON(Integer last) throws JSONException {
        Object requestBody;
        List<Entry> last2 = last != null ? getLast(last.intValue()) : getAll();
        JSONArray array = new JSONArray();
        for (Entry entry : last2) {
            JSONObject $this$toJSON_u24lambda_u244 = new JSONObject();
            $this$toJSON_u24lambda_u244.put("provider", entry.getProvider());
            $this$toJSON_u24lambda_u244.put("timestamp", entry.getTimestamp());
            $this$toJSON_u24lambda_u244.put("requestURL", entry.getRequestURL());
            $this$toJSON_u24lambda_u244.put("requestMethod", entry.getRequestMethod());
            $this$toJSON_u24lambda_u244.put("requestHeaders", new JSONObject(entry.getRequestHeaders()));
            try {
                requestBody = new JSONObject(entry.getRequestBody());
            } catch (Exception e) {
                requestBody = entry.getRequestBody();
            }
            $this$toJSON_u24lambda_u244.put("requestBody", requestBody);
            $this$toJSON_u24lambda_u244.put("durationMs", entry.getDurationMs());
            $this$toJSON_u24lambda_u244.put("responseStatusCode", entry.getResponseStatusCode());
            if (entry.getResponseBody().length() > 0) {
                $this$toJSON_u24lambda_u244.put("responseBody", entry.getResponseBody());
            }
            if (entry.getUsage() != null) {
                $this$toJSON_u24lambda_u244.put("usage", entry.getUsage());
            }
            array.put($this$toJSON_u24lambda_u244);
        }
        JSONObject $this$toJSON_u24lambda_u245 = new JSONObject();
        $this$toJSON_u24lambda_u245.put("count", last2.size());
        $this$toJSON_u24lambda_u245.put("requests", array);
        return $this$toJSON_u24lambda_u245;
    }
}
