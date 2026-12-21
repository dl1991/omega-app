package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginManifests.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020\u0005J$\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0086@¢\u0006\u0002\u0010&J \u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020%H\u0082@¢\u0006\u0002\u0010)J8\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u00052\b\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0014\u001a&\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00050\u0005 \u0016*\u0012\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00170\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginManifests;", "", "<init>", "()V", "TAG", "", "SCHEMA", "", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/plugins/ManifestFacts;", "facts", "Lkotlinx/coroutines/flow/StateFlow;", "getFacts", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "gate", "Lkotlinx/coroutines/sync/Semaphore;", "inFlight", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "file", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "ensureLoaded", "", "persist", "get", "fullName", "ensure", "plugins", "", "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Landroid/content/Context;Lcom/openminis/app/mibot/plugins/MarketPlugin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ELECTRON", "AUTOMATION", "PY_DESKTOP", "analyze", "pushedAt", "", "pkgText", "reqText", "patchText", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginManifests {
    private static final int SCHEMA = 2;
    private static final String TAG = "MibotPlugins";
    private static volatile boolean loaded;
    public static final PluginManifests INSTANCE = new PluginManifests();
    private static final MutableStateFlow<Map<String, ManifestFacts>> state = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final Semaphore gate = SemaphoreKt.Semaphore$default(4, 0, 2, null);
    private static final Set<String> inFlight = Collections.synchronizedSet(new HashSet());
    private static final Set<String> ELECTRON = SetsKt.setOf((Object[]) new String[]{"electron", "electron-builder", "electron-store", "@electron/remote", "electron-updater"});
    private static final Set<String> AUTOMATION = SetsKt.setOf((Object[]) new String[]{"robotjs", "@nut-tree/nut-js", "@nut-tree-fork/nut-js", "nut-js", "iohook", "uiohook-napi", "active-win", "node-window-manager", "screenshot-desktop"});
    private static final Set<String> PY_DESKTOP = SetsKt.setOf((Object[]) new String[]{"pyautogui", "pynput", "keyboard", "mouse", "pywinauto", "pywin32", "pypiwin32", "pyobjc", "pygetwindow", "wxpython", "pyqt5", "pyqt6", "pyside6"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginManifests$read$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginManifests.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginManifests", f = "PluginManifests.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {120, 121, 127}, m = "read", n = {"this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ImagesContract.LOCAL, "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ImagesContract.LOCAL, "pkg", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "pkg", "req"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PluginManifests.this.read(null, null, this);
        }
    }

    private PluginManifests() {
    }

    public final StateFlow<Map<String, ManifestFacts>> getFacts() {
        return state;
    }

    private final File file(Context ctx) {
        return new File(PluginStore.INSTANCE.storeDir(ctx), "manifests.json");
    }

    public final void ensureLoaded(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        synchronized (this) {
            if (loaded) {
                return;
            }
            File f = INSTANCE.file(ctx);
            if (f.exists()) {
                final PluginManifests $this$ensureLoaded_u24lambda_u248_u24lambda_u246 = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    final JSONObject o = new JSONObject(FilesKt.readText$default(f, null, 1, null));
                    MutableStateFlow<Map<String, ManifestFacts>> mutableStateFlow = state;
                    Iterator<String> itKeys = o.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    mutableStateFlow.setValue(MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.openminis.app.mibot.plugins.PluginManifests$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PluginManifests.ensureLoaded$lambda$8$lambda$6$lambda$5(this.f$0, o, (String) obj);
                        }
                    })));
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    Log.w(TAG, "manifests load: " + it.getMessage());
                }
            }
            loaded = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair ensureLoaded$lambda$8$lambda$6$lambda$5(PluginManifests $this_runCatching, JSONObject $o, String k) {
        Object objM13175constructorimpl;
        List listEmptyList;
        Pair pair;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject j = $o.getJSONObject(k);
            if (j.optInt("v") < 2) {
                pair = null;
            } else {
                long jOptLong = j.optLong("pushedAt");
                boolean zOptBoolean = j.optBoolean("pkg");
                boolean zOptBoolean2 = j.optBoolean("req");
                boolean zOptBoolean3 = j.optBoolean("dsh");
                String strOptString = j.optString("dshDetail");
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                String str = strOptString;
                JSONArray a = j.optJSONArray("desktop");
                if (a != null) {
                    int length = a.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        int it = i;
                        arrayList.add(a.optString(it));
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                long jOptLong2 = j.optLong(MainScreenWatch.KEY_AT);
                boolean zOptBoolean4 = j.optBoolean("skillOnly");
                String strOptString2 = j.optString("blocked");
                if (StringsKt.isBlank(strOptString2)) {
                    strOptString2 = null;
                }
                try {
                    pair = TuplesKt.to(k, new ManifestFacts(jOptLong, zOptBoolean, zOptBoolean2, zOptBoolean3, str, listEmptyList, jOptLong2, zOptBoolean4, strOptString2));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(pair);
        } catch (Throwable th2) {
            th = th2;
        }
        return (Pair) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void persist(Context ctx) throws JSONException {
        JSONObject o = new JSONObject();
        for (Map.Entry<String, ManifestFacts> entry : state.getValue().entrySet()) {
            String k = entry.getKey();
            ManifestFacts m = entry.getValue();
            JSONObject jSONObjectPut = new JSONObject().put("pushedAt", m.getPushedAt()).put("pkg", m.getHasPackageJson()).put("req", m.getHasRequirements()).put("dsh", m.getDshHost());
            String hostDetail = m.getHostDetail();
            String str = "";
            if (hostDetail == null) {
                hostDetail = "";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("dshDetail", hostDetail).put("desktop", new JSONArray((Collection) m.getDesktop())).put(MainScreenWatch.KEY_AT, m.getCheckedAt()).put("v", 2).put("skillOnly", m.getSkillOnly());
            String blocked = m.getBlocked();
            if (blocked != null) {
                str = blocked;
            }
            o.put(k, jSONObjectPut2.put("blocked", str));
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginManifests $this$persist_u24lambda_u2410 = this;
            File file = $this$persist_u24lambda_u2410.file(ctx);
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(file, string, null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final ManifestFacts get(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        return state.getValue().get(fullName);
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginManifests$ensure$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginManifests.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginManifests$ensure$2", f = "PluginManifests.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ List<MarketPlugin> $plugins;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, List<MarketPlugin> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$plugins = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$plugins, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PluginManifests.INSTANCE.ensureLoaded(this.$ctx);
                    Iterable $this$filterTo$iv$iv = this.$plugins;
                    Collection destination$iv$iv = new ArrayList();
                    Iterator it = $this$filterTo$iv$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv$iv = it.next();
                            MarketPlugin p = (MarketPlugin) element$iv$iv;
                            ManifestFacts f = (ManifestFacts) ((Map) PluginManifests.state.getValue()).get(p.getFullName());
                            if ((f == null || f.getPushedAt() < p.getPushedAt()) && PluginManifests.inFlight.add(p.getFullName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        } else {
                            List todo = (List) destination$iv$iv;
                            if (todo.isEmpty()) {
                                return Unit.INSTANCE;
                            }
                            this.label = 1;
                            if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(todo, this.$ctx, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PluginManifests.INSTANCE.persist(this.$ctx);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.PluginManifests$ensure$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PluginManifests.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.mibot.plugins.PluginManifests$ensure$2$1", f = "PluginManifests.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ List<MarketPlugin> $todo;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(List<MarketPlugin> list, Context context, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$todo = list;
                this.$ctx = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$todo, this.$ctx, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                        Iterable $this$map$iv = this.$todo;
                        Context context = this.$ctx;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            MarketPlugin p = (MarketPlugin) item$iv$iv;
                            destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new PluginManifests$ensure$2$1$1$1(p, context, null), 3, null));
                        }
                        this.label = 1;
                        Object objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv, this);
                        return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final Object ensure(Context ctx, List<MarketPlugin> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(ctx, list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:105:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0120 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:62:0x013b A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:60:0x012b, B:62:0x013b, B:64:0x0143, B:66:0x014b), top: B:108:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175  */
    /* JADX WARN: Code duplicated, block: B:88:0x019c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bb  */
    public final Object read(Context ctx, MarketPlugin marketPlugin, Continuation<? super ManifestFacts> continuation) {
        AnonymousClass1 anonymousClass1;
        MarketPlugin p;
        File it;
        Object objRawFile;
        PluginManifests pluginManifests;
        File local;
        String pkg;
        String req;
        File local2;
        String it2;
        Object objRawFile2;
        File local3;
        String pkg2;
        PluginManifests pluginManifests2;
        MarketPlugin p2;
        String patchRel;
        String patch;
        Object objRawFile3;
        String req2;
        MarketPlugin p3;
        PluginManifests pluginManifests3;
        String pkg3;
        File it3;
        Object objM13175constructorimpl;
        String str;
        String str2;
        String str3;
        String it4;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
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
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String text$default = null;
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                p = marketPlugin;
                InstalledPlugin installedPlugin = PluginStore.INSTANCE.get(ctx, p.getFullName());
                if (installedPlugin == null || (it2 = installedPlugin.getDir()) == null) {
                    it = null;
                } else {
                    it = new File(it2);
                    if (!it.isDirectory()) {
                        it = null;
                    }
                }
                File local4 = it;
                if (local4 != null) {
                    File it5 = new File(local4, "package.json");
                    if (!it5.isFile()) {
                        it5 = null;
                    }
                    pkg = it5 != null ? FilesKt.readText$default(it5, null, 1, null) : null;
                    File it6 = new File(local4, "requirements.txt");
                    if (!it6.isFile()) {
                        it6 = null;
                    }
                    req = it6 != null ? FilesKt.readText$default(it6, null, 1, null) : null;
                    local2 = local4;
                    pluginManifests = this;
                } else {
                    SkillHubApi skillHubApi = SkillHubApi.INSTANCE;
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = p;
                    anonymousClass2.L$2 = local4;
                    anonymousClass2.label = 1;
                    objRawFile = skillHubApi.rawFile(p, "package.json", anonymousClass2);
                    if (objRawFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pluginManifests = this;
                    local = local4;
                    pkg = (String) objRawFile;
                    if (pkg == null) {
                        SkillHubApi skillHubApi2 = SkillHubApi.INSTANCE;
                        anonymousClass2.L$0 = pluginManifests;
                        anonymousClass2.L$1 = p;
                        anonymousClass2.L$2 = local;
                        anonymousClass2.L$3 = pkg;
                        anonymousClass2.label = 2;
                        objRawFile2 = skillHubApi2.rawFile(p, "requirements.txt", anonymousClass2);
                        if (objRawFile2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        MarketPlugin marketPlugin2 = p;
                        local3 = local;
                        pkg2 = pkg;
                        pluginManifests2 = pluginManifests;
                        p2 = marketPlugin2;
                        req = (String) objRawFile2;
                        PluginManifests pluginManifests4 = pluginManifests2;
                        pkg = pkg2;
                        local = local3;
                        p = p2;
                        pluginManifests = pluginManifests4;
                    } else {
                        req = null;
                    }
                    local2 = local;
                }
                if (local2 != null && pkg == null && req == null) {
                    return null;
                }
                if (pkg != null) {
                    String it7 = pkg;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        jSONObjectOptJSONObject = new JSONObject(it7).optJSONObject("dsh");
                        if (jSONObjectOptJSONObject != null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("bundle")) == null) {
                            strOptString = null;
                        } else {
                            strOptString = jSONObjectOptJSONObject2.optString("patch");
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(strOptString);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    str = (String) objM13175constructorimpl;
                    if (str != null) {
                        str2 = str;
                        if (StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        str3 = str2;
                        if (str3 != null || (it4 = StringsKt.removePrefix(str3, (CharSequence) "./")) == null) {
                            patchRel = null;
                        } else if (!(StringsKt.contains$default((CharSequence) it4, (CharSequence) "..", false, 2, (Object) null) ? false : true)) {
                            patchRel = null;
                        }
                    } else {
                        patchRel = null;
                    }
                    break;
                } else {
                    patchRel = null;
                }
                if (patchRel != null) {
                    if (local2 != null) {
                        it3 = new File(local2, patchRel);
                        if (!it3.isFile()) {
                            patchRel = it4;
                            it3 = null;
                        }
                        if (it3 != null) {
                            text$default = FilesKt.readText$default(it3, null, 1, null);
                        }
                    } else {
                        SkillHubApi skillHubApi3 = SkillHubApi.INSTANCE;
                        anonymousClass2.L$0 = pluginManifests;
                        anonymousClass2.L$1 = p;
                        anonymousClass2.L$2 = pkg;
                        anonymousClass2.L$3 = req;
                        anonymousClass2.label = 3;
                        objRawFile3 = skillHubApi3.rawFile(p, patchRel, anonymousClass2);
                        if (objRawFile3 == coroutine_suspended) {
                            patchRel = it4;
                            return coroutine_suspended;
                        }
                        patchRel = it4;
                        req2 = req;
                        p3 = p;
                        pluginManifests3 = pluginManifests;
                        pkg3 = pkg;
                        text$default = (String) objRawFile3;
                        pkg = pkg3;
                        p = p3;
                        pluginManifests = pluginManifests3;
                        req = req2;
                    }
                    patch = text$default;
                } else {
                    patchRel = it4;
                    patch = null;
                }
                return pluginManifests.analyze(p.getPushedAt(), pkg, req, patch, p.getFullName());
            case 1:
                local = (File) anonymousClass2.L$2;
                p = (MarketPlugin) anonymousClass2.L$1;
                pluginManifests = (PluginManifests) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                objRawFile = $result;
                pkg = (String) objRawFile;
                if (pkg == null) {
                    SkillHubApi skillHubApi4 = SkillHubApi.INSTANCE;
                    anonymousClass2.L$0 = pluginManifests;
                    anonymousClass2.L$1 = p;
                    anonymousClass2.L$2 = local;
                    anonymousClass2.L$3 = pkg;
                    anonymousClass2.label = 2;
                    objRawFile2 = skillHubApi4.rawFile(p, "requirements.txt", anonymousClass2);
                    if (objRawFile2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    MarketPlugin marketPlugin3 = p;
                    local3 = local;
                    pkg2 = pkg;
                    pluginManifests2 = pluginManifests;
                    p2 = marketPlugin3;
                    req = (String) objRawFile2;
                    PluginManifests pluginManifests5 = pluginManifests2;
                    pkg = pkg2;
                    local = local3;
                    p = p2;
                    pluginManifests = pluginManifests5;
                } else {
                    req = null;
                }
                local2 = local;
                if (local2 != null) {
                }
                if (pkg != null) {
                    String it8 = pkg;
                    Result.Companion companion3 = Result.INSTANCE;
                    jSONObjectOptJSONObject = new JSONObject(it8).optJSONObject("dsh");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = null;
                    } else {
                        strOptString = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(strOptString);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    str = (String) objM13175constructorimpl;
                    if (str != null) {
                        str2 = str;
                        if (StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        str3 = str2;
                        if (str3 != null) {
                            patchRel = null;
                        } else {
                            patchRel = null;
                        }
                    } else {
                        patchRel = null;
                    }
                } else {
                    patchRel = null;
                }
                if (patchRel != null) {
                    if (local2 != null) {
                        it3 = new File(local2, patchRel);
                        if (!it3.isFile()) {
                            patchRel = it4;
                            it3 = null;
                        }
                        if (it3 != null) {
                            text$default = FilesKt.readText$default(it3, null, 1, null);
                        }
                    } else {
                        SkillHubApi skillHubApi5 = SkillHubApi.INSTANCE;
                        anonymousClass2.L$0 = pluginManifests;
                        anonymousClass2.L$1 = p;
                        anonymousClass2.L$2 = pkg;
                        anonymousClass2.L$3 = req;
                        anonymousClass2.label = 3;
                        objRawFile3 = skillHubApi5.rawFile(p, patchRel, anonymousClass2);
                        if (objRawFile3 == coroutine_suspended) {
                            patchRel = it4;
                            return coroutine_suspended;
                        }
                        patchRel = it4;
                        req2 = req;
                        p3 = p;
                        pluginManifests3 = pluginManifests;
                        pkg3 = pkg;
                        text$default = (String) objRawFile3;
                        pkg = pkg3;
                        p = p3;
                        pluginManifests = pluginManifests3;
                        req = req2;
                    }
                    patch = text$default;
                } else {
                    patchRel = it4;
                    patch = null;
                }
                return pluginManifests.analyze(p.getPushedAt(), pkg, req, patch, p.getFullName());
            case 2:
                pkg2 = (String) anonymousClass2.L$3;
                File local5 = (File) anonymousClass2.L$2;
                MarketPlugin p4 = (MarketPlugin) anonymousClass2.L$1;
                PluginManifests pluginManifests6 = (PluginManifests) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                pluginManifests2 = pluginManifests6;
                p2 = p4;
                local3 = local5;
                objRawFile2 = $result;
                req = (String) objRawFile2;
                PluginManifests pluginManifests7 = pluginManifests2;
                pkg = pkg2;
                local = local3;
                p = p2;
                pluginManifests = pluginManifests7;
                local2 = local;
                if (local2 != null) {
                }
                if (pkg != null) {
                    String it9 = pkg;
                    Result.Companion companion4 = Result.INSTANCE;
                    jSONObjectOptJSONObject = new JSONObject(it9).optJSONObject("dsh");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = null;
                    } else {
                        strOptString = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(strOptString);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    str = (String) objM13175constructorimpl;
                    if (str != null) {
                        str2 = str;
                        if (StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        str3 = str2;
                        if (str3 != null) {
                            patchRel = null;
                        } else {
                            patchRel = null;
                        }
                    } else {
                        patchRel = null;
                    }
                } else {
                    patchRel = null;
                }
                if (patchRel != null) {
                    if (local2 != null) {
                        it3 = new File(local2, patchRel);
                        if (!it3.isFile()) {
                            patchRel = it4;
                            it3 = null;
                        }
                        if (it3 != null) {
                            text$default = FilesKt.readText$default(it3, null, 1, null);
                        }
                    } else {
                        SkillHubApi skillHubApi6 = SkillHubApi.INSTANCE;
                        anonymousClass2.L$0 = pluginManifests;
                        anonymousClass2.L$1 = p;
                        anonymousClass2.L$2 = pkg;
                        anonymousClass2.L$3 = req;
                        anonymousClass2.label = 3;
                        objRawFile3 = skillHubApi6.rawFile(p, patchRel, anonymousClass2);
                        if (objRawFile3 == coroutine_suspended) {
                            patchRel = it4;
                            return coroutine_suspended;
                        }
                        patchRel = it4;
                        req2 = req;
                        p3 = p;
                        pluginManifests3 = pluginManifests;
                        pkg3 = pkg;
                        text$default = (String) objRawFile3;
                        pkg = pkg3;
                        p = p3;
                        pluginManifests = pluginManifests3;
                        req = req2;
                    }
                    patch = text$default;
                } else {
                    patchRel = it4;
                    patch = null;
                }
                return pluginManifests.analyze(p.getPushedAt(), pkg, req, patch, p.getFullName());
            case 3:
                req2 = (String) anonymousClass2.L$3;
                pkg3 = (String) anonymousClass2.L$2;
                p3 = (MarketPlugin) anonymousClass2.L$1;
                pluginManifests3 = (PluginManifests) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                objRawFile3 = $result;
                text$default = (String) objRawFile3;
                pkg = pkg3;
                p = p3;
                pluginManifests = pluginManifests3;
                req = req2;
                patch = text$default;
                return pluginManifests.analyze(p.getPushedAt(), pkg, req, patch, p.getFullName());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ ManifestFacts analyze$default(PluginManifests pluginManifests, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            str4 = "";
        }
        return pluginManifests.analyze(j, str, str2, str5, str4);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x039a  */
    /* JADX WARN: Code duplicated, block: B:183:0x039d A[SYNTHETIC] */
    public final ManifestFacts analyze(long pushedAt, String pkgText, String reqText, String patchText, String fullName) {
        JSONObject pkg;
        boolean dsh;
        String dshDetail;
        boolean z;
        Iterable $this$filter$iv;
        boolean z2;
        boolean z3;
        boolean dsh2;
        String dshDetail2;
        boolean z4;
        Iterator<String> itKeys;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        List desktop = new ArrayList();
        boolean dsh3 = false;
        String dshDetail3 = null;
        if (pkgText != null) {
            PluginManifests pluginManifests = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(pkgText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            pkg = (JSONObject) objM13175constructorimpl;
        } else {
            pkg = null;
        }
        if (pkg != null) {
            Iterable runtime = (Set) new LinkedHashSet();
            Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new String[]{"dependencies", "optionalDependencies", "peerDependencies"});
            for (Object element$iv : $this$forEach$iv) {
                String k = (String) element$iv;
                JSONObject jSONObjectOptJSONObject = pkg.optJSONObject(k);
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        Object element$iv2 = itKeys.next();
                        ((Collection) runtime).add((String) element$iv2);
                    }
                }
            }
            Iterable $this$filter$iv2 = runtime;
            int $i$f$filter = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv2) {
                boolean dsh4 = dsh3;
                String dshDetail4 = dshDetail3;
                Iterable $this$filter$iv3 = $this$filter$iv2;
                int $i$f$filter2 = $i$f$filter;
                if (StringsKt.startsWith$default((String) element$iv$iv, "@deepseek-ai/", false, 2, (Object) null)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                dsh3 = dsh4;
                dshDetail3 = dshDetail4;
                $this$filter$iv2 = $this$filter$iv3;
                $i$f$filter = $i$f$filter2;
            }
            boolean dsh5 = dsh3;
            String dshDetail5 = dshDetail3;
            List hostPeers = (List) destination$iv$iv;
            if (pkg.has("dsh")) {
                dsh2 = true;
                dshDetail2 = "package.json 含 dsh 插件清单";
            } else if (!hostPeers.isEmpty()) {
                dsh2 = true;
                dshDetail2 = "依赖 " + CollectionsKt.joinToString$default(CollectionsKt.take(hostPeers, 2), null, null, null, 0, null, null, 63, null);
            } else if (pkg.has("dshTarget") || pkg.has("dshTargets")) {
                dsh2 = true;
                dshDetail2 = "package.json 指定 DSH 版本";
            } else {
                dsh2 = dsh5;
                dshDetail2 = dshDetail5;
            }
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : runtime) {
                List hostPeers2 = hostPeers;
                boolean dsh6 = dsh2;
                if (ELECTRON.contains((String) element$iv$iv2)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                hostPeers = hostPeers2;
                dsh2 = dsh6;
            }
            boolean dsh7 = dsh2;
            List it = (List) destination$iv$iv2;
            if (it.isEmpty()) {
                it = null;
            }
            if (it != null) {
                desktop.add("Electron（" + CollectionsKt.joinToString$default(it, null, null, null, 0, null, null, 63, null) + "）");
            }
            Iterable $this$filter$iv4 = runtime;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv4) {
                Iterable $this$filter$iv5 = $this$filter$iv4;
                if (AUTOMATION.contains((String) element$iv$iv3)) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                $this$filter$iv4 = $this$filter$iv5;
            }
            List it2 = (List) destination$iv$iv3;
            if (it2.isEmpty()) {
                it2 = null;
            }
            if (it2 != null) {
                desktop.add("桌面自动化（" + CollectionsKt.joinToString$default(it2, null, null, null, 0, null, null, 63, null) + "）");
            }
            JSONArray a = pkg.optJSONArray("os");
            if (a != null) {
                int length = a.length();
                ArrayList arrayList = new ArrayList(length);
                for (int it3 = 0; it3 < length; it3++) {
                    arrayList.add(a.optString(it3));
                }
                ArrayList oses = arrayList;
                if (!oses.isEmpty()) {
                    ArrayList $this$none$iv = oses;
                    if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                        z4 = true;
                    } else {
                        Iterator it4 = $this$none$iv.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z4 = true;
                                break;
                            }
                            Object element$iv3 = it4.next();
                            String it5 = (String) element$iv3;
                            JSONObject pkg2 = pkg;
                            if (Intrinsics.areEqual(it5, "linux") || Intrinsics.areEqual(it5, SystemPickers.SYSTEM_PACKAGE)) {
                                z4 = false;
                                break;
                            }
                            pkg = pkg2;
                        }
                    }
                    if (z4) {
                        desktop.add("限定系统 " + CollectionsKt.joinToString$default(oses, null, null, null, 0, null, null, 63, null));
                    }
                }
            }
            dsh = dsh7;
            dshDetail = dshDetail2;
        } else {
            dsh = false;
            dshDetail = null;
        }
        if (reqText != null) {
            Iterable $this$map$iv = StringsKt.lines(reqText);
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv4.add(StringsKt.trim((CharSequence) StringsKt.substringBefore$default((String) item$iv$iv, '#', (String) null, 2, (Object) null)).toString());
            }
            Iterable $this$filter$iv6 = (List) destination$iv$iv4;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv4 : $this$filter$iv6) {
                String it6 = (String) element$iv$iv4;
                if (it6.length() > 0) {
                    $this$filter$iv = $this$filter$iv6;
                    z2 = false;
                    if (!StringsKt.startsWith$default(it6, "-", false, 2, (Object) null)) {
                        z3 = true;
                    }
                    if (z3) {
                        destination$iv$iv5.add(element$iv$iv4);
                    }
                    $this$filter$iv6 = $this$filter$iv;
                } else {
                    $this$filter$iv = $this$filter$iv6;
                    z2 = false;
                }
                z3 = z2;
                if (z3) {
                    destination$iv$iv5.add(element$iv$iv4);
                }
                $this$filter$iv6 = $this$filter$iv;
            }
            z = false;
            Iterable $this$map$iv2 = (List) destination$iv$iv5;
            Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String lowerCase = ((String) CollectionsKt.first(StringsKt.split$default((CharSequence) item$iv$iv2, new char[]{'=', Typography.less, '>', AbstractJsonLexerKt.BEGIN_LIST, ';', '~', '!', ' '}, false, 0, 6, (Object) null))).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                destination$iv$iv6.add(lowerCase);
            }
            Iterable names = (List) destination$iv$iv6;
            Collection destination$iv$iv7 = new ArrayList();
            for (Object element$iv$iv5 : names) {
                if (PY_DESKTOP.contains((String) element$iv$iv5)) {
                    destination$iv$iv7.add(element$iv$iv5);
                }
            }
            List it7 = (List) destination$iv$iv7;
            if (it7.isEmpty()) {
                it7 = null;
            }
            if (it7 != null) {
                desktop.add("桌面专用 Python 库（" + CollectionsKt.joinToString$default(it7, null, null, null, 0, null, null, 63, null) + "）");
            }
        } else {
            z = false;
        }
        DshPatch.Info info = patchText != null ? DshPatch.INSTANCE.analyze(patchText) : null;
        return new ManifestFacts(pushedAt, pkgText != null ? true : z, reqText != null ? true : z, dsh, dshDetail, desktop, System.currentTimeMillis(), (info == null || !info.getSkillOnly()) ? z : true, DshPolicy.INSTANCE.blockReason(fullName, pkgText, patchText));
    }
}
