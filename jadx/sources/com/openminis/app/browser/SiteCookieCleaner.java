package com.openminis.app.browser;

import android.webkit.CookieManager;
import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SiteCookieCleaner.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\nJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0011J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017J5\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u001eH\u0000¢\u0006\u0002\b\u001fJ\u001e\u0010 \u001a\u00020!2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/openminis/app/browser/SiteCookieCleaner;", "", "<init>", "()V", "TAG", "", "EXPIRED", "cookieNames", "", "header", "cookieNames$app_githubDebug", "hostsFor", "", "domain", "hostsFor$app_githubDebug", "domainAttributes", "host", "domainAttributes$app_githubDebug", "expiryCookies", HintConstants.AUTOFILL_HINT_NAME, "expiryCookies$app_githubDebug", "namesAt", "cm", "Landroid/webkit/CookieManager;", "cookieNamesFor", "hasCookiesFor", "", "sitesWithCookies", "historyDomains", "probe", "Lkotlin/Function1;", "sitesWithCookies$app_githubDebug", "loadSection", "Lcom/openminis/app/browser/SiteCookieCleaner$SectionState;", "clear", "Lcom/openminis/app/browser/SiteCookieCleaner$Result;", "Result", "SectionState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteCookieCleaner {
    public static final int $stable = 0;
    private static final String EXPIRED = "Expires=Thu, 01 Jan 1970 00:00:00 GMT; Max-Age=0";
    public static final SiteCookieCleaner INSTANCE = new SiteCookieCleaner();
    private static final String TAG = "SiteCookieCleaner";

    private SiteCookieCleaner() {
    }

    /* JADX INFO: compiled from: SiteCookieCleaner.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/browser/SiteCookieCleaner$Result;", "", "host", "", "found", "", "remaining", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "getHost", "()Ljava/lang/String;", "getFound", "()Ljava/util/Set;", "getRemaining", "cleared", "", "getCleared", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final Set<String> found;
        private final String host;
        private final Set<String> remaining;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, String str, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.host;
            }
            if ((i & 2) != 0) {
                set = result.found;
            }
            if ((i & 4) != 0) {
                set2 = result.remaining;
            }
            return result.copy(str, set, set2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        public final Set<String> component2() {
            return this.found;
        }

        public final Set<String> component3() {
            return this.remaining;
        }

        public final Result copy(String host, Set<String> found, Set<String> remaining) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(found, "found");
            Intrinsics.checkNotNullParameter(remaining, "remaining");
            return new Result(host, found, remaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.host, result.host) && Intrinsics.areEqual(this.found, result.found) && Intrinsics.areEqual(this.remaining, result.remaining);
        }

        public int hashCode() {
            return (((this.host.hashCode() * 31) + this.found.hashCode()) * 31) + this.remaining.hashCode();
        }

        public String toString() {
            return "Result(host=" + this.host + ", found=" + this.found + ", remaining=" + this.remaining + ")";
        }

        public Result(String host, Set<String> found, Set<String> remaining) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(found, "found");
            Intrinsics.checkNotNullParameter(remaining, "remaining");
            this.host = host;
            this.found = found;
            this.remaining = remaining;
        }

        public final Set<String> getFound() {
            return this.found;
        }

        public final String getHost() {
            return this.host;
        }

        public final Set<String> getRemaining() {
            return this.remaining;
        }

        public final boolean getCleared() {
            return this.remaining.isEmpty();
        }
    }

    public final Set<String> cookieNames$app_githubDebug(String header) {
        String str = header;
        if (str == null || StringsKt.isBlank(str)) {
            return SetsKt.emptySet();
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) header, new char[]{';'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.trim((CharSequence) it).toString(), '=', (String) null, 2, (Object) null)).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.toSet((List) destination$iv$iv2);
    }

    public final List<String> hostsFor$app_githubDebug(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        String host = StringsKt.trimEnd(StringsKt.trim((CharSequence) domain).toString(), '.').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(host, "toLowerCase(...)");
        if (host.length() == 0) {
            return CollectionsKt.emptyList();
        }
        String bare = StringsKt.removePrefix(host, (CharSequence) "www.");
        return (Intrinsics.areEqual(bare, host) || !StringsKt.contains$default((CharSequence) bare, '.', false, 2, (Object) null)) ? CollectionsKt.listOf(host) : CollectionsKt.listOf((Object[]) new String[]{host, bare});
    }

    public final List<String> domainAttributes$app_githubDebug(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        boolean z = true;
        List labels = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
        if (labels.size() >= 2) {
            String $this$all$iv = host;
            for (int i = 0; i < $this$all$iv.length(); i++) {
                char element$iv = $this$all$iv.charAt(i);
                char it = (Character.isDigit(element$iv) || element$iv == '.') ? (char) 1 : (char) 0;
                if (it == 0) {
                    z = false;
                    break;
                }
            }
            if (!z) {
                Iterable $this$map$iv = new IntRange(0, labels.size() - 2);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it2 = $this$map$iv.iterator();
                while (it2.hasNext()) {
                    int item$iv$iv = ((IntIterator) it2).nextInt();
                    destination$iv$iv.add(CollectionsKt.joinToString$default(CollectionsKt.drop(labels, item$iv$iv), ".", null, null, 0, null, null, 62, null));
                }
                return (List) destination$iv$iv;
            }
        }
        return CollectionsKt.listOf(host);
    }

    public final List<String> expiryCookies$app_githubDebug(String name, String host) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(host, "host");
        List listListOf = CollectionsKt.listOf("");
        Iterable $this$map$iv = domainAttributes$app_githubDebug(host);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add("; Domain=" + it);
        }
        Iterable scopes = CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
        Iterable $this$flatMap$iv = scopes;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String scope = (String) element$iv$iv;
            Iterable list$iv$iv = CollectionsKt.listOf((Object[]) new String[]{name + "=; Expires=Thu, 01 Jan 1970 00:00:00 GMT; Max-Age=0; Path=/" + scope, name + "=; Expires=Thu, 01 Jan 1970 00:00:00 GMT; Max-Age=0; Path=/" + scope + "; Secure"});
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        return (List) destination$iv$iv2;
    }

    private final Set<String> namesAt(CookieManager cm, String host) {
        return SetsKt.plus((Set) cookieNames$app_githubDebug(cm.getCookie("https://" + host)), (Iterable) cookieNames$app_githubDebug(cm.getCookie("http://" + host)));
    }

    public static /* synthetic */ Set cookieNamesFor$default(SiteCookieCleaner siteCookieCleaner, String str, CookieManager cookieManager, int i, Object obj) {
        if ((i & 2) != 0) {
            cookieManager = CookieManager.getInstance();
        }
        return siteCookieCleaner.cookieNamesFor(str, cookieManager);
    }

    public final Set<String> cookieNamesFor(String domain, CookieManager cm) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(cm, "cm");
        Iterable $this$flatMap$iv = hostsFor$app_githubDebug(domain);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String it = (String) element$iv$iv;
            Iterable list$iv$iv = INSTANCE.namesAt(cm, it);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    public static /* synthetic */ boolean hasCookiesFor$default(SiteCookieCleaner siteCookieCleaner, String str, CookieManager cookieManager, int i, Object obj) {
        if ((i & 2) != 0) {
            cookieManager = CookieManager.getInstance();
        }
        return siteCookieCleaner.hasCookiesFor(str, cookieManager);
    }

    public final boolean hasCookiesFor(String domain, CookieManager cm) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(cm, "cm");
        return !cookieNamesFor(domain, cm).isEmpty();
    }

    public final List<String> sitesWithCookies$app_githubDebug(List<String> historyDomains, Function1<? super String, Boolean> probe) {
        Intrinsics.checkNotNullParameter(historyDomains, "historyDomains");
        Intrinsics.checkNotNullParameter(probe, "probe");
        List<String> $this$filter$iv = historyDomains;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (probe.invoke(element$iv$iv).booleanValue()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: SiteCookieCleaner.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/browser/SiteCookieCleaner$SectionState;", "", "hasCookies", "", "domains", "", "", "<init>", "(ZLjava/util/List;)V", "getHasCookies", "()Z", "getDomains", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SectionState {
        public static final int $stable = 8;
        private final List<String> domains;
        private final boolean hasCookies;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SectionState copy$default(SectionState sectionState, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = sectionState.hasCookies;
            }
            if ((i & 2) != 0) {
                list = sectionState.domains;
            }
            return sectionState.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHasCookies() {
            return this.hasCookies;
        }

        public final List<String> component2() {
            return this.domains;
        }

        public final SectionState copy(boolean hasCookies, List<String> domains) {
            Intrinsics.checkNotNullParameter(domains, "domains");
            return new SectionState(hasCookies, domains);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionState)) {
                return false;
            }
            SectionState sectionState = (SectionState) other;
            return this.hasCookies == sectionState.hasCookies && Intrinsics.areEqual(this.domains, sectionState.domains);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.hasCookies) * 31) + this.domains.hashCode();
        }

        public String toString() {
            return "SectionState(hasCookies=" + this.hasCookies + ", domains=" + this.domains + ")";
        }

        public SectionState(boolean hasCookies, List<String> domains) {
            Intrinsics.checkNotNullParameter(domains, "domains");
            this.hasCookies = hasCookies;
            this.domains = domains;
        }

        public final List<String> getDomains() {
            return this.domains;
        }

        public final boolean getHasCookies() {
            return this.hasCookies;
        }
    }

    public static /* synthetic */ SectionState loadSection$default(SiteCookieCleaner siteCookieCleaner, List list, CookieManager cookieManager, int i, Object obj) {
        if ((i & 2) != 0) {
            cookieManager = CookieManager.getInstance();
        }
        return siteCookieCleaner.loadSection(list, cookieManager);
    }

    public final SectionState loadSection(List<String> historyDomains, final CookieManager cm) {
        Intrinsics.checkNotNullParameter(historyDomains, "historyDomains");
        Intrinsics.checkNotNullParameter(cm, "cm");
        boolean hasAny = cm.hasCookies();
        return new SectionState(hasAny, hasAny ? sitesWithCookies$app_githubDebug(historyDomains, new Function1() { // from class: com.openminis.app.browser.SiteCookieCleaner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SiteCookieCleaner.loadSection$lambda$7(cm, (String) obj));
            }
        }) : CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadSection$lambda$7(CookieManager $cm, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.hasCookiesFor(it, $cm);
    }

    public static /* synthetic */ Result clear$default(SiteCookieCleaner siteCookieCleaner, String str, CookieManager cookieManager, int i, Object obj) {
        if ((i & 2) != 0) {
            cookieManager = CookieManager.getInstance();
        }
        return siteCookieCleaner.clear(str, cookieManager);
    }

    public final Result clear(String domain, CookieManager cm) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(cm, "cm");
        List<String> listHostsFor$app_githubDebug = hostsFor$app_githubDebug(domain);
        LinkedHashSet found = new LinkedHashSet();
        for (String host : listHostsFor$app_githubDebug) {
            Set<String> setNamesAt = namesAt(cm, host);
            CollectionsKt.addAll(found, setNamesAt);
            for (String name : setNamesAt) {
                for (String value : expiryCookies$app_githubDebug(name, host)) {
                    cm.setCookie("https://" + host, value);
                    cm.setCookie("http://" + host, value);
                }
            }
        }
        cm.flush();
        Set<String> setCookieNamesFor = cookieNamesFor(domain, cm);
        AppLogger.INSTANCE.info(TAG, "clear " + domain + " hosts=" + listHostsFor$app_githubDebug + " found=" + found.size() + " remaining=" + setCookieNamesFor.size() + StringUtils.SPACE + setCookieNamesFor);
        return new Result(domain, found, setCookieNamesFor);
    }
}
