package com.openminis.app.provider;

import android.content.Context;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModel$$serializer;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: ProviderModelsCache.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/provider/ProviderModelsCache;", "", "namespace", "", "ttlMs", "", "<init>", "(Ljava/lang/String;J)V", "cacheDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "keyFile", "cacheKey", "load", "", "Lcom/openminis/app/data/model/LLMModel;", "save", "", "models", "invalidate", "Entry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderModelsCache {
    public static final int $stable = 0;
    public static final long DEFAULT_TTL_MS = 604800000;
    private final String namespace;
    private final long ttlMs;
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.provider.ProviderModelsCache$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ProviderModelsCache.JSON$lambda$5((JsonBuilder) obj);
        }
    }, 1, null);

    public ProviderModelsCache(String namespace, long ttlMs) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.namespace = namespace;
        this.ttlMs = ttlMs;
    }

    public /* synthetic */ ProviderModelsCache(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 604800000L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ProviderModelsCache.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\nHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/openminis/app/provider/ProviderModelsCache$Entry;", "", "models", "", "Lcom/openminis/app/data/model/LLMModel;", "savedAt", "", "<init>", "(Ljava/util/List;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModels", "()Ljava/util/List;", "getSavedAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    static final /* data */ class Entry {
        private final List<LLMModel> models;
        private final long savedAt;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final KSerializer<Object>[] $childSerializers = {new ArrayListSerializer(LLMModel$$serializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                list = entry.models;
            }
            if ((i & 2) != 0) {
                j = entry.savedAt;
            }
            return entry.copy(list, j);
        }

        public final List<LLMModel> component1() {
            return this.models;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSavedAt() {
            return this.savedAt;
        }

        public final Entry copy(List<LLMModel> models, long savedAt) {
            Intrinsics.checkNotNullParameter(models, "models");
            return new Entry(models, savedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.models, entry.models) && this.savedAt == entry.savedAt;
        }

        public int hashCode() {
            return (this.models.hashCode() * 31) + Long.hashCode(this.savedAt);
        }

        public String toString() {
            return "Entry(models=" + this.models + ", savedAt=" + this.savedAt + ")";
        }

        /* JADX INFO: compiled from: ProviderModelsCache.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/ProviderModelsCache$Entry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/provider/ProviderModelsCache$Entry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Entry> serializer() {
                return ProviderModelsCache$Entry$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Entry(int seen0, List models, long savedAt, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, ProviderModelsCache$Entry$$serializer.INSTANCE.getDescriptor());
            }
            this.models = models;
            this.savedAt = savedAt;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(Entry self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.models);
            output.encodeLongElement(serialDesc, 1, self.savedAt);
        }

        public Entry(List<LLMModel> models, long savedAt) {
            Intrinsics.checkNotNullParameter(models, "models");
            this.models = models;
            this.savedAt = savedAt;
        }

        public final List<LLMModel> getModels() {
            return this.models;
        }

        public final long getSavedAt() {
            return this.savedAt;
        }
    }

    private final File cacheDir(Context context) {
        File $this$cacheDir_u24lambda_u240 = new File(context.getCacheDir(), "models-cache/" + this.namespace);
        $this$cacheDir_u24lambda_u240.mkdirs();
        return $this$cacheDir_u24lambda_u240;
    }

    private final File keyFile(Context context, String cacheKey) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = cacheKey.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        String hex = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.ProviderModelsCache$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderModelsCache.keyFile$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        return new File(cacheDir(context), hex + ".json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence keyFile$lambda$1(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final List<LLMModel> load(Context context, String cacheKey) throws NoSuchAlgorithmException {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        File file = keyFile(context, cacheKey);
        if (!file.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderModelsCache providerModelsCache = this;
            Json this_$iv = JSON;
            String string$iv = FilesKt.readText$default(file, null, 1, null);
            this_$iv.getSerializersModule();
            objM13175constructorimpl = Result.m13175constructorimpl((Entry) this_$iv.decodeFromString(Entry.INSTANCE.serializer(), string$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Entry entry = (Entry) objM13175constructorimpl;
        if (entry != null && System.currentTimeMillis() - entry.getSavedAt() <= this.ttlMs) {
            return entry.getModels();
        }
        return null;
    }

    public final void save(Context context, String cacheKey, List<LLMModel> models) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(models, "models");
        File file = keyFile(context, cacheKey);
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderModelsCache providerModelsCache = this;
            StringFormat $this$encodeToString$iv = JSON;
            Entry entry = new Entry(models, System.currentTimeMillis());
            $this$encodeToString$iv.getSerializersModule();
            FilesKt.writeText$default(file, $this$encodeToString$iv.encodeToString(Entry.INSTANCE.serializer(), entry), null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void invalidate(Context context, String cacheKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        try {
            Result.Companion companion = Result.INSTANCE;
            ProviderModelsCache $this$invalidate_u24lambda_u244 = this;
            Result.m13175constructorimpl(Boolean.valueOf($this$invalidate_u24lambda_u244.keyFile(context, cacheKey).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$5(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
