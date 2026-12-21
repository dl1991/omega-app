package com.openminis.app.mikova.accounts;

import android.content.Context;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.mibot.vault.VaultCrypto;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccountStore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u001a\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000eH\u0002J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0018\u001a\u00020\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fJ\u0017\u0010#\u001a\u0004\u0018\u00010\u000f2\u0006\u0010$\u001a\u00020\u0011H\u0000¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011J$\u0010'\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u000f2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110)J\u000e\u0010*\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010+\u001a\u00020,2\u0006\u0010\u0018\u001a\u00020\u000fR\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006."}, d2 = {"Lcom/openminis/app/mikova/accounts/AccountStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "ctx", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "dir", "Ljava/io/File;", "lock", "byService", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "", "Lcom/openminis/app/mikova/accounts/ConnectedAccount;", "flat", "accounts", "Lkotlinx/coroutines/flow/StateFlow;", "getAccounts", "()Lkotlinx/coroutines/flow/StateFlow;", "fileFor", "serviceId", "loadAll", "persistService", "", "list", "accountsFor", "get", "id", "newId", "seal", "secret", "revealSecret", "account", "revealSecret$app_githubDebug", "add", "update", "transform", "Lkotlin/Function1;", "remove", "isConnected", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountStore {
    private static volatile AccountStore shared;
    private final StateFlow<List<ConnectedAccount>> accounts;
    private final MutableStateFlow<Map<String, List<ConnectedAccount>>> byService;
    private final Context ctx;
    private final File dir;
    private final MutableStateFlow<List<ConnectedAccount>> flat;
    private final Object lock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AccountStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.ctx = context.getApplicationContext();
        this.dir = new File(this.ctx.getFilesDir(), "mikova/accounts");
        this.lock = new Object();
        this.byService = StateFlowKt.MutableStateFlow(loadAll());
        this.flat = StateFlowKt.MutableStateFlow(CollectionsKt.flatten(this.byService.getValue().values()));
        this.accounts = FlowKt.asStateFlow(this.flat);
    }

    public final StateFlow<List<ConnectedAccount>> getAccounts() {
        return this.accounts;
    }

    private final File fileFor(String serviceId) {
        return new File(this.dir, serviceId + ".json");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:67:0x015d A[SYNTHETIC] */
    private final Map<String, List<ConnectedAccount>> loadAll() {
        Charset charset;
        Iterable $this$forEach$iv;
        Object objM13175constructorimpl;
        List listEmptyList;
        Collection destination$iv$iv;
        boolean z;
        AccountStore accountStore = this;
        if (!accountStore.dir.exists()) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap map = new LinkedHashMap();
        File[] fileArrListFiles = accountStore.dir.listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv2 = new ArrayList();
            int length = fileArrListFiles.length;
            int i = 0;
            while (true) {
                charset = null;
                if (i >= length) {
                    break;
                }
                File file = fileArrListFiles[i];
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.endsWith$default(name, ".json", false, 2, (Object) null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    destination$iv$iv2.add(file);
                }
                i++;
            }
            Iterable $this$forEach$iv2 = (List) destination$iv$iv2;
            for (Object element$iv : $this$forEach$iv2) {
                File f = (File) element$iv;
                String name2 = f.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String sid = StringsKt.removeSuffix(name2, (CharSequence) ".json");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.checkNotNull(f);
                    JSONArray a = new JSONArray(FilesKt.readText$default(f, charset, 1, charset));
                    Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
                    Collection destination$iv$iv3 = new ArrayList();
                    Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                    while (it.hasNext()) {
                        try {
                            int element$iv$iv$iv = ((IntIterator) it).nextInt();
                            JSONObject jSONObjectOptJSONObject = a.optJSONObject(element$iv$iv$iv);
                            if (jSONObjectOptJSONObject != null) {
                                destination$iv$iv = destination$iv$iv3;
                                destination$iv$iv.add(jSONObjectOptJSONObject);
                            } else {
                                destination$iv$iv = destination$iv$iv3;
                            }
                            destination$iv$iv3 = destination$iv$iv;
                            a = a;
                        } catch (Throwable th) {
                            th = th;
                            $this$forEach$iv = $this$forEach$iv2;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = listEmptyList;
                            }
                            List list = (List) objM13175constructorimpl;
                            map.put(sid, list);
                            charset = null;
                            accountStore = this;
                            $this$forEach$iv2 = $this$forEach$iv;
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv3;
                    ConnectedAccount.Companion companion3 = ConnectedAccount.INSTANCE;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        JSONObject p0 = (JSONObject) item$iv$iv;
                        Iterable $this$map$iv2 = $this$map$iv;
                        $this$forEach$iv = $this$forEach$iv2;
                        try {
                            destination$iv$iv4.add(companion3.fromJson(p0));
                            $this$forEach$iv2 = $this$forEach$iv;
                            $this$map$iv = $this$map$iv2;
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion4 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = listEmptyList;
                            }
                            List list2 = (List) objM13175constructorimpl;
                            map.put(sid, list2);
                            charset = null;
                            accountStore = this;
                            $this$forEach$iv2 = $this$forEach$iv;
                        }
                    }
                    $this$forEach$iv = $this$forEach$iv2;
                    objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv4);
                } catch (Throwable th3) {
                    th = th3;
                    $this$forEach$iv = $this$forEach$iv2;
                }
                listEmptyList = CollectionsKt.emptyList();
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = listEmptyList;
                }
                List list3 = (List) objM13175constructorimpl;
                map.put(sid, list3);
                charset = null;
                accountStore = this;
                $this$forEach$iv2 = $this$forEach$iv;
            }
        }
        return map;
    }

    private final void persistService(String serviceId, List<ConnectedAccount> list) throws Throwable {
        synchronized (this.lock) {
            try {
                try {
                    this.byService.setValue(MapsKt.plus(MapsKt.minus(this.byService.getValue(), serviceId), TuplesKt.to(serviceId, list)));
                    this.flat.setValue(CollectionsKt.flatten(this.byService.getValue().values()));
                    this.dir.mkdirs();
                    File f = fileFor(serviceId);
                    File tmp = new File(this.dir, f.getName() + ".tmp");
                    JSONArray arr = new JSONArray();
                    List<ConnectedAccount> $this$forEach$iv = list;
                    for (Object element$iv : $this$forEach$iv) {
                        ConnectedAccount it = (ConnectedAccount) element$iv;
                        arr.put(it.toJson());
                    }
                    String string = arr.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    FilesKt.writeText$default(tmp, string, null, 2, null);
                    tmp.renameTo(f);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final List<ConnectedAccount> accountsFor(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        List<ConnectedAccount> list = this.byService.getValue().get(serviceId);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final ConnectedAccount get(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.flat.getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ConnectedAccount it2 = (ConnectedAccount) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ConnectedAccount) element$iv;
            }
        }
        element$iv = null;
        return (ConnectedAccount) element$iv;
    }

    public final String newId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String seal(String secret) {
        Intrinsics.checkNotNullParameter(secret, "secret");
        return VaultCrypto.INSTANCE.encrypt(secret);
    }

    public final String revealSecret$app_githubDebug(ConnectedAccount account) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(account, "account");
        String it = account.getSecretEnc();
        if (it == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AccountStore accountStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(VaultCrypto.INSTANCE.decrypt(it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final ConnectedAccount add(ConnectedAccount account) throws Throwable {
        Intrinsics.checkNotNullParameter(account, "account");
        persistService(account.getServiceId(), CollectionsKt.plus((Collection<? extends ConnectedAccount>) accountsFor(account.getServiceId()), account));
        return account;
    }

    public final ConnectedAccount update(String id, Function1<? super ConnectedAccount, ConnectedAccount> transform) throws Throwable {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ConnectedAccount cur = get(id);
        if (cur == null) {
            return null;
        }
        ConnectedAccount next = transform.invoke(cur);
        String serviceId = next.getServiceId();
        Iterable $this$map$iv = accountsFor(next.getServiceId());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConnectedAccount it = (ConnectedAccount) item$iv$iv;
            if (Intrinsics.areEqual(it.getId(), id)) {
                it = next;
            }
            destination$iv$iv.add(it);
        }
        persistService(serviceId, (List) destination$iv$iv);
        return next;
    }

    public final void remove(String id) throws Throwable {
        Intrinsics.checkNotNullParameter(id, "id");
        ConnectedAccount cur = get(id);
        if (cur == null) {
            return;
        }
        String serviceId = cur.getServiceId();
        Iterable $this$filterNot$iv = accountsFor(cur.getServiceId());
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            ConnectedAccount it = (ConnectedAccount) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        persistService(serviceId, (List) destination$iv$iv);
    }

    public final boolean isConnected(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return !accountsFor(serviceId).isEmpty();
    }

    /* JADX INFO: compiled from: AccountStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/mikova/accounts/AccountStore$Companion;", "", "<init>", "()V", WebAppShortcutRepository.SCOPE_SHARED, "Lcom/openminis/app/mikova/accounts/AccountStore;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AccountStore shared(Context context) {
            AccountStore it;
            Intrinsics.checkNotNullParameter(context, "context");
            AccountStore accountStore = AccountStore.shared;
            if (accountStore == null) {
                synchronized (this) {
                    it = AccountStore.shared;
                    if (it == null) {
                        it = new AccountStore(context);
                        Companion companion = AccountStore.INSTANCE;
                        AccountStore.shared = it;
                    }
                }
                return it;
            }
            return accountStore;
        }
    }
}
