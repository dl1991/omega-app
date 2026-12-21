package com.openminis.app.auth;

import android.os.SystemClock;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.oauth.XaiAuth;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.BuildConfig;
import com.openminis.app.diagnostics.ThreadNames;
import com.openminis.app.service.OAuthWaitKeepAlive;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OAuthCallbackServer.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 +2\u00020\u0001:\u0003+,-Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00128\u0010\n\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u001c\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\fH\u0002J\u0006\u0010)\u001a\u00020\tJ\u0006\u0010*\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\n\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer;", "", "port", "", "fallbackPorts", "", "onError", "Lkotlin/Function1;", "Lcom/openminis/app/auth/OAuthCallbackError;", "", "onCode", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "code", "state", "<init>", "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "serverSocket", "Ljava/net/ServerSocket;", "running", "", "finished", "Ljava/util/concurrent/atomic/AtomicBoolean;", RunFacts.LEGACY_FINISH, "value", "boundPort", "getBoundPort", "()I", "onExternalCancel", "Lkotlin/Function0;", "getOnExternalCancel", "()Lkotlin/jvm/functions/Function0;", "setOnExternalCancel", "(Lkotlin/jvm/functions/Function0;)V", "keepAlive", "Ljava/util/concurrent/atomic/AtomicReference;", "releaseKeepAlive", HelperHandoff.KEY_REASON, HelperHandoff.KEY_TOKEN, RootControl.KEY_START, "stop", "Companion", "Forward", "CallbackRequest", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthCallbackServer {
    public static final long SERVED_WINDOW_MS = 600000;
    private static final String TAG = "OAuthCallbackServer";
    private int boundPort;
    private final List<Integer> fallbackPorts;
    private final AtomicBoolean finished;
    private final AtomicReference<String> keepAlive;
    private final Function2<String, String, Unit> onCode;
    private final Function1<OAuthCallbackError, Unit> onError;
    private volatile Function0<Unit> onExternalCancel;
    private final int port;
    private volatile boolean running;
    private ServerSocket serverSocket;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ConcurrentHashMap<Integer, OAuthCallbackServer> listening = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Integer, Companion.Served> served = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public OAuthCallbackServer(int port, List<Integer> fallbackPorts, Function1<? super OAuthCallbackError, Unit> onError, Function2<? super String, ? super String, Unit> onCode) {
        Intrinsics.checkNotNullParameter(fallbackPorts, "fallbackPorts");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onCode, "onCode");
        this.port = port;
        this.fallbackPorts = fallbackPorts;
        this.onError = onError;
        this.onCode = onCode;
        this.finished = new AtomicBoolean(false);
        this.boundPort = this.port;
        this.keepAlive = new AtomicReference<>(null);
    }

    public /* synthetic */ OAuthCallbackServer(int i, List list, Function1 function1, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, function1, function2);
    }

    /* JADX INFO: compiled from: OAuthCallbackServer.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\tJ\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J!\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0014J=\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\b\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020\u001cH\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001a0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0080T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$Companion;", "", "<init>", "()V", "TAG", "", "parseRequest", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest;", "requestLine", "parseRequest$app_githubDebug", "decode", "s", "errorPage", "error", "packageName", "errorPage$app_githubDebug", "htmlEscape", "successPage", "successPage$app_githubDebug", "returnToAppUrl", "returnToAppUrl$app_githubDebug", MainScreenWatch.KEY_LISTENING, "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/auth/OAuthCallbackServer;", "served", "Lcom/openminis/app/auth/OAuthCallbackServer$Companion$Served;", "SERVED_WINDOW_MS", "", "forwardDecision", "Lcom/openminis/app/auth/OAuthCallbackServer$Forward;", "listeningNow", "", "servedAt", "servedState", "redirectState", MainScreenWatch.KEY_NOW, "forwardDecision$app_githubDebug", "(ZLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;J)Lcom/openminis/app/auth/OAuthCallbackServer$Forward;", "port", "Served", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallbackRequest parseRequest$app_githubDebug(String requestLine) {
            LinkedHashMap destination$iv$iv;
            Iterable iterableSplit$default;
            Intrinsics.checkNotNullParameter(requestLine, "requestLine");
            int i = 1;
            int i2 = 0;
            List parts = StringsKt.split$default((CharSequence) requestLine, new String[]{StringUtils.SPACE}, false, 0, 6, (Object) null);
            if (parts.size() < 2) {
                return CallbackRequest.Other.INSTANCE;
            }
            try {
                String rawQuery = new URI("http://localhost" + parts.get(1)).getRawQuery();
                if (rawQuery == null || (iterableSplit$default = StringsKt.split$default((CharSequence) rawQuery, new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
                    destination$iv$iv = MapsKt.emptyMap();
                } else {
                    Iterable $this$filter$iv = iterableSplit$default;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        if (((String) element$iv$iv).length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    Iterable<String> $this$associate$iv = (List) destination$iv$iv2;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                    destination$iv$iv = new LinkedHashMap(capacity$iv);
                    for (String str : $this$associate$iv) {
                        String[] strArr = new String[i];
                        strArr[i2] = "=";
                        List kv = StringsKt.split$default((CharSequence) str, strArr, false, 2, 2, (Object) null);
                        Pair pair = TuplesKt.to(OAuthCallbackServer.INSTANCE.decode((String) kv.get(i2)), kv.size() > i ? OAuthCallbackServer.INSTANCE.decode((String) kv.get(i)) : "");
                        destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                        i = 1;
                        i2 = 0;
                    }
                }
                Map params = destination$iv$iv;
                String code = (String) params.get("code");
                String str2 = code;
                if (!(str2 == null || str2.length() == 0)) {
                    return new CallbackRequest.Code(code, (String) params.get("state"));
                }
                String error = (String) params.get("error");
                if (error == null) {
                    return CallbackRequest.Other.INSTANCE;
                }
                String str3 = error;
                if (str3.length() == 0) {
                    str3 = "unknown_error";
                }
                String str4 = str3;
                String it = (String) params.get("error_description");
                if (it == null || StringsKt.isBlank(it)) {
                    it = null;
                }
                return new CallbackRequest.Error(new OAuthCallbackError(str4, it));
            } catch (Exception e) {
                return CallbackRequest.Other.INSTANCE;
            }
        }

        private final String decode(String s) throws UnsupportedEncodingException {
            String strDecode = URLDecoder.decode(s, ACRAConstants.UTF8);
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            return strDecode;
        }

        public static /* synthetic */ String errorPage$app_githubDebug$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.errorPage$app_githubDebug(str, str2);
        }

        public final String errorPage$app_githubDebug(String error, String packageName) {
            String str;
            Intrinsics.checkNotNullParameter(error, "error");
            if (packageName != null) {
                str = "<p>Return to Omega to continue.</p><p><a href=\"" + OAuthCallbackServer.INSTANCE.returnToAppUrl$app_githubDebug(packageName) + "\" style=\"display:inline-block;padding:12px 24px;border-radius:8px;background:#10a37f;color:#fff;text-decoration:none;font-size:18px\">Return to Omega</a></p>";
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String back = str;
            String html = "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"></head><body style=\"font-family:sans-serif;text-align:center;padding:24px\"><h1>Authorization Failed</h1><p>" + htmlEscape(error) + "</p>" + back + "</body></html>";
            byte[] bytes = html.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return "HTTP/1.1 400 Bad Request\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: " + bytes.length + "\r\nConnection: close\r\n\r\n" + html;
        }

        private final String htmlEscape(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), "'", "&#39;", false, 4, (Object) null);
        }

        public final String successPage$app_githubDebug(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return "<html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"></head><body style=\"font-family:sans-serif;text-align:center;padding:24px\"><h1>Authorization received</h1><p>Return to Omega to finish signing in.</p><p><a href=\"" + returnToAppUrl$app_githubDebug(packageName) + "\" style=\"display:inline-block;padding:12px 24px;border-radius:8px;background:#10a37f;color:#fff;text-decoration:none;font-size:18px\">Return to Omega</a></p><script>window.close()</script></body></html>";
        }

        public final String returnToAppUrl$app_githubDebug(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return "intent://oauth/return#Intent;scheme=minis;package=" + packageName + ";end";
        }

        /* JADX INFO: compiled from: OAuthCallbackServer.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$Companion$Served;", "", MainScreenWatch.KEY_AT, "", "state", "", "<init>", "(JLjava/lang/String;)V", "getAt", "()J", "getState", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class Served {
            private final long at;
            private final String state;

            public Served(long at, String state) {
                this.at = at;
                this.state = state;
            }

            public final long getAt() {
                return this.at;
            }

            public final String getState() {
                return this.state;
            }
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001e  */
        public final Forward forwardDecision$app_githubDebug(boolean listeningNow, Long servedAt, String servedState, String redirectState, long now) {
            boolean recent;
            boolean sameCallback = true;
            if (servedAt != null) {
                long jLongValue = now - servedAt.longValue();
                if (0 <= jLongValue && jLongValue < 600001) {
                    recent = true;
                } else {
                    recent = false;
                }
            } else {
                recent = false;
            }
            if (servedState != null && redirectState != null && !Intrinsics.areEqual(servedState, redirectState)) {
                sameCallback = false;
            }
            if (recent && sameCallback) {
                return Forward.ALREADY_SERVED;
            }
            return listeningNow ? Forward.FORWARD : Forward.NOT_LISTENING;
        }

        public final Forward forwardDecision(int port, String redirectState) {
            Served s = (Served) OAuthCallbackServer.served.get(Integer.valueOf(port));
            return forwardDecision$app_githubDebug(OAuthCallbackServer.listening.containsKey(Integer.valueOf(port)), s != null ? Long.valueOf(s.getAt()) : null, s != null ? s.getState() : null, redirectState, SystemClock.uptimeMillis());
        }
    }

    /* JADX INFO: compiled from: OAuthCallbackServer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$Forward;", "", "<init>", "(Ljava/lang/String;I)V", "FORWARD", "ALREADY_SERVED", "NOT_LISTENING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Forward {
        FORWARD,
        ALREADY_SERVED,
        NOT_LISTENING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Forward> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: OAuthCallbackServer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest;", "", "<init>", "()V", AttributeLayout.ATTRIBUTE_CODE, "Error", "Other", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Code;", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Error;", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Other;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class CallbackRequest {
        public static final int $stable = 0;

        public /* synthetic */ CallbackRequest(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OAuthCallbackServer.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Code;", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest;", "code", "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Code extends CallbackRequest {
            public static final int $stable = 0;
            private final String code;
            private final String state;

            public static /* synthetic */ Code copy$default(Code code, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = code.code;
                }
                if ((i & 2) != 0) {
                    str2 = code.state;
                }
                return code.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getState() {
                return this.state;
            }

            public final Code copy(String code, String state) {
                Intrinsics.checkNotNullParameter(code, "code");
                return new Code(code, state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Code)) {
                    return false;
                }
                Code code = (Code) other;
                return Intrinsics.areEqual(this.code, code.code) && Intrinsics.areEqual(this.state, code.state);
            }

            public int hashCode() {
                return (this.code.hashCode() * 31) + (this.state == null ? 0 : this.state.hashCode());
            }

            public String toString() {
                return "Code(code=" + this.code + ", state=" + this.state + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Code(String code, String state) {
                super(null);
                Intrinsics.checkNotNullParameter(code, "code");
                this.code = code;
                this.state = state;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getState() {
                return this.state;
            }
        }

        private CallbackRequest() {
        }

        /* JADX INFO: compiled from: OAuthCallbackServer.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Error;", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest;", "error", "Lcom/openminis/app/auth/OAuthCallbackError;", "<init>", "(Lcom/openminis/app/auth/OAuthCallbackError;)V", "getError", "()Lcom/openminis/app/auth/OAuthCallbackError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends CallbackRequest {
            public static final int $stable = 0;
            private final OAuthCallbackError error;

            public static /* synthetic */ Error copy$default(Error error, OAuthCallbackError oAuthCallbackError, int i, Object obj) {
                if ((i & 1) != 0) {
                    oAuthCallbackError = error.error;
                }
                return error.copy(oAuthCallbackError);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OAuthCallbackError getError() {
                return this.error;
            }

            public final Error copy(OAuthCallbackError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Error(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(OAuthCallbackError error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final OAuthCallbackError getError() {
                return this.error;
            }
        }

        /* JADX INFO: compiled from: OAuthCallbackServer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest$Other;", "Lcom/openminis/app/auth/OAuthCallbackServer$CallbackRequest;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Other extends CallbackRequest {
            public static final int $stable = 0;
            public static final Other INSTANCE = new Other();

            private Other() {
                super(null);
            }
        }
    }

    private final boolean finish() {
        if (!this.finished.compareAndSet(false, true)) {
            return false;
        }
        this.running = false;
        return true;
    }

    public final int getBoundPort() {
        return this.boundPort;
    }

    public final Function0<Unit> getOnExternalCancel() {
        return this.onExternalCancel;
    }

    public final void setOnExternalCancel(Function0<Unit> function0) {
        this.onExternalCancel = function0;
    }

    static /* synthetic */ void releaseKeepAlive$default(OAuthCallbackServer oAuthCallbackServer, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        oAuthCallbackServer.releaseKeepAlive(str, str2);
    }

    private final void releaseKeepAlive(String reason, String token) {
        String id = null;
        if (token == null) {
            id = this.keepAlive.getAndSet(null);
        } else if (OAuthCallbackServer$$ExternalSyntheticBackportWithForwarding0.m(this.keepAlive, token, null)) {
            id = token;
        }
        if (id != null) {
            String it = id;
            OAuthWaitKeepAlive.INSTANCE.end(it, reason + " port=" + this.boundPort);
        }
    }

    public final void start() {
        this.running = true;
        final String token = OAuthWaitKeepAlive.INSTANCE.begin("oauth-callback port=" + this.port);
        String it = this.keepAlive.getAndSet(token);
        if (it != null) {
            OAuthWaitKeepAlive.INSTANCE.end(it, "restarted port=" + this.port);
        }
        Thread $this$start_u24lambda_u245 = new Thread(new Runnable() { // from class: com.openminis.app.auth.OAuthCallbackServer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                OAuthCallbackServer.start$lambda$4(this.f$0, token);
            }
        });
        $this$start_u24lambda_u245.setName(ThreadNames.INSTANCE.of("oauth-cb"));
        $this$start_u24lambda_u245.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4(OAuthCallbackServer this$0, String $token) {
        String str;
        ServerSocket serverSocket;
        Socket socket;
        String allowOrigin;
        String str2;
        String allowOrigin2 = TAG;
        try {
            try {
                List portsToTry = CollectionsKt.plus((Collection) CollectionsKt.listOf(Integer.valueOf(this$0.port)), (Iterable) this$0.fallbackPorts);
                boolean bound = false;
                Iterator it = portsToTry.iterator();
                while (it.hasNext()) {
                    int p = ((Number) it.next()).intValue();
                    try {
                        this$0.serverSocket = new ServerSocket(p);
                        this$0.boundPort = p;
                        bound = true;
                        break;
                    } catch (BindException e) {
                        Log.w(TAG, "Port " + p + " in use, trying next...");
                    }
                }
                if (!bound) {
                    Log.e(TAG, "All ports unavailable: " + portsToTry);
                    this$0.releaseKeepAlive("bind-failed", $token);
                    listening.remove(Integer.valueOf(this$0.boundPort), this$0);
                    this$0.releaseKeepAlive("server-exit", $token);
                    return;
                }
                Log.d(TAG, "Listening on port " + this$0.boundPort);
                served.remove(Integer.valueOf(this$0.boundPort));
                listening.put(Integer.valueOf(this$0.boundPort), this$0);
                while (this$0.running && (serverSocket = this$0.serverSocket) != null && (socket = serverSocket.accept()) != null) {
                    try {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                        String requestLine = reader.readLine();
                        if (requestLine != null) {
                            Log.d(allowOrigin2, "Request: " + OAuthLogRedaction.INSTANCE.url(requestLine));
                            boolean z = false;
                            if (StringsKt.startsWith$default(requestLine, "OPTIONS", false, 2, (Object) null)) {
                                String string = null;
                                while (true) {
                                    String h = reader.readLine();
                                    if (h == null) {
                                        break;
                                    }
                                    if (h.length() == 0) {
                                        break;
                                    }
                                    String lower = h.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
                                    allowOrigin2 = allowOrigin2;
                                    if (StringsKt.startsWith$default(lower, "origin:", false, 2, (Object) null)) {
                                        string = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(h, ":", (String) null, 2, (Object) null)).toString();
                                    }
                                    try {
                                        str = allowOrigin2;
                                        try {
                                            Log.w(str, "Error handling connection", e);
                                            try {
                                                socket.close();
                                                allowOrigin2 = str;
                                            } catch (Exception e2) {
                                                allowOrigin2 = str;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            if (this$0.running) {
                                                Log.e(str, "Server error", e);
                                            }
                                            listening.remove(Integer.valueOf(this$0.boundPort), this$0);
                                            this$0.releaseKeepAlive("server-exit", $token);
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str = allowOrigin2;
                                    }
                                }
                                try {
                                    List trustedHosts = CollectionsKt.listOf((Object[]) new String[]{XaiAuth.HOST, "accounts.x.ai"});
                                    if (string != null) {
                                        List $this$any$iv = trustedHosts;
                                        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                                            Iterator it2 = $this$any$iv.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    str2 = string;
                                                    break;
                                                }
                                                Object element$iv = it2.next();
                                                String it3 = (String) element$iv;
                                                List trustedHosts2 = trustedHosts;
                                                str2 = string;
                                                Iterable $this$any$iv2 = $this$any$iv;
                                                if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3, false, 2, (Object) null)) {
                                                    z = true;
                                                    break;
                                                }
                                                z = false;
                                                string = str2;
                                                $this$any$iv = $this$any$iv2;
                                                trustedHosts = trustedHosts2;
                                            }
                                        } else {
                                            str2 = string;
                                        }
                                        if (z) {
                                            allowOrigin = str2;
                                        }
                                        String pre = "HTTP/1.1 204 No Content\r\nAccess-Control-Allow-Origin: " + allowOrigin + "\r\nAccess-Control-Allow-Methods: GET, OPTIONS\r\nAccess-Control-Allow-Headers: *\r\nAccess-Control-Max-Age: 600\r\nConnection: close\r\n\r\n";
                                        OutputStream outputStream = socket.getOutputStream();
                                        byte[] bytes = pre.getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        outputStream.write(bytes);
                                        socket.close();
                                        allowOrigin2 = allowOrigin2;
                                    }
                                    allowOrigin = AbstractJsonLexerKt.NULL;
                                    String pre2 = "HTTP/1.1 204 No Content\r\nAccess-Control-Allow-Origin: " + allowOrigin + "\r\nAccess-Control-Allow-Methods: GET, OPTIONS\r\nAccess-Control-Allow-Headers: *\r\nAccess-Control-Max-Age: 600\r\nConnection: close\r\n\r\n";
                                    OutputStream outputStream2 = socket.getOutputStream();
                                    byte[] bytes2 = pre2.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                    outputStream2.write(bytes2);
                                    socket.close();
                                    allowOrigin2 = allowOrigin2;
                                } catch (Exception e5) {
                                    e = e5;
                                    str = allowOrigin2;
                                    Log.w(str, "Error handling connection", e);
                                    socket.close();
                                    allowOrigin2 = str;
                                }
                            } else {
                                String str3 = allowOrigin2;
                                CallbackRequest req = INSTANCE.parseRequest$app_githubDebug(requestLine);
                                if (req instanceof CallbackRequest.Code) {
                                    String html = INSTANCE.successPage$app_githubDebug(BuildConfig.APPLICATION_ID);
                                    String response = "HTTP/1.1 200 OK\r\nContent-Type: text/html\r\nContent-Length: " + html.length() + "\r\nConnection: close\r\n\r\n" + html;
                                    served.put(Integer.valueOf(this$0.boundPort), new Companion.Served(SystemClock.uptimeMillis(), ((CallbackRequest.Code) req).getState()));
                                    OutputStream outputStream3 = socket.getOutputStream();
                                    byte[] bytes3 = response.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                    outputStream3.write(bytes3);
                                    socket.close();
                                    this$0.releaseKeepAlive("callback", $token);
                                    if (this$0.finish()) {
                                        this$0.onCode.invoke(((CallbackRequest.Code) req).getCode(), ((CallbackRequest.Code) req).getState());
                                    }
                                    this$0.stop();
                                    listening.remove(Integer.valueOf(this$0.boundPort), this$0);
                                    this$0.releaseKeepAlive("server-exit", $token);
                                    return;
                                }
                                if (req instanceof CallbackRequest.Error) {
                                    try {
                                        Log.w(str3, "Callback error: " + ((CallbackRequest.Error) req).getError().getError() + " description=" + (((CallbackRequest.Error) req).getError().getDescription() != null));
                                        served.put(Integer.valueOf(this$0.boundPort), new Companion.Served(SystemClock.uptimeMillis(), null));
                                        OutputStream outputStream4 = socket.getOutputStream();
                                        byte[] bytes4 = INSTANCE.errorPage$app_githubDebug(((CallbackRequest.Error) req).getError().getError(), BuildConfig.APPLICATION_ID).getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                                        outputStream4.write(bytes4);
                                        socket.close();
                                        this$0.releaseKeepAlive("error-callback", $token);
                                        if (this$0.finish()) {
                                            this$0.onError.invoke(((CallbackRequest.Error) req).getError());
                                        }
                                        this$0.stop();
                                        listening.remove(Integer.valueOf(this$0.boundPort), this$0);
                                        this$0.releaseKeepAlive("server-exit", $token);
                                        return;
                                    } catch (Exception e6) {
                                        e = e6;
                                        allowOrigin2 = str3;
                                    }
                                } else {
                                    if (!Intrinsics.areEqual(req, CallbackRequest.Other.INSTANCE)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    OutputStream outputStream5 = socket.getOutputStream();
                                    byte[] bytes5 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                                    outputStream5.write(bytes5);
                                    socket.close();
                                    allowOrigin2 = str3;
                                }
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        allowOrigin2 = allowOrigin2;
                    }
                }
                listening.remove(Integer.valueOf(this$0.boundPort), this$0);
                this$0.releaseKeepAlive("server-exit", $token);
            } catch (Exception e8) {
                e = e8;
                str = TAG;
            }
        } catch (Throwable th) {
            listening.remove(Integer.valueOf(this$0.boundPort), this$0);
            this$0.releaseKeepAlive("server-exit", $token);
            throw th;
        }
    }

    public final void stop() {
        releaseKeepAlive$default(this, "stopped", null, 2, null);
        this.running = false;
        try {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Exception e) {
        }
        this.serverSocket = null;
        if (finish()) {
            Function0<Unit> function0 = this.onExternalCancel;
            this.onExternalCancel = null;
            if (function0 != null) {
                try {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                    Integer.valueOf(Log.w(TAG, "onExternalCancel threw: " + e2.getMessage()));
                }
            }
        }
    }
}
