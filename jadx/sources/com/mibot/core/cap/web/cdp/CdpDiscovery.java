package com.mibot.core.cap.web.cdp;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJ:\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpDiscovery;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "version", "Lcom/mibot/core/cap/web/cdp/CdpBrowserVersion;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/mibot/core/cap/web/cdp/CdpTransport;", "endpoint", "", "host", "timeoutMs", "", "(Lcom/mibot/core/cap/web/cdp/CdpTransport;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "Lcom/mibot/core/cap/web/cdp/CdpTargetInfo;", "parseVersion", ChatSearchUnits.BODY, "parseList", "webSocketPath", "webSocketUrl", "get", "path", "(Lcom/mibot/core/cap/web/cdp/CdpTransport;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DEFAULT_HOST", "DEFAULT_TIMEOUT_MS", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpDiscovery {
    public static final String DEFAULT_HOST = "localhost";
    public static final long DEFAULT_TIMEOUT_MS = 5000;
    public static final CdpDiscovery INSTANCE = new CdpDiscovery();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CdpDiscovery.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpDiscovery$list$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpDiscovery", f = "CdpTransport.kt", i = {}, l = {60}, m = "list", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpDiscovery.this.list(null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpDiscovery$version$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpDiscovery", f = "CdpTransport.kt", i = {}, l = {57}, m = "version", n = {}, s = {})
    static final class C11981 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11981(Continuation<? super C11981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpDiscovery.this.version(null, null, null, 0L, this);
        }
    }

    private CdpDiscovery() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object version$default(CdpDiscovery cdpDiscovery, CdpTransport cdpTransport, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "localhost";
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = 5000;
        }
        return cdpDiscovery.version(cdpTransport, str, str3, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object version(CdpTransport transport, String endpoint, String host, long timeoutMs, Continuation<? super CdpBrowserVersion> continuation) {
        C11981 c11981;
        Object obj;
        CdpDiscovery cdpDiscovery;
        if (continuation instanceof C11981) {
            c11981 = (C11981) continuation;
            if ((c11981.label & Integer.MIN_VALUE) != 0) {
                c11981.label -= Integer.MIN_VALUE;
            } else {
                c11981 = new C11981(continuation);
            }
        } else {
            c11981 = new C11981(continuation);
        }
        Object $result = c11981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11981.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c11981.L$0 = this;
                c11981.label = 1;
                Object obj2 = get(transport, endpoint, "/json/version", host, timeoutMs, c11981);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                cdpDiscovery = this;
                break;
                break;
            case 1:
                cdpDiscovery = (CdpDiscovery) c11981.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return cdpDiscovery.parseVersion((String) obj);
    }

    public static /* synthetic */ Object list$default(CdpDiscovery cdpDiscovery, CdpTransport cdpTransport, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "localhost";
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = 5000;
        }
        return cdpDiscovery.list(cdpTransport, str, str3, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object list(CdpTransport transport, String endpoint, String host, long timeoutMs, Continuation<? super List<CdpTargetInfo>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        CdpDiscovery cdpDiscovery;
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
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                Object obj2 = get(transport, endpoint, "/json/list", host, timeoutMs, anonymousClass1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                cdpDiscovery = this;
                break;
                break;
            case 1:
                cdpDiscovery = (CdpDiscovery) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return cdpDiscovery.parseList((String) obj);
    }

    public final CdpBrowserVersion parseVersion(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        Json this_$iv = json;
        this_$iv.getSerializersModule();
        return (CdpBrowserVersion) this_$iv.decodeFromString(CdpBrowserVersion.INSTANCE.serializer(), body);
    }

    public final List<CdpTargetInfo> parseList(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        Json this_$iv = json;
        this_$iv.getSerializersModule();
        return (List) this_$iv.decodeFromString(new ArrayListSerializer(CdpTargetInfo.INSTANCE.serializer()), body);
    }

    public final String webSocketPath(String webSocketUrl) {
        Intrinsics.checkNotNullParameter(webSocketUrl, "webSocketUrl");
        String rest = StringsKt.substringAfter(webSocketUrl, "://", webSocketUrl);
        int slash = StringsKt.indexOf$default((CharSequence) rest, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash < 0) {
            return "/";
        }
        String strSubstring = rest.substring(slash);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Object get(final CdpTransport transport, final String endpoint, final String path, final String host, long timeoutMs, Continuation<? super String> continuation) {
        return CdpTransportKt.withStreamDeadline$default(timeoutMs, "GET " + path, new Function0() { // from class: com.mibot.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return transport.open(endpoint);
            }
        }, false, new Function1() { // from class: com.mibot.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CdpDiscovery.get$lambda$4(path, host, (CdpStream) obj);
            }
        }, continuation, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String get$lambda$4(String $path, String $host, CdpStream s) {
        byte[] body;
        Intrinsics.checkNotNullParameter(s, "s");
        CdpStream cdpStream = s;
        try {
            OutputStream output = s.getOutput();
            try {
                byte[] bytes = ("GET " + $path + " HTTP/1.1\r\nHost: " + $host + "\r\nConnection: close\r\n\r\n").getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                s.getOutput().flush();
                InputStream input = s.getInput();
                BufferedInputStream input2 = input instanceof BufferedInputStream ? (BufferedInputStream) input : new BufferedInputStream(input, 8192);
                String status = Http.INSTANCE.readLine(input2);
                if (status == null) {
                    throw new IOException("no HTTP response for " + $path);
                }
                String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) status, new char[]{' '}, false, 0, 6, (Object) null), 1);
                Integer code = str != null ? StringsKt.toIntOrNull(str) : null;
                Map<String, String> headers = Http.INSTANCE.readHeaders(input2);
                String str2 = headers.get("transfer-encoding");
                if (str2 != null && StringsKt.contains((CharSequence) str2, (CharSequence) "chunked", true)) {
                    body = Http.INSTANCE.readChunked(input2);
                } else if (headers.get("content-length") != null) {
                    int n = Integer.parseInt(StringsKt.trim((CharSequence) MapsKt.getValue(headers, "content-length")).toString());
                    byte[] it = Http.INSTANCE.readUpTo(input2, n);
                    if (it.length < n) {
                        throw new IOException("HTTP body truncated");
                    }
                    body = it;
                } else {
                    body = ByteStreamsKt.readBytes(input2);
                }
                if (code == null || code.intValue() != 200) {
                    throw new IOException("GET " + $path + ": " + status);
                }
                String str3 = new String(body, Charsets.UTF_8);
                CloseableKt.closeFinally(cdpStream, null);
                return str3;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cdpStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
