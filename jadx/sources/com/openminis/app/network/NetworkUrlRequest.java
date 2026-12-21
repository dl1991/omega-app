package com.openminis.app.network;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.AppAfterTask;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.SystemProperties;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: NetworkUrlRequest.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ_\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0019JO\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u001bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/network/NetworkUrlRequest;", "", "<init>", "()V", "baseClient", "Lokhttp3/OkHttpClient;", "getBaseClient", "()Lokhttp3/OkHttpClient;", "baseClient$delegate", "Lkotlin/Lazy;", "routedClient", "tag", "", "routedClient$app_githubDebug", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/openminis/app/network/NetworkUrlRequest$Response;", ImagesContract.URL, "method", "headers", "", ChatSearchUnits.BODY, "", "connectTimeoutMs", "", "readTimeoutMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BLjava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/network/NetworkUrlRequest$Response;", "openDirect", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BLjava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/network/NetworkUrlRequest$Response;", "Response", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkUrlRequest {
    public static final NetworkUrlRequest INSTANCE = new NetworkUrlRequest();

    /* JADX INFO: renamed from: baseClient$delegate, reason: from kotlin metadata */
    private static final Lazy baseClient = LazyKt.lazy(new Function0() { // from class: com.openminis.app.network.NetworkUrlRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetworkUrlRequest.baseClient_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private NetworkUrlRequest() {
    }

    /* JADX INFO: compiled from: NetworkUrlRequest.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B5\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/network/NetworkUrlRequest$Response;", "Ljava/io/Closeable;", "code", "", "contentLength", "", "input", "Lkotlin/Function0;", "Ljava/io/InputStream;", "onClose", "", "<init>", "(IJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getCode", "()I", "getContentLength", "()J", ChatSearchUnits.BODY, "text", "", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Response implements Closeable {
        public static final int $stable = 0;
        private final int code;
        private final long contentLength;
        private final Function0<InputStream> input;
        private final Function0<Unit> onClose;

        /* JADX WARN: Multi-variable type inference failed */
        public Response(int code, long contentLength, Function0<? extends InputStream> input, Function0<Unit> onClose) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(onClose, "onClose");
            this.code = code;
            this.contentLength = contentLength;
            this.input = input;
            this.onClose = onClose;
        }

        public final int getCode() {
            return this.code;
        }

        public final long getContentLength() {
            return this.contentLength;
        }

        public final InputStream body() {
            return this.input.invoke();
        }

        public final String text() {
            Reader inputStreamReader = new InputStreamReader(body(), Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.onClose.invoke();
        }
    }

    private final OkHttpClient getBaseClient() {
        return (OkHttpClient) baseClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient baseClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().followSslRedirects(false).connectTimeout(0L, TimeUnit.MILLISECONDS).readTimeout(0L, TimeUnit.MILLISECONDS).writeTimeout(0L, TimeUnit.MILLISECONDS).build();
    }

    public final OkHttpClient routedClient$app_githubDebug(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        SocksEndpoint ep = NetworkRuntime.INSTANCE.endpoint(tag);
        if (ep == null || ep.getHttpPort() == null) {
            return null;
        }
        return NetworkHttp.INSTANCE.client(tag, getBaseClient());
    }

    public final Response open(String tag, String url, String method, Map<String, String> headers, byte[] body, Integer connectTimeoutMs, Integer readTimeoutMs) throws IOException {
        OkHttpClient client;
        boolean z;
        Object element$iv;
        String str;
        RequestBody requestBodyCreate$default;
        Map.Entry it;
        String it2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        OkHttpClient routed = routedClient$app_githubDebug(tag);
        if (routed == null) {
            return openDirect(url, method, headers, body, connectTimeoutMs, readTimeoutMs);
        }
        if (connectTimeoutMs == null && readTimeoutMs == null) {
            client = routed;
        } else {
            OkHttpClient.Builder $this$open_u24lambda_u243 = routed.newBuilder();
            if (connectTimeoutMs != null) {
                int it3 = connectTimeoutMs.intValue();
                $this$open_u24lambda_u243.connectTimeout(it3, TimeUnit.MILLISECONDS);
            }
            if (readTimeoutMs != null) {
                int it4 = readTimeoutMs.intValue();
                $this$open_u24lambda_u243.readTimeout(it4, TimeUnit.MILLISECONDS);
            }
            client = $this$open_u24lambda_u243.build();
        }
        Request.Builder builder = new Request.Builder().url(url);
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            builder.header(k, v);
        }
        Iterable $this$none$iv = headers.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it5 = $this$none$iv.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv2 = it5.next();
                String it6 = (String) element$iv2;
                if (StringsKt.equals(it6, HttpHeaders.USER_AGENT, true)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z && (it2 = System.getProperty(SystemProperties.HTTP_AGENT)) != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                builder.header(HttpHeaders.USER_AGENT, it2);
            }
        }
        MediaType.Companion companion = MediaType.INSTANCE;
        Iterable $this$firstOrNull$iv = headers.entrySet();
        Iterator it7 = $this$firstOrNull$iv.iterator();
        do {
            if (!it7.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it7.next();
            it = (Map.Entry) element$iv;
        } while (!StringsKt.equals((String) it.getKey(), HttpHeaders.CONTENT_TYPE, true));
        Map.Entry entry2 = (Map.Entry) element$iv;
        if (entry2 == null || (str = (String) entry2.getValue()) == null) {
            str = ShareTarget.ENCODING_TYPE_URL_ENCODED;
        }
        MediaType type = companion.parse(str);
        RequestBody requestBody = (body == null || (requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.INSTANCE, body, type, 0, 0, 6, (Object) null)) == null) ? (Intrinsics.areEqual(method, ShareTarget.METHOD_POST) || Intrinsics.areEqual(method, "PUT")) ? RequestBody.Companion.create$default(RequestBody.INSTANCE, new byte[0], type, 0, 0, 6, (Object) null) : null : requestBodyCreate$default;
        builder.method(method, requestBody);
        final okhttp3.Response resp = client.newCall(builder.build()).execute();
        final int code = resp.code();
        ResponseBody responseBodyBody = resp.body();
        return new Response(code, responseBodyBody != null ? responseBodyBody.getContentLength() : -1L, new Function0() { // from class: com.openminis.app.network.NetworkUrlRequest$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkUrlRequest.open$lambda$8(code, resp);
            }
        }, new Function0() { // from class: com.openminis.app.network.NetworkUrlRequest$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkUrlRequest.open$lambda$9(resp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream open$lambda$8(int $code, okhttp3.Response $resp) throws IOException {
        InputStream inputStreamByteStream;
        if ($code >= 400) {
            throw new IOException("HTTP " + $code);
        }
        ResponseBody responseBodyBody = $resp.body();
        return (responseBodyBody == null || (inputStreamByteStream = responseBodyBody.byteStream()) == null) ? new ByteArrayInputStream(new byte[0]) : inputStreamByteStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit open$lambda$9(okhttp3.Response $resp) {
        $resp.close();
        return Unit.INSTANCE;
    }

    private final Response openDirect(String url, String method, Map<String, String> headers, byte[] body, Integer connectTimeoutMs, Integer readTimeoutMs) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        final HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
        if (!Intrinsics.areEqual(method, ShareTarget.METHOD_GET)) {
            conn.setRequestMethod(method);
        }
        if (connectTimeoutMs != null) {
            int it = connectTimeoutMs.intValue();
            conn.setConnectTimeout(it);
        }
        if (readTimeoutMs != null) {
            int it2 = readTimeoutMs.intValue();
            conn.setReadTimeout(it2);
        }
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            conn.setRequestProperty(k, v);
        }
        if (body != null) {
            conn.setDoOutput(true);
            conn.getOutputStream().write(body);
        }
        int code = conn.getResponseCode();
        return new Response(code, conn.getContentLengthLong(), new Function0() { // from class: com.openminis.app.network.NetworkUrlRequest$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkUrlRequest.openDirect$lambda$12(conn);
            }
        }, new Function0() { // from class: com.openminis.app.network.NetworkUrlRequest$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkUrlRequest.openDirect$lambda$13(conn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream openDirect$lambda$12(HttpURLConnection $conn) {
        InputStream inputStream = $conn.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return inputStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openDirect$lambda$13(HttpURLConnection $conn) {
        $conn.disconnect();
        return Unit.INSTANCE;
    }
}
