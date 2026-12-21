package com.openminis.app.mibot.vault;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.web.WebToolKt;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0002J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\u001c\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\u0019\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/RecipeMerge;", "", "<init>", "()V", "merge", "Lorg/json/JSONObject;", "defaults", "recipe", "svc", "Lcom/openminis/app/mibot/vault/RecipeMerge$Svc;", "NEVER", "", "contains", "", "a", "Lorg/json/JSONArray;", "v", "deriveMatch", ImagesContract.URL, "ownHost", "host", "hosts", "", "merged", "problems", "recipesJson", "Svc", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecipeMerge {
    public static final int $stable = 0;
    public static final RecipeMerge INSTANCE = new RecipeMerge();
    public static final String NEVER = "(?!x)x";

    private RecipeMerge() {
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/RecipeMerge$Svc;", "", "id", "", "domains", "", "keyRegex", "webStart", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDomains", "()Ljava/util/List;", "getKeyRegex", "getWebStart", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Svc {
        public static final int $stable = 8;
        private final List<String> domains;
        private final String id;
        private final String keyRegex;
        private final String webStart;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Svc copy$default(Svc svc, String str, List list, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = svc.id;
            }
            if ((i & 2) != 0) {
                list = svc.domains;
            }
            if ((i & 4) != 0) {
                str2 = svc.keyRegex;
            }
            if ((i & 8) != 0) {
                str3 = svc.webStart;
            }
            return svc.copy(str, list, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<String> component2() {
            return this.domains;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKeyRegex() {
            return this.keyRegex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getWebStart() {
            return this.webStart;
        }

        public final Svc copy(String id, List<String> domains, String keyRegex, String webStart) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(domains, "domains");
            Intrinsics.checkNotNullParameter(webStart, "webStart");
            return new Svc(id, domains, keyRegex, webStart);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Svc)) {
                return false;
            }
            Svc svc = (Svc) other;
            return Intrinsics.areEqual(this.id, svc.id) && Intrinsics.areEqual(this.domains, svc.domains) && Intrinsics.areEqual(this.keyRegex, svc.keyRegex) && Intrinsics.areEqual(this.webStart, svc.webStart);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.domains.hashCode()) * 31) + (this.keyRegex == null ? 0 : this.keyRegex.hashCode())) * 31) + this.webStart.hashCode();
        }

        public String toString() {
            return "Svc(id=" + this.id + ", domains=" + this.domains + ", keyRegex=" + this.keyRegex + ", webStart=" + this.webStart + ")";
        }

        public Svc(String id, List<String> domains, String keyRegex, String webStart) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(domains, "domains");
            Intrinsics.checkNotNullParameter(webStart, "webStart");
            this.id = id;
            this.domains = domains;
            this.keyRegex = keyRegex;
            this.webStart = webStart;
        }

        public final List<String> getDomains() {
            return this.domains;
        }

        public final String getId() {
            return this.id;
        }

        public final String getKeyRegex() {
            return this.keyRegex;
        }

        public final String getWebStart() {
            return this.webStart;
        }
    }

    public final JSONObject merge(JSONObject defaults, JSONObject recipe, Svc svc) {
        Intrinsics.checkNotNullParameter(defaults, "defaults");
        Intrinsics.checkNotNullParameter(recipe, "recipe");
        Intrinsics.checkNotNullParameter(svc, "svc");
        JSONObject merged = new JSONObject(defaults.toString());
        Iterator<String> itKeys = recipe.keys();
        while (itKeys.hasNext()) {
            String k = itKeys.next();
            Object v = recipe.get(k);
            JSONArray d = merged.optJSONArray(k);
            if (!(v instanceof JSONArray) || d == null || Intrinsics.areEqual(k, "hosts")) {
                merged.put(k, v);
            } else {
                JSONArray out = new JSONArray();
                int length = ((JSONArray) v).length();
                for (int i = 0; i < length; i++) {
                    out.put(((JSONArray) v).get(i));
                }
                int length2 = d.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    Object obj = d.get(i2);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    if (!contains(out, obj)) {
                        out.put(d.get(i2));
                    }
                }
                merged.put(k, out);
            }
        }
        String strOptString = recipe.optString(RootControl.KEY_START);
        if (StringsKt.isBlank(strOptString)) {
            strOptString = svc.getWebStart();
        }
        String start = strOptString;
        merged.put(RootControl.KEY_START, start);
        String strOptString2 = recipe.optString("keyRegex");
        if (StringsKt.isBlank(strOptString2)) {
            String keyRegex = svc.getKeyRegex();
            if (keyRegex == null) {
                keyRegex = NEVER;
            }
            strOptString2 = keyRegex;
        }
        merged.put("keyRegex", strOptString2);
        LinkedHashSet hosts = new LinkedHashSet();
        Iterable $this$forEach$iv = svc.getDomains();
        for (Object element$iv : $this$forEach$iv) {
            String lowerCase = ((String) element$iv).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            hosts.add(lowerCase);
        }
        JSONArray a = recipe.optJSONArray("hosts");
        if (a != null) {
            int length3 = a.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String it = a.optString(i3);
                Intrinsics.checkNotNull(it);
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it != null) {
                    String lowerCase2 = it.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    hosts.add(lowerCase2);
                }
            }
        }
        merged.put("hosts", new JSONArray((Collection) CollectionsKt.toList(hosts)));
        String strOptString3 = recipe.optString("keysMatch");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        if (StringsKt.isBlank(strOptString3)) {
            Intrinsics.checkNotNull(start);
            merged.put("keysMatch", deriveMatch(start));
        }
        return merged;
    }

    private final boolean contains(JSONArray a, Object v) {
        int length = a.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(a.get(i), v)) {
                return true;
            }
        }
        return false;
    }

    public final String deriveMatch(String url) {
        Object objM13175constructorimpl;
        Object element$iv;
        List listSplit$default;
        String str;
        String it;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            RecipeMerge recipeMerge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        URI u = (URI) objM13175constructorimpl;
        if (u == null) {
            return ".*";
        }
        String rawPath = u.getRawPath();
        if (rawPath == null) {
            rawPath = "";
        }
        List $this$lastOrNull$iv = StringsKt.split$default((CharSequence) rawPath, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        do {
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
        } while (StringsKt.isBlank((String) element$iv));
        String str3 = (String) element$iv;
        if (str3 == null) {
            String rawQuery = u.getRawQuery();
            if (rawQuery != null && (listSplit$default = StringsKt.split$default((CharSequence) rawQuery, new char[]{Typography.amp}, false, 0, 6, (Object) null)) != null && (str = (String) CollectionsKt.firstOrNull(listSplit$default)) != null && (it = StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null)) != null && !StringsKt.isBlank(it)) {
                str2 = it;
            }
            if (str2 == null) {
                return ".*";
            }
            str3 = str2;
        }
        String seg = str3;
        StringBuilder sb = new StringBuilder();
        int length = seg.length();
        for (int i = 0; i < length; i++) {
            char ch = seg.charAt(i);
            if (ch == '-' || ch == '_') {
                sb.append(".?");
            } else if (Character.isLetterOrDigit(ch)) {
                sb.append(ch);
            } else {
                sb.append('\\').append(ch);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:? A[LOOP:0: B:8:0x0039->B:29:?, LOOP_END, SYNTHETIC] */
    public final boolean ownHost(String host, List<String> hosts) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String h = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        List<String> $this$any$iv = hosts;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String e = (String) element$iv;
            String lowerCase2 = e.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String hh = StringsKt.removePrefix(StringsKt.substringBefore$default(lowerCase2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (CharSequence) "www.");
            if (StringsKt.isBlank(hh)) {
                z = false;
            } else {
                if (!Intrinsics.areEqual(h, hh)) {
                    z = false;
                    if (StringsKt.endsWith$default(h, "." + hh, false, 2, (Object) null)) {
                    }
                    if (z2) {
                        return true;
                    }
                }
                z2 = true;
                if (z2) {
                    return true;
                }
            }
            z2 = z;
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final List<String> hosts(JSONObject merged) {
        Intrinsics.checkNotNullParameter(merged, "merged");
        JSONArray a = merged.optJSONArray("hosts");
        if (a == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = RangesKt.until(0, a.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(a.optString(item$iv$iv));
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ee A[PHI: r16 r18
      0x02ee: PHI (r16v5 int) = (r16v3 int), (r16v6 int), (r16v7 int), (r16v9 int) binds: [B:103:0x02ea, B:101:0x02e7, B:98:0x02da, B:65:0x01be] A[DONT_GENERATE, DONT_INLINE]
      0x02ee: PHI (r18v2 'root' org.json.JSONObject) = 
      (r18v0 'root' org.json.JSONObject)
      (r18v3 'root' org.json.JSONObject)
      (r18v4 'root' org.json.JSONObject)
      (r18v7 'root' org.json.JSONObject)
     binds: [B:103:0x02ea, B:101:0x02e7, B:98:0x02da, B:65:0x01be] A[DONT_GENERATE, DONT_INLINE]] */
    public final List<String> problems(String recipesJson) throws JSONException {
        Object objM13175constructorimpl;
        int i;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Intrinsics.checkNotNullParameter(recipesJson, "recipesJson");
        List out = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            RecipeMerge recipeMerge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(recipesJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            return CollectionsKt.listOf("invalid JSON");
        }
        JSONObject root = (JSONObject) objM13175constructorimpl;
        int i2 = 1;
        if (root.optInt("version") < 1) {
            out.add("version < 1");
        }
        JSONObject recipes = root.optJSONObject("recipes");
        if (recipes == null) {
            return CollectionsKt.plus((Collection<? extends String>) out, "no recipes");
        }
        Iterator<String> itKeys = recipes.keys();
        while (itKeys.hasNext()) {
            String id = itKeys.next();
            JSONObject r = recipes.getJSONObject(id);
            if (r.optInt("v") < i2) {
                out.add(id + ": v < 1");
            }
            String start = r.optString(RootControl.KEY_START);
            Intrinsics.checkNotNull(start);
            int i3 = 2;
            if (!StringsKt.isBlank(start) && !StringsKt.startsWith$default(start, "https://", false, 2, (Object) null)) {
                out.add(id + ": start not https");
            }
            String it = r.optString("keyRegex");
            Intrinsics.checkNotNull(it);
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                String rx = it;
                RecipeMerge recipeMerge2 = INSTANCE;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(new Regex(rx));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                    out.add(id + ": keyRegex invalid");
                }
            }
            String it2 = r.optString("keysMatch");
            Intrinsics.checkNotNull(it2);
            if (StringsKt.isBlank(it2)) {
                it2 = null;
            }
            if (it2 != null) {
                String rx2 = it2;
                RecipeMerge recipeMerge3 = INSTANCE;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(new Regex(rx2));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                    out.add(id + ": keysMatch invalid");
                }
            }
            String h = r.optString("handoff");
            Intrinsics.checkNotNull(h);
            if (!StringsKt.isBlank(h) && !Intrinsics.areEqual(h, "customtab")) {
                out.add(id + ": unknown handoff " + h);
            }
            String fl = r.optString("flow");
            if (fl != null) {
                switch (fl.hashCode()) {
                    case 0:
                        root = root;
                        i2 = 1;
                        if (!fl.equals("")) {
                            out.add(id + ": unknown flow " + fl);
                        }
                        break;
                    case 117588:
                        root = root;
                        i2 = 1;
                        if (!fl.equals(WebToolKt.WEB)) {
                            out.add(id + ": unknown flow " + fl);
                        }
                        break;
                    case 1122613317:
                        if (fl.equals("oauth_pkce")) {
                            i2 = 1;
                            for (String k : CollectionsKt.listOf((Object[]) new String[]{"authUrl", "exchangeUrl"})) {
                                String strOptString = r.optString(k);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                JSONObject root2 = root;
                                if (!StringsKt.startsWith$default(strOptString, "https://", false, i3, (Object) null)) {
                                    out.add(id + ": oauth_pkce needs https " + k);
                                }
                                root = root2;
                                i3 = 2;
                            }
                            root = root;
                            JSONArray cbs = r.optJSONArray("callbacks");
                            if (cbs == null || cbs.length() == 0) {
                                out.add(id + ": oauth_pkce needs callbacks");
                            } else {
                                int length = cbs.length();
                                for (int i4 = 0; i4 < length; i4++) {
                                    if (!Pkce.INSTANCE.getCALLBACK_KINDS().contains(cbs.optString(i4))) {
                                        out.add(id + ": unknown callback " + cbs.optString(i4));
                                    }
                                }
                            }
                            String dl = r.optString("deepLink");
                            Intrinsics.checkNotNull(dl);
                            if (StringsKt.isBlank(dl)) {
                                dl = null;
                            }
                            if (dl != null && (!new Regex("^[a-z][a-z0-9+.-]*://[a-z0-9.-]+(/.*)?$").matches(dl) || StringsKt.startsWith$default(dl, ProxyConfig.MATCH_HTTP, false, 2, (Object) null))) {
                                out.add(id + ": bad deepLink " + dl);
                            }
                        } else {
                            root = root;
                            i2 = 1;
                            out.add(id + ": unknown flow " + fl);
                        }
                        break;
                    default:
                        root = root;
                        i2 = 1;
                        out.add(id + ": unknown flow " + fl);
                        break;
                }
            } else {
                root = root;
                i2 = 1;
                out.add(id + ": unknown flow " + fl);
            }
            JSONArray jSONArrayOptJSONArray = r.optJSONArray("precheck");
            if (jSONArrayOptJSONArray != null) {
                JSONArray a = jSONArrayOptJSONArray;
                int length2 = a.length();
                int i5 = 0;
                while (i5 < length2) {
                    JSONObject pc = a.optJSONObject(i5);
                    if (pc != null) {
                        String strOptString2 = pc.optString("rx");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        if (!StringsKt.isBlank(strOptString2)) {
                            RecipeMerge recipeMerge4 = INSTANCE;
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                a = a;
                                try {
                                    String strOptString3 = pc.optString("rx");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(new Regex(strOptString3));
                                } catch (Throwable th4) {
                                    th = th4;
                                    Result.Companion companion8 = Result.INSTANCE;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                a = a;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                out.add(id + ": precheck[" + i5 + "] rx invalid");
                            }
                            String v = pc.optString("view", "assist");
                            if (!Intrinsics.areEqual(v, "assist") && !Intrinsics.areEqual(v, "verify")) {
                                out.add(id + ": precheck[" + i5 + "] unknown view " + v);
                            }
                        }
                        i5++;
                        a = a;
                    }
                    out.add(id + ": precheck[" + i5 + "] needs rx");
                    i5++;
                    a = a;
                }
            }
            JSONArray a2 = r.optJSONArray("hosts");
            if (a2 != null) {
                int i6 = 0;
                int i7 = 0;
                int length3 = a2.length();
                while (i7 < length3) {
                    String hh = a2.optString(i7);
                    Intrinsics.checkNotNull(hh);
                    if (StringsKt.isBlank(hh)) {
                        i = i6;
                    } else {
                        i = i6;
                        if (!StringsKt.contains$default((CharSequence) hh, (CharSequence) "://", false, 2, (Object) null)) {
                            String lowerCase = hh.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (!Intrinsics.areEqual(hh, lowerCase)) {
                            }
                        }
                        i7++;
                        i6 = i;
                    }
                    out.add(id + ": bad host '" + hh + "'");
                    i7++;
                    i6 = i;
                }
            }
        }
        return out;
    }
}
