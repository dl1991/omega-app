package com.mibot.core.cap.web;

import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolsKt;
import com.openminis.app.ui.navigation.Routes;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: WebUrlPolicy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J$\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/web/WebUrlPolicy;", "", "<init>", "()V", "BROWSER_SCHEMES", "", "", "SCHEME_RE", "Lkotlin/text/Regex;", "STORE_PAGES", "", "Lkotlin/Pair;", "checkNavigable", ImagesContract.URL, "external", "Lcom/mibot/core/cap/web/ExternalLink;", "host", "sameSite", "", "a", "b", "registrable", "sameOrigin", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lkotlin/Triple;", "", "portOf", "authority", "(Ljava/lang/String;)Ljava/lang/Integer;", "validPackage", "raw", "scheme", "queryParam", HintConstants.AUTOFILL_HINT_NAME, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebUrlPolicy {
    public static final WebUrlPolicy INSTANCE = new WebUrlPolicy();
    private static final Set<String> BROWSER_SCHEMES = SetsKt.setOf((Object[]) new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, "file", "content", "javascript", "data", Routes.ABOUT, "blob"});
    private static final Regex SCHEME_RE = new Regex("^[A-Za-z][A-Za-z0-9+.-]*$");
    private static final List<Pair<String, String>> STORE_PAGES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("play.google.com", "/store/apps"), TuplesKt.to("market.android.com", "/details"), TuplesKt.to("apps.apple.com", "/"), TuplesKt.to("itunes.apple.com", "/")});

    private WebUrlPolicy() {
    }

    public final String checkNavigable(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String u = StringsKt.trim((CharSequence) url).toString();
        if (u.length() == 0) {
            return "the URL is empty";
        }
        String scheme = scheme(u);
        if (scheme == null) {
            return "the URL must start with http:// or https://";
        }
        if (external(u) != null) {
            return "this is a link that opens an app, so it is not opened in the browser; when the task needs that app, open it on the phone";
        }
        if (!Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTPS)) {
            return "only http/https URLs can be opened, not " + scheme + ":";
        }
        if (host(u) == null) {
            return "the URL has no domain";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0159  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        if (r0.equals(androidx.webkit.ProxyConfig.MATCH_HTTP) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r0 = host(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        r0 = kotlin.Result.INSTANCE;
        r0 = r18;
        r0 = kotlin.Result.m13175constructorimpl(new java.net.URI(r3).getRawPath());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        r12 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m13175constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r0.equals(androidx.webkit.ProxyConfig.MATCH_HTTPS) == false) goto L75;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ExternalLink external(String url) {
        Object element$iv;
        String it;
        String h;
        Object objM13175constructorimpl;
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        String u = StringsKt.trim((CharSequence) url).toString();
        String scheme = scheme(u);
        if (scheme == null) {
            return null;
        }
        switch (scheme.hashCode()) {
            case -1183762788:
                if (scheme.equals("intent")) {
                    Iterable $this$firstOrNull$iv = StringsKt.split$default((CharSequence) StringsKt.substringAfter(u, "#Intent;", ""), new char[]{';'}, false, 0, 6, (Object) null);
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            it = (String) element$iv;
                        } else {
                            element$iv = null;
                        }
                        String str = (String) element$iv;
                        String pkg = str != null ? StringsKt.removePrefix(str, (CharSequence) "package=") : null;
                        return new ExternalLink(u, validPackage(pkg));
                    } while (!StringsKt.startsWith$default(it, "package=", false, 2, (Object) null));
                    String str2 = (String) element$iv;
                    String pkg2 = str2 != null ? StringsKt.removePrefix(str2, (CharSequence) "package=") : null;
                    return new ExternalLink(u, validPackage(pkg2));
                }
                if (BROWSER_SCHEMES.contains(scheme)) {
                    return null;
                }
                return new ExternalLink(u, null);
            case -1081306052:
                if (scheme.equals("market")) {
                    return new ExternalLink(u, validPackage(queryParam(u, "id")));
                }
                if (BROWSER_SCHEMES.contains(scheme)) {
                    return null;
                }
                return new ExternalLink(u, null);
            case 3213448:
                break;
            case 99617003:
                break;
            default:
                if (BROWSER_SCHEMES.contains(scheme)) {
                    return null;
                }
                return new ExternalLink(u, null);
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str3 = (String) objM13175constructorimpl;
        String str4 = str3 != null ? str3 : "";
        if (str4.length() == 0) {
            str4 = "/";
        }
        String path = str4;
        Iterable $this$none$iv = STORE_PAGES;
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv2 : $this$none$iv) {
                Pair pair = (Pair) element$iv2;
                String sh2 = (String) pair.component1();
                String prefix = (String) pair.component2();
                if (Intrinsics.areEqual(h, sh2) && StringsKt.startsWith$default(path, prefix, false, 2, (Object) null)) {
                    z = false;
                }
            }
            z = true;
        }
        if (z) {
            return null;
        }
        return new ExternalLink(u, validPackage(queryParam(u, "id")));
    }

    public final String host(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return UrlHost.INSTANCE.of(url);
    }

    public final boolean sameSite(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return UrlHost.INSTANCE.sameSite(a, b);
    }

    public final String registrable(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return UrlHost.INSTANCE.registrable(host);
    }

    public final boolean sameOrigin(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Triple<String, String, Integer> tripleOrigin = origin(a);
        if (tripleOrigin == null) {
            return false;
        }
        return Intrinsics.areEqual(tripleOrigin, origin(b));
    }

    private final Triple<String, String, Integer> origin(String url) {
        Object objM13175constructorimpl;
        String scheme;
        String h;
        int port;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebUrlPolicy webUrlPolicy = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI u = (URI) objM13175constructorimpl;
        if (u != null && (scheme = u.getScheme()) != null) {
            String scheme2 = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
            if (scheme2 == null || (h = UrlHost.INSTANCE.raw$core(url)) == null) {
                return null;
            }
            Integer numValueOf = Integer.valueOf(u.getPort());
            int it = numValueOf.intValue();
            Integer numPortOf = it >= 0 ? numValueOf : null;
            if (numPortOf != null || (numPortOf = portOf(u.getRawAuthority())) != null) {
                port = numPortOf.intValue();
            } else if (Intrinsics.areEqual(scheme2, ProxyConfig.MATCH_HTTP)) {
                port = 80;
            } else {
                port = Intrinsics.areEqual(scheme2, ProxyConfig.MATCH_HTTPS) ? 443 : -1;
            }
            return new Triple<>(scheme2, h, Integer.valueOf(port));
        }
        return null;
    }

    private final Integer portOf(String authority) {
        String strSubstringAfterLast$default;
        String strSubstringAfterLast$default2;
        String strSubstringAfter;
        if (authority == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(authority, '@', (String) null, 2, (Object) null)) == null || (strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strSubstringAfterLast$default, AbstractJsonLexerKt.END_LIST, (String) null, 2, (Object) null)) == null || (strSubstringAfter = StringsKt.substringAfter(strSubstringAfterLast$default2, AbstractJsonLexerKt.COLON, "")) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(strSubstringAfter);
    }

    private final String validPackage(String raw) {
        Object objM13175constructorimpl;
        String p;
        if (raw != null) {
            WebUrlPolicy webUrlPolicy = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(URLDecoder.decode(raw, ACRAConstants.UTF8));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String str = (String) objM13175constructorimpl;
            if (str != null && (p = StringsKt.trim((CharSequence) str).toString()) != null) {
                String p0 = p;
                if (ToolsKt.getPACKAGE_NAME_RE().matches(p0)) {
                    return p;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
    
        if (java.lang.Character.isDigit(kotlin.text.StringsKt.first(r5)) != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String scheme(String url) {
        boolean z;
        int i = StringsKt.indexOf$default((CharSequence) url, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
        if (i <= 0) {
            return null;
        }
        boolean z2 = false;
        String s = url.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(s, "substring(...)");
        if (SCHEME_RE.matches(s)) {
            String $this$all$iv = s;
            int i2 = 0;
            while (true) {
                if (i2 >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i2);
                char it = element$iv < 128 ? (char) 1 : (char) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                String rest = url.substring(i + 1);
                Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
                if (!StringsKt.contains$default((CharSequence) s, '.', false, 2, (Object) null)) {
                    if (rest.length() > 0) {
                        String $this$takeWhile$iv = rest;
                        int length = $this$takeWhile$iv.length();
                        for (int index$iv = 0; index$iv < length; index$iv++) {
                            char it2 = $this$takeWhile$iv.charAt(index$iv);
                            char it3 = it2 != '/' ? (char) 1 : (char) 0;
                            if (it3 == 0) {
                                String strSubstring = $this$takeWhile$iv.substring(0, index$iv);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                $this$takeWhile$iv = strSubstring;
                                break;
                            }
                        }
                        CharSequence $this$all$iv2 = $this$takeWhile$iv;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= $this$all$iv2.length()) {
                                z2 = true;
                                break;
                            }
                            char element$iv2 = $this$all$iv2.charAt(i3);
                            if (!Character.isDigit(element$iv2)) {
                                break;
                            }
                            i3++;
                        }
                        if (z2) {
                        }
                    }
                    String lowerCase = s.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    return lowerCase;
                }
                return null;
            }
        }
        return null;
    }

    private final String queryParam(String url, String name) {
        Object element$iv;
        String it;
        Iterable $this$firstOrNull$iv = StringsKt.split$default((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter(url, '?', ""), '#', (String) null, 2, (Object) null), new char[]{Typography.amp}, false, 0, 6, (Object) null);
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
        } while (!StringsKt.startsWith$default((String) element$iv, name + "=", false, 2, (Object) null));
        String str = (String) element$iv;
        if (str == null || (it = StringsKt.removePrefix(str, (CharSequence) (name + "="))) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }
}
