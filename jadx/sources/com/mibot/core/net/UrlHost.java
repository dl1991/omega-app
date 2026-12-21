package com.mibot.core.net;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: UrlHost.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/net/UrlHost;", "", "<init>", "()V", "TWO_PART_SUFFIXES", "", "", "PRIVATE_SUFFIXES", "GENERIC_SECOND_LEVEL", "of", ImagesContract.URL, "sameSite", "", "a", "b", "raw", "raw$core", "hostOfAuthority", "authority", "registrable", "host", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlHost {
    public static final UrlHost INSTANCE = new UrlHost();
    private static final Set<String> TWO_PART_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"com.cn", "net.cn", "org.cn", "gov.cn", "edu.cn", "ac.cn", "com.hk", "com.tw", "com.mo", "com.sg", "com.au", "com.br", "co.uk", "org.uk", "ac.uk", "co.jp", "ne.jp", "or.jp", "co.kr", "co.in", "co.nz"});
    private static final Set<String> PRIVATE_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"github.io", "vercel.app", "pages.dev", "netlify.app", "blogspot.com", "herokuapp.com", "amazonaws.com", "workers.dev", "web.app", "appspot.com", "firebaseapp.com"});
    private static final Set<String> GENERIC_SECOND_LEVEL = SetsKt.setOf((Object[]) new String[]{"co", "com", "net", "org", "gov", "edu", "ac", "or", "ne", "go"});

    private UrlHost() {
    }

    public final String of(String url) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(url, "url");
        String strRaw$core = raw$core(url);
        String str = null;
        if (strRaw$core == null || (strRemovePrefix = StringsKt.removePrefix(strRaw$core, (CharSequence) "www.")) == null) {
            return null;
        }
        String str2 = strRemovePrefix;
        if (!(str2.length() == 0)) {
            str = str2;
        }
        return str;
    }

    public final boolean sameSite(String a, String b) {
        String hb;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        String ha = of(a);
        if (ha == null || (hb = of(b)) == null) {
            return false;
        }
        if (Intrinsics.areEqual(ha, hb)) {
            return true;
        }
        String sa = registrable(ha);
        if (sa == null) {
            return false;
        }
        return Intrinsics.areEqual(sa, registrable(hb));
    }

    public final String raw$core(String url) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            UrlHost urlHost = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI u = (URI) objM13175constructorimpl;
        if (u == null) {
            return null;
        }
        String p0 = u.getHost();
        if (p0 == null) {
            String p1 = u.getRawAuthority();
            p0 = p1 != null ? hostOfAuthority(p1) : null;
            if (p0 == null) {
                return null;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            UrlHost urlHost2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(IDN.toASCII(StringsKt.trimEnd(p0, '.')));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String str2 = (String) objM13175constructorimpl2;
        if (str2 != null) {
            String ascii = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(ascii, "toLowerCase(...)");
            if (ascii != null) {
                String str3 = ascii;
                if (!(str3.length() == 0)) {
                    str = str3;
                }
                return str;
            }
        }
        return null;
    }

    private final String hostOfAuthority(String authority) throws UnsupportedEncodingException {
        String str = null;
        String a = URLDecoder.decode(StringsKt.substringAfterLast$default(authority, '@', (String) null, 2, (Object) null), ACRAConstants.UTF8);
        Intrinsics.checkNotNull(a);
        if (StringsKt.startsWith$default(a, "[", false, 2, (Object) null)) {
            return StringsKt.substringBefore$default(a, AbstractJsonLexerKt.END_LIST, (String) null, 2, (Object) null) + "]";
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(a, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null);
        if (!(strSubstringBefore$default.length() == 0)) {
            str = strSubstringBefore$default;
        }
        return str;
    }

    public final String registrable(String host) {
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        boolean z2 = false;
        int i = 2;
        if (!StringsKt.startsWith$default(host, "[", false, 2, (Object) null)) {
            String $this$all$iv = host;
            int i2 = 0;
            while (true) {
                if (i2 >= $this$all$iv.length()) {
                    z = true;
                    break;
                }
                char element$iv = $this$all$iv.charAt(i2);
                char it = (Character.isDigit(element$iv) || element$iv == '.') ? (char) 1 : (char) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (!z) {
                List labels = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
                if (labels.size() >= 2) {
                    List<String> $this$any$iv = labels;
                    if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        for (String it2 : $this$any$iv) {
                            if (it2.length() == 0) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (!z2) {
                        if (!PRIVATE_SUFFIXES.contains(registrable$tail(labels, 2)) && !TWO_PART_SUFFIXES.contains(registrable$tail(labels, 2)) && (((String) CollectionsKt.last(labels)).length() != 2 || labels.size() < 2 || (((String) labels.get(labels.size() - 2)).length() > 3 && !GENERIC_SECOND_LEVEL.contains(labels.get(labels.size() - 2))))) {
                            i = 1;
                        }
                        int suffixLen = i;
                        if (labels.size() <= suffixLen) {
                            return null;
                        }
                        return registrable$tail(labels, suffixLen + 1);
                    }
                }
                return null;
            }
        }
        return null;
    }

    private static final String registrable$tail(List<String> list, int n) {
        return CollectionsKt.joinToString$default(CollectionsKt.takeLast(list, n), ".", null, null, 0, null, null, 62, null);
    }
}
