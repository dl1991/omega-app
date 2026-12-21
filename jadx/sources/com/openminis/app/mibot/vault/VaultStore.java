package com.openminis.app.mibot.vault;

import android.content.Context;
import com.google.android.gms.common.util.GmsVersion;
import com.openminis.app.mibot.feed.Feed;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u001f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u001cJ\u0016\u0010\"\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cJ*\u0010#\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%J\u0006\u0010'\u001a\u00020\u001cJ\u001f\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0002\b)J0\u0010*\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001cJ\u000e\u0010.\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultStore;", "", "<init>", "()V", "MAX_AUDIT", "", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/vault/VaultEntry;", "_audit", "Lcom/openminis/app/mibot/vault/VaultAuditEvent;", "loaded", "", "lock", "dir", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "entriesFile", "auditFile", "ensureLoaded", "", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "audit", "get", "id", "", "persist", "persistAudit", "upsert", "entry", "newSecret", "delete", "updateStatus", "transform", "Lkotlin/Function1;", "Lcom/openminis/app/mibot/vault/VaultStatus;", "newId", "revealSecret", "revealSecret$app_githubDebug", "log", "actor", "action", "result", "seedDemo", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultStore {
    private static final int MAX_AUDIT = 500;
    private static volatile boolean loaded;
    public static final VaultStore INSTANCE = new VaultStore();
    private static final MutableStateFlow<List<VaultEntry>> _entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final MutableStateFlow<List<VaultAuditEvent>> _audit = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final Object lock = new Object();
    public static final int $stable = 8;

    private VaultStore() {
    }

    private final File dir(Context ctx) {
        File $this$dir_u24lambda_u240 = new File(ctx.getApplicationContext().getFilesDir(), "vault");
        $this$dir_u24lambda_u240.mkdirs();
        return $this$dir_u24lambda_u240;
    }

    private final File entriesFile(Context ctx) {
        return new File(dir(ctx), "vault.json");
    }

    private final File auditFile(Context ctx) {
        return new File(dir(ctx), "audit.json");
    }

    public final void ensureLoaded(Context ctx) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        synchronized (lock) {
            if (loaded) {
                return;
            }
            MutableStateFlow<List<VaultEntry>> mutableStateFlow = _entries;
            VaultStore vaultStore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                List<JSONObject> listObjects = VaultModelKt.objects(new JSONArray(FilesKt.readText$default(vaultStore.entriesFile(ctx), null, 1, null)));
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects, 10));
                Iterator<T> it = listObjects.iterator();
                while (it.hasNext()) {
                    arrayList.add(VaultEntry.INSTANCE.fromJson((JSONObject) it.next()));
                }
                objM13175constructorimpl = Result.m13175constructorimpl(arrayList);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = listEmptyList;
            }
            mutableStateFlow.setValue((List<VaultEntry>) objM13175constructorimpl);
            MutableStateFlow<List<VaultAuditEvent>> mutableStateFlow2 = _audit;
            VaultStore vaultStore2 = INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                List<JSONObject> listObjects2 = VaultModelKt.objects(new JSONArray(FilesKt.readText$default(vaultStore2.auditFile(ctx), null, 1, null)));
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects2, 10));
                Iterator<T> it2 = listObjects2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(VaultAuditEvent.INSTANCE.fromJson((JSONObject) it2.next()));
                }
                objM13175constructorimpl2 = Result.m13175constructorimpl(arrayList2);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList2 = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = listEmptyList2;
            }
            mutableStateFlow2.setValue((List<VaultAuditEvent>) objM13175constructorimpl2);
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final StateFlow<List<VaultEntry>> entries(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensureLoaded(ctx);
        return FlowKt.asStateFlow(_entries);
    }

    public final StateFlow<List<VaultAuditEvent>> audit(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensureLoaded(ctx);
        return FlowKt.asStateFlow(_audit);
    }

    public final VaultEntry get(Context ctx, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        ensureLoaded(ctx);
        Iterator<T> it = _entries.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            VaultEntry it2 = (VaultEntry) next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (VaultEntry) next;
            }
        }
        next = null;
        return (VaultEntry) next;
    }

    private final void persist(Context ctx) {
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = _entries.getValue();
        for (Object element$iv : $this$forEach$iv) {
            VaultEntry it = (VaultEntry) element$iv;
            arr.put(it.toJson());
        }
        File f = entriesFile(ctx);
        File tmp = new File(f.getParentFile(), f.getName() + ".tmp");
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(tmp, string, null, 2, null);
        tmp.renameTo(f);
    }

    private final void persistAudit(Context ctx) {
        JSONArray arr = new JSONArray();
        Iterable $this$forEach$iv = _audit.getValue();
        for (Object element$iv : $this$forEach$iv) {
            VaultAuditEvent it = (VaultAuditEvent) element$iv;
            arr.put(it.toJson());
        }
        File fileAuditFile = auditFile(ctx);
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FilesKt.writeText$default(fileAuditFile, string, null, 2, null);
    }

    public final VaultEntry upsert(Context ctx, VaultEntry entry, String newSecret) {
        String enc;
        VaultEntry saved;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ensureLoaded(ctx);
        synchronized (lock) {
            try {
                if (newSecret == null) {
                    enc = entry.getSecretEnc();
                } else {
                    enc = newSecret.length() == 0 ? null : VaultCrypto.INSTANCE.encrypt(newSecret);
                }
                saved = entry.copy((32511 & 1) != 0 ? entry.id : null, (32511 & 2) != 0 ? entry.site : null, (32511 & 4) != 0 ? entry.username : null, (32511 & 8) != 0 ? entry.category : null, (32511 & 16) != 0 ? entry.secretEnc : enc, (32511 & 32) != 0 ? entry.notes : null, (32511 & 64) != 0 ? entry.permission : null, (32511 & 128) != 0 ? entry.manifestId : null, (32511 & 256) != 0 ? entry.status : null, (32511 & 512) != 0 ? entry.serviceId : null, (32511 & 1024) != 0 ? entry.kind : null, (32511 & 2048) != 0 ? entry.member : null, (32511 & 4096) != 0 ? entry.identity : null, (32511 & 8192) != 0 ? entry.createdAt : 0L, (32511 & 16384) != 0 ? entry.updatedAt : System.currentTimeMillis());
                List<VaultEntry> mutableList = CollectionsKt.toMutableList((Collection) _entries.getValue());
                int index$iv = 0;
                Iterator<VaultEntry> it = mutableList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object item$iv = it.next();
                        VaultEntry it2 = (VaultEntry) item$iv;
                        if (Intrinsics.areEqual(it2.getId(), saved.getId())) {
                            break;
                        }
                        index$iv++;
                    } else {
                        index$iv = -1;
                        break;
                    }
                }
                int i = index$iv;
                if (i >= 0) {
                    mutableList.set(i, saved);
                } else {
                    mutableList.add(saved);
                }
                _entries.setValue(mutableList);
                INSTANCE.persist(ctx);
                String str = newSecret;
                if (!(str == null || str.length() == 0)) {
                    Feed feed = Feed.INSTANCE;
                    String serviceId = saved.getServiceId();
                    if (serviceId == null) {
                        serviceId = saved.getSite();
                    }
                    feed.m9854keySavedgIAlus(ctx, serviceId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return saved;
    }

    public final void delete(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        ensureLoaded(ctx);
        synchronized (lock) {
            MutableStateFlow<List<VaultEntry>> mutableStateFlow = _entries;
            Iterable $this$filterNot$iv = _entries.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                VaultEntry it = (VaultEntry) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void updateStatus(Context ctx, String id, Function1<? super VaultStatus, VaultStatus> transform) {
        VaultEntry vaultEntryCopy;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ensureLoaded(ctx);
        synchronized (lock) {
            MutableStateFlow<List<VaultEntry>> mutableStateFlow = _entries;
            Iterable $this$map$iv = _entries.getValue();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                VaultEntry it = (VaultEntry) item$iv$iv;
                if (Intrinsics.areEqual(it.getId(), id)) {
                    VaultStatus status = it.getStatus();
                    if (status == null) {
                        status = new VaultStatus(null, null, null, null, null, 0L, null, 0L, null, null, 1023, null);
                    }
                    vaultEntryCopy = it.copy((32511 & 1) != 0 ? it.id : null, (32511 & 2) != 0 ? it.site : null, (32511 & 4) != 0 ? it.username : null, (32511 & 8) != 0 ? it.category : null, (32511 & 16) != 0 ? it.secretEnc : null, (32511 & 32) != 0 ? it.notes : null, (32511 & 64) != 0 ? it.permission : null, (32511 & 128) != 0 ? it.manifestId : null, (32511 & 256) != 0 ? it.status : transform.invoke(status), (32511 & 512) != 0 ? it.serviceId : null, (32511 & 1024) != 0 ? it.kind : null, (32511 & 2048) != 0 ? it.member : null, (32511 & 4096) != 0 ? it.identity : null, (32511 & 8192) != 0 ? it.createdAt : 0L, (32511 & 16384) != 0 ? it.updatedAt : 0L);
                } else {
                    vaultEntryCopy = it;
                }
                destination$iv$iv.add(vaultEntryCopy);
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            INSTANCE.persist(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String newId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String revealSecret$app_githubDebug(Context ctx, VaultEntry entry) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(entry, "entry");
        String it = entry.getSecretEnc();
        if (it == null) {
            return null;
        }
        VaultStore vaultStore = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(VaultCrypto.INSTANCE.decrypt(it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final void log(Context ctx, VaultEntry entry, String actor, String action, String result) {
        String id;
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(result, "result");
        ensureLoaded(ctx);
        synchronized (lock) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (entry == null || (id = entry.getId()) == null) {
                id = "-";
            }
            String str2 = id;
            if (entry != null) {
                String str3 = entry.getSite() + ScheduledTaskDetailModel.CARD_SEPARATOR + entry.getUsername();
                str = str3 == null ? "-" : str3;
            }
            VaultAuditEvent ev = new VaultAuditEvent(jCurrentTimeMillis, str2, str, actor, StringsKt.take(action, 160), result);
            _audit.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf(ev), (Iterable) _audit.getValue()), 500));
            INSTANCE.persistAudit(ctx);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void seedDemo(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ensureLoaded(ctx);
        if (_entries.getValue().isEmpty()) {
            long now = System.currentTimeMillis();
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = "openrouter.ai";
            String str6 = "me@example.com";
            String str7 = "AI 服务";
            String str8 = "openrouter";
            upsert(ctx, new VaultEntry(newId(), str5, str6, str7, str2, str3, VaultPermission.AUTO, str8, new VaultStatus(null, null, "$4.82", "50 req/day", null, now - ((long) 3600000), null, 0L, null, null, 979, null), null, null, str, str4, 0L, 0L, 32304, null), "sk-or-demo");
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str9 = null;
            String str10 = null;
            long j = 0;
            long j2 = 0;
            upsert(ctx, new VaultEntry(newId(), "cloud.siliconflow.cn", "13800000000", "AI 服务", str2, str3, VaultPermission.ASK, "siliconflow", new VaultStatus("¥14.00", null, null, null, null, now - ((long) GmsVersion.VERSION_PARMESAN), null, 0L, null, null, 990, null), str9, str10, str, str4, j, j2, 32304, defaultConstructorMarker), "sk-demo");
            String str11 = null;
            String str12 = "mail.example.com";
            String str13 = "work@example.com";
            String str14 = "邮箱";
            upsert(ctx, new VaultEntry(newId(), str12, str13, str14, str2, str3, VaultPermission.ASK, str11, null, str9, str10, str, str4, j, j2, 32688, defaultConstructorMarker), "demo");
            String str15 = "vps.example.net";
            String str16 = "root";
            String str17 = "云服务器";
            upsert(ctx, new VaultEntry(newId(), str15, str16, str17, str2, str3, VaultPermission.DISABLED, str11, new VaultStatus(null, null, null, null, "2027-03-01", now - ((long) 86400000), null, 0L, null, null, 975, null), null, str10, str, str4, 0L, 0L, 32432, null), "demo");
            log(ctx, (VaultEntry) CollectionsKt.firstOrNull((List) _entries.getValue()), "agent", "browser_use: sign in", "allowed");
        }
    }
}
