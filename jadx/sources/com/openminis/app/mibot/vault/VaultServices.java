package com.openminis.app.mibot.vault;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.mibot.module.ModuleCapability;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultServices.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u000212B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cJ\"\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00052\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0005J\u001d\u0010\"\u001a\n $*\u0004\u0018\u00010#0#2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070'2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010(\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020+2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010-\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010.\u001a\u00020+J\u000e\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007R)\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR)\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultServices;", "", "<init>", "()V", "categories", "", "Lkotlin/Triple;", "", "getCategories", "()Ljava/util/List;", "addCategories", "", "Lkotlin/Pair;", "getAddCategories", "()Ljava/util/Map;", "catOfLegacy", "category", "legacyCategory", "cat", "cache", "Lcom/openminis/app/mibot/vault/VaultService;", "all", "ctx", "Landroid/content/Context;", "get", "id", "serviceOf", "e", "Lcom/openminis/app/mibot/vault/VaultEntry;", "health", "Lcom/openminis/app/mibot/vault/VaultServices$Health;", "groups", "Lcom/openminis/app/mibot/vault/VaultServices$Group;", "entries", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "ignored", "", "setIgnored", "", "ignore", "", "masked", "setMasked", "v", "mask", "s", "Health", "Group", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultServices {
    private static volatile List<VaultService> cache;
    public static final VaultServices INSTANCE = new VaultServices();
    private static final List<Triple<String, String, String>> categories = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(FolderEntity.ORIGIN_AI, "AI 服务商", "AI providers"), new Triple(ModuleCapability.MAIL, "邮箱", "Email"), new Triple("dev", "开发与服务器", "Dev & servers"), new Triple(NotificationCompat.CATEGORY_SOCIAL, "社交与资讯", "Social & news"), new Triple("finance", "金融与加密", "Finance & crypto"), new Triple("office", "效率与办公", "Productivity"), new Triple("other", "其他", "Other")});
    private static final Map<String, Pair<String, String>> addCategories = MapsKt.mapOf(TuplesKt.to(FolderEntity.ORIGIN_AI, TuplesKt.to("AI 模型", "AI models")), TuplesKt.to(ModuleCapability.MAIL, TuplesKt.to("邮箱", "Email")), TuplesKt.to("dev", TuplesKt.to("开发与服务器", "Dev & servers")), TuplesKt.to("office", TuplesKt.to("效率与办公", "Productivity")), TuplesKt.to("finance", TuplesKt.to("金融与加密", "Finance & crypto")), TuplesKt.to(NotificationCompat.CATEGORY_SOCIAL, TuplesKt.to("社交与消息", "Social & messaging")), TuplesKt.to("other", TuplesKt.to("其他", "Other")));
    public static final int $stable = 8;

    private VaultServices() {
    }

    public final List<Triple<String, String, String>> getCategories() {
        return categories;
    }

    public final Map<String, Pair<String, String>> getAddCategories() {
        return addCategories;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x003d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x005e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[ORIG_RETURN, RETURN] */
    public final String catOfLegacy(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        switch (category) {
            case "Social":
            case "社交":
                return NotificationCompat.CATEGORY_SOCIAL;
            case "邮箱":
                return ModuleCapability.MAIL;
            case "AI 服务":
                return FolderEntity.ORIGIN_AI;
            case "Email":
                return ModuleCapability.MAIL;
            case "云服务器":
            case "Cloud servers":
                return "dev";
            case "AI services":
                return FolderEntity.ORIGIN_AI;
            default:
                return "other";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[ORIG_RETURN, RETURN] */
    public final String legacyCategory(String cat) {
        Intrinsics.checkNotNullParameter(cat, "cat");
        switch (cat) {
            case "social":
                return "社交";
            case "ai":
                return "AI 服务";
            case "dev":
                return "云服务器";
            case "mail":
                return "邮箱";
            default:
                return "其他";
        }
    }

    public final List<VaultService> all(Context ctx) {
        Object objM13175constructorimpl;
        String strOptStringOrNull;
        String str;
        String str2 = "optString(...)";
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<VaultService> list = cache;
        if (list != null) {
            return list;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultServices $this$all_u24lambda_u246 = this;
            int i = 0;
            InputStream inputStreamOpen = ctx.getApplicationContext().getAssets().open("mibot/services.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader it = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(it, null);
                JSONArray arr = new JSONArray(text);
                Iterable $this$map$iv = RangesKt.until(0, arr.length());
                int $i$f$map = 0;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it2 = $this$map$iv.iterator();
                while (it2.hasNext()) {
                    int item$iv$iv = ((IntIterator) it2).nextInt();
                    JSONObject o = arr.getJSONObject(item$iv$iv);
                    VaultServices $this$all_u24lambda_u247 = $this$all_u24lambda_u246;
                    String string = o.getString("id");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME);
                    Intrinsics.checkNotNullExpressionValue(strOptString, str2);
                    int i2 = i;
                    String strOptString2 = o.optString("sub");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, str2);
                    JSONArray arr2 = arr;
                    String strOptString3 = o.optString("cat", "other");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, str2);
                    List<String> listAll$lambda$6$lambda$5$strs = all$lambda$6$lambda$5$strs(o, "domains");
                    List<String> listAll$lambda$6$lambda$5$strs2 = all$lambda$6$lambda$5$strs(o, "packages");
                    Iterable $this$map$iv2 = $this$map$iv;
                    String strOptString4 = o.optString("auth", WebToolKt.WEB);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, str2);
                    String strOptString5 = o.optString(ImagesContract.URL);
                    Intrinsics.checkNotNullExpressionValue(strOptString5, str2);
                    Intrinsics.checkNotNull(o);
                    String str3 = str2;
                    String strOptStringOrNull2 = VaultModelKt.optStringOrNull(o, "manifest");
                    String strOptStringOrNull3 = VaultModelKt.optStringOrNull(o, "free");
                    String strOptStringOrNull4 = VaultModelKt.optStringOrNull(o, "keyRegex");
                    String strOptStringOrNull5 = VaultModelKt.optStringOrNull(o, "logo");
                    String strOptStringOrNull6 = VaultModelKt.optStringOrNull(o, "color");
                    int $i$f$map2 = $i$f$map;
                    boolean zOptBoolean = o.optBoolean("freeModels", false);
                    String strOptStringOrNull7 = VaultModelKt.optStringOrNull(o, "keys");
                    String strOptStringOrNull8 = VaultModelKt.optStringOrNull(o, "login");
                    JSONObject jSONObjectOptJSONObject = o.optJSONObject(KnowledgeIndex.APP);
                    String strOptStringOrNull9 = jSONObjectOptJSONObject != null ? VaultModelKt.optStringOrNull(jSONObjectOptJSONObject, HintConstants.AUTOFILL_HINT_NAME) : null;
                    JSONObject jSONObjectOptJSONObject2 = o.optJSONObject("probe");
                    String strOptStringOrNull10 = jSONObjectOptJSONObject2 != null ? VaultModelKt.optStringOrNull(jSONObjectOptJSONObject2, ImagesContract.URL) : null;
                    JSONObject jSONObjectOptJSONObject3 = o.optJSONObject("probe");
                    if (jSONObjectOptJSONObject3 == null || (strOptStringOrNull = VaultModelKt.optStringOrNull(jSONObjectOptJSONObject3, "header")) == null) {
                        strOptStringOrNull = HttpHeaders.AUTHORIZATION;
                    }
                    String str4 = strOptStringOrNull;
                    JSONObject it3 = o.optJSONObject("probe");
                    if (it3 != null) {
                        String strOptString6 = it3.has("prefix") ? it3.optString("prefix") : null;
                        str = strOptString6 == null ? "Bearer " : strOptString6;
                    }
                    destination$iv$iv.add(new VaultService(string, strOptString, strOptString2, strOptString3, listAll$lambda$6$lambda$5$strs, listAll$lambda$6$lambda$5$strs2, strOptString4, strOptString5, strOptStringOrNull2, strOptStringOrNull3, strOptStringOrNull4, strOptStringOrNull5, strOptStringOrNull6, zOptBoolean, strOptStringOrNull7, strOptStringOrNull8, strOptStringOrNull9, strOptStringOrNull10, str4, str));
                    i = i2;
                    $this$all_u24lambda_u246 = $this$all_u24lambda_u247;
                    arr = arr2;
                    $this$map$iv = $this$map$iv2;
                    str2 = str3;
                    $i$f$map = $i$f$map2;
                }
                objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(it, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List<VaultService> list2 = (List) objM13175constructorimpl;
        cache = list2;
        return list2;
    }

    private static final List<String> all$lambda$6$lambda$5$strs(JSONObject o, String k) {
        JSONArray a = o.optJSONArray(k);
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

    public final VaultService get(Context ctx, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (id == null) {
            return null;
        }
        Iterator<T> it = INSTANCE.all(ctx).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((VaultService) next).getId(), id));
        VaultService vaultService = (VaultService) next;
        if (vaultService != null) {
            return vaultService;
        }
        VaultService it2 = AutoKeyDemo.INSTANCE.getService();
        if (Intrinsics.areEqual(it2.getId(), id) && AutoKeyDemo.INSTANCE.getEnabled()) {
            return it2;
        }
        return null;
    }

    public final VaultService serviceOf(Context ctx, VaultEntry e) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(e, "e");
        VaultService vaultService = get(ctx, e.getServiceId());
        if (vaultService != null) {
            return vaultService;
        }
        Iterable $this$firstOrNull$iv = all(ctx);
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            VaultService it2 = (VaultService) element$iv;
            if (it2.matchesSite(e.getSite())) {
                return (VaultService) element$iv;
            }
        }
        element$iv = null;
        return (VaultService) element$iv;
    }

    /* JADX INFO: compiled from: VaultServices.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultServices$Health;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "WARN", "INVALID", "RENEW", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Health {
        OK,
        WARN,
        INVALID,
        RENEW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Health> getEntries() {
            return $ENTRIES;
        }
    }

    public final Health health(VaultEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        VaultStatus st = e.getStatus();
        String err = st != null ? st.getError() : null;
        if (err == null) {
            err = "";
        }
        if (!e.getHasSecret()) {
            return Health.WARN;
        }
        if (StringsKt.contains$default((CharSequence) err, (CharSequence) "HTTP 401", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) err, (CharSequence) "HTTP 403", false, 2, (Object) null)) {
            return Health.RENEW;
        }
        if ((err.length() > 0) && !Intrinsics.areEqual(err, "no status manifest")) {
            return Health.WARN;
        }
        if (!Intrinsics.areEqual(st != null ? st.getLastCheckinState() : null, "error")) {
            if (!Intrinsics.areEqual(st != null ? st.getLastCheckinState() : null, FolderEntity.ORIGIN_MANUAL)) {
                return Health.OK;
            }
        }
        return Health.WARN;
    }

    /* JADX INFO: compiled from: VaultServices.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JC\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010+\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0016HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006/"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultServices$Group;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/openminis/app/mibot/vault/VaultService;", "key", "", HintConstants.AUTOFILL_HINT_NAME, "cat", "entries", "", "Lcom/openminis/app/mibot/vault/VaultEntry;", "<init>", "(Lcom/openminis/app/mibot/vault/VaultService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getService", "()Lcom/openminis/app/mibot/vault/VaultService;", "getKey", "()Ljava/lang/String;", "getName", "getCat", "getEntries", "()Ljava/util/List;", "warn", "", "getWarn", "()I", "invalid", "getInvalid", "renew", "getRenew", "hasWebLogin", "", "getHasWebLogin", "()Z", "worst", "Lcom/openminis/app/mibot/vault/VaultServices$Health;", "getWorst", "()Lcom/openminis/app/mibot/vault/VaultServices$Health;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group {
        public static final int $stable = 8;
        private final String cat;
        private final List<VaultEntry> entries;
        private final String key;
        private final String name;
        private final VaultService service;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Group copy$default(Group group, VaultService vaultService, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                vaultService = group.service;
            }
            if ((i & 2) != 0) {
                str = group.key;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = group.name;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = group.cat;
            }
            String str6 = str3;
            if ((i & 16) != 0) {
                list = group.entries;
            }
            return group.copy(vaultService, str4, str5, str6, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VaultService getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCat() {
            return this.cat;
        }

        public final List<VaultEntry> component5() {
            return this.entries;
        }

        public final Group copy(VaultService service, String key, String name, String cat, List<VaultEntry> entries) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(cat, "cat");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new Group(service, key, name, cat, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.service, group.service) && Intrinsics.areEqual(this.key, group.key) && Intrinsics.areEqual(this.name, group.name) && Intrinsics.areEqual(this.cat, group.cat) && Intrinsics.areEqual(this.entries, group.entries);
        }

        public int hashCode() {
            return ((((((((this.service == null ? 0 : this.service.hashCode()) * 31) + this.key.hashCode()) * 31) + this.name.hashCode()) * 31) + this.cat.hashCode()) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "Group(service=" + this.service + ", key=" + this.key + ", name=" + this.name + ", cat=" + this.cat + ", entries=" + this.entries + ")";
        }

        public Group(VaultService service, String key, String name, String cat, List<VaultEntry> entries) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(cat, "cat");
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.service = service;
            this.key = key;
            this.name = name;
            this.cat = cat;
            this.entries = entries;
        }

        public final String getCat() {
            return this.cat;
        }

        public final List<VaultEntry> getEntries() {
            return this.entries;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final VaultService getService() {
            return this.service;
        }

        public final int getWarn() {
            Iterable $this$count$iv = this.entries;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                VaultEntry it = (VaultEntry) element$iv;
                if ((VaultServices.INSTANCE.health(it) == Health.WARN) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final int getInvalid() {
            Iterable $this$count$iv = this.entries;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                VaultEntry it = (VaultEntry) element$iv;
                if ((VaultServices.INSTANCE.health(it) == Health.INVALID) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final int getRenew() {
            Iterable $this$count$iv = this.entries;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                return 0;
            }
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                VaultEntry it = (VaultEntry) element$iv;
                if ((VaultServices.INSTANCE.health(it) == Health.RENEW) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return count$iv;
        }

        public final boolean getHasWebLogin() {
            Iterable $this$any$iv = this.entries;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                VaultEntry it = (VaultEntry) element$iv;
                if (Intrinsics.areEqual(it.getKind(), "cookie")) {
                    return true;
                }
            }
            return false;
        }

        public final Health getWorst() {
            if (getRenew() > 0) {
                return Health.RENEW;
            }
            if (getInvalid() > 0) {
                return Health.INVALID;
            }
            return getWarn() > 0 ? Health.WARN : Health.OK;
        }
    }

    public final List<Group> groups(Context ctx, List<VaultEntry> entries) {
        String site;
        String cat;
        String key;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Map byKey = new LinkedHashMap();
        HashMap svc = new HashMap();
        for (VaultEntry e : entries) {
            VaultService s = serviceOf(ctx, e);
            if (s == null || (key = s.getId()) == null) {
                String lowerCase = e.getSite().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                key = "site:" + lowerCase;
            }
            svc.put(key, s);
            Map $this$getOrPut$iv = byKey;
            Object value$iv = $this$getOrPut$iv.get(key);
            if (value$iv == null) {
                answer$iv = new ArrayList();
                $this$getOrPut$iv.put(key, answer$iv);
            } else {
                answer$iv = value$iv;
            }
            ((List) answer$iv).add(e);
        }
        Map $this$map$iv = byKey;
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
            String k = (String) item$iv$iv.getKey();
            List list = (List) item$iv$iv.getValue();
            VaultService s2 = (VaultService) svc.get(k);
            if (s2 == null || (site = s2.getName()) == null) {
                site = ((VaultEntry) CollectionsKt.first(list)).getSite();
            }
            destination$iv$iv.add(new Group(s2, k, site, (s2 == null || (cat = s2.getCat()) == null) ? INSTANCE.catOfLegacy(((VaultEntry) CollectionsKt.first(list)).getCategory()) : cat, list));
        }
        return (List) destination$iv$iv;
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("mibot_vault_services", 0);
    }

    public final Set<String> ignored(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Set<String> stringSet = prefs(ctx).getStringSet("ignored", SetsKt.emptySet());
        return stringSet == null ? SetsKt.emptySet() : stringSet;
    }

    public final void setIgnored(Context ctx, String id, boolean ignore) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Set<String> mutableSet = CollectionsKt.toMutableSet(ignored(ctx));
        if (ignore) {
            mutableSet.add(id);
        } else {
            mutableSet.remove(id);
        }
        prefs(ctx).edit().putStringSet("ignored", mutableSet).apply();
    }

    public final boolean masked(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).getBoolean("masked", true);
    }

    public final void setMasked(Context ctx, boolean v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().putBoolean("masked", v).apply();
    }

    public final String mask(String s) {
        String strTakeLast;
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(s, "s");
        if (StringsKt.isBlank(s)) {
            return s;
        }
        boolean z = false;
        if (StringsKt.contains$default((CharSequence) s, '@', false, 2, (Object) null)) {
            List listSplit$default = StringsKt.split$default((CharSequence) s, new char[]{'@'}, false, 2, 2, (Object) null);
            String u = (String) listSplit$default.get(0);
            String d = (String) listSplit$default.get(1);
            String dn = StringsKt.substringBeforeLast$default(d, '.', (String) null, 2, (Object) null);
            String tld = StringsKt.substringAfterLast(d, '.', "");
            return StringsKt.take(u, 2) + "***@" + StringsKt.take(dn, 2) + "***" + (tld.length() > 0 ? "." + tld : "");
        }
        if (s.length() >= 7) {
            String $this$all$iv = s;
            int i = 0;
            while (true) {
                if (i < $this$all$iv.length()) {
                    char element$iv = $this$all$iv.charAt(i);
                    if (!Character.isDigit(element$iv)) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                return StringsKt.take(s, 3) + "****" + StringsKt.takeLast(s, 4);
            }
        }
        if (s.length() <= 3) {
            sbAppend = new StringBuilder().append(StringsKt.take(s, 1));
            strTakeLast = "**";
        } else {
            String strTake = StringsKt.take(s, 2);
            strTakeLast = StringsKt.takeLast(s, 1);
            sbAppend = new StringBuilder().append(strTake).append("***");
        }
        return sbAppend.append(strTakeLast).toString();
    }
}
