package com.openminis.app.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EnvVarRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u0000 62\u00020\u0001:\u00044567B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001bJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0!J*\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u0019J(\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020\u001bJ\u0016\u0010*\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0019J\u000e\u0010+\u001a\u00020,2\u0006\u0010&\u001a\u00020\u001bJ\u0010\u0010-\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010.\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b00J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\b\u00102\u001a\u00020,H\u0002J\b\u00103\u001a\u00020,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u00068"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarRepository;", "", "dir", "Ljava/io/File;", "values", "Lcom/openminis/app/data/repository/EnvVarRepository$ValueStore;", "<init>", "(Ljava/io/File;Lcom/openminis/app/data/repository/EnvVarRepository$ValueStore;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_entries", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/data/repository/EnvVarRepository$EnvVarEntry;", "entries", "Lkotlinx/coroutines/flow/StateFlow;", "getEntries", "()Lkotlinx/coroutines/flow/StateFlow;", "states", "Lcom/openminis/app/data/repository/EnvVarStateStore;", "metadataFile", "getMetadataFile", "()Ljava/io/File;", "isValidKey", "", "key", "", "sanitizeValue", "value", "isDuplicateKey", "excludeId", "duplicateKeys", "", "add", AppsAfterTask.KEY_NOTE, "enabled", "update", "id", "newKey", "newValue", "newNote", "setEnabled", "delete", "", "getValue", "isDisabled", "allAsDict", "", "allValuesForRedaction", "saveMetadata", "loadMetadata", "ValueStore", "EncryptedValueStore", "Companion", "EnvVarEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvVarRepository {
    private static final String ENCRYPTED_PREFS_NAME = "env_var_values";
    public static final String METADATA_FILE = "env-vars.json";
    private static final String TAG = "EnvVarRepository";
    private final MutableStateFlow<List<EnvVarEntry>> _entries;
    private final File dir;
    private final StateFlow<List<EnvVarEntry>> entries;
    private final EnvVarStateStore states;
    private final ValueStore values;
    public static final int $stable = 8;
    private static final Regex KEY_REGEX = new Regex("^[A-Za-z][A-Za-z0-9_]*$");

    /* JADX INFO: compiled from: EnvVarRepository.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarRepository$ValueStore;", "", "get", "", "key", "put", "", "value", "remove", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ValueStore {
        String get(String key);

        void put(String key, String value);

        void remove(String key);
    }

    public EnvVarRepository(File dir, ValueStore values) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(values, "values");
        this.dir = dir;
        this.values = values;
        this._entries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.entries = FlowKt.asStateFlow(this._entries);
        this.states = new EnvVarStateStore(this.dir);
        loadMetadata();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EnvVarRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this(filesDir, new EncryptedValueStore(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EnvVarRepository.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarRepository$EncryptedValueStore;", "Lcom/openminis/app/data/repository/EnvVarRepository$ValueStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "get", "", "key", "put", "", "value", "remove", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class EncryptedValueStore implements ValueStore {
        private final Context context;

        /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
        private final Lazy prefs;

        public EncryptedValueStore(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.prefs = LazyKt.lazy(new Function0() { // from class: com.openminis.app.data.repository.EnvVarRepository$EncryptedValueStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EnvVarRepository.EncryptedValueStore.prefs_delegate$lambda$0(this.f$0);
                }
            });
        }

        private final SharedPreferences getPrefs() {
            return (SharedPreferences) this.prefs.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SharedPreferences prefs_delegate$lambda$0(EncryptedValueStore this$0) {
            return EncryptedPrefsFactory.INSTANCE.safeCreate(this$0.context, EnvVarRepository.ENCRYPTED_PREFS_NAME);
        }

        @Override // com.openminis.app.data.repository.EnvVarRepository.ValueStore
        public String get(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return getPrefs().getString(key, null);
        }

        @Override // com.openminis.app.data.repository.EnvVarRepository.ValueStore
        public void put(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            getPrefs().edit().putString(key, value).apply();
        }

        @Override // com.openminis.app.data.repository.EnvVarRepository.ValueStore
        public void remove(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            getPrefs().edit().remove(key).apply();
        }
    }

    /* JADX INFO: compiled from: EnvVarRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/data/repository/EnvVarRepository$EnvVarEntry;", "", "id", "", "key", AppsAfterTask.KEY_NOTE, "createdAt", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "getId", "()Ljava/lang/String;", "getKey", "getNote", "getCreatedAt", "()J", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnvVarEntry {
        public static final int $stable = 0;
        private final long createdAt;
        private final boolean enabled;
        private final String id;
        private final String key;
        private final String note;

        public static /* synthetic */ EnvVarEntry copy$default(EnvVarEntry envVarEntry, String str, String str2, String str3, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = envVarEntry.id;
            }
            if ((i & 2) != 0) {
                str2 = envVarEntry.key;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = envVarEntry.note;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                j = envVarEntry.createdAt;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                z = envVarEntry.enabled;
            }
            return envVarEntry.copy(str, str4, str5, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final EnvVarEntry copy(String id, String key, String note, long createdAt, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(note, "note");
            return new EnvVarEntry(id, key, note, createdAt, enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnvVarEntry)) {
                return false;
            }
            EnvVarEntry envVarEntry = (EnvVarEntry) other;
            return Intrinsics.areEqual(this.id, envVarEntry.id) && Intrinsics.areEqual(this.key, envVarEntry.key) && Intrinsics.areEqual(this.note, envVarEntry.note) && this.createdAt == envVarEntry.createdAt && this.enabled == envVarEntry.enabled;
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.key.hashCode()) * 31) + this.note.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "EnvVarEntry(id=" + this.id + ", key=" + this.key + ", note=" + this.note + ", createdAt=" + this.createdAt + ", enabled=" + this.enabled + ")";
        }

        public EnvVarEntry(String id, String key, String note, long createdAt, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(note, "note");
            this.id = id;
            this.key = key;
            this.note = note;
            this.createdAt = createdAt;
            this.enabled = enabled;
        }

        public /* synthetic */ EnvVarEntry(String str, String str2, String str3, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? System.currentTimeMillis() : j, (i & 16) != 0 ? true : z);
        }

        public final String getId() {
            return this.id;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getNote() {
            return this.note;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    public final StateFlow<List<EnvVarEntry>> getEntries() {
        return this.entries;
    }

    private final File getMetadataFile() {
        return new File(this.dir, METADATA_FILE);
    }

    public final boolean isValidKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return KEY_REGEX.matches(key);
    }

    private final String sanitizeValue(String value) throws IOException {
        String $this$filterTo$iv$iv = value;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean z = true;
            if (!(' ' <= element$iv$iv && element$iv$iv < 127) && element$iv$iv != '\t') {
                z = false;
            }
            if (z) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filter$iv;
    }

    public static /* synthetic */ boolean isDuplicateKey$default(EnvVarRepository envVarRepository, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return envVarRepository.isDuplicateKey(str, str2);
    }

    public final boolean isDuplicateKey(String key, String excludeId) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterable $this$any$iv = this._entries.getValue();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            EnvVarEntry it = (EnvVarEntry) element$iv;
            if (StringsKt.equals(it.getKey(), key, true) && !Intrinsics.areEqual(it.getId(), excludeId)) {
                return true;
            }
        }
        return false;
    }

    public final Set<String> duplicateKeys() {
        Object answer$iv$iv$iv;
        Iterable $this$groupBy$iv = this._entries.getValue();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            EnvVarEntry it = (EnvVarEntry) element$iv$iv;
            String upperCase = it.getKey().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            Object value$iv$iv$iv = destination$iv$iv.get(upperCase);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(upperCase, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : destination$iv$iv.entrySet()) {
            List it2 = (List) entry$iv.getValue();
            if (it2.size() > 1) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        return $this$filterValues$iv.keySet();
    }

    public static /* synthetic */ boolean add$default(EnvVarRepository envVarRepository, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 8) != 0) {
            z = true;
        }
        return envVarRepository.add(str, str2, str3, z);
    }

    public final boolean add(String key, String value, String note, boolean enabled) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(note, "note");
        String normalizedKey = StringsKt.trim((CharSequence) key).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedKey, "toUpperCase(...)");
        if (!isValidKey(normalizedKey) || isDuplicateKey$default(this, normalizedKey, null, 2, null)) {
            return false;
        }
        EnvVarEntry entry = new EnvVarEntry(null, normalizedKey, StringsKt.trim((CharSequence) note).toString(), 0L, enabled, 9, null);
        this._entries.setValue(CollectionsKt.plus((Collection<? extends EnvVarEntry>) this._entries.getValue(), entry));
        this.values.put(normalizedKey, sanitizeValue(value));
        saveMetadata();
        if (!enabled) {
            EnvVarStateStore.setEnabled$default(this.states, entry.getId(), normalizedKey, false, 0L, 8, null);
        }
        Log.i(TAG, "Added env var: " + normalizedKey + " enabled=" + enabled);
        return true;
    }

    public static /* synthetic */ boolean update$default(EnvVarRepository envVarRepository, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = "";
        }
        return envVarRepository.update(str, str2, str3, str4);
    }

    public final boolean update(String id, String newKey, String newValue, String newNote) throws JSONException {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Intrinsics.checkNotNullParameter(newNote, "newNote");
        String normalizedKey = StringsKt.trim((CharSequence) newKey).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedKey, "toUpperCase(...)");
        if (!isValidKey(normalizedKey)) {
            return false;
        }
        Iterator<T> it = this._entries.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((EnvVarEntry) next).getId(), id));
        EnvVarEntry current = (EnvVarEntry) next;
        if (current == null || isDuplicateKey(normalizedKey, id)) {
            return false;
        }
        if (!Intrinsics.areEqual(current.getKey(), normalizedKey)) {
            this.values.remove(current.getKey());
        }
        MutableStateFlow<List<EnvVarEntry>> mutableStateFlow = this._entries;
        Iterable $this$map$iv = this._entries.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object item$iv$iv : $this$map$iv) {
            EnvVarEntry it2 = (EnvVarEntry) item$iv$iv;
            Collection destination$iv$iv3 = destination$iv$iv2;
            destination$iv$iv3.add(Intrinsics.areEqual(it2.getId(), id) ? EnvVarEntry.copy$default(it2, null, normalizedKey, StringsKt.trim((CharSequence) newNote).toString(), 0L, false, 25, null) : it2);
            mutableStateFlow = mutableStateFlow;
            destination$iv$iv2 = destination$iv$iv3;
            $this$map$iv = $this$map$iv;
        }
        mutableStateFlow.setValue((List) destination$iv$iv2);
        this.values.put(normalizedKey, sanitizeValue(newValue));
        saveMetadata();
        this.states.renamed(id, normalizedKey);
        Log.i(TAG, "Updated env var: " + current.getKey() + " → " + normalizedKey);
        return true;
    }

    public final boolean setEnabled(String id, boolean enabled) throws JSONException {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._entries.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((EnvVarEntry) next).getId(), id));
        EnvVarEntry current = (EnvVarEntry) next;
        if (current == null) {
            return false;
        }
        if (current.getEnabled() == enabled && this.states.state(id) != null) {
            return true;
        }
        EnvVarStateStore.setEnabled$default(this.states, id, current.getKey(), enabled, 0L, 8, null);
        MutableStateFlow<List<EnvVarEntry>> mutableStateFlow = this._entries;
        Iterable $this$map$iv = this._entries.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            EnvVarEntry it2 = (EnvVarEntry) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), id) ? EnvVarEntry.copy$default(it2, null, null, null, 0L, enabled, 15, null) : it2);
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        Log.i(TAG, "Env var " + current.getKey() + " enabled=" + enabled);
        return true;
    }

    public final void delete(String id) throws JSONException {
        Object next;
        EnvVarEntry it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it2 = this._entries.getValue().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                it = (EnvVarEntry) next;
            }
        } while (!Intrinsics.areEqual(it.getId(), id));
        EnvVarEntry entry = (EnvVarEntry) next;
        if (entry == null) {
            return;
        }
        this.values.remove(entry.getKey());
        MutableStateFlow<List<EnvVarEntry>> mutableStateFlow = this._entries;
        Iterable $this$filter$iv = this._entries.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            EnvVarEntry it3 = (EnvVarEntry) element$iv$iv;
            if (!Intrinsics.areEqual(it3.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        saveMetadata();
        this.states.remove(id);
        Log.i(TAG, "Deleted env var: " + entry.getKey());
    }

    public final String getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.values.get(key);
    }

    public final boolean isDisabled(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterable $this$any$iv = this._entries.getValue();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            EnvVarEntry it = (EnvVarEntry) element$iv;
            if (StringsKt.equals(it.getKey(), key, true) && !it.getEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, String> allAsDict() {
        String value;
        Map result = new LinkedHashMap();
        for (EnvVarEntry entry : this._entries.getValue()) {
            if (entry.getEnabled() && (value = this.values.get(entry.getKey())) != null) {
                result.put(entry.getKey(), value);
            }
        }
        return result;
    }

    public final List<String> allValuesForRedaction() {
        Iterable $this$mapNotNull$iv = this._entries.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            EnvVarEntry it = (EnvVarEntry) element$iv$iv$iv;
            String str = this.values.get(it.getKey());
            if (str != null) {
                destination$iv$iv.add(str);
            }
        }
        return (List) destination$iv$iv;
    }

    private final void saveMetadata() {
        try {
            JSONArray array = new JSONArray();
            for (EnvVarEntry entry : this._entries.getValue()) {
                JSONObject obj = new JSONObject();
                obj.put("id", entry.getId());
                obj.put("key", entry.getKey());
                if (entry.getNote().length() > 0) {
                    obj.put(AppsAfterTask.KEY_NOTE, entry.getNote());
                }
                obj.put("createdAt", entry.getCreatedAt());
                array.put(obj);
            }
            File metadataFile = getMetadataFile();
            String string = array.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(metadataFile, string, null, 2, null);
        } catch (Exception e) {
            Log.e(TAG, "Failed to save metadata: " + e.getMessage());
        }
    }

    private final void loadMetadata() {
        String str = "optString(...)";
        try {
            if (!getMetadataFile().exists()) {
                this.states.prune(SetsKt.emptySet());
                return;
            }
            boolean z = true;
            JSONArray array = new JSONArray(FilesKt.readText$default(getMetadataFile(), null, 1, null));
            List entries = new ArrayList();
            boolean mintedIds = false;
            int i = 0;
            int length = array.length();
            while (i < length) {
                JSONObject obj = array.getJSONObject(i);
                String strOptString = obj.optString("id", "");
                if (strOptString.length() == 0 ? z : false) {
                    mintedIds = true;
                    strOptString = UUID.randomUUID().toString();
                }
                String id = strOptString;
                Intrinsics.checkNotNull(id);
                String strOptString2 = obj.optString("key", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, str);
                String strOptString3 = obj.optString(AppsAfterTask.KEY_NOTE, "");
                Intrinsics.checkNotNullExpressionValue(strOptString3, str);
                entries.add(new EnvVarEntry(id, strOptString2, strOptString3, obj.optLong("createdAt", 0L), this.states.isEnabled(id)));
                i++;
                str = str;
                z = true;
            }
            this._entries.setValue(entries);
            if (mintedIds) {
                saveMetadata();
            }
            EnvVarStateStore envVarStateStore = this.states;
            List $this$map$iv = entries;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                EnvVarEntry it = (EnvVarEntry) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            envVarStateStore.prune(CollectionsKt.toSet((List) destination$iv$iv));
        } catch (Exception e) {
            Log.e(TAG, "Failed to load metadata: " + e.getMessage());
        }
    }
}
