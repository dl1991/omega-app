package com.openminis.app.mibot.vault;

import android.content.Context;
import com.mibot.cap.phone.setup.RootControl;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKey.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\tH\u0002J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mibot/vault/KeyRecipes;", "", "<init>", "()V", "userFile", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "asset", "Lorg/json/JSONObject;", "version", "", "defaults", "forService", "Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;", "s", "Lcom/openminis/app/mibot/vault/VaultService;", "generic", "build", "r", "install", "", "json", "Recipe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyRecipes {
    public static final int $stable = 0;
    public static final KeyRecipes INSTANCE = new KeyRecipes();

    /* JADX INFO: compiled from: AutoKey.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lcom/openminis/app/mibot/vault/KeyRecipes$Recipe;", "", "id", "", "version", "", RootControl.KEY_START, "keyRegex", "json", "Lorg/json/JSONObject;", "hint", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getVersion", "()I", "getStart", "getKeyRegex", "getJson", "()Lorg/json/JSONObject;", "getHint", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Recipe {
        public static final int $stable = 8;
        private final String hint;
        private final String id;
        private final JSONObject json;
        private final String keyRegex;
        private final String start;
        private final int version;

        public static /* synthetic */ Recipe copy$default(Recipe recipe, String str, int i, String str2, String str3, JSONObject jSONObject, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = recipe.id;
            }
            if ((i2 & 2) != 0) {
                i = recipe.version;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = recipe.start;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = recipe.keyRegex;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                jSONObject = recipe.json;
            }
            JSONObject jSONObject2 = jSONObject;
            if ((i2 & 32) != 0) {
                str4 = recipe.hint;
            }
            return recipe.copy(str, i3, str5, str6, jSONObject2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getKeyRegex() {
            return this.keyRegex;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JSONObject getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final Recipe copy(String id, int version, String start, String keyRegex, JSONObject json, String hint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(keyRegex, "keyRegex");
            Intrinsics.checkNotNullParameter(json, "json");
            return new Recipe(id, version, start, keyRegex, json, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recipe)) {
                return false;
            }
            Recipe recipe = (Recipe) other;
            return Intrinsics.areEqual(this.id, recipe.id) && this.version == recipe.version && Intrinsics.areEqual(this.start, recipe.start) && Intrinsics.areEqual(this.keyRegex, recipe.keyRegex) && Intrinsics.areEqual(this.json, recipe.json) && Intrinsics.areEqual(this.hint, recipe.hint);
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.start.hashCode()) * 31) + this.keyRegex.hashCode()) * 31) + this.json.hashCode()) * 31) + (this.hint == null ? 0 : this.hint.hashCode());
        }

        public String toString() {
            return "Recipe(id=" + this.id + ", version=" + this.version + ", start=" + this.start + ", keyRegex=" + this.keyRegex + ", json=" + this.json + ", hint=" + this.hint + ")";
        }

        public Recipe(String id, int version, String start, String keyRegex, JSONObject json, String hint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(keyRegex, "keyRegex");
            Intrinsics.checkNotNullParameter(json, "json");
            this.id = id;
            this.version = version;
            this.start = start;
            this.keyRegex = keyRegex;
            this.json = json;
            this.hint = hint;
        }

        public final String getHint() {
            return this.hint;
        }

        public final String getId() {
            return this.id;
        }

        public final JSONObject getJson() {
            return this.json;
        }

        public final String getKeyRegex() {
            return this.keyRegex;
        }

        public final String getStart() {
            return this.start;
        }

        public final int getVersion() {
            return this.version;
        }
    }

    private KeyRecipes() {
    }

    private final File userFile(Context ctx) {
        return new File(ctx.getApplicationContext().getFilesDir(), "vault/key_recipes.json");
    }

    private final JSONObject asset(Context ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyRecipes keyRecipes = this;
            InputStream inputStreamOpen = ctx.getAssets().open("mibot/key_recipes.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(text));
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
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = jSONObject;
        }
        return (JSONObject) objM13175constructorimpl;
    }

    public final int version(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int iOptInt = asset(ctx).optInt("version");
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyRecipes $this$version_u24lambda_u242 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(new JSONObject(FilesKt.readText$default($this$version_u24lambda_u242.userFile(ctx), null, 1, null)).optInt("version")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 0;
        }
        return Math.max(iOptInt, ((Number) objM13175constructorimpl).intValue());
    }

    public final JSONObject defaults(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JSONObject jSONObjectOptJSONObject = asset(ctx).optJSONObject("defaults");
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    public final Recipe forService(Context ctx, VaultService s) {
        Object objM13175constructorimpl;
        Object maxElem$iv;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual(s.getId(), AutoKeyDemo.ID) && AutoKeyDemo.INSTANCE.getEnabled()) {
            return build(ctx, s, AutoKeyDemo.INSTANCE.recipe());
        }
        JSONObject jSONObjectOptJSONObject = asset(ctx).optJSONObject("recipes");
        JSONObject a = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(s.getId()) : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyRecipes $this$forService_u24lambda_u243 = this;
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(FilesKt.readText$default($this$forService_u24lambda_u243.userFile(ctx), null, 1, null)).optJSONObject("recipes");
            objM13175constructorimpl = Result.m13175constructorimpl(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject(s.getId()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject u = (JSONObject) objM13175constructorimpl;
        Iterable $this$maxByOrNull$iv = CollectionsKt.listOfNotNull((Object[]) new JSONObject[]{a, u});
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                JSONObject it = (JSONObject) maxElem$iv;
                int maxValue$iv = it.optInt("v");
                do {
                    Object e$iv = iterator$iv.next();
                    JSONObject it2 = (JSONObject) e$iv;
                    int v$iv = it2.optInt("v");
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            maxElem$iv = null;
        }
        JSONObject r = (JSONObject) maxElem$iv;
        if (r == null) {
            return null;
        }
        return build(ctx, s, r);
    }

    public final Recipe generic(Context ctx, VaultService s) throws JSONException {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        JSONObject jSONObjectPut = new JSONObject().put("v", 0);
        String loginUrl = s.getLoginUrl();
        if (loginUrl == null) {
            loginUrl = s.getUrl();
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put(RootControl.KEY_START, loginUrl).put("keyRegex", RecipeMerge.NEVER);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return build(ctx, s, jSONObjectPut2);
    }

    private final Recipe build(Context ctx, VaultService s, JSONObject r) throws JSONException {
        JSONObject merged = RecipeMerge.INSTANCE.merge(defaults(ctx), r, new RecipeMerge.Svc(s.getId(), s.getDomains(), s.getKeyRegex(), s.getWebStart()));
        String id = s.getId();
        int iOptInt = r.optInt("v");
        String string = merged.getString(RootControl.KEY_START);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = merged.getString("keyRegex");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strOptString = r.optString("hint");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = null;
        }
        return new Recipe(id, iOptInt, string, string2, merged, strOptString);
    }

    public final String install(Context ctx, String json) throws JSONException {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyRecipes keyRecipes = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            return "invalid JSON";
        }
        JSONObject o = (JSONObject) objM13175constructorimpl;
        if (o.optInt("version") < 1 || o.optJSONObject("recipes") == null) {
            return "needs version >= 1 and recipes{}";
        }
        File $this$install_u24lambda_u248 = userFile(ctx);
        File parentFile = $this$install_u24lambda_u248.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String string = o.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default($this$install_u24lambda_u248, string, null, 2, null);
        return null;
    }
}
