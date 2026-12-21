package com.openminis.app.provider.openai;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.logging.AppLogger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J&\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J&\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0016J \u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J*\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J2\u0010%\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020*H\u0016J\u0018\u0010+\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010-\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u00101\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0007H\u0016J\u0010\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u00108\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0007H\u0016J\u0010\u00109\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010:\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010;\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/openminis/app/provider/openai/OkHttpNetTraceListener;", "Lokhttp3/EventListener;", "<init>", "()V", "tag", "", "t0", "", "ms", "callTag", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "callStart", "", "proxySelectStart", ImagesContract.URL, "Lokhttp3/HttpUrl;", "proxySelectEnd", "proxies", "", "Ljava/net/Proxy;", "dnsStart", "domainName", "dnsEnd", "inetAddressList", "Ljava/net/InetAddress;", "connectStart", "inetSocketAddress", "Ljava/net/InetSocketAddress;", "proxy", "secureConnectStart", "secureConnectEnd", "handshake", "Lokhttp3/Handshake;", "connectEnd", "protocol", "Lokhttp3/Protocol;", "connectFailed", "ioe", "Ljava/io/IOException;", "connectionAcquired", "connection", "Lokhttp3/Connection;", "connectionReleased", "requestHeadersStart", "requestHeadersEnd", "request", "Lokhttp3/Request;", "requestBodyStart", "requestBodyEnd", "byteCount", "responseHeadersStart", "responseHeadersEnd", "response", "Lokhttp3/Response;", "responseBodyStart", "responseBodyEnd", "callEnd", "callFailed", "canceled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OkHttpNetTraceListener extends EventListener {
    private final String tag = "OkHttpNetTrace";
    private final long t0 = System.nanoTime();

    private final long ms() {
        return (System.nanoTime() - this.t0) / 1000000;
    }

    private final String callTag(Call call) {
        String id = Integer.toString(System.identityHashCode(call), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        return "call#" + id;
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms callStart url=" + call.request().url());
    }

    @Override // okhttp3.EventListener
    public void proxySelectStart(Call call, HttpUrl url) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms proxySelectStart host=" + url.host());
    }

    @Override // okhttp3.EventListener
    public void proxySelectEnd(Call call, HttpUrl url, List<? extends Proxy> proxies) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms proxySelectEnd host=" + url.host() + " chain=" + CollectionsKt.joinToString$default(proxies, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OkHttpNetTraceListener$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OkHttpNetTraceListener.proxySelectEnd$lambda$0((Proxy) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence proxySelectEnd$lambda$0(Proxy it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms dnsStart host=" + domainName);
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String domainName, List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms dnsEnd host=" + domainName + " resolved=" + inetAddressList.size() + " addrs=" + CollectionsKt.joinToString$default(CollectionsKt.take(inetAddressList, 3), ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.provider.openai.OkHttpNetTraceListener$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OkHttpNetTraceListener.dnsEnd$lambda$1((InetAddress) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence dnsEnd$lambda$1(InetAddress it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String hostAddress = it.getHostAddress();
        if (hostAddress == null) {
            hostAddress = "?";
        }
        return hostAddress;
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms connectStart target=" + inetSocketAddress + " proxy=" + proxy);
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms tlsStart");
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms tlsEnd version=" + (handshake != null ? handshake.tlsVersion() : null) + " cipher=" + (handshake != null ? handshake.cipherSuite() : null));
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms connectEnd target=" + inetSocketAddress + " proxy=" + proxy + " proto=" + protocol);
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        AppLogger.INSTANCE.warning(this.tag, "[" + callTag(call) + "] +" + ms() + "ms connectFailed target=" + inetSocketAddress + " proxy=" + proxy + " proto=" + protocol + " err=" + ioe.getClass().getSimpleName() + ":" + ioe.getMessage());
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        AtomicReference<Connection> connection2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        String conn = Integer.toString(System.identityHashCode(connection), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(conn, "toString(...)");
        CallWatchState callWatchState = (CallWatchState) call.request().tag(CallWatchState.class);
        if (callWatchState != null && (connection2 = callWatchState.getConnection()) != null) {
            connection2.set(connection);
        }
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms connectionAcquired conn#" + conn + " route=" + connection.getRoute() + " proto=" + connection.protocol());
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        String conn = Integer.toString(System.identityHashCode(connection), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(conn, "toString(...)");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms connectionReleased conn#" + conn);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms requestHeadersEnd");
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long byteCount) {
        AtomicLong uploadDoneAtNanos;
        Intrinsics.checkNotNullParameter(call, "call");
        CallWatchState callWatchState = (CallWatchState) call.request().tag(CallWatchState.class);
        if (callWatchState != null && (uploadDoneAtNanos = callWatchState.getUploadDoneAtNanos()) != null) {
            uploadDoneAtNanos.set(System.nanoTime());
        }
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms requestBodyEnd bytes=" + byteCount);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms responseHeadersStart (server first byte)");
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms responseHeadersEnd status=" + response.code() + " proto=" + response.protocol());
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms responseBodyEnd bytes=" + byteCount);
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms callEnd");
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        AppLogger.INSTANCE.warning(this.tag, "[" + callTag(call) + "] +" + ms() + "ms callFailed err=" + ioe.getClass().getSimpleName() + ":" + ioe.getMessage());
    }

    @Override // okhttp3.EventListener
    public void canceled(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        AppLogger.INSTANCE.info(this.tag, "[" + callTag(call) + "] +" + ms() + "ms canceled");
    }
}
