package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.sandbox.RootfsManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b0\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\tJ*\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001bJ\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0005J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginStore;", "", "<init>", "()V", "TAG", "", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "loaded", "", "storeDir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "file", "flow", "Lkotlinx/coroutines/flow/StateFlow;", "get", "fullName", "ensure", "", "put", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "update", "f", "Lkotlin/Function1;", "remove", "sandboxDir", "id", "persist", "parse", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginStore {
    private static final String TAG = "MibotPlugins";
    private static volatile boolean loaded;
    public static final PluginStore INSTANCE = new PluginStore();
    private static final MutableStateFlow<Map<String, InstalledPlugin>> state = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    public static final int $stable = 8;

    private PluginStore() {
    }

    public final File storeDir(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File $this$storeDir_u24lambda_u240 = new File(ctx.getFilesDir(), "mibot-plugins");
        $this$storeDir_u24lambda_u240.mkdirs();
        return $this$storeDir_u24lambda_u240;
    }

    private final File file(Context ctx) {
        return new File(storeDir(ctx), "installed.json");
    }

    public final StateFlow<Map<String, InstalledPlugin>> flow(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensure(ctx);
        return FlowKt.asStateFlow(state);
    }

    public final InstalledPlugin get(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        ensure(ctx);
        return state.getValue().get(fullName);
    }

    private final void ensure(Context ctx) {
        Object objM13175constructorimpl;
        if (loaded) {
            return;
        }
        synchronized (this) {
            if (loaded) {
                return;
            }
            MutableStateFlow<Map<String, InstalledPlugin>> mutableStateFlow = state;
            PluginStore pluginStore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(pluginStore.parse(FilesKt.readText$default(pluginStore.file(ctx), null, 1, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Map mapEmptyMap = MapsKt.emptyMap();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = mapEmptyMap;
            }
            mutableStateFlow.setValue((Map<String, InstalledPlugin>) objM13175constructorimpl);
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void put(Context ctx, InstalledPlugin p) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        ensure(ctx);
        synchronized (this) {
            state.setValue(MapsKt.plus(state.getValue(), TuplesKt.to(p.getFullName(), p)));
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void update(Context ctx, String fullName, Function1<? super InstalledPlugin, InstalledPlugin> f) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(f, "f");
        ensure(ctx);
        synchronized (this) {
            InstalledPlugin cur = state.getValue().get(fullName);
            if (cur == null) {
                return;
            }
            state.setValue(MapsKt.plus(state.getValue(), TuplesKt.to(fullName, f.invoke(cur))));
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void remove(Context ctx, String fullName) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        ensure(ctx);
        synchronized (this) {
            InstalledPlugin cur = state.getValue().get(fullName);
            if (cur == null) {
                return;
            }
            PluginStore pluginStore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(new File(cur.getDir()))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            PluginStore $this$remove_u24lambda_u247_u24lambda_u246 = INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                File fileSandboxDir = $this$remove_u24lambda_u247_u24lambda_u246.sandboxDir(ctx, cur.getId());
                Result.m13175constructorimpl(fileSandboxDir != null ? Boolean.valueOf(FilesKt.deleteRecursively(fileSandboxDir)) : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            state.setValue(MapsKt.minus(state.getValue(), fullName));
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final File sandboxDir(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        RootfsManager rf = RootfsManager.INSTANCE.getInstance(ctx);
        if (rf.isInstalled()) {
            return new File(rf.getRootfsDir(), "root/.mibot/plugins/" + id);
        }
        return null;
    }

    private final void persist(Context ctx) throws JSONException {
        Object objM13175constructorimpl;
        JSONObject o = new JSONObject();
        Iterable $this$forEach$iv = state.getValue().values();
        int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv) {
            InstalledPlugin p = (InstalledPlugin) element$iv;
            String fullName = p.getFullName();
            JSONObject $this$persist_u24lambda_u2413_u24lambda_u2412 = new JSONObject();
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("id", p.getId());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("installedAt", p.getInstalledAt());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("pushedAt", p.getPushedAt());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("ref", p.getRef());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("dir", p.getDir());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("size", p.getSizeBytes());
            $this$persist_u24lambda_u2413_u24lambda_u2412.put(NotificationCompat.CATEGORY_STATUS, p.getStatus().name());
            Map<String, Boolean> perms = p.getPerms();
            Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(perms.size()));
            Iterable $this$associateByTo$iv$iv$iv = perms.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                destination$iv$iv.put(it$iv$iv.getKey(), Boolean.valueOf(((Boolean) ((Map.Entry) element$iv$iv$iv).getValue()).booleanValue()));
                $i$f$forEach = $i$f$forEach;
                $this$forEach$iv = $this$forEach$iv;
            }
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            int $i$f$forEach2 = $i$f$forEach;
            $this$persist_u24lambda_u2413_u24lambda_u2412.put("perms", new JSONObject(destination$iv$iv));
            String it = p.getNote();
            if (it != null) {
                $this$persist_u24lambda_u2413_u24lambda_u2412.put(AppsAfterTask.KEY_NOTE, it);
            }
            HostResult it2 = p.getHost();
            if (it2 != null) {
                $this$persist_u24lambda_u2413_u24lambda_u2412.put("host", it2.toJson());
            }
            if (!p.getToolPolicy().isEmpty()) {
                $this$persist_u24lambda_u2413_u24lambda_u2412.put("toolPolicy", new JSONObject(p.getToolPolicy()));
            }
            Conversion c = p.getConversion();
            if (c != null) {
                JSONObject jSONObjectPut = new JSONObject().put("state", c.getState().name()).put("missing", new JSONArray((Collection) c.getMissing()));
                String reason = c.getReason();
                if (reason == null) {
                    reason = "";
                }
                $this$persist_u24lambda_u2413_u24lambda_u2412.put("conv", jSONObjectPut.put(HelperHandoff.KEY_REASON, reason).put("log", StringsKt.takeLast(c.getLog(), 12000)).put(MainScreenWatch.KEY_AT, c.getAt()));
            }
            Unit unit = Unit.INSTANCE;
            o.put(fullName, $this$persist_u24lambda_u2413_u24lambda_u2412);
            $i$f$forEach = $i$f$forEach2;
            $this$forEach$iv = $this$forEach$iv2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginStore $this$persist_u24lambda_u2414 = this;
            try {
                File file = $this$persist_u24lambda_u2414.file(ctx);
                String string = o.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                FilesKt.writeText$default(file, string, null, 2, null);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it3 != null) {
            Log.w(TAG, "persist: " + it3.getMessage());
        }
    }

    private final Map<String, InstalledPlugin> parse(String raw) {
        final JSONObject o = new JSONObject(raw);
        Iterator<String> itKeys = o.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PluginStore.parse$lambda$27(o, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair parse$lambda$27(JSONObject $o, String k) {
        Object objM13175constructorimpl;
        Map perms;
        Conversion conv;
        Map mapEmptyMap;
        List listEmptyList;
        PluginStore $this$parse_u24lambda_u2427_u24lambda_u2426 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = 0;
            JSONObject j = $o.getJSONObject(k);
            JSONObject pj = j.optJSONObject("perms");
            if (pj != null) {
                Iterator<String> itKeys = pj.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                Sequence $this$associateWith$iv = SequencesKt.asSequence(itKeys);
                LinkedHashMap result$iv = new LinkedHashMap();
                for (Object element$iv$iv : $this$associateWith$iv) {
                    String it = (String) element$iv$iv;
                    result$iv.put(element$iv$iv, Boolean.valueOf(pj.optBoolean(it)));
                }
                perms = result$iv;
            } else {
                perms = MapsKt.emptyMap();
            }
            JSONObject c = j.optJSONObject("conv");
            if (c != null) {
                String strOptString = c.optString("state");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                ConvState convStateValueOf = ConvState.valueOf(strOptString);
                JSONArray a = c.optJSONArray("missing");
                if (a != null) {
                    int length = a.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i2 = 0; i2 < length; i2++) {
                        int it2 = i2;
                        arrayList.add(a.optString(it2));
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                String strOptString2 = c.optString(HelperHandoff.KEY_REASON);
                if (StringsKt.isBlank(strOptString2)) {
                    strOptString2 = null;
                }
                String strOptString3 = c.optString("log");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                conv = new Conversion(convStateValueOf, listEmptyList, strOptString2, strOptString3, c.optLong(MainScreenWatch.KEY_AT));
            } else {
                conv = null;
            }
            Intrinsics.checkNotNull(k);
            String strOptString4 = j.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            long jOptLong = j.optLong("installedAt");
            long jOptLong2 = j.optLong("pushedAt");
            String strOptString5 = j.optString("ref");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            String strOptString6 = j.optString("dir");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            long jOptLong3 = j.optLong("size");
            String strOptString7 = j.optString(AppsAfterTask.KEY_NOTE);
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            PluginStatus pluginStatus = StringsKt.startsWith$default(strOptString7, "运行中", false, 2, (Object) null) ? PluginStatus.RUNNING : PluginStatus.IDLE;
            String strOptString8 = j.optString(AppsAfterTask.KEY_NOTE);
            if (StringsKt.isBlank(strOptString8)) {
                strOptString8 = null;
            }
            String str = strOptString8;
            HostResult hostResultFrom = HostResult.INSTANCE.from(j.optJSONObject("host"));
            JSONObject tp = j.optJSONObject("toolPolicy");
            if (tp != null) {
                Iterator<String> itKeys2 = tp.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                Sequence $this$associateWith$iv2 = SequencesKt.asSequence(itKeys2);
                Map result$iv2 = new LinkedHashMap();
                for (Object element$iv$iv2 : $this$associateWith$iv2) {
                    String it3 = (String) element$iv$iv2;
                    result$iv2.put(element$iv$iv2, tp.optString(it3));
                    $this$parse_u24lambda_u2427_u24lambda_u2426 = $this$parse_u24lambda_u2427_u24lambda_u2426;
                    i = i;
                }
                Map $this$filterValues$iv = result$iv2;
                LinkedHashMap result$iv3 = new LinkedHashMap();
                for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
                    String it4 = (String) entry$iv.getValue();
                    if (DshToolPolicy.Setting.INSTANCE.parse(it4) != null) {
                        result$iv3.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                }
                mapEmptyMap = result$iv3;
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            try {
                objM13175constructorimpl = Result.m13175constructorimpl(TuplesKt.to(k, new InstalledPlugin(k, strOptString4, jOptLong, jOptLong2, strOptString5, strOptString6, jOptLong3, pluginStatus, perms, conv, str, hostResultFrom, mapEmptyMap)));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return (Pair) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }
}
