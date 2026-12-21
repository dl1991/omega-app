package com.openminis.app.mibot.mail;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.mibot.vault.VaultCrypto;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailProviders.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001d\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0011J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000eJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0016J \u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011J(\u0010 \u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\u0011J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000eJ\u0016\u0010#\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000eJ\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110%2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u000e¨\u0006&"}, d2 = {"Lcom/openminis/app/mibot/mail/MailProviders;", "", "<init>", "()V", "userDir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "all", "", "Lcom/openminis/app/mibot/mail/MailProvider;", "get", "id", "", "parse", "o", "Lorg/json/JSONObject;", "builtIn", "", "add", "json", "enabled", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "setEnabled", "", "on", "config", "key", "setConfig", "value", "missing", "usable", "configVars", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailProviders {
    public static final int $stable = 0;
    public static final MailProviders INSTANCE = new MailProviders();

    private MailProviders() {
    }

    private final File userDir(Context ctx) {
        File $this$userDir_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "mibot-mail/providers");
        $this$userDir_u24lambda_u240.mkdirs();
        return $this$userDir_u24lambda_u240;
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("mibot_mail_providers", 0);
    }

    public final List<MailProvider> all(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List out = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            MailProviders $this$all_u24lambda_u242 = this;
            InputStream inputStreamOpen = ctx.getAssets().open("mibot/mail_providers.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                JSONObject root = new JSONObject(text);
                JSONArray arr = root.optJSONArray(Routes.PROVIDER_LIST);
                if (arr == null) {
                    arr = new JSONArray();
                }
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = arr.getJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    MailProvider p0 = $this$all_u24lambda_u242.parse(jSONObject, true);
                    if (p0 != null) {
                        out.add(p0);
                    }
                }
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        File[] fileArrListFiles = userDir(ctx).listFiles(new FileFilter() { // from class: com.openminis.app.mibot.mail.MailProviders$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return MailProviders.all$lambda$3(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                MailProviders $this$all_u24lambda_u247_u24lambda_u244 = INSTANCE;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Intrinsics.checkNotNull(file);
                    objM13175constructorimpl = Result.m13175constructorimpl($this$all_u24lambda_u247_u24lambda_u244.parse(new JSONObject(FilesKt.readText$default(file, null, 1, null)), false));
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                final MailProvider p = (MailProvider) objM13175constructorimpl;
                if (p != null) {
                    CollectionsKt.removeAll(out, new Function1() { // from class: com.openminis.app.mibot.mail.MailProviders$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(MailProviders.all$lambda$7$lambda$6$lambda$5(p, (MailProvider) obj));
                        }
                    });
                    out.add(p);
                }
            }
        }
        if (MailDemo.INSTANCE.getEnabled()) {
            out.add(MailDemo.INSTANCE.getProvider());
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean all$lambda$3(File f) {
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean all$lambda$7$lambda$6$lambda$5(MailProvider $p, MailProvider it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $p.getId());
    }

    public final MailProvider get(Context ctx, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = all(ctx).iterator();
        while (it.hasNext()) {
            next = it.next();
            MailProvider it2 = (MailProvider) next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (MailProvider) next;
            }
        }
        next = null;
        return (MailProvider) next;
    }

    private final MailProvider parse(JSONObject o, boolean builtIn) {
        String it = o.optString("id");
        Intrinsics.checkNotNull(it);
        String it2 = null;
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        String id = it;
        String kind = o.optString("kind", "temp");
        String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME, id);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = o.optString(KnowledgeIndex.SITE);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        Intrinsics.checkNotNull(kind);
        boolean z = (o.opt("send") instanceof JSONObject) || Intrinsics.areEqual(kind, "demo");
        boolean zOptBoolean = o.optBoolean("enabled", true);
        String strOptString3 = o.optString("disabledReason");
        if (StringsKt.isBlank(strOptString3)) {
            strOptString3 = null;
        }
        String str = strOptString3;
        List<String> list = parse$strs(o, "needs");
        String strOptString4 = o.optString("verified");
        if (!StringsKt.isBlank(strOptString4)) {
            it2 = strOptString4;
        }
        return new MailProvider(id, strOptString, strOptString2, kind, z, zOptBoolean, str, list, it2, o.optBoolean("publicInbox", false), o, builtIn);
    }

    private static final List<String> parse$strs(JSONObject $o, String k) {
        JSONArray a = $o.optJSONArray(k);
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

    public final String add(Context ctx, String json) throws JSONException {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Result.Companion companion = Result.INSTANCE;
            MailProviders mailProviders = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (thM13178exceptionOrNullimpl != null) {
            return "invalid JSON: " + thM13178exceptionOrNullimpl.getMessage();
        }
        JSONObject o = (JSONObject) objM13175constructorimpl;
        String id = o.optString("id");
        Regex regex = new Regex("[a-z0-9_.-]{2,40}");
        Intrinsics.checkNotNull(id);
        if (!regex.matches(id)) {
            return "template needs an id of 2-40 chars [a-z0-9_.-]";
        }
        if (o.optJSONArray("create") == null || o.optJSONObject("list") == null) {
            return "template needs create[] and list{}";
        }
        File file = new File(userDir(ctx), id + ".json");
        String string = o.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
        return null;
    }

    public final boolean enabled(Context ctx, MailProvider p) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        String string = prefs(ctx).getString("enabled." + p.getId(), null);
        return string != null ? Boolean.parseBoolean(string) : p.getEnabledByDefault();
    }

    public final void setEnabled(Context ctx, String id, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        prefs(ctx).edit().putString("enabled." + id, String.valueOf(on)).apply();
    }

    public final String config(Context ctx, String id, String key) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        String it = prefs(ctx).getString("cfg." + id + "." + key, null);
        if (it == null) {
            return null;
        }
        MailProviders mailProviders = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(VaultCrypto.INSTANCE.decrypt(it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final void setConfig(Context ctx, String id, String key, String value) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor e = prefs(ctx).edit();
        String str = value;
        if (str == null || StringsKt.isBlank(str)) {
            e.remove("cfg." + id + "." + key);
        } else {
            e.putString("cfg." + id + "." + key, VaultCrypto.INSTANCE.encrypt(StringsKt.trim((CharSequence) value).toString()));
        }
        e.apply();
    }

    public final List<String> missing(Context ctx, MailProvider p) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        Iterable $this$filter$iv = p.getNeeds();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            String strConfig = INSTANCE.config(ctx, p.getId(), it);
            if (strConfig == null || StringsKt.isBlank(strConfig)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final boolean usable(Context ctx, MailProvider p) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        return enabled(ctx, p) && missing(ctx, p).isEmpty() && p.getJson().optJSONArray("create") != null;
    }

    public final Map<String, String> configVars(Context ctx, MailProvider p) {
        Context ctx2 = ctx;
        Intrinsics.checkNotNullParameter(ctx2, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        Iterable $this$mapNotNull$iv = p.getNeeds();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String k = (String) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            String v = INSTANCE.config(ctx2, p.getId(), k);
            Pair pair = v != null ? TuplesKt.to(k, StringsKt.trimEnd(v, IOUtils.DIR_SEPARATOR_UNIX)) : null;
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            ctx2 = ctx;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        return MapsKt.toMap((List) destination$iv$iv);
    }
}
