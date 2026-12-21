package com.openminis.app.mibot.vault;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConnectTargets.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u001e\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/vault/ConnectTargets;", "", "<init>", "()V", "parseServices", "", "Lcom/openminis/app/mibot/vault/ConnectTargets$Svc;", "json", "", "hostPath", ImagesContract.URL, "matchScore", "", "domain", "hp", "owner", "services", "problems", "servicesJson", "recipesJson", "Svc", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectTargets {
    public static final int $stable = 0;
    public static final ConnectTargets INSTANCE = new ConnectTargets();

    /* JADX INFO: compiled from: ConnectTargets.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JI\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/mibot/vault/ConnectTargets$Svc;", "", "id", "", "domains", "", "urls", "", "packages", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getDomains", "()Ljava/util/List;", "getUrls", "()Ljava/util/Map;", "getPackages", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Svc {
        public static final int $stable = 8;
        private final List<String> domains;
        private final String id;
        private final List<String> packages;
        private final Map<String, String> urls;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Svc copy$default(Svc svc, String str, List list, Map map, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = svc.id;
            }
            if ((i & 2) != 0) {
                list = svc.domains;
            }
            if ((i & 4) != 0) {
                map = svc.urls;
            }
            if ((i & 8) != 0) {
                list2 = svc.packages;
            }
            return svc.copy(str, list, map, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<String> component2() {
            return this.domains;
        }

        public final Map<String, String> component3() {
            return this.urls;
        }

        public final List<String> component4() {
            return this.packages;
        }

        public final Svc copy(String id, List<String> domains, Map<String, String> urls, List<String> packages) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(domains, "domains");
            Intrinsics.checkNotNullParameter(urls, "urls");
            Intrinsics.checkNotNullParameter(packages, "packages");
            return new Svc(id, domains, urls, packages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Svc)) {
                return false;
            }
            Svc svc = (Svc) other;
            return Intrinsics.areEqual(this.id, svc.id) && Intrinsics.areEqual(this.domains, svc.domains) && Intrinsics.areEqual(this.urls, svc.urls) && Intrinsics.areEqual(this.packages, svc.packages);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.domains.hashCode()) * 31) + this.urls.hashCode()) * 31) + this.packages.hashCode();
        }

        public String toString() {
            return "Svc(id=" + this.id + ", domains=" + this.domains + ", urls=" + this.urls + ", packages=" + this.packages + ")";
        }

        public Svc(String id, List<String> domains, Map<String, String> urls, List<String> packages) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(domains, "domains");
            Intrinsics.checkNotNullParameter(urls, "urls");
            Intrinsics.checkNotNullParameter(packages, "packages");
            this.id = id;
            this.domains = domains;
            this.urls = urls;
            this.packages = packages;
        }

        public final List<String> getDomains() {
            return this.domains;
        }

        public final String getId() {
            return this.id;
        }

        public final List<String> getPackages() {
            return this.packages;
        }

        public final Map<String, String> getUrls() {
            return this.urls;
        }
    }

    private ConnectTargets() {
    }

    public final List<Svc> parseServices(String json) throws JSONException {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONArray arr = new JSONArray(json);
        char c = 0;
        Iterable $this$map$iv = RangesKt.until(0, arr.length());
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        Iterator<Integer> it = $this$mapTo$iv$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr.getJSONObject(item$iv$iv);
            LinkedHashMap urls = new LinkedHashMap();
            String[] strArr = new String[3];
            strArr[c] = ImagesContract.URL;
            strArr[1] = "keys";
            strArr[2] = "login";
            for (String k : CollectionsKt.listOf((Object[]) strArr)) {
                String it2 = o.optString(k);
                Intrinsics.checkNotNull(it2);
                if (StringsKt.isBlank(it2)) {
                    it2 = null;
                }
                if (it2 != null) {
                    urls.put(k, it2);
                }
            }
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            List<String> services$lambda$6$strs = parseServices$lambda$6$strs(o, "domains");
            LinkedHashMap linkedHashMap = urls;
            JSONArray a = o.optJSONArray("packages");
            if (a != null) {
                Iterable $this$map$iv2 = RangesKt.until(0, a.length());
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                Iterator<Integer> it3 = $this$map$iv2.iterator();
                while (it3.hasNext()) {
                    int item$iv$iv2 = ((IntIterator) it3).nextInt();
                    destination$iv$iv2.add(a.optString(item$iv$iv2));
                }
                listEmptyList = (List) destination$iv$iv2;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            destination$iv$iv.add(new Svc(string, services$lambda$6$strs, linkedHashMap, listEmptyList));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            arr = arr;
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
            c = 0;
        }
        return (List) destination$iv$iv;
    }

    private static final List<String> parseServices$lambda$6$strs(JSONObject o, String k) {
        JSONArray a = o.optJSONArray(k);
        if (a == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            String strOptString = a.optString(item$iv$iv);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = strOptString.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        return (List) destination$iv$iv;
    }

    public final String hostPath(String url) {
        Object objM13175constructorimpl;
        String host;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConnectTargets connectTargets = this;
            URI u = new URI(StringsKt.trim((CharSequence) url).toString());
            String host2 = u.getHost();
            if (host2 != null) {
                String lowerCase = host2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null && (host = StringsKt.removePrefix(lowerCase, (CharSequence) "www.")) != null) {
                    String rawPath = u.getRawPath();
                    if (rawPath == null) {
                        rawPath = "";
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(host + rawPath);
                    return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final int matchScore(String domain, String hp) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(hp, "hp");
        String lowerCase = domain.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String d = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        String host = StringsKt.substringBefore$default(hp, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (StringsKt.contains$default((CharSequence) d, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            if (Intrinsics.areEqual(hp, d) || StringsKt.startsWith$default(hp, d + "/", false, 2, (Object) null) || StringsKt.startsWith$default(hp, d + "?", false, 2, (Object) null)) {
                return d.length();
            }
            return -1;
        }
        if (Intrinsics.areEqual(host, d) || StringsKt.endsWith$default(host, "." + d, false, 2, (Object) null)) {
            return d.length();
        }
        return -1;
    }

    public final String owner(String url, List<Svc> services) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(services, "services");
        String hp = hostPath(url);
        if (hp == null) {
            return null;
        }
        int best = -1;
        String bestId = null;
        boolean tie = false;
        for (Svc s : services) {
            for (String d : s.getDomains()) {
                int sc = matchScore(d, hp);
                if (sc > best) {
                    best = sc;
                    bestId = s.getId();
                    tie = false;
                } else if (sc == best && sc >= 0 && !Intrinsics.areEqual(bestId, s.getId())) {
                    tie = true;
                }
            }
        }
        if (best < 0 || tie) {
            return null;
        }
        return bestId;
    }

    public final List<String> problems(String servicesJson, String recipesJson) throws JSONException {
        String str;
        Object next;
        Object objM13175constructorimpl;
        Svc svcCopy$default;
        JSONArray a;
        Object answer$iv$iv$iv;
        Object answer$iv$iv$iv2;
        ConnectTargets connectTargets = this;
        Intrinsics.checkNotNullParameter(servicesJson, "servicesJson");
        List<Svc> services = parseServices(servicesJson);
        List out = new ArrayList();
        List<Svc> $this$map$iv = services;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((Svc) item$iv$iv).getId());
        }
        List ids = (List) destination$iv$iv;
        Map $this$filterTo$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : ids) {
            String str2 = (String) element$iv$iv;
            Object value$iv$iv$iv = $this$filterTo$iv$iv.get(str2);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                $this$filterTo$iv$iv.put(str2, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            ((List) answer$iv$iv$iv2).add(element$iv$iv);
        }
        Map destination$iv$iv2 = new LinkedHashMap();
        for (Map.Entry element$iv$iv2 : $this$filterTo$iv$iv.entrySet()) {
            if (((List) element$iv$iv2.getValue()).size() > 1) {
                destination$iv$iv2.put(element$iv$iv2.getKey(), element$iv$iv2.getValue());
            }
        }
        Iterator it = destination$iv$iv2.keySet().iterator();
        while (it.hasNext()) {
            out.add("duplicate service id " + ((String) it.next()));
        }
        Iterator<Svc> it2 = services.iterator();
        while (true) {
            str = "nobody";
            Object obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Svc s = it2.next();
            for (Map.Entry<String, String> entry : s.getUrls().entrySet()) {
                String k = entry.getKey();
                String u = entry.getValue();
                it2 = it2;
                ids = ids;
                if (StringsKt.startsWith$default(u, "https://", false, 2, obj)) {
                    String own = connectTargets.owner(u, services);
                    if (!Intrinsics.areEqual(own, s.getId())) {
                        out.add(s.getId() + "." + k + " (" + u + ") belongs to " + (own == null ? "nobody" : own));
                    }
                    obj = null;
                } else {
                    out.add(s.getId() + "." + k + " is not https: " + u);
                }
            }
        }
        List<Svc> list$iv$iv = services;
        int $i$f$flatMap = 0;
        Collection destination$iv$iv3 = new ArrayList();
        Iterable<Svc> $this$flatMapTo$iv$iv = list$iv$iv;
        for (Svc s2 : $this$flatMapTo$iv$iv) {
            Iterable $this$flatMap$iv = list$iv$iv;
            Iterable $this$map$iv2 = s2.getPackages();
            int $i$f$flatMap2 = $i$f$flatMap;
            Iterable $this$flatMapTo$iv$iv2 = $this$flatMapTo$iv$iv;
            String str3 = str;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv2;
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                destination$iv$iv4.add(TuplesKt.to((String) item$iv$iv2, s2.getId()));
                $this$map$iv2 = $this$map$iv2;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            CollectionsKt.addAll(destination$iv$iv3, (List) destination$iv$iv4);
            list$iv$iv = $this$flatMap$iv;
            $i$f$flatMap = $i$f$flatMap2;
            $this$flatMapTo$iv$iv = $this$flatMapTo$iv$iv2;
            str = str3;
        }
        String str4 = str;
        Iterable $this$groupBy$iv = (List) destination$iv$iv3;
        Map destination$iv$iv5 = new LinkedHashMap();
        for (Object element$iv$iv3 : $this$groupBy$iv) {
            String str5 = (String) ((Pair) element$iv$iv3).getFirst();
            Object value$iv$iv$iv2 = destination$iv$iv5.get(str5);
            if (value$iv$iv$iv2 == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv5.put(str5, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv2;
            }
            ((List) answer$iv$iv$iv).add(element$iv$iv3);
            $this$groupBy$iv = $this$groupBy$iv;
        }
        Map $this$filter$iv = destination$iv$iv5;
        int $i$f$filter = 0;
        Map destination$iv$iv6 = new LinkedHashMap();
        Map $this$filterTo$iv$iv2 = $this$filter$iv;
        int $i$f$filterTo = 0;
        for (Map.Entry element$iv$iv4 : $this$filterTo$iv$iv2.entrySet()) {
            $this$filter$iv = $this$filter$iv;
            Iterable $this$map$iv3 = (Iterable) element$iv$iv4.getValue();
            $i$f$filter = $i$f$filter;
            $this$filterTo$iv$iv2 = $this$filterTo$iv$iv2;
            $i$f$filterTo = $i$f$filterTo;
            int $i$f$filterTo2 = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
            Collection destination$iv$iv7 = new ArrayList($i$f$filterTo2);
            for (Object item$iv$iv3 : $this$map$iv3) {
                destination$iv$iv7.add((String) ((Pair) item$iv$iv3).getSecond());
                $this$map$iv3 = $this$map$iv3;
            }
            if (CollectionsKt.distinct((List) destination$iv$iv7).size() > 1) {
                destination$iv$iv6.put(element$iv$iv4.getKey(), element$iv$iv4.getValue());
            }
        }
        Map $this$forEach$iv = destination$iv$iv6;
        int $i$f$forEach = 0;
        Iterator it3 = $this$forEach$iv.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry element$iv = (Map.Entry) it3.next();
            String pkg = (String) element$iv.getKey();
            Iterable l = (List) element$iv.getValue();
            List list = out;
            Iterable $this$map$iv4 = l;
            Map $this$forEach$iv2 = $this$forEach$iv;
            int $i$f$forEach2 = $i$f$forEach;
            Iterator it4 = it3;
            Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
            Iterable $this$mapTo$iv$iv2 = $this$map$iv4;
            for (Object item$iv$iv4 : $this$mapTo$iv$iv2) {
                destination$iv$iv8.add((String) ((Pair) item$iv$iv4).getSecond());
                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
            }
            list.add("package " + pkg + " claimed by " + CollectionsKt.distinct((List) destination$iv$iv8));
            $this$forEach$iv = $this$forEach$iv2;
            $i$f$forEach = $i$f$forEach2;
            it3 = it4;
        }
        if (recipesJson != null) {
            JSONObject root = new JSONObject(recipesJson);
            if (root.optInt("version", 0) < 1) {
                out.add("key_recipes.json needs version >= 1");
            }
            JSONObject jSONObjectOptJSONObject = root.optJSONObject("recipes");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONObject recipes = jSONObjectOptJSONObject;
            List<Svc> $this$map$iv5 = services;
            int $i$f$map = 0;
            Collection destination$iv$iv9 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
            Iterable $this$mapTo$iv$iv3 = $this$map$iv5;
            int $i$f$mapTo = 0;
            for (Object item$iv$iv5 : $this$mapTo$iv$iv3) {
                Svc sv = (Svc) item$iv$iv5;
                Iterable $this$map$iv6 = $this$map$iv5;
                JSONObject jSONObjectOptJSONObject2 = recipes.optJSONObject(sv.getId());
                if (jSONObjectOptJSONObject2 == null || (a = jSONObjectOptJSONObject2.optJSONArray("hosts")) == null) {
                    svcCopy$default = sv;
                } else {
                    List<String> domains = sv.getDomains();
                    root = root;
                    $i$f$map = $i$f$map;
                    Iterable $this$map$iv7 = RangesKt.until(0, a.length());
                    $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
                    $i$f$mapTo = $i$f$mapTo;
                    int $i$f$mapTo2 = CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10);
                    Collection destination$iv$iv10 = new ArrayList($i$f$mapTo2);
                    Iterator<Integer> it5 = $this$map$iv7.iterator();
                    while (it5.hasNext()) {
                        int item$iv$iv6 = ((IntIterator) it5).nextInt();
                        Iterable $this$map$iv8 = $this$map$iv7;
                        String strOptString = a.optString(item$iv$iv6);
                        JSONArray a2 = a;
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        destination$iv$iv10.add(lowerCase);
                        $this$map$iv7 = $this$map$iv8;
                        a = a2;
                    }
                    Iterable $this$filter$iv2 = (List) destination$iv$iv10;
                    Collection destination$iv$iv11 = new ArrayList();
                    for (Object element$iv$iv5 : $this$filter$iv2) {
                        Iterable $this$filter$iv3 = $this$filter$iv2;
                        if (!StringsKt.isBlank((String) element$iv$iv5)) {
                            destination$iv$iv11.add(element$iv$iv5);
                        }
                        $this$filter$iv2 = $this$filter$iv3;
                    }
                    svcCopy$default = Svc.copy$default(sv, null, CollectionsKt.distinct(CollectionsKt.plus((Collection) domains, destination$iv$iv11)), null, null, 13, null);
                }
                destination$iv$iv9.add(svcCopy$default);
                $i$f$mapTo = $i$f$mapTo;
                $this$map$iv5 = $this$map$iv6;
                root = root;
                $i$f$map = $i$f$map;
                $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3;
            }
            List withHosts = (List) destination$iv$iv9;
            Iterator<String> itKeys = recipes.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String id = itKeys.next();
                JSONObject r = recipes.getJSONObject(id);
                Iterator<T> it6 = services.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (!Intrinsics.areEqual(((Svc) next).getId(), id));
                Svc svc = (Svc) next;
                if (svc == null) {
                    out.add("recipe " + id + " has no service");
                } else {
                    if (r.optInt("v", 0) < 1) {
                        out.add("recipe " + id + " needs v >= 1");
                    }
                    Iterator it7 = CollectionsKt.listOf((Object[]) new String[]{RootControl.KEY_START, "login"}).iterator();
                    while (it7.hasNext()) {
                        String k2 = (String) it7.next();
                        String it8 = r.optString(k2);
                        Intrinsics.checkNotNull(it8);
                        if (StringsKt.isBlank(it8)) {
                            it8 = null;
                        }
                        if (it8 != null) {
                            String u2 = it8;
                            Iterator it9 = it7;
                            String own2 = connectTargets.owner(u2, withHosts);
                            if (Intrinsics.areEqual(own2, id)) {
                                connectTargets = this;
                                it7 = it9;
                            } else {
                                List list2 = out;
                                if (own2 == null) {
                                    own2 = str4;
                                }
                                list2.add("recipe " + id + "." + k2 + " (" + u2 + ") belongs to " + own2);
                                connectTargets = this;
                                it7 = it9;
                                withHosts = withHosts;
                            }
                        }
                    }
                    List withHosts2 = withHosts;
                    String it10 = r.optString("keyRegex");
                    Intrinsics.checkNotNull(it10);
                    if (StringsKt.isBlank(it10)) {
                        it10 = null;
                    }
                    if (it10 != null) {
                        String rx = it10;
                        ConnectTargets connectTargets2 = INSTANCE;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(new Regex(rx));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                            out.add("recipe " + id + " keyRegex invalid");
                        }
                        Result.m13174boximpl(objM13175constructorimpl);
                    }
                    connectTargets = this;
                    withHosts = withHosts2;
                }
            }
        }
        return out;
    }
}
