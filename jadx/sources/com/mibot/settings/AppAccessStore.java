package com.mibot.settings;

import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.access.AppCategory;
import com.mibot.core.access.AppClassification;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.db.FolderEntity;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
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

/* JADX INFO: compiled from: AppAccessStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\bH\u0016J\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eJ\u0006\u0010\u001d\u001a\u00020\u0019J\u0016\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000eJ\u001a\u0010 \u001a\u00020\u00192\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020#0\"J\u0014\u0010$\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&J\u0006\u0010'\u001a\u00020\u0019J\u001c\u0010(\u001a\u00020\u00192\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0*H\u0002J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\bH\u0002J\b\u0010-\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/mibot/settings/AppAccessStore;", "Lcom/mibot/core/access/AppAccessPolicy;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/access/AppAccessState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "", "sensitiveUi", "getSensitiveUi", "()Z", "sensitiveCount", "", "current", "protectUi", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "setBlocked", "", "pkg", "", "blocked", "allowAll", "setShareAllowed", "allowed", "classify", "values", "", "Lcom/mibot/core/access/AppClassification;", "blockPackages", "packages", "", "reset", "update", "change", "Lkotlin/Function1;", "persist", HelperHandoff.KEY_NEXT, "load", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccessStore implements AppAccessPolicy {
    public static final int $stable = 8;
    private final File file;
    private final MutableStateFlow<AppAccessState> mutable;
    private int sensitiveCount;
    private volatile boolean sensitiveUi;
    private final StateFlow<AppAccessState> state;

    public AppAccessStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.mutable = StateFlowKt.MutableStateFlow(load());
        this.state = FlowKt.asStateFlow(this.mutable);
    }

    public final StateFlow<AppAccessState> getState() {
        return this.state;
    }

    public final boolean getSensitiveUi() {
        return this.sensitiveUi;
    }

    @Override // com.mibot.core.access.AppAccessPolicy
    public AppAccessState current() {
        return this.mutable.getValue();
    }

    public final synchronized AutoCloseable protectUi() {
        final Ref.BooleanRef closed;
        this.sensitiveCount++;
        this.sensitiveUi = true;
        closed = new Ref.BooleanRef();
        return new AutoCloseable() { // from class: com.mibot.settings.AppAccessStore$protectUi$$inlined$AutoCloseable$1
            @Override // java.lang.AutoCloseable
            public final void close() {
                synchronized (this.this$0) {
                    if (!closed.element) {
                        boolean z = true;
                        closed.element = true;
                        this.this$0.sensitiveCount--;
                        AppAccessStore appAccessStore = this.this$0;
                        if (this.this$0.sensitiveCount <= 0) {
                            z = false;
                        }
                        appAccessStore.sensitiveUi = z;
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        };
    }

    public final synchronized void setBlocked(final String pkg, final boolean blocked) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        update(new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.setBlocked$lambda$2(blocked, pkg, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState setBlocked$lambda$2(boolean $blocked, String $pkg, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> blocked = it.getBlocked();
        return AppAccessState.copy$default(it, $blocked ? SetsKt.plus(blocked, $pkg) : SetsKt.minus(blocked, $pkg), SetsKt.minus(it.getShareAllowed(), $pkg), null, false, 0L, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState allowAll$lambda$3(AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppAccessState.copy$default(it, SetsKt.emptySet(), SetsKt.emptySet(), null, false, 0L, 28, null);
    }

    public final synchronized void allowAll() {
        update(new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.allowAll$lambda$3((AppAccessState) obj);
            }
        });
    }

    public final synchronized void setShareAllowed(final String pkg, final boolean allowed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        update(new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.setShareAllowed$lambda$4(allowed, pkg, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState setShareAllowed$lambda$4(boolean $allowed, String $pkg, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> shareAllowed = it.getShareAllowed();
        return AppAccessState.copy$default(it, null, $allowed ? SetsKt.plus(shareAllowed, $pkg) : SetsKt.minus(shareAllowed, $pkg), null, false, 0L, 29, null);
    }

    public final synchronized void classify(final Map<String, AppClassification> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        update(new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.classify$lambda$6(values, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState classify$lambda$6(Map $values, AppAccessState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Map<String, AppClassification> classifications = s.getClassifications();
        Map destination$iv$iv = new LinkedHashMap();
        for (Map.Entry element$iv$iv : $values.entrySet()) {
            String pkg = (String) element$iv$iv.getKey();
            AppClassification c = (AppClassification) element$iv$iv.getValue();
            boolean z = true;
            if (!c.getManual()) {
                AppClassification appClassification = s.getClassifications().get(pkg);
                if (appClassification != null && appClassification.getManual()) {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
            }
        }
        return AppAccessState.copy$default(s, null, null, MapsKt.plus(classifications, destination$iv$iv), false, 0L, 27, null);
    }

    public final synchronized void blockPackages(final Set<String> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        update(new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.blockPackages$lambda$7(packages, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState blockPackages$lambda$7(Set $packages, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppAccessState.copy$default(it, SetsKt.plus((Set) it.getBlocked(), (Iterable) $packages), SetsKt.minus((Set) it.getShareAllowed(), (Iterable) $packages), null, false, 0L, 28, null);
    }

    public final synchronized void reset() {
        persist(new AppAccessState(null, null, null, false, current().getRevision() + 1, 15, null));
    }

    private final void update(Function1<? super AppAccessState, AppAccessState> change) throws IOException {
        if (!current().getAvailable()) {
            throw new IllegalStateException("Application access settings must be reset before editing.".toString());
        }
        persist(AppAccessState.copy$default(change.invoke(current()), null, null, null, false, current().getRevision() + 1, 15, null));
    }

    private final void persist(final AppAccessState next) throws IOException {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "version", (Number) 1);
        Iterable $this$map$iv = CollectionsKt.sorted(next.getBlocked());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
        }
        builder$iv.put("blocked", new JsonArray((List) destination$iv$iv));
        Iterable $this$map$iv2 = CollectionsKt.sorted(next.getShareAllowed());
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String p1 = (String) item$iv$iv2;
            destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p1));
        }
        builder$iv.put("shareAllowed", new JsonArray((List) destination$iv$iv2));
        JsonElementBuildersKt.putJsonObject(builder$iv, "classifications", new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.persist$lambda$13$lambda$12(next, (JsonObjectBuilder) obj);
            }
        });
        JsonObject json = builder$iv.build();
        File tmp = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FilesKt.writeText$default(tmp, json.toString(), null, 2, null);
        Files.move(tmp.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.mutable.setValue(next);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persist$lambda$13$lambda$12(AppAccessState $next, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Map $this$forEach$iv = MapsKt.toSortedMap($next.getClassifications());
        for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
            String pkg = (String) element$iv.getKey();
            final AppClassification c = (AppClassification) element$iv.getValue();
            Intrinsics.checkNotNull(pkg);
            JsonElementBuildersKt.putJsonObject(putJsonObject, pkg, new Function1() { // from class: com.mibot.settings.AppAccessStore$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppAccessStore.persist$lambda$13$lambda$12$lambda$11$lambda$10(c, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persist$lambda$13$lambda$12$lambda$11$lambda$10(AppClassification $c, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "category", $c.getCategory().name());
        JsonElementBuildersKt.put(putJsonObject, HelperHandoff.KEY_REASON, $c.getReason());
        JsonElementBuildersKt.put(putJsonObject, FolderEntity.ORIGIN_MANUAL, Boolean.valueOf($c.getManual()));
        return Unit.INSTANCE;
    }

    private final AppAccessState load() {
        Object objM13175constructorimpl;
        JsonPrimitive jsonPrimitive;
        if (!this.file.exists()) {
            return new AppAccessState(null, null, null, false, 0L, 31, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppAccessStore $this$load_u24lambda_u2416 = this;
            int i = 0;
            boolean z = true;
            JsonObject o = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default($this$load_u24lambda_u2416.file, null, 1, null)));
            JsonElement jsonElement = (JsonElement) o.get((Object) "version");
            if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || JsonElementKt.getInt(jsonPrimitive) != 1) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Map $this$mapValues$iv = JsonElementKt.getJsonObject((JsonElement) MapsKt.getValue(o, "classifications"));
            int $i$f$mapValues = 0;
            Map classes = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                JsonElement value = (JsonElement) ((Map.Entry) element$iv$iv$iv).getValue();
                JsonObject c = JsonElementKt.getJsonObject(value);
                classes.put(key, new AppClassification(AppCategory.valueOf(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(c, "category")).getContent()), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(c, HelperHandoff.KEY_REASON)).getContent(), JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(c, FolderEntity.ORIGIN_MANUAL)))));
                $this$load_u24lambda_u2416 = $this$load_u24lambda_u2416;
                i = i;
                $this$mapValues$iv = $this$mapValues$iv;
                $i$f$mapValues = $i$f$mapValues;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(new AppAccessState(load$lambda$16$strings(o, "blocked"), load$lambda$16$strings(o, "shareAllowed"), classes, false, 0L, 24, null));
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                objM13175constructorimpl = new AppAccessState(null, null, null, false, 0L, 23, null);
            }
            return (AppAccessState) objM13175constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private static final Set<String> load$lambda$16$strings(JsonObject o, String key) {
        Iterable $this$map$iv = JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(o, key));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement it = (JsonElement) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.getJsonPrimitive(it).getContent());
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }
}
