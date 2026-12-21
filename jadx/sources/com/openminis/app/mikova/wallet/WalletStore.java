package com.openminis.app.mikova.wallet;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.shell.HelperHandoff;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: WalletStore.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012J\u0006\u0010\u0017\u001a\u00020\u0015J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0002J\b\u0010\u001a\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/mikova/wallet/WalletStore;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/mikova/wallet/WalletState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "add", "Lcom/openminis/app/mikova/wallet/WalletTransaction;", HintConstants.AUTOFILL_HINT_NAME, "", "amountCents", "", AppsAfterTask.KEY_NOTE, "setBalance", "", "balanceCents", "reset", "persist", HelperHandoff.KEY_NEXT, "load", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletStore {
    private final File file;
    private final MutableStateFlow<WalletState> mutable;
    private final StateFlow<WalletState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WalletStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.mutable = StateFlowKt.MutableStateFlow(load());
        this.state = FlowKt.asStateFlow(this.mutable);
    }

    public final StateFlow<WalletState> getState() {
        return this.state;
    }

    public static /* synthetic */ WalletTransaction add$default(WalletStore walletStore, String str, long j, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return walletStore.add(str, j, str2);
    }

    public final synchronized WalletTransaction add(String name, long amountCents, String note) {
        WalletTransaction tx;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(note, "note");
        tx = new WalletTransaction(null, name, 0L, amountCents, note, 5, null);
        WalletState s = this.mutable.getValue();
        persist(s.copy(s.getBalanceCents() + amountCents, CollectionsKt.plus((Collection) CollectionsKt.listOf(tx), (Iterable) s.getTransactions())));
        return tx;
    }

    public final synchronized void setBalance(long balanceCents) {
        persist(WalletState.copy$default(this.mutable.getValue(), balanceCents, null, 2, null));
    }

    public final synchronized void reset() {
        persist(new WalletState(0L, null, 3, null));
    }

    private final void persist(WalletState next) throws IOException {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, "version", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "balanceCents", Long.valueOf(next.getBalanceCents()));
        Iterable $this$map$iv = next.getTransactions();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            WalletTransaction tx = (WalletTransaction) item$iv$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "id", tx.getId());
            JsonElementBuildersKt.put(builder$iv2, HintConstants.AUTOFILL_HINT_NAME, tx.getName());
            JsonElementBuildersKt.put(builder$iv2, "time", Long.valueOf(tx.getTime()));
            JsonElementBuildersKt.put(builder$iv2, "amountCents", Long.valueOf(tx.getAmountCents()));
            JsonElementBuildersKt.put(builder$iv2, AppsAfterTask.KEY_NOTE, tx.getNote());
            destination$iv$iv.add(builder$iv2.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject;
            i = i;
        }
        builder$iv.put("transactions", new JsonArray((List) destination$iv$iv));
        JsonObject json = builder$iv.build();
        File tmp = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FilesKt.writeText$default(tmp, json.toString(), null, 2, null);
        Files.move(tmp.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.mutable.setValue(next);
    }

    private final WalletState load() {
        Object objM13175constructorimpl;
        List txs;
        JsonPrimitive jsonPrimitive;
        Iterable jsonArray;
        String str;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        JsonPrimitive jsonPrimitive5;
        JsonPrimitive jsonPrimitive6;
        String content;
        JsonPrimitive jsonPrimitive7;
        if (!this.file.exists()) {
            return new WalletState(0L, null, 3, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WalletStore $this$load_u24lambda_u244 = this;
            boolean z = true;
            JsonObject o = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default($this$load_u24lambda_u244.file, null, 1, null)));
            JsonElement jsonElement = (JsonElement) o.get((Object) "version");
            if (jsonElement == null || (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || JsonElementKt.getInt(jsonPrimitive7) != 1) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JsonElement jsonElement2 = (JsonElement) o.get((Object) "transactions");
            if (jsonElement2 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement2)) == null) {
                txs = CollectionsKt.emptyList();
            } else {
                Iterable $this$map$iv = jsonArray;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    JsonElement el = (JsonElement) item$iv$iv;
                    JsonObject t = JsonElementKt.getJsonObject(el);
                    JsonElement jsonElement3 = (JsonElement) t.get((Object) "id");
                    if (jsonElement3 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content = jsonPrimitive6.getContent()) == null) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        str = string;
                    } else {
                        str = content;
                    }
                    JsonElement jsonElement4 = (JsonElement) t.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                    String content2 = (jsonElement4 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? null : jsonPrimitive5.getContent();
                    String str2 = content2 == null ? "" : content2;
                    JsonElement jsonElement5 = (JsonElement) t.get((Object) "time");
                    long jCurrentTimeMillis = (jsonElement5 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null) ? System.currentTimeMillis() : JsonElementKt.getLong(jsonPrimitive4);
                    JsonElement jsonElement6 = (JsonElement) t.get((Object) "amountCents");
                    long j = (jsonElement6 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null) ? 0L : JsonElementKt.getLong(jsonPrimitive3);
                    JsonElement jsonElement7 = (JsonElement) t.get((Object) AppsAfterTask.KEY_NOTE);
                    String content3 = (jsonElement7 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null) ? null : jsonPrimitive2.getContent();
                    destination$iv$iv.add(new WalletTransaction(str, str2, jCurrentTimeMillis, j, content3 == null ? "" : content3));
                    $this$load_u24lambda_u244 = $this$load_u24lambda_u244;
                }
                txs = (List) destination$iv$iv;
            }
            JsonElement jsonElement8 = (JsonElement) o.get((Object) "balanceCents");
            objM13175constructorimpl = Result.m13175constructorimpl(new WalletState((jsonElement8 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement8)) == null) ? 0L : JsonElementKt.getLong(jsonPrimitive), txs));
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                objM13175constructorimpl = new WalletState(0L, null, 3, null);
            }
            return (WalletState) objM13175constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: WalletStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mikova/wallet/WalletStore$Companion;", "", "<init>", "()V", "get", "Lcom/openminis/app/mikova/wallet/WalletStore;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WalletStore get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new WalletStore(new File(context.getApplicationContext().getFilesDir(), "mikova-wallet.json"));
        }
    }
}
