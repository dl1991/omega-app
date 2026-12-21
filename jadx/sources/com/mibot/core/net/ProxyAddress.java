package com.mibot.core.net;

import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import com.mibot.core.observation.ObservationKt;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: ProxyAddress.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, d2 = {"Lcom/mibot/core/net/ProxyAddress;", "", "scheme", "", "host", "port", "", "user", HintConstants.AUTOFILL_HINT_PASSWORD, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getScheme", "()Ljava/lang/String;", "getHost", "getPort", "()I", "getUser", "getPassword", "socks", "", "getSocks", "()Z", "hasCredentials", "getHasCredentials", "forApp", "getForApp", "javaProxy", "Ljava/net/Proxy;", "display", "getDisplay", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProxyAddress {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> SCHEMES = SetsKt.setOf((Object[]) new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, "socks5", "socks5h"});
    private final String host;
    private final String password;
    private final int port;
    private final String scheme;
    private final String user;

    public /* synthetic */ ProxyAddress(String str, String str2, int i, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, str4);
    }

    private ProxyAddress(String scheme, String host, int port, String user, String password) {
        this.scheme = scheme;
        this.host = host;
        this.port = port;
        this.user = user;
        this.password = password;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getPassword() {
        return this.password;
    }

    public final boolean getSocks() {
        return Intrinsics.areEqual(this.scheme, "socks5") || Intrinsics.areEqual(this.scheme, "socks5h");
    }

    public final boolean getHasCredentials() {
        return this.user.length() > 0;
    }

    public final boolean getForApp() {
        return !Intrinsics.areEqual(this.scheme, ProxyConfig.MATCH_HTTPS);
    }

    public final Proxy javaProxy() {
        return new Proxy(getSocks() ? Proxy.Type.SOCKS : Proxy.Type.HTTP, InetSocketAddress.createUnresolved(this.host, this.port));
    }

    public final String getDisplay() {
        String str;
        String str2 = this.scheme;
        if (StringsKt.contains$default((CharSequence) this.host, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            str = "[" + this.host + "]";
        } else {
            str = this.host;
        }
        return str2 + "://" + str + ":" + this.port;
    }

    public String toString() {
        return getDisplay();
    }

    /* JADX INFO: compiled from: ProxyAddress.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/net/ProxyAddress$Companion;", "", "<init>", "()V", "SCHEMES", "", "", "getSCHEMES", "()Ljava/util/Set;", "parse", "Lcom/mibot/core/net/ProxyAddress;", "text", "decodeCredential", "value", "valid", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSCHEMES() {
            return ProxyAddress.SCHEMES;
        }

        public final ProxyAddress parse(String text) {
            boolean z;
            Object objM13175constructorimpl;
            String scheme;
            String host;
            String it;
            Intrinsics.checkNotNullParameter(text, "text");
            String v = StringsKt.trim((CharSequence) text).toString();
            boolean z2 = true;
            if (!(v.length() == 0)) {
                String $this$any$iv = v;
                int i = 0;
                while (true) {
                    if (i >= $this$any$iv.length()) {
                        z = false;
                        break;
                    }
                    char element$iv = $this$any$iv.charAt(i);
                    if (CharsKt.isWhitespace(element$iv)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Companion companion2 = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(new URI(v));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    URI u = (URI) objM13175constructorimpl;
                    if (u != null && (scheme = u.getScheme()) != null) {
                        String scheme2 = scheme.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
                        if (scheme2 != null && getSCHEMES().contains(scheme2) && (host = u.getHost()) != null && (it = StringsKt.removeSurrounding(host, (CharSequence) "[", (CharSequence) "]")) != null) {
                            String host2 = it.length() > 0 ? it : null;
                            if (host2 != null) {
                                int port = u.getPort();
                                if (!(1 <= port && port < 65536)) {
                                    return null;
                                }
                                String rawPath = u.getRawPath();
                                if (rawPath != null && rawPath.length() != 0) {
                                    z2 = false;
                                }
                                if ((!z2 && !Intrinsics.areEqual(u.getRawPath(), "/")) || u.getRawQuery() != null || u.getRawFragment() != null) {
                                    return null;
                                }
                                String info = u.getRawUserInfo();
                                if (info == null) {
                                    info = "";
                                }
                                String user = decodeCredential(StringsKt.substringBefore$default(info, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null));
                                String password = decodeCredential(StringsKt.substringAfter(info, AbstractJsonLexerKt.COLON, ""));
                                return new ProxyAddress(scheme2, host2, u.getPort(), user, password, null);
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
            return null;
        }

        private final String decodeCredential(String value) throws UnsupportedEncodingException {
            String strDecode = URLDecoder.decode(StringsKt.replace$default(value, "+", "%2B", false, 4, (Object) null), ACRAConstants.UTF8);
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            return strDecode;
        }

        public final boolean valid(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return StringsKt.isBlank(text) || parse(text) != null;
        }
    }
}
