package com.openminis.app.debug;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.backup.BackupCategory;
import com.openminis.app.backup.BackupExporter;
import com.openminis.app.backup.BackupImporter;
import com.openminis.app.backup.BackupZip;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BackupDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\f\u0010\u0010\u001a\u00020\u000e*\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/debug/BackupDebugMethods;", "", "<init>", "()V", "app", "Lcom/openminis/app/MinisApp;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "categories", "", "Lcom/openminis/app/backup/BackupCategory;", "params", "Lorg/json/JSONObject;", "default", "toJson", "Lcom/openminis/app/data/model/SubAgentDefinition;", "subAgentsList", "subAgentsUpsert", "subAgentsDelete", "backupExport", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupRestore", "remotesAddWebdav", "remotesRemove", "backupUpload", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupDebugMethods {
    public static final int $stable = 0;
    public static final BackupDebugMethods INSTANCE = new BackupDebugMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.BackupDebugMethods$backupExport$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BackupDebugMethods", f = "BackupDebugMethods.kt", i = {0}, l = {91}, m = "backupExport", n = {"a"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDebugMethods.this.backupExport(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BackupDebugMethods$backupRestore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BackupDebugMethods", f = "BackupDebugMethods.kt", i = {0}, l = {116}, m = "backupRestore", n = {"work"}, s = {"L$0"})
    static final class C00181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupDebugMethods.this.backupRestore(null, null, (Continuation) this);
        }
    }

    private BackupDebugMethods() {
    }

    private final MinisApp app(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp;
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    private final ProviderRepository repo(Context context) throws RPCException {
        ProviderRepository r = app(context).getProviderRepositoryOrNull();
        if (r == null) {
            throw new RPCException(-32000, "provider repository unavailable");
        }
        r.ensureConfigLoaded$app_githubDebug();
        return r;
    }

    private final Set<BackupCategory> categories(JSONObject params, Set<? extends BackupCategory> set) throws JSONException, RPCException {
        JSONArray arr;
        Object element$iv;
        JSONArray arr2 = params.optJSONArray("categories");
        if (arr2 == null) {
            return set;
        }
        Iterable $this$map$iv = RangesKt.until(0, arr2.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            String key = arr2.getString(item$iv$iv);
            Iterable $this$firstOrNull$iv = BackupCategory.getEntries();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (it2.hasNext()) {
                    element$iv = it2.next();
                    BackupCategory it3 = (BackupCategory) element$iv;
                    arr = arr2;
                    if (Intrinsics.areEqual(it3.getKey(), key)) {
                        break;
                    }
                    arr2 = arr;
                } else {
                    arr = arr2;
                    element$iv = null;
                    break;
                }
            }
            BackupCategory backupCategory = (BackupCategory) element$iv;
            if (backupCategory == null) {
                throw new RPCException(-32602, "unknown category '" + key + "' (known: " + CollectionsKt.joinToString$default(BackupCategory.getEntries(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.BackupDebugMethods$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return BackupDebugMethods.categories$lambda$2$lambda$1((BackupCategory) obj);
                    }
                }, 31, (Object) null) + ")");
            }
            destination$iv$iv.add(backupCategory);
            arr2 = arr;
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence categories$lambda$2$lambda$1(BackupCategory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    private final JSONObject toJson(SubAgentDefinition $this$toJson) throws JSONException {
        Object objName;
        JSONObject $this$toJson_u24lambda_u243 = new JSONObject();
        $this$toJson_u24lambda_u243.put("id", $this$toJson.getId());
        $this$toJson_u24lambda_u243.put("name", $this$toJson.getName());
        $this$toJson_u24lambda_u243.put("description", $this$toJson.getDescription());
        $this$toJson_u24lambda_u243.put("instructions", $this$toJson.getInstructions());
        Object modelGroupId = $this$toJson.getModelGroupId();
        if (modelGroupId == null) {
            modelGroupId = JSONObject.NULL;
        }
        $this$toJson_u24lambda_u243.put("modelGroupId", modelGroupId);
        ThinkingLevel thinkingLevelOverride = $this$toJson.getThinkingLevelOverride();
        if (thinkingLevelOverride == null || (objName = thinkingLevelOverride.name()) == null) {
            objName = JSONObject.NULL;
        }
        $this$toJson_u24lambda_u243.put("thinkingLevelOverride", objName);
        $this$toJson_u24lambda_u243.put("isBuiltIn", $this$toJson.isBuiltIn());
        $this$toJson_u24lambda_u243.put("sortOrder", $this$toJson.getSortOrder());
        $this$toJson_u24lambda_u243.put("updatedAt", $this$toJson.getUpdatedAt());
        return $this$toJson_u24lambda_u243;
    }

    public final JSONObject subAgentsList(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        Iterable $this$map$iv = repo(context).getSubAgents();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubAgentDefinition it = (SubAgentDefinition) item$iv$iv;
            destination$iv$iv.add(INSTANCE.toJson(it));
        }
        JSONObject jSONObjectPut = jSONObject.put("subAgents", new JSONArray(destination$iv$iv));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject subAgentsUpsert(Context context, JSONObject params) throws JSONException, RPCException {
        SubAgentDefinition subAgentDefinition;
        ThinkingLevel orNull;
        SubAgentDefinition subAgentDefinition2;
        String description;
        String instructions;
        Object element$iv;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository r = repo(context);
        String strOptString = params.optString("name");
        if (StringsKt.isBlank(strOptString)) {
            throw new RPCException(-32602, "Missing 'name'");
        }
        String name = strOptString;
        String id = params.optString("id");
        Intrinsics.checkNotNull(id);
        if (StringsKt.isBlank(id)) {
            id = null;
        }
        if (id != null) {
            Iterable $this$firstOrNull$iv = r.getSubAgents();
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((SubAgentDefinition) element$iv).getId(), id));
            subAgentDefinition = (SubAgentDefinition) element$iv;
        } else {
            subAgentDefinition = null;
        }
        SubAgentDefinition existing = subAgentDefinition;
        String it2 = params.optString("thinkingLevelOverride");
        Intrinsics.checkNotNull(it2);
        if (StringsKt.isBlank(it2)) {
            it2 = null;
        }
        if (it2 != null) {
            orNull = ThinkingLevel.Companion.parseOrNull(it2);
            if (orNull == null) {
                throw new RPCException(-32602, "bad thinkingLevelOverride '" + it2 + "'");
            }
        } else {
            orNull = null;
        }
        ThinkingLevel level = orNull;
        if (existing == null) {
            Intrinsics.checkNotNull(name);
            subAgentDefinition2 = new SubAgentDefinition((String) null, name, "", (String) null, (String) null, (ThinkingLevel) null, false, 0, 0L, 505, (DefaultConstructorMarker) null);
        } else {
            subAgentDefinition2 = existing;
        }
        Intrinsics.checkNotNull(name);
        String str = "";
        if (existing == null || (description = existing.getDescription()) == null) {
            description = "";
        }
        String strOptString2 = params.optString("description", description);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        if (existing != null && (instructions = existing.getInstructions()) != null) {
            str = instructions;
        }
        String strOptString3 = params.optString("instructions", str);
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        SubAgentDefinition def = SubAgentDefinition.copy$default(subAgentDefinition2, (String) null, name, strOptString2, strOptString3, (String) null, level == null ? existing != null ? existing.getThinkingLevelOverride() : null : level, false, 0, 0L, 465, (Object) null);
        r.upsertSubAgent(def);
        JSONObject jSONObjectPut = new JSONObject().put("id", def.getId());
        Iterable $this$map$iv = r.getSubAgents();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(INSTANCE.toJson((SubAgentDefinition) item$iv$iv));
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("subAgents", new JSONArray(destination$iv$iv));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    public final JSONObject subAgentsDelete(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository r = repo(context);
        String strOptString = params.optString("id");
        if (StringsKt.isBlank(strOptString)) {
            throw new RPCException(-32602, "Missing 'id'");
        }
        String id = strOptString;
        Intrinsics.checkNotNull(id);
        r.deleteSubAgent(id);
        JSONObject jSONObjectPut = new JSONObject().put("deleted", id).put("remaining", r.getSubAgents().size());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object backupExport(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        MinisApp a;
        Object objExport$default;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                a = app(context);
                Set<BackupCategory> setCategories = categories(params, SetsKt.setOf(BackupCategory.PROVIDERS));
                Intrinsics.checkNotNull(setCategories);
                BackupExporter backupExporter = new BackupExporter((Context) a, AppDatabase.Companion.getInstance((Context) a));
                BackupExporter.Options options = new BackupExporter.Options(setCategories, (Long) null, params.optBoolean("includeCredentials", false), (String) null, 0L, 26, (DefaultConstructorMarker) null);
                anonymousClass1.L$0 = a;
                anonymousClass1.label = 1;
                objExport$default = BackupExporter.export$default(backupExporter, options, (Function1) null, anonymousClass1, 2, (Object) null);
                if (objExport$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                MinisApp a2 = (MinisApp) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                a = a2;
                objExport$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BackupExporter.Summary summary = (BackupExporter.Summary) objExport$default;
        File $this$backupExport_u24lambda_u2413 = new File(a.getFilesDir(), "debug-backup");
        $this$backupExport_u24lambda_u2413.mkdirs();
        File out = new File($this$backupExport_u24lambda_u2413, summary.getPackageFile().getName());
        FilesKt.copyTo$default(summary.getPackageFile(), out, true, 0, 4, (Object) null);
        JSONObject $this$backupExport_u24lambda_u2414 = new JSONObject();
        $this$backupExport_u24lambda_u2414.put("path", out.getAbsolutePath());
        $this$backupExport_u24lambda_u2414.put("bytes", out.length());
        $this$backupExport_u24lambda_u2414.put("backupId", summary.getBackupId());
        $this$backupExport_u24lambda_u2414.put("members", new JSONArray((Collection) BackupZip.INSTANCE.listEntries(out)));
        return $this$backupExport_u24lambda_u2414;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f1 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:27:0x00d6, B:29:0x00f1, B:30:0x00f3, B:31:0x013b, B:33:0x0141, B:35:0x018c, B:36:0x018e, B:37:0x019e, B:24:0x00cf), top: B:50:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0141 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:27:0x00d6, B:29:0x00f1, B:30:0x00f3, B:31:0x013b, B:33:0x0141, B:35:0x018c, B:36:0x018e, B:37:0x019e, B:24:0x00cf), top: B:50:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:35:0x018c A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:27:0x00d6, B:29:0x00f1, B:30:0x00f3, B:31:0x013b, B:33:0x0141, B:35:0x018c, B:36:0x018e, B:37:0x019e, B:24:0x00cf), top: B:50:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:58:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object backupRestore(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws Throwable {
        C00181 c00181;
        File work;
        File work2;
        Object objImport$default;
        int i;
        Object sourcePlatform;
        Collection destination$iv$iv;
        Object failed;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            if ((c00181.label & Integer.MIN_VALUE) != 0) {
                c00181.label -= Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        C00181 c00182 = c00181;
        Object $result = c00182.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00182.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context context2 = app(context);
                String strOptString = params.optString("path");
                if (StringsKt.isBlank(strOptString)) {
                    throw new RPCException(-32602, "Missing 'path'");
                }
                File pkg = new File(strOptString);
                if (!pkg.isFile()) {
                    throw new RPCException(-32602, "no package at " + pkg.getAbsolutePath());
                }
                File work3 = new File(context2.getCacheDir(), "debug-restore-" + System.currentTimeMillis());
                try {
                    BackupZip.extract$default(BackupZip.INSTANCE, pkg, work3, (Function1) null, 4, (Object) null);
                    BackupImporter backupImporter = new BackupImporter(context2, AppDatabase.Companion.getInstance(context2));
                    BackupImporter.Options options = new BackupImporter.Options(categories(params, null), false, (String) null, 6, (DefaultConstructorMarker) null);
                    c00182.L$0 = work3;
                    c00182.label = 1;
                    work2 = work3;
                    try {
                        objImport$default = BackupImporter.import$default(backupImporter, work3, options, (Function1) null, (Function1) null, c00182, 12, (Object) null);
                        if (objImport$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BackupImporter.Report report = (BackupImporter.Report) objImport$default;
                        JSONObject $this$backupRestore_u24lambda_u2418 = new JSONObject();
                        i = 0;
                        $this$backupRestore_u24lambda_u2418.put("backupId", report.getBackupId());
                        sourcePlatform = report.getSourcePlatform();
                        if (sourcePlatform == null) {
                            sourcePlatform = JSONObject.NULL;
                        }
                        $this$backupRestore_u24lambda_u2418.put("sourcePlatform", sourcePlatform);
                        $this$backupRestore_u24lambda_u2418.put("integrityChecked", report.getIntegrityChecked());
                        $this$backupRestore_u24lambda_u2418.put("integrityFailed", new JSONArray((Collection) report.getIntegrityFailed()));
                        $this$backupRestore_u24lambda_u2418.put("warnings", new JSONArray((Collection) report.getWarnings()));
                        Iterable $this$map$iv = report.getCategories();
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            BackupImporter.CategoryReport c = (BackupImporter.CategoryReport) item$iv$iv;
                            JSONObject $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416 = new JSONObject();
                            int i2 = i;
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("category", c.getCategory());
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("imported", c.getImported());
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("updated", c.getUpdated());
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("skipped", c.getSkipped());
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("unreadable", c.getUnreadable());
                            failed = c.getFailed();
                            if (failed == null) {
                                failed = JSONObject.NULL;
                            }
                            $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416.put("failed", failed);
                            destination$iv$iv.add($this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416);
                            i = i2;
                        }
                        $this$backupRestore_u24lambda_u2418.put("categories", new JSONArray(destination$iv$iv));
                        FilesKt.deleteRecursively(work2);
                        return $this$backupRestore_u24lambda_u2418;
                    } catch (Throwable th) {
                        th = th;
                        work = work2;
                        FilesKt.deleteRecursively(work);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    work = work3;
                    FilesKt.deleteRecursively(work);
                    throw th;
                }
            case 1:
                work = (File) c00182.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    work2 = work;
                    objImport$default = $result;
                    BackupImporter.Report report2 = (BackupImporter.Report) objImport$default;
                    JSONObject $this$backupRestore_u24lambda_u2419 = new JSONObject();
                    i = 0;
                    $this$backupRestore_u24lambda_u2419.put("backupId", report2.getBackupId());
                    sourcePlatform = report2.getSourcePlatform();
                    if (sourcePlatform == null) {
                        sourcePlatform = JSONObject.NULL;
                    }
                    $this$backupRestore_u24lambda_u2419.put("sourcePlatform", sourcePlatform);
                    $this$backupRestore_u24lambda_u2419.put("integrityChecked", report2.getIntegrityChecked());
                    $this$backupRestore_u24lambda_u2419.put("integrityFailed", new JSONArray((Collection) report2.getIntegrityFailed()));
                    $this$backupRestore_u24lambda_u2419.put("warnings", new JSONArray((Collection) report2.getWarnings()));
                    Iterable $this$map$iv2 = report2.getCategories();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r10.hasNext()) {
                        BackupImporter.CategoryReport c2 = (BackupImporter.CategoryReport) item$iv$iv;
                        JSONObject $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417 = new JSONObject();
                        int i3 = i;
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("category", c2.getCategory());
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("imported", c2.getImported());
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("updated", c2.getUpdated());
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("skipped", c2.getSkipped());
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("unreadable", c2.getUnreadable());
                        failed = c2.getFailed();
                        if (failed == null) {
                            failed = JSONObject.NULL;
                        }
                        $this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417.put("failed", failed);
                        destination$iv$iv.add($this$backupRestore_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417);
                        i = i3;
                    }
                    $this$backupRestore_u24lambda_u2419.put("categories", new JSONArray(destination$iv$iv));
                    FilesKt.deleteRecursively(work2);
                    return $this$backupRestore_u24lambda_u2419;
                } catch (Throwable th3) {
                    th = th3;
                    FilesKt.deleteRecursively(work);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final JSONObject remotesAddWebdav(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("name");
        if (StringsKt.isBlank(strOptString)) {
            throw new RPCException(-32602, "Missing 'name'");
        }
        String name = strOptString;
        String strOptString2 = params.optString("url");
        if (StringsKt.isBlank(strOptString2)) {
            throw new RPCException(-32602, "Missing 'url'");
        }
        String url = strOptString2;
        RcloneRemoteStore store = new RcloneRemoteStore(context);
        Intrinsics.checkNotNull(name);
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("url", url), TuplesKt.to("vendor", "other"), TuplesKt.to("user", params.optString("user", "test"))});
        String strOptString3 = params.optString("password", "test");
        String strOptString4 = params.optString("path", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        RcloneRemoteStore.add$default(store, name, "webdav", mapMapOf, strOptString3, strOptString4, false, 32, (Object) null);
        store.setEnabled(name, false);
        JSONObject jSONObjectPut = new JSONObject().put("added", name).put("enabled", false);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject remotesRemove(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("name");
        if (StringsKt.isBlank(strOptString)) {
            throw new RPCException(-32602, "Missing 'name'");
        }
        String name = strOptString;
        RcloneRemoteStore rcloneRemoteStore = new RcloneRemoteStore(context);
        Intrinsics.checkNotNull(name);
        rcloneRemoteStore.remove(name);
        JSONObject jSONObjectPut = new JSONObject().put("removed", name);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00fc  */
    public final JSONObject backupUpload(Context context, JSONObject params) throws JSONException, RPCException {
        Thread $this$backupUpload_u24lambda_u2425;
        Object outcome;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("path");
        if (StringsKt.isBlank(strOptString)) {
            throw new RPCException(-32602, "Missing 'path'");
        }
        File file = new File(strOptString);
        if (!file.isFile()) {
            throw new RPCException(-32602, "no package at " + file.getAbsolutePath());
        }
        RcloneRemoteStore store = new RcloneRemoteStore(context);
        String strOptString2 = params.optString("remote");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        RcloneRemoteStore.Remote remote = store.remote(strOptString2);
        if (remote == null) {
            throw new RPCException(-32602, "no destination named '" + params.optString("remote") + "'");
        }
        store.syncToRclone();
        final long cancelAfter = params.optLong("cancelAfterMs", -1L);
        long started = System.currentTimeMillis();
        final AtomicBoolean cancelled = new AtomicBoolean(false);
        if (cancelAfter >= 0) {
            $this$backupUpload_u24lambda_u2425 = new Thread(new Runnable() { // from class: com.openminis.app.debug.BackupDebugMethods$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BackupDebugMethods.backupUpload$lambda$24(cancelled, cancelAfter);
                }
            });
            $this$backupUpload_u24lambda_u2425.setDaemon(true);
            $this$backupUpload_u24lambda_u2425.start();
        } else {
            $this$backupUpload_u24lambda_u2425 = null;
        }
        Thread timer = $this$backupUpload_u24lambda_u2425;
        try {
            Result.Companion companion = Result.Companion;
            BackupDebugMethods backupDebugMethods = this;
            RcloneChunkedUpload.upload$default(new RcloneChunkedUpload(context), file, remote, "", new Function0() { // from class: com.openminis.app.debug.BackupDebugMethods$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return Boolean.valueOf(cancelled.get());
                }
            }, (Function1) null, 16, (Object) null);
            outcome = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            outcome = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (timer != null) {
            timer.interrupt();
        }
        Throwable e = Result.exceptionOrNull-impl(outcome);
        JSONObject $this$backupUpload_u24lambda_u2429 = new JSONObject();
        $this$backupUpload_u24lambda_u2429.put("ok", Result.isSuccess-impl(outcome));
        $this$backupUpload_u24lambda_u2429.put("elapsedMs", System.currentTimeMillis() - started);
        $this$backupUpload_u24lambda_u2429.put("cancelRequested", cancelled.get());
        if (e != null) {
            obj = e.getClass().getSimpleName() + ": " + e.getMessage();
            if (obj == null) {
                obj = JSONObject.NULL;
            }
        } else {
            obj = JSONObject.NULL;
        }
        $this$backupUpload_u24lambda_u2429.put("error", obj);
        return $this$backupUpload_u24lambda_u2429;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void backupUpload$lambda$24(AtomicBoolean $cancelled, long $cancelAfter) {
        BackupDebugMethods backupDebugMethods = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            Thread.sleep($cancelAfter);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        $cancelled.set(true);
    }
}
