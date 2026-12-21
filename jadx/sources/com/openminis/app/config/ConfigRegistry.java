package com.openminis.app.config;

import android.content.Context;
import com.omegabot.core.OmegaControl;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.ProviderRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigRegistry.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0006J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0019\u001a\u00020\u0006R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/config/ConfigRegistry;", "", "<init>", "()V", "fields", "Ljava/util/LinkedHashMap;", "", "Lcom/openminis/app/config/ConfigField;", "Lkotlin/collections/LinkedHashMap;", "collections", "Lcom/openminis/app/config/ConfigCollection;", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "register", "", "field", "collection", "resolveField", "path", "explainUnknownPath", "basePath", "allFieldsForValidation", "", "allVisibleFieldPaths", "topics", "topic", "Companion", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class ConfigRegistry {
    private static volatile ConfigRegistry INSTANCE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final LinkedHashMap<String, ConfigField> fields = new LinkedHashMap<>();
    private final LinkedHashMap<String, ConfigCollection> collections = new LinkedHashMap<>();
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    public final void register(ConfigField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.fields.put(field.getPath(), field);
    }

    public final void register(ConfigCollection collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.collections.put(collection.getBasePath(), collection);
    }

    public final ConfigField resolveField(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ConfigField it = this.fields.get(path);
        if (it != null) {
            return it;
        }
        Triple<String, String, String> tripleSplitCollectionPath = INSTANCE.splitCollectionPath(path);
        Object obj = null;
        if (tripleSplitCollectionPath == null) {
            return null;
        }
        String base = (String) tripleSplitCollectionPath.component1();
        String id = (String) tripleSplitCollectionPath.component2();
        String leaf = (String) tripleSplitCollectionPath.component3();
        ConfigCollection coll = this.collections.get(base);
        if (coll == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = coll.fields(id);
        for (Object element$iv : $this$firstOrNull$iv) {
            if (Intrinsics.areEqual(INSTANCE.leafOf(((ConfigField) element$iv).getPath()), leaf)) {
                obj = element$iv;
                break;
            }
        }
        return (ConfigField) obj;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[LOOP:0: B:12:0x004b->B:27:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    public final String explainUnknownPath(String path) {
        String base;
        boolean topicKnown;
        boolean z;
        Iterable $this$any$iv;
        boolean z2;
        Intrinsics.checkNotNullParameter(path, "path");
        int dot = StringsKt.indexOf$default(path, '.', 0, false, 6, (Object) null);
        if (dot >= 0) {
            base = path.substring(0, dot);
            Intrinsics.checkNotNullExpressionValue(base, "substring(...)");
        } else {
            base = path;
        }
        if (this.collections.get(base) == null) {
            Iterable iterableValues = this.fields.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$any$iv2 = iterableValues;
            if (!((Collection) $this$any$iv2).isEmpty()) {
                Iterator it = $this$any$iv2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    ConfigField it2 = (ConfigField) element$iv;
                    if (it2.getAccess() != ConfigAccess.HIDDEN) {
                        if (Intrinsics.areEqual(it2.getPath(), base)) {
                            $this$any$iv = $this$any$iv2;
                        } else {
                            $this$any$iv = $this$any$iv2;
                            if (StringsKt.startsWith$default(it2.getPath(), base + ".", false, 2, (Object) null)) {
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                            $this$any$iv2 = $this$any$iv;
                        }
                        z2 = true;
                        if (z2) {
                            z = true;
                            break;
                        }
                        $this$any$iv2 = $this$any$iv;
                    } else {
                        $this$any$iv = $this$any$iv2;
                    }
                    z2 = false;
                    if (z2) {
                        z = true;
                        break;
                    }
                    $this$any$iv2 = $this$any$iv;
                }
            } else {
                z = false;
            }
            if (z) {
                topicKnown = true;
            } else {
                topicKnown = false;
            }
        } else {
            topicKnown = true;
        }
        if ((base.length() == 0) || !topicKnown) {
            return "No topic '" + base + "'. Run `omega-config list-topics`.";
        }
        ConfigCollection coll = this.collections.get(base);
        if (coll == null || dot < 0) {
            return "No registered field at '" + path + "'.";
        }
        String rest = path.substring(dot + 1);
        Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
        List<String> listExplainUnknownPath$leaves = explainUnknownPath$leaves(coll, rest);
        if (!listExplainUnknownPath$leaves.isEmpty()) {
            return "'" + path + "' names an entry, not a field. Append a field, e.g. " + base + "." + rest + "." + ((Object) listExplainUnknownPath$leaves.get(0)) + ". Fields: " + CollectionsKt.joinToString$default(listExplainUnknownPath$leaves, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ".";
        }
        Triple<String, String, String> tripleSplitCollectionPath = INSTANCE.splitCollectionPath(path);
        if (tripleSplitCollectionPath != null) {
            String id = (String) tripleSplitCollectionPath.component2();
            String leaf = (String) tripleSplitCollectionPath.component3();
            List<String> listExplainUnknownPath$leaves2 = explainUnknownPath$leaves(coll, id);
            if (listExplainUnknownPath$leaves2.isEmpty()) {
                return INSTANCE.noEntryReason$app_githubDebug(base, id);
            }
            return "Unknown field '" + leaf + "' for " + base + " entry '" + id + "'. Fields: " + CollectionsKt.joinToString$default(listExplainUnknownPath$leaves2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ".";
        }
        return INSTANCE.noEntryReason$app_githubDebug(base, rest);
    }

    private static final List<String> explainUnknownPath$leaves(ConfigCollection coll, String id) {
        Iterable $this$filter$iv = coll.fields(id);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ConfigField it = (ConfigField) element$iv$iv;
            if (it.getAccess() != ConfigAccess.HIDDEN) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConfigField it2 = (ConfigField) item$iv$iv;
            destination$iv$iv2.add(INSTANCE.leafOf(it2.getPath()));
        }
        return (List) destination$iv$iv2;
    }

    public final ConfigCollection collection(String basePath) {
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        return this.collections.get(basePath);
    }

    public final List<ConfigField> allFieldsForValidation() {
        Object obj;
        Object obj2;
        ArrayList out = new ArrayList(this.fields.values());
        for (ConfigCollection configCollection : this.collections.values()) {
            Intrinsics.checkNotNullExpressionValue(configCollection, "next(...)");
            ConfigCollection c = configCollection;
            try {
                Result.Companion companion = Result.Companion;
                ConfigRegistry configRegistry = this;
                obj = Result.constructor-impl((String) CollectionsKt.firstOrNull(c.childIds()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String first = (String) obj;
            if (first != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    ConfigRegistry configRegistry2 = this;
                    obj2 = Result.constructor-impl(c.fields(first));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.isFailure-impl(obj2)) {
                    obj2 = listEmptyList;
                }
                out.addAll((Collection) obj2);
            }
        }
        ArrayList $this$sortedBy$iv = out;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.config.ConfigRegistry$allFieldsForValidation$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ConfigField it = (ConfigField) t;
                ConfigField it2 = (ConfigField) t2;
                return ComparisonsKt.compareValues(it.getPath(), it2.getPath());
            }
        });
    }

    public final List<String> allVisibleFieldPaths() {
        Iterable iterableValues = this.fields.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ConfigField it = (ConfigField) element$iv$iv;
            if (it.getAccess() != ConfigAccess.HIDDEN) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ConfigField it2 = (ConfigField) item$iv$iv;
            destination$iv$iv2.add(it2.getPath());
        }
        return CollectionsKt.sorted((List) destination$iv$iv2);
    }

    public final List<String> topics() {
        LinkedHashSet set = new LinkedHashSet();
        for (ConfigField configField : this.fields.values()) {
            Intrinsics.checkNotNullExpressionValue(configField, "next(...)");
            ConfigField f = configField;
            if (f.getAccess() != ConfigAccess.HIDDEN) {
                String head = StringsKt.substringBefore(f.getPath(), '.', "");
                if (head.length() > 0) {
                    set.add(head);
                }
            }
        }
        for (ConfigCollection configCollection : this.collections.values()) {
            Intrinsics.checkNotNullExpressionValue(configCollection, "next(...)");
            ConfigCollection c = configCollection;
            set.add(c.getBasePath());
        }
        return CollectionsKt.sorted(set);
    }

    public final List<ConfigField> fields(String topic) {
        String firstId;
        Intrinsics.checkNotNullParameter(topic, "topic");
        ArrayList out = new ArrayList();
        for (ConfigField configField : this.fields.values()) {
            Intrinsics.checkNotNullExpressionValue(configField, "next(...)");
            ConfigField f = configField;
            if (f.getAccess() != ConfigAccess.HIDDEN && (Intrinsics.areEqual(f.getPath(), topic) || StringsKt.startsWith$default(f.getPath(), topic + ".", false, 2, (Object) null))) {
                out.add(f);
            }
        }
        ConfigCollection coll = this.collections.get(topic);
        if (coll != null && (firstId = (String) CollectionsKt.firstOrNull(coll.childIds())) != null) {
            Iterable $this$filter$iv = coll.fields(firstId);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ConfigField it = (ConfigField) element$iv$iv;
                if (it.getAccess() != ConfigAccess.HIDDEN) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            out.addAll((List) destination$iv$iv);
        }
        ArrayList $this$sortedBy$iv = out;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.config.ConfigRegistry$fields$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ConfigField it2 = (ConfigField) t;
                ConfigField it3 = (ConfigField) t2;
                return ComparisonsKt.compareValues(it2.getPath(), it3.getPath());
            }
        });
    }

    /* JADX INFO: compiled from: ConfigRegistry.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\fJ\u0006\u0010\u000f\u001a\u00020\u000eJ&\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/config/ConfigRegistry$Companion;", "", "<init>", "()V", "splitCollectionPath", "Lkotlin/Triple;", "", "path", "leafOf", "noEntryReason", "base", "id", "noEntryReason$app_githubDebug", "INSTANCE", "Lcom/openminis/app/config/ConfigRegistry;", "get", "init", "context", "Landroid/content/Context;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Triple<String, String, String> splitCollectionPath(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            int first = StringsKt.indexOf$default(path, '.', 0, false, 6, (Object) null);
            int last = StringsKt.lastIndexOf$default(path, '.', 0, false, 6, (Object) null);
            if (first < 0 || first >= last) {
                return null;
            }
            String base = path.substring(0, first);
            Intrinsics.checkNotNullExpressionValue(base, "substring(...)");
            String id = path.substring(first + 1, last);
            Intrinsics.checkNotNullExpressionValue(id, "substring(...)");
            String leaf = path.substring(last + 1);
            Intrinsics.checkNotNullExpressionValue(leaf, "substring(...)");
            if (!(base.length() == 0)) {
                if (!(id.length() == 0)) {
                    if (!(leaf.length() == 0)) {
                        return new Triple<>(base, id, leaf);
                    }
                }
            }
            return null;
        }

        public final String leafOf(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return StringsKt.substringAfterLast$default(path, '.', (String) null, 2, (Object) null);
        }

        public final String noEntryReason$app_githubDebug(String base, String id) {
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(id, "id");
            return "No entry '" + id + "' under '" + base + "'. Run `omega-config get " + base + "` and use an entry_id verbatim — ids may contain dots and slashes, no escaping needed: " + base + ".<entry_id>.<field>.";
        }

        public final ConfigRegistry get() {
            ConfigRegistry configRegistry = ConfigRegistry.INSTANCE;
            if (configRegistry != null) {
                return configRegistry;
            }
            throw new IllegalStateException("ConfigRegistry not initialized; call init() from Application.onCreate".toString());
        }

        public final ConfigRegistry init(Context context, ProviderRepository providerRepository, EnvVarRepository envVarRepository, ChatRepository chatRepository) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
            Intrinsics.checkNotNullParameter(envVarRepository, "envVarRepository");
            Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
            ConfigRegistry it = ConfigRegistry.INSTANCE;
            if (it != null) {
                return it;
            }
            synchronized (this) {
                ConfigRegistry configRegistry = ConfigRegistry.INSTANCE;
                if (configRegistry != null) {
                    return configRegistry;
                }
                final ConfigRegistry r = new ConfigRegistry();
                if (r.initialized.compareAndSet(false, true)) {
                    ConfigBuiltins.INSTANCE.registerInto(r, context, providerRepository, envVarRepository, chatRepository);
                    Thread $this$init_u24lambda_u245_u24lambda_u244 = new Thread(new Runnable() { // from class: com.openminis.app.config.ConfigRegistry$Companion$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConfigRegistry.Companion.init$lambda$5$lambda$3(r);
                        }
                    }, "ConfigReadableValidate");
                    $this$init_u24lambda_u245_u24lambda_u244.setDaemon(true);
                    $this$init_u24lambda_u245_u24lambda_u244.setPriority(1);
                    $this$init_u24lambda_u245_u24lambda_u244.start();
                }
                Companion companion = ConfigRegistry.INSTANCE;
                ConfigRegistry.INSTANCE = r;
                return r;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$5$lambda$3(ConfigRegistry $r) {
            Companion companion = ConfigRegistry.INSTANCE;
            try {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ConfigReadableRenderer.INSTANCE.validateRegistry($r.allFieldsForValidation()));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
