package com.openminis.app.mibot.vault;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultSites.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003)*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u0011J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J&\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J&\u0010!\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010#J&\u0010$\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010#J(\u0010&\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010(\u001a\u00020%H\u0002¨\u0006,"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultSites;", "", "<init>", "()V", "userDir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "all", "", "Lcom/openminis/app/mibot/vault/VaultSites$Manifest;", "parse", "o", "Lorg/json/JSONObject;", "builtIn", "", "add", "", "json", "forEntry", "e", "Lcom/openminis/app/mibot/vault/VaultEntry;", ProxyConfig.MATCH_HTTP, "Lcom/openminis/app/mibot/vault/VaultSites$HttpOut;", "spec", "vars", "", "(Lorg/json/JSONObject;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "path", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "parseBody", ChatSearchUnits.BODY, "looksLikeCaptcha", "refreshStatus", "actor", "(Landroid/content/Context;Lcom/openminis/app/mibot/vault/VaultEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkin", "Lcom/openminis/app/mibot/vault/VaultSites$CheckinResult;", "record", "", "r", "Manifest", "HttpOut", "CheckinResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultSites {
    public static final int $stable = 0;
    public static final VaultSites INSTANCE = new VaultSites();

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultSites$checkin$1, reason: invalid class name */
    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultSites", f = "VaultSites.kt", i = {0, 0, 0, 0, 0}, l = {203}, m = "checkin", n = {"this", "ctx", "e", "actor", "spec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultSites.this.checkin(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultSites$refreshStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultSites", f = "VaultSites.kt", i = {0, 0, 0, 0, 0}, l = {153}, m = "refreshStatus", n = {"this", "ctx", "e", "actor", "spec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C16461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16461(Continuation<? super C16461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultSites.this.refreshStatus(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JM\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000f¨\u0006*"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultSites$Manifest;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "match", "", "category", "json", "Lorg/json/JSONObject;", "builtIn", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lorg/json/JSONObject;Z)V", "getId", "()Ljava/lang/String;", "getName", "getMatch", "()Ljava/util/List;", "getCategory", "getJson", "()Lorg/json/JSONObject;", "getBuiltIn", "()Z", "hasStatus", "getHasStatus", "hasCheckin", "getHasCheckin", "checkinUrl", "getCheckinUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Manifest {
        public static final int $stable = 8;
        private final boolean builtIn;
        private final String category;
        private final String id;
        private final JSONObject json;
        private final List<String> match;
        private final String name;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Manifest copy$default(Manifest manifest, String str, String str2, List list, String str3, JSONObject jSONObject, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = manifest.id;
            }
            if ((i & 2) != 0) {
                str2 = manifest.name;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                list = manifest.match;
            }
            List list2 = list;
            if ((i & 8) != 0) {
                str3 = manifest.category;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                jSONObject = manifest.json;
            }
            JSONObject jSONObject2 = jSONObject;
            if ((i & 32) != 0) {
                z = manifest.builtIn;
            }
            return manifest.copy(str, str4, list2, str5, jSONObject2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final List<String> component3() {
            return this.match;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JSONObject getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getBuiltIn() {
            return this.builtIn;
        }

        public final Manifest copy(String id, String name, List<String> match, String category, JSONObject json, boolean builtIn) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(match, "match");
            Intrinsics.checkNotNullParameter(json, "json");
            return new Manifest(id, name, match, category, json, builtIn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Manifest)) {
                return false;
            }
            Manifest manifest = (Manifest) other;
            return Intrinsics.areEqual(this.id, manifest.id) && Intrinsics.areEqual(this.name, manifest.name) && Intrinsics.areEqual(this.match, manifest.match) && Intrinsics.areEqual(this.category, manifest.category) && Intrinsics.areEqual(this.json, manifest.json) && this.builtIn == manifest.builtIn;
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.match.hashCode()) * 31) + (this.category == null ? 0 : this.category.hashCode())) * 31) + this.json.hashCode()) * 31) + Boolean.hashCode(this.builtIn);
        }

        public String toString() {
            return "Manifest(id=" + this.id + ", name=" + this.name + ", match=" + this.match + ", category=" + this.category + ", json=" + this.json + ", builtIn=" + this.builtIn + ")";
        }

        public Manifest(String id, String name, List<String> match, String category, JSONObject json, boolean builtIn) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(match, "match");
            Intrinsics.checkNotNullParameter(json, "json");
            this.id = id;
            this.name = name;
            this.match = match;
            this.category = category;
            this.json = json;
            this.builtIn = builtIn;
        }

        public final boolean getBuiltIn() {
            return this.builtIn;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getId() {
            return this.id;
        }

        public final JSONObject getJson() {
            return this.json;
        }

        public final List<String> getMatch() {
            return this.match;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getHasStatus() {
            return this.json.optJSONObject(NotificationCompat.CATEGORY_STATUS) != null;
        }

        public final boolean getHasCheckin() {
            return this.json.optJSONObject("checkin") != null;
        }

        public final String getCheckinUrl() {
            JSONObject jSONObjectOptJSONObject = this.json.optJSONObject("checkin");
            if (jSONObjectOptJSONObject != null) {
                return VaultModelKt.optStringOrNull(jSONObjectOptJSONObject, ImagesContract.URL);
            }
            return null;
        }
    }

    private VaultSites() {
    }

    private final File userDir(Context ctx) {
        File $this$userDir_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "vault/sites");
        $this$userDir_u24lambda_u240.mkdirs();
        return $this$userDir_u24lambda_u240;
    }

    public final List<Manifest> all(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List out = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultSites $this$all_u24lambda_u243 = this;
            InputStream inputStreamOpen = ctx.getAssets().open("mibot/vault_sites.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                Iterable $this$forEach$iv = VaultModelKt.objects(new JSONArray(text));
                for (Object element$iv : $this$forEach$iv) {
                    JSONObject it2 = (JSONObject) element$iv;
                    Manifest p0 = $this$all_u24lambda_u243.parse(it2, true);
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
        File[] fileArrListFiles = userDir(ctx).listFiles(new FileFilter() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return VaultSites.all$lambda$4(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                VaultSites $this$all_u24lambda_u248_u24lambda_u245 = INSTANCE;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Intrinsics.checkNotNull(file);
                    objM13175constructorimpl = Result.m13175constructorimpl($this$all_u24lambda_u248_u24lambda_u245.parse(new JSONObject(FilesKt.readText$default(file, null, 1, null)), false));
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                final Manifest m = (Manifest) objM13175constructorimpl;
                if (m != null) {
                    CollectionsKt.removeAll(out, new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(VaultSites.all$lambda$8$lambda$7$lambda$6(m, (VaultSites.Manifest) obj));
                        }
                    });
                    out.add(m);
                }
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean all$lambda$4(File f) {
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean all$lambda$8$lambda$7$lambda$6(Manifest $m, Manifest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $m.getId());
    }

    private final Manifest parse(JSONObject o, boolean builtIn) {
        List match;
        String id = o.optString("id");
        Intrinsics.checkNotNull(id);
        if (StringsKt.isBlank(id)) {
            id = null;
        }
        if (id == null) {
            return null;
        }
        JSONArray a = o.optJSONArray("match");
        if (a != null) {
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(a.optString(item$iv$iv));
            }
            match = (List) destination$iv$iv;
        } else {
            match = CollectionsKt.emptyList();
        }
        String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME, id);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return new Manifest(id, strOptString, match, VaultModelKt.optStringOrNull(o, "category"), o, builtIn);
    }

    public final String add(Context ctx, String json) throws JSONException {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultSites vaultSites = this;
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
            return "manifest needs an id of 2-40 chars [a-z0-9_.-]";
        }
        if (o.optJSONObject(NotificationCompat.CATEGORY_STATUS) == null && o.optJSONObject("checkin") == null) {
            return "manifest needs a status or checkin action";
        }
        File file = new File(userDir(ctx), id + ".json");
        String string = o.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c3 A[LOOP:2: B:24:0x0082->B:35:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[SYNTHETIC] */
    public final Manifest forEntry(Context ctx, VaultEntry e) {
        Object obj;
        List<Manifest> list;
        boolean z;
        boolean z2;
        boolean z3;
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(e, "e");
        List<Manifest> listAll = all(ctx);
        String id = e.getManifestId();
        if (id != null) {
            Iterator<T> it = listAll.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Manifest) next).getId(), id));
            Manifest it2 = (Manifest) next;
            if (it2 != null) {
                return it2;
            }
        }
        String site = e.getSite().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(site, "toLowerCase(...)");
        for (Object obj2 : listAll) {
            Manifest m = (Manifest) obj2;
            Iterable $this$any$iv = m.getMatch();
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                list = listAll;
                z = false;
            } else {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        list = listAll;
                        z = false;
                        break;
                    }
                    Object element$iv = it3.next();
                    String it4 = (String) element$iv;
                    if (StringsKt.isBlank(it4)) {
                        list = listAll;
                        z2 = false;
                    } else {
                        String lowerCase = it4.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        list = listAll;
                        z2 = false;
                        if (StringsKt.contains$default((CharSequence) site, (CharSequence) lowerCase, false, 2, (Object) null)) {
                            z3 = true;
                        }
                        if (z3) {
                            z = true;
                            break;
                        }
                        listAll = list;
                    }
                    z3 = z2;
                    if (z3) {
                        z = true;
                        break;
                    }
                    listAll = list;
                }
            }
            if (z) {
                obj = obj2;
                return (Manifest) obj;
            }
            listAll = list;
        }
        obj = null;
        return (Manifest) obj;
    }

    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultSites$HttpOut;", "", "code", "", ChatSearchUnits.BODY, "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HttpOut {
        public static final int $stable = 0;
        private final String body;
        private final int code;

        public static /* synthetic */ HttpOut copy$default(HttpOut httpOut, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = httpOut.code;
            }
            if ((i2 & 2) != 0) {
                str = httpOut.body;
            }
            return httpOut.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final HttpOut copy(int code, String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new HttpOut(code, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HttpOut)) {
                return false;
            }
            HttpOut httpOut = (HttpOut) other;
            return this.code == httpOut.code && Intrinsics.areEqual(this.body, httpOut.body);
        }

        public int hashCode() {
            return (Integer.hashCode(this.code) * 31) + this.body.hashCode();
        }

        public String toString() {
            return "HttpOut(code=" + this.code + ", body=" + this.body + ")";
        }

        public HttpOut(int code, String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.code = code;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultSites$http$2, reason: invalid class name */
    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/vault/VaultSites$HttpOut;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultSites$http$2", f = "VaultSites.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HttpOut>, Object> {
        final /* synthetic */ JSONObject $spec;
        final /* synthetic */ Map<String, String> $vars;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JSONObject jSONObject, Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$spec = jSONObject;
            this.$vars = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$spec, this.$vars, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HttpOut> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x0157  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException, IOException {
            String strTake;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result = obj;
                    Map<String, String> map = this.$vars;
                    String string = this.$spec.getString(ImagesContract.URL);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    URL url = new URL(invokeSuspend$sub(map, string));
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection $this$invokeSuspend_u24lambda_u243 = (HttpURLConnection) uRLConnectionOpenConnection;
                    JSONObject jSONObject = this.$spec;
                    Map<String, String> map2 = this.$vars;
                    String strOptString = jSONObject.optString("method", ShareTarget.METHOD_GET);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String upperCase = strOptString.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    $this$invokeSuspend_u24lambda_u243.setRequestMethod(upperCase);
                    $this$invokeSuspend_u24lambda_u243.setConnectTimeout(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD);
                    $this$invokeSuspend_u24lambda_u243.setReadTimeout(20000);
                    $this$invokeSuspend_u24lambda_u243.setRequestProperty(HttpHeaders.ACCEPT, "application/json");
                    JSONObject h = jSONObject.optJSONObject("headers");
                    if (h != null) {
                        Iterator<String> itKeys = h.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            Object element$iv = itKeys.next();
                            String k = (String) element$iv;
                            Object $result2 = $result;
                            String strOptString2 = h.optString(k);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            $this$invokeSuspend_u24lambda_u243.setRequestProperty(k, invokeSuspend$sub(map2, strOptString2));
                            $result = $result2;
                        }
                    }
                    try {
                        String body = VaultModelKt.optStringOrNull(this.$spec, ChatSearchUnits.BODY);
                        boolean z = true;
                        if (body != null && !Intrinsics.areEqual($this$invokeSuspend_u24lambda_u243.getRequestMethod(), ShareTarget.METHOD_GET)) {
                            $this$invokeSuspend_u24lambda_u243.setDoOutput(true);
                            if ($this$invokeSuspend_u24lambda_u243.getRequestProperty(HttpHeaders.CONTENT_TYPE) == null) {
                                $this$invokeSuspend_u24lambda_u243.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                            }
                            OutputStream outputStream = $this$invokeSuspend_u24lambda_u243.getOutputStream();
                            try {
                                OutputStream it = outputStream;
                                byte[] bytes = invokeSuspend$sub(this.$vars, body).getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                it.write(bytes);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(outputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        int code = $this$invokeSuspend_u24lambda_u243.getResponseCode();
                        if (200 > code || code >= 400) {
                            z = false;
                        }
                        InputStream stream = z ? $this$invokeSuspend_u24lambda_u243.getInputStream() : $this$invokeSuspend_u24lambda_u243.getErrorStream();
                        if (stream != null) {
                            Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                BufferedReader it2 = bufferedReader;
                                String text = TextStreamsKt.readText(it2);
                                CloseableKt.closeFinally(bufferedReader, null);
                                if (text == null || (strTake = StringsKt.take(text, 64000)) == null) {
                                    strTake = "";
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(bufferedReader, th3);
                                    throw th4;
                                }
                            }
                        } else {
                            strTake = "";
                        }
                        HttpOut httpOut = new HttpOut(code, strTake);
                        $this$invokeSuspend_u24lambda_u243.disconnect();
                        return httpOut;
                    } catch (Throwable th5) {
                        $this$invokeSuspend_u24lambda_u243.disconnect();
                        throw th5;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final String invokeSuspend$sub(Map<String, String> map, String s) {
            Iterable $this$fold$iv = map.entrySet();
            String strReplace$default = s;
            for (Object element$iv : $this$fold$iv) {
                Map.Entry entry = (Map.Entry) element$iv;
                String acc = strReplace$default;
                String k = (String) entry.getKey();
                String v = (String) entry.getValue();
                strReplace$default = StringsKt.replace$default(acc, "{{" + k + "}}", v, false, 4, (Object) null);
            }
            return strReplace$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object http(JSONObject spec, Map<String, String> map, Continuation<? super HttpOut> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(spec, map, null), continuation);
    }

    public final Object path(Object json, String p) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(p, "p");
        Object cur = json;
        List<String> tokens = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("[^.\\[\\]]+|\\[\\d+]"), StringsKt.removePrefix(p, (CharSequence) "$"), 0, 2, null), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultSites.path$lambda$19((MatchResult) obj);
            }
        }));
        for (String tok : tokens) {
            if (StringsKt.startsWith$default(tok, "[", false, 2, (Object) null)) {
                JSONArray jSONArray = cur instanceof JSONArray ? (JSONArray) cur : null;
                objOpt = jSONArray != null ? jSONArray.opt(Integer.parseInt(StringsKt.trim(tok, AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.END_LIST))) : null;
            } else {
                JSONObject jSONObject = cur instanceof JSONObject ? (JSONObject) cur : null;
                objOpt = jSONObject != null ? jSONObject.opt(tok) : null;
            }
            cur = objOpt;
            if (cur == null || Intrinsics.areEqual(cur, JSONObject.NULL)) {
                return null;
            }
        }
        return cur;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String path$lambda$19(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private final Object parseBody(String body) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultSites vaultSites = this;
            String s = StringsKt.trim((CharSequence) body).toString();
            objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.startsWith$default(s, "[", false, 2, (Object) null) ? new JSONArray(s) : new JSONObject(s));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    private final boolean looksLikeCaptcha(String body) {
        String b = body.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(b, "toLowerCase(...)");
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"captcha", "geetest", "hcaptcha", "recaptcha", "turnstile", "验证码", "人机验证"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) b, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final Map<String, String> vars(Context ctx, VaultEntry e) {
        String secret = VaultStore.INSTANCE.revealSecret$app_githubDebug(ctx, e);
        if (secret == null) {
            return null;
        }
        return MapsKt.mapOf(TuplesKt.to("secret", secret), TuplesKt.to(HintConstants.AUTOFILL_HINT_USERNAME, e.getUsername()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    public final Object refreshStatus(Context context, VaultEntry vaultEntry, String str, Continuation<? super String> continuation) {
        C16461 c16461;
        Object objM13175constructorimpl;
        JSONObject jSONObject;
        VaultSites vaultSites;
        VaultEntry vaultEntry2;
        Context context2;
        String str2;
        JSONObject jSONObject2;
        Object objHttp;
        JSONObject json;
        JSONObject jSONObjectOptJSONObject;
        if (continuation instanceof C16461) {
            c16461 = (C16461) continuation;
            if ((c16461.label & Integer.MIN_VALUE) != 0) {
                c16461.label -= Integer.MIN_VALUE;
            } else {
                c16461 = new C16461(continuation);
            }
        } else {
            c16461 = new C16461(continuation);
        }
        C16461 c16462 = c16461;
        Object obj = c16462.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16462.label;
        try {
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    vaultSites = this;
                    vaultEntry2 = vaultEntry;
                    context2 = context;
                    str2 = str;
                    Manifest manifestForEntry = vaultSites.forEntry(context2, vaultEntry2);
                    if (manifestForEntry == null || (json = manifestForEntry.getJson()) == null) {
                        jSONObject2 = null;
                    } else {
                        jSONObjectOptJSONObject = json.optJSONObject(NotificationCompat.CATEGORY_STATUS);
                    }
                    if (jSONObject2 == null) {
                        jSONObject2 = jSONObjectOptJSONObject;
                        VaultStore.INSTANCE.updateStatus(context2, vaultEntry2.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VaultSites.refreshStatus$lambda$22((VaultStatus) obj2);
                            }
                        });
                        return "no status manifest for " + vaultEntry2.getSite();
                    }
                    if (vaultEntry2.getPermission() == VaultPermission.DISABLED && !Intrinsics.areEqual(str2, "user")) {
                        jSONObject2 = jSONObjectOptJSONObject;
                        VaultStore.INSTANCE.log(context2, vaultEntry2, str2, NotificationCompat.CATEGORY_STATUS, UiStates.DISABLED);
                        return "account disabled for automatic use";
                    }
                    jSONObject2 = jSONObjectOptJSONObject;
                    jSONObject2 = jSONObjectOptJSONObject;
                    Map<String, String> mapVars = vaultSites.vars(context2, vaultEntry2);
                    if (mapVars == null) {
                        return "no secret stored";
                    }
                    Result.Companion companion = Result.INSTANCE;
                    c16462.L$0 = vaultSites;
                    c16462.L$1 = context2;
                    c16462.L$2 = vaultEntry2;
                    c16462.L$3 = str2;
                    c16462.L$4 = jSONObject2;
                    c16462.label = 1;
                    objHttp = vaultSites.http(jSONObject2, mapVars, c16462);
                    if (objHttp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = jSONObject2;
                    break;
                    break;
                case 1:
                    JSONObject jSONObject3 = (JSONObject) c16462.L$4;
                    str2 = (String) c16462.L$3;
                    vaultEntry2 = (VaultEntry) c16462.L$2;
                    context2 = (Context) c16462.L$1;
                    vaultSites = (VaultSites) c16462.L$0;
                    ResultKt.throwOnFailure(obj);
                    objHttp = obj;
                    i = jSONObject3;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl((HttpOut) objHttp);
            jSONObject = i;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            jSONObject = i;
        }
        String str3 = str2;
        VaultEntry vaultEntry3 = vaultEntry2;
        Context context3 = context2;
        final Throwable thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (thM13178exceptionOrNullimpl != null) {
            VaultStore.INSTANCE.updateStatus(context3, vaultEntry3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VaultSites.refreshStatus$lambda$25$lambda$24(thM13178exceptionOrNullimpl, (VaultStatus) obj2);
                }
            });
            VaultStore.INSTANCE.log(context3, vaultEntry3, str3, NotificationCompat.CATEGORY_STATUS, "error");
            return "error: " + thM13178exceptionOrNullimpl.getMessage();
        }
        HttpOut httpOut = (HttpOut) objM13175constructorimpl;
        int code = httpOut.getCode();
        if (!(200 <= code && code < 300)) {
            final String str4 = "HTTP " + httpOut.getCode();
            VaultStore.INSTANCE.updateStatus(context3, vaultEntry3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VaultSites.refreshStatus$lambda$26(str4, (VaultStatus) obj2);
                }
            });
            VaultStore.INSTANCE.log(context3, vaultEntry3, str3, NotificationCompat.CATEGORY_STATUS, "error");
            return str4;
        }
        final Object body = vaultSites.parseBody(httpOut.getBody());
        final JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fields");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        final JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("prefix");
        VaultStore.INSTANCE.updateStatus(context3, vaultEntry3.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return VaultSites.refreshStatus$lambda$30(jSONObjectOptJSONObject2, body, jSONObjectOptJSONObject3, (VaultStatus) obj2);
            }
        });
        VaultStore.INSTANCE.log(context3, vaultEntry3, str3, NotificationCompat.CATEGORY_STATUS, "ok");
        return "ok";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus refreshStatus$lambda$22(VaultStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((127 & 1) != 0 ? it.balance : null, (127 & 2) != 0 ? it.points : null, (127 & 4) != 0 ? it.credits : null, (127 & 8) != 0 ? it.quota : null, (127 & 16) != 0 ? it.expiry : null, (127 & 32) != 0 ? it.updatedAt : System.currentTimeMillis(), (127 & 64) != 0 ? it.error : "no status manifest", (127 & 128) != 0 ? it.lastCheckinAt : 0L, (127 & 256) != 0 ? it.lastCheckinState : null, (127 & 512) != 0 ? it.lastCheckinMessage : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus refreshStatus$lambda$25$lambda$24(Throwable $it, VaultStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String message = $it.getMessage();
        if (message == null) {
            message = "network error";
        }
        return s.copy((127 & 1) != 0 ? s.balance : null, (127 & 2) != 0 ? s.points : null, (127 & 4) != 0 ? s.credits : null, (127 & 8) != 0 ? s.quota : null, (127 & 16) != 0 ? s.expiry : null, (127 & 32) != 0 ? s.updatedAt : System.currentTimeMillis(), (127 & 64) != 0 ? s.error : message, (127 & 128) != 0 ? s.lastCheckinAt : 0L, (127 & 256) != 0 ? s.lastCheckinState : null, (127 & 512) != 0 ? s.lastCheckinMessage : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus refreshStatus$lambda$26(String $err, VaultStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((127 & 1) != 0 ? it.balance : null, (127 & 2) != 0 ? it.points : null, (127 & 4) != 0 ? it.credits : null, (127 & 8) != 0 ? it.quota : null, (127 & 16) != 0 ? it.expiry : null, (127 & 32) != 0 ? it.updatedAt : System.currentTimeMillis(), (127 & 64) != 0 ? it.error : $err, (127 & 128) != 0 ? it.lastCheckinAt : 0L, (127 & 256) != 0 ? it.lastCheckinState : null, (127 & 512) != 0 ? it.lastCheckinMessage : null);
    }

    private static final String refreshStatus$f(JSONObject fields, Object root, String name) {
        String strOptStringOrNull;
        String strReplace$default;
        String p = VaultModelKt.optStringOrNull(fields, name);
        if (p == null) {
            return null;
        }
        Object objPath = INSTANCE.path(root, p);
        String value = objPath != null ? objPath.toString() : null;
        if (value == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = fields.optJSONObject("format");
        return (jSONObjectOptJSONObject == null || (strOptStringOrNull = VaultModelKt.optStringOrNull(jSONObjectOptJSONObject, name)) == null || (strReplace$default = StringsKt.replace$default(strOptStringOrNull, "{}", value, false, 4, (Object) null)) == null) ? value : strReplace$default;
    }

    private static final String refreshStatus$pf(JSONObject prefix, String name, String v) {
        String strOptString;
        if (v == null) {
            return null;
        }
        if (prefix == null || (strOptString = prefix.optString(name)) == null) {
            strOptString = "";
        }
        String it = strOptString + v;
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus refreshStatus$lambda$30(JSONObject $fields, Object $root, JSONObject $prefix, VaultStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strRefreshStatus$pf = refreshStatus$pf($prefix, "balance", refreshStatus$f($fields, $root, "balance"));
        if (strRefreshStatus$pf == null) {
            strRefreshStatus$pf = it.getBalance();
        }
        String str = strRefreshStatus$pf;
        String strRefreshStatus$pf2 = refreshStatus$pf($prefix, "points", refreshStatus$f($fields, $root, "points"));
        if (strRefreshStatus$pf2 == null) {
            strRefreshStatus$pf2 = it.getPoints();
        }
        String str2 = strRefreshStatus$pf2;
        String strRefreshStatus$pf3 = refreshStatus$pf($prefix, "credits", refreshStatus$f($fields, $root, "credits"));
        if (strRefreshStatus$pf3 == null) {
            strRefreshStatus$pf3 = it.getCredits();
        }
        String str3 = strRefreshStatus$pf3;
        String strRefreshStatus$pf4 = refreshStatus$pf($prefix, "quota", refreshStatus$f($fields, $root, "quota"));
        if (strRefreshStatus$pf4 == null) {
            strRefreshStatus$pf4 = it.getQuota();
        }
        String str4 = strRefreshStatus$pf4;
        String strRefreshStatus$pf5 = refreshStatus$pf($prefix, "expiry", refreshStatus$f($fields, $root, "expiry"));
        if (strRefreshStatus$pf5 == null) {
            strRefreshStatus$pf5 = it.getExpiry();
        }
        return it.copy((127 & 1) != 0 ? it.balance : str, (127 & 2) != 0 ? it.points : str2, (127 & 4) != 0 ? it.credits : str3, (127 & 8) != 0 ? it.quota : str4, (127 & 16) != 0 ? it.expiry : strRefreshStatus$pf5, (127 & 32) != 0 ? it.updatedAt : System.currentTimeMillis(), (127 & 64) != 0 ? it.error : null, (127 & 128) != 0 ? it.lastCheckinAt : 0L, (127 & 256) != 0 ? it.lastCheckinState : null, (127 & 512) != 0 ? it.lastCheckinMessage : null);
    }

    /* JADX INFO: compiled from: VaultSites.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultSites$CheckinResult;", "", "state", "", "message", ImagesContract.URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getMessage", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CheckinResult {
        public static final int $stable = 0;
        private final String message;
        private final String state;
        private final String url;

        public static /* synthetic */ CheckinResult copy$default(CheckinResult checkinResult, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = checkinResult.state;
            }
            if ((i & 2) != 0) {
                str2 = checkinResult.message;
            }
            if ((i & 4) != 0) {
                str3 = checkinResult.url;
            }
            return checkinResult.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final CheckinResult copy(String state, String message, String url) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(message, "message");
            return new CheckinResult(state, message, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckinResult)) {
                return false;
            }
            CheckinResult checkinResult = (CheckinResult) other;
            return Intrinsics.areEqual(this.state, checkinResult.state) && Intrinsics.areEqual(this.message, checkinResult.message) && Intrinsics.areEqual(this.url, checkinResult.url);
        }

        public int hashCode() {
            return (((this.state.hashCode() * 31) + this.message.hashCode()) * 31) + (this.url == null ? 0 : this.url.hashCode());
        }

        public String toString() {
            return "CheckinResult(state=" + this.state + ", message=" + this.message + ", url=" + this.url + ")";
        }

        public CheckinResult(String state, String message, String url) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(message, "message");
            this.state = state;
            this.message = message;
            this.url = url;
        }

        public /* synthetic */ CheckinResult(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getState() {
            return this.state;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0217 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:103:0x021d  */
    /* JADX WARN: Code duplicated, block: B:104:0x021f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:0x0243  */
    /* JADX WARN: Code duplicated, block: B:111:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x025e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0262  */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0142  */
    /* JADX WARN: Code duplicated, block: B:53:0x014c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0167  */
    /* JADX WARN: Code duplicated, block: B:62:0x016a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0193  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x01da  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0207  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    public final Object checkin(Context context, VaultEntry vaultEntry, String str, Continuation<? super CheckinResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM13175constructorimpl;
        VaultSites vaultSites;
        Context context2;
        VaultEntry vaultEntry2;
        String str2;
        CheckinResult checkinResult;
        JSONObject jSONObject;
        Throwable thM13178exceptionOrNullimpl;
        String message;
        String str3;
        HttpOut httpOut;
        int code;
        boolean z;
        boolean z2;
        Object body;
        String strOptStringOrNull;
        boolean z3;
        boolean z4;
        String strOptStringOrNull2;
        String string;
        String str4;
        String string2;
        String str5;
        String str6;
        String str7;
        Object objPath;
        Object objPath2;
        Object objPath3;
        boolean z5;
        String string3;
        String string4;
        String strOptStringOrNull3;
        JSONObject json;
        JSONObject jSONObjectOptJSONObject;
        Object objHttp;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    vaultSites = this;
                    vaultEntry2 = vaultEntry;
                    context2 = context;
                    str2 = str;
                    Manifest manifestForEntry = vaultSites.forEntry(context2, vaultEntry2);
                    if (manifestForEntry == null || (json = manifestForEntry.getJson()) == null || (jSONObjectOptJSONObject = json.optJSONObject("checkin")) == null) {
                        return new CheckinResult(VoiceRole.NONE, "no checkin manifest", null, 4, null);
                    }
                    if (vaultEntry2.getPermission() == VaultPermission.DISABLED && !Intrinsics.areEqual(str2, "user")) {
                        VaultStore.INSTANCE.log(context2, vaultEntry2, str2, "checkin", UiStates.DISABLED);
                        return new CheckinResult("error", "account disabled for automatic use", null, 4, null);
                    }
                    if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, ProxyConfig.MATCH_HTTP), "webview")) {
                        String strOptStringOrNull4 = VaultModelKt.optStringOrNull(jSONObjectOptJSONObject, ImagesContract.URL);
                        if (strOptStringOrNull4 == null) {
                            strOptStringOrNull4 = "https://" + StringsKt.removePrefix(StringsKt.removePrefix(vaultEntry2.getSite(), (CharSequence) "https://"), (CharSequence) "http://");
                        }
                        checkinResult = new CheckinResult(FolderEntity.ORIGIN_MANUAL, "需要手动 / manual check-in", strOptStringOrNull4);
                    } else {
                        Map<String, String> mapVars = vaultSites.vars(context2, vaultEntry2);
                        if (mapVars == null) {
                            return new CheckinResult("error", "no secret stored", null, 4, null);
                        }
                        Result.Companion companion = Result.INSTANCE;
                        anonymousClass2.L$0 = vaultSites;
                        anonymousClass2.L$1 = context2;
                        anonymousClass2.L$2 = vaultEntry2;
                        anonymousClass2.L$3 = str2;
                        anonymousClass2.L$4 = jSONObjectOptJSONObject;
                        anonymousClass2.label = 1;
                        objHttp = vaultSites.http(jSONObjectOptJSONObject, mapVars, anonymousClass2);
                        if (objHttp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i = jSONObjectOptJSONObject;
                        objM13175constructorimpl = Result.m13175constructorimpl((HttpOut) objHttp);
                        jSONObject = i;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            message = thM13178exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                str3 = "network error";
                            } else {
                                str3 = message;
                            }
                            CheckinResult checkinResult2 = new CheckinResult("error", str3, null, 4, null);
                            INSTANCE.record(context2, vaultEntry2, str2, checkinResult2);
                            return checkinResult2;
                        }
                        httpOut = (HttpOut) objM13175constructorimpl;
                        if (vaultSites.looksLikeCaptcha(httpOut.getBody())) {
                            strOptStringOrNull3 = VaultModelKt.optStringOrNull(jSONObject, "page");
                            if (strOptStringOrNull3 == null) {
                                strOptStringOrNull3 = VaultModelKt.optStringOrNull(jSONObject, ImagesContract.URL);
                            }
                            checkinResult = new CheckinResult(FolderEntity.ORIGIN_MANUAL, "需要手动 (captcha)", strOptStringOrNull3);
                        } else {
                            code = httpOut.getCode();
                            z = false;
                            if (200 <= code || code >= 300) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                body = vaultSites.parseBody(httpOut.getBody());
                                strOptStringOrNull = VaultModelKt.optStringOrNull(jSONObject, "success_path");
                                if (strOptStringOrNull != null) {
                                    objPath3 = vaultSites.path(body, strOptStringOrNull);
                                    z3 = true;
                                    if (Intrinsics.areEqual(objPath3, Boxing.boxBoolean(true))) {
                                        z5 = true;
                                    } else {
                                        if (objPath3 != null) {
                                            string3 = objPath3.toString();
                                        } else {
                                            string3 = null;
                                        }
                                        if (Intrinsics.areEqual(string3, "true")) {
                                            z5 = true;
                                        } else {
                                            if (objPath3 != null) {
                                                string4 = objPath3.toString();
                                            } else {
                                                string4 = null;
                                            }
                                            if (Intrinsics.areEqual(string4, "0")) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                        }
                                    }
                                    if (z5) {
                                    }
                                    z4 = z;
                                    strOptStringOrNull2 = VaultModelKt.optStringOrNull(jSONObject, "message_path");
                                    if (strOptStringOrNull2 == null) {
                                        objPath2 = INSTANCE.path(body, strOptStringOrNull2);
                                        if (objPath2 != null) {
                                            string = objPath2.toString();
                                        } else {
                                            string = null;
                                        }
                                        if (string == null) {
                                            if (z4) {
                                                string = "ok";
                                            } else {
                                                string = "failed";
                                            }
                                        }
                                    } else if (z4) {
                                        string = "ok";
                                    } else {
                                        string = "failed";
                                    }
                                    str4 = string;
                                    String strOptStringOrNull5 = VaultModelKt.optStringOrNull(jSONObject, "points_path");
                                    string2 = (strOptStringOrNull5 == null || (objPath = INSTANCE.path(body, strOptStringOrNull5)) == null) ? null : objPath.toString();
                                    str5 = string2;
                                    if (z4) {
                                        str6 = "ok";
                                    } else {
                                        str6 = "error";
                                    }
                                    if (str5 != null) {
                                        str7 = str4 + " (+" + str5 + ")";
                                    } else {
                                        str7 = str4;
                                    }
                                    checkinResult = new CheckinResult(str6, str7, null, 4, null);
                                } else {
                                    z3 = true;
                                }
                                z = z3;
                                z4 = z;
                                strOptStringOrNull2 = VaultModelKt.optStringOrNull(jSONObject, "message_path");
                                if (strOptStringOrNull2 == null) {
                                    objPath2 = INSTANCE.path(body, strOptStringOrNull2);
                                    if (objPath2 != null) {
                                        string = objPath2.toString();
                                    } else {
                                        string = null;
                                    }
                                    if (string == null) {
                                        if (z4) {
                                            string = "ok";
                                        } else {
                                            string = "failed";
                                        }
                                    }
                                } else if (z4) {
                                    string = "ok";
                                } else {
                                    string = "failed";
                                }
                                str4 = string;
                                String strOptStringOrNull6 = VaultModelKt.optStringOrNull(jSONObject, "points_path");
                                if (strOptStringOrNull6 == null) {
                                    string2 = null;
                                }
                                str5 = string2;
                                if (z4) {
                                    str6 = "ok";
                                } else {
                                    str6 = "error";
                                }
                                if (str5 != null) {
                                    str7 = str4 + " (+" + str5 + ")";
                                } else {
                                    str7 = str4;
                                }
                                checkinResult = new CheckinResult(str6, str7, null, 4, null);
                            } else {
                                checkinResult = new CheckinResult("error", "HTTP " + httpOut.getCode(), null, 4, null);
                            }
                        }
                    }
                    vaultSites.record(context2, vaultEntry2, str2, checkinResult);
                    return checkinResult;
                case 1:
                    JSONObject jSONObject2 = (JSONObject) anonymousClass2.L$4;
                    str2 = (String) anonymousClass2.L$3;
                    vaultEntry2 = (VaultEntry) anonymousClass2.L$2;
                    context2 = (Context) anonymousClass2.L$1;
                    vaultSites = (VaultSites) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    objHttp = obj;
                    i = jSONObject2;
                    objM13175constructorimpl = Result.m13175constructorimpl((HttpOut) objHttp);
                    jSONObject = i;
                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (thM13178exceptionOrNullimpl == null) {
                        message = thM13178exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            str3 = "network error";
                        } else {
                            str3 = message;
                        }
                        CheckinResult checkinResult3 = new CheckinResult("error", str3, null, 4, null);
                        INSTANCE.record(context2, vaultEntry2, str2, checkinResult3);
                        return checkinResult3;
                    }
                    httpOut = (HttpOut) objM13175constructorimpl;
                    if (vaultSites.looksLikeCaptcha(httpOut.getBody())) {
                        strOptStringOrNull3 = VaultModelKt.optStringOrNull(jSONObject, "page");
                        if (strOptStringOrNull3 == null) {
                            strOptStringOrNull3 = VaultModelKt.optStringOrNull(jSONObject, ImagesContract.URL);
                        }
                        checkinResult = new CheckinResult(FolderEntity.ORIGIN_MANUAL, "需要手动 (captcha)", strOptStringOrNull3);
                    } else {
                        code = httpOut.getCode();
                        z = false;
                        if (200 <= code) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            checkinResult = new CheckinResult("error", "HTTP " + httpOut.getCode(), null, 4, null);
                        } else {
                            body = vaultSites.parseBody(httpOut.getBody());
                            strOptStringOrNull = VaultModelKt.optStringOrNull(jSONObject, "success_path");
                            if (strOptStringOrNull != null) {
                                objPath3 = vaultSites.path(body, strOptStringOrNull);
                                z3 = true;
                                if (Intrinsics.areEqual(objPath3, Boxing.boxBoolean(true))) {
                                    z5 = true;
                                } else {
                                    if (objPath3 != null) {
                                        string3 = objPath3.toString();
                                    } else {
                                        string3 = null;
                                    }
                                    if (Intrinsics.areEqual(string3, "true")) {
                                        z5 = true;
                                    } else {
                                        if (objPath3 != null) {
                                            string4 = objPath3.toString();
                                        } else {
                                            string4 = null;
                                        }
                                        if (Intrinsics.areEqual(string4, "0")) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                }
                                if (z5) {
                                }
                                z4 = z;
                                strOptStringOrNull2 = VaultModelKt.optStringOrNull(jSONObject, "message_path");
                                if (strOptStringOrNull2 == null) {
                                    objPath2 = INSTANCE.path(body, strOptStringOrNull2);
                                    if (objPath2 != null) {
                                        string = objPath2.toString();
                                    } else {
                                        string = null;
                                    }
                                    if (string == null) {
                                        if (z4) {
                                            string = "ok";
                                        } else {
                                            string = "failed";
                                        }
                                    }
                                } else if (z4) {
                                    string = "ok";
                                } else {
                                    string = "failed";
                                }
                                str4 = string;
                                String strOptStringOrNull7 = VaultModelKt.optStringOrNull(jSONObject, "points_path");
                                if (strOptStringOrNull7 == null) {
                                    string2 = null;
                                }
                                str5 = string2;
                                if (z4) {
                                    str6 = "ok";
                                } else {
                                    str6 = "error";
                                }
                                if (str5 != null) {
                                    str7 = str4 + " (+" + str5 + ")";
                                } else {
                                    str7 = str4;
                                }
                                checkinResult = new CheckinResult(str6, str7, null, 4, null);
                            } else {
                                z3 = true;
                            }
                            z = z3;
                            z4 = z;
                            strOptStringOrNull2 = VaultModelKt.optStringOrNull(jSONObject, "message_path");
                            if (strOptStringOrNull2 == null) {
                                objPath2 = INSTANCE.path(body, strOptStringOrNull2);
                                if (objPath2 != null) {
                                    string = objPath2.toString();
                                } else {
                                    string = null;
                                }
                                if (string == null) {
                                    if (z4) {
                                        string = "ok";
                                    } else {
                                        string = "failed";
                                    }
                                }
                            } else if (z4) {
                                string = "ok";
                            } else {
                                string = "failed";
                            }
                            str4 = string;
                            String strOptStringOrNull8 = VaultModelKt.optStringOrNull(jSONObject, "points_path");
                            if (strOptStringOrNull8 == null) {
                                string2 = null;
                            }
                            str5 = string2;
                            if (z4) {
                                str6 = "ok";
                            } else {
                                str6 = "error";
                            }
                            if (str5 != null) {
                                str7 = str4 + " (+" + str5 + ")";
                            } else {
                                str7 = str4;
                            }
                            checkinResult = new CheckinResult(str6, str7, null, 4, null);
                        }
                    }
                    vaultSites.record(context2, vaultEntry2, str2, checkinResult);
                    return checkinResult;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            jSONObject = i;
        }
    }

    private final void record(Context ctx, VaultEntry e, String actor, final CheckinResult r) {
        VaultStore.INSTANCE.updateStatus(ctx, e.getId(), new Function1() { // from class: com.openminis.app.mibot.vault.VaultSites$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VaultSites.record$lambda$37(r, (VaultStatus) obj);
            }
        });
        VaultStore.INSTANCE.log(ctx, e, actor, "checkin", Intrinsics.areEqual(r.getState(), "ok") ? "ok" : r.getState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VaultStatus record$lambda$37(CheckinResult $r, VaultStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((127 & 1) != 0 ? it.balance : null, (127 & 2) != 0 ? it.points : null, (127 & 4) != 0 ? it.credits : null, (127 & 8) != 0 ? it.quota : null, (127 & 16) != 0 ? it.expiry : null, (127 & 32) != 0 ? it.updatedAt : 0L, (127 & 64) != 0 ? it.error : null, (127 & 128) != 0 ? it.lastCheckinAt : System.currentTimeMillis(), (127 & 256) != 0 ? it.lastCheckinState : $r.getState(), (127 & 512) != 0 ? it.lastCheckinMessage : $r.getMessage());
    }
}
