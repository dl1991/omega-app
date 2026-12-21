package com.openminis.app.mibot.providers;

import android.content.Context;
import androidx.autofill.HintConstants;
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
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderPresets.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\r¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/mibot/providers/ProviderPresets;", "", "<init>", "()V", "userDir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "all", "", "Lcom/openminis/app/mibot/providers/ProviderPreset;", "parse", "o", "Lorg/json/JSONObject;", "builtIn", "", "save", "", "json", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderPresets {
    public static final int $stable = 0;
    public static final ProviderPresets INSTANCE = new ProviderPresets();

    private ProviderPresets() {
    }

    private final File userDir(Context ctx) {
        File $this$userDir_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "mibot/providers");
        $this$userDir_u24lambda_u240.mkdirs();
        return $this$userDir_u24lambda_u240;
    }

    public final List<ProviderPreset> all(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List out = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderPresets $this$all_u24lambda_u242 = this;
            InputStream inputStreamOpen = ctx.getAssets().open("mibot/providers.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                JSONArray arr = new JSONArray(text);
                int length = arr.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = arr.getJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    ProviderPreset p0 = $this$all_u24lambda_u242.parse(jSONObject, true);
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
        File[] fileArrListFiles = userDir(ctx).listFiles(new FileFilter() { // from class: com.openminis.app.mibot.providers.ProviderPresets$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return ProviderPresets.all$lambda$3(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                ProviderPresets $this$all_u24lambda_u247_u24lambda_u244 = INSTANCE;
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
                final ProviderPreset p = (ProviderPreset) objM13175constructorimpl;
                if (p != null) {
                    CollectionsKt.removeAll(out, new Function1() { // from class: com.openminis.app.mibot.providers.ProviderPresets$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProviderPresets.all$lambda$7$lambda$6$lambda$5(p, (ProviderPreset) obj));
                        }
                    });
                    out.add(p);
                }
            }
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
    public static final boolean all$lambda$7$lambda$6$lambda$5(ProviderPreset $p, ProviderPreset it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $p.getId());
    }

    public final ProviderPreset parse(JSONObject o, boolean builtIn) {
        List models;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(o, "o");
        String it = o.optString("id");
        Intrinsics.checkNotNull(it);
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        String id = it;
        JSONArray a = o.optJSONArray("models");
        if (a != null) {
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it2 = $this$map$iv.iterator();
            while (it2.hasNext()) {
                int item$iv$iv = ((IntIterator) it2).nextInt();
                destination$iv$iv.add(a.optString(item$iv$iv));
            }
            models = (List) destination$iv$iv;
        } else {
            models = CollectionsKt.emptyList();
        }
        String auth = o.optString("auth", "api_key");
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderPresets providerPresets = this;
            String strOptString = o.optString("color", "#8A8F99");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(Long.parseLong(StringsKt.removePrefix(strOptString, (CharSequence) "#"), 16) | 4278190080L));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 4287270809L;
        }
        long color = ((Number) objM13175constructorimpl).longValue();
        String strOptString2 = o.optString(HintConstants.AUTOFILL_HINT_NAME, id);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = o.optString("group", Intrinsics.areEqual(auth, "web_login_capture") ? "web_login" : "custom");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = o.optString("protocol", "openai");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        Intrinsics.checkNotNull(auth);
        String strOptString5 = o.optString("baseUrl");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        boolean zOptBoolean = o.optBoolean("appendV1", false);
        String it3 = o.optString("keyUrl");
        Intrinsics.checkNotNull(it3);
        String str = !StringsKt.isBlank(it3) ? it3 : null;
        String it4 = o.optString("docUrl");
        Intrinsics.checkNotNull(it4);
        if (StringsKt.isBlank(it4)) {
            it4 = null;
        }
        String it5 = o.optString("note_zh");
        Intrinsics.checkNotNull(it5);
        String id2 = !StringsKt.isBlank(it5) ? it5 : null;
        String it6 = o.optString("note_en");
        Intrinsics.checkNotNull(it6);
        return new ProviderPreset(id, strOptString2, strOptString3, strOptString4, auth, strOptString5, zOptBoolean, models, str, it4, id2, StringsKt.isBlank(it6) ? null : it6, color, o.optBoolean("risk", Intrinsics.areEqual(auth, "web_login_capture")), builtIn);
    }

    public final String save(Context ctx, JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(json, "json");
        String id = json.optString("id");
        Regex regex = new Regex("[a-z0-9_.-]{2,40}");
        Intrinsics.checkNotNull(id);
        if (!regex.matches(id)) {
            return "id must be 2-40 chars [a-z0-9_.-]";
        }
        String strOptString = json.optString("baseUrl");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (StringsKt.isBlank(strOptString) && !Intrinsics.areEqual(json.optString("protocol"), "gemini")) {
            return "baseUrl is required";
        }
        if (Intrinsics.areEqual(json.optString("auth"), "web_login_capture")) {
            json.put("risk", true);
        }
        File file = new File(userDir(ctx), id + ".json");
        String string = json.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
        return null;
    }
}
