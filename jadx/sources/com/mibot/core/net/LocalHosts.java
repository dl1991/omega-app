package com.mibot.core.net;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: LocalHosts.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/net/LocalHosts;", "", "<init>", "()V", "isLocal", "", "host", "", "bypassesProxy", "unencryptedRemote", ImagesContract.URL, "PROXY_SUFFIXES", "", "BYPASS_RULES", "getBYPASS_RULES", "()Ljava/util/List;", "NO_PROXY", "normalize", "ipv4", "Lkotlin/Pair;", "", "h", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalHosts {
    public static final String NO_PROXY = "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal";
    public static final LocalHosts INSTANCE = new LocalHosts();
    private static final List<String> PROXY_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{".lan", ".home.arpa", ".internal"});
    private static final List<String> BYPASS_RULES = CollectionsKt.listOf((Object[]) new String[]{"localhost", "*.localhost", "*.local", "*.lan", "*.home.arpa", "*.internal", "127.0.0.0/8", "10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "169.254.0.0/16", "100.64.0.0/10", "fc00::/7", "fe80::/10"});

    private LocalHosts() {
    }

    public final boolean isLocal(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String h = normalize(host);
        if (h.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(h, "localhost") || StringsKt.endsWith$default(h, ".localhost", false, 2, (Object) null) || StringsKt.endsWith$default(h, ".local", false, 2, (Object) null)) {
            return true;
        }
        Pair<Integer, Integer> pairIpv4 = ipv4(h);
        if (pairIpv4 != null) {
            int a = pairIpv4.component1().intValue();
            int b = pairIpv4.component2().intValue();
            if (a == 127 || a == 10) {
                return true;
            }
            if (a == 172) {
                if (16 <= b && b < 32) {
                    return true;
                }
            }
            if (a == 192 && b == 168) {
                return true;
            }
            return a == 169 && b == 254;
        }
        if (!StringsKt.contains$default((CharSequence) h, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return false;
        }
        if (Intrinsics.areEqual(h, "::1")) {
            return true;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringBefore$default(h, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), 16);
        if (intOrNull == null) {
            return false;
        }
        int first = intOrNull.intValue();
        return (65024 & first) == 64512 || (65472 & first) == 65152;
    }

    public final boolean bypassesProxy(String host) {
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        if (isLocal(host)) {
            return true;
        }
        String h = normalize(host);
        if (h.length() == 0) {
            return false;
        }
        Iterable $this$any$iv = PROXY_SUFFIXES;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.endsWith$default(h, it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        Pair<Integer, Integer> pairIpv4 = ipv4(h);
        if (pairIpv4 != null) {
            int a = pairIpv4.component1().intValue();
            int b = pairIpv4.component2().intValue();
            if (a == 100) {
                if (64 <= b && b < 128) {
                    return true;
                }
            }
            return false;
        }
        if (StringsKt.contains$default((CharSequence) h, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            return false;
        }
        return true ^ StringsKt.contains$default((CharSequence) h, '.', false, 2, (Object) null);
    }

    public final boolean unencryptedRemote(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl u = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) url).toString());
        return (u == null || u.getIsHttps() || isLocal(u.host())) ? false : true;
    }

    public final List<String> getBYPASS_RULES() {
        return BYPASS_RULES;
    }

    private final String normalize(String host) {
        String lowerCase = StringsKt.trimEnd(StringsKt.trimEnd(StringsKt.trimStart(StringsKt.trim((CharSequence) host).toString(), AbstractJsonLexerKt.BEGIN_LIST), AbstractJsonLexerKt.END_LIST), '.').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    private final Pair<Integer, Integer> ipv4(String h) {
        boolean z;
        char element$iv;
        int i = 1;
        int i2 = 0;
        List parts = StringsKt.split$default((CharSequence) h, new char[]{'.'}, false, 0, 6, (Object) null);
        if (parts.size() != 4) {
            return null;
        }
        List $this$map$iv = parts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p = (String) item$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(p);
            if (intOrNull == null) {
                return null;
            }
            int it = intOrNull.intValue();
            if ((p.length() > 0 ? i : i2) != 0) {
                String $this$all$iv = p;
                while (true) {
                    if (i2 >= $this$all$iv.length()) {
                        element$iv = 1;
                        break;
                    }
                    char element$iv2 = $this$all$iv.charAt(i2);
                    if (!Character.isDigit(element$iv2)) {
                        element$iv = 0;
                        break;
                    }
                    i2++;
                }
                if (element$iv == 0) {
                    z = false;
                } else if (it >= 0 && it < 256) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                intOrNull = null;
            }
            if (intOrNull == null) {
                return null;
            }
            destination$iv$iv.add(Integer.valueOf(intOrNull.intValue()));
            i = 1;
            i2 = 0;
        }
        List n = (List) destination$iv$iv;
        return TuplesKt.to(n.get(0), n.get(1));
    }
}
